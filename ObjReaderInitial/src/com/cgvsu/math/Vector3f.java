package com.cgvsu.math;

import java.util.Objects;

public class Vector3f {
    public static final float EPS = 1e-7f;

    public Vector3f(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public boolean equals(Vector3f other) {
        if (other == null) {
            return false;
        }
        return Math.abs(x - other.x) < EPS
                && Math.abs(y - other.y) < EPS
                && Math.abs(z - other.z) < EPS;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vector3f other)) return false;
        return equals(other);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                Math.round(x / EPS),
                Math.round(y / EPS),
                Math.round(z / EPS)
        );
    }

    public float x, y, z;
}
