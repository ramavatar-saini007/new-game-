package Extensions;

/* JADX INFO: compiled from: CRunMultipleTouch.java */
/* JADX INFO: loaded from: classes13.dex */
class PDollarRecognizer {
    public int NumPoints = 32;
    public TPoint Origin = new TPoint(0.0d, 0.0d, 0);
    public double gesturePercent = 0.0d;
    public int gestureNumber = -1;
    public String gestureName = "";
    public PointCloud[] PointClouds = new PointCloud[0];

    PDollarRecognizer() {
    }

    public void Recognize(TPoint[] points, String name) {
        TPoint[] points2 = TranslateTo(Scale(Resample(points, this.NumPoints)), this.Origin);
        double b = 1000000.0d;
        int u = -1;
        if (name == null) {
            for (int i = 0; i < this.PointClouds.length; i++) {
                double d = GreedyCloudMatch(points2, this.PointClouds[i]);
                if (d < b) {
                    b = d;
                    u = i;
                }
            }
        } else {
            int num = 0;
            while (num < this.PointClouds.length && name.compareTo(this.PointClouds[num].Name) != 0) {
                num++;
            }
            if (num < this.PointClouds.length) {
                b = GreedyCloudMatch(points2, this.PointClouds[num]);
                u = num;
            }
        }
        this.gesturePercent = Math.max((b - 2.0d) / (-2.0d), 0.0d);
        if (this.gesturePercent > 0.0d) {
            this.gestureNumber = u;
            this.gestureName = u != -1 ? this.PointClouds[u].Name : "";
        } else {
            this.gestureName = "";
            this.gestureNumber = -1;
        }
    }

    public int AddGesture(String name, TPoint[] points) {
        int num = 0;
        while (num < this.PointClouds.length && name.compareTo(this.PointClouds[num].Name) != 0) {
            num++;
        }
        if (num < this.PointClouds.length) {
            this.PointClouds[num] = new PointCloud(this, name, points);
        } else {
            PointCloud[] oldArray = this.PointClouds;
            this.PointClouds = new PointCloud[oldArray.length + 1];
            for (int n = 0; n < oldArray.length; n++) {
                this.PointClouds[n] = oldArray[n];
            }
            this.PointClouds[this.PointClouds.length - 1] = new PointCloud(this, name, points);
        }
        return num;
    }

    public void ClearGestures() {
        this.PointClouds = new PointCloud[0];
    }

    public double GreedyCloudMatch(TPoint[] points, PointCloud P) {
        int step = (int) Math.pow(points.length, 1.0d - 0.5d);
        double min = 1.0E9d;
        for (int i = 0; i < points.length; i += step) {
            double d1 = CloudDistance(points, P.Points, i);
            double d2 = CloudDistance(P.Points, points, i);
            min = Math.min(min, Math.min(d1, d2));
        }
        return min;
    }

    public double CloudDistance(TPoint[] pts1, TPoint[] pts2, int start) {
        boolean[] matched = new boolean[pts1.length];
        for (int k = 0; k < pts1.length; k++) {
            matched[k] = false;
        }
        double sum = 0.0d;
        int i = start;
        do {
            int index = -1;
            double min = 1.0E9d;
            for (int j = 0; j < matched.length; j++) {
                if (!matched[j]) {
                    double d = Distance(pts1[i], pts2[j]);
                    if (d < min) {
                        min = d;
                        index = j;
                    }
                }
            }
            matched[index] = true;
            double weight = 1.0d - (((double) (((i - start) + pts1.length) % pts1.length)) / ((double) pts1.length));
            sum += weight * min;
            i = (i + 1) % pts1.length;
        } while (i != start);
        return sum;
    }

