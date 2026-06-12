package com.wildlife.factory;

import com.wildlife.model.base.Entity;
import com.wildlife.model.obstacle.Bush;
import com.wildlife.model.obstacle.Rock;

import java.util.Map;
import java.util.function.BiFunction;

/**
 * Factory tạo vật cản — Map-based, tuân thủ Open/Closed Principle.
 */
public class ObstacleFactory implements EntityFactory {

    private static final Map<String, BiFunction<Double, Double, Entity>> REGISTRY = Map.of(
        "rock", (x, y) -> new Rock(x, y),
        "bush", (x, y) -> new Bush(x, y)
    );

    @Override
    public Entity createEntity(String type, double x, double y) {
        BiFunction<Double, Double, Entity> creator = REGISTRY.get(type.toLowerCase());
        if (creator == null) {
            throw new IllegalArgumentException("Vật cản không hợp lệ: " + type
                + ". Hợp lệ: " + REGISTRY.keySet());
        }
        return creator.apply(x, y);
    }

    public static java.util.Set<String> getValidTypes() {
        return REGISTRY.keySet();
    }
}
