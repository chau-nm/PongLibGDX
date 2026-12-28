package dev.chaunm;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import dev.chaunm.entity.World;
import dev.chaunm.screen.StartScreen;

public class Pong extends Game {

    private FitViewport viewport;
    private ShapeRenderer renderer;
    private SpriteBatch batch;
    private BitmapFont font;

    @Override
    public void create() {
        viewport = new FitViewport(World.WIDTH, World.HEIGHT);
        renderer = new ShapeRenderer();
        font = new BitmapFont();
        batch = new SpriteBatch();

        this.setScreen(new StartScreen(this));
    }

    @Override
    public void dispose() {
        super.dispose();
        renderer.dispose();
        batch.dispose();
        font.dispose();
    }

    public Viewport viewport() {
        return viewport;
    }

    public ShapeRenderer renderer() {
        return renderer;
    }

    public BitmapFont font() {
        return font;
    }

    public SpriteBatch batch() {
        return batch;
    }
}
