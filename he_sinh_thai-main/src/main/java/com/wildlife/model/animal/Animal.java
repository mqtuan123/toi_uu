package com.wildlife.model.animal;

import com.wildlife.app.Config;
import com.wildlife.model.base.Entity;
import com.wildlife.model.base.Damageable;
import com.wildlife.model.base.Movable;
import com.wildlife.model.enums.AnimalState;
import com.wildlife.strategy.SurvivalStrategy;

/**
 * Lớp trừu tượng cho tất cả các loại động vật.
 */
public abstract class Animal extends Entity implements Movable, Damageable {
    protected double health = Config.MAX_HEALTH;
    protected double hunger = 0; // 0 là no, 100 là chết đói
    protected double thirst = 0; // 0 là không khát, 100 là chết khát
    protected double energy = 100;
    
    protected double baseSpeed;
    protected double speed;
    protected double visionRange = Config.VISION_RANGE_DEFAULT;
    
    protected AnimalState state = AnimalState.IDLE;
    protected SurvivalStrategy strategy;
    
    // Target cho di chuyển
    protected double targetX;
    protected double targetY;
    
    // Đối tượng đang bị nhắm tới (để ăn hoặc chạy trốn)
    protected Entity targetEntity;

    public Animal(double x, double y, double size, double speed) {
        super(x, y, size);
        this.baseSpeed = speed;
        this.speed = speed;
        this.targetX = x;
        this.targetY = y;
    }
    
