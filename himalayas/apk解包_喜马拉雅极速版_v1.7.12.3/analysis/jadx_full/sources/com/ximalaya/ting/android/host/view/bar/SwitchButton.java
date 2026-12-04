package com.ximalaya.ting.android.host.view.bar;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.CheckBox;
import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes2.dex */
public class SwitchButton extends CheckBox {
    private boolean Pj;
    private int Qa;
    private final int ctA;
    private boolean ctB;
    private boolean ctC;
    private b ctD;
    private CompoundButton.OnCheckedChangeListener ctE;
    private CompoundButton.OnCheckedChangeListener ctF;
    private final float ctG;
    private float ctH;
    private final float ctI;
    private float ctJ;
    private float ctK;
    private float ctL;
    private int ctg;
    private ViewParent cth;
    private Bitmap cti;
    private Bitmap ctj;
    private Bitmap ctk;
    private Bitmap ctl;
    private Bitmap ctm;
    private RectF ctn;
    private PorterDuffXfermode cto;
    private float ctp;
    private float ctq;
    private float ctr;
    private float cts;
    private float ctt;
    private float ctu;
    private float ctv;
    private float ctw;
    private float ctx;
    private float cty;
    private int ctz;
    private int mTouchSlop;
    private boolean ne;
    private Paint ng;

