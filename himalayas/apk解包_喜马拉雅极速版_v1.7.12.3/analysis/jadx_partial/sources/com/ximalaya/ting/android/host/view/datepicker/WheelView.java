package com.ximalaya.ting.android.host.view.datepicker;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WheelView extends View {
    private static final int[] cuw = {-15658735, 11184810, 11184810};
    private Drawable cuA;
    private GradientDrawable cuB;
    private GradientDrawable cuC;
    private Paint cuD;
    private f cuE;
    private int cuF;
    boolean cuG;
    private LinearLayout cuH;
    private int cuI;
    private com.ximalaya.ting.android.host.view.datepicker.a.f cuJ;
    private e cuK;
    private List<b> cuL;
    private List<d> cuM;
    private List<c> cuN;
    private int cuO;
    private float cuP;
    private float cuQ;
    private int cuR;
    private int cuS;
    f.b cuT;
    private DataSetObserver cuU;
    private boolean cup;
    private int cux;
    private int cuy;
    private int cuz;

    public WheelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cux = 0;
        this.cuy = 3;
        this.cuz = 0;
        this.cuG = false;
        this.cuK = new e(this);
        this.cuL = new LinkedList();
        this.cuM = new LinkedList();
        this.cuN = new LinkedList();
        this.cuO = -1;
        this.cuP = 6.0f;
        this.cuR = Color.parseColor("#FF6D4B");
        this.cuS = -1;
        this.cuT = new f.b() { // from class: com.ximalaya.ting.android.host.view.datepicker.WheelView.1
            @Override // com.ximalaya.ting.android.host.view.datepicker.f.b
            public void onStarted() {
                WheelView.this.cup = true;
                WheelView.this.agY();
            }

            @Override // com.ximalaya.ting.android.host.view.datepicker.f.b
            public void li(int i2) {
                WheelView.this.lk(i2);
                int height = WheelView.this.getHeight();
                if (WheelView.this.cuF > height) {
                    WheelView.this.cuF = height;
                    WheelView.this.cuE.agR();
                    return;
                }
                int i3 = -height;
                if (WheelView.this.cuF < i3) {
                    WheelView.this.cuF = i3;
                    WheelView.this.cuE.agR();
                }
            }

            @Override // com.ximalaya.ting.android.host.view.datepicker.f.b
            public void agW() {
                if (WheelView.this.cup) {
                    WheelView.this.agZ();
                    WheelView.this.cup = false;
                }
                if (WheelView.this.getCurrentItem() < WheelView.this.cuS) {
                    WheelView wheelView = WheelView.this;
                    wheelView.setCurrentItem(wheelView.cuS, true);
                }
                WheelView.this.cuF = 0;
                WheelView.this.invalidate();
            }

            @Override // com.ximalaya.ting.android.host.view.datepicker.f.b
            public void agX() {
                if (Math.abs(WheelView.this.cuF) > 1) {
                    WheelView.this.cuE.bV(WheelView.this.cuF, 0);
                }
            }
        };
        this.cuU = new DataSetObserver() { // from class: com.ximalaya.ting.android.host.view.datepicker.WheelView.2
            @Override // android.database.DataSetObserver
            public void onChanged() {
                WheelView.this.ey(false);
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                WheelView.this.ey(true);
            }
        };
        t(context, attributeSet);
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.cux = 0;
        this.cuy = 3;
        this.cuz = 0;
        this.cuG = false;
        this.cuK = new e(this);
        this.cuL = new LinkedList();
        this.cuM = new LinkedList();
        this.cuN = new LinkedList();
        this.cuO = -1;
        this.cuP = 6.0f;
        this.cuR = Color.parseColor("#FF6D4B");
        this.cuS = -1;
        this.cuT = new f.b() { // from class: com.ximalaya.ting.android.host.view.datepicker.WheelView.1
            @Override // com.ximalaya.ting.android.host.view.datepicker.f.b
            public void onStarted() {
                WheelView.this.cup = true;
                WheelView.this.agY();
            }

            @Override // com.ximalaya.ting.android.host.view.datepicker.f.b
            public void li(int i2) {
                WheelView.this.lk(i2);
                int height = WheelView.this.getHeight();
                if (WheelView.this.cuF > height) {
                    WheelView.this.cuF = height;
                    WheelView.this.cuE.agR();
                    return;
                }
                int i3 = -height;
                if (WheelView.this.cuF < i3) {
                    WheelView.this.cuF = i3;
                    WheelView.this.cuE.agR();
                }
            }

            @Override // com.ximalaya.ting.android.host.view.datepicker.f.b
            public void agW() {
                if (WheelView.this.cup) {
                    WheelView.this.agZ();
                    WheelView.this.cup = false;
                }
                if (WheelView.this.getCurrentItem() < WheelView.this.cuS) {
                    WheelView wheelView = WheelView.this;
                    wheelView.setCurrentItem(wheelView.cuS, true);
                }
                WheelView.this.cuF = 0;
                WheelView.this.invalidate();
            }

            @Override // com.ximalaya.ting.android.host.view.datepicker.f.b
            public void agX() {
                if (Math.abs(WheelView.this.cuF) > 1) {
                    WheelView.this.cuE.bV(WheelView.this.cuF, 0);
                }
            }
        };
        this.cuU = new DataSetObserver() { // from class: com.ximalaya.ting.android.host.view.datepicker.WheelView.2
            @Override // android.database.DataSetObserver
            public void onChanged() {
                WheelView.this.ey(false);
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                WheelView.this.ey(true);
            }
        };
        t(context, attributeSet);
    }

    public WheelView(Context context) {
        super(context);
        this.cux = 0;
        this.cuy = 3;
        this.cuz = 0;
        this.cuG = false;
        this.cuK = new e(this);
        this.cuL = new LinkedList();
        this.cuM = new LinkedList();
        this.cuN = new LinkedList();
        this.cuO = -1;
        this.cuP = 6.0f;
        this.cuR = Color.parseColor("#FF6D4B");
        this.cuS = -1;
        this.cuT = new f.b() { // from class: com.ximalaya.ting.android.host.view.datepicker.WheelView.1
            @Override // com.ximalaya.ting.android.host.view.datepicker.f.b
            public void onStarted() {
                WheelView.this.cup = true;
                WheelView.this.agY();
            }

            @Override // com.ximalaya.ting.android.host.view.datepicker.f.b
            public void li(int i2) {
                WheelView.this.lk(i2);
                int height = WheelView.this.getHeight();
                if (WheelView.this.cuF > height) {
                    WheelView.this.cuF = height;
                    WheelView.this.cuE.agR();
                    return;
                }
                int i3 = -height;
                if (WheelView.this.cuF < i3) {
                    WheelView.this.cuF = i3;
                    WheelView.this.cuE.agR();
                }
            }

            @Override // com.ximalaya.ting.android.host.view.datepicker.f.b
            public void agW() {
                if (WheelView.this.cup) {
                    WheelView.this.agZ();
                    WheelView.this.cup = false;
                }
                if (WheelView.this.getCurrentItem() < WheelView.this.cuS) {
                    WheelView wheelView = WheelView.this;
                    wheelView.setCurrentItem(wheelView.cuS, true);
                }
                WheelView.this.cuF = 0;
                WheelView.this.invalidate();
            }

            @Override // com.ximalaya.ting.android.host.view.datepicker.f.b
            public void agX() {
                if (Math.abs(WheelView.this.cuF) > 1) {
                    WheelView.this.cuE.bV(WheelView.this.cuF, 0);
                }
            }
        };
        this.cuU = new DataSetObserver() { // from class: com.ximalaya.ting.android.host.view.datepicker.WheelView.2
            @Override // android.database.DataSetObserver
            public void onChanged() {
                WheelView.this.ey(false);
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                WheelView.this.ey(true);
            }
        };
        t(context, null);
    }

    private void t(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.ximalaya.ting.android.host.a.j.WheelView);
            this.cuO = typedArrayObtainStyledAttributes.getColor(com.ximalaya.ting.android.host.a.j.WheelView_bg_color, -1);
            this.cuR = typedArrayObtainStyledAttributes.getColor(com.ximalaya.ting.android.host.a.j.WheelView_lineColor, Color.parseColor("#FF6D4B"));
            this.cuP = typedArrayObtainStyledAttributes.getDimension(com.ximalaya.ting.android.host.a.j.WheelView_lineHeight, 6.0f);
            this.cuQ = typedArrayObtainStyledAttributes.getDimension(com.ximalaya.ting.android.host.a.j.WheelView_lineMargin, com.ximalaya.ting.android.framework.g.b.d(getContext(), 10.0f));
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.cuO = -1;
            this.cuR = Color.parseColor("#FF6D4B");
            this.cuP = 6.0f;
            this.cuQ = com.ximalaya.ting.android.framework.g.b.d(getContext(), 10.0f);
        }
        this.cuE = new f(getContext(), this.cuT);
        this.cuD = new Paint();
        this.cuD.setStrokeWidth(this.cuP);
        this.cuD.setColor(this.cuR);
        setBackgroundColor(this.cuO);
    }

    public void setInterpolator(Interpolator interpolator) {
        this.cuE.setInterpolator(interpolator);
    }

    public int getVisibleItems() {
        return this.cuy;
    }

    public void setVisibleItems(int i) {
        this.cuy = i;
    }

    public com.ximalaya.ting.android.host.view.datepicker.a.f getViewAdapter() {
        return this.cuJ;
    }

    public void setViewAdapter(com.ximalaya.ting.android.host.view.datepicker.a.f fVar) {
        com.ximalaya.ting.android.host.view.datepicker.a.f fVar2 = this.cuJ;
        if (fVar2 != null) {
            fVar2.unregisterDataSetObserver(this.cuU);
        }
        this.cuJ = fVar;
        com.ximalaya.ting.android.host.view.datepicker.a.f fVar3 = this.cuJ;
        if (fVar3 != null) {
            fVar3.registerDataSetObserver(this.cuU);
        }
        ey(true);
    }

    public void a(b bVar) {
        this.cuL.add(bVar);
    }

    protected void bW(int i, int i2) {
        Iterator<b> it = this.cuL.iterator();
        while (it.hasNext()) {
            it.next().a(this, i, i2);
        }
    }

    protected void agY() {
        Iterator<d> it = this.cuM.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    protected void agZ() {
        Iterator<d> it = this.cuM.iterator();
        while (it.hasNext()) {
            it.next().b(this);
        }
    }

    protected void lj(int i) {
        Iterator<c> it = this.cuN.iterator();
        while (it.hasNext()) {
            it.next().a(this, i);
        }
    }

    public int getCurrentItem() {
        return this.cux;
    }

    public void setCurrentItem(int i, boolean z) {
        int iMin;
        com.ximalaya.ting.android.host.view.datepicker.a.f fVar = this.cuJ;
        if (fVar == null || fVar.ahf() == 0) {
            return;
        }
        int iAhf = this.cuJ.ahf();
        if (i < 0 || i >= iAhf) {
            if (!this.cuG) {
                return;
            }
            while (i < 0) {
                i += iAhf;
            }
            i %= iAhf;
        }
        int i2 = this.cux;
        if (i != i2) {
            if (z) {
                int i3 = i - i2;
                if (this.cuG && (iMin = (iAhf + Math.min(i, i2)) - Math.max(i, this.cux)) < Math.abs(i3)) {
                    i3 = i3 < 0 ? iMin : -iMin;
                }
                bV(i3, 0);
                return;
            }
            this.cuF = 0;
            this.cux = i;
            bW(i2, this.cux);
            invalidate();
        }
    }

    public void setCurrentItem(int i) {
        setCurrentItem(i, false);
    }

    public boolean aha() {
        return this.cuG;
    }

    public void setCyclic(boolean z) {
        this.cuG = z;
        ey(false);
    }

    public void ey(boolean z) {
        if (z) {
            this.cuK.clearAll();
            LinearLayout linearLayout = this.cuH;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
            this.cuF = 0;
        } else {
            LinearLayout linearLayout2 = this.cuH;
            if (linearLayout2 != null) {
                this.cuK.a(linearLayout2, this.cuI, new a());
            }
        }
        invalidate();
    }

    private void ahb() {
        if (this.cuA == null) {
            this.cuA = getContext().getResources().getDrawable(com.ximalaya.ting.android.host.a.d.host_wheel_val);
        }
        if (this.cuB == null) {
            this.cuB = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, cuw);
        }
        if (this.cuC == null) {
            this.cuC = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, cuw);
        }
    }

    private int a(LinearLayout linearLayout) {
        if (linearLayout != null && linearLayout.getChildAt(0) != null) {
            this.cuz = linearLayout.getChildAt(0).getMeasuredHeight();
        }
        int i = this.cuz;
        return Math.max((this.cuy * i) - ((i * 10) / 50), getSuggestedMinimumHeight());
    }

    private int getItemHeight() {
        int i = this.cuz;
        if (i != 0) {
            return i;
        }
        LinearLayout linearLayout = this.cuH;
        if (linearLayout != null && linearLayout.getChildAt(0) != null) {
            this.cuz = this.cuH.getChildAt(0).getHeight();
            return this.cuz;
        }
        return getHeight() / this.cuy;
    }

    private int bX(int i, int i2) {
        ahb();
        this.cuH.measure(View.MeasureSpec.makeMeasureSpec(i, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = this.cuH.getMeasuredWidth();
        if (i2 != 1073741824) {
            int iMax = Math.max(measuredWidth + 20, getSuggestedMinimumWidth());
            if (i2 != Integer.MIN_VALUE || i >= iMax) {
                i = iMax;
            }
        }
        this.cuH.measure(View.MeasureSpec.makeMeasureSpec(i - 20, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        return i;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ahe();
        int iBX = bX(size, mode);
        if (mode2 != 1073741824) {
            int iA = a(this.cuH);
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(iA, size2) : iA;
        }
        setMeasuredDimension(iBX, size2);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        bY(i3 - i, i4 - i2);
    }

    private void bY(int i, int i2) {
        this.cuH.layout(0, 0, i - 20, i2);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        com.ximalaya.ting.android.host.view.datepicker.a.f fVar = this.cuJ;
        if (fVar == null || fVar.ahf() <= 0) {
            return;
        }
        dO();
        m(canvas);
        n(canvas);
    }

    private void m(Canvas canvas) {
        canvas.save();
        canvas.translate(10.0f, (-(((this.cux - this.cuI) * getItemHeight()) + ((getItemHeight() - getHeight()) / 2))) + this.cuF);
        this.cuH.draw(canvas);
        canvas.restore();
    }

    private void n(Canvas canvas) {
        int height = getHeight() / 2;
        int itemHeight = getItemHeight() / 2;
        float f = this.cuQ;
        float width = getWidth() - this.cuQ;
        float height2 = (getHeight() / 2) - (getItemHeight() / 2);
        float f2 = this.cuQ;
        float width2 = getWidth() - this.cuQ;
        float height3 = (getHeight() / 2) + (getItemHeight() / 2);
        float height4 = (getHeight() / 2) + (getItemHeight() / 2);
        canvas.drawLine(f, height2, width, height2, this.cuD);
        canvas.drawLine(f2, height3, width2, height4, this.cuD);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int itemHeight;
        if (!isEnabled() || getViewAdapter() == null) {
            return true;
        }
        switch (motionEvent.getAction()) {
            case 1:
                if (!this.cup) {
                    int y = ((int) motionEvent.getY()) - (getHeight() / 2);
                    if (y > 0) {
                        itemHeight = y + (getItemHeight() / 2);
                    } else {
                        itemHeight = y - (getItemHeight() / 2);
                    }
                    int itemHeight2 = itemHeight / getItemHeight();
                    if (itemHeight2 != 0 && ll(this.cux + itemHeight2)) {
                        lj(this.cux + itemHeight2);
                    }
                }
                break;
            case 2:
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                break;
        }
        return this.cuE.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lk(int i) {
        this.cuF += i;
        int itemHeight = getItemHeight();
        int i2 = this.cuF / itemHeight;
        int i3 = this.cux - i2;
        int iAhf = this.cuJ.ahf();
        int i4 = this.cuF % itemHeight;
        if (Math.abs(i4) <= itemHeight / 2) {
            i4 = 0;
        }
        if (this.cuG && iAhf > 0) {
            if (i4 > 0) {
                i3--;
                i2++;
            } else if (i4 < 0) {
                i3++;
                i2--;
            }
            while (i3 < 0) {
                i3 += iAhf;
            }
            i3 %= iAhf;
        } else if (i3 < 0) {
            i2 = this.cux;
            i3 = 0;
        } else if (i3 >= iAhf) {
            i2 = (this.cux - iAhf) + 1;
            i3 = iAhf - 1;
        } else if (i3 > 0 && i4 > 0) {
            i3--;
            i2++;
        } else if (i3 < iAhf - 1 && i4 < 0) {
            i3++;
            i2--;
        }
        int i5 = this.cuF;
        if (i3 != this.cux) {
            setCurrentItem(i3, false);
        } else {
            invalidate();
        }
        this.cuF = i5 - (i2 * itemHeight);
        if (this.cuF > getHeight()) {
            this.cuF = (this.cuF % getHeight()) + getHeight();
        }
    }

    public void bV(int i, int i2) {
        this.cuE.bV((i * getItemHeight()) - this.cuF, i2);
    }

    private a getItemsRange() {
        if (getItemHeight() == 0) {
            return null;
        }
        int i = this.cux;
        int i2 = 1;
        while (getItemHeight() * i2 < getHeight()) {
            i--;
            i2 += 2;
        }
        int i3 = this.cuF;
        if (i3 != 0) {
            if (i3 > 0) {
                i--;
            }
            int itemHeight = this.cuF / getItemHeight();
            i -= itemHeight;
            double d = i2 + 1;
            double dAsin = Math.asin(itemHeight);
            Double.isNaN(d);
            i2 = (int) (d + dAsin);
        }
        return new a(i, i2);
    }

    private boolean ahc() {
        boolean z;
        a itemsRange = getItemsRange();
        LinearLayout linearLayout = this.cuH;
        if (linearLayout != null) {
            int iA = this.cuK.a(linearLayout, this.cuI, itemsRange);
            z = this.cuI != iA;
            this.cuI = iA;
        } else {
            ahd();
            z = true;
        }
        if (!z) {
            z = (this.cuI == itemsRange.agN() && this.cuH.getChildCount() == itemsRange.getCount()) ? false : true;
        }
        if (this.cuI > itemsRange.agN() && this.cuI <= itemsRange.agO()) {
            for (int i = this.cuI - 1; i >= itemsRange.agN() && x(i, true); i--) {
                this.cuI = i;
            }
        } else {
            this.cuI = itemsRange.agN();
        }
        int i2 = this.cuI;
        for (int childCount = this.cuH.getChildCount(); childCount < itemsRange.getCount(); childCount++) {
            if (!x(this.cuI + childCount, false) && this.cuH.getChildCount() == 0) {
                i2++;
            }
        }
        this.cuI = i2;
        return z;
    }

    private void dO() {
        if (ahc()) {
            bX(getWidth(), 1073741824);
            bY(getWidth(), getHeight());
        }
    }

    private void ahd() {
        if (this.cuH == null) {
            this.cuH = new LinearLayout(getContext());
            this.cuH.setOrientation(1);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
            layoutParams.bottomMargin = 10;
            layoutParams.topMargin = 10;
            this.cuH.setLayoutParams(layoutParams);
        }
    }

    private void ahe() {
        LinearLayout linearLayout = this.cuH;
        if (linearLayout != null) {
            this.cuK.a(linearLayout, this.cuI, new a());
        } else {
            ahd();
        }
        int i = this.cuy / 2;
        for (int i2 = this.cux + i; i2 >= this.cux - i; i2--) {
            if (x(i2, true)) {
                this.cuI = i2;
            }
        }
    }

    private boolean x(int i, boolean z) {
        View viewLm = lm(i);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, com.ximalaya.ting.android.framework.g.b.d(getContext(), 40.0f));
        if (viewLm == null) {
            return false;
        }
        if (z) {
            this.cuH.addView(viewLm, 0, layoutParams);
            return true;
        }
        this.cuH.addView(viewLm, layoutParams);
        return true;
    }

    private boolean ll(int i) {
        com.ximalaya.ting.android.host.view.datepicker.a.f fVar = this.cuJ;
        return fVar != null && fVar.ahf() > 0 && (this.cuG || (i >= 0 && i < this.cuJ.ahf()));
    }

    private View lm(int i) {
        com.ximalaya.ting.android.host.view.datepicker.a.f fVar = this.cuJ;
        if (fVar == null || fVar.ahf() == 0) {
            return null;
        }
        int iAhf = this.cuJ.ahf();
        if (!ll(i)) {
            return this.cuJ.b(this.cuK.agQ(), this.cuH);
        }
        while (i < 0) {
            i += iAhf;
        }
        return this.cuJ.a(i % iAhf, this.cuK.agP(), this.cuH);
    }

    public void setMaxItem(int i) {
        this.cuS = i;
    }
}
