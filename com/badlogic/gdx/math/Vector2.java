package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.NumberUtils;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class Vector2 implements Serializable, Vector<Vector2> {
    public static final Vector2 X = new Vector2(1.0f, 0.0f);
    public static final Vector2 Y = new Vector2(0.0f, 1.0f);
    public static final Vector2 Zero = new Vector2(0.0f, 0.0f);
    private static final long serialVersionUID = 913902788239530931L;
    public float x;
    public float y;

    public Vector2() {
    }

    public Vector2(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public Vector2(Vector2 v) {
        set(v);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector2 cpy() {
        return new Vector2(this);
    }

    @Override // com.badlogic.gdx.math.Vector
    public float len() {
        return (float) Math.sqrt((this.x * this.x) + (this.y * this.y));
    }

    @Override // com.badlogic.gdx.math.Vector
    public float len2() {
        return (this.x * this.x) + (this.y * this.y);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector2 set(Vector2 v) {
        this.x = v.x;
        this.y = v.y;
        return this;
    }

    public Vector2 set(float x, float y) {
        this.x = x;
        this.y = y;
        return this;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector2 sub(Vector2 v) {
        this.x -= v.x;
        this.y -= v.y;
        return this;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector2 nor() {
        float len = len();
        if (len != 0.0f) {
            this.x /= len;
            this.y /= len;
        }
        return this;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector2 add(Vector2 v) {
        this.x += v.x;
        this.y += v.y;
        return this;
    }

    public Vector2 add(float x, float y) {
        this.x += x;
        this.y += y;
        return this;
    }

    @Override // com.badlogic.gdx.math.Vector
    public float dot(Vector2 v) {
        return (this.x * v.x) + (this.y * v.y);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector2 scl(float scalar) {
        this.x *= scalar;
        this.y *= scalar;
        return this;
    }

    public Vector2 mul(float scalar) {
        return scl(scalar);
    }

    public Vector2 scl(float x, float y) {
        this.x *= x;
        this.y *= y;
        return this;
    }

    public Vector2 mul(float x, float y) {
        return scl(x, y);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector2 scl(Vector2 v) {
        this.x *= v.x;
        this.y *= v.y;
        return this;
    }

    public Vector2 mul(Vector2 v) {
        return scl(v);
    }

    public Vector2 div(float value) {
        return scl(1.0f / value);
    }

    public Vector2 div(float vx, float vy) {
        return scl(1.0f / vx, 1.0f / vy);
    }

    public Vector2 div(Vector2 other) {
        return scl(1.0f / other.x, 1.0f / other.y);
    }

    @Override // com.badlogic.gdx.math.Vector
    public float dst(Vector2 v) {
        float x_d = v.x - this.x;
        float y_d = v.y - this.y;
        return (float) Math.sqrt((x_d * x_d) + (y_d * y_d));
    }

    public float dst(float x, float y) {
        float x_d = x - this.x;
        float y_d = y - this.y;
        return (float) Math.sqrt((x_d * x_d) + (y_d * y_d));
    }

    @Override // com.badlogic.gdx.math.Vector
    public float dst2(Vector2 v) {
        float x_d = v.x - this.x;
        float y_d = v.y - this.y;
        return (x_d * x_d) + (y_d * y_d);
    }

    public float dst2(float x, float y) {
        float x_d = x - this.x;
        float y_d = y - this.y;
        return (x_d * x_d) + (y_d * y_d);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector2 limit(float limit) {
        if (len2() > limit * limit) {
            nor();
            scl(limit);
        }
        return this;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector2 clamp(float min, float max) {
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

    public String toString() {
        return "[" + this.x + ":" + this.y + "]";
    }

    public Vector2 sub(float x, float y) {
        this.x -= x;
        this.y -= y;
        return this;
    }

    public Vector2 mul(Matrix3 mat) {
        float x = (this.x * mat.val[0]) + (this.y * mat.val[3]) + mat.val[6];
        float y = (this.x * mat.val[1]) + (this.y * mat.val[4]) + mat.val[7];
        this.x = x;
        this.y = y;
        return this;
    }

    public float crs(Vector2 v) {
        return (this.x * v.y) - (this.y * v.x);
    }

    public float crs(float x, float y) {
        return (this.x * y) - (this.y * x);
    }

    public float angle() {
        float angle = ((float) Math.atan2(this.y, this.x)) * 57.295776f;
        return angle < 0.0f ? angle + 360.0f : angle;
    }

    public Vector2 setAngle(float degrees) {
        set(len(), 0.0f);
        rotate(degrees);
        return this;
    }

    public Vector2 rotate(float degrees) {
        float rad = 0.017453292f * degrees;
        float cos = (float) Math.cos(rad);
        float sin = (float) Math.sin(rad);
        float newX = (this.x * cos) - (this.y * sin);
        float newY = (this.x * sin) + (this.y * cos);
        this.x = newX;
        this.y = newY;
        return this;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector2 lerp(Vector2 target, float alpha) {
        float invAlpha = 1.0f - alpha;
        this.x = (this.x * invAlpha) + (target.x * alpha);
        this.y = (this.y * invAlpha) + (target.y * alpha);
        return this;
    }

    public int hashCode() {
        int result = (1 * 31) + NumberUtils.floatToIntBits(this.x);
        return (result * 31) + NumberUtils.floatToIntBits(this.y);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Vector2 other = (Vector2) obj;
        if (NumberUtils.floatToIntBits(this.x) == NumberUtils.floatToIntBits(other.x) && NumberUtils.floatToIntBits(this.y) == NumberUtils.floatToIntBits(other.y)) {
            return true;
        }
        return false;
    }

    public boolean epsilonEquals(Vector2 obj, float epsilon) {
        if (obj == null || Math.abs(obj.x - this.x) > epsilon || Math.abs(obj.y - this.y) > epsilon) {
            return false;
        }
        return true;
    }

    public boolean epsilonEquals(float x, float y, float epsilon) {
        return Math.abs(x - this.x) <= epsilon && Math.abs(y - this.y) <= epsilon;
    }
}