    private final class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SwitchButton.this.performClick();
        }
    }

    private final class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SwitchButton.this.Pj) {
                SwitchButton.this.agI();
                a.m(this);
            }
        }
    }

    public SwitchButton(Context context) {
        this(context, null);
    }

    public SwitchButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    public SwitchButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ctg = 4;
        this.ctA = 255;
        this.Qa = 255;
        this.ne = false;
        this.ctG = 350.0f;
        this.ctI = 8.0f;
        s(context, attributeSet);
    }

    private void agH() {
        this.cth = getParent();
        ViewParent viewParent = this.cth;
        if (viewParent != null) {
            viewParent.requestDisallowInterceptTouchEvent(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void agI() {
        this.ctK += (this.ctL * 16.0f) / 1000.0f;
        float f = this.ctK;
        if (f >= this.ctt) {
            agJ();
            this.ctK = this.ctt;
            setCheckedDelayed(true);
        } else if (f <= this.ctu) {
            agJ();
            this.ctK = this.ctu;
            setCheckedDelayed(false);
        }
        ah(this.ctK);
    }

    private float ag(float f) {
        return f - (this.ctx / 2.0f);
    }

    private void s(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        this.ng = new Paint();
        this.ng.setColor(-1);
        Resources resources = context.getResources();
        int resourceId3 = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, com.ximalaya.ting.android.host.a.j.SwitchButton);
            resourceId = typedArrayObtainAttributes.getResourceId(com.ximalaya.ting.android.host.a.j.SwitchButton_button_off_background, 0);
            resourceId2 = typedArrayObtainAttributes.getResourceId(com.ximalaya.ting.android.host.a.j.SwitchButton_button_unpressed_background, 0);
            resourceId3 = typedArrayObtainAttributes.getResourceId(com.ximalaya.ting.android.host.a.j.SwitchButton_button_color_src, 0);
            typedArrayObtainAttributes.recycle();
        } else {
            resourceId = 0;
            resourceId2 = 0;
        }
        this.ctz = ViewConfiguration.getPressedStateDuration() + ViewConfiguration.getTapTimeout();
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        if (resourceId3 == 0) {
            resourceId3 = com.ximalaya.ting.android.host.a.d.host_bottom;
        }
        this.cti = BitmapFactory.decodeResource(resources, resourceId3);
        if (resourceId2 == 0) {
            resourceId2 = com.ximalaya.ting.android.host.a.d.host_btn_unpressed;
        }
        this.ctl = BitmapFactory.decodeResource(resources, resourceId2);
        if (resourceId == 0) {
            resourceId = com.ximalaya.ting.android.host.a.d.host_btn_off;
        }
        this.ctk = BitmapFactory.decodeResource(resources, resourceId);
        this.ctm = BitmapFactory.decodeResource(resources, com.ximalaya.ting.android.host.a.d.host_mask);
        Bitmap bitmap = this.ctl;
        this.ctj = bitmap;
        this.ctx = bitmap.getWidth();
        this.ctv = this.ctm.getWidth();
        this.ctw = this.ctm.getHeight();
        this.ctg = com.ximalaya.ting.android.framework.g.b.d(context, 1.0f);
        float f = this.ctx;
        this.ctt = f / 2.0f;
        this.ctu = (this.ctv - (f / 2.0f)) + this.ctg;
        this.cts = this.ne ? this.ctt : this.ctu;
        this.ctr = ag(this.cts);
        float f2 = getResources().getDisplayMetrics().density;
        this.ctH = (int) ((350.0f * f2) + 0.5f);
        this.ctJ = (int) ((f2 * 8.0f) + 0.5f);
        this.ctn = new RectF(0.0f, this.ctJ, this.ctm.getWidth() + (this.ctg * 2), this.ctm.getHeight() + this.ctJ);
        this.cto = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.ne;
    }

    private void ah(float f) {
        this.cts = f;
        this.ctr = ag(this.cts);
        invalidate();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.saveLayerAlpha(this.ctn, this.Qa, 31);
        canvas.drawBitmap(this.ctm, 0.0f, this.ctJ, this.ng);
        this.ng.setXfermode(this.cto);
        canvas.drawBitmap(this.cti, this.ctr, this.ctJ, this.ng);
        this.ng.setXfermode(null);
        canvas.drawBitmap(this.ctj, this.ctr, this.ctJ, this.ng);
        canvas.restore();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(((int) this.ctv) + (this.ctg * 2), (int) (this.ctw + (this.ctJ * 2.0f)));
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float fAbs = Math.abs(x - this.ctq);
        float fAbs2 = Math.abs(y - this.ctp);
        switch (action) {
            case 0:
                agH();
                this.ctq = x;
                this.ctp = y;
                this.cty = this.ne ? this.ctt : this.ctu;
                break;
            case 1:
                this.ctj = this.ctl;
                float eventTime = motionEvent.getEventTime() - motionEvent.getDownTime();
                int i = this.mTouchSlop;
                if (fAbs2 < i && fAbs < i && eventTime < this.ctz) {
                    if (this.ctD == null) {
                        this.ctD = new b();
                    }
                    if (!post(this.ctD)) {
                        performClick();
                    }
                } else {
                    ex(!this.ctC);
                }
                break;
            case 2:
                motionEvent.getEventTime();
                motionEvent.getDownTime();
                this.cts = (this.cty + motionEvent.getX()) - this.ctq;
                float f = this.cts;
                float f2 = this.ctu;
                if (f <= f2) {
                    this.cts = f2;
                }
                float f3 = this.cts;
                float f4 = this.ctt;
                if (f3 >= f4) {
                    this.cts = f4;
                }
                float f5 = this.cts;
                float f6 = this.ctt;
                float f7 = this.ctu;
                this.ctC = f5 > ((f6 - f7) / 2.0f) + f7;
                this.ctr = ag(this.cts);
                break;
        }
        invalidate();
        return isEnabled();
    }

    @Override // android.widget.CompoundButton, android.view.View
    public boolean performClick() {
        ex(this.ne);
        return true;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.ne != z) {
            this.ne = z;
            this.cts = z ? this.ctt : this.ctu;
            this.ctr = ag(this.cts);
            this.ctj = z ? this.ctl : this.ctk;
            invalidate();
            if (this.ctB) {
                return;
            }
            this.ctB = true;
            CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.ctE;
            if (onCheckedChangeListener != null) {
                onCheckedChangeListener.onCheckedChanged(this, this.ne);
            }
            CompoundButton.OnCheckedChangeListener onCheckedChangeListener2 = this.ctF;
            if (onCheckedChangeListener2 != null) {
                onCheckedChangeListener2.onCheckedChanged(this, this.ne);
            }
            this.ctB = false;
        }
    }

    public void setCheckedNoFireEvent(boolean z) {
        if (this.ne != z) {
            this.ne = z;
            this.cts = z ? this.ctt : this.ctu;
            this.ctr = ag(this.cts);
            this.ctj = z ? this.ctl : this.ctk;
            invalidate();
        }
    }

    private void setCheckedDelayed(final boolean z) {
        postDelayed(new Runnable() { // from class: com.ximalaya.ting.android.host.view.bar.SwitchButton.1
            @Override // java.lang.Runnable
            public void run() {
                SwitchButton.this.setChecked(z);
            }
        }, 10L);
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        this.Qa = z ? 255 : 127;
        super.setEnabled(z);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.ctE = onCheckedChangeListener;
    }

    void setOnCheckedChangeWidgetListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.ctF = onCheckedChangeListener;
    }

    private void ex(boolean z) {
        this.Pj = true;
        this.ctL = z ? -this.ctH : this.ctH;
        this.ctK = this.cts;
        new c().run();
    }

    private void agJ() {
        this.Pj = false;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!this.ne);
    }

    public static class a {
        private static final Handler mHandler = new HandlerC0260a();

        public static void m(Runnable runnable) {
            Message message = new Message();
            message.what = 1000;
            message.obj = runnable;
            mHandler.sendMessageDelayed(message, 16L);
        }

        /* JADX INFO: renamed from: com.ximalaya.ting.android.host.view.bar.SwitchButton$a$a, reason: collision with other inner class name */
        private static class HandlerC0260a extends Handler {
            private HandlerC0260a() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1000 && message.obj != null) {
                    ((Runnable) message.obj).run();
                }
            }
        }
    }
}
