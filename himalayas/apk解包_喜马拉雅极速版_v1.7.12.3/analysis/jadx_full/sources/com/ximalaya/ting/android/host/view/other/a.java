package com.ximalaya.ting.android.host.view.other;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Build;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.g.z;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.g;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    public static boolean cBi;
    private com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a byI;
    private com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a byJ;
    private com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a byK;
    private AlertDialog byV;
    private View byW;
    private Button byY;
    private Button byZ;
    private TextView bza;
    private ImageView cBj;
    private TextView cBk;
    private com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a cBl;
    private DialogInterface.OnDismissListener cBo;
    private CharSequence byD = "未连WIFI，是否允许流量播放？";
    private String byE = "总是允许";
    private String byF = "允许本次";
    private boolean cBm = false;
    private boolean cBn = false;
    private DialogInterface.OnDismissListener bzc = new DialogInterface.OnDismissListener() { // from class: com.ximalaya.ting.android.host.view.other.a.1
        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            z.cV(false);
            a.cBi = false;
            if (a.this.cBo != null) {
                a.this.cBo.onDismiss(dialogInterface);
            }
        }
    };

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HintFreeFlowDialog.java", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 73);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.AlertDialog", "", "", "", "void"), 98);
    }

    static {
        ajc$preClinit();
        cBi = false;
    }

    public a(Activity activity) {
        if (Build.VERSION.SDK_INT >= 11) {
            this.byV = new AlertDialog.Builder(activity, com.ximalaya.ting.android.host.a.i.menuDialog).create();
        } else {
            this.byV = new AlertDialog.Builder(activity).create();
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(activity);
        int i = com.ximalaya.ting.android.host.a.f.host_hint_free_flow_dialog;
        this.byW = (View) com.ximalaya.a.c.Hm().a(new e(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        View view = this.byW;
        if (view != null) {
            this.bza = (TextView) view.findViewById(com.ximalaya.ting.android.host.a.e.msg_tv);
            this.cBk = (TextView) this.byW.findViewById(com.ximalaya.ting.android.host.a.e.msg_tv_track_hint);
            this.cBj = (ImageView) this.byW.findViewById(com.ximalaya.ting.android.host.a.e.main_freeflow_close);
            this.byY = (Button) this.byW.findViewById(com.ximalaya.ting.android.host.a.e.ok_btn);
            this.byZ = (Button) this.byW.findViewById(com.ximalaya.ting.android.host.a.e.neutral_btn);
        }
        this.byV.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.ximalaya.ting.android.host.view.other.a.2
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                z.cV(true);
                a.cBi = true;
            }
        });
    }

    static final View a(a aVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar2) {
        return layoutInflater.inflate(i, viewGroup);
    }

    public void show() {
        ail();
        if (this.byW == null) {
            return;
        }
        AlertDialog alertDialog = this.byV;
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, alertDialog);
        try {
            alertDialog.show();
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            this.byV.setOnDismissListener(this.bzc);
            if (this.byV.getWindow() != null) {
                this.byV.getWindow().setGravity(17);
                this.byV.getWindow().setContentView(this.byW);
                if (Build.VERSION.SDK_INT >= 14) {
                    this.byV.getWindow().addFlags(2);
                    this.byV.getWindow().setDimAmount(0.5f);
                }
            }
            this.byV.setCancelable(true);
            this.byV.setCanceledOnTouchOutside(true);
            this.bza.setText(this.byD);
            this.bza.setMovementMethod(ScrollingMovementMethod.getInstance());
            this.cBk.setVisibility(this.cBn ? 0 : 8);
            this.byY.setText(this.byE);
            this.byY.setOnClickListener(new AnonymousClass3());
            AutoTraceHelper.d(this.byY, "");
            this.byZ.setText(this.byF);
            this.byZ.setOnClickListener(new AnonymousClass4());
            AutoTraceHelper.d(this.byZ, "");
            this.cBj.setOnClickListener(new AnonymousClass5());
            AutoTraceHelper.d(this.cBj, "");
        } catch (Throwable th) {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.view.other.a$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HintFreeFlowDialog.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.view.other.HintFreeFlowDialog$3", "android.view.View", "v", "", "void"), 119);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            if (a.this.byV != null) {
                a.this.byV.dismiss();
            }
            if (a.this.byI != null) {
                a.this.byI.Li();
            }
            a.this.ke("alwaysAllowed");
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.view.other.a$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HintFreeFlowDialog.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.view.other.HintFreeFlowDialog$4", "android.view.View", "v", "", "void"), 134);
        }

        AnonymousClass4() {
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            if (a.this.byV != null) {
                a.this.byV.dismiss();
            }
            if (a.this.byK != null) {
                a.this.byK.Li();
            }
            a.this.ke("allowThisTime");
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.view.other.a$5, reason: invalid class name */
    class AnonymousClass5 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HintFreeFlowDialog.java", AnonymousClass5.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.view.other.HintFreeFlowDialog$5", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_9);
        }

        AnonymousClass5() {
        }

        static final void a(AnonymousClass5 anonymousClass5, View view, org.a.a.a aVar) {
            if (a.this.byV != null) {
                a.this.byV.dismiss();
            }
            if (a.this.byJ != null) {
                a.this.byJ.Li();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.cBo = onDismissListener;
    }

    public a J(CharSequence charSequence) {
        this.byD = charSequence;
        return this;
    }

    public a d(String str, com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a) {
        this.byE = str;
        this.byI = interfaceC0193a;
        return this;
    }

    public a e(String str, com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a) {
        this.byF = str;
        this.byK = interfaceC0193a;
        return this;
    }

    public a d(final com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a) {
        this.byV.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.ximalaya.ting.android.host.view.other.a.6
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a2 = interfaceC0193a;
                if (interfaceC0193a2 != null) {
                    interfaceC0193a2.Li();
                }
            }
        });
        this.byJ = interfaceC0193a;
        return this;
    }

    private void ail() {
        if (this.byD == null) {
            this.byD = "";
        }
        new g.j().nl(6026).mO("dialogView").bj("currPage", "playPage").bj("dialogTitle", this.byD.toString()).ath();
        com.ximalaya.ting.android.xmutil.d.d("HintFreeFlowDialog", "免流弹出现---");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ke(String str) {
        if (this.byD == null) {
            this.byD = "";
        }
        if (str == null) {
            str = "";
        }
        new g.j().nl(6027).mO("dialogClick").bj("currPage", "playPage").bj("dialogTitle", this.byD.toString()).bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, str).ath();
        com.ximalaya.ting.android.xmutil.d.d("HintFreeFlowDialog", "允许点击埋点---" + str);
    }

    public a e(com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a) {
        this.cBl = interfaceC0193a;
        return this;
    }

    public a eJ(boolean z) {
        this.cBm = z;
        return this;
    }

    public void dismiss() {
        AlertDialog alertDialog = this.byV;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }
}
