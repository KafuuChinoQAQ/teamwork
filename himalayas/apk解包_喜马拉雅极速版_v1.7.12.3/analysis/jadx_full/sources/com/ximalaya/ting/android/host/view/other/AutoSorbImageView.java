package com.ximalaya.ting.android.host.view.other;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public class AutoSorbImageView extends AppCompatImageView {
    private ObjectAnimator cAU;
    int cqn;
    int cqo;
    int cqp;
    int cqq;
    private Rect cqr;
    private int mTouchSlop;
    Rect rect;
    private long startTime;
    private int type;

    public AutoSorbImageView(Context context) {
        super(context);
        this.rect = new Rect();
        initView();
    }

    public AutoSorbImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.rect = new Rect();
        initView();
    }

    public AutoSorbImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.rect = new Rect();
        initView();
    }

    private void initView() {
        this.cqr = new Rect(0, 0, com.ximalaya.ting.android.framework.g.b.cm(getContext()), com.ximalaya.ting.android.framework.g.b.cn(getContext()));
        setClickable(true);
        this.cAU = ObjectAnimator.ofFloat(this, com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOu, 0.0f, 0.0f);
        this.cAU.setDuration(500L);
        this.cAU.setStartDelay(2000L);
        post(new Runnable() { // from class: com.ximalaya.ting.android.host.view.other.AutoSorbImageView.1
            @Override // java.lang.Runnable
            public void run() {
                AutoSorbImageView.this.aii();
                if (AutoSorbImageView.this.getParent() instanceof View) {
                    ((View) AutoSorbImageView.this.getParent()).getHitRect(AutoSorbImageView.this.cqr);
                }
            }
        });
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        getHitRect(this.rect);
        switch (motionEvent.getAction()) {
            case 0:
                this.startTime = System.currentTimeMillis();
                this.cqn = (int) motionEvent.getRawX();
                this.cqo = (int) motionEvent.getRawY();
                this.cqp = (int) motionEvent.getRawX();
                this.cqq = (int) motionEvent.getRawY();
                if (this.rect.left < 0 || this.rect.right > this.cqr.right) {
                    this.type = 1;
                } else {
                    this.type = 0;
                }
                ObjectAnimator objectAnimator = this.cAU;
                if (objectAnimator != null && objectAnimator.isStarted()) {
                    this.cAU.cancel();
                }
                setX(this.rect.left);
                setY(this.rect.top);
                break;
            case 1:
                if (System.currentTimeMillis() - this.startTime < 200 && this.type == 1) {
                    float width = this.rect.right > this.cqr.right ? (this.cqr.right - this.cqr.left) - getWidth() : 0;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOu, getX(), width);
                    objectAnimatorOfFloat.setDuration(500L);
                    objectAnimatorOfFloat.start();
                    setX(width);
                    setY(this.rect.top);
                    aii();
                    new com.ximalaya.ting.android.host.xdcs.a.b().setSrcPage("game").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId("悬浮窗").statIting("lite-event", com.ximalaya.ting.android.host.xdcs.a.b.SERVICE_ID_ALBUM_PAGE);
                    return true;
                }
                if (Math.abs(this.cqp - motionEvent.getRawX()) < this.mTouchSlop && Math.abs(this.cqq - motionEvent.getRawY()) < this.mTouchSlop) {
                    aii();
                    return super.onTouchEvent(motionEvent);
                }
                if (this.rect.centerX() - ((this.cqr.right - this.cqr.left) / 2) < 0) {
                    Rect rect = this.rect;
                    rect.offsetTo(0, rect.top);
                } else {
                    this.rect.offsetTo((this.cqr.right - this.cqr.left) - getWidth(), this.rect.top);
                }
                if (this.rect.top < 0) {
                    Rect rect2 = this.rect;
                    rect2.offsetTo(rect2.left, 0);
                } else if (this.rect.bottom - (this.cqr.bottom - this.cqr.top) > 0) {
                    Rect rect3 = this.rect;
                    rect3.offsetTo(rect3.left, (this.cqr.bottom - this.cqr.top) - getHeight());
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(this, com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOu, getX(), this.rect.left), ObjectAnimator.ofFloat(this, "y", getY(), this.rect.top));
                animatorSet.start();
                setX(this.rect.left);
                setY(this.rect.top);
                aii();
                return true;
            case 2:
                ObjectAnimator objectAnimator2 = this.cAU;
                if (objectAnimator2 != null && objectAnimator2.isStarted()) {
                    this.cAU.cancel();
                }
                this.rect.offset(((int) motionEvent.getRawX()) - this.cqn, ((int) motionEvent.getRawY()) - this.cqo);
                setX(this.rect.left);
                setY(this.rect.top);
                this.cqn = (int) motionEvent.getRawX();
                this.cqo = (int) motionEvent.getRawY();
                break;
            case 3:
                aii();
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aii() {
        if (this.cAU == null) {
            return;
        }
        if (this.rect.left <= 0) {
            this.rect.offsetTo((-getWidth()) / 2, this.rect.top);
        } else if (this.rect.left >= (this.cqr.right - this.cqr.left) - getWidth()) {
            this.rect.offsetTo(this.cqr.right - (getWidth() / 2), this.rect.top);
        }
        this.cAU.setFloatValues(getX(), this.rect.left);
        this.cAU.start();
    }
}
