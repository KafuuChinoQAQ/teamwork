package com.ximalaya.ting.android.xmtrace.view;

import android.graphics.Canvas;
import android.widget.FrameLayout;
import com.ximalaya.ting.android.xmtrace.c.f;

/* JADX INFO: loaded from: classes2.dex */
public class TopContainerView extends FrameLayout {
    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        f.d("TopContainerView", "绘制完成 -------");
    }
}
