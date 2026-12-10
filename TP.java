package com.mycompany.tp;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Point d'entrée de l'application de gestion universitaire.
 */
public class TP {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                // On garde l'apparence Swing par défaut si le thème système échoue.
            }

            new FenetrePrincipale().setVisible(true);
        });
    }
}
