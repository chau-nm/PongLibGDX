package dev.chaunm;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Intersector;
import dev.chaunm.entity.Ball;
import dev.chaunm.entity.Entity;
import dev.chaunm.entity.Paddle;

import java.util.List;

public class World {
    public static final float WIDTH = 16f;
    public static final float HEIGHT = 9f;
    private static final float PADDLE_PADDING = 0.3f;

    private final Paddle left =
        new Paddle(PADDLE_PADDING, Color.YELLOW, Input.Keys.W, Input.Keys.S);
    private final Paddle right =
        new Paddle(WIDTH - PADDLE_PADDING - Paddle.WIDTH, Color.RED, Input.Keys.UP, Input.Keys.DOWN);
    private final Ball ball = new Ball();

    private final List<Entity> entities = List.of(left, right, ball);

    public void update(float delta) {
        for (Entity e : entities) e.update(delta);
        collideBallWithPaddles();       // sau khi mọi thứ đã đi xong
    }

    private void collideBallWithPaddles() {
        Paddle target = ball.movingLeft() ? left : right;
        if (Intersector.overlaps(ball.bounds(), target.bounds())) ball.bounceX();
    }

    public void draw(ShapeRenderer renderer) {
        drawTable(renderer);
        for (Entity e : entities) e.draw(renderer);
    }

    public void drawTable(ShapeRenderer renderer) {
        renderer.setColor(Color.WHITE);
        renderer.rect(0, 0, WIDTH, HEIGHT);

        renderer.setColor(Color.NAVY);
        renderer.rect(0.1f, 0.1f, WIDTH - 0.2f, HEIGHT - 0.2f);

        renderer.setColor(Color.GRAY);
        renderer.rectLine(0f, HEIGHT / 2f, WIDTH, HEIGHT / 2f, 0.05f);

        renderer.setColor(Color.WHITE);
        for (float y = 0.1f; y < HEIGHT; y += 0.5f) {
            renderer.rectLine(WIDTH / 2, y, WIDTH / 2, y + 0.3f, 0.05f);
        }
    }
}
