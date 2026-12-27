package com.cgvsu.model;

import java.util.ArrayList;
import java.util.List;

public class Polygon {

    private ArrayList<Integer> vertexIndices;
    private ArrayList<Integer> textureVertexIndices;
    private ArrayList<Integer> normalIndices;

    public Polygon() {
        vertexIndices = new ArrayList<Integer>();
        textureVertexIndices = new ArrayList<Integer>();
        normalIndices = new ArrayList<Integer>();
    }

    public void setVertexIndices(ArrayList<Integer> vertexIndices) {
        assert vertexIndices.size() >= 3;
        this.vertexIndices = vertexIndices;
    }

    public void setTextureVertexIndices(ArrayList<Integer> textureVertexIndices) {
        assert textureVertexIndices.size() >= 3;
        this.textureVertexIndices = textureVertexIndices;
    }

    public void setNormalIndices(ArrayList<Integer> normalIndices) {
        assert normalIndices.size() >= 3;
        this.normalIndices = normalIndices;
    }

    public ArrayList<Integer> getVertexIndices() {
        return vertexIndices;
    }

    public ArrayList<Integer> getTextureVertexIndices() {
        return textureVertexIndices;
    }

    public ArrayList<Integer> getNormalIndices() {
        return normalIndices;
    }

    public boolean containsVertexIndex(int vertexIndex) {
        return vertexIndices.contains(vertexIndex);
    }

    public void shiftVertexIndicesAfter(int removedIndex) {
        for (int i = 0; i < vertexIndices.size(); i++) {
            int idx = vertexIndices.get(i);
            if (idx > removedIndex) {
                vertexIndices.set(i, idx - 1);
            }
        }
    }

    public void shiftVertexIndices(List<Integer> sortedRemovedIndices) {
        if (sortedRemovedIndices.isEmpty()) {
            return;
        }
        for (int i = 0; i < vertexIndices.size(); i++) {
            int idx = vertexIndices.get(i);
            int shift = 0;
            for (int removed : sortedRemovedIndices) {
                if (idx > removed) {
                    shift++;
                } else {
                    break;
                }
            }
            if (shift > 0) {
                vertexIndices.set(i, idx - shift);
            }
        }
    }
}
