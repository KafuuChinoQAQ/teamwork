package com.ximalaya.ting.lite.main.play.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.SeekBar;
import android.widget.TextView;
import com.tencent.smtt.sdk.WebView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.view.ForbidableSeekBar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class RichSeekBar extends ForbidableSeekBar {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private float arw;
    private int arz;
    private Paint dAp;
    private Paint dAq;
    private Paint dAr;
    private Map<Long, a> dAs;
    private b dAt;
    private int dAu;
    private boolean dAv;
    private TextView dyD;
    private Context mContext;
    private int mHeight;
    private View mV;
    private int mWidth;
    private int rO;

    public static class a {
        public float atN;
        public long id;
        public int position;
    }

    public interface b {
        void onProgressChanged(SeekBar seekBar, int i, boolean z);

        void onStartTrackingTouch(SeekBar seekBar);

        void onStopTrackingTouch(SeekBar seekBar);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("RichSeekBar.java", RichSeekBar.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 112);
    }

    public RichSeekBar(Context context) {
        this(context, null);
    }

    public RichSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RichSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.rO = 0;
        this.dAs = new HashMap();
        this.dAv = true;
        this.mContext = context;
        setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ximalaya.ting.lite.main.play.view.RichSeekBar.1
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("RichSeekBar.java", AnonymousClass1.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onStartTrackingTouch", "com.ximalaya.ting.lite.main.play.view.RichSeekBar$1", "android.widget.SeekBar", "seekBar", "", "void"), 91);
                ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onStopTrackingTouch", "com.ximalaya.ting.lite.main.play.view.RichSeekBar$1", "android.widget.SeekBar", "seekBar", "", "void"), 100);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
                if (RichSeekBar.this.dAt != null) {
                    RichSeekBar.this.dAt.onProgressChanged(seekBar, i2, z);
                }
                RichSeekBar.this.ao(i2);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                PluginAgent.aspectOf().seekBarStartTrack(org.a.b.b.b.a(ajc$tjp_0, this, this, seekBar));
                if (RichSeekBar.this.azO() || RichSeekBar.this.dAt == null) {
                    return;
                }
                RichSeekBar.this.dAt.onStartTrackingTouch(seekBar);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                PluginAgent.aspectOf().seekBarStopTrack(org.a.b.b.b.a(ajc$tjp_1, this, this, seekBar));
                if (RichSeekBar.this.dAt != null) {
                    RichSeekBar.this.dAt.onStopTrackingTouch(seekBar);
                }
            }
        });
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.ximalaya.ting.android.a.a.k.RichSeekBar, i, 0);
        int color = typedArrayObtainStyledAttributes.getColor(com.ximalaya.ting.android.a.a.k.RichSeekBar_leftPointColor, -1);
        int color2 = typedArrayObtainStyledAttributes.getColor(com.ximalaya.ting.android.a.a.k.RichSeekBar_rightPointColor, Color.argb(36, 255, 255, 255));
        int color3 = typedArrayObtainStyledAttributes.getColor(com.ximalaya.ting.android.a.a.k.RichSeekBar_keyPointColor, WebView.NIGHT_MODE_COLOR);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(com.ximalaya.ting.android.a.a.k.RichSeekBar_thumbLayout, com.ximalaya.ting.android.a.a.h.main_layout_seek_bar_thumb);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.mV = (View) com.ximalaya.a.c.Hm().a(new d(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(resourceId), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(resourceId), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.mV.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.dyD = (TextView) this.mV.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_time);
        this.dyD.setSelected(false);
        this.dAp = new Paint(1);
        this.dAp.setColor(color);
        this.dAp.setStrokeWidth(3.0f);
        this.dAp.setStyle(Paint.Style.FILL);
        this.dAq = new Paint(1);
        this.dAq.setColor(color2);
        this.dAq.setStrokeWidth(3.0f);
        this.dAq.setStyle(Paint.Style.FILL);
        this.dAr = new Paint(1);
        this.dAr.setColor(color3);
        this.dAr.setStrokeWidth(6.0f);
        this.dAr.setStyle(Paint.Style.FILL);
    }

    static final View a(RichSeekBar richSeekBar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    public void setOnSeekBarChangeListener(b bVar) {
        this.dAt = bVar;
    }

    public void ao(float f) {
        float max = (this.mWidth - this.arz) * (f / getMax());
        if (!this.dAv) {
            agh();
        }
        this.arw = max;
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.mV;
        if (view != null) {
            view.layout(i, i2, i3, i4);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        View view = this.mV;
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            this.arz = this.mV.getMeasuredWidth();
            this.dAu = this.mV.getMeasuredHeight();
        }
        this.mWidth = getMeasuredWidth();
        this.mHeight = getMeasuredHeight();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.dAs.isEmpty()) {
            Iterator<a> it = this.dAs.values().iterator();
            while (it.hasNext()) {
                canvas.drawCircle(it.next().position, getPaddingTop() + (this.mHeight / 2), 16.0f, this.dAr);
            }
        }
        View view = this.mV;
        if (view != null && view.getVisibility() == 0) {
            int iSave = canvas.save();
            canvas.translate(getThumbPosition() + getThumbOffset(), getPaddingTop() - ((this.dAu - this.mHeight) / 2));
            this.mV.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        canvas.drawCircle(0.0f, getPaddingTop() + (this.mHeight / 2), 4.0f, this.dAp);
        canvas.drawCircle(this.mWidth, getPaddingTop() + (this.mHeight / 2), 4.0f, this.dAq);
    }

    private float getThumbPosition() {
        return this.arw;
    }

    public void agh() {
        postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.play.view.RichSeekBar.2
            @Override // java.lang.Runnable
            public void run() {
                if (RichSeekBar.this.mV != null) {
                    RichSeekBar.this.mV.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    RichSeekBar richSeekBar = RichSeekBar.this;
                    richSeekBar.mWidth = richSeekBar.getMeasuredWidth();
                    RichSeekBar richSeekBar2 = RichSeekBar.this;
                    richSeekBar2.mHeight = richSeekBar2.getMeasuredHeight();
                    RichSeekBar richSeekBar3 = RichSeekBar.this;
                    richSeekBar3.arz = richSeekBar3.mV.getMeasuredWidth();
                    RichSeekBar richSeekBar4 = RichSeekBar.this;
                    richSeekBar4.dAu = richSeekBar4.mV.getMeasuredHeight();
                    RichSeekBar.this.mV.layout(0, 0, RichSeekBar.this.mWidth, RichSeekBar.this.mHeight);
                }
            }
        }, 250L);
    }

    @Override // com.ximalaya.ting.lite.main.view.ForbidableSeekBar, android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        b bVar;
        if (motionEvent.getAction() == 0 && azO() && (bVar = this.dAt) != null) {
            bVar.onStartTrackingTouch(this);
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean azO() {
        for (ViewParent parent = getParent(); parent != null && (parent instanceof ViewGroup); parent = parent.getParent()) {
            if (((ViewGroup) parent).shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    public TextView getSeekBarTime() {
        return this.dyD;
    }

    public int getMode() {
        return this.rO;
    }

    public void setKeyPoints(List<a> list) {
        for (a aVar : list) {
            aVar.position = (int) (this.mWidth * aVar.atN);
            this.dAs.put(Long.valueOf(aVar.id), aVar);
        }
        postInvalidate();
    }

    public void azP() {
        this.dAs.clear();
        postInvalidate();
    }
}
