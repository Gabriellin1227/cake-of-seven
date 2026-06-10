package br.com.cakeofseven.systems;

import br.com.cakeofseven.core.GameContext;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class TelaSystem extends JPanel {
    private Rectangle btnStart = new Rectangle();
    private Rectangle btnExit = new Rectangle();

    private boolean showPopUp = true;
    private Rectangle[] cards = new Rectangle[3];

    private BufferedImage tileChaoNormal;
    private BufferedImage tileChaoParede;

    public TelaSystem() {
        setFocusable(false);

        cards[0] = new Rectangle(0, 0, 120, 150);
        cards[1] = new Rectangle(0, 0, 120, 150);
        cards[2] = new Rectangle(0, 0, 120, 150);

        carregarSpritesCenario();
    }

    private void carregarSpritesCenario() {
        try (InputStream is = getClass().getResourceAsStream("/images/professional_kitchen_room_door_tiles.png")) {
            if (is == null) {
                throw new IOException("Spritesheet professional_kitchen_room_door_tiles.png não encontrado!");
            }
            BufferedImage spriteSheetOriginal = ImageIO.read(is);

            // Coordenadas exatas baseadas no quarto e quinto bloco subindo no canto direito
            tileChaoNormal = spriteSheetOriginal.getSubimage(448, 416, 32, 32); // Bloco de cima (Chão limpo)
            tileChaoParede = spriteSheetOriginal.getSubimage(448, 448, 32, 32); // Bloco de baixo (Chão com rodapé)

        } catch (IOException e) {
            System.err.println("Erro crítico ao carregar texturas do cenário: " + e.getMessage());
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(new Color(110, 68, 172));
        g2d.fillRect(0, 0, getWidth(), getHeight());

        recalcularBotoes();

        if (GameContext.gameState == GameContext.GameState.MENU_PRINCIPAL) {
            drawMainMenu(g2d);
        } else if (GameContext.gameState == GameContext.GameState.JOGANDO) {
            drawGame(g2d);
        }
    }

    private void recalcularBotoes() {
        int larguraTela = getWidth();
        int alturaTela = getHeight();

        int larguraBotao = 220;
        int alturaBotao = 55;

        int xCentralizado = (larguraTela - larguraBotao) / 2;

        btnStart.setBounds(xCentralizado, (int)(alturaTela * 0.45), larguraBotao, alturaBotao);
        btnExit.setBounds(xCentralizado, (int)(alturaTela * 0.55), larguraBotao, alturaBotao);
    }

    private void drawMainMenu(Graphics2D g2d) {
        int larguraTela = getWidth();
        int alturaTela = getHeight();

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 54));

        String titulo = "CAKE OF SEVEN";
        int larguraTexto = g2d.getFontMetrics().stringWidth(titulo);
        g2d.drawString(titulo, (larguraTela - larguraTexto) / 2, (int)(alturaTela * 0.25));

        g2d.setColor(new Color(50, 205, 50));
        g2d.fill(btnStart);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        int txtStartWidth = g2d.getFontMetrics().stringWidth("Iniciar Jogo");
        g2d.drawString("Iniciar Jogo", btnStart.x + (btnStart.width - txtStartWidth) / 2, btnStart.y + 34);

        g2d.setColor(new Color(220, 20, 60));
        g2d.fill(btnExit);

        g2d.setColor(Color.WHITE);
        int txtExitWidth = g2d.getFontMetrics().stringWidth("Sair");
        g2d.drawString("Sair", btnExit.x + (btnExit.width - txtExitWidth) / 2, btnExit.y + 34);
    }

    private void drawGame(Graphics2D g2d) {
        int larguraTela = getWidth();
        int alturaTela = getHeight();

        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        int originalSize = 32;
        int scale = 4;
        int resize = originalSize * scale;

        int limitY = (int) (alturaTela * 0.4);
        g2d.setColor(new Color(60, 60, 65));
        g2d.fillRect(0, 0, larguraTela, limitY);

        for (int x = 0; x < larguraTela; x += resize) {
            if (tileChaoParede != null) {
                g2d.drawImage(tileChaoParede, x, limitY, resize, resize, null);
            } else {
                g2d.setColor(new Color(190, 190, 195));
                g2d.fillRect(x, limitY, resize, resize);
                g2d.setColor(Color.BLACK);
                g2d.fillRect(x, limitY + resize - 12, resize, 12);
            }
        }

        for (int y = limitY + resize; y < alturaTela; y += resize) {
            for (int x = 0; x < larguraTela; x += resize) {
                if (tileChaoNormal != null) {
                    g2d.drawImage(tileChaoNormal, x, y, resize, resize, null);
                } else {
                    g2d.setColor(new Color(215, 215, 220));
                    g2d.fillRect(x, y, resize, resize);
                    g2d.setColor(new Color(200, 200, 205));
                    g2d.drawRect(x, y, resize, resize);
                }
            }
        }

        int yBalcao = limitY + (int)(resize * 1.2);
        for (int x = resize; x < larguraTela - resize; x += resize) {
            g2d.setColor(Color.GRAY);
            g2d.fillRect(x, yBalcao, resize, resize);
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawRect(x, yBalcao, resize, resize);
        }

        if (showPopUp) {
            drawSelectionPopup(g2d, larguraTela, alturaTela);
        }
    }

    public void drawSelectionPopup(Graphics2D g2d, int larguraTela, int alturaTela) {
        int largPopup = 500;
        int altPopup = 200;
        int xPopup = (larguraTela - largPopup) / 2;
        int yPopup = (int)(alturaTela * 0.6);

        g2d.setColor(new Color(245, 245, 245, 230));
        g2d.fillRect(xPopup, yPopup, largPopup, altPopup);
        g2d.setColor(new Color(110, 68, 172));
        g2d.setStroke(new BasicStroke(3));
        g2d.drawRect(xPopup, yPopup, largPopup, altPopup);

        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 16));
        g2d.drawString("Escolha um ingrediente para empilhar:", xPopup + 20, yPopup + 30);

        int espacamentoCards = 140;
        int xInicialCards = xPopup + 40;
        int yCards = yPopup + 60;

        for (int i = 0; i < 3; i++) {
            cards[i].setLocation(xInicialCards + (i * espacamentoCards), yCards);

            g2d.setColor(Color.WHITE);
            g2d.fill(cards[i]);
            g2d.setColor(Color.LIGHT_GRAY);
            g2d.draw(cards[i]);

            g2d.setColor(Color.DARK_GRAY);
            g2d.setFont(new Font("Arial", Font.PLAIN, 12));
            g2d.drawString("Opção " + (i + 1), cards[i].x + 35, cards[i].y + 110);
        }
    }

    public Rectangle getBtnStart() { return btnStart; }
    public Rectangle getBtnExit() { return btnExit; }
}