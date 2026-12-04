package android.support.v7.g;

import android.support.v7.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d {
    private final RecyclerView.a YM;

    public a(RecyclerView.a aVar) {
        this.YM = aVar;
    }

    @Override // android.support.v7.g.d
    public void S(int i, int i2) {
        this.YM.notifyItemRangeInserted(i, i2);
    }

    @Override // android.support.v7.g.d
    public void T(int i, int i2) {
        this.YM.notifyItemRangeRemoved(i, i2);
    }

    @Override // android.support.v7.g.d
    public void U(int i, int i2) {
        this.YM.notifyItemMoved(i, i2);
    }

    @Override // android.support.v7.g.d
    public void a(int i, int i2, Object obj) {
        this.YM.notifyItemRangeChanged(i, i2, obj);
    }
}
