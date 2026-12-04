package com.cmcm.cmgame.view.tablayout;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.util.SparseBooleanArray;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cmcm.cmgame.l;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;
import org.a.b.b.b;

/* JADX INFO: loaded from: classes.dex */
public class CmSlidingTabLayout extends HorizontalScrollView implements ViewPager.e {
    private int A;
    private int D;
    private int I;
    private int J;
    private int L;
    private int M;
    private boolean N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2633a;
    private Paint aIe;
    private int aIn;
    private int aIo;
    private LinearLayout aNu;
    private ViewPager aPO;
    private Rect aPP;
    private Rect aPQ;
    private GradientDrawable aPR;
    private float aPS;
    private float aPT;
    private float aPU;
    private float aPV;
    private float aPW;
    private float aPX;
    private float aPY;
    private float aPZ;
    private float aQa;
    private boolean aQb;
    private float aQc;
    private Paint aQd;
    private SparseBooleanArray aQe;
    private com.cmcm.cmgame.view.tablayout.a.a aQf;
    private ArrayList<String> c;
    private int e;
    private float f;
    private int g;
    private Paint k;
    private int m;
    private boolean o;
    private int q;
    private float s;
    private float t;
    private float w;
    private float x;
    private int y;
    private boolean z;

    @Override // android.support.v4.view.ViewPager.e
    public void onPageScrollStateChanged(int i) {
    }

    public CmSlidingTabLayout(Context context) {
        this(context, null, 0);
    }

