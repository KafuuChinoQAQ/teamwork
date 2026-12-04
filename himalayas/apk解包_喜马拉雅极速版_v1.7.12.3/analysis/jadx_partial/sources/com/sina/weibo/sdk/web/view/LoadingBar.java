package com.sina.weibo.sdk.web.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class LoadingBar extends TextView {
    private int FL;
    private Runnable Gu;
    private int aYN;
    private Handler aYO;
    private Paint ng;

    static /* synthetic */ int a(LoadingBar loadingBar) {
        int i = loadingBar.FL;
        loadingBar.FL = i + 1;
        return i;
    }

    public LoadingBar(Context context) {
        super(context);
        this.Gu = new Runnable() { // from class: com.sina.weibo.sdk.web.view.LoadingBar.1
            @Override // java.lang.Runnable
            public void run() {
                LoadingBar.a(LoadingBar.this);
                LoadingBar loadingBar = LoadingBar.this;
                loadingBar.gf(loadingBar.FL);
            }
        };
        init(context);
    }

    public LoadingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Gu = new Runnable() { // from class: com.sina.weibo.sdk.web.view.LoadingBar.1
            @Override // java.lang.Runnable
            public void run() {
                LoadingBar.a(LoadingBar.this);
                LoadingBar loadingBar = LoadingBar.this;
                loadingBar.gf(loadingBar.FL);
            }
        };
        init(context);
    }

    public LoadingBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Gu = new Runnable() { // from class: com.sina.weibo.sdk.web.view.LoadingBar.1
            @Override // java.lang.Runnable
            public void run() {
                LoadingBar.a(LoadingBar.this);
                LoadingBar loadingBar = LoadingBar.this;
                loadingBar.gf(loadingBar.FL);
            }
        };
        init(context);
    }

    private void init(Context context) {
        this.aYO = new Handler();
        this.ng = new Paint();
        Bk();
    }

    public void Bk() {
        this.aYN = -11693826;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.ng.setColor(this.aYN);
        canvas.drawRect(getRect(), this.ng);
    }

    private Rect getRect() {
        int left = getLeft();
        int top = getTop();
        return new Rect(0, 0, (getLeft() + (((getRight() - getLeft()) * this.FL) / 100)) - left, getBottom() - top);
    }

    public void gf(int i) {
        if (i < 7) {
            this.aYO.postDelayed(this.Gu, 70L);
        } else {
            this.aYO.removeCallbacks(this.Gu);
            this.FL = i;
        }
        invalidate();
    }
}
