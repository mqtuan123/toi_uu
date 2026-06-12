package com.wildlife.view;

import com.wildlife.app.Config;
import com.wildlife.model.animal.Animal;
import com.wildlife.model.base.Entity;
import com.wildlife.model.environment.WorldMap;
import com.wildlife.model.environment.Zone;
import com.wildlife.model.enums.Season;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

import java.util.Random;

/**
 * Đảm nhiệm việc vẽ (render) bản đồ và thực thể.
 * Đồ họa 2D nâng cao: gradient terrain, weather overlay, particle snow/leaf, HP bar đẹp.
 */
public class GameView extends Canvas {
    private GraphicsContext gc;

    // HP Bar
    private static final double HP_BAR_WIDTH  = 34;
    private static final double HP_BAR_HEIGHT = 5;
    private static final double HP_BAR_OFFSET = 10;

    // Particle (tuyết mùa đông / lá mùa thu)
    private static final int PARTICLE_COUNT = 60;
    private final double[] ptX = new double[PARTICLE_COUNT];
    private final double[] ptY = new double[PARTICLE_COUNT];
    private final double[] ptR = new double[PARTICLE_COUNT];
    private final double[] ptSpeed = new double[PARTICLE_COUNT];
    private final double[] ptDrift = new double[PARTICLE_COUNT];

    private final Random rng = new Random();
    private Season lastSeason = null;
    private WorldMap worldMap; // tham chiếu để click lookup

    public GameView() {
        super(Config.MAP_WIDTH, Config.MAP_HEIGHT);
        this.gc = this.getGraphicsContext2D();
        initParticles(Season.SPRING);
        setupClickHandler();
    }

    /** Gọi từ GameController sau khi khởi tạo map. */
    public void setWorldMap(WorldMap map) {
        this.worldMap = map;
    }

    private void setupClickHandler() {
        this.setOnMouseClicked(e -> {
            if (worldMap == null) return;
            double mx = e.getX(), my = e.getY();
            // Tìm Animal gần nhất trong vòng size của nó
            worldMap.getEntities().stream()
                .filter(en -> en instanceof Animal && en.isAlive())
                .map(en -> (Animal) en)
                .filter(a -> Math.hypot(a.getX() - mx, a.getY() - my) < a.getSize())
                .findFirst()
                .ifPresent(this::showInfoPopup);
        });
    }

    private void showInfoPopup(Animal a) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(
                javafx.scene.control.Alert.AlertType.INFORMATION);
        alert.setTitle("Thông tin cá thể");
        alert.setHeaderText(a.getClass().getSimpleName());

        double hpPct     = a.getHealth()    / a.getMaxHealth()    * 100;
        double hungerPct = a.getHunger()    / Config.MAX_HUNGER   * 100;
        double thirstPct = a.getThirst()    / Config.MAX_THIRST   * 100;

        String hpBar     = progressBar(hpPct);
        String hungerBar = progressBar(hungerPct);
        String thirstBar = progressBar(thirstPct);

