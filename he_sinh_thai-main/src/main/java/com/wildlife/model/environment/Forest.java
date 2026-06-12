package com.wildlife.model.environment;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;

import java.util.Random;

public class Forest extends Zone {

    private static final int TREE_COUNT = 28;
    private final double[] treeX, treeY, treeR, trunkW, trunkH;
    // Biến thể màu tán lá (xen kẽ sáng/tối)
    private final boolean[] darkTree;

    public Forest(double x, double y, double width, double height) {
        super(x, y, width, height);
        treeX  = new double[TREE_COUNT];
        treeY  = new double[TREE_COUNT];
        treeR  = new double[TREE_COUNT];
        trunkW = new double[TREE_COUNT];
        trunkH = new double[TREE_COUNT];
        darkTree = new boolean[TREE_COUNT];
        Random rng = new Random(7);
        for (int i = 0; i < TREE_COUNT; i++) {
            treeR[i]  = 18 + rng.nextDouble() * 14;   // bán kính tán 18-32
            treeX[i]  = x + treeR[i] + rng.nextDouble() * (width  - 2 * treeR[i]);
            treeY[i]  = y + treeR[i] + rng.nextDouble() * (height - 2 * treeR[i]);
            trunkW[i] = 4 + rng.nextDouble() * 4;
            trunkH[i] = 10 + rng.nextDouble() * 8;
            darkTree[i] = rng.nextBoolean();
        }
    }

    @Override
    public void render(GraphicsContext gc) {
        // --- Nền rừng tối ---
        LinearGradient bg = new LinearGradient(
                x, y, x + width, y + height, false, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.web("#2a4a1e")),
                new Stop(1.0, Color.web("#1e3614")));
        gc.setFill(bg);
        gc.fillRect(x, y, width, height);

        // --- Lớp lá rụng trên nền (chấm nhỏ ngẫu nhiên) ---
        gc.setFill(Color.web("#3d6b28", 0.5));
        Random rng = new Random(13);
        for (int i = 0; i < 60; i++) {
            double lx = x + rng.nextDouble() * width;
            double ly = y + rng.nextDouble() * height;
            double lr = 2 + rng.nextDouble() * 4;
            gc.fillOval(lx - lr, ly - lr, lr * 2, lr * 2);
        }

        // --- Vẽ từng cây (shadow → thân → tán) ---
        for (int i = 0; i < TREE_COUNT; i++) {
            double tx = treeX[i];
            double ty = treeY[i];
            double tr = treeR[i];
            double tw = trunkW[i];
            double th = trunkH[i];

            // Shadow dưới tán (elipse tối, mờ)
            gc.setFill(Color.web("#000000", 0.18));
            gc.fillOval(tx - tr * 0.8, ty - tr * 0.3 + th * 0.5, tr * 1.6, tr * 0.55);

            // Thân cây
            LinearGradient trunk = new LinearGradient(
                    tx - tw / 2, 0, tx + tw / 2, 0, false, CycleMethod.NO_CYCLE,
                    new Stop(0, Color.web("#3d2206")),
                    new Stop(0.4, Color.web("#7a4510")),
                    new Stop(1, Color.web("#3d2206")));
            gc.setFill(trunk);
            gc.fillRoundRect(tx - tw / 2, ty, tw, th, 3, 3);

            // Tán chính (màu xanh đậm/sáng xen kẽ)
            String baseLeaf = darkTree[i] ? "#2d5a1b" : "#3d7a26";
            String lightLeaf = darkTree[i] ? "#3d7a26" : "#52a334";
            RadialGradient leaf = new RadialGradient(
                    0, 0,
                    tx - tr * 0.15, ty - tr * 0.2,
                    tr * 1.1,
                    false, CycleMethod.NO_CYCLE,
                    new Stop(0.0, Color.web(lightLeaf)),
                    new Stop(0.7, Color.web(baseLeaf)),
                    new Stop(1.0, Color.web("#1e3614")));
            gc.setFill(leaf);
            gc.fillOval(tx - tr, ty - tr, tr * 2, tr * 2);

            // Highlight nhỏ (điểm sáng trên tán)
            gc.setFill(Color.web("#a8e060", 0.25));
            gc.fillOval(tx - tr * 0.45, ty - tr * 0.55, tr * 0.6, tr * 0.4);
        }
    }
}
