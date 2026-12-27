package com.cgvsu.model;

import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;

public class Model {

    public ArrayList<Vector3f> vertices = new ArrayList<Vector3f>();
    public ArrayList<Vector2f> textureVertices = new ArrayList<Vector2f>();
    public ArrayList<Vector3f> normals = new ArrayList<Vector3f>();
    public ArrayList<Polygon> polygons = new ArrayList<Polygon>();

    // --- Методы добавления ---

    public int addVertex(Vector3f vertex) {
        vertices.add(Objects.requireNonNull(vertex, "Vertex must not be null."));
        return vertices.size() - 1;
    }

    public int addTextureVertex(Vector2f textureVertex) {
        textureVertices.add(Objects.requireNonNull(textureVertex, "Texture vertex must not be null."));
        return textureVertices.size() - 1;
    }

    public int addNormal(Vector3f normal) {
        normals.add(Objects.requireNonNull(normal, "Normal must not be null."));
        return normals.size() - 1;
    }

    public int addPolygon(Polygon polygon) {
        polygons.add(Objects.requireNonNull(polygon, "Polygon must not be null."));
        return polygons.size() - 1;
    }

    // --- Методы проверки наличия ---

    public boolean containsVertex(Vector3f vertex) {
        return vertices.contains(vertex);
    }

    public boolean containsPolygon(Polygon polygon) {
        return polygons.contains(polygon);
    }

    public int getVertexCount() {
        return vertices.size();
    }

    public int getPolygonCount() {
        return polygons.size();
    }

    // --- Методы удаления ---

    public boolean removePolygon(Polygon polygon) {
        return polygons.remove(polygon);
    }

    public Polygon removePolygon(int index) {
        return polygons.remove(index);
    }

    public void clearPolygons() {
        polygons.clear();
    }

    public void removeVertex(int vertexIndex) {
        VertexRemover.removeVertex(this, vertexIndex);
    }

    public void removeVertices(Collection<Integer> vertexIndices) {
        VertexRemover.removeVertices(this, vertexIndices);
    }
}
