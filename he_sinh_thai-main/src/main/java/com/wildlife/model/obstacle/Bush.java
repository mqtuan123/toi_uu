package com.wildlife.model.obstacle;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;

public class Bush extends Obstacle {

    private final double[] blobX, blobY, blobR; // các búi tròn tạo nên bụi cây
    private static final int BLOB_COUNT = 5;

    public Bush(double x, double y) {
        super(x, y, 20);
        java.util.Random rng = new java.util.Random((long)(x * 53 + y * 29));
        blobX = new double[BLOB_COUNT];
        blobY = new double[BLOB_COUNT];
        blobR = new double[BLOB_COUNT];
        // Blob trung tâm lớn nhất
        blobX[0] = x; blobY[0] = y; blobR[0] = size * 0.55;
        for (int i = 1; i < BLOB_COUNT; i++) {
            double angle = rng.nextDouble() * Math.PI * 2;
            double dist  = size * (0.2 + rng.nextDouble() * 0.3);
            blobX[i] = x + Math.cos(angle) * dist;
            blobY[i] = y + Math.sin(angle) * dist * 0.65;
            blobR[i] = size * (0.3 + rng.nextDouble() * 0.2);
        }
    }

    @Override
    public void render(GraphicsContext gc) {
        if (!isAlive) return;

        // Shadow
        gc.setFill(Color.web("#000000", 0.16));
        gc.fillOval(x - size * 0.6, y + size * 0.28, size * 1.2, size * 0.24);

        // Lớp tối ngoài cùng (bóng sâu)
        gc.setFill(Color.web("#1a5010", 0.7));
        for (int i = 0; i < BLOB_COUNT; i++) {
            gc.fillOval(blobX[i] - blobR[i] + 2, blobY[i] - blobR[i] + 3, blobR[i] * 2, blobR[i] * 2);
        }

        // Lớp chính mỗi blob (gradient)
        for (int i = 0; i < BLOB_COUNT; i++) {
            RadialGradient g = new RadialGradient(
                    0, 0,
                    blobX[i] - blobR[i] * 0.2, blobY[i] - blobR[i] * 0.25,
                    blobR[i] * 1.1,
                    false, CycleMethod.NO_CYCLE,
                    new Stop(0.0, Color.web("#5fc030")),
                    new Stop(0.6, Color.web("#378018")),
                    new Stop(1.0, Color.web("#1e5008")));
            gc.setFill(g);
            gc.fillOval(blobX[i] - blobR[i], blobY[i] - blobR[i], blobR[i] * 2, blobR[i] * 2);
        }

        // Highlight nhỏ trên từng blob
        gc.setFill(Color.web("#a0e860", 0.28));
        for (int i = 0; i < BLOB_COUNT; i++) {
            double hr = blobR[i] * 0.42;
            gc.fillOval(blobX[i] - hr * 0.8, blobY[i] - blobR[i] * 0.55, hr, hr * 0.55);
        }

        // Vài chấm quả mọng đỏ
        gc.setFill(Color.web("#cc2020"));
        double[][] berries = {{x - size*0.12, y - size*0.1}, {x + size*0.15, y - size*0.22}, {x + size*0.05, y + size*0.08}};
        for (double[] b : berries) {
            gc.fillOval(b[0], b[1], 4, 4);
            gc.setFill(Color.web("#ff6060", 0.5));
            gc.fillOval(b[0] + 0.5, b[1] + 0.5, 2, 2);
            gc.setFill(Color.web("#cc2020"));
        }
    }
}