    public CmSlidingTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CmSlidingTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.aPP = new Rect();
        this.aPQ = new Rect();
        this.aPR = new GradientDrawable();
        this.k = new Paint(1);
        this.aIe = new Paint(1);
        this.m = 0;
        this.aQd = new Paint(1);
        this.aQe = new SparseBooleanArray();
        setFillViewport(true);
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f2633a = context;
        this.aNu = new LinearLayout(context);
        addView(this.aNu);
        a(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (attributeValue.equals("-1") || attributeValue.equals("-2")) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.layout_height});
        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -2);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void a(Context context, AttributeSet attributeSet) {
        float f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.h.CmSlidingTabLayout);
        this.m = typedArrayObtainStyledAttributes.getInt(l.h.CmSlidingTabLayout_cmgame_indicator_style, 0);
        this.q = typedArrayObtainStyledAttributes.getColor(l.h.CmSlidingTabLayout_cmgame_indicator_color, Color.parseColor(this.m == 2 ? "#4B6A87" : "#ffffff"));
        int i = l.h.CmSlidingTabLayout_cmgame_indicator_height;
        int i2 = this.m;
        if (i2 == 1) {
            f = 2.0f;
        } else {
            f = i2 == 2 ? -1 : 2;
        }
        this.aPU = typedArrayObtainStyledAttributes.getDimension(i, a(f));
        this.s = typedArrayObtainStyledAttributes.getDimension(l.h.CmSlidingTabLayout_cmgame_indicator_width, a(-1.0f));
        this.t = typedArrayObtainStyledAttributes.getDimension(l.h.CmSlidingTabLayout_cmgame_indicator_corner_radius, a(this.m == 2 ? -1.0f : 0.0f));
        this.aPV = typedArrayObtainStyledAttributes.getDimension(l.h.CmSlidingTabLayout_cmgame_indicator_margin_left, a(0.0f));
        this.aPW = typedArrayObtainStyledAttributes.getDimension(l.h.CmSlidingTabLayout_cmgame_indicator_margin_top, a(this.m == 2 ? 7.0f : 0.0f));
        this.w = typedArrayObtainStyledAttributes.getDimension(l.h.CmSlidingTabLayout_cmgame_indicator_margin_right, a(0.0f));
        this.x = typedArrayObtainStyledAttributes.getDimension(l.h.CmSlidingTabLayout_cmgame_indicator_margin_bottom, a(this.m != 2 ? 0.0f : 7.0f));
        this.y = typedArrayObtainStyledAttributes.getInt(l.h.CmSlidingTabLayout_cmgame_indicator_gravity, 80);
        this.z = typedArrayObtainStyledAttributes.getBoolean(l.h.CmSlidingTabLayout_cmgame_indicator_width_equal_title, false);
        this.A = typedArrayObtainStyledAttributes.getColor(l.h.CmSlidingTabLayout_cmgame_underline_color, Color.parseColor("#ffffff"));
        this.aPX = typedArrayObtainStyledAttributes.getDimension(l.h.CmSlidingTabLayout_cmgame_underline_height, a(0.0f));
        this.aIn = typedArrayObtainStyledAttributes.getInt(l.h.CmSlidingTabLayout_cmgame_underline_gravity, 80);
        this.D = typedArrayObtainStyledAttributes.getColor(l.h.CmSlidingTabLayout_cmgame_divider_color, Color.parseColor("#ffffff"));
        this.aPY = typedArrayObtainStyledAttributes.getDimension(l.h.CmSlidingTabLayout_cmgame_divider_width, a(0.0f));
        this.aPZ = typedArrayObtainStyledAttributes.getDimension(l.h.CmSlidingTabLayout_cmgame_divider_padding, a(12.0f));
        this.aQa = typedArrayObtainStyledAttributes.getDimension(l.h.CmSlidingTabLayout_cmgame_textsize, ac(14.0f));
        this.aIo = typedArrayObtainStyledAttributes.getColor(l.h.CmSlidingTabLayout_cmgame_textSelectColor, Color.parseColor("#ffffff"));
        this.I = typedArrayObtainStyledAttributes.getColor(l.h.CmSlidingTabLayout_cmgame_textUnselectColor, Color.parseColor("#AAffffff"));
        this.J = typedArrayObtainStyledAttributes.getInt(l.h.CmSlidingTabLayout_cmgame_textBold, 0);
        this.aQb = typedArrayObtainStyledAttributes.getBoolean(l.h.CmSlidingTabLayout_cmgame_textAllCaps, false);
        this.o = typedArrayObtainStyledAttributes.getBoolean(l.h.CmSlidingTabLayout_cmgame_tab_space_equal, false);
        this.aPT = typedArrayObtainStyledAttributes.getDimension(l.h.CmSlidingTabLayout_cmgame_tab_width, a(-1.0f));
        this.aPS = typedArrayObtainStyledAttributes.getDimension(l.h.CmSlidingTabLayout_cmgame_tab_padding, (this.o || this.aPT > 0.0f) ? a(0.0f) : a(20.0f));
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setViewPager(ViewPager viewPager) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
        }
        this.aPO = viewPager;
        this.aPO.b(this);
        this.aPO.a(this);
        a();
    }

    public void a() {
        String strBT;
        this.aNu.removeAllViews();
        if (this.c == null && this.aPO.getAdapter() != null) {
            this.g = this.aPO.getAdapter().getCount();
        } else {
            this.g = this.c.size();
        }
        for (int i = 0; i < this.g; i++) {
            View viewInflate = View.inflate(this.f2633a, l.e.layout_tab, null);
            if (this.c == null && this.aPO.getAdapter() != null) {
                strBT = this.aPO.getAdapter().bT(i);
            } else {
                strBT = this.c.get(i);
            }
            a(i, strBT != null ? strBT.toString() : "", viewInflate);
        }
        b();
    }

    private void a(int i, String str, View view) {
        TextView textView = (TextView) view.findViewById(l.d.tv_tab_title);
        if (textView != null && str != null) {
            textView.setText(str);
        }
        view.setOnClickListener(new AnonymousClass1());
        LinearLayout.LayoutParams layoutParams = this.o ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        float f = this.aPT;
        if (f > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) f, -1);
        }
        this.aNu.addView(view, i, layoutParams);
    }

    /* JADX INFO: renamed from: com.cmcm.cmgame.view.tablayout.CmSlidingTabLayout$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            b bVar = new b("CmSlidingTabLayout.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.cmcm.cmgame.view.tablayout.CmSlidingTabLayout$1", "android.view.View", "arg0", "", "void"), TbsListener.ErrorCode.THROWABLE_QBSDK_INIT);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            int iIndexOfChild = CmSlidingTabLayout.this.aNu.indexOfChild(view);
            if (iIndexOfChild != -1) {
                if (CmSlidingTabLayout.this.aPO.getCurrentItem() != iIndexOfChild) {
                    if (CmSlidingTabLayout.this.N) {
                        CmSlidingTabLayout.this.aPO.setCurrentItem(iIndexOfChild, false);
                    } else {
                        CmSlidingTabLayout.this.aPO.setCurrentItem(iIndexOfChild);
                    }
                    if (CmSlidingTabLayout.this.aQf != null) {
                        CmSlidingTabLayout.this.aQf.a(iIndexOfChild);
                        return;
                    }
                    return;
                }
                if (CmSlidingTabLayout.this.aQf != null) {
                    CmSlidingTabLayout.this.aQf.b(iIndexOfChild);
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void b() {
        int i = 0;
        while (i < this.g) {
            TextView textView = (TextView) this.aNu.getChildAt(i).findViewById(l.d.tv_tab_title);
            if (textView != null) {
                textView.setTextColor(i == this.e ? this.aIo : this.I);
                textView.setTextSize(0, this.aQa);
                float f = this.aPS;
                textView.setPadding((int) f, 0, (int) f, 0);
                if (this.aQb) {
                    textView.setText(textView.getText().toString().toUpperCase());
                }
                int i2 = this.J;
                if (i2 == 2) {
                    textView.getPaint().setFakeBoldText(true);
                } else if (i2 == 0) {
                    textView.getPaint().setFakeBoldText(false);
                }
            }
            i++;
        }
    }

    @Override // android.support.v4.view.ViewPager.e
    public void onPageScrolled(int i, float f, int i2) {
        this.e = i;
        this.f = f;
        c();
        invalidate();
    }

    @Override // android.support.v4.view.ViewPager.e
    public void onPageSelected(int i) {
        a(i);
    }

    private void c() {
        if (this.g <= 0) {
            return;
        }
        int width = (int) (this.f * this.aNu.getChildAt(this.e).getWidth());
        int left = this.aNu.getChildAt(this.e).getLeft() + width;
        if (this.e > 0 || width > 0) {
            int width2 = left - ((getWidth() / 2) - getPaddingLeft());
            d();
            left = width2 + ((this.aPQ.right - this.aPQ.left) / 2);
        }
        if (left != this.L) {
            this.L = left;
            scrollTo(left, 0);
        }
    }

    private void a(int i) {
        int i2 = 0;
        while (i2 < this.g) {
            View childAt = this.aNu.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(l.d.tv_tab_title);
            if (textView != null) {
                textView.setTextColor(z ? this.aIo : this.I);
                if (this.J == 1) {
                    textView.getPaint().setFakeBoldText(z);
                }
            }
            i2++;
        }
    }

    private void d() {
        View childAt = this.aNu.getChildAt(this.e);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.z) {
            TextView textView = (TextView) childAt.findViewById(l.d.tv_tab_title);
            this.aQd.setTextSize(this.aQa);
            this.aQc = ((right - left) - this.aQd.measureText(textView.getText().toString())) / 2.0f;
        }
        int i = this.e;
        if (i < this.g - 1) {
            View childAt2 = this.aNu.getChildAt(i + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f = this.f;
            left += (left2 - left) * f;
            right += f * (right2 - right);
            if (this.z) {
                TextView textView2 = (TextView) childAt2.findViewById(l.d.tv_tab_title);
                this.aQd.setTextSize(this.aQa);
                float fMeasureText = ((right2 - left2) - this.aQd.measureText(textView2.getText().toString())) / 2.0f;
                float f2 = this.aQc;
                this.aQc = f2 + (this.f * (fMeasureText - f2));
            }
        }
        Rect rect = this.aPP;
        int i2 = (int) left;
        rect.left = i2;
        int i3 = (int) right;
        rect.right = i3;
        if (this.z) {
            float f3 = this.aQc;
            rect.left = (int) ((left + f3) - 1.0f);
            rect.right = (int) ((right - f3) - 1.0f);
        }
        Rect rect2 = this.aPQ;
        rect2.left = i2;
        rect2.right = i3;
        if (this.s < 0.0f) {
            return;
        }
        float left3 = childAt.getLeft() + ((childAt.getWidth() - this.s) / 2.0f);
        int i4 = this.e;
        if (i4 < this.g - 1) {
            left3 += this.f * ((childAt.getWidth() / 2) + (this.aNu.getChildAt(i4 + 1).getWidth() / 2));
        }
        Rect rect3 = this.aPP;
        rect3.left = (int) left3;
        rect3.right = (int) (rect3.left + this.s);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isInEditMode() || this.g <= 0) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        float f = this.aPY;
        if (f > 0.0f) {
            this.aIe.setStrokeWidth(f);
            this.aIe.setColor(this.D);
            for (int i = 0; i < this.g - 1; i++) {
                View childAt = this.aNu.getChildAt(i);
                canvas.drawLine(childAt.getRight() + paddingLeft, this.aPZ, childAt.getRight() + paddingLeft, height - this.aPZ, this.aIe);
            }
        }
        if (this.aPX > 0.0f) {
            this.k.setColor(this.A);
            if (this.aIn == 80) {
                float f2 = height;
                canvas.drawRect(paddingLeft, f2 - this.aPX, this.aNu.getWidth() + paddingLeft, f2, this.k);
            } else {
                canvas.drawRect(paddingLeft, 0.0f, this.aNu.getWidth() + paddingLeft, this.aPX, this.k);
            }
        }
        d();
        int i2 = this.m;
        if (i2 == 1) {
            if (this.aPU > 0.0f) {
                this.aPR.setColor(this.q);
                if (this.y == 80) {
                    this.aPR.setBounds(((int) this.aPV) + paddingLeft + this.aPP.left, (height - ((int) this.aPU)) - ((int) this.x), (paddingLeft + this.aPP.right) - ((int) this.w), height - ((int) this.x));
                } else {
                    this.aPR.setBounds(((int) this.aPV) + paddingLeft + this.aPP.left, (int) this.aPW, (paddingLeft + this.aPP.right) - ((int) this.w), ((int) this.aPU) + ((int) this.aPW));
                }
                this.aPR.setCornerRadius(this.t);
                this.aPR.draw(canvas);
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (this.aPU > 0.0f) {
                this.aPR.setColor(this.q);
                if (this.y == 80) {
                    this.aPR.setBounds(((int) this.aPV) + paddingLeft + this.aPP.left, (height - ((int) this.aPU)) - ((int) this.x), (paddingLeft + this.aPP.right) - ((int) this.w), height - ((int) this.x));
                } else {
                    this.aPR.setBounds(((int) this.aPV) + paddingLeft + this.aPP.left, (int) this.aPW, (paddingLeft + this.aPP.right) - ((int) this.w), ((int) this.aPU) + ((int) this.aPW));
                }
                this.aPR.setCornerRadius(this.t);
                this.aPR.draw(canvas);
                return;
            }
            return;
        }
        if (this.aPU < 0.0f) {
            this.aPU = (height - this.aPW) - this.x;
        }
        float f3 = this.aPU;
        if (f3 > 0.0f) {
            float f4 = this.t;
            if (f4 < 0.0f || f4 > f3 / 2.0f) {
                this.t = this.aPU / 2.0f;
            }
            this.aPR.setColor(this.q);
            this.aPR.setBounds(((int) this.aPV) + paddingLeft + this.aPP.left, (int) this.aPW, (int) ((paddingLeft + this.aPP.right) - this.w), (int) (this.aPW + this.aPU));
            this.aPR.setCornerRadius(this.t);
            this.aPR.draw(canvas);
        }
    }

    public void setCurrentTab(int i) {
        this.e = i;
        this.aPO.setCurrentItem(i);
    }

    public void setIndicatorStyle(int i) {
        this.m = i;
        invalidate();
    }

    public void setTabPadding(float f) {
        this.aPS = a(f);
        b();
    }

    public void setTabSpaceEqual(boolean z) {
        this.o = z;
        b();
    }

    public void setTabWidth(float f) {
        this.aPT = a(f);
        b();
    }

    public void setIndicatorColor(int i) {
        this.q = i;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.aPU = f;
        invalidate();
    }

    public void setIndicatorWidth(float f) {
        this.s = a(f);
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.t = f;
        invalidate();
    }

    public void setIndicatorGravity(int i) {
        this.y = i;
        invalidate();
    }

    public void setIndicatorWidthEqualTitle(boolean z) {
        this.z = z;
        invalidate();
    }

    public void setUnderlineColor(int i) {
        this.A = i;
        invalidate();
    }

    public void setUnderlineHeight(float f) {
        this.aPX = a(f);
        invalidate();
    }

    public void setUnderlineGravity(int i) {
        this.aIn = i;
        invalidate();
    }

    public void setDividerColor(int i) {
        this.D = i;
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.aPY = a(f);
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.aPZ = a(f);
        invalidate();
    }

    public void setTextsize(float f) {
        this.aQa = ac(f);
        b();
    }

    public void setTextSelectColor(int i) {
        this.aIo = i;
        b();
    }

    public void setTextUnselectColor(int i) {
        this.I = i;
        b();
    }

    public void setTextBold(int i) {
        this.J = i;
        b();
    }

    public void setTextAllCaps(boolean z) {
        this.aQb = z;
        b();
    }

    public void setSnapOnTabClick(boolean z) {
        this.N = z;
    }

    public int getTabCount() {
        return this.g;
    }

    public int getCurrentTab() {
        return this.e;
    }

    public int getIndicatorStyle() {
        return this.m;
    }

    public float getTabPadding() {
        return this.aPS;
    }

    public float getTabWidth() {
        return this.aPT;
    }

    public int getIndicatorColor() {
        return this.q;
    }

    public float getIndicatorHeight() {
        return this.aPU;
    }

    public float getIndicatorWidth() {
        return this.s;
    }

    public float getIndicatorCornerRadius() {
        return this.t;
    }

    public float getIndicatorMarginLeft() {
        return this.aPV;
    }

    public float getIndicatorMarginTop() {
        return this.aPW;
    }

    public float getIndicatorMarginRight() {
        return this.w;
    }

    public float getIndicatorMarginBottom() {
        return this.x;
    }

    public int getUnderlineColor() {
        return this.A;
    }

    public float getUnderlineHeight() {
        return this.aPX;
    }

    public int getDividerColor() {
        return this.D;
    }

    public float getDividerWidth() {
        return this.aPY;
    }

    public float getDividerPadding() {
        return this.aPZ;
    }

    public float getTextsize() {
        return this.aQa;
    }

    public int getTextSelectColor() {
        return this.aIo;
    }

    public int getTextUnselectColor() {
        return this.I;
    }

    public int getTextBold() {
        return this.J;
    }

    public void setOnTabSelectListener(com.cmcm.cmgame.view.tablayout.a.a aVar) {
        this.aQf = aVar;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.e);
        return bundle;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.e = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.e != 0 && this.aNu.getChildCount() > 0) {
                a(this.e);
                c();
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    private int a(float f) {
        return (int) ((f * this.f2633a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private int ac(float f) {
        return (int) ((f * this.f2633a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}
