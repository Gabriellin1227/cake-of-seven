package br.com.cakeofseven.ui;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class SpreetSheetManager {
    private BufferedImage spriteSheet;
    private final int tileW;
    private final int tileH;

    public SpreetSheetManager(int tileW, int tileH) {
        this.tileW = tileW;
        this.tileH = tileH;
        loadSpriteSheet();
    }

    public void loadSpriteSheet() {
        try(InputStream is = getClass().getResourceAsStream("/br/com/cakeofseven/assets/spritesheet.png") ) {
            if(is == null) {
                System.out.println("Spritesheet not found");
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler spritesheet" + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public BufferedImage getSprite(int x, int y, int width, int height) {
        if(spriteSheet == null) {return null;}
        return spriteSheet.getSubimage(x, y, width, height);
    }

}
