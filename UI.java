package com.mycompany.tp;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.JTableHeader;

/** Quelques réglages graphiques communs aux fenêtres. */
final class UI {

    static final Color FOND = new Color(242, 245, 249);
    static final Color BLEU = new Color(42, 88, 145);
    static final Color BLEU_CLAIR = new Color(225, 235, 247);
    static final Color TEXTE = new Color(45, 55, 70);

    private UI() {
    }

    static JLabel titre(String texte) {
        JLabel label = new JLabel(texte);
        label.setFont(new Font("SansSerif", Font.BOLD, 22));
        label.setForeground(BLEU);
        label.setBorder(BorderFactory.createEmptyBorder(15, 5, 15, 5));
        return label;
    }

    static JButton bouton(String texte) {
        JButton bouton = new JButton(texte);
        bouton.setFont(new Font("SansSerif", Font.PLAIN, 13));
        bouton.setFocusPainted(false);
        bouton.setBackground(BLEU_CLAIR);
        bouton.setForeground(TEXTE);
        return bouton;
    }

    static void preparerTableau(JTable tableau) {
        tableau.setRowHeight(27);
        tableau.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tableau.setSelectionBackground(new Color(205, 224, 246));
        tableau.setSelectionForeground(Color.BLACK);
        tableau.setFillsViewportHeight(true);
        JTableHeader entete = tableau.getTableHeader();
        entete.setFont(new Font("SansSerif", Font.BOLD, 13));
        entete.setBackground(BLEU_CLAIR);
    }
}
