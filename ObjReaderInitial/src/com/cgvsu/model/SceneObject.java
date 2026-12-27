package com.cgvsu.model;

/**
 * Общий интерфейс объекта сцены для работы с моделями и сущностями без привязки к рендеру.
 */
public interface SceneObject {
    String getName();
    Model getModel();
}
