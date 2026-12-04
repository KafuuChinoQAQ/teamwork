package android.support.v7.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements r {
    protected LayoutInflater RR;
    protected Context aaH;
    protected LayoutInflater aaI;
    private int aaJ;
    private int aaK;
    protected s aaL;
    protected j kB;
    private int kF;
    private r.a kZ;
    protected Context mContext;

    public abstract void a(l lVar, s.a aVar);

    public boolean a(int i, l lVar) {
        return true;
    }

    @Override // android.support.v7.view.menu.r
    public boolean a(j jVar, l lVar) {
        return false;
    }

    @Override // android.support.v7.view.menu.r
    public boolean b(j jVar, l lVar) {
        return false;
    }

    @Override // android.support.v7.view.menu.r
    public boolean bY() {
        return false;
    }

    public c(Context context, int i, int i2) {
        this.aaH = context;
        this.aaI = LayoutInflater.from(context);
        this.aaJ = i;
        this.aaK = i2;
    }

    @Override // android.support.v7.view.menu.r
    public void a(Context context, j jVar) {
        this.mContext = context;
        this.RR = LayoutInflater.from(this.mContext);
        this.kB = jVar;
    }

    public s d(ViewGroup viewGroup) {
        if (this.aaL == null) {
            this.aaL = (s) this.aaI.inflate(this.aaJ, viewGroup, false);
            this.aaL.a(this.kB);
            o(true);
        }
        return this.aaL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.support.v7.view.menu.r
    public void o(boolean z) {
        ViewGroup viewGroup = (ViewGroup) this.aaL;
        if (viewGroup == null) {
            return;
        }
        j jVar = this.kB;
        int i = 0;
        if (jVar != null) {
            jVar.lu();
            ArrayList<l> arrayListLt = this.kB.lt();
            int size = arrayListLt.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                l lVar = arrayListLt.get(i3);
                if (a(i2, lVar)) {
                    View childAt = viewGroup.getChildAt(i2);
                    l itemData = childAt instanceof s.a ? ((s.a) childAt).getItemData() : null;
                    View viewA = a(lVar, childAt, viewGroup);
                    if (lVar != itemData) {
                        viewA.setPressed(false);
                        viewA.jumpDrawablesToCurrentState();
                    }
                    if (viewA != childAt) {
                        A(viewA, i2);
                    }
                    i2++;
                }
            }
            i = i2;
        }
        while (i < viewGroup.getChildCount()) {
            if (!c(viewGroup, i)) {
                i++;
            }
        }
    }

    protected void A(View view, int i) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.aaL).addView(view, i);
    }

    protected boolean c(ViewGroup viewGroup, int i) {
        viewGroup.removeViewAt(i);
        return true;
    }

    @Override // android.support.v7.view.menu.r
    public void a(r.a aVar) {
        this.kZ = aVar;
    }

    public r.a ld() {
        return this.kZ;
    }

    public s.a s(ViewGroup viewGroup) {
        return (s.a) this.aaI.inflate(this.aaK, viewGroup, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View a(l lVar, View view, ViewGroup viewGroup) {
        s.a aVarS;
        if (view instanceof s.a) {
            aVarS = (s.a) view;
        } else {
            aVarS = s(viewGroup);
        }
        a(lVar, aVarS);
        return (View) aVarS;
    }

    @Override // android.support.v7.view.menu.r
    public void a(j jVar, boolean z) {
        r.a aVar = this.kZ;
        if (aVar != null) {
            aVar.a(jVar, z);
        }
    }

    @Override // android.support.v7.view.menu.r
    public boolean a(x xVar) {
        r.a aVar = this.kZ;
        if (aVar != null) {
            return aVar.d(xVar);
        }
        return false;
    }

    @Override // android.support.v7.view.menu.r
    public int getId() {
        return this.kF;
    }

    public void setId(int i) {
        this.kF = i;
    }
}
