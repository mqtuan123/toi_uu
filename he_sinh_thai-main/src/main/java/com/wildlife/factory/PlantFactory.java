package com.wildlife.factory;

import com.wildlife.model.base.Entity;
import com.wildlife.model.plant.FruitTree;
import com.wildlife.model.plant.Grass;

import java.util.Map;
import java.util.function.BiFunction;

/**
 * Factory tạo thực vật — Map-based, tuân thủ Open/Closed Principle.
 */
public class PlantFactory implements EntityFactory {

    private static final Map<String, BiFunction<Double, Double, Entity>> REGISTRY = Map.of(
        "grass", (x, y) -> new Grass(x, y),
        "tree",  (x, y) -> new FruitTree(x, y)
    );

    @Override
    public Entity createEntity(String type, double x, double y) {
        BiFunction<Double, Double, Entity> creator = REGISTRY.get(type.toLowerCase());
        if (creator == null) {
            throw new IllegalArgumentException("Thực vật không hợp lệ: " + type
                + ". Hợp lệ: " + REGISTRY.keySet());
        }
        return creator.apply(x, y);
    }

    public static java.util.Set<String> getValidTypes() {
        return REGISTRY.keySet();
    }
}
