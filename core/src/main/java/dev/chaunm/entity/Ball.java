package dev.chaunm.entity;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Circle;
import dev.chaunm.World;

public class Ball implements Entity {
    private static final float RADIUS = 0.25f;

    private final Circle bounds = new Circle(World.WIDTH / 2, World.HEIGHT / 2, RADIUS);
    private float velocityX = -7f;
    private float velocityY = 3f;

    @Override
    public void update(float delta) {
        bounds.x += velocityX * delta;
        bounds.y += velocityY * delta;
        bounceOffWalls();
    }

    private void bounceOffWalls() {
        boolean hitBottom = bounds.y - RADIUS <= 0 && velocityY < 0;
        boolean hitTop = bounds.y + RADIUS >= World.HEIGHT && velocityY > 0;
        if (hitBottom || hitTop) velocityY = -velocityY;
    }

    public void bounceX() {
        velocityX = -velocityX;
    }

    public boolean movingLeft() {
        return velocityX < 0;
    }

    @Override
    public void draw(ShapeRenderer renderer) {
        renderer.setColor(Color.GREEN);
        renderer.circle(bounds.x, bounds.y, RADIUS, 32);
    }

    public Circle bounds() {
        return bounds;
    }
}
