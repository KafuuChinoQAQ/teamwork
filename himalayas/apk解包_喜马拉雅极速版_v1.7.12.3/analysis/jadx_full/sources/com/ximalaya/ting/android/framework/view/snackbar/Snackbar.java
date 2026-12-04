package com.ximalaya.ting.android.framework.view.snackbar;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.ximalaya.ting.android.framework.c.m;
import com.ximalaya.ting.android.framework.view.snackbar.layouts.SnackbarLayout;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public class Snackbar extends SnackbarLayout {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private int FU;
    private int Ls;
    private int Mx;
    private int aas;
    private boolean bBA;
    private boolean bBB;
    private boolean bBC;
    private boolean bBD;
    private boolean bBE;
    private boolean bBF;
    private boolean bBG;
    private long bBH;
    private com.ximalaya.ting.android.framework.view.snackbar.b.a bBI;
    private com.ximalaya.ting.android.framework.view.snackbar.b.b bBJ;
    private boolean bBK;
    private boolean bBL;
    private boolean bBM;
    private com.ximalaya.ting.android.framework.view.snackbar.b.c bBN;
    private Typeface bBO;
    private Typeface bBP;
    private boolean bBQ;
    private boolean bBR;
    private boolean bBS;
    private Rect bBT;
    private Rect bBU;
    private Point bBV;
    private Point bBW;
    private Activity bBX;
    private Float bBY;
    private boolean bBZ;
    private int bBf;
    private int bBg;
    private com.ximalaya.ting.android.framework.view.snackbar.a.a bBh;
    private a bBi;
    private TextView bBj;
    private TextView bBk;
    private int bBl;
    private int bBm;
    private Integer bBn;
    private b bBo;
    private b bBp;
    private int bBq;
    private int bBr;
    private int bBs;
    private int bBt;
    private int bBu;
    private long bBv;
    private long bBw;
    private long bBx;
    private CharSequence bBy;
    private int bBz;
    private View.OnClickListener bCa;
    private Runnable bCb;
    private Runnable bCc;
    private com.ximalaya.ting.android.framework.view.snackbar.b.d.a bCd;
    private CharSequence nO;
    private View st;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("Snackbar.java", Snackbar.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 720);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 778);
    }

    private static int f(int i, float f) {
        return (int) ((i * f) + 0.5f);
    }

    public enum a {
        LENGTH_SHORT(1500),
        LENGTH_NORMAL(2000),
        LENGTH_LONG(3000),
        LENGTH_SUPER_LONG(8000),
        LENGTH_INDEFINITE(-1);

        private long duration;

        a(long j) {
            this.duration = j;
        }

        public long getDuration() {
            return this.duration;
        }
    }

    public enum b {
        TOP(48),
        BOTTOM(80),
        BOTTOM_CENTER(81);

        private int bCq;

        b(int i) {
            this.bCq = i;
        }

        public int Lz() {
            return this.bCq;
        }
    }

    private Snackbar(Context context) {
        super(context);
        this.bBf = -10000;
        this.bBg = -10000;
        this.bBh = com.ximalaya.ting.android.framework.view.snackbar.a.a.SINGLE_LINE;
        this.bBi = a.LENGTH_LONG;
        int i = this.bBf;
        this.FU = i;
        this.Mx = i;
        this.bBl = i;
        this.bBm = this.bBg;
        this.bBo = b.BOTTOM;
        this.bBp = b.TOP;
        this.bBq = this.bBg;
        this.bBr = 0;
        this.bBs = 0;
        this.bBt = 0;
        this.bBu = 0;
        this.bBx = -1L;
        this.bBz = this.bBf;
        this.bBA = true;
        this.bBB = true;
        this.bBC = false;
        this.bBD = false;
        this.bBE = false;
        this.bBF = true;
        this.bBG = true;
        this.bBH = -1L;
        this.aas = -1;
        this.bBM = true;
        this.bBQ = false;
        this.bBR = true;
        this.bBS = false;
        this.bBT = new Rect();
        this.bBU = new Rect();
        this.bBV = new Point();
        this.bBW = new Point();
        this.bBY = null;
        this.bCb = new Runnable() { // from class: com.ximalaya.ting.android.framework.view.snackbar.Snackbar.1
            @Override // java.lang.Runnable
            public void run() {
                Snackbar.this.dismiss();
            }
        };
        this.bCc = new Runnable() { // from class: com.ximalaya.ting.android.framework.view.snackbar.Snackbar.2
            @Override // java.lang.Runnable
            public void run() {
                Snackbar.this.Lx();
            }
        };
        this.bCd = new com.ximalaya.ting.android.framework.view.snackbar.b.d.a() { // from class: com.ximalaya.ting.android.framework.view.snackbar.Snackbar.7
            @Override // com.ximalaya.ting.android.framework.view.snackbar.b.d.a
            public boolean bh(Object obj) {
                return true;
            }

            @Override // com.ximalaya.ting.android.framework.view.snackbar.b.d.a
            public void c(View view, Object obj) {
                if (view != null) {
                    if (Snackbar.this.bBJ != null) {
                        Snackbar.this.bBJ.LC();
                    }
                    if (!Snackbar.this.bBE) {
                        Snackbar.this.dl(false);
                    } else {
                        Snackbar.this.dismiss();
                    }
                }
            }

            @Override // com.ximalaya.ting.android.framework.view.snackbar.b.d.a
            public void dm(boolean z) {
                if (Snackbar.this.Lv()) {
                    return;
                }
                if (z) {
                    Snackbar snackbar = Snackbar.this;
                    snackbar.removeCallbacks(snackbar.bCb);
                    Snackbar.this.bBw = System.currentTimeMillis();
                    return;
                }
                Snackbar.this.bBx -= Snackbar.this.bBw - Snackbar.this.bBv;
                Snackbar snackbar2 = Snackbar.this;
                snackbar2.aB(snackbar2.bBx);
            }
        };
        if (Build.VERSION.SDK_INT >= 16) {
            addView(new h(getContext()));
        }
    }

    public static Snackbar cG(Context context) {
        return new Snackbar(context);
    }

    public Snackbar E(CharSequence charSequence) {
        this.nO = charSequence;
        TextView textView = this.bBj;
        if (textView != null) {
            textView.setText(this.nO);
        }
        return this;
    }

    public Snackbar jH(int i) {
        this.FU = i;
        return this;
    }

    public Snackbar jI(int i) {
        this.Mx = i;
        return this;
    }

    public Snackbar a(b bVar) {
        this.bBo = bVar;
        return this;
    }

    public Snackbar dh(boolean z) {
        this.bBA = z;
        this.bBB = z;
        return this;
    }

    public Snackbar di(boolean z) {
        this.bBA = z;
        return this;
    }

    public Snackbar dj(boolean z) {
        this.bBB = z;
        return this;
    }

    public Snackbar a(a aVar) {
        this.bBi = aVar;
        return this;
    }

    public Snackbar dk(boolean z) {
        this.bBF = z;
        return this;
    }

    public Snackbar jJ(int i) {
        this.aas = i;
        return this;
    }

    private static ViewGroup.MarginLayoutParams a(ViewGroup viewGroup, int i, int i2, b bVar) {
        if (viewGroup instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i2);
            layoutParams.gravity = bVar.Lz();
            return layoutParams;
        }
        if (viewGroup instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i, i2);
            if (bVar == b.TOP) {
                layoutParams2.addRule(10, -1);
            } else {
                layoutParams2.addRule(12, -1);
            }
            return layoutParams2;
        }
        if (viewGroup instanceof LinearLayout) {
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(i, i2);
            layoutParams3.gravity = bVar.Lz();
            return layoutParams3;
        }
        throw new IllegalStateException("Requires FrameLayout or RelativeLayout for the parent of Snackbar");
    }

    private ViewGroup.MarginLayoutParams a(Context context, Activity activity, ViewGroup viewGroup, boolean z) {
        if (this.st != null) {
            return b(context, activity, viewGroup, z);
        }
        return c(context, activity, viewGroup, z);
    }

    private ViewGroup.MarginLayoutParams b(Context context, Activity activity, ViewGroup viewGroup, boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParamsA;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i = com.ximalaya.ting.android.framework.c.i.framework_sb_cust_view_template;
        SnackbarLayout snackbarLayout = (SnackbarLayout) ((View) com.ximalaya.a.c.Hm().a(new f(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), this, org.a.b.a.b.gJ(true), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i), this, org.a.b.a.b.gJ(true)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING)));
        snackbarLayout.setOrientation(1);
        LinearLayout linearLayout = (LinearLayout) snackbarLayout.findViewById(com.ximalaya.ting.android.framework.c.g.sb__inner);
        linearLayout.addView(this.st);
        Resources resources = getResources();
        this.Ls = resources.getDimensionPixelOffset(com.ximalaya.ting.android.framework.c.e.framework_sb_offset);
        this.bBZ = z;
        float f = resources.getDisplayMetrics().density;
        int iCq = com.ximalaya.ting.android.framework.g.b.cq(context);
        View viewFindViewById = snackbarLayout.findViewById(com.ximalaya.ting.android.framework.c.g.sb__space);
        if (this.bBo == b.TOP && m.but && this.bBF) {
            viewFindViewById.setVisibility(0);
            ((LinearLayout.LayoutParams) viewFindViewById.getLayoutParams()).height = iCq;
            int i2 = this.bBl;
            if (i2 != this.bBf) {
                viewFindViewById.setBackgroundColor(i2);
            }
            int i3 = this.bBm;
            if (i3 != this.bBg) {
                viewFindViewById.setBackgroundResource(i3);
            }
        } else {
            viewFindViewById.setVisibility(8);
        }
        if (this.bBZ) {
            marginLayoutParamsA = a(viewGroup, -1, -2, this.bBo);
        } else {
            marginLayoutParamsA = a(viewGroup, -2, f(this.bBh.getMaxHeight(), f), this.bBp);
        }
        linearLayout.setClickable(true);
        if (this.bBR && resources.getBoolean(com.ximalaya.ting.android.framework.c.C0188c.framework_sb_is_swipeable)) {
            if (this.bBE) {
                linearLayout.setOnTouchListener(new com.ximalaya.ting.android.framework.view.snackbar.b.e(this, this.bBo != b.TOP ? 2 : 1, this.bCa, this.bCd));
            } else {
                linearLayout.setOnTouchListener(new com.ximalaya.ting.android.framework.view.snackbar.b.d(this, null, this.bCa, this.bCd));
            }
        }
        return marginLayoutParamsA;
    }

    static final View a(Snackbar snackbar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    private ViewGroup.MarginLayoutParams c(Context context, Activity activity, ViewGroup viewGroup, boolean z) {
        int iA;
        ViewGroup.MarginLayoutParams marginLayoutParamsA;
        View viewFindViewById;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i = com.ximalaya.ting.android.framework.c.i.framework_sb_template;
        SnackbarLayout snackbarLayout = (SnackbarLayout) ((View) com.ximalaya.a.c.Hm().a(new g(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), this, org.a.b.a.b.gJ(true), org.a.b.b.b.a(ajc$tjp_1, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i), this, org.a.b.a.b.gJ(true)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING)));
        snackbarLayout.setOrientation(1);
        Resources resources = getResources();
        int color = this.FU;
        if (color == this.bBf) {
            color = resources.getColor(com.ximalaya.ting.android.framework.c.d.framework_sb_background);
        }
        this.FU = color;
        this.Ls = resources.getDimensionPixelOffset(com.ximalaya.ting.android.framework.c.e.framework_sb_offset);
        this.bBZ = z;
        float f = resources.getDisplayMetrics().density;
        int iCq = com.ximalaya.ting.android.framework.g.b.cq(context);
        View viewFindViewById2 = snackbarLayout.findViewById(com.ximalaya.ting.android.framework.c.g.sb__divider);
        View viewFindViewById3 = snackbarLayout.findViewById(com.ximalaya.ting.android.framework.c.g.sb__content);
        if (this.bBZ) {
            snackbarLayout.setMinimumHeight(f(this.bBh.getMinHeight(), f));
            if (this.bBo == b.TOP && m.but && this.bBF) {
                snackbarLayout.setMaxHeight(f(this.bBh.getMaxHeight(), f) + iCq);
            }
            viewFindViewById3.setBackgroundColor(this.FU);
            marginLayoutParamsA = a(viewGroup, -1, -2, this.bBo);
            Integer num = this.bBn;
            if (num != null) {
                viewFindViewById2.setBackgroundColor(num.intValue());
            } else {
                viewFindViewById2.setVisibility(8);
            }
        } else {
            this.bBh = com.ximalaya.ting.android.framework.view.snackbar.a.a.SINGLE_LINE;
            snackbarLayout.setMinimumWidth(resources.getDimensionPixelSize(com.ximalaya.ting.android.framework.c.e.framework_sb_min_width));
            Float f2 = this.bBY;
            if (f2 == null) {
                iA = resources.getDimensionPixelSize(com.ximalaya.ting.android.framework.c.e.framework_sb_max_width);
            } else {
                iA = com.ximalaya.ting.android.framework.view.snackbar.a.a(activity, f2);
            }
            snackbarLayout.setMaxWidth(iA);
            viewFindViewById3.setBackgroundResource(com.ximalaya.ting.android.framework.c.f.framework_sb_bg);
            ((GradientDrawable) viewFindViewById3.getBackground()).setColor(this.FU);
            marginLayoutParamsA = a(viewGroup, -2, f(this.bBh.getMaxHeight(), f), this.bBp);
            if (this.bBn != null) {
                viewFindViewById2.setBackgroundResource(com.ximalaya.ting.android.framework.c.f.framework_sb_divider_bg);
                ((GradientDrawable) viewFindViewById2.getBackground()).setColor(this.bBn.intValue());
            } else {
                viewFindViewById2.setVisibility(8);
            }
        }
        if (!this.bBG && (viewFindViewById = snackbarLayout.findViewById(com.ximalaya.ting.android.framework.c.g.sb__shadow)) != null) {
            viewFindViewById.setVisibility(4);
        }
        int i2 = this.bBq;
        if (i2 != this.bBg) {
            setBackgroundDrawable(snackbarLayout, resources.getDrawable(i2));
        }
        this.bBj = (TextView) snackbarLayout.findViewById(com.ximalaya.ting.android.framework.c.g.sb__text);
        this.bBj.setText(this.nO);
        this.bBj.setTypeface(this.bBO);
        int i3 = this.Mx;
        if (i3 != this.bBf) {
            this.bBj.setTextColor(i3);
        }
        ImageView imageView = (ImageView) snackbarLayout.findViewById(com.ximalaya.ting.android.framework.c.g.sb__icon);
        if (this.aas != -1) {
            imageView.setVisibility(0);
            imageView.setImageResource(this.aas);
        } else {
            imageView.setVisibility(8);
        }
        this.bBj.setMaxLines(this.bBh.getMaxLines());
        if (this.bBh.LB()) {
            this.bBj.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            this.bBj.setSingleLine();
            this.bBj.setFocusable(true);
            this.bBj.setFocusableInTouchMode(true);
            this.bBj.requestFocus();
        }
        if (this.bBo == b.TOP && m.but && this.bBF) {
            ((ViewGroup.MarginLayoutParams) viewFindViewById3.getLayoutParams()).topMargin = iCq;
        }
        this.bBk = (TextView) snackbarLayout.findViewById(com.ximalaya.ting.android.framework.c.g.sb__action);
        if (!TextUtils.isEmpty(this.bBy)) {
            requestLayout();
            this.bBk.setText(this.bBy);
            this.bBk.setTypeface(this.bBP);
            int i4 = this.bBz;
            if (i4 != this.bBf) {
                this.bBk.setTextColor(i4);
            }
            this.bBk.setOnClickListener(new AnonymousClass3());
            this.bBk.setMaxLines(this.bBh.getMaxLines());
        } else {
            this.bBk.setVisibility(8);
        }
        View viewFindViewById4 = snackbarLayout.findViewById(com.ximalaya.ting.android.framework.c.g.sb__inner);
        viewFindViewById4.setClickable(true);
        if (this.bBR && resources.getBoolean(com.ximalaya.ting.android.framework.c.C0188c.framework_sb_is_swipeable)) {
            if (this.bBE) {
                viewFindViewById4.setOnTouchListener(new com.ximalaya.ting.android.framework.view.snackbar.b.e(this, this.bBo != b.TOP ? 2 : 1, this.bCa, this.bCd));
            } else {
                viewFindViewById4.setOnTouchListener(new com.ximalaya.ting.android.framework.view.snackbar.b.d(this, null, this.bCd));
            }
        }
        return marginLayoutParamsA;
    }

    static final View b(Snackbar snackbar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.framework.view.snackbar.Snackbar$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("Snackbar.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.framework.view.snackbar.Snackbar$4", "android.view.View", "view", "", "void"), 884);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            if (Snackbar.this.bBI != null && !Snackbar.this.bBS && (!Snackbar.this.bBL || Snackbar.this.bBK)) {
                Snackbar.this.bBI.t(Snackbar.this);
                Snackbar.this.bBL = true;
            }
            if (Snackbar.this.bBM) {
                Snackbar.this.dismiss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void a(Activity activity, Rect rect) {
        rect.bottom = 0;
        rect.right = 0;
        rect.top = 0;
        rect.left = 0;
        if (activity == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        boolean z = z(activity);
        boolean zT = t(viewGroup);
        Rect rect2 = this.bBU;
        Point point = this.bBW;
        Point point2 = this.bBV;
        viewGroup.getWindowVisibleDisplayFrame(rect2);
        com.ximalaya.ting.android.framework.view.snackbar.a.b(defaultDisplay, point);
        com.ximalaya.ting.android.framework.view.snackbar.a.a(defaultDisplay, point2);
        if (point2.x < point.x) {
            if (z || zT) {
                rect.right = Math.max(Math.min(point.x - point2.x, point.x - rect2.right), 0);
                return;
            }
            return;
        }
        if (point2.y < point.y) {
            if (z || zT) {
                rect.bottom = Math.max(Math.min(point.y - point2.y, point.y - rect2.bottom), 0);
            }
        }
    }

    public void e(ViewGroup viewGroup, boolean z) {
        this.bBD = true;
        f(viewGroup, z);
    }

    public void f(ViewGroup viewGroup, boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParamsA = a(viewGroup.getContext(), (Activity) null, viewGroup, z);
        a((Activity) null, marginLayoutParamsA);
        a(null, marginLayoutParamsA, viewGroup);
    }

    private void a(Activity activity, ViewGroup.MarginLayoutParams marginLayoutParams, ViewGroup viewGroup) {
        viewGroup.removeView(this);
        if (Build.VERSION.SDK_INT >= 21) {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                float elevation = viewGroup.getChildAt(i).getElevation();
                if (elevation > getElevation()) {
                    setElevation(elevation);
                }
            }
        }
        viewGroup.addView(this, marginLayoutParams);
        bringToFront();
        if (Build.VERSION.SDK_INT < 19) {
            viewGroup.requestLayout();
            viewGroup.invalidate();
        }
        this.bBQ = true;
        this.bBX = activity;
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.ximalaya.ting.android.framework.view.snackbar.Snackbar.4
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                Snackbar.this.getViewTreeObserver().removeOnPreDrawListener(this);
                if (Snackbar.this.bBN == null) {
                    return true;
                }
                if (Snackbar.this.bBD) {
                    Snackbar.this.bBN.v(Snackbar.this);
                } else {
                    Snackbar.this.bBN.u(Snackbar.this);
                }
                if (Snackbar.this.bBA) {
                    return true;
                }
                Snackbar.this.bBN.w(Snackbar.this);
                Snackbar.this.bBD = false;
                return true;
            }
        });
        if (!this.bBA) {
            if (Lu()) {
                Ak();
                return;
            }
            return;
        }
        Animation animationLoadAnimation = null;
        try {
            animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), b(this.bBo));
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (animationLoadAnimation != null) {
            animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.ximalaya.ting.android.framework.view.snackbar.Snackbar.5
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    if (Snackbar.this.bBN != null) {
                        Snackbar.this.bBN.w(Snackbar.this);
                        Snackbar.this.bBD = false;
                    }
                    if (Snackbar.this.bBj != null) {
                        Snackbar snackbar = Snackbar.this;
                        snackbar.cZ(snackbar.bBj);
                    }
                    Snackbar.this.post(new Runnable() { // from class: com.ximalaya.ting.android.framework.view.snackbar.Snackbar.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Snackbar.this.bBv = System.currentTimeMillis();
                            if (Snackbar.this.bBx == -1) {
                                Snackbar.this.bBx = Snackbar.this.getDuration();
                            }
                            if (Snackbar.this.Lu()) {
                                Snackbar.this.Ak();
                            }
                        }
                    });
                }
            });
            startAnimation(animationLoadAnimation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cZ(View view) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(8);
        android.support.v4.view.a.a.a(accessibilityEventObtain).setSource(view);
        try {
            view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
        } catch (IllegalStateException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Lu() {
        return !Lv();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Lv() {
        return getDuration() == a.LENGTH_INDEFINITE.getDuration();
    }

    @TargetApi(16)
    private boolean t(ViewGroup viewGroup) {
        return Build.VERSION.SDK_INT >= 16 && (viewGroup.getWindowSystemUiVisibility() & WXMediaMessage.TITLE_LENGTH_LIMIT) == 512;
    }

    private boolean z(Activity activity) {
        return Build.VERSION.SDK_INT >= 19 && (activity.getWindow().getAttributes().flags & 134217728) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ak() {
        postDelayed(this.bCb, getDuration());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aB(long j) {
        postDelayed(this.bCb, j);
    }

    public void Lw() {
        this.bBC = true;
        dismiss();
    }

    public void dismiss() {
        dl(this.bBB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dl(boolean z) {
        if (this.bBS) {
            return;
        }
        this.bBS = true;
        com.ximalaya.ting.android.framework.view.snackbar.b.c cVar = this.bBN;
        if (cVar != null && this.bBQ) {
            if (this.bBC) {
                cVar.y(this);
            } else {
                cVar.x(this);
            }
        }
        if (!z) {
            finish();
            return;
        }
        Animation animationLoadAnimation = null;
        try {
            animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), c(this.bBo));
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (animationLoadAnimation != null) {
            animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.ximalaya.ting.android.framework.view.snackbar.Snackbar.6
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    Snackbar.this.post(new Runnable() { // from class: com.ximalaya.ting.android.framework.view.snackbar.Snackbar.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Snackbar.this.finish();
                        }
                    });
                }
            });
            startAnimation(animationLoadAnimation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finish() {
        clearAnimation();
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
        com.ximalaya.ting.android.framework.view.snackbar.b.c cVar = this.bBN;
        if (cVar != null && this.bBQ) {
            cVar.z(this);
        }
        this.bBQ = false;
        this.bBS = false;
        this.bBC = false;
        this.bBX = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.bBQ = false;
        Runnable runnable = this.bCb;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        Runnable runnable2 = this.bCc;
        if (runnable2 != null) {
            removeCallbacks(runnable2);
        }
    }

    void jK(int i) {
        jL(i);
    }

    protected void jL(int i) {
        Runnable runnable = this.bCc;
        if (runnable != null) {
            post(runnable);
        }
    }

    protected void Lx() {
        if (this.bBS || ((ViewGroup) getParent()) == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        a(this.bBX, marginLayoutParams);
        setLayoutParams(marginLayoutParams);
    }

    protected void a(Activity activity, ViewGroup.MarginLayoutParams marginLayoutParams) {
        if (this.bBZ) {
            marginLayoutParams.topMargin = this.bBr;
            marginLayoutParams.rightMargin = this.bBu;
            marginLayoutParams.leftMargin = this.bBt;
            marginLayoutParams.bottomMargin = this.bBs;
        } else {
            marginLayoutParams.topMargin = this.bBr;
            marginLayoutParams.rightMargin = this.bBu;
            int i = this.bBt;
            int i2 = this.Ls;
            marginLayoutParams.leftMargin = i + i2;
            marginLayoutParams.bottomMargin = this.bBs + i2;
        }
        a(activity, this.bBT);
        marginLayoutParams.rightMargin += this.bBT.right;
        marginLayoutParams.bottomMargin += this.bBT.bottom;
    }

    public int getActionColor() {
        return this.bBz;
    }

    public CharSequence getActionLabel() {
        return this.bBy;
    }

    public int getTextColor() {
        return this.Mx;
    }

    public int getColor() {
        return this.FU;
    }

    public int getLineColor() {
        return this.bBn.intValue();
    }

    public CharSequence getText() {
        return this.nO;
    }

    public long getDuration() {
        long j = this.bBH;
        return j == -1 ? this.bBi.getDuration() : j;
    }

    public com.ximalaya.ting.android.framework.view.snackbar.a.a getType() {
        return this.bBh;
    }

    public int getOffset() {
        return this.Ls;
    }

    public boolean isShowing() {
        return this.bBQ;
    }

    public boolean Ly() {
        return this.bBS;
    }

    public static int b(b bVar) {
        return bVar == b.TOP ? com.ximalaya.ting.android.framework.c.a.framework_sb_top_in : com.ximalaya.ting.android.framework.c.a.framework_sb_bottom_in;
    }

    public static int c(b bVar) {
        return bVar == b.TOP ? com.ximalaya.ting.android.framework.c.a.framework_sb_top_out : com.ximalaya.ting.android.framework.c.a.framework_sb_bottom_out;
    }

    public static void setBackgroundDrawable(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT < 16) {
            view.setBackgroundDrawable(drawable);
        } else {
            view.setBackground(drawable);
        }
    }
}
