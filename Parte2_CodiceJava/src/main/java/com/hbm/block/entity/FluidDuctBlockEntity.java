package com.hbm.block.entity;

import com.hbm.api.fluid.HbmFluidTank;
import com.hbm.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

public class FluidDuctBlockEntity extends BlockEntity {
    public static final int CAPACITY = 4_000;
    private static final int PUSH_PER_SIDE = 500;
    private static final String TAG_TANK = "FluidTank";

    private final HbmFluidTank tank = new HbmFluidTank(CAPACITY, this::setChanged);

    public FluidDuctBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.FLUID_DUCT_BE.get(), pos, blockState);
    }

    public HbmFluidTank getTank() {
        return tank;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, FluidDuctBlockEntity duct) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }
        if (duct.tank.isEmpty()) {
            return;
        }

        // First push to non-duct fluid handlers, then equalize with neighboring ducts.
        for (Direction dir : Direction.values()) {
            if (duct.tank.isEmpty()) {
                break;
            }
            BlockPos neighborPos = pos.relative(dir);
            if (serverLevel.getBlockEntity(neighborPos) instanceof FluidDuctBlockEntity) {
                continue;
            }
            IFluidHandler target = serverLevel.getCapability(Capabilities.FluidHandler.BLOCK, neighborPos, dir.getOpposite());
            if (target != null) {
                FluidStack simulated = duct.tank.drain(PUSH_PER_SIDE, IFluidHandler.FluidAction.SIMULATE);
                if (!simulated.isEmpty()) {
                    int filled = target.fill(simulated, IFluidHandler.FluidAction.EXECUTE);
                    if (filled > 0) {
                        duct.tank.drain(filled, IFluidHandler.FluidAction.EXECUTE);
                    }
                }
            }
        }

        for (Direction dir : Direction.values()) {
            if (duct.tank.getFluidAmount() <= 1) {
                break;
            }
            BlockPos neighborPos = pos.relative(dir);
            if (serverLevel.getBlockEntity(neighborPos) instanceof FluidDuctBlockEntity neighborDuct) {
                int current = duct.tank.getFluidAmount();
                int neighborAmt = neighborDuct.tank.getFluidAmount();
                if (current > neighborAmt) {
                    int toMove = Math.min((current - neighborAmt) / 2, PUSH_PER_SIDE);
                    if (toMove > 0) {
                        FluidStack sim = duct.tank.drain(toMove, IFluidHandler.FluidAction.SIMULATE);
                        if (!sim.isEmpty()) {
                            int filled = neighborDuct.tank.fill(sim, IFluidHandler.FluidAction.EXECUTE);
                            if (filled > 0) {
                                duct.tank.drain(filled, IFluidHandler.FluidAction.EXECUTE);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tank.saveAdditional(tag, registries, TAG_TANK);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        tank.loadAdditional(tag, registries, TAG_TANK);
    }
}
