package com.wildlife.model.obstacle;

import com.wildlife.model.base.Damageable;
import com.wildlife.model.base.Entity;

/**
 * Lớp trừu tượng cho mọi vật cản (Đá, Cây lớn...).
 * Implements Damageable để vật cản có thể bị phá hủy.
 */
public abstract class Obstacle extends Entity implements Damageable {
    protected double health;
    protected double maxHealth;

    public Obstacle(double x, double y, double size) {
        super(x, y, size);
        this.maxHealth = size * 3; // Vật cản to hơn thì máu nhiều hơn
        this.health    = this.maxHealth;
    }

    @Override
    public void update() {
        // Vật cản đứng yên, không có logic cập nhật
    }

    @Override
    public void takeDamage(double amount) {
        health -= amount;
        if (health <= 0) {
            health    = 0;
            this.isAlive = false;
        }
    }

    @Override public double getHealth()    { return health; }
    @Override public double getMaxHealth() { return maxHealth; }
    @Override public boolean isAlive()     { return isAlive; }
}
