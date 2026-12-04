package android.support.v4.widget;

import android.widget.ListView;

/* JADX INFO: loaded from: classes.dex */
public class j extends a {
    private final ListView Rq;

    @Override // android.support.v4.widget.a
    public boolean ci(int i) {
        return false;
    }

    public j(ListView listView) {
        super(listView);
        this.Rq = listView;
    }

    @Override // android.support.v4.widget.a
    public void G(int i, int i2) {
        k.a(this.Rq, i2);
    }

    @Override // android.support.v4.widget.a
    public boolean cj(int i) {
        ListView listView = this.Rq;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i2 = firstVisiblePosition + childCount;
        if (i > 0) {
            if (i2 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }
}
