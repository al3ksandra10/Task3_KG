package com.cgvsu.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Utility class for removing vertices from a {@link Model}.
 * <p>
 * Vertex indices in {@code Model.vertices} are 0-based.
 * Any polygon referencing at least one removed vertex is deleted.
 * Remaining vertex indices in surviving polygons are shifted left to match
 * the compacted {@code model.vertices} list.
 * </p>
 */
public final class VertexRemover {

    private VertexRemover() {
    }

    public static void removeVertex(Model model, int vertexIndex) {
        if (model == null) {
            throw new IllegalArgumentException("Model must not be null.");
        }
        if (vertexIndex < 0 || vertexIndex >= model.vertices.size()) {
            throw new IndexOutOfBoundsException("Vertex index out of bounds: " + vertexIndex);
        }

        removeVertices(model, List.of(vertexIndex));
    }

    public static void removeVertices(Model model, Collection<Integer> vertexIndices) {
        if (model == null) {
            throw new IllegalArgumentException("Model must not be null.");
        }
        if (vertexIndices == null) {
            throw new IllegalArgumentException("Vertex indices collection must not be null.");
        }
        if (vertexIndices.isEmpty()) {
            return;
        }

        Set<Integer> uniqueToRemove = new HashSet<>();
        for (Integer idx : vertexIndices) {
            if (idx == null || idx < 0 || idx >= model.vertices.size()) {
                throw new IndexOutOfBoundsException("Vertex index out of bounds: " + idx);
            }
            uniqueToRemove.add(idx);
        }

        List<Integer> sortedRemoved = new ArrayList<>(uniqueToRemove);
        Collections.sort(sortedRemoved);

        // 1. Remove polygons that reference any vertex slated for removal
        ArrayList<Polygon> remainingPolygons = new ArrayList<>();
        for (Polygon polygon : model.polygons) {
            boolean touchesRemovedVertex = false;
            for (int vIdx : polygon.getVertexIndices()) {
                if (uniqueToRemove.contains(vIdx)) {
                    touchesRemovedVertex = true;
                    break;
                }
            }
            if (!touchesRemovedVertex) {
                remainingPolygons.add(polygon);
            }
        }
        model.polygons = remainingPolygons;

        // 2. Remove vertices from highest index to lowest so earlier indices stay valid during removal
        for (int i = sortedRemoved.size() - 1; i >= 0; i--) {
            int idxToRemove = sortedRemoved.get(i);
            model.vertices.remove(idxToRemove);
        }

        // 3. Shift surviving polygon vertex indices down by how many removed vertices preceded them
        for (Polygon polygon : model.polygons) {
            polygon.shiftVertexIndices(sortedRemoved);
        }
    }
}
