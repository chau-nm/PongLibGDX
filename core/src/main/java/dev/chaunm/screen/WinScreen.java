package dev.chaunm.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.Viewport;
import dev.chaunm.Pong;
import dev.chaunm.entity.World;

public class WinScreen implements Screen {

    private final Pong game;
    private final PlayScreen playScreen;
    private final String winner;

    private final Viewport viewport;
    private final BitmapFont font;
    private final SpriteBatch batch;

    private final GlyphLayout glyphLayout;

    private static final float BLINK_SPEED = 3f;
    private static final float MIN_ALPHA = 0.2f;

    private float messageTimer = 0;

    public WinScreen(Pong game, PlayScreen playScreen, String winner) {
        this.game = game;
        this.playScreen = playScreen;
        this.winner = winner;

        viewport = game.viewport();
        font = game.font();
        batch = game.batch();

        glyphLayout = new GlyphLayout();
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        input();
        draw(delta);
    }

    public void input() {
        if (Gdx.input.isKeyPressed(Input.Keys.SPACE)) {
            game.setScreen(new PlayScreen(game));
        }
    }

    public void draw(float delta) {
        ScreenUtils.clear(Color.BLACK);

        viewport.apply();

        batch.begin();

        drawCongratulation();
        drawStartMessage(delta);

        batch.end();
    }

    public void drawCongratulation() {
        font.getData().setScale(0.1f);
        font.setColor(Color.YELLOW);
        glyphLayout.setText(font, winner);

        font.draw(batch, glyphLayout, World.WIDTH / 2 - glyphLayout.width / 2, World.HEIGHT / 2 + glyphLayout.height / 2);
    }

    public void drawStartMessage(float delta) {
        messageTimer = (messageTimer + delta * BLINK_SPEED) % MathUtils.PI2;

        float wave = (MathUtils.sin(messageTimer) + 1f) / 2f;
        float alpha = MIN_ALPHA + (1f - MIN_ALPHA) * wave;

        font.getData().setScale(0.04f);
        font.setColor(1f, 1f, 1f, alpha);
        glyphLayout.setText(font, "Press SPACE to start");

        font.draw(batch, glyphLayout, World.WIDTH / 2 - glyphLayout.width / 2, 0 + glyphLayout.height);
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height);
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
