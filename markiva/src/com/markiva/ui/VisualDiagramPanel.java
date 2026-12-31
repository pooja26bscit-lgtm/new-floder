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
 * Custom Graphics2D visual picture panel that renders multiple Black & White illustrations
 * (Architecture/Artifact, Process/Mechanism, and Textbook Concept) for each lesson.
 */
public final class VisualDiagramPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private final transient Lesson lesson;
    private final int pictureIndex;

    public VisualDiagramPanel(Lesson lesson) {
        this(lesson, 0);
    }

    public VisualDiagramPanel(Lesson lesson, int pictureIndex) {
        this.lesson = lesson;
        this.pictureIndex = pictureIndex;
        super.setPreferredSize(new Dimension(260, 175));
        super.setMaximumSize(new Dimension(Integer.MAX_VALUE, 175));
        super.setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        g2.setColor(Color.BLACK);
        g2.drawRect(0, 0, w - 1, h - 1);

        g2.setFont(Theme.FONT_SMALL.deriveFont(Font.BOLD));
        if (pictureIndex == 0) {
            g2.drawString("FIG 1: HERITAGE STRUCTURE", 12, 20);
            drawPrimaryPicture(g2, w, h);
        } else if (pictureIndex == 1) {
            g2.drawString("FIG 2: HOW IT WORKS", 12, 20);
            drawProcessPicture(g2, w, h);
        } else if (pictureIndex == 2) {
            g2.drawString("FIG 3: TEXTBOOK CONCEPT", 12, 20);
            drawTextbookPicture(g2, w, h);
        } else {
            g2.drawString("FIG 4: CULTURAL DETAIL", 12, 20);
            drawDetailPicture(g2, w, h);
        }
        g2.dispose();
    }

    private void drawPrimaryPicture(Graphics2D g2, int w, int h) {
        switch (lesson.getId()) {
            case "indus-stepwells" -> {
                g2.setColor(Color.BLACK);
                for (int i = 0; i < 4; i++) {
                    g2.drawRect(24, 40 + i * 24, 55 + i * 32, 20);
                }
                g2.fillRect(195, 114, Math.max(80, w - 215), 38);
                g2.setColor(Color.WHITE);
                g2.setFont(Theme.FONT_SMALL);
                g2.drawString("Groundwater", 205, 138);
            }
            case "japanese-kintsugi" -> {
                g2.setColor(new Color(0x22, 0x22, 0x22));
                g2.fillArc(35, 42, 120, 90, 180, 180);
                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(3f));
                g2.drawLine(82, 86, 98, 108);
                g2.drawLine(98, 108, 90, 130);
                g2.setColor(Color.BLACK);
                g2.setFont(Theme.FONT_SMALL);
                g2.drawString("Mended Bowl Seam", 170, 95);
            }
            case "west-african-griots" -> {
                g2.setColor(Theme.SANDSTONE_BG);
                g2.fillOval(30, 50, 82, 82);
                g2.setColor(Color.BLACK);
                g2.drawOval(30, 50, 82, 82);
                g2.fillRect(108, 86, 130, 10);
                for (int i = 0; i < 5; i++) {
                    g2.drawLine(72, 72 + i * 8, 234, 88 + (i % 3) * 3);
                }
                g2.setFont(Theme.FONT_SMALL);
                g2.drawString("21-String Kora", 130, 138);
            }
            case "andes-quipu" -> {
                g2.setStroke(new BasicStroke(3f));
                g2.drawLine(25, 48, Math.max(220, w - 25), 48);
                int[] xs = {65, 130, 195};
                String[] lbl = {"100s", "10s", "1s"};
                for (int i = 0; i < xs.length; i++) {
                    g2.drawLine(xs[i], 48, xs[i], 138);
                    g2.fillOval(xs[i] - 6, 66 + i * 20, 12, 12);
                    g2.setFont(Theme.FONT_SMALL);
                    g2.drawString(lbl[i], xs[i] + 10, 76 + i * 20);
                }
            }
            case "alhambra-geometry" -> {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 4; c++) {
                        int x = 30 + c * 34;
                        int y = 42 + r * 34;
                        g2.setColor((r + c) % 2 == 0 ? Color.BLACK : Color.WHITE);
                        g2.fillRect(x, y, 30, 30);
                        g2.setColor(Color.BLACK);
                        g2.drawRect(x, y, 30, 30);
                    }
                }
            }
            case "levant-mezze" -> {
                g2.drawOval(35, 52, 90, 90);
                g2.drawOval(55, 72, 50, 50);
                g2.drawOval(145, 65, 65, 65);
                g2.setFont(Theme.FONT_SMALL);
                g2.drawString("Shared Mezze Table", 35, 158);
            }
            case "maori-whakairo" -> {
                int[] px = {35, 105, 175};
                int[] py = {125, 48, 125};
                g2.drawPolygon(px, py, 3);
                g2.drawRect(50, 125, 110, 22);
                g2.setFont(Theme.FONT_SMALL);
                g2.drawString("Wharenui Meeting House", 35, 162);
            }
            default -> {
                g2.fillRect(65, 50, 65, 22);
                g2.fillRect(45, 78, 105, 24);
                g2.fillRect(25, 108, 145, 28);
                g2.setFont(Theme.FONT_SMALL);
                g2.drawString("3-Tiered Ofrenda", 35, 156);
            }
        }
    }

    private void drawProcessPicture(Graphics2D g2, int w, int h) {
        String[] steps = switch (lesson.getId()) {
            case "indus-stepwells" -> new String[]{"1. Rain Falls", "2. Fills Steps", "3. Cool Water"};
            case "india-zero-decimal" -> new String[]{"1. Empty Spot", "2. Add 0", "3. 10, 100, 1000"};
            case "madhubani-folk-art" -> new String[]{"1. Turmeric", "2. Bamboo Twig", "3. Wall Art"};
            case "bharatanatyam-dance" -> new String[]{"1. Hand Mudra", "2. Beat (Tala)", "3. Tell Story"};
            case "nalanda-university" -> new String[]{"1. Read Books", "2. Ask & Debate", "3. Share Ideas"};
            case "ayurveda-spices" -> new String[]{"1. Pick Spice", "2. Warm Cup", "3. Stay Well"};
            case "kalamkari-textiles" -> new String[]{"1. Bamboo Pen", "2. Alum Fixer", "3. Plant Dye"};
            case "diwali-pongal-festivals" -> new String[]{"1. Clay Diya", "2. Add Oil", "3. Light Up"};
            case "northeast-bamboo-craft" -> new String[]{"1. Guide Roots", "2. Weave Strong", "3. Cross River"};
            case "warli-tribal-art" -> new String[]{"1. Rice Paste", "2. Draw Shapes", "3. Village Art"};
            default -> new String[]{"1. Observe", "2. Apply", "3. Master"};
        };
        int boxW = Math.max(70, (w - 60) / 3);
        for (int i = 0; i < 3; i++) {
            int x = 14 + i * (boxW + 14);
            g2.setColor(i == 2 ? Color.BLACK : Theme.PARCHMENT_BG);
            g2.fillRoundRect(x, 62, boxW, 54, 10, 10);
            g2.setColor(Color.BLACK);
            g2.drawRoundRect(x, 62, boxW, 54, 10, 10);
            g2.setColor(i == 2 ? Color.WHITE : Color.BLACK);
            g2.setFont(Theme.FONT_SMALL.deriveFont(Font.BOLD));
            g2.drawString(steps[i], x + 8, 94);
            if (i < 2) {
                g2.setColor(Color.BLACK);
                g2.drawString("->", x + boxW + 2, 94);
            }
        }
        g2.setColor(Theme.TEXT_MUTED);
        g2.setFont(Theme.FONT_SMALL);
        g2.drawString(lesson.getOrigin(), 14, 145);
    }

    private void drawTextbookPicture(Graphics2D g2, int w, int h) {
        g2.setColor(Theme.SANDSTONE_BG);
        g2.fillRoundRect(16, 44, w - 32, 46, 8, 8);
        g2.setColor(Color.BLACK);
        g2.drawRoundRect(16, 44, w - 32, 46, 8, 8);
        g2.setFont(Theme.FONT_SMALL.deriveFont(Font.BOLD));
        g2.drawString(lesson.getSchoolSubject().getDisplayName(), 26, 64);
        g2.setFont(Theme.FONT_SMALL);
        g2.drawString(lesson.getSchoolTopicTitle(), 26, 82);

        g2.drawRoundRect(16, 104, w - 32, 46, 8, 8);
        g2.drawString("Textbook Link:", 26, 123);
        String ch = lesson.getTextbookChapter();
        g2.drawString(ch.length() > 36 ? ch.substring(0, 36) + "..." : ch, 26, 140);
    }

    private void drawDetailPicture(Graphics2D g2, int w, int h) {
        g2.setColor(Theme.PARCHMENT_BG);
        g2.fillRoundRect(16, 36, w - 32, h - 52, 10, 10);
        g2.setColor(Color.BLACK);
        g2.drawRoundRect(16, 36, w - 32, h - 52, 10, 10);
        int cx = w / 2;
        int cy = 92;
        g2.drawOval(cx - 26, cy - 26, 52, 52);
        g2.drawLine(cx - 26, cy, cx + 26, cy);
        g2.drawLine(cx, cy - 26, cx, cy + 26);
        g2.setFont(Theme.FONT_SMALL);
        g2.drawString("Era: " + lesson.getEra(), 24, h - 22);
    }
}
