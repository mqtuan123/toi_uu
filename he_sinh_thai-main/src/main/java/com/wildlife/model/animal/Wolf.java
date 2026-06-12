package com.wildlife.model.animal;

import com.wildlife.strategy.HunterStrategy;
import com.wildlife.app.Config;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;

public class Wolf extends Animal {

    public Wolf(double x, double y) {
        super(x, y, 25, 2.5);
        this.visionRange = 200;
        this.setStrategy(new HunterStrategy());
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

        // Shadow
        gc.setFill(Color.web("#000000", 0.22));
        gc.fillOval(x - s * 0.6, y + s * 0.38, s * 1.2, s * 0.28);

        // Đuôi (phía sau)
        gc.setFill(Color.web("#8a8a8a"));
        double[] tailX = { x + s * 0.42, x + s * 0.9, x + s * 0.75, x + s * 0.38 };
        double[] tailY = { y - s * 0.05, y - s * 0.45, y - s * 0.55, y + s * 0.1 };
        gc.fillPolygon(tailX, tailY, 4);
        gc.setFill(Color.web("#e0e0e0", 0.7));
        gc.fillOval(x + s * 0.72, y - s * 0.6, s * 0.22, s * 0.22);

        // Chân sau
        gc.setFill(Color.web("#606060"));
        gc.fillRoundRect(x + s * 0.2, y + s * 0.28, s * 0.18, s * 0.38, 4, 4);
        gc.fillRoundRect(x - s * 0.02, y + s * 0.28, s * 0.18, s * 0.38, 4, 4);

        // Thân
        RadialGradient body = new RadialGradient(
                0, 0, x - s * 0.05, y - s * 0.1, s * 0.6,
                false, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.web("#aaaaaa")),
                new Stop(0.65, Color.web("#787878")),
                new Stop(1.0, Color.web("#4a4a4a")));
        gc.setFill(body);
        gc.fillOval(x - s * 0.5, y - s * 0.38, s * 1.0, s * 0.78);

        // Chân trước
        gc.setFill(Color.web("#686868"));
        gc.fillRoundRect(x - s * 0.36, y + s * 0.28, s * 0.18, s * 0.4, 4, 4);
        gc.fillRoundRect(x - s * 0.16, y + s * 0.28, s * 0.18, s * 0.4, 4, 4);

        // Cổ + Đầu
        gc.setFill(Color.web("#909090"));
        gc.fillOval(x - s * 0.55, y - s * 0.68, s * 0.55, s * 0.5);

        RadialGradient head = new RadialGradient(
                0, 0, x - s * 0.38, y - s * 0.62, s * 0.38,
                false, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.web("#b4b4b4")),
                new Stop(1.0, Color.web("#686868")));
        gc.setFill(head);
        gc.fillOval(x - s * 0.68, y - s * 0.85, s * 0.65, s * 0.58);

        // Tai nhọn
        double[] earLX = { x - s * 0.62, x - s * 0.68, x - s * 0.48 };
        double[] earLY = { y - s * 0.82, y - s * 1.12, y - s * 1.0 };
        gc.setFill(Color.web("#787878"));
        gc.fillPolygon(earLX, earLY, 3);
        gc.setFill(Color.web("#c06070", 0.6));
        double[] earLiX = { x - s * 0.61, x - s * 0.65, x - s * 0.5 };
        double[] earLiY = { y - s * 0.85, y - s * 1.06, y - s * 0.97 };
        gc.fillPolygon(earLiX, earLiY, 3);

        double[] earRX = { x - s * 0.38, x - s * 0.28, x - s * 0.22 };
        double[] earRY = { y - s * 0.82, y - s * 1.1, y - s * 0.97 };
        gc.setFill(Color.web("#787878"));
        gc.fillPolygon(earRX, earRY, 3);

        // Mõm
        gc.setFill(Color.web("#d0c8b8"));
        gc.fillOval(x - s * 0.68, y - s * 0.62, s * 0.35, s * 0.28);

        // Mắt vàng phát sáng (đặc trưng sói)
        gc.setFill(Color.web("#e8a000"));
        gc.fillOval(x - s * 0.56, y - s * 0.75, s * 0.16, s * 0.14);
        gc.fillOval(x - s * 0.36, y - s * 0.75, s * 0.16, s * 0.14);
        gc.setFill(Color.web("#1a0a00"));
        gc.fillOval(x - s * 0.52, y - s * 0.73, s * 0.08, s * 0.1);
        gc.fillOval(x - s * 0.32, y - s * 0.73, s * 0.08, s * 0.1);
        gc.setFill(Color.web("#ffffff", 0.7));
        gc.fillOval(x - s * 0.5, y - s * 0.745, s * 0.05, s * 0.05);
        gc.fillOval(x - s * 0.3, y - s * 0.745, s * 0.05, s * 0.05);

        // Mũi đen
        gc.setFill(Color.web("#111111"));
        gc.fillOval(x - s * 0.56, y - s * 0.56, s * 0.14, s * 0.1);
        applyStateOverlay(gc);
        if (facingLeft) gc.restore();
    }
}
