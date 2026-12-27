package com.cgvsu.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Контейнер объектов сцены: добавление, удаление, проверка наличия и подсчёт.
 */
public class Scene {
    private final List<SceneObject> objects = new ArrayList<>();

    public void addObject(SceneObject object) {
        Objects.requireNonNull(object, "SceneObject must not be null.");
        if (!objects.contains(object)) {
            objects.add(object);
        }
    }

    public boolean removeObject(SceneObject object) {
        return objects.remove(object);
    }

    public boolean contains(SceneObject object) {
        return objects.contains(object);
    }

    public int getObjectCount() {
        return objects.size();
    }

    public void clear() {
        objects.clear();
    }

    public List<SceneObject> getObjects() {
        return Collections.unmodifiableList(objects);
    }
}
