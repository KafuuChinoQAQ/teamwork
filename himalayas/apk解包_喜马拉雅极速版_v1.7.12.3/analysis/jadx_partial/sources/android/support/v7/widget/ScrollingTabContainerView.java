package android.support.v7.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.support.v7.app.ActionBar;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {
    private static final Interpolator aoK = new DecelerateInterpolator();
    private int acV;
    Runnable aoA;
    private b aoB;
    LinearLayoutCompat aoC;
    private Spinner aoD;
    private boolean aoE;
    int aoF;
    int aoG;
    private int aoH;
    protected ViewPropertyAnimator aoI;
    protected final d aoJ;

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public ScrollingTabContainerView(Context context) {
        super(context);
        this.aoJ = new d();
        setHorizontalScrollBarEnabled(false);
        android.support.v7.view.a aVarS = android.support.v7.view.a.S(context);
        setContentHeight(aVarS.kJ());
        this.aoG = aVarS.kL();
        this.aoC = pT();
        addView(this.aoC, new ViewGroup.LayoutParams(-2, -1));
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        boolean z = mode == 1073741824;
        setFillViewport(z);
        int childCount = this.aoC.getChildCount();
        if (childCount > 1 && (mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            if (childCount > 2) {
                this.aoF = (int) (View.MeasureSpec.getSize(i) * 0.4f);
            } else {
                this.aoF = View.MeasureSpec.getSize(i) / 2;
            }
            this.aoF = Math.min(this.aoF, this.aoG);
        } else {
            this.aoF = -1;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.acV, 1073741824);
        if (!z && this.aoE) {
            this.aoC.measure(0, iMakeMeasureSpec);
            if (this.aoC.getMeasuredWidth() > View.MeasureSpec.getSize(i)) {
                pR();
            } else {
                pS();
            }
        } else {
            pS();
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.aoH);
    }

    private boolean pQ() {
        Spinner spinner = this.aoD;
        return spinner != null && spinner.getParent() == this;
    }

    public void setAllowCollapse(boolean z) {
        this.aoE = z;
    }

    private void pR() {
        if (pQ()) {
            return;
        }
        if (this.aoD == null) {
            this.aoD = pU();
        }
        removeView(this.aoC);
        addView(this.aoD, new ViewGroup.LayoutParams(-2, -1));
        if (this.aoD.getAdapter() == null) {
            this.aoD.setAdapter((SpinnerAdapter) new a());
        }
        Runnable runnable = this.aoA;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.aoA = null;
        }
        this.aoD.setSelection(this.aoH);
    }

    private boolean pS() {
        if (!pQ()) {
            return false;
        }
        removeView(this.aoD);
        addView(this.aoC, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.aoD.getSelectedItemPosition());
        return false;
    }

    public void setTabSelected(int i) {
        this.aoH = i;
        int childCount = this.aoC.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = this.aoC.getChildAt(i2);
            boolean z = i2 == i;
            childAt.setSelected(z);
            if (z) {
                aK(i);
            }
            i2++;
        }
        Spinner spinner = this.aoD;
        if (spinner == null || i < 0) {
            return;
        }
        spinner.setSelection(i);
    }

    public void setContentHeight(int i) {
        this.acV = i;
        requestLayout();
    }

    private LinearLayoutCompat pT() {
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, android.support.v7.a.a.C0028a.actionBarTabBarStyle);
        linearLayoutCompat.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        return linearLayoutCompat;
    }

    private Spinner pU() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, android.support.v7.a.a.C0028a.actionDropDownStyle);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        android.support.v7.view.a aVarS = android.support.v7.view.a.S(getContext());
        setContentHeight(aVarS.kJ());
        this.aoG = aVarS.kL();
    }

    public void aK(int i) {
        final View childAt = this.aoC.getChildAt(i);
        Runnable runnable = this.aoA;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        this.aoA = new Runnable() { // from class: android.support.v7.widget.ScrollingTabContainerView.1
            @Override // java.lang.Runnable
            public void run() {
                ScrollingTabContainerView.this.smoothScrollTo(childAt.getLeft() - ((ScrollingTabContainerView.this.getWidth() - childAt.getWidth()) / 2), 0);
                ScrollingTabContainerView.this.aoA = null;
            }
        };
        post(this.aoA);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.aoA;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.aoA;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    c a(ActionBar.b bVar, boolean z) {
        c cVar = new c(getContext(), bVar, z);
        if (z) {
            cVar.setBackgroundDrawable(null);
            cVar.setLayoutParams(new AbsListView.LayoutParams(-1, this.acV));
        } else {
            cVar.setFocusable(true);
            if (this.aoB == null) {
                this.aoB = new b();
            }
            cVar.setOnClickListener(this.aoB);
        }
        return cVar;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        ((c) view).pV().select();
    }

    private class c extends LinearLayout {
        private final int[] aoN;
        private ActionBar.b aoO;
        private TextView sA;
        private ImageView sB;
        private View st;

        public c(Context context, ActionBar.b bVar, boolean z) {
            super(context, null, android.support.v7.a.a.C0028a.actionBarTabStyle);
            this.aoN = new int[]{R.attr.background};
            this.aoO = bVar;
            be beVarA = be.a(context, null, this.aoN, android.support.v7.a.a.C0028a.actionBarTabStyle, 0);
            if (beVarA.hasValue(0)) {
                setBackgroundDrawable(beVarA.getDrawable(0));
            }
            beVarA.recycle();
            if (z) {
                setGravity(8388627);
            }
            update();
        }

        public void a(ActionBar.b bVar) {
            this.aoO = bVar;
            update();
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (z2 && z) {
                sendAccessibilityEvent(4);
            }
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName(ActionBar.b.class.getName());
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(ActionBar.b.class.getName());
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (ScrollingTabContainerView.this.aoF <= 0 || getMeasuredWidth() <= ScrollingTabContainerView.this.aoF) {
                return;
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(ScrollingTabContainerView.this.aoF, 1073741824), i2);
        }

        public void update() {
            ActionBar.b bVar = this.aoO;
            View customView = bVar.getCustomView();
            if (customView != null) {
                ViewParent parent = customView.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(customView);
                    }
                    addView(customView);
                }
                this.st = customView;
                TextView textView = this.sA;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.sB;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.sB.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.st;
            if (view != null) {
                removeView(view);
                this.st = null;
            }
            Drawable icon = bVar.getIcon();
            CharSequence text = bVar.getText();
            if (icon != null) {
                if (this.sB == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.sB = appCompatImageView;
                }
                this.sB.setImageDrawable(icon);
                this.sB.setVisibility(0);
            } else {
                ImageView imageView2 = this.sB;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.sB.setImageDrawable(null);
                }
            }
            boolean z = !TextUtils.isEmpty(text);
            if (z) {
                if (this.sA == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, android.support.v7.a.a.C0028a.actionBarTabTextStyle);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.sA = appCompatTextView;
                }
                this.sA.setText(text);
                this.sA.setVisibility(0);
            } else {
                TextView textView2 = this.sA;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.sA.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.sB;
            if (imageView3 != null) {
                imageView3.setContentDescription(bVar.getContentDescription());
            }
            bi.a(this, z ? null : bVar.getContentDescription());
        }

        public ActionBar.b pV() {
            return this.aoO;
        }
    }

    private class a extends BaseAdapter {
        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        a() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.aoC.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return ((c) ScrollingTabContainerView.this.aoC.getChildAt(i)).pV();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                return ScrollingTabContainerView.this.a((ActionBar.b) getItem(i), true);
            }
            ((c) view).a((ActionBar.b) getItem(i));
            return view;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class b implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ScrollingTabContainerView.java", b.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "android.support.v7.widget.ScrollingTabContainerView$TabClickListener", "android.view.View", "view", "", "void"), 556);
        }

        b() {
        }

        static final void a(b bVar, View view, org.a.a.a aVar) {
            ((c) view).pV().select();
            int childCount = ScrollingTabContainerView.this.aoC.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ScrollingTabContainerView.this.aoC.getChildAt(i);
                childAt.setSelected(childAt == view);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new at(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    protected class d extends AnimatorListenerAdapter {
        private int AN;
        private boolean wT = false;

        protected d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ScrollingTabContainerView.this.setVisibility(0);
            this.wT = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.wT) {
                return;
            }
            ScrollingTabContainerView scrollingTabContainerView = ScrollingTabContainerView.this;
            scrollingTabContainerView.aoI = null;
            scrollingTabContainerView.setVisibility(this.AN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.wT = true;
        }
    }
}
