package com.ximalaya.ting.android.host.util;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.ximalaya.ting.android.framework.BaseApplication;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b implements ViewTreeObserver.OnGlobalLayoutListener {
    private static Map<WeakReference<Activity>, b> clS = new HashMap();
    private View clT;
    private int clU;
    private FrameLayout.LayoutParams clV;
    private int clW;
    private int clX;

    public static void J(Activity activity) {
        b bVar = new b(activity);
        clS.put(new WeakReference<>(activity), bVar);
    }

    public static void K(Activity activity) {
        Iterator<Map.Entry<WeakReference<Activity>, b>> it = clS.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<WeakReference<Activity>, b> next = it.next();
            WeakReference<Activity> key = next.getKey();
            if (key != null && key.get() != null && next.getValue() != null) {
                if (key.get() == activity) {
                    next.getValue().release();
                    it.remove();
                    return;
                }
            } else {
                it.remove();
            }
        }
    }

    private b(Activity activity) {
        this.clT = ((FrameLayout) activity.findViewById(R.id.content)).getChildAt(0);
        if (this.clT.getViewTreeObserver() != null) {
            this.clT.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }
        this.clV = (FrameLayout.LayoutParams) this.clT.getLayoutParams();
        this.clW = this.clV.height;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (this.clX <= 0) {
            this.clX = this.clT.getHeight();
        }
        if (this.clX <= 0) {
            return;
        }
        Zk();
    }

    private void Zk() {
        int iZl = Zl();
        if (iZl != this.clU) {
            int i = this.clX;
            if (i - iZl > i / 4) {
                this.clV.height = com.ximalaya.ting.android.framework.g.b.cq(BaseApplication.getTopActivity()) + iZl;
            } else {
                this.clV.height = i;
            }
            this.clT.requestLayout();
            this.clU = iZl;
        }
    }

    private void release() {
        View view = this.clT;
        if (view == null || view.getViewTreeObserver() == null) {
            return;
        }
        this.clT.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.clV.height = this.clW;
    }

    private int Zl() {
        Rect rect = new Rect();
        this.clT.getWindowVisibleDisplayFrame(rect);
        return rect.bottom - rect.top;
    }
}
