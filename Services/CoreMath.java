package Services;

/* JADX INFO: loaded from: classes7.dex */
public class CoreMath {
    public static final double M_PI = 3.141592653589793d;
    public static final Vec2f Vec2fZero = new Vec2f(0.0d, 0.0d);
    public static final Vec2f Vec2fOne = new Vec2f(1.0d, 1.0d);
    public static final Vec2i Vec2iZero = new Vec2i(0, 0);
    public static final Vec2i Vec2iOne = new Vec2i(1, 1);

    public static native float Q_rsqrt(float f);

    public double degreesToRadians(double degrees) {
        return (3.141592653589793d * degrees) / 180.0d;
    }

    public double radiansToDegrees(double radians) {
        double ret = (180.0d * radians) / 3.141592653589793d;
        if (ret < 0.0d) {
            return 360.0d + ret;
        }
        return ret;
    }

    public static class Vec2f {
        public double x;
        public double y;

        public Vec2f() {
        }

        public Vec2f(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public Vec2f(Vec2f rhs) {
            this.x = rhs.x;
            this.y = rhs.y;
        }

        public static double distanceBetweenPositions(Vec2f a, Vec2f b) {
            double dX = b.x - a.x;
            double dY = b.y - a.y;
            return Math.sqrt((dX * dX) + (dY * dY));
        }

        static Vec2f interpolate(Vec2f a, Vec2f b, double step) {
            return new Vec2f(a.x + ((b.x - a.x) * step), a.y + ((b.y - a.y) * step));
        }

        public double distanceToPosition(Vec2f point) {
            double dX = point.x - this.x;
            double dY = point.y - this.y;
            return Math.sqrt((dX * dX) + (dY * dY));
        }

        public void normalize() {
            double len = Math.sqrt((this.x * this.x) + (this.y * this.y));
            if (len > 0.0d) {
                double inv = 1.0d / len;
                this.x *= inv;
                this.y *= inv;
            } else {
                this.x = 0.0d;
                this.y = 0.0d;
            }
        }

        public Vec2f normalized() {
            double len = Math.sqrt((this.x * this.x) + (this.y * this.y));
            if (len > 0.0d) {
                Vec2f ret = new Vec2f(this.x, this.y);
                double inv = 1.0d / len;
                ret.x *= inv;
                ret.y *= inv;
            }
            return new Vec2f(CoreMath.Vec2fZero);
        }

        public void normaliseFast() {
            double len = CoreMath.Q_rsqrt((float) ((this.x * this.x) + (this.y * this.y)));
            if (len > 0.0d) {
                double inv = 1.0d / len;
                this.x *= inv;
                this.y *= inv;
            } else {
                this.x = 0.0d;
                this.y = 0.0d;
            }
        }

        public Vec2f normalizedFast() {
            Vec2f ret = new Vec2f(this);
            ret.normaliseFast();
            return ret;
        }
    }

    public static class Vec2i {
        public int x;
        public int y;

        public Vec2i() {
        }

        public Vec2i(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public Vec2i(Vec2f fVec) {
            this.x = (int) fVec.x;
            this.y = (int) fVec.y;
        }
    }

    public static class Mat3f {
        double a;
        double b;
        double c;
        double d;
        double e;
        double f;
        double g;
        double h;
        double i;

        public static Mat3f identity() {
            Mat3f ret = new Mat3f();
            ret.a = 1.0d;
            ret.d = 0.0d;
            ret.g = 0.0d;
            ret.b = 0.0d;
            ret.e = 1.0d;
            ret.h = 0.0d;
            ret.c = 0.0d;
            ret.f = 0.0d;
            ret.i = 1.0d;
            return ret;
        }

        public static Mat3f zero() {
            Mat3f ret = new Mat3f();
            ret.a = 0.0d;
            ret.d = 0.0d;
            ret.g = 0.0d;
            ret.b = 0.0d;
            ret.e = 0.0d;
            ret.h = 0.0d;
            ret.c = 0.0d;
            ret.f = 0.0d;
            ret.i = 0.0d;
            return ret;
        }

