package android.support.v7.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public class q {
    private final int aaQ;
    private final int aaR;
    private final boolean aaS;
    private int aba;
    private boolean abh;
    private r.a abi;
    private PopupWindow.OnDismissListener abk;
    private o acF;
    private final PopupWindow.OnDismissListener acG;
    private final j kB;
    private final Context mContext;
    private View ps;

    public q(Context context, j jVar, View view, boolean z, int i) {
        this(context, jVar, view, z, i, 0);
    }

    public q(Context context, j jVar, View view, boolean z, int i, int i2) {
        this.aba = 8388611;
        this.acG = new PopupWindow.OnDismissListener() { // from class: android.support.v7.view.menu.q.1
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                q.this.onDismiss();
            }
        };
        this.mContext = context;
        this.kB = jVar;
        this.ps = view;
        this.aaS = z;
        this.aaQ = i;
        this.aaR = i2;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.abk = onDismissListener;
    }

    public void setAnchorView(View view) {
        this.ps = view;
    }

    public void setForceShowIcon(boolean z) {
        this.abh = z;
        o oVar = this.acF;
        if (oVar != null) {
            oVar.setForceShowIcon(z);
        }
    }

    public void setGravity(int i) {
        this.aba = i;
    }

    public void show() {
        if (!lQ()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public o lP() {
        if (this.acF == null) {
            this.acF = lR();
        }
        return this.acF;
    }

    public boolean lQ() {
        if (isShowing()) {
            return true;
        }
        if (this.ps == null) {
            return false;
        }
        b(0, 0, false, false);
        return true;
    }

    public boolean Z(int i, int i2) {
        if (isShowing()) {
            return true;
        }
        if (this.ps == null) {
            return false;
        }
        b(i, i2, true, true);
        return true;
    }

    private o lR() {
        o wVar;
        Display defaultDisplay = ((WindowManager) this.mContext.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealSize(point);
        } else {
            defaultDisplay.getSize(point);
        }
        if (Math.min(point.x, point.y) >= this.mContext.getResources().getDimensionPixelSize(android.support.v7.a.a.d.abc_cascading_menus_min_smallest_width)) {
            wVar = new f(this.mContext, this.ps, this.aaQ, this.aaR, this.aaS);
        } else {
            wVar = new w(this.mContext, this.kB, this.ps, this.aaQ, this.aaR, this.aaS);
        }
        wVar.f(this.kB);
        wVar.setOnDismissListener(this.acG);
        wVar.setAnchorView(this.ps);
        wVar.a(this.abi);
        wVar.setForceShowIcon(this.abh);
        wVar.setGravity(this.aba);
        return wVar;
    }

    private void b(int i, int i2, boolean z, boolean z2) {
        o oVarLP = lP();
        oVarLP.ao(z2);
        if (z) {
            if ((android.support.v4.view.c.getAbsoluteGravity(this.aba, android.support.v4.view.t.al(this.ps)) & 7) == 5) {
                i += this.ps.getWidth();
            }
            oVarLP.setHorizontalOffset(i);
            oVarLP.setVerticalOffset(i2);
            int i3 = (int) ((this.mContext.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            oVarLP.setEpicenterBounds(new Rect(i - i3, i2 - i3, i + i3, i2 + i3));
        }
        oVarLP.show();
    }

    public void dismiss() {
        if (isShowing()) {
            this.acF.dismiss();
        }
    }

    protected void onDismiss() {
        this.acF = null;
        PopupWindow.OnDismissListener onDismissListener = this.abk;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public boolean isShowing() {
        o oVar = this.acF;
        return oVar != null && oVar.isShowing();
    }

    public void c(r.a aVar) {
        this.abi = aVar;
        o oVar = this.acF;
        if (oVar != null) {
            oVar.a(aVar);
        }
    }
}
