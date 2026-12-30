package Services;

/* JADX INFO: loaded from: classes7.dex */
public class CRect {
    public int left = 0;
    public int top = 0;
    public int right = 0;
    public int bottom = 0;

    public void load(CFile file) {
        this.left = file.readAInt();
        this.top = file.readAInt();
        this.right = file.readAInt();
        this.bottom = file.readAInt();
    }

    public void copyRect(CRect srce) {
        this.left = srce.left;
        this.right = srce.right;
        this.top = srce.top;
        this.bottom = srce.bottom;
    }

    public boolean ptInRect(int x, int y) {
        if (x >= this.left && x < this.right && y >= this.top && y < this.bottom) {
            return true;
        }
        return false;
    }

    public boolean intersectRect(CRect rc) {
        if ((this.left >= rc.left && this.left < rc.right) || ((this.right >= rc.left && this.right < rc.right) || ((rc.left >= this.left && rc.left < this.right) || (rc.right >= this.left && rc.right < this.right)))) {
            if (this.top >= rc.top && this.top < rc.bottom) {
                return true;
            }
            if (this.bottom >= rc.top && this.bottom < rc.bottom) {
                return true;
            }
            if (rc.top >= this.top && rc.top < this.bottom) {
                return true;
            }
            if (rc.bottom >= this.top && rc.bottom < this.bottom) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void inflateRect(int dx, int dy) {
        this.left -= dx;
        this.top -= dy;
        this.right += dx;
        this.top += dy;
    }
}
