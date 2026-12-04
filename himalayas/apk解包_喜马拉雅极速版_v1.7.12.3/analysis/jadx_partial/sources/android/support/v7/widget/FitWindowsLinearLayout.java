package android.support.v7.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public class FitWindowsLinearLayout extends LinearLayout implements ag {
    private ag.a aji;

    public FitWindowsLinearLayout(Context context) {
        super(context);
    }

    public FitWindowsLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.v7.widget.ag
    public void setOnFitSystemWindowsListener(ag.a aVar) {
        this.aji = aVar;
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        ag.a aVar = this.aji;
        if (aVar != null) {
            aVar.g(rect);
        }
        return super.fitSystemWindows(rect);
    }
}
