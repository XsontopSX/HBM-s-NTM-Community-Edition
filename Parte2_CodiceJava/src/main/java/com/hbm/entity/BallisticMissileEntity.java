package com.hbm.entity;

import com.hbm.explosion.NuclearExplosionManager;
import com.hbm.item.MissileItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class BallisticMissileEntity extends Entity {
    private static final EntityDataAccessor<Integer> DATA_TYPE =
            SynchedEntityData.defineId(BallisticMissileEntity.class, EntityDataSerializers.INT);

    private double startX;
    private double startY;
    private double startZ;
    private double targetX;
    private double targetY;
    private double targetZ;
    private int flightTick;
    private int totalFlightTicks = 160;
    private boolean initialized;

    public BallisticMissileEntity(EntityType<?> entityType, Level level) {
        super(entityType, level);
        this.noPhysics = true;
    }

    public void launch(BlockPos start, BlockPos target, MissileItem.MissileType type) {
        this.startX = start.getX() + 0.5;
        this.startY = start.getY() + 1.0;
        this.startZ = start.getZ() + 0.5;
        this.targetX = target.getX() + 0.5;
        this.targetY = target.getY() + 0.5;
        this.targetZ = target.getZ() + 0.5;
        double dist = Math.hypot(targetX - startX, targetZ - startZ);
        this.totalFlightTicks = Math.max(80, Math.min(360, (int) (80 + dist * 1.2)));
        this.flightTick = 0;
        this.initialized = true;
        this.entityData.set(DATA_TYPE, type.ordinal());
        this.setPos(startX, startY, startZ);
    }

    public MissileItem.MissileType getMissileType() {
        return MissileItem.MissileType.byOrdinal(this.entityData.get(DATA_TYPE));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_TYPE, 0);
    }

    @Override
    public void tick() {
        super.tick();

        if (level().isClientSide) {
            level().addParticle(ParticleTypes.FLAME, getX(), getY(), getZ(), 0, -0.15, 0);
            level().addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, getX(), getY(), getZ(), 0, -0.05, 0);
            return;
        }

        if (!(level() instanceof ServerLevel serverLevel)) return;
        if (!initialized) {
            discard();
            return;
        }

        flightTick++;
        double t = Math.min(1.0, (double) flightTick / totalFlightTicks);
        double peakHeight = Math.max(startY, targetY) + 90.0;

        // Smooth ballistic arc from start -> peakHeight -> target
        double x = startX + (targetX - startX) * t;
        double z = startZ + (targetZ - startZ) * t;
        double linearY = startY + (targetY - startY) * t;
        double arc = 4.0 * t * (1.0 - t) * (peakHeight - Math.max(startY, targetY));
        double y = linearY + arc;

        Vec3 prev = position();
        setPos(x, y, z);
        setDeltaMovement(x - prev.x, y - prev.y, z - prev.z);

        serverLevel.sendParticles(ParticleTypes.FLAME, x, y, z, 2, 0.05, 0.05, 0.05, 0.02);
        serverLevel.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 3, 0.1, 0.1, 0.1, 0.01);

        boolean hitGround = t > 0.2 && !serverLevel.isEmptyBlock(blockPosition()) && !serverLevel.getBlockState(blockPosition()).liquid();
        if (t >= 1.0 || hitGround) {
            MissileItem.MissileType type = getMissileType();
            NuclearExplosionManager.trigger(serverLevel, blockPosition(), type.radius, type.radiation, type.incendiary, type.fallout);
            discard();
        }
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        this.entityData.set(DATA_TYPE, tag.getInt("MissileType"));
        this.startX = tag.getDouble("StartX");
        this.startY = tag.getDouble("StartY");
        this.startZ = tag.getDouble("StartZ");
        this.targetX = tag.getDouble("TargetX");
        this.targetY = tag.getDouble("TargetY");
        this.targetZ = tag.getDouble("TargetZ");
        this.flightTick = tag.getInt("FlightTick");
        this.totalFlightTicks = Math.max(1, tag.getInt("TotalFlightTicks"));
        this.initialized = tag.getBoolean("Initialized");
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("MissileType", this.entityData.get(DATA_TYPE));
        tag.putDouble("StartX", startX);
        tag.putDouble("StartY", startY);
        tag.putDouble("StartZ", startZ);
        tag.putDouble("TargetX", targetX);
        tag.putDouble("TargetY", targetY);
        tag.putDouble("TargetZ", targetZ);
        tag.putInt("FlightTick", flightTick);
        tag.putInt("TotalFlightTicks", totalFlightTicks);
        tag.putBoolean("Initialized", initialized);
    }
}