        public static Mat3f identityFlippedY() {
            Mat3f ret = new Mat3f();
            ret.a = 1.0d;
            ret.d = 0.0d;
            ret.g = 0.0d;
            ret.b = 0.0d;
            ret.e = -1.0d;
            ret.h = 0.0d;
            ret.c = 0.0d;
            ret.f = 1.0d;
            ret.i = 1.0d;
            return ret;
        }

        public static Mat3f translationMatrix(double x, double y) {
            Mat3f ret = new Mat3f();
            ret.a = 1.0d;
            ret.d = 0.0d;
            ret.g = 0.0d;
            ret.b = 0.0d;
            ret.e = 1.0d;
            ret.h = 0.0d;
            ret.c = x;
            ret.f = y;
            ret.i = 1.0d;
            return ret;
        }

        public static Mat3f translationMatrix(double x, double y, double z) {
            Mat3f ret = new Mat3f();
            ret.a = 1.0d;
            ret.d = 0.0d;
            ret.g = 0.0d;
            ret.b = 0.0d;
            ret.e = 1.0d;
            ret.h = 0.0d;
            ret.c = x;
            ret.f = y;
            ret.i = z;
            return ret;
        }

        public static Mat3f scaleMatrix(double x, double y, double z) {
            Mat3f ret = new Mat3f();
            ret.a = x;
            ret.d = 0.0d;
            ret.g = 0.0d;
            ret.b = 0.0d;
            ret.e = y;
            ret.h = 0.0d;
            ret.c = 0.0d;
            ret.f = 0.0d;
            ret.i = z;
            return ret;
        }

        public static Mat3f scaleMatrix(double x, double y) {
            Mat3f ret = new Mat3f();
            ret.a = x;
            ret.d = 0.0d;
            ret.g = 0.0d;
            ret.b = 0.0d;
            ret.e = y;
            ret.h = 0.0d;
            ret.c = 0.0d;
            ret.f = 0.0d;
            ret.i = 1.0d;
            return ret;
        }

        public static Mat3f multiply(Mat3f a, Mat3f b) {
            Mat3f ret = new Mat3f();
            ret.a = (b.a * a.a) + (b.d * a.b) + (b.g * a.c);
            ret.b = (b.b * a.a) + (b.e * a.b) + (b.h * a.c);
            ret.c = (b.c * a.a) + (b.f * a.b) + (b.i * a.c);
            ret.d = (b.a * a.d) + (b.d * a.e) + (b.g * a.f);
            ret.e = (b.b * a.d) + (b.e * a.e) + (b.h * a.f);
            ret.f = (b.c * a.d) + (b.f * a.e) + (b.i * a.f);
            ret.g = (b.a * a.g) + (b.d * a.h) + (b.g * a.i);
            ret.h = (b.b * a.g) + (b.e * a.h) + (b.h * a.i);
            ret.i = (b.c * a.g) + (b.f * a.h) + (b.i * a.i);
            return ret;
        }

        public static Mat3f multiply(Mat3f a, Mat3f b, Mat3f c, Mat3f d) {
            Mat3f first = multiply(a, b);
            Mat3f second = multiply(c, d);
            return multiply(first, second);
        }

        public static Mat3f objectMatrix(Vec2f position, Vec2f size, Vec2f center) {
            Mat3f ret = new Mat3f();
            ret.a = size.x;
            ret.d = 0.0d;
            ret.g = 0.0d;
            ret.b = 0.0d;
            ret.e = size.y;
            ret.h = 0.0d;
            ret.c = position.x - center.x;
            ret.f = position.y - center.y;
            ret.i = 1.0d;
            return ret;
        }

