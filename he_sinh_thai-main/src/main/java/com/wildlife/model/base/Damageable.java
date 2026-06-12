package com.wildlife.model.base;

/**
 * Interface cho các thực thể có thể nhận sát thương và bị phá hủy.
 * Áp dụng cho: Animal, Rock, Bush.
 * Giải quyết vấn đề HP bar Voi bằng cách bắt buộc khai báo getMaxHealth().
 */
public interface Damageable {

    /** Nhận sát thương, giảm HP. */
    void takeDamage(double amount);

    /** HP hiện tại. */
    double getHealth();

    /**
     * HP tối đa. Mỗi class tự khai báo — không hardcode trong GameView.
     * Elephant trả về 500, Animal thường trả về Config.MAX_HEALTH.
     */
    double getMaxHealth();

    /** Còn sống hay không. */
    boolean isAlive();
}
