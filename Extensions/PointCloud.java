package Extensions;

/* JADX INFO: compiled from: CRunMultipleTouch.java */
/* JADX INFO: loaded from: classes13.dex */
class PointCloud {
    public String Name;
    public TPoint[] Points;

    public PointCloud(PDollarRecognizer pRec, String name, TPoint[] points) {
        this.Name = name;
        this.Points = pRec.Resample(points, pRec.NumPoints);
        this.Points = pRec.Scale(this.Points);
        this.Points = pRec.TranslateTo(this.Points, pRec.Origin);
    }
}
