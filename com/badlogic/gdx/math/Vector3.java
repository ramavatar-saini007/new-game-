package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.NumberUtils;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class Vector3 implements Serializable, Vector<Vector3> {
    private static final long serialVersionUID = 3840054589595372522L;
    public float x;
    public float y;
    public float z;
    public static final Vector3 tmp = new Vector3();
    public static final Vector3 tmp2 = new Vector3();
    public static final Vector3 tmp3 = new Vector3();
    public static final Vector3 X = new Vector3(1.0f, 0.0f, 0.0f);
    public static final Vector3 Y = new Vector3(0.0f, 1.0f, 0.0f);
    public static final Vector3 Z = new Vector3(0.0f, 0.0f, 1.0f);
    public static final Vector3 Zero = new Vector3(0.0f, 0.0f, 0.0f);
    private static final Matrix4 tmpMat = new Matrix4();

    public Vector3() {
    }

    public Vector3(float x, float y, float z) {
        set(x, y, z);
    }

    public Vector3(Vector3 vector) {
        set(vector);
    }

    public Vector3(float[] values) {
        set(values[0], values[1], values[2]);
    }

    public Vector3 set(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
        return this;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector3 set(Vector3 vector) {
        return set(vector.x, vector.y, vector.z);
    }

    public Vector3 set(float[] values) {
        return set(values[0], values[1], values[2]);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector3 cpy() {
        return new Vector3(this);
    }

    public Vector3 tmp() {
        return tmp.set(this);
    }

    public Vector3 tmp2() {
        return tmp2.set(this);
    }

    Vector3 tmp3() {
        return tmp3.set(this);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector3 add(Vector3 vector) {
        return add(vector.x, vector.y, vector.z);
    }

    public Vector3 add(float x, float y, float z) {
        return set(this.x + x, this.y + y, this.z + z);
    }

    public Vector3 add(float values) {
        return set(this.x + values, this.y + values, this.z + values);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector3 sub(Vector3 a_vec) {
        return sub(a_vec.x, a_vec.y, a_vec.z);
    }

    public Vector3 sub(float x, float y, float z) {
        return set(this.x - x, this.y - y, this.z - z);
    }

    public Vector3 sub(float value) {
        return set(this.x - value, this.y - value, this.z - value);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector3 scl(float value) {
        return set(this.x * value, this.y * value, this.z * value);
    }

    public Vector3 mul(float value) {
        return scl(value);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector3 scl(Vector3 other) {
        return set(this.x * other.x, this.y * other.y, this.z * other.z);
    }

    public Vector3 mul(Vector3 other) {
        return scl(other);
    }

    public Vector3 scl(float vx, float vy, float vz) {
        return set(this.x * vx, this.y * vy, this.z * vz);
    }

    public Vector3 mul(float vx, float vy, float vz) {
        return scl(vx, vy, vz);
    }

    public Vector3 scale(float scalarX, float scalarY, float scalarZ) {
        return scl(scalarX, scalarY, scalarZ);
    }

    public Vector3 div(float value) {
        return scl(1.0f / value);
    }

    public Vector3 div(float vx, float vy, float vz) {
        return set(this.x / vx, this.y / vy, this.z / vz);
    }

    public Vector3 div(Vector3 other) {
        return set(this.x / other.x, this.y / other.y, this.z / other.z);
    }

    public static float len(float x, float y, float z) {
        return (float) Math.sqrt((x * x) + (y * y) + (z * z));
    }

    @Override // com.badlogic.gdx.math.Vector
    public float len() {
        return (float) Math.sqrt((this.x * this.x) + (this.y * this.y) + (this.z * this.z));
    }

    public static float len2(float x, float y, float z) {
        return (x * x) + (y * y) + (z * z);
    }

    @Override // com.badlogic.gdx.math.Vector
    public float len2() {
        return (this.x * this.x) + (this.y * this.y) + (this.z * this.z);
    }

    public boolean idt(Vector3 vector) {
        return this.x == vector.x && this.y == vector.y && this.z == vector.z;
    }

    public static float dst(float x1, float y1, float z1, float x2, float y2, float z2) {
        float a = x2 - x1;
        float b = y2 - y1;
        float c = z2 - z1;
        return (float) Math.sqrt((a * a) + (b * b) + (c * c));
    }

    @Override // com.badlogic.gdx.math.Vector
    public float dst(Vector3 vector) {
        float a = vector.x - this.x;
        float b = vector.y - this.y;
        float c = vector.z - this.z;
        return (float) Math.sqrt((a * a) + (b * b) + (c * c));
    }

    public float dst(float x, float y, float z) {
        float a = x - this.x;
        float b = y - this.y;
        float c = z - this.z;
        return (float) Math.sqrt((a * a) + (b * b) + (c * c));
    }

    public static float dst2(float x1, float y1, float z1, float x2, float y2, float z2) {
        float a = x2 - x1;
        float b = y2 - y1;
        float c = z2 - z1;
        return (a * a) + (b * b) + (c * c);
    }

    @Override // com.badlogic.gdx.math.Vector
    public float dst2(Vector3 point) {
        float a = point.x - this.x;
        float b = point.y - this.y;
        float c = point.z - this.z;
        return (a * a) + (b * b) + (c * c);
    }

    public float dst2(float x, float y, float z) {
        float a = x - this.x;
        float b = y - this.y;
        float c = z - this.z;
        return (a * a) + (b * b) + (c * c);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector3 nor() {
        float len2 = len2();
        if (len2 == 0.0f || len2 == 1.0f) {
            return this;
        }
        return scl(1.0f / ((float) Math.sqrt(len2)));
    }

    public static float dot(float x1, float y1, float z1, float x2, float y2, float z2) {
        return (x1 * x2) + (y1 * y2) + (z1 * z2);
    }

    @Override // com.badlogic.gdx.math.Vector
    public float dot(Vector3 vector) {
        return (this.x * vector.x) + (this.y * vector.y) + (this.z * vector.z);
    }

    public float dot(float x, float y, float z) {
        return (this.x * x) + (this.y * y) + (this.z * z);
    }

    public Vector3 crs(Vector3 vector) {
        return set((this.y * vector.z) - (this.z * vector.y), (this.z * vector.x) - (this.x * vector.z), (this.x * vector.y) - (this.y * vector.x));
    }

    public Vector3 crs(float x, float y, float z) {
        return set((this.y * z) - (this.z * y), (this.z * x) - (this.x * z), (this.x * y) - (this.y * x));
    }

    public Vector3 mul(Matrix4 matrix) {
        float[] l_mat = matrix.val;
        return set((this.x * l_mat[0]) + (this.y * l_mat[4]) + (this.z * l_mat[8]) + l_mat[12], (this.x * l_mat[1]) + (this.y * l_mat[5]) + (this.z * l_mat[9]) + l_mat[13], (this.x * l_mat[2]) + (this.y * l_mat[6]) + (this.z * l_mat[10]) + l_mat[14]);
    }

    public Vector3 mul(Quaternion quat) {
        return quat.transform(this);
    }

    public Vector3 prj(Matrix4 matrix) {
        float[] l_mat = matrix.val;
        float l_w = 1.0f / ((((this.x * l_mat[3]) + (this.y * l_mat[7])) + (this.z * l_mat[11])) + l_mat[15]);
        return set(((this.x * l_mat[0]) + (this.y * l_mat[4]) + (this.z * l_mat[8]) + l_mat[12]) * l_w, ((this.x * l_mat[1]) + (this.y * l_mat[5]) + (this.z * l_mat[9]) + l_mat[13]) * l_w, ((this.x * l_mat[2]) + (this.y * l_mat[6]) + (this.z * l_mat[10]) + l_mat[14]) * l_w);
    }

    public Vector3 rot(Matrix4 matrix) {
        float[] l_mat = matrix.val;
        return set((this.x * l_mat[0]) + (this.y * l_mat[4]) + (this.z * l_mat[8]), (this.x * l_mat[1]) + (this.y * l_mat[5]) + (this.z * l_mat[9]), (this.x * l_mat[2]) + (this.y * l_mat[6]) + (this.z * l_mat[10]));
    }

    public Vector3 rotate(float degrees, float axisX, float axisY, float axisZ) {
        return mul(tmpMat.setToRotation(axisX, axisY, axisZ, degrees));
    }

    public Vector3 rotate(Vector3 axis, float degrees) {
        tmpMat.setToRotation(axis, degrees);
        return mul(tmpMat);
    }

    public boolean isUnit() {
        return isUnit(1.0E-9f);
    }

    public boolean isUnit(float margin) {
        return Math.abs(len2() - 1.0f) < margin * margin;
    }

    public boolean isZero() {
        return this.x == 0.0f && this.y == 0.0f && this.z == 0.0f;
    }

    public boolean isZero(float margin) {
        return len2() < margin * margin;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector3 lerp(Vector3 target, float alpha) {
        scl(1.0f - alpha);
        add(target.x * alpha, target.y * alpha, target.z * alpha);
        return this;
    }

    public Vector3 slerp(Vector3 target, float alpha) {
        float dot = dot(target);
        if (dot > 0.9995d || dot < -0.9995d) {
            return lerp(target, alpha);
        }
        float theta0 = (float) Math.acos(dot);
        float theta = theta0 * alpha;
        float st = (float) Math.sin(theta);
        float tx = target.x - (this.x * dot);
        float ty = target.y - (this.y * dot);
        float tz = target.z - (this.z * dot);
        float l2 = (tx * tx) + (ty * ty) + (tz * tz);
        float dl = (l2 >= 1.0E-4f ? 1.0f / ((float) Math.sqrt(l2)) : 1.0f) * st;
        return scl((float) Math.cos(theta)).add(tx * dl, ty * dl, tz * dl).nor();
    }

    public String toString() {
        return this.x + "," + this.y + "," + this.z;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector3 limit(float limit) {
        if (len2() > limit * limit) {
            nor().scl(limit);
        }
        return this;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector3 clamp(float min, float max) {
        float l2 = len2();
        if (l2 == 0.0f) {
            return this;
        }
        if (l2 > max * max) {
            return nor().scl(max);
        }
        if (l2 < min * min) {
            return nor().scl(min);
        }
        return this;
    }

    public int hashCode() {
        int result = (1 * 31) + NumberUtils.floatToIntBits(this.x);
        return (((result * 31) + NumberUtils.floatToIntBits(this.y)) * 31) + NumberUtils.floatToIntBits(this.z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Vector3 other = (Vector3) obj;
        if (NumberUtils.floatToIntBits(this.x) == NumberUtils.floatToIntBits(other.x) && NumberUtils.floatToIntBits(this.y) == NumberUtils.floatToIntBits(other.y) && NumberUtils.floatToIntBits(this.z) == NumberUtils.floatToIntBits(other.z)) {
            return true;
        }
        return false;
    }

    public boolean epsilonEquals(Vector3 obj, float epsilon) {
        if (obj == null || Math.abs(obj.x - this.x) > epsilon || Math.abs(obj.y - this.y) > epsilon || Math.abs(obj.z - this.z) > epsilon) {
            return false;
        }
        return true;
    }

    public boolean epsilonEquals(float x, float y, float z, float epsilon) {
        return Math.abs(x - this.x) <= epsilon && Math.abs(y - this.y) <= epsilon && Math.abs(z - this.z) <= epsilon;
    }
}
