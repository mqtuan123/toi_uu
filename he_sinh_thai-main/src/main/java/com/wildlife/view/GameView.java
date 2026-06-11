package com.wildlife.view;

import com.wildlife.app.Config;
import com.wildlife.model.animal.Animal;
import com.wildlife.model.base.Entity;
import com.wildlife.model.environment.WorldMap;
import com.wildlife.model.environment.Zone;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * Đảm nhiệm việc vẽ (render) bản đồ và thực thể.
 */
public class GameView extends Canvas {
    private GraphicsContext gc;

    // Kích thước thanh máu
    private static final double HP_BAR_WIDTH  = 30;
    private static final double HP_BAR_HEIGHT = 5;
    private static final double HP_BAR_OFFSET = 8; // Khoảng cách trên đầu con vật

    public GameView() {
        super(Config.MAP_WIDTH, Config.MAP_HEIGHT);
        this.gc = this.getGraphicsContext2D();
    }

    public void render(WorldMap map) {
        // Xóa màn hình cũ (Màu nền phụ thuộc mùa)
        switch (map.getCurrentSeason()) {
            case SPRING: gc.setFill(Color.web("#dcedc1")); break;
            case SUMMER: gc.setFill(Color.web("#e8f5e9")); break;
            case AUTUMN: gc.setFill(Color.web("#ffd3b6")); break;
            case WINTER: gc.setFill(Color.web("#eceff1")); break;
        }
        gc.fillRect(0, 0, getWidth(), getHeight());

        // Vẽ các vùng địa hình (Đồng cỏ, Rừng, Hồ)
        for (Zone zone : map.getZones()) {
            zone.render(gc);
        }

        // Render tất cả các thực thể
        for (Entity e : map.getEntities()) {
            e.render(gc);
            // Vẽ thanh máu nếu là Animal còn sống
            if (e instanceof Animal && e.isAlive()) {
                renderHealthBar(gc, (Animal) e);
            }
        }
    }

    /**
     * Vẽ thanh máu (HP bar) phía trên con vật.
     * Màu xanh lá (> 60%) → vàng (30–60%) → đỏ (< 30%).
     */
    private void renderHealthBar(GraphicsContext gc, Animal animal) {
        double hpRatio = animal.getHealth() / Config.MAX_HEALTH;
        double barX = animal.getX() - HP_BAR_WIDTH / 2;
        double barY = animal.getY() - animal.getSize() / 2 - HP_BAR_OFFSET - HP_BAR_HEIGHT;

        // Nền xám của thanh máu
        gc.setFill(Color.web("#555555"));
        gc.fillRoundRect(barX - 1, barY - 1, HP_BAR_WIDTH + 2, HP_BAR_HEIGHT + 2, 3, 3);

        // Màu thay đổi theo % máu
        Color barColor;
        if (hpRatio > 0.6) {
            barColor = Color.web("#4caf50"); // Xanh lá
        } else if (hpRatio > 0.3) {
            barColor = Color.web("#ffc107"); // Vàng
        } else {
            barColor = Color.web("#f44336"); // Đỏ
        }

        gc.setFill(barColor);
        gc.fillRoundRect(barX, barY, HP_BAR_WIDTH * hpRatio, HP_BAR_HEIGHT, 3, 3);

        // Viền mỏng
        gc.setStroke(Color.web("#222222"));
        gc.setLineWidth(0.5);
        gc.strokeRoundRect(barX - 1, barY - 1, HP_BAR_WIDTH + 2, HP_BAR_HEIGHT + 2, 3, 3);
        gc.setLineWidth(1);
    }
}