        alert.setContentText(String.format(
            "❤  HP:     %s  %.0f / %.0f%n" +
            "🍖 Đói:   %s  %.0f%%%n" +
            "💧 Khát:  %s  %.0f%%%n" +
            "⚡ Trạng thái: %s%n" +
            "📍 Vị trí: (%.0f, %.0f)",
            hpBar, a.getHealth(), a.getMaxHealth(),
            hungerBar, hungerPct,
            thirstBar, thirstPct,
            a.getState(),
            a.getX(), a.getY()
        ));
        alert.getDialogPane().setStyle(
            "-fx-font-family: 'Courier New'; -fx-font-size: 13px;"
        );
        alert.show();
    }

    private String progressBar(double pct) {
        int filled = (int)(pct / 10);
        int empty  = 10 - filled;
        return "█".repeat(Math.max(0, filled)) + "░".repeat(Math.max(0, empty));
    }

    private void initParticles(Season season) {
        for (int i = 0; i < PARTICLE_COUNT; i++) {
            ptX[i]     = rng.nextDouble() * Config.MAP_WIDTH;
            ptY[i]     = rng.nextDouble() * Config.MAP_HEIGHT;
            ptR[i]     = 1.5 + rng.nextDouble() * 3;
            ptSpeed[i] = 0.4 + rng.nextDouble() * 0.8;
            ptDrift[i] = -0.3 + rng.nextDouble() * 0.6;
        }
        lastSeason = season;
    }

    private void updateParticles() {
        for (int i = 0; i < PARTICLE_COUNT; i++) {
            ptY[i] += ptSpeed[i];
            ptX[i] += ptDrift[i];
            if (ptY[i] > Config.MAP_HEIGHT + 10) {
                ptY[i] = -8;
                ptX[i] = rng.nextDouble() * Config.MAP_WIDTH;
            }
            if (ptX[i] < 0) ptX[i] = Config.MAP_WIDTH;
            if (ptX[i] > Config.MAP_WIDTH) ptX[i] = 0;
        }
    }

    public void render(WorldMap map) {
        Season season = map.getCurrentSeason();
        if (lastSeason != season) initParticles(season);

        // --- Nền gradient theo mùa ---
        drawSeasonBackground(season);

        // --- Vẽ các zone ---
        for (Zone zone : map.getZones()) {
            zone.render(gc);
        }

        // --- Overlay ánh sáng mùa (vignette nhẹ) ---
        drawSeasonOverlay(season);

        // --- Render thực thể ---
        for (Entity e : map.getEntities()) {
            e.render(gc);
            if (e instanceof Animal && e.isAlive()) {
                renderHealthBar(gc, (Animal) e);
            }
        }

        // --- Particle (tuyết / lá) ---
        if (season == Season.WINTER || season == Season.AUTUMN) {
            updateParticles();
            drawParticles(season);
        }

        // --- Tên mùa góc trên phải ---
        drawSeasonLabel(season);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Nền gradient toàn màn hình
    // ─────────────────────────────────────────────────────────────────────────
    private void drawSeasonBackground(Season season) {
        String top, bot;
        switch (season) {
            case SPRING: top = "#c8f0a0"; bot = "#80cc55"; break;
            case SUMMER: top = "#b8e890"; bot = "#60b835"; break;
            case AUTUMN: top = "#e8c890"; bot = "#c08840"; break;
            default:     top = "#dce8f0"; bot = "#a8c4d8"; break; // WINTER
        }
        LinearGradient bg = new LinearGradient(
                0, 0, 0, Config.MAP_HEIGHT, false, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web(top)), new Stop(1, Color.web(bot)));
        gc.setFill(bg);
        gc.fillRect(0, 0, getWidth(), getHeight());
    }

    // Overlay mờ viền màn hình (vignette) + tint màu mùa
    private void drawSeasonOverlay(Season season) {
        // Vignette tối góc
        LinearGradient vigTop = new LinearGradient(
                0, 0, 0, Config.MAP_HEIGHT * 0.18, false, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#000000", 0.18)), new Stop(1, Color.web("#000000", 0)));
        gc.setFill(vigTop);
        gc.fillRect(0, 0, getWidth(), Config.MAP_HEIGHT * 0.18);

        LinearGradient vigBot = new LinearGradient(
                0, Config.MAP_HEIGHT * 0.82, 0, Config.MAP_HEIGHT, false, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#000000", 0)), new Stop(1, Color.web("#000000", 0.18)));
        gc.setFill(vigBot);
        gc.fillRect(0, Config.MAP_HEIGHT * 0.82, getWidth(), Config.MAP_HEIGHT * 0.18);

        // Mùa đông: phủ lớp trắng mờ toàn bộ
        if (season == Season.WINTER) {
            gc.setFill(Color.web("#e8f4ff", 0.15));
            gc.fillRect(0, 0, getWidth(), getHeight());
        }
        // Mùa thu: tint vàng cam nhẹ
        if (season == Season.AUTUMN) {
            gc.setFill(Color.web("#ff8800", 0.06));
            gc.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Particle: tuyết (mùa đông) & lá vàng (mùa thu)
    // ─────────────────────────────────────────────────────────────────────────
    private void drawParticles(Season season) {
        for (int i = 0; i < PARTICLE_COUNT; i++) {
            double r = ptR[i];
            if (season == Season.WINTER) {
                // Bông tuyết trắng
                gc.setFill(Color.web("#e8f4ff", 0.75));
                gc.fillOval(ptX[i] - r, ptY[i] - r, r * 2, r * 2);
                gc.setFill(Color.web("#ffffff", 0.5));
                gc.fillOval(ptX[i] - r * 0.5, ptY[i] - r * 0.5, r, r);
            } else {
                // Lá thu vàng / đỏ
                String[] leafColors = {"#e8a020", "#d04810", "#f0c030", "#c83020"};
                gc.setFill(Color.web(leafColors[i % leafColors.length], 0.7));
                // Lá hình elip nghiêng nhỏ
                gc.save();
                gc.translate(ptX[i], ptY[i]);
                gc.rotate(ptDrift[i] * 60);
                gc.fillOval(-r, -r * 0.55, r * 2, r * 1.1);
                gc.restore();
            }
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Nhãn mùa
    // ─────────────────────────────────────────────────────────────────────────
    private void drawSeasonLabel(Season season) {
        String label;
        String color;
        switch (season) {
            case SPRING: label = "🌸 Mùa Xuân"; color = "#2d7a10"; break;
            case SUMMER: label = "☀️ Mùa Hè";  color = "#b06010"; break;
            case AUTUMN: label = "🍂 Mùa Thu";  color = "#8b3a08"; break;
            default:     label = "❄️ Mùa Đông"; color = "#2060a0"; break;
        }
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        gc.setTextAlign(TextAlignment.RIGHT);
        // Shadow
        gc.setFill(Color.web("#000000", 0.3));
        gc.fillText(label, getWidth() - 11, 23);
        // Chữ
        gc.setFill(Color.web(color));
        gc.fillText(label, getWidth() - 12, 22);
        gc.setTextAlign(TextAlignment.LEFT);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // HP Bar nâng cao: viền bo tròn, gradient, icon ❤
    // ─────────────────────────────────────────────────────────────────────────
    private void renderHealthBar(GraphicsContext gc, Animal animal) {
        double hpRatio = Math.max(0, Math.min(1, animal.getHealth() / animal.getMaxHealth()));

        double barX = animal.getX() - HP_BAR_WIDTH / 2;
        double barY = animal.getY() - animal.getSize() / 2 - HP_BAR_OFFSET - HP_BAR_HEIGHT;

        // Nền bar (xám đậm, bo góc)
        gc.setFill(Color.web("#1a1a1a", 0.72));
        gc.fillRoundRect(barX - 1, barY - 1, HP_BAR_WIDTH + 2, HP_BAR_HEIGHT + 2, 4, 4);

        // Track (nền trong hơi sáng)
        gc.setFill(Color.web("#404040", 0.6));
        gc.fillRoundRect(barX, barY, HP_BAR_WIDTH, HP_BAR_HEIGHT, 3, 3);

        // Gradient thanh máu
        if (hpRatio > 0) {
            String c0, c1;
            if (hpRatio > 0.6)      { c0 = "#52e040"; c1 = "#28a018"; }
            else if (hpRatio > 0.3) { c0 = "#ffd040"; c1 = "#e08800"; }
            else                    { c0 = "#ff5040"; c1 = "#c01010"; }

            LinearGradient bar = new LinearGradient(
                    barX, barY, barX, barY + HP_BAR_HEIGHT, false, CycleMethod.NO_CYCLE,
                    new Stop(0, Color.web(c0)), new Stop(1, Color.web(c1)));
            gc.setFill(bar);
            gc.fillRoundRect(barX, barY, HP_BAR_WIDTH * hpRatio, HP_BAR_HEIGHT, 3, 3);

            // Shine trên thanh máu
            gc.setFill(Color.web("#ffffff", 0.25));
            gc.fillRoundRect(barX + 1, barY + 0.5, HP_BAR_WIDTH * hpRatio - 2, HP_BAR_HEIGHT * 0.45, 2, 2);
        }

        // Viền ngoài
        gc.setStroke(Color.web("#000000", 0.55));
        gc.setLineWidth(0.8);
        gc.strokeRoundRect(barX - 1, barY - 1, HP_BAR_WIDTH + 2, HP_BAR_HEIGHT + 2, 4, 4);
        gc.setLineWidth(1);
    }
}
