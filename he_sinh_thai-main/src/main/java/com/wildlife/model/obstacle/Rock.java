package com.wildlife.model.obstacle;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;

public class Rock extends Obstacle {

    private final double[] px, py; // điểm đa giác cố định

    public Rock(double x, double y) {
        super(x, y, 30);
        // 7 điểm ngẫu nhiên nhưng seed cố định theo vị trí
        java.util.Random rng = new java.util.Random((long)(x * 73 + y * 37));
        int n = 7;
        px = new double[n];
        py = new double[n];
        for (int i = 0; i < n; i++) {
            double angle = 2 * Math.PI * i / n;
            double r = size * (0.38 + rng.nextDouble() * 0.18);
            px[i] = x + Math.cos(angle) * r;
            py[i] = y + Math.sin(angle) * r * 0.62; // dẹt theo chiều ngang
        }
    }

    @Override
    public void render(GraphicsContext gc) {
        if (!isAlive) return;

        // Shadow dài hơn
        gc.setFill(Color.web("#000000", 0.2));
        gc.fillOval(x - size * 0.55, y + size * 0.22, size * 1.1, size * 0.28);

        // Thân đá (gradient ngang sáng → tối)
        LinearGradient stone = new LinearGradient(
                x - size * 0.5, 0, x + size * 0.5, 0, false, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.web("#a0a0a8")),
                new Stop(0.4, Color.web("#c8c8d0")),
                new Stop(1.0, Color.web("#606068")));
        gc.setFill(stone);
        gc.fillPolygon(px, py, px.length);

        // Viền đá tối
        gc.setStroke(Color.web("#404048"));
        gc.setLineWidth(1.2);
        gc.strokePolygon(px, py, px.length);

        // Highlight nhỏ trên mặt đá
        gc.setFill(Color.web("#e8e8f0", 0.45));
        gc.fillOval(x - size * 0.22, y - size * 0.28, size * 0.32, size * 0.18);

        // Vết nứt mờ
        gc.setStroke(Color.web("#505058", 0.5));
        gc.setLineWidth(0.8);
        gc.strokeLine(x - size * 0.05, y - size * 0.18, x + size * 0.12, y + size * 0.08);
        gc.strokeLine(x - size * 0.12, y + size * 0.04, x - size * 0.04, y + size * 0.18);
        gc.setLineWidth(1);
    }
}