        public static Mat3f objectRotationMatrix(Vec2f position, Vec2f size, Vec2f scale, Vec2f center, double angle) {
            double radians = (-angle) * 0.01745329238474369d;
            double sino = Math.sin(radians);
            double coso = Math.cos(radians);
            double sxCoso = scale.x * coso;
            double syCoso = scale.y * coso;
            double sxSino = scale.x * sino;
            double sySino = scale.y * sino;
            Mat3f ret = new Mat3f();
            ret.a = size.x * sxCoso;
            ret.d = size.x * sxSino;
            ret.g = 0.0d;
            ret.b = (-size.y) * sySino;
            ret.e = size.y * syCoso;
            ret.h = 0.0d;
            ret.c = (position.x - (center.x * sxCoso)) + (center.y * sySino);
            ret.f = (position.y - (center.y * syCoso)) - (center.x * sxSino);
            ret.i = 1.0d;
            return ret;
        }

        public static Mat3f orthogonalProjectionMatrix(int x, int y, int w, int h) {
            double left = x;
            double right = x + w;
            double top = y;
            double bottom = y + h;
            double tx = (-(right + left)) / (right - left);
            double ty = (-(top + bottom)) / (top - bottom);
            Mat3f ret = new Mat3f();
            ret.a = 2.0d / (right - left);
            ret.d = 0.0d;
            ret.g = 0.0d;
            ret.b = 0.0d;
            ret.e = 2.0d / (top - bottom);
            ret.h = 0.0d;
            ret.c = tx;
            ret.f = ty;
            ret.i = 0.0d;
            return ret;
        }

        public static Mat3f textureMatrix(double x, double y, double w, double h, double textureWidth, double textureHeight) {
            double invW = 1.0d / textureWidth;
            double invH = 1.0d / textureHeight;
            Mat3f ret = new Mat3f();
            ret.a = w * invW;
            ret.d = 0.0d;
            ret.g = 0.0d;
            ret.b = 0.0d;
            ret.e = h * invH;
            ret.h = 0.0d;
            ret.c = x * invW;
            ret.f = y * invH;
            ret.i = 1.0d;
            return ret;
        }

        public static Mat3f textureMatrixFlipped(double x, double y, double w, double h, double o, double textureWidth, double textureHeight) {
            double invW = 1.0d / textureWidth;
            double invH = 1.0d / textureHeight;
            Mat3f ret = new Mat3f();
            ret.a = w * invW;
            ret.d = 0.0d;
            ret.g = 0.0d;
            ret.b = 0.0d;
            ret.e = -(h * invH);
            ret.h = 0.0d;
            ret.c = x * invW;
            ret.f = (o * invH) - (y * invH);
            ret.i = 1.0d;
            return ret;
        }

        public static Mat3f maskspaceToWorldspace(Vec2f position, Vec2f hotspot, Vec2f scale, double angle) {
            double radians = (-angle) * 0.01745329238474369d;
            double cosa = Math.cos(radians);
            double sina = Math.sin(radians);
            double sxa = scale.x;
            double sya = scale.y;
            double pxa = position.x;
            double pxa2 = position.y;
            double pya = hotspot.x;
            double hxa = hotspot.y;
            Mat3f ret = new Mat3f();
            ret.a = cosa * sxa;
            ret.d = (-sina) * sya;
            ret.g = ((-cosa) * pya * sxa) + (hxa * sina * sya) + pxa;
            ret.b = sina * sxa;
            ret.e = cosa * sya;
            ret.h = ((((-cosa) * hxa) * sya) - ((pya * sina) * sxa)) + pxa2;
            ret.c = 0.0d;
            ret.f = 0.0d;
            ret.i = 1.0d;
            return ret;
        }

        public static Mat3f worldspaceToMaskspace(Vec2f position, Vec2f hotspot, Vec2f scale, double angle) {
            double radians = 0.01745329238474369d * angle;
            double cosb = Math.cos(radians);
            double sinb = Math.sin(radians);
            double sxb = 1.0d / scale.x;
            double syb = 1.0d / scale.y;
            double pxb = position.x;
            double pyb = position.y;
            double pyb2 = hotspot.x;
            double hxb = hotspot.y;
            Mat3f ret = new Mat3f();
            ret.a = cosb * sxb;
            ret.d = (-sinb) * sxb;
            ret.g = ((-cosb) * pxb * sxb) + pyb2 + (pyb * sinb * sxb);
            ret.b = sinb * syb;
            ret.e = cosb * syb;
            ret.h = ((((-cosb) * pyb) * syb) + hxb) - ((pxb * sinb) * syb);
            ret.c = 0.0d;
            ret.f = 0.0d;
            ret.i = 1.0d;
            return ret;
        }

