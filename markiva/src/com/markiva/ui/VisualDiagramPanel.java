package com.markiva.ui;

import com.markiva.model.Lesson;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/**
 * Custom Graphics2D visual diagram panel that illustrates each lesson's school topic visually
 * so students do not rely solely on plain text.
 */
public class VisualDiagramPanel extends JPanel {
    private final Lesson lesson;

    public VisualDiagramPanel(Lesson lesson) {
        this.lesson = lesson;
        setPreferredSize(new Dimension(640, 175));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 175));
        setBackground(Theme.PARCHMENT_BG);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        g2.setColor(Theme.BORDER_WARM);
        g2.drawRect(0, 0, w - 1, h - 1);

        g2.setFont(Theme.FONT_SMALL.deriveFont(Font.BOLD));
        g2.setColor(Theme.TERRACOTTA);
        g2.drawString("VISUAL SCHOOL TOPIC DIAGRAM: " + lesson.getSchoolTopicTitle().toUpperCase(), 14, 22);

        switch (lesson.getId()) {
            case "indus-stepwells" -> drawStepwellDiagram(g2, w, h);
            case "japanese-kintsugi" -> drawKintsugiDiagram(g2, w, h);
            case "west-african-griots" -> drawKoraDiagram(g2, w, h);
            case "andes-quipu" -> drawQuipuDiagram(g2, w, h);
            case "alhambra-geometry" -> drawTessellationDiagram(g2, w, h);
            case "levant-mezze" -> drawLevantDiagram(g2, w, h);
            case "maori-whakairo" -> drawWharenuiDiagram(g2, w, h);
            default -> drawOfrendaDiagram(g2, w, h);
        }
        g2.dispose();
    }

    private void drawStepwellDiagram(Graphics2D g2, int w, int h) {
        g2.setColor(Theme.INDIGO_DARK);
        for (int i = 0; i < 4; i++) {
            int stepW = 60 + i * 35;
            int y = 45 + i * 24;
            g2.drawRect(30, y, stepW, 20);
        }
        g2.setColor(new Color(0x33, 0x33, 0x33));
        g2.fillRect(210, 118, 170, 38);
        g2.setColor(Color.WHITE);
        g2.setFont(Theme.FONT_SMALL);
        g2.drawString("Groundwater Table", 240, 141);
        g2.setColor(Theme.TEXT_MUTED);
        g2.drawString("Terraced Steps (Passive Cooling)", 34, 155);
    }

    private void drawKintsugiDiagram(Graphics2D g2, int w, int h) {
        g2.setColor(Theme.INDIGO_MID);
        g2.fillArc(45, 45, 130, 95, 180, 180);
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(3f));
        g2.drawLine(95, 92, 112, 114);
        g2.drawLine(112, 114, 102, 138);
        g2.setColor(Theme.TEXT_PRIMARY);
        g2.setFont(Theme.FONT_SMALL);
        g2.drawString("1. Ceramic Shard  ->  2. Urushi Sap Polymer  ->  3. Gold Dust Seam", 200, 96);
        g2.setColor(Theme.TEXT_MUTED);
        g2.drawString("Moisture-cured natural resin creates a durable, food-safe bond.", 200, 118);
    }

    private void drawKoraDiagram(Graphics2D g2, int w, int h) {
        g2.setColor(Theme.SANDSTONE_BG);
        g2.fillOval(45, 55, 90, 90);
        g2.setColor(Theme.INDIGO_DARK);
        g2.drawOval(45, 55, 90, 90);
        g2.fillRect(130, 95, 160, 10);
        g2.setColor(Theme.TERRACOTTA);
        for (int i = 0; i < 6; i++) {
            g2.drawLine(95, 80 + i * 8, 285, 96 + (i % 3) * 3);
        }
        g2.setColor(Theme.TEXT_PRIMARY);
        g2.setFont(Theme.FONT_SMALL);
        g2.drawString("Calabash Resonator + 21 Strings (11 Left / 10 Right)", 310, 95);
        g2.setColor(Theme.TEXT_MUTED);
        g2.drawString("Acoustic amplification of oral epics (Epic of Sundiata)", 310, 116);
    }

    private void drawQuipuDiagram(Graphics2D g2, int w, int h) {
        g2.setColor(Theme.INDIGO_DARK);
        g2.setStroke(new BasicStroke(3f));
        g2.drawLine(35, 52, 340, 52);
        int[] xs = {80, 150, 220};
        String[] labels = {"100s", "10s", "1s"};
        for (int i = 0; i < xs.length; i++) {
            g2.setColor(Theme.TERRACOTTA);
            g2.drawLine(xs[i], 52, xs[i], 140);
            g2.setColor(Theme.INDIGO_DARK);
            g2.fillOval(xs[i] - 6, 70 + i * 22, 12, 12);
            g2.setColor(Theme.TEXT_PRIMARY);
            g2.setFont(Theme.FONT_SMALL);
            g2.drawString(labels[i], xs[i] + 10, 80 + i * 22);
        }
        g2.setColor(Theme.TEXT_MUTED);
        g2.drawString("Base-10 Positional Place Value on Knotted Pendant Cords", 265, 102);
    }

    private void drawTessellationDiagram(Graphics2D g2, int w, int h) {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 5; col++) {
                int x = 40 + col * 36;
                int y = 45 + row * 36;
                g2.setColor((row + col) % 2 == 0 ? Color.BLACK : Color.WHITE);
                g2.fillRect(x, y, 32, 32);
                g2.setColor(Color.BLACK);
                g2.drawRect(x, y, 32, 32);
            }
        }
        g2.setColor(Theme.TEXT_PRIMARY);
        g2.setFont(Theme.FONT_SMALL);
        g2.drawString("17 Planar Wallpaper Symmetry Groups", 250, 88);
        g2.setColor(Theme.TEXT_MUTED);
        g2.drawString("Repeating polygons with rotation & reflection, zero gaps.", 250, 110);
    }

    private void drawLevantDiagram(Graphics2D g2, int w, int h) {
        String[] steps = {"Fresh Milk / Herbs", "Beneficial Fermentation", "Labneh & Za'atar"};
        for (int i = 0; i < steps.length; i++) {
            int x = 35 + i * 195;
            g2.setColor(Theme.CARD_BG);
            g2.fillRoundRect(x, 65, 165, 52, 10, 10);
            g2.setColor(Theme.OLIVE_SUCCESS);
            g2.drawRoundRect(x, 65, 165, 52, 10, 10);
            g2.setColor(Theme.INDIGO_DARK);
            g2.setFont(Theme.FONT_SMALL);
            g2.drawString(steps[i], x + 14, 96);
            if (i < 2) {
                g2.drawString("->", x + 174, 96);
            }
        }
    }

    private void drawWharenuiDiagram(Graphics2D g2, int w, int h) {
        int[] px = {45, 115, 185};
        int[] py = {130, 50, 130};
        g2.setColor(Theme.TERRACOTTA);
        g2.drawPolygon(px, py, 3);
        g2.drawRect(60, 130, 110, 22);
        g2.setColor(Theme.TEXT_PRIMARY);
        g2.setFont(Theme.FONT_SMALL);
        g2.drawString("Ridgepole (Spine)  •  Rafters (Ribs)  •  Carved Panels (Whakapapa)", 215, 92);
        g2.setColor(Theme.TEXT_MUTED);
        g2.drawString("Architecture encodes tribal genealogy and ancestral storytelling.", 215, 114);
    }

    private void drawOfrendaDiagram(Graphics2D g2, int w, int h) {
        g2.setColor(Theme.TERRACOTTA);
        g2.fillRect(75, 55, 70, 22);
        g2.fillRect(55, 82, 110, 24);
        g2.fillRect(35, 112, 150, 28);
        g2.setColor(Theme.TEXT_PRIMARY);
        g2.setFont(Theme.FONT_SMALL);
        g2.drawString("3-Tiered Ofrenda: Earth • Wind • Fire • Water", 215, 88);
        g2.setColor(Theme.TEXT_MUTED);
        g2.drawString("Cempasúchil marigolds & folk art honor Mesoamerican heritage.", 215, 110);
    }
}
