package android.support.v4.view;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    private final DataSetObservable LV = new DataSetObservable();
    private DataSetObserver LW;

    public void a(Parcelable parcelable, ClassLoader classLoader) {
    }

    public abstract boolean a(View view, Object obj);

    @Deprecated
    public void af(View view) {
    }

    @Deprecated
    public void ag(View view) {
    }

    public int at(Object obj) {
        return -1;
    }

    @Deprecated
    public void b(View view, int i, Object obj) {
    }

    public CharSequence bT(int i) {
        return null;
    }

    public float bU(int i) {
        return 1.0f;
    }

    public Parcelable ge() {
        return null;
    }

    public abstract int getCount();

    public void k(ViewGroup viewGroup) {
        af(viewGroup);
    }

    public Object b(ViewGroup viewGroup, int i) {
        return q(viewGroup, i);
    }

    public void a(ViewGroup viewGroup, int i, Object obj) {
        a((View) viewGroup, i, obj);
    }

    public void b(ViewGroup viewGroup, int i, Object obj) {
        b((View) viewGroup, i, obj);
    }

    public void l(ViewGroup viewGroup) {
        ag(viewGroup);
    }

    @Deprecated
    public Object q(View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    public void a(View view, int i, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public void notifyDataSetChanged() {
        synchronized (this) {
            if (this.LW != null) {
                this.LW.onChanged();
            }
        }
        this.LV.notifyChanged();
    }

    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        this.LV.registerObserver(dataSetObserver);
    }

    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.LV.unregisterObserver(dataSetObserver);
    }

    void a(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.LW = dataSetObserver;
        }
    }
}
