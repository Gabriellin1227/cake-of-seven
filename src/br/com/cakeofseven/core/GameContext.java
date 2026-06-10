package br.com.cakeofseven.core;

import br.com.cakeofseven.components.BoloComponent;
import br.com.cakeofseven.components.ClientComponent;
import br.com.cakeofseven.components.ReceitaComponent;

public class GameContext {

    public enum GameState {
        MENU_PRINCIPAL,
        JOGANDO,
        GAME_OVER
    }

    public static GameState gameState = GameState.MENU_PRINCIPAL;
}