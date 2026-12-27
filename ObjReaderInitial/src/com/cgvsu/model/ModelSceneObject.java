package com.cgvsu.model;

import java.util.Objects;

public class ModelSceneObject implements SceneObject {
    private final String name;
    private final Model model;

    public ModelSceneObject(String name, Model model) {
        this.name = Objects.requireNonNull(name, "Name must not be null.");
        this.model = Objects.requireNonNull(model, "Model must not be null.");
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Model getModel() {
        return model;
    }
}
