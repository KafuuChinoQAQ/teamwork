package com.ximalaya.ting.android.host.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class AdsorbView extends FrameLayout {
    int cqn;
    int cqo;
    int cqp;
    int cqq;
    private Rect cqr;
    private boolean cqs;
    private boolean cqt;
    private boolean cqu;
    private boolean cqv;
    private Set<a> cqw;
    private boolean cqx;
    private int mTouchSlop;
    Rect rect;

    public interface a {
        void dV(boolean z);
    }

    public AdsorbView(Context context) {
        super(context);
        this.rect = new Rect();
        this.cqs = false;
        this.cqt = false;
        this.cqu = true;
        this.cqv = false;
        this.cqw = new HashSet();
        initView();
    }

    public AdsorbView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.rect = new Rect();
        this.cqs = false;
        this.cqt = false;
        this.cqu = true;
        this.cqv = false;
        this.cqw = new HashSet();
        initView();
    }

    public AdsorbView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.rect = new Rect();
        this.cqs = false;
        this.cqt = false;
        this.cqu = true;
        this.cqv = false;
        this.cqw = new HashSet();
        initView();
    }

    private void initView() {
        agk();
        setClickable(true);
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        a(new a() { // from class: com.ximalaya.ting.android.host.view.AdsorbView.1
            @Override // com.ximalaya.ting.android.host.view.AdsorbView.a
            public void dV(boolean z) {
                if (z) {
                    if (AdsorbView.this.getParent() instanceof RelativeLayout) {
                        ViewGroup.LayoutParams layoutParams = AdsorbView.this.getLayoutParams();
                        if (layoutParams instanceof RelativeLayout.LayoutParams) {
                            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                            layoutParams2.addRule(9, 0);
                            layoutParams2.addRule(11);
                            AdsorbView.this.setLayoutParams(layoutParams);
                        }
                    } else if (AdsorbView.this.getParent() instanceof FrameLayout) {
                        ViewGroup.LayoutParams layoutParams3 = AdsorbView.this.getLayoutParams();
                        if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams3).gravity = 5;
                            AdsorbView.this.setLayoutParams(layoutParams3);
                        }
                    }
                } else if (AdsorbView.this.getParent() instanceof RelativeLayout) {
                    ViewGroup.LayoutParams layoutParams4 = AdsorbView.this.getLayoutParams();
                    if (layoutParams4 instanceof RelativeLayout.LayoutParams) {
                        RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) layoutParams4;
                        layoutParams5.addRule(11, 0);
                        layoutParams5.addRule(9);
                        AdsorbView.this.setLayoutParams(layoutParams4);
                    }
                } else if (AdsorbView.this.getParent() instanceof FrameLayout) {
                    ViewGroup.LayoutParams layoutParams6 = AdsorbView.this.getLayoutParams();
                    if (layoutParams6 instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) layoutParams6).gravity = 3;
                        AdsorbView.this.setLayoutParams(layoutParams6);
                    }
                }
                AdsorbView.this.cqu = z;
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.cqw.clear();
    }

    private void agk() {
        this.cqr = new Rect(0, 0, com.ximalaya.ting.android.framework.g.b.cm(getContext()), com.ximalaya.ting.android.framework.g.b.cn(getContext()));
        post(new Runnable() { // from class: com.ximalaya.ting.android.host.view.AdsorbView.2
            @Override // java.lang.Runnable
            public void run() {
                AdsorbView adsorbView = AdsorbView.this;
                adsorbView.getHitRect(adsorbView.rect);
                if (!AdsorbView.this.cqx && (AdsorbView.this.getParent() instanceof View)) {
                    ((View) AdsorbView.this.getParent()).getHitRect(AdsorbView.this.cqr);
                }
            }
        });
    }

    public void setLayoutId(int i) {
        if (i > 0) {
            removeAllViews();
            inflate(getContext(), i, this);
        }
    }

    public void setContentView(View view) {
        if (view == null) {
            return;
        }
        removeAllViews();
        addView(view);
    }

    public void setDrapRect(Rect rect) {
        this.cqx = true;
        this.cqr = rect;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.cqx) {
            return;
        }
        agk();
    }

    public void a(a aVar) {
        this.cqw.add(aVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.cqt) {
            switch (motionEvent.getAction()) {
                case 0:
                    getHitRect(this.rect);
                    this.cqn = (int) motionEvent.getRawX();
                    this.cqo = (int) motionEvent.getRawY();
                    this.cqp = (int) motionEvent.getRawX();
                    this.cqq = (int) motionEvent.getRawY();
                    this.cqv = true;
                    requestDisallowInterceptTouchEvent(true);
                    break;
                case 1:
                    this.cqv = false;
                    if (Math.abs(this.cqp - motionEvent.getRawX()) < this.mTouchSlop && Math.abs(this.cqq - motionEvent.getRawY()) < this.mTouchSlop) {
                        return super.onTouchEvent(motionEvent);
                    }
                    boolean z = this.cqs;
                    if (z) {
                        return true;
                    }
                    if (!z) {
                        if (this.rect.centerX() - ((this.cqr.right - this.cqr.left) / 2) < 0) {
                            Set<a> set = this.cqw;
                            if (set != null) {
                                Iterator<a> it = set.iterator();
                                while (it.hasNext()) {
                                    it.next().dV(false);
                                }
                            }
                            Rect rect = this.rect;
                            rect.offsetTo(0, rect.top);
                        } else {
                            Set<a> set2 = this.cqw;
                            if (set2 != null) {
                                Iterator<a> it2 = set2.iterator();
                                while (it2.hasNext()) {
                                    it2.next().dV(true);
                                }
                            }
                            this.rect.offsetTo((this.cqr.right - this.cqr.left) - getWidth(), this.rect.top);
                        }
                        if (this.rect.top < this.cqr.top) {
                            Rect rect2 = this.rect;
                            rect2.offsetTo(rect2.left, this.cqr.top);
                        } else if (this.rect.bottom > this.cqr.bottom) {
                            Rect rect3 = this.rect;
                            rect3.offsetTo(rect3.left, this.cqr.bottom - getHeight());
                        }
                        agl();
                        requestDisallowInterceptTouchEvent(false);
                        return true;
                    }
                    this.cqv = false;
                    requestDisallowInterceptTouchEvent(false);
                    break;
                    break;
                case 2:
                    if (this.cqs) {
                        return true;
                    }
                    this.rect.offset(((int) motionEvent.getRawX()) - this.cqn, ((int) motionEvent.getRawY()) - this.cqo);
                    setX(this.rect.left);
                    setY(this.rect.top);
                    this.cqn = (int) motionEvent.getRawX();
                    this.cqo = (int) motionEvent.getRawY();
                    break;
                case 3:
                    this.cqv = false;
                    requestDisallowInterceptTouchEvent(false);
                    break;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setInterruptedMove(boolean z) {
        this.cqs = z;
    }

    private void agl() {
        if (this.rect == null || this.cqr == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOu, getX(), this.rect.left), ObjectAnimator.ofFloat(this, "y", getY(), this.rect.top));
        if (Math.abs(getX() - this.rect.left) > Math.abs(getY() - this.rect.top)) {
            if (this.cqr.centerX() != 0) {
                float fAbs = Math.abs(getX() - this.rect.left) * (300.0f / this.cqr.centerX());
                if (fAbs <= 0.0f) {
                    fAbs = 50.0f;
                }
                animatorSet.setDuration((long) fAbs);
            }
        } else if (this.cqr.centerY() != 0) {
            float fAbs2 = Math.abs(getY() - this.rect.top) * (300.0f / this.cqr.centerY());
            if (fAbs2 <= 0.0f) {
                fAbs2 = 50.0f;
            }
            animatorSet.setDuration((long) fAbs2);
        }
        animatorSet.start();
    }

    public void setSuction(boolean z) {
        if (this.cqt == z || this.cqs || this.cqv) {
            return;
        }
        if (z) {
            if (this.cqu) {
                this.rect.offsetTo((this.cqr.right - this.cqr.left) - (getWidth() / 3), this.rect.top);
            } else {
                this.rect.offsetTo(((-getWidth()) * 2) / 3, this.rect.top);
            }
        } else if (this.cqu) {
            this.rect.offsetTo((this.cqr.right - this.cqr.left) - getWidth(), this.rect.top);
        } else {
            Rect rect = this.rect;
            rect.offsetTo(0, rect.top);
        }
        agl();
        this.cqt = z;
    }

    public int getBottomMargin() {
        com.ximalaya.ting.android.host.c.e.log("全局入口===drapRect.bottom=" + this.cqr.bottom);
        com.ximalaya.ting.android.host.c.e.log("全局入口===drapRect.top=" + this.cqr.top);
        com.ximalaya.ting.android.host.c.e.log("全局入口===drapRect.left=" + this.cqr.left);
        com.ximalaya.ting.android.host.c.e.log("全局入口===drapRect.right=" + this.cqr.right);
        com.ximalaya.ting.android.host.c.e.log("全局入口===drapRect.高度=" + (this.cqr.bottom - this.cqr.top));
        com.ximalaya.ting.android.host.c.e.log("全局入口==============");
        com.ximalaya.ting.android.host.c.e.log("全局入口===rect.bottom=" + this.rect.bottom);
        com.ximalaya.ting.android.host.c.e.log("全局入口===rect.top=" + this.rect.top);
        com.ximalaya.ting.android.host.c.e.log("全局入口===rect.left=" + this.rect.left);
        com.ximalaya.ting.android.host.c.e.log("全局入口===rect.right=" + this.rect.right);
        com.ximalaya.ting.android.host.c.e.log("全局入口===rect.高度=" + (this.rect.bottom - this.rect.top));
        com.ximalaya.ting.android.host.c.e.log("全局入口==============");
        com.ximalaya.ting.android.host.c.e.log("全局入口===bottom差=" + (this.cqr.bottom - this.rect.bottom));
        com.ximalaya.ting.android.host.c.e.log("全局入口===top差=" + this.rect.top);
        int i = this.rect.bottom - this.rect.top;
        if (i == 0) {
            return 0;
        }
        if (this.rect.top <= 0) {
            return this.cqr.bottom - i;
        }
        if (this.rect.bottom >= this.cqr.bottom) {
            return 0;
        }
        return this.cqr.bottom - this.rect.bottom;
    }
}
