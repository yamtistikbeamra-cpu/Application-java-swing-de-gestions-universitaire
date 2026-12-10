package com.mycompany.tp;

import java.awt.Toolkit;

/** Petit son système joué à l'ouverture de chaque fenêtre. */
final class Son {

    private Son() {
    }

    static void jouer() {
        try {
            Toolkit.getDefaultToolkit().beep();
        } catch (Exception e) {
            // L'application continue normalement si le système ne permet pas le bip.
        }
    }
}
