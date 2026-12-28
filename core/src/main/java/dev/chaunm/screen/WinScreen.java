package dev.chaunm.screen;

import com.badlogic.gdx.Screen;
import dev.chaunm.Pong;

public class WinScreen implements Screen {

    private final Pong game;
    private final String winner;

    public WinScreen(Pong game, String winner) {
        this.game = game;
        this.winner = winner;
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {

    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {

    }
}
