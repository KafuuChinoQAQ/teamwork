package com.ximalaya.ting.lite.main.earn.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes2.dex */
public class CoinEnterDragView extends RelativeLayout {
    private int cxC;
    private int cxD;
    private int czu;
    private int czv;
    a dpl;
    private int mTouchSlop;

    public interface a {
        void cG(int i, int i2);

        void cH(int i, int i2);
    }

    public CoinEnterDragView(Context context) {
        super(context);
        this.mTouchSlop = 0;
        this.czv = 0;
        this.czu = 0;
        this.cxD = 0;
        this.cxC = 0;
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public CoinEnterDragView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTouchSlop = 0;
        this.czv = 0;
        this.czu = 0;
        this.cxD = 0;
        this.cxC = 0;
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public CoinEnterDragView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTouchSlop = 0;
        this.czv = 0;
        this.czu = 0;
        this.cxD = 0;
        this.cxC = 0;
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
                this.czu = (int) motionEvent.getX();
                this.czv = (int) motionEvent.getY();
                this.cxC = (int) motionEvent.getX();
                this.cxD = (int) motionEvent.getY();
                break;
            case 1:
                if (this.dpl != null) {
                    this.dpl.cH((int) (motionEvent.getX() - this.cxC), (int) (motionEvent.getY() - this.cxD));
                }
                break;
            case 2:
                int x = (int) (motionEvent.getX() - this.czu);
                int y = (int) (motionEvent.getY() - this.czv);
                if (Math.abs(x) >= this.mTouchSlop || Math.abs(y) >= this.mTouchSlop) {
                    a aVar = this.dpl;
                    if (aVar != null) {
                        aVar.cG(x, y);
                    }
                    this.czu = (int) motionEvent.getX();
                    this.czv = (int) motionEvent.getY();
                }
                break;
        }
        return true;
    }

    public void setOnDragListener(a aVar) {
        this.dpl = aVar;
    }
}
