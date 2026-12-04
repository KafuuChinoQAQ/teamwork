package com.ximalaya.ting.android.host.view;

import android.app.Activity;
import android.graphics.Color;
import android.os.Handler;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tencent.smtt.sdk.WebView;
import com.ximalaya.ting.android.framework.g.r;
import com.ximalaya.ting.android.host.view.ShadowView.b;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.android.xmtrace.widget.BasePopupWindow;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class d extends BasePopupWindow {
    private static final String TAG;
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private static List<WeakReference<d>> cqZ;
    private Activity aYD;
    private View cqL;
    private View cqN;
    private FrameLayout cqO;
    private View cqQ;
    private TextView cqR;
    private ImageView cqS;
    private ImageView cqT;
    private ViewTreeObserver.OnGlobalLayoutListener cqU;
    private b cqW;
    private int cqX;
    private com.ximalaya.ting.android.framework.a.a cqY;
    private Handler mHandler;
    private int theme = -1;
    private boolean cqM = false;
    private boolean cqP = true;
    private List<b> cqV = new CopyOnWriteArrayList();
    private int layout = com.ximalaya.ting.android.host.a.f.host_layout_tips;

    public interface a {
        void onDismissed();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("CustomTipsView.java", d.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 109);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "showAsDropDown", "com.ximalaya.ting.android.host.view.CustomTipsView", "android.view.View:int:int", "anchor:xoff:yoff", "", "void"), 471);
        aJs = bVar.a("method-call", bVar.b("1", "showAsDropDown", "com.ximalaya.ting.android.host.view.CustomTipsView", "android.view.View:int:int", "anchor:xoff:yoff", "", "void"), 483);
    }

    static {
        ajc$preClinit();
        TAG = d.class.getSimpleName();
        cqZ = new ArrayList();
    }

    public d(Activity activity) {
        this.aYD = activity;
        R(activity);
        cqZ.add(new WeakReference<>(this));
    }

    private void R(final Activity activity) {
        this.mHandler = new Handler(activity.getMainLooper());
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(activity);
        int i = this.layout;
        this.cqQ = (View) com.ximalaya.a.c.Hm().a(new e(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        setWidth(-1);
        setHeight(-2);
        setOutsideTouchable(true);
        update();
        this.cqR = (TextView) this.cqQ.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_content);
        this.cqN = this.cqQ.findViewById(com.ximalaya.ting.android.host.a.e.host_layout_container);
        this.cqO = (FrameLayout) this.cqQ.findViewById(com.ximalaya.ting.android.host.a.e.host_fl_content);
        this.cqR.setVisibility(0);
        this.cqS = (ImageView) this.cqQ.findViewById(com.ximalaya.ting.android.host.a.e.host_iv_up);
        this.cqT = (ImageView) this.cqQ.findViewById(com.ximalaya.ting.android.host.a.e.host_iv_down);
        setContentView(this.cqQ);
        this.cqQ.setOnTouchListener(new View.OnTouchListener() { // from class: com.ximalaya.ting.android.host.view.d.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                b bVar;
                View viewFindViewById = view.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_content);
                if (viewFindViewById != null && motionEvent.getRawX() < viewFindViewById.getX() + viewFindViewById.getWidth() && motionEvent.getRawX() > viewFindViewById.getX()) {
                    if (d.this.cqV != null && !d.this.cqV.isEmpty() && (bVar = (b) d.this.cqV.get(0)) != null && bVar.cro != null) {
                        bVar.cro.onReady();
                    }
                    if (d.this.cqY != null) {
                        d.this.cqY.onReady();
                    }
                }
                d.this.dismiss();
                return true;
            }
        });
        AutoTraceHelper.d(this.cqQ, "");
        setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.ximalaya.ting.android.host.view.d.2
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                com.ximalaya.ting.android.host.util.a.l.a(d.this.getContentView().getViewTreeObserver(), d.this.cqU);
                if (d.this.cqW != null && d.this.cqW.crm) {
                    com.ximalaya.ting.android.opensdk.util.m.fr(activity).j(d.this.cqW.key, true);
                }
                d.this.mHandler.postDelayed(new Runnable() { // from class: com.ximalaya.ting.android.host.view.d.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        d.this.ago();
                    }
                }, 500L);
            }
        });
    }

    static final View a(d dVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    public void a(b bVar) {
        if (this.cqV.size() <= 1) {
            com.ximalaya.ting.android.xmutil.d.i("CustomTipsView", "追加: " + bVar.content);
            this.cqV.add(bVar);
            return;
        }
        com.ximalaya.ting.android.xmutil.d.i("CustomTipsView", bVar.content + ", " + bVar.priority);
        for (int i = 1; i < this.cqV.size(); i++) {
            b bVar2 = this.cqV.get(i);
            com.ximalaya.ting.android.xmutil.d.i("CustomTipsView", bVar2.content + ", " + bVar2.priority);
            if (bVar2.priority <= bVar.priority) {
                this.cqV.add(i, bVar);
                com.ximalaya.ting.android.xmutil.d.i("CustomTipsView", "在位置" + i + "插入: " + bVar.content);
                return;
            }
        }
        com.ximalaya.ting.android.xmutil.d.i("CustomTipsView", "追加: " + bVar.content);
        this.cqV.add(bVar);
    }

    public void agn() {
        if (this.cqM) {
            com.ximalaya.ting.android.xmutil.d.i("CustomTipsView", "正在展示tip......");
        } else {
            ago();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ago() {
        this.cqM = true;
        ags();
        List<b> list = this.cqV;
        boolean z = false;
        if (list != null && list.size() > 0) {
            try {
                final b bVar = this.cqV.get(0);
                this.cqW = bVar;
                if (bVar != null) {
                    com.ximalaya.ting.android.xmutil.d.i("CustomTipsView", "展示tip: " + bVar.content);
                    if (bVar.level != 1) {
                        if (bVar.level == 2) {
                            if (bVar.crs != -1 && bVar.crs == 1) {
                                z = true;
                            }
                            com.ximalaya.ting.android.xmutil.d.i("CustomTipsView", "外部响应: " + z);
                            setOutsideTouchable(z);
                            this.cqR.setBackgroundResource(com.ximalaya.ting.android.host.a.d.host_bg_rect_white_radius_10);
                            this.cqR.setTextColor(WebView.NIGHT_MODE_COLOR);
                            this.cqS.setImageResource(com.ximalaya.ting.android.host.a.d.host_tip_triangle_light);
                            this.cqT.setImageResource(com.ximalaya.ting.android.host.a.d.host_tip_triangle_light);
                            b(bVar);
                        }
                    } else {
                        if (bVar.crs == -1 || bVar.crs == 1) {
                            z = true;
                        }
                        com.ximalaya.ting.android.xmutil.d.i("CustomTipsView", "外部响应: " + z);
                        setOutsideTouchable(z);
                        if (this.cqL == null) {
                            this.cqR.setBackgroundResource(com.ximalaya.ting.android.host.a.d.host_bg_rect_c0000000_radius_10);
                            this.cqR.setTextColor(-1);
                        }
                        this.cqS.setImageResource(com.ximalaya.ting.android.host.a.d.host_tip_triangle_dark);
                        this.cqT.setImageResource(com.ximalaya.ting.android.host.a.d.host_tip_triangle_dark);
                        a(bVar, bVar.crj, bVar.direction, bVar.offset);
                    }
                    if (this.theme == 0) {
                        this.cqS.setImageResource(com.ximalaya.ting.android.host.a.d.host_tip_triangle_dark);
                        this.cqT.setImageResource(com.ximalaya.ting.android.host.a.d.host_tip_triangle_dark);
                    } else if (this.theme == 1) {
                        this.cqS.setImageResource(com.ximalaya.ting.android.host.a.d.host_tip_triangle_light);
                        this.cqT.setImageResource(com.ximalaya.ting.android.host.a.d.host_tip_triangle_light);
                    }
                    if (bVar.crl) {
                        this.cqQ.postDelayed(new Runnable() { // from class: com.ximalaya.ting.android.host.view.d.3
                            @Override // java.lang.Runnable
                            public void run() {
                                b bVar2;
                                if (d.this.cqV == null || d.this.cqV.isEmpty() || (bVar2 = (b) d.this.cqV.get(0)) == null || bVar2.key == null || bVar.key == null || !bVar2.key.equals(bVar.key) || d.this.aYD == null || d.this.aYD.isFinishing()) {
                                    return;
                                }
                                try {
                                    d.this.dismiss();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }, bVar.bVH);
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        this.cqW = null;
        this.cqM = false;
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        Activity activity;
        View decorView;
        if (this.cqP) {
            super.dismiss();
            if (!this.cqV.isEmpty()) {
                b bVar = this.cqV.get(0);
                if (bVar != null) {
                    if (bVar.crr != null && (activity = this.aYD) != null && activity.getWindow() != null && (decorView = this.aYD.getWindow().getDecorView()) != null && (decorView instanceof ViewGroup)) {
                        ((ViewGroup) decorView).removeView(bVar.crr);
                    }
                    com.ximalaya.ting.android.xmutil.d.i("CustomTipsView", "移除tip: " + bVar.content);
                    if (bVar.crn != null) {
                        bVar.crn.onDismissed();
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.cqN.getLayoutParams();
                    marginLayoutParams.leftMargin = 0;
                    marginLayoutParams.rightMargin = 0;
                    this.cqN.setLayoutParams(marginLayoutParams);
                    this.cqV.remove(0);
                    return;
                }
                return;
            }
            com.ximalaya.ting.android.xmutil.d.i("CustomTipsView", "显示所有tip完成");
            this.cqM = false;
        }
    }

    public void agp() {
        dismiss();
        this.cqV.clear();
    }

    private void setContent(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.cqR.setText(str);
    }

    @Override // com.ximalaya.ting.android.xmtrace.widget.BasePopupWindow, android.widget.PopupWindow
    public void showAsDropDown(final View view, final int i, final int i2, final int i3) {
        if (view == null) {
            return;
        }
        if (view.getWindowToken() == null) {
            if (this.cqW != null) {
                com.ximalaya.ting.android.xmutil.d.i(TAG, "showAsDropDown anchor window token is null " + this.cqW.content);
            }
            view.post(new Runnable() { // from class: com.ximalaya.ting.android.host.view.d.4
                @Override // java.lang.Runnable
                public void run() {
                    d.super.showAsDropDown(view, i, i2, i3);
                }
            });
            return;
        }
        super.showAsDropDown(view, i, i2, i3);
    }

    private void b(b bVar) {
        View decorView;
        Activity activity = this.aYD;
        if (activity == null || activity.getWindow() == null || (decorView = this.aYD.getWindow().getDecorView()) == null) {
            return;
        }
        if (decorView instanceof ViewGroup) {
            ShadowView shadowView = new ShadowView(this.aYD);
            int[] iArr = new int[2];
            bVar.crj.getLocationInWindow(iArr);
            shadowView.setMode(1);
            shadowView.setBackgroundColor(Color.parseColor("#80000000"));
            int width = bVar.width == -1 ? bVar.crj.getWidth() : bVar.width;
            int height = bVar.height == -1 ? bVar.crj.getHeight() : bVar.height;
            int width2 = bVar.x == -1 ? iArr[0] + (bVar.crj.getWidth() / 2) : bVar.x;
            int height2 = bVar.y == -1 ? iArr[1] + (bVar.crj.getHeight() / 2) : bVar.y;
            shadowView.getClass();
            ShadowView.b bVar2 = shadowView.new b(bVar.shape, width2, height2, width, height);
            bVar2.crp = bVar.crp;
            bVar2.crq = bVar.crq;
            if (bVar.shape == 3) {
                bVar2.radius = bVar.radius;
            }
            bVar2.csz = new ShadowView.a() { // from class: com.ximalaya.ting.android.host.view.d.5
                @Override // com.ximalaya.ting.android.host.view.ShadowView.a
                public void agu() {
                    d.this.dismiss();
                }

                @Override // com.ximalaya.ting.android.host.view.ShadowView.a
                public void agv() {
                    d.this.dismiss();
                }
            };
            shadowView.a(bVar2);
            ((ViewGroup) decorView).addView(shadowView);
            bVar.crr = shadowView;
        }
        c(bVar);
    }

    private void c(b bVar) {
        if (bVar.level == 2) {
            bVar.offset = 0;
            if (bVar.direction == 1) {
                bVar.offset += bVar.crq;
                if (bVar.shape == 1) {
                    bVar.offset += Math.max(bVar.crj.getWidth() / 2, bVar.crj.getHeight() / 2);
                    bVar.offset += bVar.crj.getHeight() / 2;
                } else {
                    bVar.offset += bVar.crj.getHeight();
                }
            } else if (bVar.direction == 2) {
                if (bVar.shape == 1) {
                    bVar.offset += Math.max(bVar.crj.getWidth() / 2, bVar.crj.getHeight() / 2) - (bVar.crj.getHeight() / 2);
                }
                bVar.offset += bVar.crq;
            }
        }
        a(bVar, bVar.crj, bVar.direction, bVar.offset);
    }

    private void a(b bVar, View view, int i, int i2) {
        int height;
        if (r.cy(this.aYD) || view == null) {
            return;
        }
        if (bVar.level == 2) {
            if (bVar.direction == 2) {
                setContent(bVar.content + "👆");
            } else if (bVar.direction == 1) {
                setContent(bVar.content + "👇");
            }
        } else if (bVar.cri != null) {
            this.cqR.setText(bVar.cri);
        } else {
            setContent(bVar.content);
        }
        int[] iArr = new int[2];
        this.cqQ.measure(0, 0);
        view.getLocationOnScreen(iArr);
        if (bVar.y != -1) {
            iArr[1] = bVar.y;
        }
        if (bVar.offsetX == 0) {
            this.cqX = iArr[0] + (view.getWidth() / 2);
        } else {
            this.cqX = bVar.offsetX;
        }
        if (!isShowing() && !TextUtils.isEmpty(this.cqR.getText())) {
            if (i == 1) {
                this.cqS.setVisibility(4);
                this.cqT.setVisibility(0);
                if (bVar.level == 1) {
                    height = ((-this.cqQ.getMeasuredHeight()) - view.getHeight()) - i2;
                } else {
                    height = bVar.level == 2 ? (-this.cqQ.getMeasuredHeight()) - i2 : 0;
                }
                if (((iArr[1] + view.getHeight()) + height) - this.cqQ.getHeight() < 0) {
                    com.ximalaya.ting.android.xmutil.d.i("CustomTipsView", "上方空间不足，改为下方显示");
                    bVar.direction = 2;
                    c(bVar);
                    return;
                } else {
                    org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, (Object) this, (Object) this, new Object[]{view, org.a.b.a.b.pc(0), org.a.b.a.b.pc(height)});
                    try {
                        showAsDropDown(view, 0, height);
                        PluginAgent.aspectOf().popShowAsDrop(aVarA);
                    } catch (Throwable th) {
                        PluginAgent.aspectOf().popShowAsDrop(aVarA);
                        throw th;
                    }
                }
            } else if (i == 2) {
                this.cqS.setVisibility(0);
                this.cqT.setVisibility(4);
                if (iArr[1] + view.getHeight() + i2 > com.ximalaya.ting.android.framework.g.b.cn(this.aYD)) {
                    com.ximalaya.ting.android.xmutil.d.i("CustomTipsView", "下方空间不足，改为上方显示");
                    bVar.direction = 1;
                    c(bVar);
                    return;
                } else {
                    int i3 = i2 + 0;
                    org.a.a.a aVarA2 = org.a.b.b.b.a(aJs, (Object) this, (Object) this, new Object[]{view, org.a.b.a.b.pc(0), org.a.b.a.b.pc(i3)});
                    try {
                        showAsDropDown(view, 0, i3);
                        PluginAgent.aspectOf().popShowAsDrop(aVarA2);
                    } catch (Throwable th2) {
                        PluginAgent.aspectOf().popShowAsDrop(aVarA2);
                        throw th2;
                    }
                }
            } else {
                this.cqS.setVisibility(4);
                this.cqT.setVisibility(4);
            }
        }
        int iD = this.cqX - com.ximalaya.ting.android.framework.g.b.d(this.aYD, 16.0f);
        ((ViewGroup.MarginLayoutParams) this.cqS.getLayoutParams()).leftMargin = iD;
        ((ViewGroup.MarginLayoutParams) this.cqT.getLayoutParams()).leftMargin = iD;
        agq();
    }

    private void agq() {
        if (this.cqU == null) {
            this.cqU = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.ximalaya.ting.android.host.view.d.6
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (d.this.getContentView() == null || d.this.getContentView().getViewTreeObserver() == null) {
                        return;
                    }
                    com.ximalaya.ting.android.host.util.a.l.a(d.this.getContentView().getViewTreeObserver(), this);
                    d.this.agr();
                }
            };
        }
        getContentView().getViewTreeObserver().addOnGlobalLayoutListener(this.cqU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void agr() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.cqN.getLayoutParams();
        int measuredWidth = this.cqX - (this.cqN.getMeasuredWidth() / 2);
        if (this.cqN.getMeasuredWidth() + measuredWidth + 8 > com.ximalaya.ting.android.framework.g.b.cm(this.aYD)) {
            measuredWidth = (com.ximalaya.ting.android.framework.g.b.cm(this.aYD) - this.cqN.getMeasuredWidth()) - 8;
        }
        if (measuredWidth < 8) {
            measuredWidth = 8;
        }
        marginLayoutParams.leftMargin = measuredWidth;
        marginLayoutParams.rightMargin = 8;
        this.cqN.setLayoutParams(marginLayoutParams);
    }

    private void ags() {
        List<b> list = this.cqV;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (b bVar : this.cqV) {
            boolean z = com.ximalaya.ting.android.opensdk.util.m.fr(this.aYD).getBoolean(bVar.key) && bVar.crm;
            if (bVar.crj == null || bVar.crj.getVisibility() != 0 || (z && bVar.crk)) {
                this.cqV.remove(bVar);
            }
        }
    }

    public static class b {
        long bVH;
        public String content;
        public Spanned cri;
        public View crj;
        public boolean crk;
        boolean crl;
        boolean crm;
        a crn;
        com.ximalaya.ting.android.framework.a.a cro;
        int crp;
        int crq;
        ShadowView crr;
        private int crs;
        public int direction;
        int height;
        public String key;
        int level;
        public int offset;
        public int offsetX;
        int priority;
        int radius;
        int shape;
        int width;
        int x;
        int y;

        public b(String str, View view, int i, String str2) {
            this.content = "";
            this.offset = 20;
            this.crk = true;
            this.crl = true;
            this.crm = true;
            this.priority = 0;
            this.bVH = 3000L;
            this.level = 1;
            this.width = -1;
            this.height = -1;
            this.x = -1;
            this.y = -1;
            this.crs = -1;
            this.content = str;
            this.crj = view;
            this.direction = i;
            this.key = str2;
        }

        public b(Spanned spanned, View view, int i, String str) {
            this.content = "";
            this.offset = 20;
            this.crk = true;
            this.crl = true;
            this.crm = true;
            this.priority = 0;
            this.bVH = 3000L;
            this.level = 1;
            this.width = -1;
            this.height = -1;
            this.x = -1;
            this.y = -1;
            this.crs = -1;
            this.cri = spanned;
            this.crj = view;
            this.direction = i;
            this.key = str;
        }

        public static class a {
            private String content;
            private Spanned cri;
            private View crj;
            private a crn;
            private com.ximalaya.ting.android.framework.a.a cro;
            private int crp;
            private int crq;
            private String key;
            private int offsetX;
            private int priority;
            private int radius;
            private int shape;
            private int direction = 2;
            private int offset = 20;
            private boolean crk = true;
            private boolean crl = true;
            private boolean crm = true;
            private long bVH = 3000;
            private int level = 1;
            private int width = -1;
            private int height = -1;
            private int x = -1;
            private int y = -1;
            private int crs = -1;

            public a(String str, View view, String str2) {
                this.content = str;
                this.crj = view;
                this.key = str2;
            }

            public b agw() {
                b bVar;
                Spanned spanned = this.cri;
                if (spanned != null) {
                    bVar = new b(spanned, this.crj, this.direction, this.key);
                } else {
                    bVar = new b(this.content, this.crj, this.direction, this.key);
                }
                bVar.radius = this.radius;
                bVar.crl = this.crl;
                bVar.crm = this.crm;
                bVar.level = this.level;
                bVar.crp = this.crp;
                bVar.crq = this.crq;
                bVar.x = this.x;
                bVar.y = this.y;
                bVar.bVH = this.bVH;
                bVar.crk = this.crk;
                bVar.cro = this.cro;
                bVar.offset = this.offset;
                bVar.offsetX = this.offsetX;
                bVar.shape = this.shape;
                bVar.width = this.width;
                bVar.height = this.height;
                bVar.crn = this.crn;
                bVar.priority = this.priority;
                bVar.crs = this.crs;
                return bVar;
            }
        }
    }

    public static void agt() {
        Iterator<WeakReference<d>> it = cqZ.iterator();
        while (it.hasNext()) {
            WeakReference<d> next = it.next();
            if (next.get() != null) {
                next.get().agp();
            }
            it.remove();
        }
    }
}
