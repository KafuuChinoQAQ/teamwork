package com.ximalaya.ting.lite.main.play.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes2.dex */
public class GamePendantView extends LinearLayout {
    private int cxD;
    private int czv;
    a dzY;
    private int mTouchSlop;

    public interface a {
        void ob(int i);

        void oc(int i);
    }

    public GamePendantView(Context context) {
        super(context);
        this.mTouchSlop = 0;
        this.czv = 0;
        this.cxD = 0;
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public GamePendantView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTouchSlop = 0;
        this.czv = 0;
        this.cxD = 0;
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public GamePendantView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTouchSlop = 0;
        this.czv = 0;
        this.cxD = 0;
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (motionEvent.getAction()) {
            case 0:
                getParent().requestDisallowInterceptTouchEvent(true);
                break;
            case 2:
                getParent().requestDisallowInterceptTouchEvent(true);
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        switch (motionEvent.getAction()) {
            case 0:
                this.czv = (int) motionEvent.getY();
                this.cxD = (int) motionEvent.getY();
                break;
            case 1:
                if (this.dzY != null) {
                    this.dzY.oc((int) (motionEvent.getY() - this.cxD));
                }
                break;
            case 2:
                int y = (int) (motionEvent.getY() - this.czv);
                if (Math.abs(y) >= this.mTouchSlop) {
                    a aVar = this.dzY;
                    if (aVar != null) {
                        aVar.ob(y);
                    }
                    this.czv = (int) motionEvent.getY();
                }
                break;
        }
        return true;
    }

    public void setOnRopDownListener(a aVar) {
        this.dzY = aVar;
    }
}