        public static Mat3f maskspaceToMaskspace(Vec2f positionA, Vec2f hotspotA, Vec2f scaleA, double angleA, Vec2f positionB, Vec2f hotspotB, Vec2f scaleB, double angleB) {
            double radiansA = (-angleA) * 0.01745329238474369d;
            double cosa = Math.cos(radiansA);
            double sina = Math.sin(radiansA);
            double sxa = scaleA.x;
            double sya = scaleA.y;
            double sya2 = positionA.x;
            double pxa = positionA.y;
            double pya = hotspotA.x;
            double hxa = hotspotA.y;
            double radiansB = 0.01745329238474369d * angleB;
            double cosb = Math.cos(radiansB);
            double sinb = Math.sin(radiansB);
            double hya = scaleB.x;
            double sxb = 1.0d / hya;
            double syb = 1.0d / scaleB.y;
            double pxb = positionB.x;
            double pxb2 = positionB.y;
            double hxb = hotspotB.x;
            double hxb2 = hotspotB.y;
            Mat3f ret = new Mat3f();
            double hyb = (((cosa * cosb) * sxa) * sxb) - (((sina * sinb) * sxa) * sxb);
            ret.a = hyb;
            ret.d = ((((-cosa) * sinb) * sxb) * sya) - (((cosb * sina) * sxb) * sya);
            ret.g = ((((((((hxa * sinb) * sxb) * sya) - (((cosb * pya) * sxa) * sxb)) * cosa) + ((((((hxa * sina) * sya) + sya2) - pxb) * cosb) * sxb)) + ((((pya * sina) * sinb) * sxa) * sxb)) + hxb) - (((pxa - pxb2) * sinb) * sxb);
            ret.b = (cosa * sinb * sxa * syb) + (cosb * sina * sxa * syb);
            ret.e = (((cosa * cosb) * sya) * syb) - (((sina * sinb) * sya) * syb);
            ret.h = ((((((((((-cosb) * hxa) * sya) * syb) - (((pya * sinb) * sxa) * syb)) * cosa) - ((((((pya * sina) * sxa) - pxa) + pxb2) * cosb) * syb)) + ((((hxa * sina) * sinb) * sya) * syb)) + hxb2) + ((sya2 * sinb) * syb)) - ((pxb * sinb) * syb);
            ret.c = 0.0d;
            ret.f = 0.0d;
            ret.i = 1.0d;
            return ret;
        }

        public Mat3f transpose() {
            Mat3f ret = new Mat3f();
            ret.a = this.a;
            ret.d = this.d;
            ret.g = this.g;
            ret.b = this.b;
            ret.e = this.e;
            ret.h = this.h;
            ret.c = this.c;
            ret.f = this.f;
            ret.i = this.i;
            return ret;
        }

        public double determinant() {
            return ((((((this.a * this.e) * this.i) + ((this.b * this.f) * this.g)) + ((this.c * this.d) * this.h)) - ((this.c * this.e) * this.g)) - ((this.b * this.d) * this.i)) - ((this.a * this.f) * this.h);
        }

        public Mat3f inverted() {
            double invD = 1.0d / determinant();
            Mat3f tr = new Mat3f();
            tr.a = ((this.e * this.i) - (this.f * this.h)) * invD;
            tr.b = ((this.c * this.h) - (this.b * this.i)) * invD;
            tr.c = ((this.b * this.f) - (this.c * this.e)) * invD;
            tr.d = ((this.f * this.g) - (this.d * this.i)) * invD;
            tr.e = ((this.a * this.i) - (this.c * this.g)) * invD;
            tr.f = ((this.c * this.d) - (this.a * this.f)) * invD;
            tr.g = ((this.d * this.h) - (this.e * this.g)) * invD;
            tr.h = ((this.g * this.b) - (this.a * this.h)) * invD;
            tr.i = ((this.a * this.e) - (this.b * this.d)) * invD;
            return tr;
        }

