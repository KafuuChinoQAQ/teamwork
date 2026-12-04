package com.ximalaya.ting.android.host.view.datepicker.b;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import com.tencent.smtt.sdk.WebView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    public ViewGroup Wl;
    private boolean byP;
    private Context context;
    private boolean cqM;
    protected ViewGroup csD;
    private ViewGroup cvf;
    private ViewGroup cvg;
    private e cvm;
    protected InterfaceC0261a cvn;
    private boolean cvo;
    private Animation cvp;
    private Animation cvq;
    private com.ximalaya.ting.android.framework.view.dialog.l cvr;
    protected View cvs;
    private final FrameLayout.LayoutParams cve = new FrameLayout.LayoutParams(-1, -2, 80);
    protected int cvh = -16417281;
    protected int cvi = -4007179;
    protected int cvj = -657931;
    protected int cvk = WebView.NIGHT_MODE_COLOR;
    protected int cvl = -1;
    private int gravity = 80;
    private boolean cvt = true;
    private View.OnKeyListener cvu = new View.OnKeyListener() { // from class: com.ximalaya.ting.android.host.view.datepicker.b.a.4
        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 0 || !a.this.isShowing()) {
                return false;
            }
            if (a.this.cvn != null) {
                a.this.cvn.onCancel();
            }
            a.this.dismiss();
            return true;
        }
    };
    private final View.OnTouchListener cvv = new View.OnTouchListener() { // from class: com.ximalaya.ting.android.host.view.datepicker.b.a.5
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (a.this.cvn != null) {
                a.this.cvn.onCancel();
            }
            a.this.dismiss();
            return false;
        }
    };

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.view.datepicker.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0261a {
        void onCancel();
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("BasePickerView.java", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 73);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 98);
        aJs = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.framework.view.dialog.XmBaseDialog", "", "", "", "void"), 357);
    }

    protected void ahg() {
    }

    public boolean ahj() {
        return false;
    }

    public a(Context context) {
        this.context = context;
    }

    protected void lo(int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        if (ahj()) {
            int i2 = com.ximalaya.ting.android.host.a.f.host_layout_basepickerview;
            this.cvg = (ViewGroup) ((View) com.ximalaya.a.c.Hm().a(new c(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i2), null, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i2), null, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING)));
            this.cvg.setBackgroundColor(0);
            this.csD = (ViewGroup) this.cvg.findViewById(com.ximalaya.ting.android.host.a.e.content_container);
            FrameLayout.LayoutParams layoutParams = this.cve;
            layoutParams.leftMargin = 30;
            layoutParams.rightMargin = 30;
            this.csD.setLayoutParams(layoutParams);
            ahi();
            this.cvg.setOnClickListener(new AnonymousClass1());
        } else {
            if (this.Wl == null) {
                this.Wl = (ViewGroup) ((Activity) this.context).getWindow().getDecorView().findViewById(R.id.content);
            }
            int i3 = com.ximalaya.ting.android.host.a.f.host_layout_basepickerview;
            ViewGroup viewGroup = this.Wl;
            this.cvf = (ViewGroup) ((View) com.ximalaya.a.c.Hm().a(new d(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i3), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_1, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i3), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING)));
            this.cvf.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            if (i != 0) {
                this.cvf.setBackgroundColor(i);
            }
            this.csD = (ViewGroup) this.cvf.findViewById(com.ximalaya.ting.android.host.a.e.content_container);
            this.csD.setLayoutParams(this.cve);
        }
        ez(true);
    }

    static final View a(a aVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar2) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.view.datepicker.b.a$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BasePickerView.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.view.datepicker.widget.BasePickerView$1", "android.view.View", "view", "", "void"), 88);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            a.this.dismiss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    static final View b(a aVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar2) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    protected void init() {
        this.cvq = getInAnimation();
        this.cvp = getOutAnimation();
    }

    public void show() {
        if (ahj()) {
            showDialog();
        } else {
            if (isShowing()) {
                return;
            }
            this.cqM = true;
            dp(this.cvf);
            this.cvf.requestFocus();
        }
    }

    private void dp(View view) {
        this.Wl.addView(view);
        if (this.cvt) {
            this.csD.startAnimation(this.cvq);
        }
    }

    public boolean isShowing() {
        if (ahj()) {
            return false;
        }
        return this.cvf.getParent() != null || this.cqM;
    }

    public void dismiss() {
        if (ahj()) {
            QD();
            return;
        }
        if (this.cvo) {
            return;
        }
        if (this.cvt) {
            this.cvp.setAnimationListener(new Animation.AnimationListener() { // from class: com.ximalaya.ting.android.host.view.datepicker.b.a.2
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    a.this.ahh();
                }
            });
            this.csD.startAnimation(this.cvp);
        } else {
            ahh();
        }
        this.cvo = true;
    }

    public void ahh() {
        this.Wl.post(new Runnable() { // from class: com.ximalaya.ting.android.host.view.datepicker.b.a.3
            @Override // java.lang.Runnable
            public void run() {
                a.this.Wl.removeView(a.this.cvf);
                a.this.cqM = false;
                a.this.cvo = false;
                if (a.this.cvm != null) {
                    a.this.cvm.bo(a.this);
                }
            }
        });
    }

    public Animation getInAnimation() {
        return AnimationUtils.loadAnimation(this.context, i.y(this.gravity, true));
    }

    public Animation getOutAnimation() {
        return AnimationUtils.loadAnimation(this.context, i.y(this.gravity, false));
    }

    public void ez(boolean z) {
        ViewGroup viewGroup;
        if (ahj()) {
            viewGroup = this.cvg;
        } else {
            viewGroup = this.cvf;
        }
        viewGroup.setFocusable(z);
        viewGroup.setFocusableInTouchMode(z);
        if (z) {
            viewGroup.setOnKeyListener(this.cvu);
        } else {
            viewGroup.setOnKeyListener(null);
        }
    }

    protected a eA(boolean z) {
        ViewGroup viewGroup = this.cvf;
        if (viewGroup != null) {
            View viewFindViewById = viewGroup.findViewById(com.ximalaya.ting.android.host.a.e.outmost_container);
            if (z) {
                viewFindViewById.setOnTouchListener(this.cvv);
            } else {
                viewFindViewById.setOnTouchListener(null);
            }
        }
        return this;
    }

    public void eB(boolean z) {
        this.byP = z;
        com.ximalaya.ting.android.framework.view.dialog.l lVar = this.cvr;
        if (lVar != null) {
            lVar.setCancelable(z);
        }
    }

    public View findViewById(int i) {
        return this.csD.findViewById(i);
    }

    public void ahi() {
        if (this.cvg != null) {
            this.cvr = new com.ximalaya.ting.android.framework.view.dialog.l(this.context, com.ximalaya.ting.android.host.a.i.host_timepick_custom_dialog2);
            this.cvr.setCancelable(this.byP);
            this.cvr.setContentView(this.cvg);
            this.cvr.eK("timepick_custom_dialog2");
            this.cvr.getWindow().setWindowAnimations(com.ximalaya.ting.android.host.a.i.host_pickerview_dialogAnim);
            this.cvr.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.ximalaya.ting.android.host.view.datepicker.b.a.6
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    if (a.this.cvm != null) {
                        a.this.cvm.bo(a.this);
                    }
                }
            });
        }
    }

    public void showDialog() {
        com.ximalaya.ting.android.framework.view.dialog.l lVar = this.cvr;
        if (lVar != null) {
            org.a.a.a aVarA = org.a.b.b.b.a(aJs, this, lVar);
            try {
                lVar.show();
            } finally {
                PluginAgent.aspectOf().afterDialogShow(aVarA);
            }
        }
    }

    public void QD() {
        com.ximalaya.ting.android.framework.view.dialog.l lVar = this.cvr;
        if (lVar != null) {
            lVar.dismiss();
        }
    }

    public void a(InterfaceC0261a interfaceC0261a) {
        this.cvn = interfaceC0261a;
    }
}
