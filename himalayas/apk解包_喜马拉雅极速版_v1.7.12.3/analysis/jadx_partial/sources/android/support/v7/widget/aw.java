package android.support.v7.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class aw extends RecyclerView.f {
    boolean aqc = true;

    public void D(RecyclerView.v vVar) {
    }

    public void E(RecyclerView.v vVar) {
    }

    public void F(RecyclerView.v vVar) {
    }

    public void G(RecyclerView.v vVar) {
    }

    public void H(RecyclerView.v vVar) {
    }

    public void I(RecyclerView.v vVar) {
    }

    public abstract boolean a(RecyclerView.v vVar);

    public abstract boolean a(RecyclerView.v vVar, int i, int i2, int i3, int i4);

    public abstract boolean a(RecyclerView.v vVar, RecyclerView.v vVar2, int i, int i2, int i3, int i4);

    public abstract boolean c(RecyclerView.v vVar);

    public void d(RecyclerView.v vVar, boolean z) {
    }

    public void e(RecyclerView.v vVar, boolean z) {
    }

    @Override // android.support.v7.widget.RecyclerView.f
    public boolean i(RecyclerView.v vVar) {
        return !this.aqc || vVar.isInvalid();
    }

    @Override // android.support.v7.widget.RecyclerView.f
    public boolean f(RecyclerView.v vVar, RecyclerView.f.c cVar, RecyclerView.f.c cVar2) {
        int i = cVar.left;
        int i2 = cVar.top;
        View view = vVar.itemView;
        int left = cVar2 == null ? view.getLeft() : cVar2.left;
        int top = cVar2 == null ? view.getTop() : cVar2.top;
        if (!vVar.isRemoved() && (i != left || i2 != top)) {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            return a(vVar, i, i2, left, top);
        }
        return a(vVar);
    }

    @Override // android.support.v7.widget.RecyclerView.f
    public boolean g(RecyclerView.v vVar, RecyclerView.f.c cVar, RecyclerView.f.c cVar2) {
        if (cVar != null && (cVar.left != cVar2.left || cVar.top != cVar2.top)) {
            return a(vVar, cVar.left, cVar.top, cVar2.left, cVar2.top);
        }
        return c(vVar);
    }

    @Override // android.support.v7.widget.RecyclerView.f
    public boolean h(RecyclerView.v vVar, RecyclerView.f.c cVar, RecyclerView.f.c cVar2) {
        if (cVar.left != cVar2.left || cVar.top != cVar2.top) {
            return a(vVar, cVar.left, cVar.top, cVar2.left, cVar2.top);
        }
        y(vVar);
        return false;
    }

    @Override // android.support.v7.widget.RecyclerView.f
    public boolean a(RecyclerView.v vVar, RecyclerView.v vVar2, RecyclerView.f.c cVar, RecyclerView.f.c cVar2) {
        int i;
        int i2;
        int i3 = cVar.left;
        int i4 = cVar.top;
        if (vVar2.shouldIgnore()) {
            int i5 = cVar.left;
            i2 = cVar.top;
            i = i5;
        } else {
            i = cVar2.left;
            i2 = cVar2.top;
        }
        return a(vVar, vVar2, i3, i4, i, i2);
    }

    public final void x(RecyclerView.v vVar) {
        E(vVar);
        n(vVar);
    }

    public final void y(RecyclerView.v vVar) {
        I(vVar);
        n(vVar);
    }

    public final void z(RecyclerView.v vVar) {
        G(vVar);
        n(vVar);
    }

    public final void b(RecyclerView.v vVar, boolean z) {
        e(vVar, z);
        n(vVar);
    }

    public final void A(RecyclerView.v vVar) {
        D(vVar);
    }

    public final void B(RecyclerView.v vVar) {
        H(vVar);
    }

    public final void C(RecyclerView.v vVar) {
        F(vVar);
    }

    public final void c(RecyclerView.v vVar, boolean z) {
        d(vVar, z);
    }
}
