package dev.chaunm.screen;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.Viewport;
import dev.chaunm.Pong;
import dev.chaunm.entity.World;

public class PlayScreen implements Screen {

    private final Pong game;
    private final Viewport viewport;
    private final ShapeRenderer renderer;

    private final World world;

    public PlayScreen(Pong game) {
        this.game = game;

        viewport = game.viewport();
        renderer = game.renderer();

        world = new World();
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        update(delta);
        draw();
    }

    public void update(float delta) {
        world.update(delta);
        if (world.winner() != null) {
            game.setScreen(new WinScreen(game, this, world.winner()));
        }
    }

    public void draw() {
        ScreenUtils.clear(Color.BLACK);
        viewport.apply();
        renderer.setProjectionMatrix(viewport.getCamera().combined);
        renderer.begin(ShapeRenderer.ShapeType.Filled);

        world.draw(renderer);

        renderer.end();
    }

    @Override
    public void resize(int width, int height) {
        game.viewport().update(width, height);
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
