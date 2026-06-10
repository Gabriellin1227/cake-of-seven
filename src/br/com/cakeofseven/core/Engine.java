package br.com.cakeofseven.core;

import br.com.cakeofseven.systems.TelaSystem;
import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Engine {
    private JFrame wnd;
    private TelaSystem ts;

    public Engine() {
        wnd = new JFrame("Cave Of Seven");
        ts = new TelaSystem();

        wnd.setExtendedState(JFrame.MAXIMIZED_BOTH);
        wnd.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        wnd.setLocationRelativeTo(null);

        wnd.setResizable(true);

        wnd.add(ts);
        configClick();
    }

    private void configClick() {
        ts.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int mx = e.getX();
                int my = e.getY();

                if (GameContext.gameState == GameContext.GameState.MENU_PRINCIPAL) {
                    if (ts.getBtnStart().contains(mx, my)) {
                        GameContext.gameState = GameContext.GameState.JOGANDO;
                        ts.repaint();
                    } else if (ts.getBtnExit().contains(mx, my)) {
                        System.exit(0);
                    }
                }
            }
        });
    }

    public void init() {
        wnd.setVisible(true);
    }
}