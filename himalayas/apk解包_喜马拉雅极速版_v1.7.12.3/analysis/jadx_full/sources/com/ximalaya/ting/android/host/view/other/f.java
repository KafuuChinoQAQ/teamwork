package com.ximalaya.ting.android.host.view.other;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.util.a.l;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private ViewTreeObserver.OnGlobalLayoutListener afj;
    private View cBN;
    private int cBO;
    private int cBP;
    private a cBQ;

    public interface a {
        void lN(int i);

        void lO(int i);
    }

    public void S(final Activity activity) {
        FrameLayout frameLayout;
        this.cBO = 0;
        View view = this.cBN;
        if (view != null && this.afj != null) {
            l.a(view.getViewTreeObserver(), this.afj);
        }
        if (activity == null) {
            activity = MainApplication.getTopActivity();
        }
        if (activity == null || (frameLayout = (FrameLayout) activity.findViewById(R.id.content)) == null) {
            return;
        }
        this.cBN = frameLayout.getChildAt(0);
        if (this.cBN == null) {
            return;
        }
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.ximalaya.ting.android.host.view.other.f.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Rect rect = new Rect();
                f.this.cBN.getWindowVisibleDisplayFrame(rect);
                int iHeight = rect.height();
                if (f.this.cBO == 0) {
                    f.this.cBO = iHeight;
                    return;
                }
                if (f.this.cBO == iHeight) {
                    return;
                }
                if (Math.abs(f.this.cBO - iHeight) >= f.d(activity, 60.0f) || Math.abs(f.this.cBO - iHeight) != Math.abs(f.this.cBN.getHeight() - f.this.cBP)) {
                    f fVar = f.this;
                    fVar.cBP = fVar.cBN.getHeight();
                    if (f.this.cBO - iHeight > f.d(activity, 200.0f)) {
                        if (f.this.cBQ != null) {
                            int i = f.this.cBO - iHeight;
                            if (i <= f.d(activity, 343.0f)) {
                                f.this.cBQ.lN(i);
                            } else {
                                f.this.cBQ.lN(i - (com.ximalaya.ting.android.framework.g.b.cu(activity) - com.ximalaya.ting.android.framework.g.b.ct(activity)));
                            }
                        }
                    } else if (iHeight - f.this.cBO > f.d(activity, 200.0f) && f.this.cBQ != null) {
                        f.this.cBQ.lO(iHeight - f.this.cBO);
                    }
                    f.this.cBO = iHeight;
                }
            }
        };
        if (this.cBN.getViewTreeObserver() == null) {
            return;
        }
        this.cBN.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        this.afj = onGlobalLayoutListener;
    }

    public static int d(Context context, float f) {
        if (context == null) {
            double d = f;
            Double.isNaN(d);
            return (int) (d * 1.5d);
        }
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void a(a aVar) {
        this.cBQ = aVar;
    }
}
