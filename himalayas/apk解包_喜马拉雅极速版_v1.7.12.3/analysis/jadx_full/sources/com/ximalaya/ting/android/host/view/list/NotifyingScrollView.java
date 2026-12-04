package com.ximalaya.ting.android.host.view.list;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class NotifyingScrollView extends ScrollView {
    private boolean cyf;
    private boolean cyg;
    private int cyh;
    private a cyi;
    private b cyj;
    private Handler cyk;

    public interface a {
        void a(ScrollView scrollView, int i, int i2, int i3, int i4);
    }

    public interface b {
        void a(NotifyingScrollView notifyingScrollView, int i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addChildrenForAccessibility(ArrayList<View> arrayList) {
    }

    public NotifyingScrollView(Context context) {
        super(context);
        this.cyf = true;
        this.cyg = false;
        this.cyh = 0;
        this.cyk = new Handler() { // from class: com.ximalaya.ting.android.host.view.list.NotifyingScrollView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (NotifyingScrollView.this.cyh != NotifyingScrollView.this.getScrollY() || NotifyingScrollView.this.cyj == null) {
                    return;
                }
                NotifyingScrollView.this.cyj.a(NotifyingScrollView.this, 0);
            }
        };
    }

    public NotifyingScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.cyf = true;
        this.cyg = false;
        this.cyh = 0;
        this.cyk = new Handler() { // from class: com.ximalaya.ting.android.host.view.list.NotifyingScrollView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (NotifyingScrollView.this.cyh != NotifyingScrollView.this.getScrollY() || NotifyingScrollView.this.cyj == null) {
                    return;
                }
                NotifyingScrollView.this.cyj.a(NotifyingScrollView.this, 0);
            }
        };
    }

    public NotifyingScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cyf = true;
        this.cyg = false;
        this.cyh = 0;
        this.cyk = new Handler() { // from class: com.ximalaya.ting.android.host.view.list.NotifyingScrollView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (NotifyingScrollView.this.cyh != NotifyingScrollView.this.getScrollY() || NotifyingScrollView.this.cyj == null) {
                    return;
                }
                NotifyingScrollView.this.cyj.a(NotifyingScrollView.this, 0);
            }
        };
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        a aVar = this.cyi;
        if (aVar != null) {
            aVar.a(this, i, i2, i3, i4);
        }
        b bVar = this.cyj;
        if (bVar != null) {
            if (this.cyg) {
                if (i2 != i4) {
                    bVar.a(this, 1);
                }
            } else if (i2 != i4) {
                bVar.a(this, 2);
                this.cyh = i2;
                this.cyk.removeMessages(0);
                this.cyk.sendEmptyMessageDelayed(0, 5L);
            }
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        switch (motionEvent.getAction()) {
            case 0:
            case 2:
                this.cyg = true;
                break;
            case 1:
            case 3:
                this.cyg = false;
                this.cyh = getScrollY();
                if (this.cyj != null) {
                    this.cyk.removeMessages(0);
                    this.cyk.sendEmptyMessageDelayed(0, 5L);
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnScrollChangedListener(a aVar) {
        this.cyi = aVar;
    }

    @Override // android.widget.ScrollView, android.view.View
    protected float getTopFadingEdgeStrength() {
        if (!this.cyf || Build.VERSION.SDK_INT >= 11) {
            return super.getTopFadingEdgeStrength();
        }
        return 0.0f;
    }

    @Override // android.widget.ScrollView, android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (!this.cyf || Build.VERSION.SDK_INT >= 11) {
            return super.getBottomFadingEdgeStrength();
        }
        return 0.0f;
    }

    public void setOnScrollStateChangedListener(b bVar) {
        this.cyj = bVar;
    }
}
