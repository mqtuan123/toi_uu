package com.wildlife.model.animal;

import com.wildlife.strategy.HunterStrategy;
import com.wildlife.app.Config;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;

public class Tiger extends Animal {

    public Tiger(double x, double y) {
        super(x, y, 30, 2.8);
        this.visionRange = 250;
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
        gc.fillOval(x - s * 0.6, y + s * 0.42, s * 1.2, s * 0.25);

        // Đuôi
        gc.setStroke(Color.web("#d4660a"));
        gc.setLineWidth(s * 0.14);
        gc.strokeLine(x + s * 0.42, y, x + s * 0.88, y - s * 0.35);
        gc.strokeLine(x + s * 0.88, y - s * 0.35, x + s * 0.95, y - s * 0.12);
        // Vằn đuôi
        gc.setStroke(Color.web("#1a1a1a", 0.7));
        gc.setLineWidth(s * 0.05);
        gc.strokeLine(x + s * 0.55, y - s * 0.08, x + s * 0.62, y - s * 0.18);
        gc.strokeLine(x + s * 0.72, y - s * 0.22, x + s * 0.8, y - s * 0.3);
        gc.setLineWidth(1);

        // Chân sau
        gc.setFill(Color.web("#c05808"));
        gc.fillRoundRect(x + s * 0.15, y + s * 0.32, s * 0.18, s * 0.42, 5, 5);
        gc.fillRoundRect(x - s * 0.02, y + s * 0.32, s * 0.18, s * 0.42, 5, 5);

        // Thân hổ (gradient cam-vàng)
        RadialGradient body = new RadialGradient(
                0, 0, x - s * 0.05, y - s * 0.1, s * 0.62,
                false, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.web("#f5a020")),
                new Stop(0.55, Color.web("#d46010")),
                new Stop(1.0, Color.web("#a03808")));
        gc.setFill(body);
        gc.fillOval(x - s * 0.5, y - s * 0.38, s * 1.0, s * 0.78);

        // Bụng trắng
        gc.setFill(Color.web("#faf0e0", 0.65));
        gc.fillOval(x - s * 0.22, y - s * 0.1, s * 0.44, s * 0.35);

        // Vằn lưng (đen nghiêng)
        gc.setStroke(Color.web("#1a1a1a", 0.72));
        gc.setLineWidth(s * 0.1);
        double[][] stripes = {
            {x - s*0.35, y - s*0.38, x - s*0.32, y + s*0.35},
            {x - s*0.14, y - s*0.38, x - s*0.10, y + s*0.35},
            {x + s*0.08,  y - s*0.36, x + s*0.12,  y + s*0.32},
            {x + s*0.28,  y - s*0.28, x + s*0.32,  y + s*0.22},
        };
        for (double[] st : stripes) {
            gc.strokeLine(st[0], st[1], st[2], st[3]);
        }
        gc.setLineWidth(1);

        // Chân trước
        gc.setFill(Color.web("#c86010"));
        gc.fillRoundRect(x - s * 0.38, y + s * 0.32, s * 0.18, s * 0.44, 5, 5);
        gc.fillRoundRect(x - s * 0.18, y + s * 0.32, s * 0.18, s * 0.44, 5, 5);
        // Móng
        gc.setFill(Color.web("#e8e0d0"));
        for (double lx : new double[]{x-s*0.38, x-s*0.18, x+s*0.15, x-s*0.02}) {
            gc.fillRoundRect(lx + s*0.01, y + s*0.72, s*0.16, s*0.07, 3, 3);
        }

        // Cổ
        gc.setFill(Color.web("#d46a14"));
        gc.fillOval(x - s * 0.55, y - s * 0.62, s * 0.42, s * 0.42);

        // Đầu
        RadialGradient head = new RadialGradient(
                0, 0, x - s * 0.38, y - s * 0.72, s * 0.4,
                false, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.web("#f5a828")),
                new Stop(1.0, Color.web("#b04c08")));
        gc.setFill(head);
        gc.fillOval(x - s * 0.72, y - s * 0.95, s * 0.7, s * 0.62);

        // Tai tròn nhỏ
        gc.setFill(Color.web("#c05808"));
        gc.fillOval(x - s * 0.7, y - s * 1.02, s * 0.22, s * 0.22);
        gc.fillOval(x - s * 0.4, y - s * 1.04, s * 0.22, s * 0.22);
        gc.setFill(Color.web("#1a1a1a"));
        gc.fillOval(x - s * 0.66, y - s * 0.99, s * 0.1, s * 0.1);
        gc.fillOval(x - s * 0.36, y - s * 1.01, s * 0.1, s * 0.1);

        // Mặt - vằn đặc trưng hổ
        gc.setStroke(Color.web("#1a1a1a", 0.65));
        gc.setLineWidth(s * 0.07);
        gc.strokeLine(x - s * 0.62, y - s * 0.82, x - s * 0.5, y - s * 0.76);
        gc.strokeLine(x - s * 0.6, y - s * 0.74, x - s * 0.5, y - s * 0.7);
        gc.strokeLine(x - s * 0.32, y - s * 0.82, x - s * 0.42, y - s * 0.76);
        gc.strokeLine(x - s * 0.34, y - s * 0.74, x - s * 0.44, y - s * 0.7);
        gc.setLineWidth(1);

        // Mõm trắng
        gc.setFill(Color.web("#f5efe0"));
        gc.fillOval(x - s * 0.66, y - s * 0.72, s * 0.4, s * 0.25);

        // Mũi hồng tam giác
        gc.setFill(Color.web("#d05070"));
        double[] noseX = { x - s*0.5, x - s*0.42, x - s*0.58 };
        double[] noseY = { y - s*0.73, y - s*0.65, y - s*0.65 };
        gc.fillPolygon(noseX, noseY, 3);

        // Mắt xanh lá (đặc trưng hổ)
        gc.setFill(Color.web("#40c040"));
        gc.fillOval(x - s * 0.65, y - s * 0.88, s * 0.18, s * 0.15);
        gc.fillOval(x - s * 0.38, y - s * 0.88, s * 0.18, s * 0.15);
        gc.setFill(Color.web("#0a0a0a"));
        gc.fillOval(x - s * 0.60, y - s * 0.86, s * 0.09, s * 0.11);
        gc.fillOval(x - s * 0.33, y - s * 0.86, s * 0.09, s * 0.11);
        gc.setFill(Color.web("#ffffff", 0.75));
        gc.fillOval(x - s * 0.58, y - s * 0.86, s * 0.045, s * 0.045);
        gc.fillOval(x - s * 0.31, y - s * 0.86, s * 0.045, s * 0.045);
        applyStateOverlay(gc);
        if (facingLeft) gc.restore();
    }
}
