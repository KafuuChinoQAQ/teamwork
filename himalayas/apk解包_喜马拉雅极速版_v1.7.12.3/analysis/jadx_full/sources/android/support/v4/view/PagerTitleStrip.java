package android.support.v4.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.SingleLineTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@ViewPager.a
public class PagerTitleStrip extends ViewGroup {
    private static final int[] ATTRS = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};
    private static final int[] Mv = {R.attr.textAllCaps};
    private int HE;
    ViewPager Mk;
    TextView Ml;
    TextView Mm;
    TextView Mn;
    private int Mo;
    float Mp;
    private int Mq;
    private boolean Mr;
    private boolean Ms;
    private final a Mt;
    private WeakReference<o> Mu;
    private int Mw;
    int Mx;

    private static class b extends SingleLineTransformationMethod {
        private Locale Mz;

        b(Context context) {
            this.Mz = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.Mz);
            }
            return null;
        }
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new b(textView.getContext()));
    }

    public PagerTitleStrip(Context context) {
        this(context, null);
    }

    public PagerTitleStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Mo = -1;
        this.Mp = -1.0f;
        this.Mt = new a();
        TextView textView = new TextView(context);
        this.Ml = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.Mm = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.Mn = textView3;
        addView(textView3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ATTRS);
        boolean z = false;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            android.support.v4.widget.m.b(this.Ml, resourceId);
            android.support.v4.widget.m.b(this.Mm, resourceId);
            android.support.v4.widget.m.b(this.Mn, resourceId);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            setTextSize(0, dimensionPixelSize);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int color = typedArrayObtainStyledAttributes.getColor(2, 0);
            this.Ml.setTextColor(color);
            this.Mm.setTextColor(color);
            this.Mn.setTextColor(color);
        }
        this.HE = typedArrayObtainStyledAttributes.getInteger(3, 80);
        typedArrayObtainStyledAttributes.recycle();
        this.Mx = this.Mm.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        this.Ml.setEllipsize(TextUtils.TruncateAt.END);
        this.Mm.setEllipsize(TextUtils.TruncateAt.END);
        this.Mn.setEllipsize(TextUtils.TruncateAt.END);
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, Mv);
            z = typedArrayObtainStyledAttributes2.getBoolean(0, false);
            typedArrayObtainStyledAttributes2.recycle();
        }
        if (z) {
            setSingleLineAllCaps(this.Ml);
            setSingleLineAllCaps(this.Mm);
            setSingleLineAllCaps(this.Mn);
        } else {
            this.Ml.setSingleLine();
            this.Mm.setSingleLine();
            this.Mn.setSingleLine();
        }
        this.Mq = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }

    public void setTextSpacing(int i) {
        this.Mq = i;
        requestLayout();
    }

    public int getTextSpacing() {
        return this.Mq;
    }

    public void setNonPrimaryAlpha(float f) {
        this.Mw = ((int) (f * 255.0f)) & 255;
        int i = (this.Mw << 24) | (this.Mx & 16777215);
        this.Ml.setTextColor(i);
        this.Mn.setTextColor(i);
    }

    public void setTextColor(int i) {
        this.Mx = i;
        this.Mm.setTextColor(i);
        int i2 = (this.Mw << 24) | (this.Mx & 16777215);
        this.Ml.setTextColor(i2);
        this.Mn.setTextColor(i2);
    }

    public void setTextSize(int i, float f) {
        this.Ml.setTextSize(i, f);
        this.Mm.setTextSize(i, f);
        this.Mn.setTextSize(i, f);
    }

    public void setGravity(int i) {
        this.HE = i;
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        ViewPager viewPager = (ViewPager) parent;
        o adapter = viewPager.getAdapter();
        viewPager.c(this.Mt);
        viewPager.a((ViewPager.d) this.Mt);
        this.Mk = viewPager;
        WeakReference<o> weakReference = this.Mu;
        a(weakReference != null ? weakReference.get() : null, adapter);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.Mk;
        if (viewPager != null) {
            a(viewPager.getAdapter(), (o) null);
            this.Mk.c(null);
            this.Mk.b((ViewPager.d) this.Mt);
            this.Mk = null;
        }
    }

    void a(int i, o oVar) {
        int count = oVar != null ? oVar.getCount() : 0;
        this.Mr = true;
        CharSequence charSequenceBT = null;
        this.Ml.setText((i < 1 || oVar == null) ? null : oVar.bT(i - 1));
        this.Mm.setText((oVar == null || i >= count) ? null : oVar.bT(i));
        int i2 = i + 1;
        if (i2 < count && oVar != null) {
            charSequenceBT = oVar.bT(i2);
        }
        this.Mn.setText(charSequenceBT);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.Ml.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.Mm.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.Mn.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.Mo = i;
        if (!this.Ms) {
            a(i, this.Mp, false);
        }
        this.Mr = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.Mr) {
            return;
        }
        super.requestLayout();
    }

    void a(o oVar, o oVar2) {
        if (oVar != null) {
            oVar.unregisterDataSetObserver(this.Mt);
            this.Mu = null;
        }
        if (oVar2 != null) {
            oVar2.registerDataSetObserver(this.Mt);
            this.Mu = new WeakReference<>(oVar2);
        }
        ViewPager viewPager = this.Mk;
        if (viewPager != null) {
            this.Mo = -1;
            this.Mp = -1.0f;
            a(viewPager.getCurrentItem(), oVar2);
            requestLayout();
        }
    }

    void a(int i, float f, boolean z) {
        int i2;
        int i3;
        int i4;
        if (i != this.Mo) {
            a(i, this.Mk.getAdapter());
        } else if (!z && f == this.Mp) {
            return;
        }
        this.Ms = true;
        int measuredWidth = this.Ml.getMeasuredWidth();
        int measuredWidth2 = this.Mm.getMeasuredWidth();
        int measuredWidth3 = this.Mn.getMeasuredWidth();
        int i5 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i6 = paddingRight + i5;
        int i7 = (width - (paddingLeft + i5)) - i6;
        float f2 = 0.5f + f;
        if (f2 > 1.0f) {
            f2 -= 1.0f;
        }
        int i8 = ((width - i6) - ((int) (i7 * f2))) - i5;
        int i9 = measuredWidth2 + i8;
        int baseline = this.Ml.getBaseline();
        int baseline2 = this.Mm.getBaseline();
        int baseline3 = this.Mn.getBaseline();
        int iMax = Math.max(Math.max(baseline, baseline2), baseline3);
        int i10 = iMax - baseline;
        int i11 = iMax - baseline2;
        int i12 = iMax - baseline3;
        int iMax2 = Math.max(Math.max(this.Ml.getMeasuredHeight() + i10, this.Mm.getMeasuredHeight() + i11), this.Mn.getMeasuredHeight() + i12);
        int i13 = this.HE & 112;
        if (i13 == 16) {
            int i14 = (((height - paddingTop) - paddingBottom) - iMax2) / 2;
            i2 = i10 + i14;
            i3 = i11 + i14;
            i4 = i14 + i12;
        } else if (i13 != 80) {
            i2 = i10 + paddingTop;
            i3 = i11 + paddingTop;
            i4 = paddingTop + i12;
        } else {
            int i15 = (height - paddingBottom) - iMax2;
            i2 = i10 + i15;
            i3 = i11 + i15;
            i4 = i15 + i12;
        }
        TextView textView = this.Mm;
        textView.layout(i8, i3, i9, textView.getMeasuredHeight() + i3);
        int iMin = Math.min(paddingLeft, (i8 - this.Mq) - measuredWidth);
        TextView textView2 = this.Ml;
        textView2.layout(iMin, i2, measuredWidth + iMin, textView2.getMeasuredHeight() + i2);
        int iMax3 = Math.max((width - paddingRight) - measuredWidth3, i9 + this.Mq);
        TextView textView3 = this.Mn;
        textView3.layout(iMax3, i4, iMax3 + measuredWidth3, textView3.getMeasuredHeight() + i4);
        this.Mp = f;
        this.Ms = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int iMax;
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = getChildMeasureSpec(i2, paddingTop, -2);
        int size = View.MeasureSpec.getSize(i);
        int childMeasureSpec2 = getChildMeasureSpec(i, (int) (size * 0.2f), -2);
        this.Ml.measure(childMeasureSpec2, childMeasureSpec);
        this.Mm.measure(childMeasureSpec2, childMeasureSpec);
        this.Mn.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            iMax = View.MeasureSpec.getSize(i2);
        } else {
            iMax = Math.max(getMinHeight(), this.Mm.getMeasuredHeight() + paddingTop);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(iMax, i2, this.Mm.getMeasuredState() << 16));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.Mk != null) {
            float f = this.Mp;
            if (f < 0.0f) {
                f = 0.0f;
            }
            a(this.Mo, f, true);
        }
    }

    int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    private class a extends DataSetObserver implements ViewPager.d, ViewPager.e {
        private int sy;

        a() {
        }

        @Override // android.support.v4.view.ViewPager.e
        public void onPageScrolled(int i, float f, int i2) {
            if (f > 0.5f) {
                i++;
            }
            PagerTitleStrip.this.a(i, f, false);
        }

        @Override // android.support.v4.view.ViewPager.e
        public void onPageSelected(int i) {
            if (this.sy == 0) {
                PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
                pagerTitleStrip.a(pagerTitleStrip.Mk.getCurrentItem(), PagerTitleStrip.this.Mk.getAdapter());
                float f = PagerTitleStrip.this.Mp >= 0.0f ? PagerTitleStrip.this.Mp : 0.0f;
                PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
                pagerTitleStrip2.a(pagerTitleStrip2.Mk.getCurrentItem(), f, true);
            }
        }

        @Override // android.support.v4.view.ViewPager.e
        public void onPageScrollStateChanged(int i) {
            this.sy = i;
        }

        @Override // android.support.v4.view.ViewPager.d
        public void a(ViewPager viewPager, o oVar, o oVar2) {
            PagerTitleStrip.this.a(oVar, oVar2);
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
            pagerTitleStrip.a(pagerTitleStrip.Mk.getCurrentItem(), PagerTitleStrip.this.Mk.getAdapter());
            float f = PagerTitleStrip.this.Mp >= 0.0f ? PagerTitleStrip.this.Mp : 0.0f;
            PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
            pagerTitleStrip2.a(pagerTitleStrip2.Mk.getCurrentItem(), f, true);
        }
    }
}
