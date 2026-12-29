package com.hbm.client.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;

import java.util.List;

/**
 * Interactive in-game manual for HBM's Nuclear Tech Mod (NeoForge 1.21.1).
 * Page 0 is the clickable Table of Contents; pages 1..N are the chapters.
 */
public class GuideBookScreen extends Screen {
    private static final int BOOK_WIDTH = 276;
    private static final int BOOK_HEIGHT = 204;

    private record Chapter(String title, String body) {}

    private static final List<Chapter> CHAPTERS = List.of(
            new Chapter(
                    "1. Primi Passi & Risorse",
                    "Benvenuto in HBM's Nuclear Tech Mod!\n\n"
                            + "Craft: questo manuale si crea con Libro + Lingotto di Ferro.\n\n"
                            + "Nel sottosuolo dell'Overworld troverai 8 nuovi minerali:\n"
                            + "- Uranium Ore (Y -48..32)\n"
                            + "- Titanium Ore (Y -32..48)\n"
                            + "- Lead Ore (Y -32..56)\n"
                            + "- Thorium Ore (Y -64..16)\n"
                            + "- Tungsten Ore (Y -64..24)\n"
                            + "- Sulfur / Niter / Fluorite Ore (Y -16..64)\n\n"
                            + "Loop base: scava i minerali -> Blast Furnace (Acciaio & Red Copper) -> Coal Generator -> Shredder -> RBMK -> Armi Nucleari."
            ),
            new Chapter(
                    "2. Blast Furnace & Leghe",
                    "La Blast Furnace (Altoforno) combina due materiali usando carbone o legna come combustibile.\n\n"
                            + "Slot in alto: Input A e Input B.\n"
                            + "Slot in basso: Fuel.\n"
                            + "Slot a destra: Output.\n\n"
                            + "Ricette principali:\n"
                            + "- Iron Ingot + Coal/Charcoal -> Steel Ingot\n"
                            + "- Iron Ingot + Coal Powder -> Steel Ingot (piu veloce)\n"
                            + "- Copper Ingot + Redstone -> Red Copper Ingot\n"
                            + "- Lead Ingot + Copper Ingot -> 2x Red Copper Ingot\n"
                            + "- Uranium Powder + Coal -> Uranium Ingot\n\n"
                            + "Usa Steel e Red Copper per cavi, piastre, bobine e macchine."
            ),
            new Chapter(
                    "3. Energia HE, Cavi & Macchine",
                    "HBM usa energia HE a 64-bit, compatibile anche con FE di altre mod.\n\n"
                            + "- Coal Generator: brucia combustibile e genera 25 HE/t, spingendo energia sui 6 lati.\n"
                            + "- Red Copper Cable: si collega automaticamente a generatori, batterie e macchine.\n"
                            + "- Energy Battery: accumula 1.000.000 HE. Tasto destro per leggere la carica.\n"
                            + "- Electric Furnace: cuoce 2x piu veloce consumando 20 HE/t.\n"
                            + "- Shredder: raddoppia i minerali in polveri (30 HE/t). Richiede 2 lame (Titanium o Tungsten Blade) negli slot centrali, che si consumano con l'uso."
            ),
            new Chapter(
                    "4. Radiazioni, Geiger & Hazmat",
                    "Ogni chunk accumula radiazioni (RAD/s) che si diffondono ai chunk vicini e decadono nel tempo.\n\n"
                            + "Fonti radioattive:\n"
                            + "- Blocco di Uranio (+0.5 RAD/s)\n"
                            + "- Reattore RBMK acceso\n"
                            + "- Oggetti in inventario (Nuclear Waste, Plutonio, Barre RBMK)\n"
                            + "- Esplosioni nucleari e meltdown\n\n"
                            + "Effetti: >200 Nausea/Debolezza, >400 Veleno/Fame, >600 Wither, 1000 Letale.\n\n"
                            + "Protezione:\n"
                            + "- Geiger Counter: lettura esatta + attiva l'HUD in basso a sinistra.\n"
                            + "- Tuta Hazmat completa: 95% protezione.\n"
                            + "- Tuta PAA Hazmat completa: 99% protezione.\n"
                            + "- RadAway (-150 RAD) / Strong (-500 RAD)."
            ),
            new Chapter(
                    "5. Reattore RBMK Modulare",
                    "L'RBMK e' composto da colonne affiancate su una griglia:\n"
                            + "- Fuel Channel: ospita barre UEU, MEU, HEU-235 o MOX. Emette neutroni fino a 4 blocchi in 4 direzioni.\n"
                            + "- Control Rod: tasto destro +25% (Shift -25%). A 0% blocca i neutroni. Redstone = SCRAM automatico!\n"
                            + "- Graphite Moderator: amplifica il flusso neutronico (1.5x).\n"
                            + "- Neutron Reflector: riflette l'85% dei neutroni indietro.\n"
                            + "- Structural Column: collega e diffonde il calore.\n\n"
                            + "ATTENZIONE: se una colonna raggiunge 1500 C va in MELTDOWN (esplosione + 500 RAD al chunk)! Le barre esaurite diventano Nuclear Waste."
            ),
            new Chapter(
                    "6. Vapore & Steam Turbine",
                    "Per raffreddare l'RBMK e produrre enormi quantita di HE usa i canali del vapore:\n\n"
                            + "1) Piazza RBMK Steam Channel (Boiler) accanto alle Fuel Channel.\n"
                            + "2) Riempilo d'acqua con Secchio d'Acqua (o Fluid Duct).\n"
                            + "3) Sopra i 100 C l'acqua bolle in Vapore (rapporto 1:10) raffreddando la colonna!\n"
                            + "4) Collega i Boiler alla Industrial Steam Turbine tramite Fluid Duct.\n"
                            + "5) La Turbina converte fino a 200 mB/t di vapore in 5.000 HE/t e li spinge nei Red Copper Cable!"
            ),
            new Chapter(
                    "7. Bombe Nucleari & Missili",
                    "Bombe piazzabili (motore MK5 multi-tick senza freeze):\n"
                            + "- Nuclear Charge (raggio 22, 150 RAD)\n"
                            + "- N2 Thermobaric Mine (raggio 30, incendiaria, pulita)\n"
                            + "- Fat Man Warhead (raggio 40, 400 RAD)\n"
                            + "- Tsar Bomba (raggio 60, 1000 RAD, incendiaria + fallout)\n\n"
                            + "Attivazione: segnale Redstone oppure Remote Detonator (Shift+Tasto destro sulla bomba o sul Launch Pad per collegare, poi Tasto destro per attivare).\n\n"
                            + "Missili Balistici:\n"
                            + "1) Clicca il bersaglio con il Target Designator.\n"
                            + "2) Inserisci Missile (HE / Incendiary / Nuclear) e Designator nel Launch Pad.\n"
                            + "3) Carica almeno 50.000 HE e attiva con Redstone o Detonator!"
            )
    );