    public TPoint[] Resample(TPoint[] points, int n) {
        double I;
        double I2 = PathLength(points) / ((double) (n - 1));
        boolean z = true;
        TPoint[] newpoints = {points[0]};
        int i = 1;
        TPoint[] points2 = points;
        TPoint[] newpoints2 = newpoints;
        double D = 0.0d;
        while (i < points2.length) {
            if (points2[i].ID == points2[i - 1].ID) {
                double d = Distance(points2[i - 1], points2[i]);
                if (D + d >= I2) {
                    double d2 = points2[i - 1].X;
                    double d3 = (I2 - D) / d;
                    I = I2;
                    double I3 = points2[i].X;
                    double qx = d2 + (d3 * (I3 - points2[i - 1].X));
                    double qy = points2[i - 1].Y + (((I - D) / d) * (points2[i].Y - points2[i - 1].Y));
                    TPoint q = new TPoint(qx, qy, points2[i].ID);
                    TPoint[] newpoints3 = insertPoint(newpoints2, newpoints2.length, q);
                    points2 = insertPoint(points2, i, q);
                    D = 0.0d;
                    newpoints2 = newpoints3;
                } else {
                    I = I2;
                    D += d;
                }
            } else {
                I = I2;
            }
            i++;
            z = z;
            I2 = I;
        }
        while (newpoints2.length < n) {
            newpoints2 = insertPoint(newpoints2, newpoints2.length, new TPoint(points2[points2.length - 1].X, points2[points2.length - 1].Y, points2[points2.length - 1].ID));
        }
        return newpoints2;
    }

    public TPoint[] insertPoint(TPoint[] points, int position, TPoint point) {
        int l = points.length + 1;
        TPoint[] points2 = new TPoint[l];
        for (int c = 0; c < position; c++) {
            points2[c] = points[c];
        }
        for (int c2 = l - 1; c2 > position; c2--) {
            points2[c2] = points[c2 - 1];
        }
        points2[position] = point;
        return points2;
    }

    public TPoint[] Scale(TPoint[] points) {
        double minX = 1.0E9d;
        double maxX = -1.0E9d;
        double minY = 1.0E9d;
        double maxY = -1.0E9d;
        for (int i = 0; i < points.length; i++) {
            minX = Math.min(minX, points[i].X);
            minY = Math.min(minY, points[i].Y);
            maxX = Math.max(maxX, points[i].X);
            maxY = Math.max(maxY, points[i].Y);
        }
        double size = Math.max(maxX - minX, maxY - minY);
        TPoint[] newpoints = new TPoint[points.length];
        for (int i2 = 0; i2 < points.length; i2++) {
            double qx = (points[i2].X - minX) / size;
            double qy = (points[i2].Y - minY) / size;
            newpoints[i2] = new TPoint(qx, qy, points[i2].ID);
        }
        return newpoints;
    }

    public TPoint[] TranslateTo(TPoint[] points, TPoint pt) {
        TPoint c = Centroid(points);
        TPoint[] newpoints = new TPoint[points.length];
        for (int i = 0; i < points.length; i++) {
            double qx = (points[i].X + pt.X) - c.X;
            double qy = (points[i].Y + pt.Y) - c.Y;
            newpoints[i] = new TPoint(qx, qy, points[i].ID);
        }
        return newpoints;
    }

    public TPoint Centroid(TPoint[] points) {
        double x = 0.0d;
        double y = 0.0d;
        for (int i = 0; i < points.length; i++) {
            x += points[i].X;
            y += points[i].Y;
        }
        int i2 = points.length;
        return new TPoint(x / ((double) i2), y / ((double) points.length), 0);
    }

    public double PathDistance(TPoint[] pts1, TPoint[] pts2) {
        double d = 0.0d;
        for (int i = 0; i < pts1.length; i++) {
            d += Distance(pts1[i], pts2[i]);
        }
        int i2 = pts1.length;
        return d / ((double) i2);
    }

    public double PathLength(TPoint[] points) {
        double d = 0.0d;
        for (int i = 1; i < points.length; i++) {
            if (points[i].ID == points[i - 1].ID) {
                d += Distance(points[i - 1], points[i]);
            }
        }
        return d;
    }

    public double Distance(TPoint p1, TPoint p2) {
        double dx = p2.X - p1.X;
        double dy = p2.Y - p1.Y;
        return Math.sqrt((dx * dx) + (dy * dy));
    }
}
