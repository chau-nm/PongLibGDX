package dev.chaunm;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main implements ApplicationListener {
    private FitViewport viewport;
    private World world;
    private ShapeRenderer renderer;

    @Override
    public void create() {
        viewport = new FitViewport(World.WIDTH, World.HEIGHT);
        renderer = new ShapeRenderer();
        world = new World();
    }

    @Override
    public void resize(int width, int height) {
        if(width <= 0 || height <= 0) return;
        viewport.update(width, height, true);
    }

    @Override
    public void render() {
        update();
        draw();
    }

    public void update() {
        float delta = Gdx.graphics.getDeltaTime();
        world.update(delta);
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
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void dispose() {
        renderer.dispose();
    }
}
