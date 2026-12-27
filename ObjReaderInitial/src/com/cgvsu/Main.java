package com.cgvsu;

import com.cgvsu.model.Model;
import com.cgvsu.model.ModelSceneObject;
import com.cgvsu.model.Scene;
import com.cgvsu.model.VertexRemover;
import com.cgvsu.objreader.ObjReader;
import com.cgvsu.objreader.ObjReaderException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter path to .obj file (or press Enter for default ../../3DModels/Faceform/WrapHead.obj): ");
        String inputPath = scanner.nextLine().trim();
        Path fileName = inputPath.isEmpty()
                ? Path.of("../../3DModels/Faceform/WrapHead.obj")
                : Path.of(inputPath);

        Model model;
        try {
            String fileContent = Files.readString(fileName);
            System.out.println("Loading model from: " + fileName.toAbsolutePath());
            model = ObjReader.read(fileContent);
        } catch (IOException e) {
            System.err.println("Failed to read file: " + e.getMessage());
            return;
        } catch (ObjReaderException e) {
            System.err.println("Failed to parse OBJ file: " + e.getMessage());
            return;
        }

        Scene scene = new Scene();
        ModelSceneObject sceneObject = new ModelSceneObject(fileName.getFileName().toString(), model);
        scene.addObject(sceneObject);

        System.out.println("Initial state -> Objects: " + scene.getObjectCount()
                + ", Vertices: " + model.getVertexCount()
                + ", Texture vertices: " + model.textureVertices.size()
                + ", Normals: " + model.normals.size()
                + ", Polygons: " + model.getPolygonCount());

        System.out.println("Enter 1-based vertex numbers to remove (separated by spaces or commas), or 'q' to quit:");
        String line = scanner.nextLine().trim();
        if (line.equalsIgnoreCase("q") || line.isEmpty()) {
            System.out.println("No vertices removed. Exiting.");
            return;
        }

        Set<Integer> zeroBasedIndices = new LinkedHashSet<>();
        String[] tokens = line.split("[,\\s]+");
        for (String token : tokens) {
            if (token.isEmpty()) {
                continue;
            }
            try {
                int oneBased = Integer.parseInt(token);
                int zeroBased = oneBased - 1;
                if (zeroBased < 0 || zeroBased >= model.getVertexCount()) {
                    System.err.println("Vertex number out of range (1.." + model.getVertexCount() + "): " + oneBased);
                    return;
                }
                zeroBasedIndices.add(zeroBased);
            } catch (NumberFormatException e) {
                System.err.println("Invalid vertex number: " + token);
                return;
            }
        }

        VertexRemover.removeVertices(model, zeroBasedIndices);

        System.out.println("After removal -> Objects: " + scene.getObjectCount()
                + ", Vertices: " + model.getVertexCount()
                + ", Texture vertices: " + model.textureVertices.size()
                + ", Normals: " + model.normals.size()
                + ", Polygons: " + model.getPolygonCount());
    }
}
