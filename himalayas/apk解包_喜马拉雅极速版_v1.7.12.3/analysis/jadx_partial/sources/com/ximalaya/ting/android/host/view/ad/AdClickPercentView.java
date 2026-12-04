package com.ximalaya.ting.android.host.view.ad;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class AdClickPercentView extends View {
    private a csM;

    public interface a {
        void C(float f, float f2);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
    }

    public AdClickPercentView(Context context) {
        super(context);
    }

    public AdClickPercentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AdClickPercentView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (this.csM != null && getWidth() > 0 && getHeight() > 0) {
            this.csM.C(x / getWidth(), y / getHeight());
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setClickPercentCallBack(a aVar) {
        this.csM = aVar;
    }
}
