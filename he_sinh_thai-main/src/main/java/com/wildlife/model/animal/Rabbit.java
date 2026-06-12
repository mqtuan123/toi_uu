package com.wildlife.model.animal;

import com.wildlife.strategy.ScaredStrategy;
import com.wildlife.app.Config;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;

public class Rabbit extends Animal {

    public Rabbit(double x, double y) {
        super(x, y, 15, 1.5);
        this.visionRange = 100;
        this.setStrategy(new ScaredStrategy());
    }

    @Override
    public void render(GraphicsContext gc) {
        if (!isAlive) return;
        double s = size;

        // Flip sprite theo hướng di chuyển
        boolean facingLeft = isFacingLeft();
        if (facingLeft) {
            gc.save();
            gc.translate(x * 2, 0);
            gc.scale(-1, 1);
        }

        // Shadow dưới thân
        gc.setFill(Color.web("#000000", 0.18));
        gc.fillOval(x - s * 0.55, y + s * 0.35, s * 1.1, s * 0.28);

        // Tai (vẽ trước thân để thân đè lên)
        double earW = s * 0.28, earH = s * 0.8;
        // Tai trái
        gc.setFill(Color.web("#e8e0d8"));
        gc.fillOval(x - s * 0.38, y - s * 0.9, earW, earH);
        gc.setFill(Color.web("#f0a0b0"));
        gc.fillOval(x - s * 0.33, y - s * 0.82, earW * 0.55, earH * 0.65);
        // Tai phải
        gc.setFill(Color.web("#e8e0d8"));
        gc.fillOval(x + s * 0.1, y - s * 0.9, earW, earH);
        gc.setFill(Color.web("#f0a0b0"));
        gc.fillOval(x + s * 0.15, y - s * 0.82, earW * 0.55, earH * 0.65);

        // Thân chính (gradient lông mịn)
        RadialGradient body = new RadialGradient(
                0, 0, x - s * 0.1, y - s * 0.1, s * 0.7,
                false, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.web("#f5f0ea")),
                new Stop(0.7, Color.web("#ddd5c8")),
                new Stop(1.0, Color.web("#b8aa98")));
        gc.setFill(body);
        gc.fillOval(x - s * 0.5, y - s * 0.45, s, s * 0.9);

        // Đầu
        RadialGradient head = new RadialGradient(
                0, 0, x - s * 0.08, y - s * 0.55, s * 0.38,
                false, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.web("#f5f0ea")),
                new Stop(1.0, Color.web("#c8bfb0")));
        gc.setFill(head);
        gc.fillOval(x - s * 0.38, y - s * 0.85, s * 0.75, s * 0.65);

        // Mắt (đen bóng + highlight)
        gc.setFill(Color.web("#1a1a2e"));
        gc.fillOval(x - s * 0.18, y - s * 0.7, s * 0.16, s * 0.16);
        gc.fillOval(x + s * 0.04, y - s * 0.7, s * 0.16, s * 0.16);
        gc.setFill(Color.web("#ffffff", 0.8));
        gc.fillOval(x - s * 0.14, y - s * 0.68, s * 0.07, s * 0.07);
        gc.fillOval(x + s * 0.08, y - s * 0.68, s * 0.07, s * 0.07);

        // Mũi hồng
        gc.setFill(Color.web("#ff9aaa"));
        gc.fillOval(x - s * 0.06, y - s * 0.58, s * 0.12, s * 0.09);

        // Đuôi bông
        gc.setFill(Color.web("#f0ede8"));
        gc.fillOval(x + s * 0.38, y - s * 0.08, s * 0.28, s * 0.25);

        // Overlay trạng thái + restore flip
        applyStateOverlay(gc);
        if (facingLeft) gc.restore();
    }
}
