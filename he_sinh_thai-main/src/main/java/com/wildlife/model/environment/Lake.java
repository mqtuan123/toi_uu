package com.wildlife.model.environment;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;

import java.util.Random;

public class Lake extends Zone {

    private final double[] rippleX, rippleY, rippleR;
    private static final int RIPPLE_COUNT = 8;

    public Lake(double x, double y, double width, double height) {
        super(x, y, width, height);
        rippleX = new double[RIPPLE_COUNT];
        rippleY = new double[RIPPLE_COUNT];
        rippleR = new double[RIPPLE_COUNT];
        Random rng = new Random(99);
        for (int i = 0; i < RIPPLE_COUNT; i++) {
            rippleX[i] = x + 0.2 * width + rng.nextDouble() * 0.6 * width;
            rippleY[i] = y + 0.2 * height + rng.nextDouble() * 0.6 * height;
            rippleR[i] = 8 + rng.nextDouble() * 18;
        }
    }

    @Override
    public void render(GraphicsContext gc) {
        double cx = x + width / 2;
        double cy = y + height / 2;

        // Nền nước gradient từ xanh đậm giữa → xanh nhạt mép
        RadialGradient water = new RadialGradient(
                0, 0, cx, cy, Math.max(width, height) * 0.55,
                false, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.web("#1a78c2")),
                new Stop(0.6, Color.web("#2fa3e6")),
                new Stop(1.0, Color.web("#7dd4f8")));
        gc.setFill(water);
        gc.fillOval(x, y, width, height);

        // Viền bờ hồ (ánh sáng nhạt)
        gc.setStroke(Color.web("#a8e4ff", 0.5));
        gc.setLineWidth(3);
        gc.strokeOval(x + 2, y + 2, width - 4, height - 4);

        // Gợn sóng ellipse đồng tâm
        gc.setStroke(Color.web("#ffffff", 0.18));
        gc.setLineWidth(1);
        for (int i = 0; i < RIPPLE_COUNT; i++) {
            double rx = rippleX[i];
            double ry = rippleY[i];
            double rr = rippleR[i];
            gc.strokeOval(rx - rr, ry - rr * 0.45, rr * 2, rr * 0.9);
            gc.strokeOval(rx - rr * 0.55, ry - rr * 0.25, rr * 1.1, rr * 0.5);
        }

        // Highlight lớn (phản chiếu ánh sáng)
        gc.setFill(Color.web("#ffffff", 0.12));
        gc.fillOval(cx - width * 0.28, cy - height * 0.35, width * 0.35, height * 0.22);

        gc.setLineWidth(1);
    }
}
