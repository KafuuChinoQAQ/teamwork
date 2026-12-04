package com.ximalaya.ting.android.host.view.wheel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Message;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.WebView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WheelView extends View {
    private static final int[] cuw = {-15658735, 11184810, 11184810};
    private c cDQ;
    private int cDR;
    private int cDS;
    private TextPaint cDT;
    private TextPaint cDU;
    private StaticLayout cDV;
    private StaticLayout cDW;
    private StaticLayout cDX;
    private Context context;
    private Drawable cuA;
    private GradientDrawable cuB;
    private GradientDrawable cuC;
    private int cuF;
    boolean cuG;
    private List<com.ximalaya.ting.android.host.view.wheel.a> cuL;
    private List<b> cuM;
    private GestureDetector cul;
    private Scroller cum;
    private int cun;
    private boolean cup;
    private GestureDetector.SimpleOnGestureListener cuq;
    private final int cur;
    private final int cus;
    private Handler cut;
    private int cux;
    private int cuy;
    private int cuz;
    private String label;

    static class a extends Handler {
        private final WeakReference<WheelView> cDZ;

        a(WheelView wheelView) {
            this.cDZ = new WeakReference<>(wheelView);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WheelView wheelView = this.cDZ.get();
            if (wheelView != null) {
                wheelView.cum.computeScrollOffset();
                int currY = wheelView.cum.getCurrY();
                int i = wheelView.cun - currY;
                wheelView.cun = currY;
                if (i != 0) {
                    wheelView.lk(i);
                }
                if (Math.abs(currY - wheelView.cum.getFinalY()) < 1) {
                    wheelView.cum.getFinalY();
                    wheelView.cum.forceFinished(true);
                }
                if (!wheelView.cum.isFinished()) {
                    wheelView.cut.sendEmptyMessage(message.what);
                } else if (message.what == 0) {
                    wheelView.agT();
                } else {
                    wheelView.agV();
                }
            }
        }
    }

    public WheelView(Context context) {
        super(context);
        this.cDQ = null;
        this.cux = 0;
        this.cDR = 0;
        this.cDS = 0;
        this.cuy = 5;
        this.cuz = 0;
        this.cuG = false;
        this.cuL = new LinkedList();
        this.cuM = new LinkedList();
        this.cuq = new GestureDetector.SimpleOnGestureListener() { // from class: com.ximalaya.ting.android.host.view.wheel.WheelView.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                if (!WheelView.this.cup) {
                    return false;
                }
                WheelView.this.cum.forceFinished(true);
                WheelView.this.agS();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                WheelView wheelView = WheelView.this;
                wheelView.cun = (wheelView.cux * WheelView.this.getItemHeight()) + WheelView.this.cuF;
                int iAhf = WheelView.this.cuG ? Integer.MAX_VALUE : WheelView.this.cDQ.ahf() * WheelView.this.getItemHeight();
                WheelView.this.cum.fling(0, WheelView.this.cun, 0, ((int) (-f2)) / 2, 0, 0, WheelView.this.cuG ? -iAhf : 0, iAhf);
                WheelView.this.setNextMessage(0);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                WheelView.this.agU();
                WheelView.this.lk((int) (-f2));
                return true;
            }
        };
        this.cur = 0;
        this.cus = 1;
        this.cut = new a(this);
        eQ(context);
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.cDQ = null;
        this.cux = 0;
        this.cDR = 0;
        this.cDS = 0;
        this.cuy = 5;
        this.cuz = 0;
        this.cuG = false;
        this.cuL = new LinkedList();
        this.cuM = new LinkedList();
        this.cuq = new GestureDetector.SimpleOnGestureListener() { // from class: com.ximalaya.ting.android.host.view.wheel.WheelView.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                if (!WheelView.this.cup) {
                    return false;
                }
                WheelView.this.cum.forceFinished(true);
                WheelView.this.agS();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                WheelView wheelView = WheelView.this;
                wheelView.cun = (wheelView.cux * WheelView.this.getItemHeight()) + WheelView.this.cuF;
                int iAhf = WheelView.this.cuG ? Integer.MAX_VALUE : WheelView.this.cDQ.ahf() * WheelView.this.getItemHeight();
                WheelView.this.cum.fling(0, WheelView.this.cun, 0, ((int) (-f2)) / 2, 0, 0, WheelView.this.cuG ? -iAhf : 0, iAhf);
                WheelView.this.setNextMessage(0);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                WheelView.this.agU();
                WheelView.this.lk((int) (-f2));
                return true;
            }
        };
        this.cur = 0;
        this.cus = 1;
        this.cut = new a(this);
        eQ(context);
    }

    public WheelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cDQ = null;
        this.cux = 0;
        this.cDR = 0;
        this.cDS = 0;
        this.cuy = 5;
        this.cuz = 0;
        this.cuG = false;
        this.cuL = new LinkedList();
        this.cuM = new LinkedList();
        this.cuq = new GestureDetector.SimpleOnGestureListener() { // from class: com.ximalaya.ting.android.host.view.wheel.WheelView.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                if (!WheelView.this.cup) {
                    return false;
                }
                WheelView.this.cum.forceFinished(true);
                WheelView.this.agS();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                WheelView wheelView = WheelView.this;
                wheelView.cun = (wheelView.cux * WheelView.this.getItemHeight()) + WheelView.this.cuF;
                int iAhf = WheelView.this.cuG ? Integer.MAX_VALUE : WheelView.this.cDQ.ahf() * WheelView.this.getItemHeight();
                WheelView.this.cum.fling(0, WheelView.this.cun, 0, ((int) (-f2)) / 2, 0, 0, WheelView.this.cuG ? -iAhf : 0, iAhf);
                WheelView.this.setNextMessage(0);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                WheelView.this.agU();
                WheelView.this.lk((int) (-f2));
                return true;
            }
        };
        this.cur = 0;
        this.cus = 1;
        this.cut = new a(this);
        eQ(context);
    }

    private String eM(boolean z) {
        String strLT;
        StringBuilder sb = new StringBuilder();
        int i = (this.cuy / 2) + 1;
        int i2 = this.cux - i;
        while (true) {
            int i3 = this.cux;
            if (i2 <= i3 + i) {
                if ((z || i2 != i3) && (strLT = lT(i2)) != null) {
                    sb.append(strLT);
                }
                if (i2 < this.cux + i) {
                    sb.append("\n");
                }
                i2++;
            } else {
                return sb.toString();
            }
        }
    }

    private int bX(int i, int i2) {
        ahb();
        int maxTextLength = getMaxTextLength();
        if (maxTextLength > 0) {
            this.cDR = (int) (maxTextLength * ((float) Math.ceil(Layout.getDesiredWidth(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, this.cDT))));
        } else {
            this.cDR = 0;
        }
        this.cDR += 10;
        this.cDS = 0;
        String str = this.label;
        if (str != null && str.length() > 0) {
            this.cDS = (int) Math.ceil(Layout.getDesiredWidth(this.label, this.cDU));
        }
        boolean z = true;
        if (i2 != 1073741824) {
            int i3 = this.cDR;
            int i4 = this.cDS;
            int i5 = i3 + i4 + 20;
            if (i4 > 0) {
                i5 += 8;
            }
            int iMax = Math.max(i5, getSuggestedMinimumWidth());
            if (i2 != Integer.MIN_VALUE || i >= iMax) {
                i = iMax;
                z = false;
            }
        }
        if (z) {
            int i6 = (i - 8) - 20;
            if (i6 <= 0) {
                this.cDS = 0;
                this.cDR = 0;
            }
            int i7 = this.cDS;
            if (i7 > 0) {
                int i8 = this.cDR;
                double d = i8;
                double d2 = i6;
                Double.isNaN(d);
                Double.isNaN(d2);
                double d3 = i8 + i7;
                Double.isNaN(d3);
                this.cDR = (int) ((d * d2) / d3);
                this.cDS = i6 - this.cDR;
            } else {
                this.cDR = i6 + 8;
            }
        }
        int i9 = this.cDR;
        if (i9 > 0) {
            ck(i9, this.cDS);
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void agS() {
        this.cut.removeMessages(0);
        this.cut.removeMessages(1);
    }

    private void ck(int i, int i2) {
        StaticLayout staticLayout;
        StaticLayout staticLayout2 = this.cDV;
        if (staticLayout2 == null || staticLayout2.getWidth() > i) {
            this.cDV = new StaticLayout(eM(this.cup), this.cDT, i, i2 > 0 ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER, 1.0f, 15.0f, false);
        } else {
            this.cDV.increaseWidthTo(i);
        }
        if (!this.cup && ((staticLayout = this.cDX) == null || staticLayout.getWidth() > i)) {
            String strLS = getAdapter() != null ? getAdapter().lS(this.cux) : null;
            if (strLS == null) {
                strLS = "";
            }
            this.cDX = new StaticLayout(strLS, this.cDU, i, i2 > 0 ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER, 1.0f, 15.0f, false);
        } else if (this.cup) {
            this.cDX = null;
        } else {
            this.cDX.increaseWidthTo(i);
        }
        if (i2 > 0) {
            StaticLayout staticLayout3 = this.cDW;
            if (staticLayout3 == null || staticLayout3.getWidth() > i2) {
                this.cDW = new StaticLayout(this.label, this.cDU, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 15.0f, false);
            } else {
                this.cDW.increaseWidthTo(i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lk(int i) {
        this.cuF += i;
        int itemHeight = this.cuF / getItemHeight();
        int iMin = this.cux - itemHeight;
        if (this.cuG && this.cDQ.ahf() > 0) {
            while (iMin < 0) {
                iMin += this.cDQ.ahf();
            }
            iMin %= this.cDQ.ahf();
        } else if (!this.cup) {
            iMin = Math.min(Math.max(iMin, 0), this.cDQ.ahf() - 1);
        } else if (iMin < 0) {
            itemHeight = this.cux;
            iMin = 0;
        } else if (iMin >= this.cDQ.ahf()) {
            itemHeight = (this.cux - this.cDQ.ahf()) + 1;
            iMin = this.cDQ.ahf() - 1;
        }
        int i2 = this.cuF;
        if (iMin != this.cux) {
            setCurrentItem(iMin, false);
        } else {
            invalidate();
        }
        this.cuF = i2 - (itemHeight * getItemHeight());
        if (this.cuF > getHeight()) {
            this.cuF = (this.cuF % getHeight()) + getHeight();
        }
    }

    private void n(Canvas canvas) {
        int height = getHeight() / 2;
        int itemHeight = getItemHeight() / 2;
        this.cuA.setBounds(0, height - itemHeight, getWidth(), height + itemHeight);
        this.cuA.draw(canvas);
    }

    private void m(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, (-this.cDV.getLineTop(1)) + this.cuF);
        this.cDT.setColor(WebView.NIGHT_MODE_COLOR);
        this.cDT.drawableState = getDrawableState();
        this.cDV.draw(canvas);
        canvas.restore();
    }

    private void p(Canvas canvas) {
        this.cuB.setBounds(0, 0, getWidth(), getHeight() / this.cuy);
        this.cuB.draw(canvas);
        this.cuC.setBounds(0, getHeight() - (getHeight() / this.cuy), getWidth(), getHeight());
        this.cuC.draw(canvas);
    }

    private void q(Canvas canvas) {
        this.cDU.setColor(-268435456);
        this.cDU.drawableState = getDrawableState();
        Rect rect = new Rect();
        this.cDV.getLineBounds(this.cuy / 2, rect);
        if (this.cDW != null) {
            canvas.save();
            canvas.translate(this.cDV.getWidth() + 8, rect.top);
            this.cDW.draw(canvas);
            canvas.restore();
        }
        if (this.cDX != null) {
            canvas.save();
            canvas.translate(0.0f, rect.top + this.cuF);
            this.cDX.draw(canvas);
            canvas.restore();
        }
    }

    void agV() {
        if (this.cup) {
            agZ();
            this.cup = false;
        }
        aiN();
        invalidate();
    }

    public c getAdapter() {
        return this.cDQ;
    }

    public int getCurrentItem() {
        return this.cux;
    }

    private int a(Layout layout) {
        if (layout == null) {
            return 0;
        }
        return Math.max(((getItemHeight() * this.cuy) - 6) - 15, getSuggestedMinimumHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getItemHeight() {
        int i = this.cuz;
        if (i != 0) {
            return i;
        }
        StaticLayout staticLayout = this.cDV;
        if (staticLayout != null && staticLayout.getLineCount() > 2) {
            this.cuz = this.cDV.getLineTop(2) - this.cDV.getLineTop(1);
            return this.cuz;
        }
        return getHeight() / this.cuy;
    }

    public String getLabel() {
        return this.label;
    }

    private int getMaxTextLength() {
        c adapter = getAdapter();
        if (adapter == null) {
            return 0;
        }
        int iAiM = adapter.aiM();
        if (iAiM > 0) {
            return iAiM;
        }
        String str = null;
        for (int iMax = Math.max(this.cux - (this.cuy / 2), 0); iMax < Math.min(this.cux + this.cuy, adapter.ahf()); iMax++) {
            String strLS = adapter.lS(iMax);
            if (strLS != null && (str == null || str.length() < strLS.length())) {
                str = strLS;
            }
        }
        if (str != null) {
            return str.length();
        }
        return 0;
    }

    private String lT(int i) {
        c cVar = this.cDQ;
        if (cVar == null || cVar.ahf() == 0) {
            return null;
        }
        int iAhf = this.cDQ.ahf();
        if ((i < 0 || i >= iAhf) && !this.cuG) {
            return null;
        }
        while (i < 0) {
            i += iAhf;
        }
        return this.cDQ.lS(i % iAhf);
    }

    public int getVisibleItems() {
        return this.cuy;
    }

    private void eQ(Context context) {
        this.cul = new GestureDetector(context, this.cuq);
        this.cul.setIsLongpressEnabled(false);
        this.cum = new Scroller(context);
        this.context = context;
    }

    private void ahb() {
        if (this.cDT == null) {
            this.cDT = new TextPaint(33);
            this.cDT.setTextSize(com.ximalaya.ting.android.framework.g.b.d(this.context, 18.0f));
        }
        if (this.cDU == null) {
            this.cDU = new TextPaint(37);
            this.cDU.setTextSize(com.ximalaya.ting.android.framework.g.b.d(this.context, 18.0f));
            this.cDU.setShadowLayer(0.1f, 0.0f, 0.1f, -4144960);
        }
        if (this.cuA == null) {
            this.cuA = android.support.v4.content.a.k(this.context, com.ximalaya.ting.android.host.a.d.host_wheel_val);
        }
        if (this.cuB == null) {
            this.cuB = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, cuw);
        }
        if (this.cuC == null) {
            this.cuC = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, cuw);
        }
        setBackgroundResource(com.ximalaya.ting.android.host.a.d.host_wheel_bg);
    }

    private void aiN() {
        this.cDV = null;
        this.cDX = null;
        this.cuF = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void agT() {
        int i;
        if (this.cDQ == null) {
            return;
        }
        boolean z = false;
        this.cun = 0;
        int i2 = this.cuF;
        int itemHeight = getItemHeight();
        if (i2 <= 0 ? this.cux > 0 : this.cux < this.cDQ.ahf()) {
            z = true;
        }
        if ((this.cuG || z) && Math.abs(i2) > itemHeight / 2.0f) {
            i = i2 < 0 ? i2 + itemHeight + 1 : i2 - (itemHeight + 1);
        } else {
            i = i2;
        }
        if (Math.abs(i) > 1) {
            this.cum.startScroll(0, 0, 0, i, TbsListener.ErrorCode.INFO_CODE_BASE);
            setNextMessage(1);
        } else {
            agV();
        }
    }

    protected void bW(int i, int i2) {
        Iterator<com.ximalaya.ting.android.host.view.wheel.a> it = this.cuL.iterator();
        while (it.hasNext()) {
            it.next().a(this, i, i2);
        }
    }

    protected void agZ() {
        Iterator<b> it = this.cuM.iterator();
        while (it.hasNext()) {
            it.next().b(this);
        }
    }

    protected void agY() {
        Iterator<b> it = this.cuM.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.cDV == null) {
            int i = this.cDR;
            if (i == 0) {
                bX(getWidth(), 1073741824);
            } else {
                ck(i, this.cDS);
            }
        }
        if (this.cDR > 0) {
            canvas.save();
            canvas.translate(10.0f, -3.0f);
            m(canvas);
            q(canvas);
            canvas.restore();
        }
        n(canvas);
        p(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int iBX = bX(size, mode);
        if (mode2 != 1073741824) {
            int iA = a(this.cDV);
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(iA, size2) : iA;
        }
        setMeasuredDimension(iBX, size2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getAdapter() != null && !this.cul.onTouchEvent(motionEvent) && motionEvent.getAction() == 1) {
            agT();
        }
        return true;
    }

    public void bV(int i, int i2) {
        this.cum.forceFinished(true);
        this.cun = this.cuF;
        int itemHeight = i * getItemHeight();
        Scroller scroller = this.cum;
        int i3 = this.cun;
        scroller.startScroll(0, i3, 0, itemHeight - i3, i2);
        setNextMessage(0);
        agU();
    }

    public void setAdapter(c cVar) {
        this.cDQ = cVar;
        aiN();
        invalidate();
    }

    public void setCurrentItem(int i) {
        setCurrentItem(i, false);
    }

    public void setCurrentItem(int i, boolean z) {
        c cVar = this.cDQ;
        if (cVar == null || cVar.ahf() == 0) {
            return;
        }
        if (i < 0 || i >= this.cDQ.ahf()) {
            if (!this.cuG) {
                return;
            }
            while (i < 0) {
                i += this.cDQ.ahf();
            }
            i %= this.cDQ.ahf();
        }
        int i2 = this.cux;
        if (i != i2) {
            if (z) {
                bV(i - i2, TbsListener.ErrorCode.INFO_CODE_BASE);
                return;
            }
            aiN();
            int i3 = this.cux;
            this.cux = i;
            bW(i3, this.cux);
            invalidate();
        }
    }

    public void setCyclic(boolean z) {
        this.cuG = z;
        invalidate();
        aiN();
    }

    public void setInterpolator(Interpolator interpolator) {
        this.cum.forceFinished(true);
        this.cum = new Scroller(getContext(), interpolator);
    }

    public void setLabel(String str) {
        String str2 = this.label;
        if (str2 == null || !str2.equals(str)) {
            this.label = str;
            this.cDW = null;
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNextMessage(int i) {
        agS();
        this.cut.sendEmptyMessage(i);
    }

    public void setVisibleItems(int i) {
        this.cuy = i;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void agU() {
        if (this.cup) {
            return;
        }
        this.cup = true;
        agY();
    }
}
