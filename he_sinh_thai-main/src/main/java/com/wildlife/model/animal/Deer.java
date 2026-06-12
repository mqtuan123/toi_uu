package com.wildlife.model.animal;

import com.wildlife.strategy.ScaredStrategy;
import com.wildlife.app.Config;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;

public class Deer extends Animal {

    public Deer(double x, double y) {
        super(x, y, 20, 2.2);
        this.visionRange = 150;
        this.setStrategy(new ScaredStrategy());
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
        gc.setFill(Color.web("#000000", 0.18));
        gc.fillOval(x - s * 0.55, y + s * 0.4, s * 1.1, s * 0.24);

        // Chân (4 chân mảnh)
        gc.setFill(Color.web("#8b5e2a"));
        gc.fillRoundRect(x - s * 0.32, y + s * 0.28, s * 0.13, s * 0.48, 3, 3);
        gc.fillRoundRect(x - s * 0.12, y + s * 0.28, s * 0.13, s * 0.48, 3, 3);
        gc.fillRoundRect(x + s * 0.08,  y + s * 0.28, s * 0.13, s * 0.48, 3, 3);
        gc.fillRoundRect(x + s * 0.28,  y + s * 0.28, s * 0.13, s * 0.48, 3, 3);
        // Móng đen
        gc.setFill(Color.web("#222222"));
        for (double lx : new double[]{ x - s*0.32, x - s*0.12, x + s*0.08, x + s*0.28 }) {
            gc.fillRoundRect(lx, y + s * 0.72, s * 0.13, s * 0.07, 2, 2);
        }

        // Thân
        RadialGradient body = new RadialGradient(
                0, 0, x - s * 0.05, y - s * 0.05, s * 0.58,
                false, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.web("#e8935a")),
                new Stop(0.6, Color.web("#c47830")),
                new Stop(1.0, Color.web("#8b5520")));
        gc.setFill(body);
        gc.fillOval(x - s * 0.5, y - s * 0.35, s * 1.0, s * 0.72);

        // Bụng trắng nhạt
        gc.setFill(Color.web("#f5dfc0", 0.6));
        gc.fillOval(x - s * 0.22, y - s * 0.1, s * 0.44, s * 0.38);

        // Cổ
        gc.setFill(Color.web("#c47830"));
        gc.fillOval(x - s * 0.52, y - s * 0.55, s * 0.35, s * 0.4);

        // Đầu
        RadialGradient head = new RadialGradient(
                0, 0, x - s * 0.44, y - s * 0.65, s * 0.3,
                false, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.web("#eda060")),
                new Stop(1.0, Color.web("#a06228")));
        gc.setFill(head);
        gc.fillOval(x - s * 0.65, y - s * 0.88, s * 0.52, s * 0.46);

        // Mõm
        gc.setFill(Color.web("#d4a070"));
        gc.fillOval(x - s * 0.66, y - s * 0.72, s * 0.28, s * 0.2);

        // Mũi đen
        gc.setFill(Color.web("#111111"));
        gc.fillOval(x - s * 0.63, y - s * 0.72, s * 0.09, s * 0.07);

        // Mắt đen + highlight
        gc.setFill(Color.web("#111111"));
        gc.fillOval(x - s * 0.54, y - s * 0.82, s * 0.13, s * 0.12);
        gc.setFill(Color.web("#ffffff", 0.75));
        gc.fillOval(x - s * 0.51, y - s * 0.8, s * 0.05, s * 0.05);

        // Tai
        gc.setFill(Color.web("#c47830"));
        gc.fillOval(x - s * 0.68, y - s * 0.95, s * 0.22, s * 0.3);
        gc.setFill(Color.web("#f5c8a0"));
        gc.fillOval(x - s * 0.64, y - s * 0.91, s * 0.14, s * 0.2);

        // Sừng (2 nhánh mỗi bên)
        gc.setStroke(Color.web("#6b3d10"));
        gc.setLineWidth(2.2);
        gc.strokeLine(x - s * 0.38, y - s * 0.88, x - s * 0.44, y - s * 1.22);
        gc.strokeLine(x - s * 0.44, y - s * 1.22, x - s * 0.55, y - s * 1.38);
        gc.strokeLine(x - s * 0.44, y - s * 1.08, x - s * 0.32, y - s * 1.28);
        // Sừng phải
        gc.strokeLine(x - s * 0.22, y - s * 0.88, x - s * 0.18, y - s * 1.22);
        gc.strokeLine(x - s * 0.18, y - s * 1.22, x - s * 0.08, y - s * 1.38);
        gc.strokeLine(x - s * 0.18, y - s * 1.08, x - s * 0.28, y - s * 1.26);
        gc.setLineWidth(1);

        // Đốm trắng trên lưng (đặc trưng hươu)
        gc.setFill(Color.web("#f5e8d0", 0.55));
        for (double[] dot : new double[][]{{x-s*0.1,y-s*0.18},{x+s*0.1,y-s*0.25},{x+s*0.25,y-s*0.1}}) {
            gc.fillOval(dot[0], dot[1], s * 0.1, s * 0.1);
        }
        applyStateOverlay(gc);
        if (facingLeft) gc.restore();
    }
}
