package com.wildlife.model.animal;

import com.wildlife.strategy.PassiveStrategy;
import com.wildlife.app.Config;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;

public class Elephant extends Animal {

    public Elephant(double x, double y) {
        super(x, y, 50, 1.0);
        this.visionRange = 150;
        this.health = 500;
        this.setStrategy(new PassiveStrategy());
    }

    @Override
    public double getMaxHealth() {
        return 500;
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

        // Shadow lớn
        gc.setFill(Color.web("#000000", 0.2));
        gc.fillOval(x - s * 0.68, y + s * 0.44, s * 1.36, s * 0.28);

        // Đuôi nhỏ
        gc.setStroke(Color.web("#5a5a5a"));
        gc.setLineWidth(s * 0.06);
        gc.strokeLine(x + s * 0.48, y - s * 0.04, x + s * 0.68, y + s * 0.12);
        gc.strokeLine(x + s * 0.68, y + s * 0.12, x + s * 0.65, y + s * 0.26);
        gc.setLineWidth(1);

        // Chân (4 cái trụ dày)
        Color legColor = Color.web("#656565");
        gc.setFill(legColor);
        gc.fillRoundRect(x - s * 0.42, y + s * 0.3, s * 0.22, s * 0.52, 6, 6);
        gc.fillRoundRect(x - s * 0.16, y + s * 0.3, s * 0.22, s * 0.52, 6, 6);
        gc.fillRoundRect(x + s * 0.1,  y + s * 0.3, s * 0.22, s * 0.52, 6, 6);
        gc.fillRoundRect(x + s * 0.34, y + s * 0.3, s * 0.22, s * 0.52, 6, 6);
        // Móng
        gc.setFill(Color.web("#d0ccc0"));
        for (double lx : new double[]{x-s*0.42, x-s*0.16, x+s*0.1, x+s*0.34}) {
            for (int m = 0; m < 3; m++) {
                gc.fillOval(lx + m * s * 0.07, y + s * 0.79, s * 0.07, s * 0.06);
            }
        }

        // Thân to (gradient xám)
        RadialGradient body = new RadialGradient(
                0, 0, x - s * 0.1, y - s * 0.15, s * 0.65,
                false, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.web("#909090")),
                new Stop(0.6, Color.web("#6e6e6e")),
                new Stop(1.0, Color.web("#4a4a4a")));
        gc.setFill(body);
        gc.fillOval(x - s * 0.55, y - s * 0.42, s * 1.1, s * 0.82);

        // Nếp nhăn da (arc nhạt)
        gc.setStroke(Color.web("#888888", 0.35));
        gc.setLineWidth(1);
        gc.strokeArc(x - s * 0.1, y - s * 0.28, s * 0.4, s * 0.35, 200, 140, javafx.scene.shape.ArcType.OPEN);
        gc.strokeArc(x + s * 0.08, y - s * 0.15, s * 0.3, s * 0.28, 210, 120, javafx.scene.shape.ArcType.OPEN);

        // Cổ + Đầu
        gc.setFill(Color.web("#787878"));
        gc.fillOval(x - s * 0.6, y - s * 0.72, s * 0.42, s * 0.48);

        RadialGradient head = new RadialGradient(
                0, 0, x - s * 0.45, y - s * 0.78, s * 0.42,
                false, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.web("#959595")),
                new Stop(1.0, Color.web("#575757")));
        gc.setFill(head);
        gc.fillOval(x - s * 0.72, y - s * 0.98, s * 0.62, s * 0.58);

        // Tai to (phẳng)
        gc.setFill(Color.web("#787878"));
        gc.fillOval(x - s * 0.8, y - s * 0.95, s * 0.38, s * 0.52);
        gc.setFill(Color.web("#c07070", 0.4)); // phần trong tai hồng
        gc.fillOval(x - s * 0.76, y - s * 0.9, s * 0.27, s * 0.38);

        // Vòi (nhiều đoạn cong)
        gc.setStroke(Color.web("#6a6a6a"));
        gc.setLineWidth(s * 0.16);
        gc.strokeLine(x - s * 0.52, y - s * 0.72, x - s * 0.6, y - s * 0.38);
        gc.strokeLine(x - s * 0.6,  y - s * 0.38, x - s * 0.52, y - s * 0.08);
        gc.strokeLine(x - s * 0.52, y - s * 0.08, x - s * 0.42, y + s * 0.06);
        // Đầu vòi
        gc.setFill(Color.web("#5a5a5a"));
        gc.fillOval(x - s * 0.5, y + s * 0.02, s * 0.16, s * 0.12);
        gc.setLineWidth(1);

        // Ngà trắng
        gc.setStroke(Color.web("#e8e0c0"));
        gc.setLineWidth(s * 0.08);
        gc.strokeLine(x - s * 0.44, y - s * 0.62, x - s * 0.62, y - s * 0.44);
        gc.strokeLine(x - s * 0.38, y - s * 0.62, x - s * 0.22, y - s * 0.46);
        gc.setLineWidth(1);

        // Mắt nhỏ đen + highlight
        gc.setFill(Color.web("#111111"));
        gc.fillOval(x - s * 0.56, y - s * 0.84, s * 0.13, s * 0.12);
        gc.setFill(Color.web("#ffffff", 0.7));
        gc.fillOval(x - s * 0.53, y - s * 0.82, s * 0.05, s * 0.05);
        applyStateOverlay(gc);
        if (facingLeft) gc.restore();
    }
}
