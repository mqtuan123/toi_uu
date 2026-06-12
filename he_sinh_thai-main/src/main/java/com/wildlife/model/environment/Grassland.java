package com.wildlife.model.environment;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;

import java.util.Random;

public class Grassland extends Zone {

    // Vị trí các cụm cỏ nhỏ được sinh ngẫu nhiên một lần duy nhất
    private final double[] grassX;
    private final double[] grassY;
    private final double[] grassH;   // chiều cao từng ngọn
    private final double[] grassAngle; // góc nghiêng
    private static final int GRASS_COUNT = 300;

    public Grassland(double x, double y, double width, double height) {
        super(x, y, width, height);
        Random rng = new Random(42); // seed cố định để mỗi lần render không bị lung lay
        grassX     = new double[GRASS_COUNT];
        grassY     = new double[GRASS_COUNT];
        grassH     = new double[GRASS_COUNT];
        grassAngle = new double[GRASS_COUNT];
        for (int i = 0; i < GRASS_COUNT; i++) {
            grassX[i]     = x + rng.nextDouble() * width;
            grassY[i]     = y + rng.nextDouble() * height;
            grassH[i]     = 5 + rng.nextDouble() * 7;  // 5–12 px
            grassAngle[i] = -0.4 + rng.nextDouble() * 0.8; // radians nghiêng nhẹ
        }
    }

    @Override
    public void render(GraphicsContext gc) {
        // --- Nền gradient xanh nhạt → xanh trung ---
        LinearGradient bg = new LinearGradient(
                x, y, x, y + height, false, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.web("#b8e6a0")),
                new Stop(1.0, Color.web("#7ec85c")));
        gc.setFill(bg);
        gc.fillRect(x, y, width, height);

        // --- Vân đất nhạt (horizontal stripes mờ) ---
        gc.setStroke(Color.web("#6abf4b", 0.18));
        gc.setLineWidth(1);
        for (double yy = y + 18; yy < y + height; yy += 18) {
            gc.strokeLine(x, yy, x + width, yy);
        }

        // --- Ngọn cỏ chi tiết ---
        gc.setLineWidth(1.2);
        for (int i = 0; i < GRASS_COUNT; i++) {
            double gx = grassX[i];
            double gy = grassY[i];
            double gh = grassH[i];
            double ang = grassAngle[i];

            double tipX = gx + Math.sin(ang) * gh;
            double tipY = gy - Math.cos(ang) * gh;

            // Cuống tối hơn, ngọn sáng hơn
            gc.setStroke(Color.web("#4a9e2f", 0.7));
            gc.strokeLine(gx, gy, gx + (tipX - gx) * 0.5, gy + (tipY - gy) * 0.5);
            gc.setStroke(Color.web("#82cc50", 0.85));
            gc.strokeLine(gx + (tipX - gx) * 0.5, gy + (tipY - gy) * 0.5, tipX, tipY);
        }
        gc.setLineWidth(1);
    }
}
