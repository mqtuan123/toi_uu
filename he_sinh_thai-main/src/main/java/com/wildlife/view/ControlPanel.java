package com.wildlife.view;

import com.wildlife.app.Config;
import com.wildlife.controller.GameController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Bảng điều khiển — thêm/bớt thực thể, đổi mùa, speed multiplier.
 */
public class ControlPanel extends VBox {
    private GameController controller;

    public ControlPanel(GameController controller) {
        this.controller = controller;
        this.setPrefWidth(Config.CONTROL_PANEL_WIDTH);
        this.setPadding(new Insets(12));
        this.setSpacing(8);
        this.setStyle("-fx-background-color: #1e2430; -fx-border-color: #2d3748; -fx-border-width: 0 1 0 0;");

        // ── Tiêu đề ─────────────────────────────────────────────────────────
        Label title = new Label("🌿 HỆ SINH THÁI");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        title.setTextFill(Color.web("#a8e6cf"));
        title.setMaxWidth(Double.MAX_VALUE);
        title.setAlignment(Pos.CENTER);

        // ── Chọn bản đồ ──────────────────────────────────────────────────
        Label mapTitle = sectionLabel("🗺 Bản Đồ");
        ComboBox<String> mapSelector = new ComboBox<>();
        mapSelector.getItems().addAll("Combined", "Grassland", "Forest", "Lake");
        mapSelector.setValue("Combined");
        mapSelector.setMaxWidth(Double.MAX_VALUE);
        mapSelector.setStyle("-fx-background-color: #2d3748; -fx-text-fill: white;");
        mapSelector.setOnAction(e -> controller.changeMap(mapSelector.getValue()));

        // ── Tốc độ simulation ────────────────────────────────────────────
        Label speedLabel = sectionLabel("⚡ Tốc Độ Simulation");
        HBox speedBox = new HBox(4);
        speedBox.setMaxWidth(Double.MAX_VALUE);
        String[] speedLabels = {"×0.5", "×1", "×2", "×4"};
        double[] speedVals   = {0.5,    1.0,  2.0,  4.0};
        ToggleGroup speedGroup = new ToggleGroup();
        for (int i = 0; i < speedLabels.length; i++) {
            ToggleButton tb = new ToggleButton(speedLabels[i]);
            final double val = speedVals[i];
            tb.setToggleGroup(speedGroup);
            tb.setSelected(val == 1.0);
            tb.setMaxWidth(Double.MAX_VALUE);
            HBox.setHgrow(tb, Priority.ALWAYS);
            tb.setStyle(toggleStyle(val == 1.0));
            tb.selectedProperty().addListener((obs, wasSelected, isSelected) -> {
                tb.setStyle(toggleStyle(isSelected));
                if (isSelected) Config.SPEED_MULTIPLIER = val;
            });
            speedBox.getChildren().add(tb);
        }

        // ── Động vật ─────────────────────────────────────────────────────
        Label animalLabel = sectionLabel("🐾 Thêm Động Vật");
        Button btnRabbit   = btn("🐰 Thỏ",    "#8fbc8f", () -> controller.spawnAnimal("rabbit"));
        Button btnDeer     = btn("🦌 Nai",    "#cd9b5a", () -> controller.spawnAnimal("deer"));
        Button btnWolf     = btn("🐺 Sói",    "#888888", () -> controller.spawnAnimal("wolf"));
        Button btnTiger    = btn("🐯 Hổ",     "#e07820", () -> controller.spawnAnimal("tiger"));
        Button btnElephant = btn("🐘 Voi",    "#778899", () -> controller.spawnAnimal("elephant"));

        // ── Thực vật ─────────────────────────────────────────────────────
        Label plantLabel = sectionLabel("🌱 Thêm Thực Vật");
        Button btnGrass = btn("🌿 Cỏ",   "#4caf50", () -> controller.spawnPlant("grass"));
        Button btnTree  = btn("🌳 Cây",  "#2e7d32", () -> controller.spawnPlant("tree"));

        // ── Vật cản ──────────────────────────────────────────────────────
        Label obstLabel = sectionLabel("🪨 Thêm Vật Cản");
        Button btnRock = btn("🪨 Đá",      "#9e9e9e", () -> controller.spawnObstacle("rock"));
        Button btnBush = btn("🌵 Bụi cây", "#388e3c", () -> controller.spawnObstacle("bush"));

        // ── Điều khiển ───────────────────────────────────────────────────
        Label ctrlLabel = sectionLabel("⚙ Điều Khiển");
        Button btnSeason = btn("🍂 Đổi Mùa",     "#ff9800", () -> controller.nextSeason());
        Button btnPause  = btn("⏸ Pause / Resume", "#607d8b", () -> controller.togglePause());

        // ── Ghép UI ──────────────────────────────────────────────────────
        this.getChildren().addAll(
            title,
            sep(),
            mapTitle, mapSelector,
            sep(),
            speedLabel, speedBox,
            sep(),
            animalLabel, btnRabbit, btnDeer, btnWolf, btnTiger, btnElephant,
            sep(),
            plantLabel, btnGrass, btnTree,
            sep(),
            obstLabel, btnRock, btnBush,
            sep(),
            ctrlLabel, btnSeason, btnPause
        );
    }

    // ── Helpers ──────────────────────────────────────────────────────────────
    private Label sectionLabel(String text) {
        Label l = new Label(text);
        l.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 11));
        l.setTextFill(Color.web("#718096"));
        l.setPadding(new Insets(4, 0, 0, 0));
        return l;
    }

    private Button btn(String text, String hex, Runnable action) {
        Button b = new Button(text);
        b.setMaxWidth(Double.MAX_VALUE);
        b.setStyle(
            "-fx-background-color: " + hex + "33; " +
            "-fx-text-fill: #e2e8f0; " +
            "-fx-border-color: " + hex + "88; " +
            "-fx-border-radius: 5; -fx-background-radius: 5; " +
            "-fx-cursor: hand;"
        );
        b.setOnMouseEntered(e -> b.setStyle(
            "-fx-background-color: " + hex + "66; " +
            "-fx-text-fill: white; " +
            "-fx-border-color: " + hex + "; " +
            "-fx-border-radius: 5; -fx-background-radius: 5; " +
            "-fx-cursor: hand;"
        ));
        b.setOnMouseExited(e -> b.setStyle(
            "-fx-background-color: " + hex + "33; " +
            "-fx-text-fill: #e2e8f0; " +
            "-fx-border-color: " + hex + "88; " +
            "-fx-border-radius: 5; -fx-background-radius: 5; " +
            "-fx-cursor: hand;"
        ));
        b.setOnAction(e -> action.run());
        return b;
    }

    private String toggleStyle(boolean active) {
        return active
            ? "-fx-background-color: #4299e1; -fx-text-fill: white; -fx-background-radius: 4; -fx-border-radius: 4;"
            : "-fx-background-color: #2d3748; -fx-text-fill: #a0aec0; -fx-background-radius: 4; -fx-border-radius: 4;";
    }

    private Separator sep() {
        Separator s = new Separator();
        s.setStyle("-fx-border-color: #2d3748;");
        return s;
    }
}
