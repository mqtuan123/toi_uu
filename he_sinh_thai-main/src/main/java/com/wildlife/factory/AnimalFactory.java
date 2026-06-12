package com.wildlife.factory;

import com.wildlife.model.animal.*;
import com.wildlife.model.base.Entity;

import java.util.Map;
import java.util.function.BiFunction;

/**
 * Factory tạo động vật.
 * Dùng Map<String, BiFunction> thay switch-case → tuân thủ Open/Closed Principle:
 * thêm loài mới chỉ cần thêm 1 dòng vào REGISTRY, không sửa logic cũ.
 */
public class AnimalFactory implements EntityFactory {

    private static final Map<String, BiFunction<Double, Double, Entity>> REGISTRY = Map.of(
        "rabbit",   (x, y) -> new Rabbit(x, y),
        "wolf",     (x, y) -> new Wolf(x, y),
        "deer",     (x, y) -> new Deer(x, y),
        "tiger",    (x, y) -> new Tiger(x, y),
        "elephant", (x, y) -> new Elephant(x, y)
    );

    @Override
    public Entity createEntity(String type, double x, double y) {
        BiFunction<Double, Double, Entity> creator = REGISTRY.get(type.toLowerCase());
        if (creator == null) {
            throw new IllegalArgumentException("Loài động vật không hợp lệ: " + type
                + ". Hợp lệ: " + REGISTRY.keySet());
        }
        return creator.apply(x, y);
    }

    /** Danh sách loài hợp lệ — hữu ích cho UI dropdown. */
    public static java.util.Set<String> getValidTypes() {
        return REGISTRY.keySet();
    }
}
