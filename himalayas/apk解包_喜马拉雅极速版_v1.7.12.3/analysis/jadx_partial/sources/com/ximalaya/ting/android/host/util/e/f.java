package com.ximalaya.ting.android.host.util.e;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.coloros.mcssdk.mode.Message;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.WebView;
import com.ximalaya.ting.android.framework.c.m;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private ViewTreeObserver.OnGlobalLayoutListener afj;
    private Activity context;
    private View cpR;
    private ViewGroup cpS;
    private LinearLayout cpZ;
    private LinearLayout cqa;
    private LinearLayout cqb;
    private boolean cqc;
    private List<a> cpT = new ArrayList();
    private List<a> cpU = new ArrayList();
    private List<a> cpV = new ArrayList();
    private HashMap<String, View> cpW = new HashMap<>();
    private List<a> cpX = new ArrayList();
    private float cpY = 8.0f;
    private int BL = 1;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("TitleBar.java", f.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), TbsListener.ErrorCode.NEEDDOWNLOAD_5);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 295);
    }

    public f(Activity activity) {
        this.context = activity;
    }

    public View agc() {
        return this.cpR;
    }

    public View jX(String str) {
        return this.cpW.get(str);
    }

    public View agd() {
        return jX("back");
    }

    public View age() {
        return jX(Message.TITLE);
    }

    public f u(ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new IllegalStateException("Title Bar Container Layout must not be null");
        }
        this.cpS = viewGroup;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        int i = com.ximalaya.ting.android.host.a.f.host_title_bar;
        this.cpR = (View) com.ximalaya.a.c.Hm().a(new g(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(true), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(true)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        if (this.cpR.getBackground() == null) {
            this.cpR.setBackgroundResource(com.ximalaya.ting.android.host.a.d.host_gray_underline);
        }
        this.cpR.setClickable(true);
        agh();
        IK();
        this.cpZ = (LinearLayout) this.cpR.findViewById(com.ximalaya.ting.android.host.a.e.layout_left);
        this.cqa = (LinearLayout) this.cpR.findViewById(com.ximalaya.ting.android.host.a.e.layout_right);
        this.cqb = (LinearLayout) this.cpR.findViewById(com.ximalaya.ting.android.host.a.e.layout_center);
        return this;
    }

    static final View a(f fVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    public void agf() {
        ViewGroup viewGroup = this.cpS;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public f a(a aVar, View.OnClickListener onClickListener) {
        if (aVar != null && !this.cpW.containsKey(aVar.tag)) {
            aVar.setOnClickListener(onClickListener);
            switch (aVar.cqe) {
                case -1:
                    this.cpT.add(aVar);
                    break;
                case 0:
                    this.cpV.add(aVar);
                    break;
                case 1:
                    this.cpU.add(aVar);
                    break;
            }
        }
        return this;
    }

    public f agg() throws Exception {
        a(this.cpZ, this.cpT);
        a(this.cqb, this.cpV);
        a(this.cqa, this.cpU);
        return this;
    }

    public void update() throws Exception {
        a(this.cpZ, this.cpT);
        a(this.cqb, this.cpV);
        a(this.cqa, this.cpU);
        agh();
    }

    public void jY(String str) {
        View viewJX = jX(str);
        if (viewJX != null) {
            this.cpZ.removeView(viewJX);
            this.cqb.removeView(viewJX);
            this.cqa.removeView(viewJX);
            this.cpW.remove(str);
        }
    }

    private void a(LinearLayout linearLayout, List<a> list) throws Exception {
        for (a aVar : list) {
            if (!this.cpX.contains(aVar)) {
                try {
                    a(aVar, linearLayout);
                } catch (NullPointerException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private void IK() {
        View view;
        ViewGroup.LayoutParams layoutParams;
        if (!m.but || (view = this.cpR) == null || (layoutParams = view.getLayoutParams()) == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        layoutParams.height += com.ximalaya.ting.android.framework.g.b.cq(this.context);
        this.cpR.setLayoutParams(layoutParams);
        View view2 = this.cpR;
        view2.setPadding(view2.getPaddingLeft(), this.cpR.getPaddingTop() + com.ximalaya.ting.android.framework.g.b.cq(this.context), this.cpR.getPaddingRight(), this.cpR.getPaddingBottom());
    }

    private void a(a aVar, LinearLayout linearLayout) throws Exception {
        int i = aVar.width != 0 ? aVar.width : -2;
        int i2 = aVar.height != 0 ? aVar.height : -1;
        View view = null;
        if (aVar.cqi == TextView.class) {
            i = aVar.width != 0 ? aVar.width : -2;
            i2 = aVar.height != 0 ? aVar.height : -2;
            TextView textView = new TextView(this.context);
            textView.setTextColor(this.context.getResources().getColor(aVar.color > 0 ? aVar.color : com.ximalaya.ting.android.host.a.b.host_black));
            if (!TextUtils.isEmpty(aVar.cqk)) {
                textView.setTextColor(Color.parseColor(aVar.cqk));
            }
            textView.setText(aVar.content > 0 ? this.context.getResources().getString(aVar.content) : "");
            if (!TextUtils.isEmpty(aVar.contentStr)) {
                textView.setText(aVar.contentStr);
            }
            textView.setTextSize(aVar.cqg > 0 ? aVar.cqg : 18.0f);
            textView.setTypeface(aVar.cqh == null ? Typeface.defaultFromStyle(0) : aVar.cqh);
            textView.setGravity(19);
            textView.setLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setContentDescription(aVar.contentStr);
            textView.setMaxLines(1);
            if (aVar.drawable > 0) {
                textView.setCompoundDrawablePadding(com.ximalaya.ting.android.framework.g.b.d(this.context, 5.0f));
                textView.setCompoundDrawables(b.k(this.context, aVar.drawable), null, null, null);
            }
            view = textView;
        } else if (aVar.cqi == ImageView.class && aVar.drawable > 0) {
            ImageView imageView = new ImageView(this.context);
            Drawable drawableK = b.k(this.context, aVar.drawable);
            if (aVar.color > 0) {
                drawableK = b.c(this.context, aVar.drawable, aVar.color);
            }
            if (!TextUtils.isEmpty(aVar.cqk)) {
                drawableK = b.d(this.context, aVar.drawable, aVar.cqk);
            }
            imageView.setImageDrawable(drawableK);
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            view = imageView;
        } else if (aVar.layout > 0) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
            int i3 = aVar.layout;
            view = (View) com.ximalaya.a.c.Hm().a(new h(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i3), linearLayout, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_1, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i3), linearLayout, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        }
        if (view != null) {
            view.setOnClickListener(aVar.cqj);
            AutoTraceHelper.d(view, "");
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i2);
            if (aVar.cql) {
                if (aVar.cqe == -1) {
                    layoutParams.leftMargin = com.ximalaya.ting.android.framework.g.b.d(this.context, aVar.cqm);
                } else if (aVar.cqe == 1) {
                    layoutParams.rightMargin = com.ximalaya.ting.android.framework.g.b.d(this.context, aVar.cqm);
                }
            }
            linearLayout.addView(view, aVar.index, layoutParams);
            this.cpW.put(aVar.tag, view);
            this.cpX.add(aVar);
        }
    }

    static final View b(f fVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    private void agh() {
        if (this.afj == null) {
            this.afj = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.ximalaya.ting.android.host.util.e.f.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    View viewFindViewById;
                    View viewFindViewById2;
                    View viewFindViewById3;
                    ViewGroup.LayoutParams layoutParams;
                    ViewGroup.LayoutParams layoutParams2;
                    l.a(f.this.cpR.getViewTreeObserver(), this);
                    if (f.this.cpR == null || (viewFindViewById = f.this.cpR.findViewById(com.ximalaya.ting.android.host.a.e.layout_left)) == null || (viewFindViewById2 = f.this.cpR.findViewById(com.ximalaya.ting.android.host.a.e.layout_right)) == null || (viewFindViewById3 = f.this.cpR.findViewById(com.ximalaya.ting.android.host.a.e.layout_center)) == null) {
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams3 = viewFindViewById.getLayoutParams();
                    ViewGroup.LayoutParams layoutParams4 = viewFindViewById3.getLayoutParams();
                    ViewGroup.LayoutParams layoutParams5 = viewFindViewById2.getLayoutParams();
                    layoutParams3.width = -2;
                    layoutParams4.width = -2;
                    layoutParams5.width = -2;
                    viewFindViewById.measure(0, 0);
                    viewFindViewById3.measure(0, 0);
                    viewFindViewById2.measure(0, 0);
                    int measuredWidth = viewFindViewById.getMeasuredWidth();
                    int measuredWidth2 = viewFindViewById2.getMeasuredWidth();
                    int measuredWidth3 = viewFindViewById3.getMeasuredWidth();
                    int iCm = (f.this.context.getRequestedOrientation() == 1 ? com.ximalaya.ting.android.framework.g.b.cm(f.this.context) : com.ximalaya.ting.android.framework.g.b.cn(f.this.context)) - (com.ximalaya.ting.android.framework.g.b.d(f.this.context, 10.0f) * 2);
                    if (measuredWidth == 0 && measuredWidth2 == 0) {
                        measuredWidth = iCm / 3;
                        measuredWidth2 = measuredWidth;
                    } else if (measuredWidth == 0 || measuredWidth2 == 0) {
                        measuredWidth = Math.max(measuredWidth, measuredWidth2);
                        measuredWidth2 = Math.max(measuredWidth, measuredWidth2);
                    }
                    if (measuredWidth3 != 0) {
                        measuredWidth3 = iCm - (Math.max(measuredWidth, measuredWidth2) * 2);
                        if (measuredWidth3 < 0) {
                            measuredWidth3 = iCm - (Math.min(measuredWidth, measuredWidth2) * 2);
                            if (measuredWidth > measuredWidth2) {
                                measuredWidth2 = iCm - measuredWidth;
                            } else {
                                measuredWidth = iCm - measuredWidth2;
                            }
                        }
                    } else {
                        measuredWidth = iCm - measuredWidth2;
                    }
                    if (f.this.cqc) {
                        measuredWidth3 = iCm - (Math.min(measuredWidth, measuredWidth2) * 2);
                        if (measuredWidth > measuredWidth2) {
                            viewFindViewById3.setPadding(measuredWidth - measuredWidth2, 0, 0, 0);
                        } else if (measuredWidth < measuredWidth2) {
                            viewFindViewById3.setPadding(0, 0, measuredWidth2 - measuredWidth, 0);
                        }
                    }
                    layoutParams3.width = measuredWidth;
                    layoutParams4.width = measuredWidth3;
                    layoutParams5.width = measuredWidth2;
                    if (!(f.this.cpR instanceof RelativeLayout)) {
                        layoutParams2 = layoutParams4;
                        layoutParams = layoutParams5;
                        if (f.this.cpR instanceof FrameLayout) {
                            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams4;
                            layoutParams6.gravity = 17;
                            FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) layoutParams5;
                            layoutParams7.gravity = 5;
                            layoutParams2 = layoutParams6;
                            layoutParams = layoutParams7;
                        }
                    } else {
                        RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) layoutParams4;
                        layoutParams8.addRule(14);
                        RelativeLayout.LayoutParams layoutParams9 = (RelativeLayout.LayoutParams) layoutParams5;
                        layoutParams9.addRule(11);
                        layoutParams2 = layoutParams8;
                        layoutParams = layoutParams9;
                    }
                    viewFindViewById.setLayoutParams(layoutParams3);
                    viewFindViewById2.setLayoutParams(layoutParams);
                    viewFindViewById3.setLayoutParams(layoutParams2);
                }
            };
        }
        this.cpR.getViewTreeObserver().addOnGlobalLayoutListener(this.afj);
    }

    public static class a {
        public int color;
        public int content;
        private String contentStr;
        public int cqe;
        public int cqf;
        public int cqg;
        public Typeface cqh;
        public Class cqi;
        public View.OnClickListener cqj;
        public String cqk;
        public boolean cql;
        public int cqm;
        public int drawable;
        public int height;
        private int index;
        public int layout;
        public int priority;
        public String tag;
        public int width;

        public a(String str, int i, int i2, int i3, int i4, Class cls, int i5) {
            this(str, i, i2, i3, i4, cls, i5, 8);
        }

        public a(String str, int i, int i2, int i3, int i4, Class cls, int i5, int i6) {
            this(str, i, i2, i3, -1, i4, cls, i5, i6);
        }

        public a(String str, int i, int i2, int i3, int i4, int i5, Class cls, int i6, int i7) {
            this.index = -1;
            this.cql = true;
            this.priority = 0;
            this.cqm = 8;
            if (TextUtils.isEmpty(str)) {
                throw new IllegalStateException("ActionType TAG must not be empty");
            }
            this.tag = str;
            this.cqe = i;
            this.content = i2;
            this.drawable = i3;
            this.cqf = i4;
            this.color = i5;
            this.cqi = cls;
            this.priority = i6;
            this.cqm = i7;
        }

        public a(String str, int i, int i2, int i3, int i4, Class cls) {
            this(str, i, i2, i3, i4, cls, 0);
        }

        public static a agi() {
            return new a(Message.TITLE, 0, com.ximalaya.ting.android.host.a.h.host_ximalaya, 0, com.ximalaya.ting.android.host.a.b.host_theme_title_bar_text, TextView.class);
        }

        public static a agj() {
            return new a("back", -1, 0, com.ximalaya.ting.android.host.a.d.host_btn_orange_back_selector, 0, ImageView.class);
        }

        public void setOnClickListener(View.OnClickListener onClickListener) {
            this.cqj = onClickListener;
        }

        public a jZ(String str) {
            this.contentStr = str;
            return this;
        }

        public a lb(int i) {
            this.cqg = i;
            return this;
        }

        public a bT(int i, int i2) {
            this.width = i;
            this.height = i2;
            return this;
        }
    }

    public void release() {
        View view = this.cpR;
        if (view != null) {
            l.a(view.getViewTreeObserver(), this.afj);
        }
    }

    public void setTheme(int i) {
        if (this.BL == i) {
            return;
        }
        e(i, this.cpT);
        e(i, this.cpV);
        e(i, this.cpU);
        this.BL = i;
    }

    private void e(int i, List<a> list) {
        for (a aVar : list) {
            View view = this.cpW.get(aVar.tag);
            if (view != null) {
                if (view instanceof ImageView) {
                    ((ImageView) view).setImageResource(i == 1 ? aVar.drawable : aVar.cqf);
                }
                if (view instanceof TextView) {
                    ((TextView) view).setTextColor(i == 1 ? WebView.NIGHT_MODE_COLOR : -1);
                }
            }
        }
    }
}
