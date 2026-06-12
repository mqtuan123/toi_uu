package com.wildlife.model.plant;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;

import java.util.Random;

public class FruitTree extends Plant {

    private final double[] fruitX, fruitY, fruitR;
    private static final int FRUIT_COUNT = 5;

    public FruitTree(double x, double y) {
        super(x, y, 25, 60);
        Random rng = new Random((long)(x * 31 + y * 17));
        fruitX = new double[FRUIT_COUNT];
        fruitY = new double[FRUIT_COUNT];
        fruitR = new double[FRUIT_COUNT];
        for (int i = 0; i < FRUIT_COUNT; i++) {
            double angle = rng.nextDouble() * Math.PI * 2;
            double r     = rng.nextDouble() * size * 0.38;
            fruitX[i] = x + Math.cos(angle) * r;
            fruitY[i] = y - size * 0.15 + Math.sin(angle) * r * 0.6;
            fruitR[i] = 3.5 + rng.nextDouble() * 2.5;
        }
    }

    @Override
    public void render(GraphicsContext gc) {
        if (!isAlive) return;
        double s = size;

        // Shadow gốc cây
        gc.setFill(Color.web("#000000", 0.15));
        gc.fillOval(x - s * 0.4, y + s * 0.6, s * 0.8, s * 0.22);

        // Thân cây (gradient nâu)
        RadialGradient trunk = new RadialGradient(
                0, 0, x - s * 0.06, y + s * 0.2, s * 0.14,
                false, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.web("#8b5c1e")),
                new Stop(0.5, Color.web("#6b3d0e")),
                new Stop(1.0, Color.web("#3d2006")));
        gc.setFill(trunk);
        gc.fillRoundRect(x - s * 0.15, y, s * 0.3, s * 0.65, 4, 4);

        // Rễ nhỏ
        gc.setFill(Color.web("#5a3010"));
        gc.fillRoundRect(x - s * 0.28, y + s * 0.55, s * 0.14, s * 0.12, 3, 3);
        gc.fillRoundRect(x + s * 0.14, y + s * 0.55, s * 0.14, s * 0.12, 3, 3);

        // Tán lá (3 lớp tạo chiều sâu)
        // Lớp ngoài tối
        gc.setFill(Color.web("#2e6b18", 0.8));
        gc.fillOval(x - s * 0.58, y - s * 0.5, s * 1.16, s * 0.75);

        // Lớp chính gradient
        RadialGradient leaf = new RadialGradient(
                0, 0, x - s * 0.1, y - s * 0.35, s * 0.52,
                false, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.web("#6ec83a")),
                new Stop(0.55, Color.web("#4aaa22")),
                new Stop(1.0, Color.web("#2d7810")));
        gc.setFill(leaf);
        gc.fillOval(x - s * 0.52, y - s * 0.55, s * 1.04, s * 0.72);

        // Điểm sáng trên tán
        gc.setFill(Color.web("#90e040", 0.3));
        gc.fillOval(x - s * 0.3, y - s * 0.55, s * 0.45, s * 0.28);

        // Vẽ quả táo đỏ + cuống
        for (int i = 0; i < FRUIT_COUNT; i++) {
            double fx = fruitX[i];
            double fy = fruitY[i];
            double fr = fruitR[i];

            // Cuống quả
            gc.setStroke(Color.web("#4a2a08"));
            gc.setLineWidth(1);
            gc.strokeLine(fx, fy - fr, fx, fy - fr - 4);

            // Quả (gradient tròn)
            RadialGradient fruit = new RadialGradient(
                    0, 0, fx - fr * 0.28, fy - fr * 0.3, fr * 0.75,
                    false, CycleMethod.NO_CYCLE,
                    new Stop(0.0, Color.web("#ff6060")),
                    new Stop(0.6, Color.web("#d42020")),
                    new Stop(1.0, Color.web("#8a1010")));
            gc.setFill(fruit);
            gc.fillOval(fx - fr, fy - fr, fr * 2, fr * 2);

            // Highlight quả
            gc.setFill(Color.web("#ffffff", 0.4));
            gc.fillOval(fx - fr * 0.55, fy - fr * 0.6, fr * 0.5, fr * 0.38);
        }
        gc.setLineWidth(1);
    }
}
