package dev.chaunm;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Circle;
import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.math.Rectangle;

import java.awt.*;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main implements ApplicationListener {
    private static final float WORLD_WIDTH = 16f;
    private static final float WORLD_HEIGHT = 9f;
    private static final float PADDLE_WIDTH = 0.3f;
    private static final float PADDLE_HEIGHT = 2f;
    private static final float PADDLE_PADDING = 0.3f;
    private static final float BALL_SIZE = 0.5f;
    private static final float PADDLE_SPEED = 7f;


    private ShapeRenderer shapeRenderer;
    private FitViewport viewport;

    private float player1Y;
    private float player2Y;

    private float ballX;
    private float ballY;
    private float ballVelocityX;
    private float ballVelocityY;

    private Rectangle player1PaddleRectangle;
    private Rectangle player2PaddleRectangle;
    private Circle ballCircle;

    @Override
    public void create() {
        shapeRenderer = new ShapeRenderer();
        viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT);

        player1Y = WORLD_HEIGHT / 2 - PADDLE_HEIGHT / 2;
        player2Y = WORLD_HEIGHT / 2 - PADDLE_HEIGHT / 2;

        player1PaddleRectangle = new Rectangle();
        player2PaddleRectangle = new Rectangle();
        ballCircle = new Circle();

        ballX = WORLD_WIDTH / 2;
        ballY = WORLD_HEIGHT / 2;
        ballVelocityX = -7f;
        ballVelocityY = 3f;
    }

    @Override
    public void resize(int width, int height) {
        if(width <= 0 || height <= 0) return;
        viewport.update(width, height, true);
    }

    @Override
    public void render() {
        input();
        logic();
        draw();
    }

    public void input() {
        float step = PADDLE_SPEED * Gdx.graphics.getDeltaTime();

        if (Gdx.input.isKeyPressed(Input.Keys.W)) player1Y += step;
        if (Gdx.input.isKeyPressed(Input.Keys.S)) player1Y -= step;
        if (Gdx.input.isKeyPressed(Input.Keys.UP)) player2Y += step;
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) player2Y -= step;

        player1Y = MathUtils.clamp(player1Y, 0, WORLD_HEIGHT - PADDLE_HEIGHT);
        player2Y = MathUtils.clamp(player2Y, 0, WORLD_HEIGHT - PADDLE_HEIGHT);
    }

    public void logic() {
        moveBall();
        collidePaddle();
        collideWall();
    }

    public void moveBall() {
        float delta = Gdx.graphics.getDeltaTime();
        ballX += ballVelocityX * delta;
        ballY += ballVelocityY * delta;
    }

    public void collidePaddle() {
        player1PaddleRectangle.set(PADDLE_PADDING, player1Y, PADDLE_WIDTH, PADDLE_HEIGHT);
        player2PaddleRectangle.set(WORLD_WIDTH - PADDLE_PADDING - PADDLE_WIDTH, player2Y, PADDLE_WIDTH, PADDLE_HEIGHT);
        ballCircle.set(ballX, ballY, BALL_SIZE / 2);

        boolean hitLeft = ballVelocityX < 0 && Intersector.overlaps(ballCircle, player1PaddleRectangle);
        boolean hitRight = ballVelocityX > 0 && Intersector.overlaps(ballCircle, player2PaddleRectangle);

        if (hitLeft || hitRight) {
            ballVelocityX *= -1;
        }
    }

    public void collideWall() {
        float r = BALL_SIZE / 2;
        if ((ballY - r <= 0 && ballVelocityY < 0)
            || (ballY + r >= WORLD_HEIGHT && ballVelocityY > 0)) {
            ballVelocityY *= -1;
        }
    }

    public void gameOver() {

    }

    public void draw() {
        ScreenUtils.clear(Color.BLACK);

        viewport.apply();
        shapeRenderer.setProjectionMatrix(viewport.getCamera().combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        drawTable();

        drawPaddle(PADDLE_PADDING, player1Y);
        drawPaddle(WORLD_WIDTH - PADDLE_PADDING - PADDLE_WIDTH, player2Y);

        drawBall(ballX, ballY);

        shapeRenderer.end();
    }

    public void drawTable() {
        shapeRenderer.setColor(Color.WHITE);
        shapeRenderer.rect(0, 0, WORLD_WIDTH, WORLD_HEIGHT);

        shapeRenderer.setColor(Color.NAVY);
        shapeRenderer.rect(0.1f, 0.1f, WORLD_WIDTH - 0.2f, WORLD_HEIGHT - 0.2f);

        shapeRenderer.setColor(Color.GRAY);
        shapeRenderer.rectLine(0f, (WORLD_HEIGHT + 0.05f) / 2f, WORLD_WIDTH, (WORLD_HEIGHT + 0.05f) / 2f, 0.05f);

        shapeRenderer.setColor(Color.WHITE);
        for (float y = 0.1f; y < WORLD_HEIGHT; y += 0.5f) {
            shapeRenderer.rectLine((WORLD_WIDTH + 0.05f)/ 2, y, (WORLD_WIDTH + 0.05f)/ 2, y + 0.3f, 0.05f);
        }
    }

    public void drawPaddle(float x, float y) {
        shapeRenderer.rect(x, y, PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    public void drawBall(float x, float y) {
        shapeRenderer.setColor(Color.GREEN);
        shapeRenderer.circle(x, y, BALL_SIZE / 2, 32);
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void dispose() {
        shapeRenderer.dispose();
    }
}
