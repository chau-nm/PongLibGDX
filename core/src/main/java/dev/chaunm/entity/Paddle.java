package dev.chaunm.entity;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import dev.chaunm.World;

public class Paddle implements Entity {
    public static final float WIDTH = 0.3f;
    private static final float HEIGHT = 2f;
    private static final float SPEED = 7f;

    private final Rectangle bounds;
    private final Color color;
    private final int upKey;
    private final int downKey;

    public Paddle(float x, Color color, int upKey, int downKey) {
        this.bounds = new Rectangle(x, World.HEIGHT / 2 - HEIGHT / 2, WIDTH, HEIGHT);
        this.color = color;
        this.upKey = upKey;
        this.downKey = downKey;
    }

    @Override
    public void update(float delta) {
        float step = SPEED * delta;
        if (Gdx.input.isKeyPressed(upKey)) bounds.y += step;
        if (Gdx.input.isKeyPressed(downKey)) bounds.y -= step;
        bounds.y = MathUtils.clamp(bounds.y, 0, World.HEIGHT - HEIGHT);
    }

    @Override
    public void draw(ShapeRenderer renderer) {
        renderer.setColor(color);
        renderer.rect(bounds.x, bounds.y, bounds.width, bounds.height);
    }

    public Rectangle bounds() {
        return this.bounds;
    }
}