    private int page = 0; // 0 = index, 1..CHAPTERS.size() = chapters
    private Button prevButton;
    private Button nextButton;
    private Button indexButton;

    public GuideBookScreen() {
        super(Component.literal("HBM's NTM Manual"));
    }

    @Override
    protected void init() {
        clearWidgets();
        int left = (this.width - BOOK_WIDTH) / 2;
        int top = (this.height - BOOK_HEIGHT) / 2;

        if (page == 0) {
            for (int i = 0; i < CHAPTERS.size(); i++) {
                final int targetPage = i + 1;
                addRenderableWidget(Button.builder(
                                Component.literal(CHAPTERS.get(i).title()),
                                b -> {
                                    page = targetPage;
                                    init();
                                })
                        .bounds(left + 16, top + 34 + i * 20, BOOK_WIDTH - 32, 18)
                        .build());
            }
        }

        prevButton = addRenderableWidget(Button.builder(Component.literal("< Indietro"), b -> {
            if (page > 0) {
                page--;
                init();
            }
        }).bounds(left + 12, top + BOOK_HEIGHT - 26, 74, 20).build());

        indexButton = addRenderableWidget(Button.builder(Component.literal("Indice"), b -> {
            page = 0;
            init();
        }).bounds(left + (BOOK_WIDTH - 64) / 2, top + BOOK_HEIGHT - 26, 64, 20).build());

        nextButton = addRenderableWidget(Button.builder(Component.literal("Avanti >"), b -> {
            if (page < CHAPTERS.size()) {
                page++;
                init();
            }
        }).bounds(left + BOOK_WIDTH - 86, top + BOOK_HEIGHT - 26, 74, 20).build());

        prevButton.active = page > 0;
        indexButton.active = page != 0;
        nextButton.active = page < CHAPTERS.size();
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(g, mouseX, mouseY, partialTick);
        int left = (this.width - BOOK_WIDTH) / 2;
        int top = (this.height - BOOK_HEIGHT) / 2;

        // Outer metallic border & parchment body
        g.fill(left - 2, top - 2, left + BOOK_WIDTH + 2, top + BOOK_HEIGHT + 2, 0xFF333333);
        g.fill(left, top, left + BOOK_WIDTH, top + BOOK_HEIGHT, 0xFFEFE6C8);

        // Header bar
        g.fill(left, top, left + BOOK_WIDTH, top + 24, 0xFF2B2B2B);
        g.fill(left, top + 24, left + BOOK_WIDTH, top + 26, 0xFFD9A404);

        if (page == 0) {
            g.drawCenteredString(this.font, "HBM's NTM — Manuale di Istruzioni", left + BOOK_WIDTH / 2, top + 8, 0xFFFFD54F);
        } else {
            Chapter ch = CHAPTERS.get(page - 1);
            g.drawCenteredString(this.font, ch.title(), left + BOOK_WIDTH / 2, top + 8, 0xFFFFD54F);

            int textX = left + 14;
            int textY = top + 34;
            int maxWidth = BOOK_WIDTH - 28;
            List<FormattedCharSequence> lines = this.font.split(Component.literal(ch.body()), maxWidth);
            for (FormattedCharSequence line : lines) {
                if (textY > top + BOOK_HEIGHT - 36) break;
                g.drawString(this.font, line, textX, textY, 0xFF1F1F1F, false);
                textY += 9;
            }
        }

        // Page indicator above buttons
        String pageLabel = page == 0
                ? "Indice"
                : String.format("Pagina %d / %d", page, CHAPTERS.size());
        g.drawCenteredString(this.font, pageLabel, left + BOOK_WIDTH / 2, top + BOOK_HEIGHT - 37, 0xFF555555);

        super.render(g, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
