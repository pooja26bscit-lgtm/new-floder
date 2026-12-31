package com.markiva.ui;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.border.Border;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;

/**
 * High-contrast monochrome Black & White color palette, typography, and Swing component helpers for Markiva.
 */
public final class Theme {
    public static final Color PARCHMENT_BG = new Color(0xF5, 0xF5, 0xF5);
    public static final Color SANDSTONE_BG = new Color(0xE8, 0xE8, 0xE8);
    public static final Color CARD_BG = Color.WHITE;
    public static final Color BORDER_WARM = new Color(0x22, 0x22, 0x22);

    public static final Color INDIGO_DARK = Color.BLACK;
    public static final Color INDIGO_MID = new Color(0x1A, 0x1A, 0x1A);
    public static final Color TERRACOTTA = Color.BLACK;
    public static final Color GOLD = Color.WHITE;
    public static final Color OLIVE_SUCCESS = Color.BLACK;
    public static final Color OLIVE_SOFT = new Color(0xEA, 0xEA, 0xEA);

    public static final Color TEXT_PRIMARY = Color.BLACK;
    public static final Color TEXT_MUTED = new Color(0x4A, 0x4A, 0x4A);

    public static final Font FONT_BRAND = new Font("Serif", Font.BOLD, 24);
    public static final Font FONT_TITLE = new Font("Serif", Font.BOLD, 22);
    public static final Font FONT_HEADING = new Font("Serif", Font.BOLD, 17);
    public static final Font FONT_SUBHEADING = new Font("SansSerif", Font.BOLD, 14);
    public static final Font FONT_BODY = new Font("SansSerif", Font.PLAIN, 14);
    public static final Font FONT_SMALL = new Font("SansSerif", Font.PLAIN, 12);
    public static final Font FONT_BADGE = new Font("SansSerif", Font.BOLD, 11);

    private Theme() {
    }

    public static Border cardBorder() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_WARM, 1),
                BorderFactory.createEmptyBorder(16, 18, 16, 18)
        );
    }

    public static JButton primaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_SUBHEADING);
        btn.setBackground(Color.BLACK);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(8, 16, 8, 16)
        ));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static JButton secondaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_SMALL.deriveFont(Font.BOLD));
        btn.setBackground(Color.WHITE);
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(7, 14, 7, 14)
        ));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static JLabel badgeLabel(String text, Color bg, Color fg) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_BADGE);
        label.setOpaque(true);
        label.setBackground(bg);
        label.setForeground(fg);
        label.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(3, 8, 3, 8)
        ));
        return label;
    }
}