        public Mat3f flippedTexCoord(boolean flipX, boolean flipY) {
            double iW = this.a;
            double iH = this.e;
            double iX = this.c;
            double iY = this.f;
            double fX = flipX ? -1.0d : 1.0d;
            double fY = flipY ? -1.0d : 1.0d;
            double ftX = flipX ? 1.0d : 0.0d;
            double ftY = flipY ? 1.0d : 0.0d;
            Mat3f ret = new Mat3f();
            ret.a = fX * iW;
            ret.d = 0.0d;
            ret.g = 0.0d;
            ret.b = 0.0d;
            ret.e = fY * iH;
            ret.h = 0.0d;
            ret.c = (ftX * iW) + iX;
            ret.f = (ftY * iH) + iY;
            ret.i = 0.0d;
            return ret;
        }

        public Vec2f transformPoint(Vec2f p) {
            return new Vec2f((this.a * p.x) + (this.b * p.y) + this.c, (this.d * p.x) + (this.e * p.y) + this.f);
        }
    }

    public static class ColorRGBA {
        double a;
        double b;
        double g;
        double r;

        public ColorRGBA() {
        }

        public ColorRGBA(ColorRGBA ret) {
            this.r = ret.r;
            this.g = ret.g;
            this.b = ret.b;
            this.a = ret.a;
        }

        public ColorRGBA(int color) {
            this.r = (color & 255) / 255.0f;
            this.g = ((65280 & color) >> 8) / 255.0f;
            this.b = ((16711680 & color) >> 16) / 255.0f;
            this.a = 1.0d;
        }

        public ColorRGBA(double red, double green, double blue, double alpha) {
            this.r = red;
            this.g = green;
            this.b = blue;
            this.a = alpha;
        }
    }

    public static class GradientColor {
        public ColorRGBA a;
        public ColorRGBA b;
        public ColorRGBA c;
        public ColorRGBA d;

        public GradientColor() {
            this.a = new ColorRGBA();
            this.b = new ColorRGBA();
            this.c = new ColorRGBA();
            this.d = new ColorRGBA();
        }

        public GradientColor(int color) {
            this.a = new ColorRGBA(color);
            this.b = new ColorRGBA(color);
            this.c = new ColorRGBA(color);
            this.d = new ColorRGBA(color);
        }

        public GradientColor(ColorRGBA color) {
            this.a = new ColorRGBA(color);
            this.b = new ColorRGBA(color);
            this.c = new ColorRGBA(color);
            this.d = new ColorRGBA(color);
        }

        public GradientColor(ColorRGBA a, ColorRGBA b, boolean horizontal) {
            if (horizontal) {
                this.a = new ColorRGBA(a);
                this.c = new ColorRGBA(a);
                this.b = new ColorRGBA(b);
                this.d = new ColorRGBA(b);
                return;
            }
            this.a = new ColorRGBA(a);
            this.b = new ColorRGBA(a);
            this.c = new ColorRGBA(b);
            this.d = new ColorRGBA(b);
        }

        public GradientColor(ColorRGBA a, ColorRGBA b, ColorRGBA c, ColorRGBA d) {
            this.a = new ColorRGBA(a);
            this.b = new ColorRGBA(b);
            this.c = new ColorRGBA(c);
            this.d = new ColorRGBA(d);
        }

        public GradientColor(int a, int b, int c, int d) {
            this.a = new ColorRGBA(a);
            this.b = new ColorRGBA(b);
            this.c = new ColorRGBA(c);
            this.d = new ColorRGBA(d);
        }

        public GradientColor(int a, int b, boolean horizontal) {
            if (horizontal) {
                this.a = new ColorRGBA(a);
                this.c = new ColorRGBA(a);
                this.b = new ColorRGBA(b);
                this.d = new ColorRGBA(b);
                return;
            }
            this.a = new ColorRGBA(a);
            this.b = new ColorRGBA(a);
            this.c = new ColorRGBA(b);
            this.d = new ColorRGBA(b);
        }
    }
}
