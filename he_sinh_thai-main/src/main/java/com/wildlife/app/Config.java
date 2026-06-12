package com.wildlife.app;

/**
 * Chứa các cấu hình mặc định của game.
 */
public class Config {
    public static final int WINDOW_WIDTH = 1024;
    public static final int WINDOW_HEIGHT = 768;
    
    // UI Panel dimensions
    public static final int CONTROL_PANEL_WIDTH = 200;
    public static final int HUD_HEIGHT = 50;
    
    // Map dimensions
    public static final int MAP_WIDTH = WINDOW_WIDTH - CONTROL_PANEL_WIDTH;
    public static final int MAP_HEIGHT = WINDOW_HEIGHT - HUD_HEIGHT;

    public static final int FPS = 60;
    
    // System balancing
    public static final double MAX_HEALTH = 100.0;
    public static final double MAX_HUNGER = 100.0;
    public static final double MAX_THIRST = 100.0;
    public static final double HUNGER_RATE = 0.05; // Mức độ đói tăng lên mỗi frame
    public static final double THIRST_RATE = 0.08;
    public static final double PLANT_REGROW_RATE = 0.02; // Mức độ mọc lại của cây cỏ

    // Health system
    public static final double HEALTH_REGEN_ON_EAT = 8.0;   // Máu hồi khi ăn thực vật
    public static final double HEALTH_REGEN_ON_HUNT = 20.0;  // Máu hồi khi ăn thịt (nhiều hơn)
    public static final double HEALTH_REGEN_ON_DRINK = 5.0;  // Máu hồi khi uống nước
    // Mất máu khi đói/khát ở mức nguy hiểm (đói > 80 hoặc khát > 80)
    public static final double HEALTH_DECAY_STARVING  = 0.04; // Mất máu mỗi frame khi đói nặng
    public static final double HEALTH_DECAY_DEHYDRATED = 0.06; // Mất máu mỗi frame khi khát nặng

    // Tốc độ simulation (thay đổi được qua ControlPanel)
    public static double SPEED_MULTIPLIER = 1.0; // 0.5 / 1.0 / 2.0 / 4.0

    public static final double VISION_RANGE_DEFAULT = 150.0;
}