    public void setStrategy(SurvivalStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    public void update() {
        // Logic cập nhật chính được xử lý trong updateSurvival(WorldMap)
        // Hàm này giữ lại để thỏa mãn contract của Entity abstract class
    }

    /**
     * HP tối đa của con vật. Subclass override nếu khác MAX_HEALTH.
     */
    public double getMaxHealth() {
        return Config.MAX_HEALTH;
    }
    
    // Chỉnh sửa lại hàm update để nhận WorldMap
    public void updateSurvival(com.wildlife.model.environment.WorldMap map) {
        if (!isAlive) return;
        
        // Cập nhật tốc độ theo trạng thái (tăng tốc khi săn mồi hoặc chạy trốn)
        if (state == AnimalState.HUNTING || state == AnimalState.FLEEING) {
            speed = baseSpeed * 1.5;
        } else {
            speed = baseSpeed;
        }
        
        // Cập nhật chỉ số
        double m = Config.SPEED_MULTIPLIER;
        hunger += Config.HUNGER_RATE * m;
        thirst += Config.THIRST_RATE * m;

        // Mất máu khi đói/khát nghiêm trọng (trên 80%)
        if (hunger > Config.MAX_HUNGER * 0.8) {
            health -= Config.HEALTH_DECAY_STARVING * m;
        }
        if (thirst > Config.MAX_THIRST * 0.8) {
            health -= Config.HEALTH_DECAY_DEHYDRATED * m;
        }

        if (hunger >= Config.MAX_HUNGER || thirst >= Config.MAX_THIRST || health <= 0) {
            die();
            return;
        }

        if (strategy != null) {
            strategy.executeBehavior(this, map);
        }
        
        // Sinh sản vào mùa xuân
        if (map.getCurrentSeason() == com.wildlife.model.enums.Season.SPRING) {
            // Tỷ lệ sinh sản: No và Khát thấp, ngẫu nhiên 0.05% mỗi frame (rất nhỏ để tránh quá tải)
            if (hunger < 30 && thirst < 30 && Math.random() < 0.0005) {
                reproduce(map);
            }
        }
        
        // Luôn di chuyển nếu đang không rảnh rỗi hoặc ngủ
        if (state != AnimalState.IDLE && state != AnimalState.SLEEPING && state != AnimalState.EATING && state != AnimalState.DRINKING) {
            move(map);
        }
    }

    @Override
    public void move(com.wildlife.model.environment.WorldMap map) {
        double dx = targetX - x;
        double dy = targetY - y;
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        double moveX = 0;
        double moveY = 0;

        if (distance > speed) {
            moveX = (dx / distance) * speed;
            moveY = (dy / distance) * speed;
        } else {
            x = targetX;
            y = targetY;
            if (state == AnimalState.WANDERING) {
                state = AnimalState.IDLE;
            }
            return;
        }

        // Boids/Steering behavior: Né vật cản (Obstacle Avoidance)
        double repulsionX = 0;
        double repulsionY = 0;
        
        for (Entity e : map.getEntities()) {
            if (e != this && (e instanceof com.wildlife.model.obstacle.Obstacle || 
                             (e instanceof Animal && e.getSize() > this.getSize()))) {
                double dist = this.distanceTo(e);
                double safeDistance = this.getSize() / 2 + e.getSize() / 2 + 10; // Khoảng cách an toàn
                
                if (dist < safeDistance && dist > 0) {
                    // Tạo lực đẩy ngược lại với vật cản
                    double force = (safeDistance - dist) / safeDistance;
                    repulsionX += ((this.x - e.getX()) / dist) * force * speed * 2;
                    repulsionY += ((this.y - e.getY()) / dist) * force * speed * 2;
                }
            }
        }
        
        // Áp dụng di chuyển + lực đẩy
        x += moveX + repulsionX;
        y += moveY + repulsionY;
        
        // Giới hạn trong bản đồ
        x = Math.max(0, Math.min(x, map.getWidth()));
        y = Math.max(0, Math.min(y, map.getHeight()));
    }

    @Override
    public void setTarget(double targetX, double targetY) {
        this.targetX = targetX;
        this.targetY = targetY;
    }

    public void eat(double nutrition) {
        hunger -= nutrition;
        if (hunger < 0) hunger = 0;
        health = Math.min(getMaxHealth(), health + Config.HEALTH_REGEN_ON_EAT);
        state = AnimalState.EATING;
    }

    public void eatMeat(double nutrition) {
        hunger -= nutrition;
        if (hunger < 0) hunger = 0;
        health = Math.min(getMaxHealth(), health + Config.HEALTH_REGEN_ON_HUNT);
        state = AnimalState.EATING;
    }

    public void drink(double waterAmount) {
        thirst -= waterAmount;
        if (thirst < 0) thirst = 0;
        health = Math.min(getMaxHealth(), health + Config.HEALTH_REGEN_ON_DRINK);
        state = AnimalState.DRINKING;
    }
    
    public void takeDamage(double damage) {
        health -= damage;
        if (health <= 0) {
            die();
        }
    }

    protected void die() {
        this.isAlive = false;
        this.state = AnimalState.DEAD;
    }
    
    // Sinh sản con non
    protected void reproduce(com.wildlife.model.environment.WorldMap map) {
        try {
            // Khởi tạo một đối tượng mới cùng class
            Animal baby = this.getClass().getDeclaredConstructor(double.class, double.class)
                              .newInstance(x + 20, y + 20);
            map.addEntity(baby);
            this.hunger += 20; // Đẻ xong sẽ đói hơn
        } catch (Exception e) {
            // Bỏ qua nếu có lỗi reflection
        }
    }

    // Getters and Setters
    public AnimalState getState() { return state; }
    public void setState(AnimalState state) { this.state = state; }

    /** True nếu đang di chuyển sang trái — dùng để flip sprite. */
    public boolean isFacingLeft() {
        return targetX < x - 1.0;
    }

    /**
     * Vẽ overlay màu thể hiện trạng thái + đói lên con vật.
     * Gọi trong render() sau khi vẽ xong thân.
     */
    public void applyStateOverlay(javafx.scene.canvas.GraphicsContext gc) {
        double s = size;
        switch (state) {
            case FLEEING:
                gc.setFill(javafx.scene.paint.Color.web("#ff2020", 0.22));
                gc.fillOval(x - s * 0.65, y - s * 0.65, s * 1.3, s * 1.3);
                gc.setFill(javafx.scene.paint.Color.web("#ff4040", 0.9));
                gc.setFont(javafx.scene.text.Font.font("Arial", javafx.scene.text.FontWeight.BOLD, 11));
                gc.fillText("!", x - 3, y - s * 0.78);
                break;
            case EATING:
            case DRINKING:
                gc.setFill(javafx.scene.paint.Color.web("#20ff50", 0.18));
                gc.fillOval(x - s * 0.65, y - s * 0.65, s * 1.3, s * 1.3);
                break;
            case HUNTING:
                gc.setFill(javafx.scene.paint.Color.web("#ff6600", 0.2));
                gc.fillOval(x - s * 0.65, y - s * 0.65, s * 1.3, s * 1.3);
                break;
            default:
                break;
        }
        if (hunger > Config.MAX_HUNGER * 0.75) {
            double alpha = (hunger - Config.MAX_HUNGER * 0.75) / (Config.MAX_HUNGER * 0.25) * 0.25;
            gc.setFill(javafx.scene.paint.Color.web("#ffaa00", alpha));
            gc.fillOval(x - s * 0.6, y - s * 0.6, s * 1.2, s * 1.2);
        }
    }

    public double getHealth() { return health; }
    public double getHunger() { return hunger; }
    public double getThirst() { return thirst; }
    public double getVisionRange() { return visionRange; }
    public double getSpeed() { return speed; }
    public Entity getTargetEntity() { return targetEntity; }
    public void setTargetEntity(Entity entity) { this.targetEntity = entity; }
}
