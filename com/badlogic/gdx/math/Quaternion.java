package com.badlogic.gdx.math;

import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class Quaternion implements Serializable {
    private static final float NORMALIZATION_TOLERANCE = 1.0E-5f;
    private static final long serialVersionUID = -7661875440774897168L;
    private static Quaternion tmp1 = new Quaternion(0.0f, 0.0f, 0.0f, 0.0f);
    private static Quaternion tmp2 = new Quaternion(0.0f, 0.0f, 0.0f, 0.0f);
    public float w;
    public float x;
    public float y;
    public float z;

    public Quaternion(float x, float y, float z, float w) {
        set(x, y, z, w);
    }

    public Quaternion() {
        idt();
    }

    public Quaternion(Quaternion quaternion) {
        set(quaternion);
    }

    public Quaternion(Vector3 axis, float angle) {
        set(axis, angle);
    }

    public Quaternion set(float x, float y, float z, float w) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
        return this;
    }

    public Quaternion set(Quaternion quaternion) {
        return set(quaternion.x, quaternion.y, quaternion.z, quaternion.w);
    }

    public Quaternion set(Vector3 axis, float angle) {
        return setFromAxis(axis.x, axis.y, axis.z, angle);
    }

    public Quaternion cpy() {
        return new Quaternion(this);
    }

    public float len() {
        return (float) Math.sqrt((this.x * this.x) + (this.y * this.y) + (this.z * this.z) + (this.w * this.w));
    }

    public String toString() {
        return "[" + this.x + "|" + this.y + "|" + this.z + "|" + this.w + "]";
    }

    public Quaternion setEulerAngles(float yaw, float pitch, float roll) {
        float yaw2 = (float) Math.toRadians(yaw);
        float pitch2 = (float) Math.toRadians(pitch);
        float num9 = ((float) Math.toRadians(roll)) * 0.5f;
        float num6 = (float) Math.sin(num9);
        float num5 = (float) Math.cos(num9);
        float num8 = pitch2 * 0.5f;
        float num4 = (float) Math.sin(num8);
        float num3 = (float) Math.cos(num8);
        float num7 = 0.5f * yaw2;
        float num2 = (float) Math.sin(num7);
        float num = (float) Math.cos(num7);
        float f1 = num * num4;
        float f2 = num2 * num3;
        float f3 = num * num3;
        float f4 = num2 * num4;
        float yaw3 = (f1 * num5) + (f2 * num6);
        this.x = yaw3;
        this.y = (f2 * num5) - (f1 * num6);
        this.z = (f3 * num6) - (f4 * num5);
        this.w = (f3 * num5) + (f4 * num6);
        return this;
    }

    public float len2() {
        return (this.x * this.x) + (this.y * this.y) + (this.z * this.z) + (this.w * this.w);
    }

    public Quaternion nor() {
        float len = len2();
        if (len != 0.0f && Math.abs(len - 1.0f) > NORMALIZATION_TOLERANCE) {
            float len2 = (float) Math.sqrt(len);
            this.w /= len2;
            this.x /= len2;
            this.y /= len2;
            this.z /= len2;
        }
        return this;
    }

    public Quaternion conjugate() {
        this.x = -this.x;
        this.y = -this.y;
        this.z = -this.z;
        return this;
    }

    public Vector3 transform(Vector3 v) {
        tmp2.set(this);
        tmp2.conjugate();
        tmp2.mulLeft(tmp1.set(v.x, v.y, v.z, 0.0f)).mulLeft(this);
        v.x = tmp2.x;
        v.y = tmp2.y;
        v.z = tmp2.z;
        return v;
    }

    public Quaternion mul(Quaternion q) {
        float newX = (((this.w * q.x) + (this.x * q.w)) + (this.y * q.z)) - (this.z * q.y);
        float newY = (((this.w * q.y) + (this.y * q.w)) + (this.z * q.x)) - (this.x * q.z);
        float newZ = (((this.w * q.z) + (this.z * q.w)) + (this.x * q.y)) - (this.y * q.x);
        float newW = (((this.w * q.w) - (this.x * q.x)) - (this.y * q.y)) - (this.z * q.z);
        this.x = newX;
        this.y = newY;
        this.z = newZ;
        this.w = newW;
        return this;
    }

    public Quaternion mulLeft(Quaternion q) {
        float newX = (((q.w * this.x) + (q.x * this.w)) + (q.y * this.z)) - (q.z * this.y);
        float newY = (((q.w * this.y) + (q.y * this.w)) + (q.z * this.x)) - (q.x * this.z);
        float newZ = (((q.w * this.z) + (q.z * this.w)) + (q.x * this.y)) - (q.y * this.x);
        float newW = (((q.w * this.w) - (q.x * this.x)) - (q.y * this.y)) - (q.z * this.z);
        this.x = newX;
        this.y = newY;
        this.z = newZ;
        this.w = newW;
        return this;
    }

    public void toMatrix(float[] matrix) {
        float xx = this.x * this.x;
        float xy = this.x * this.y;
        float xz = this.x * this.z;
        float xw = this.x * this.w;
        float yy = this.y * this.y;
        float yz = this.y * this.z;
        float yw = this.y * this.w;
        float zz = this.z * this.z;
        float zw = this.z * this.w;
        matrix[0] = 1.0f - ((yy + zz) * 2.0f);
        matrix[4] = (xy - zw) * 2.0f;
        matrix[8] = (xz + yw) * 2.0f;
        matrix[12] = 0.0f;
        matrix[1] = (xy + zw) * 2.0f;
        matrix[5] = 1.0f - ((xx + zz) * 2.0f);
        matrix[9] = (yz - xw) * 2.0f;
        matrix[13] = 0.0f;
        matrix[2] = (xz - yw) * 2.0f;
        matrix[6] = (yz + xw) * 2.0f;
        matrix[10] = 1.0f - ((xx + yy) * 2.0f);
        matrix[14] = 0.0f;
        matrix[3] = 0.0f;
        matrix[7] = 0.0f;
        matrix[11] = 0.0f;
        matrix[15] = 1.0f;
    }

    public Quaternion idt() {
        return set(0.0f, 0.0f, 0.0f, 1.0f);
    }

    public Quaternion setFromAxis(Vector3 axis, float angle) {
        return setFromAxis(axis.x, axis.y, axis.z, angle);
    }

    public Quaternion setFromAxis(float x, float y, float z, float angle) {
        float d = Vector3.len(x, y, z);
        if (d == 0.0f) {
            return idt();
        }
        float d2 = 1.0f / d;
        float l_ang = 0.017453292f * angle;
        float l_sin = (float) Math.sin(l_ang / 2.0f);
        float l_cos = (float) Math.cos(l_ang / 2.0f);
        return set(d2 * x * l_sin, d2 * y * l_sin, d2 * z * l_sin, l_cos).nor();
    }

    public Quaternion setFromMatrix(Matrix4 matrix) {
        return setFromAxes(matrix.val[0], matrix.val[4], matrix.val[8], matrix.val[1], matrix.val[5], matrix.val[9], matrix.val[2], matrix.val[6], matrix.val[10]);
    }

    public Quaternion setFromAxes(float xx, float xy, float xz, float yx, float yy, float yz, float zx, float zy, float zz) {
        double x;
        double x2;
        double w;
        double z;
        float t = xx + yy + zz;
        if (t >= 0.0f) {
            double s = Math.sqrt(1.0f + t);
            double w2 = s * 0.5d;
            double s2 = 0.5d / s;
            double x3 = ((double) (zy - yz)) * s2;
            double y = ((double) (xz - zx)) * s2;
            double y2 = yx - xy;
            double z2 = y2 * s2;
            x2 = x3;
            x = z2;
            z = y;
            w = w2;
        } else if (xx > yy && xx > zz) {
            double s3 = Math.sqrt(((((double) xx) + 1.0d) - ((double) yy)) - ((double) zz));
            double x4 = s3 * 0.5d;
            double s4 = 0.5d / s3;
            double y3 = ((double) (yx + xy)) * s4;
            double y4 = xz + zx;
            double z3 = y4 * s4;
            double z4 = zy - yz;
            double w3 = z4 * s4;
            x2 = x4;
            x = z3;
            w = w3;
            z = y3;
        } else if (yy > zz) {
            double s5 = Math.sqrt(((((double) yy) + 1.0d) - ((double) xx)) - ((double) zz));
            double y5 = s5 * 0.5d;
            double s6 = 0.5d / s5;
            double x5 = ((double) (yx + xy)) * s6;
            double x6 = zy + yz;
            double z5 = x6 * s6;
            double z6 = xz - zx;
            double w4 = z6 * s6;
            x2 = x5;
            w = w4;
            z = y5;
            x = z5;
        } else {
            double w5 = zz;
            double s7 = Math.sqrt(((w5 + 1.0d) - ((double) xx)) - ((double) yy));
            x = s7 * 0.5d;
            double s8 = 0.5d / s7;
            double x7 = ((double) (xz + zx)) * s8;
            double y6 = ((double) (zy + yz)) * s8;
            x2 = x7;
            w = ((double) (yx - xy)) * s8;
            z = y6;
        }
        float m10 = (float) x2;
        float m12 = (float) z;
        return set(m10, m12, (float) x, (float) w);
    }

    public Quaternion setFromCross(Vector3 v1, Vector3 v2) {
        float dot = MathUtils.clamp(v1.dot(v2), -1.0f, 1.0f);
        float angle = ((float) Math.acos(dot)) * 57.295776f;
        return setFromAxis((v1.y * v2.z) - (v1.z * v2.y), (v1.z * v2.x) - (v1.x * v2.z), (v1.x * v2.y) - (v1.y * v2.x), angle);
    }

    public Quaternion setFromCross(float x1, float y1, float z1, float x2, float y2, float z2) {
        float dot = MathUtils.clamp(Vector3.dot(x1, y1, z1, x2, y2, z2), -1.0f, 1.0f);
        float angle = ((float) Math.acos(dot)) * 57.295776f;
        return setFromAxis((y1 * z2) - (z1 * y2), (z1 * x2) - (x1 * z2), (x1 * y2) - (y1 * x2), angle);
    }

    public Quaternion slerp(Quaternion end, float alpha) {
        float dot = dot(end);
        float absDot = dot < 0.0f ? -dot : dot;
        float scale0 = 1.0f - alpha;
        float scale1 = alpha;
        if (1.0f - absDot > 0.1d) {
            double angle = Math.acos(absDot);
            double invSinTheta = 1.0d / Math.sin(angle);
            scale0 = (float) (Math.sin(((double) (1.0f - alpha)) * angle) * invSinTheta);
            scale1 = (float) (Math.sin(((double) alpha) * angle) * invSinTheta);
        }
        if (dot < 0.0f) {
            scale1 = -scale1;
        }
        this.x = (this.x * scale0) + (end.x * scale1);
        this.y = (this.y * scale0) + (end.y * scale1);
        this.z = (this.z * scale0) + (end.z * scale1);
        this.w = (this.w * scale0) + (end.w * scale1);
        return this;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Quaternion)) {
            return false;
        }
        Quaternion comp = (Quaternion) o;
        return this.x == comp.x && this.y == comp.y && this.z == comp.z && this.w == comp.w;
    }

    public float dot(Quaternion other) {
        return (this.x * other.x) + (this.y * other.y) + (this.z * other.z) + (this.w * other.w);
    }

    public Quaternion mul(float scalar) {
        this.x *= scalar;
        this.y *= scalar;
        this.z *= scalar;
        this.w *= scalar;
        return this;
    }
}
