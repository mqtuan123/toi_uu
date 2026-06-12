package com.wildlife.model.plant;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.Random;

public class Grass extends Plant {

    // Vị trí các ngọn cỏ trong cụm (tính tương đối)
    private final double[] bladeX, bladeY, bladeH, bladeAngle;
    private static final int BLADE_COUNT = 7;

    public Grass(double x, double y) {
        super(x, y, 10, 30);
        Random rng = new Random((long)(x * 1000 + y));
        bladeX     = new double[BLADE_COUNT];
        bladeY     = new double[BLADE_COUNT];
        bladeH     = new double[BLADE_COUNT];
        bladeAngle = new double[BLADE_COUNT];
        for (int i = 0; i < BLADE_COUNT; i++) {
            bladeX[i]     = (rng.nextDouble() - 0.5) * size * 1.6;
            bladeY[i]     = (rng.nextDouble() - 0.5) * size * 0.6;
            bladeH[i]     = size * (0.55 + rng.nextDouble() * 0.7);
            bladeAngle[i] = -0.5 + rng.nextDouble() * 1.0;
        }
    }

    @Override
    public void render(GraphicsContext gc) {
        if (!isAlive) return;

        for (int i = 0; i < BLADE_COUNT; i++) {
            double bx  = x + bladeX[i];
            double by  = y + bladeY[i];
            double bh  = bladeH[i];
            double ang = bladeAngle[i];

            double tipX = bx + Math.sin(ang) * bh;
            double tipY = by - bh;

            // Cuống tối
            gc.setStroke(Color.web("#3a8020", 0.9));
            gc.setLineWidth(1.8);
            gc.strokeLine(bx, by, (bx + tipX) / 2, (by + tipY) / 2 + bh * 0.1);

            // Ngọn sáng
            gc.setStroke(Color.web("#6ec840", 0.85));
            gc.setLineWidth(1.1);
            gc.strokeLine((bx + tipX) / 2, (by + tipY) / 2 + bh * 0.1, tipX, tipY);
        }
        gc.setLineWidth(1);
    }
}
