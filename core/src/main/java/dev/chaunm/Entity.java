package dev.chaunm;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public interface Entity {
    void update(float delta);
    void draw(ShapeRenderer renderer);
}
