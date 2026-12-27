package com.cgvsu.model;

import com.cgvsu.math.Vector3f;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class VertexRemoverTest {

    private Model createSampleQuadModel() {
        Model model = new Model();
        model.addVertex(new Vector3f(0f, 0f, 0f)); // 0
        model.addVertex(new Vector3f(1f, 0f, 0f)); // 1
        model.addVertex(new Vector3f(0f, 1f, 0f)); // 2
        model.addVertex(new Vector3f(1f, 1f, 0f)); // 3

        Polygon p0 = new Polygon();
        p0.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));

        Polygon p1 = new Polygon();
        p1.setVertexIndices(new ArrayList<>(Arrays.asList(1, 3, 2)));

        model.addPolygon(p0);
        model.addPolygon(p1);
        return model;
    }

    @Test
    public void testRemoveSingleVertexRemovesIncidentPolygonsAndShiftsIndices() {
        Model model = createSampleQuadModel();

        VertexRemover.removeVertex(model, 0);

        Assertions.assertEquals(3, model.getVertexCount());
        Assertions.assertEquals(1, model.getPolygonCount());
        Assertions.assertEquals(Arrays.asList(0, 2, 1), model.polygons.get(0).getVertexIndices());
    }

    @Test
    public void testRemoveSharedVertexRemovesAllIncidentPolygons() {
        Model model = createSampleQuadModel();

        VertexRemover.removeVertex(model, 1);

        Assertions.assertEquals(3, model.getVertexCount());
        Assertions.assertTrue(model.polygons.isEmpty());
    }

    @Test
    public void testRemoveMultipleVerticesWithDuplicatesAndOutOfOrder() {
        Model model = createSampleQuadModel();

        VertexRemover.removeVertices(model, Arrays.asList(3, 0, 3));

        Assertions.assertEquals(2, model.getVertexCount());
        Assertions.assertEquals(new Vector3f(1f, 0f, 0f), model.vertices.get(0));
        Assertions.assertEquals(new Vector3f(0f, 1f, 0f), model.vertices.get(1));
        Assertions.assertTrue(model.polygons.isEmpty());
    }

    @Test
    public void testRemoveMultipleVerticesKeepsNonIncidentPolygonAndShiftsProperly() {
        Model model = createSampleQuadModel();
        model.addVertex(new Vector3f(2f, 2f, 0f)); // 4
        Polygon p2 = new Polygon();
        p2.setVertexIndices(new ArrayList<>(Arrays.asList(2, 3, 4)));
        model.addPolygon(p2);

        VertexRemover.removeVertices(model, List.of(0, 1));

        Assertions.assertEquals(3, model.getVertexCount());
        Assertions.assertEquals(1, model.getPolygonCount());
        Assertions.assertEquals(Arrays.asList(0, 1, 2), model.polygons.get(0).getVertexIndices());
    }

    @Test
    public void testRemoveOutOfBoundsThrowsException() {
        Model model = createSampleQuadModel();

        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> VertexRemover.removeVertex(model, -1));
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> VertexRemover.removeVertex(model, 4));
    }

    @Test
    public void testModelAndSceneAddContainsRemove() {
        Model model = createSampleQuadModel();
        Vector3f extraVertex = new Vector3f(5f, 5f, 5f);
        int idx = model.addVertex(extraVertex);
        Assertions.assertEquals(4, idx);
        Assertions.assertTrue(model.containsVertex(extraVertex));

        Polygon extraPoly = new Polygon();
        extraPoly.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        model.addPolygon(extraPoly);
        Assertions.assertTrue(model.containsPolygon(extraPoly));
        Assertions.assertTrue(model.removePolygon(extraPoly));
        Assertions.assertFalse(model.containsPolygon(extraPoly));

        Scene scene = new Scene();
        ModelSceneObject obj1 = new ModelSceneObject("m1", model);
        ModelSceneObject obj2 = new ModelSceneObject("m2", new Model());

        scene.addObject(obj1);
        scene.addObject(obj2);
        Assertions.assertEquals(2, scene.getObjectCount());
        Assertions.assertTrue(scene.contains(obj1));

        Assertions.assertTrue(scene.removeObject(obj1));
        Assertions.assertFalse(scene.contains(obj1));
        Assertions.assertEquals(1, scene.getObjectCount());

        scene.clear();
        Assertions.assertEquals(0, scene.getObjectCount());
    }
}
