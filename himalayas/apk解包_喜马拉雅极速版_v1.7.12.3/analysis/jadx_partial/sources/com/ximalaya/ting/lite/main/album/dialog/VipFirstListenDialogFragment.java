package com.ximalaya.ting.lite.main.album.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.v4.app.j;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.g;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public class VipFirstListenDialogFragment extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private boolean bGV = false;
    private long ddL;
    private LinearLayout dhu;
    private TextView dhv;
    private com.ximalaya.ting.android.host.model.l.d dhw;
    private a dhx;

    public interface a {
        void no(String str);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("VipFirstListenDialogFragment.java", VipFirstListenDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 61);
    }

    public void a(com.ximalaya.ting.android.host.model.l.d dVar) {
        this.dhw = dVar;
    }

    public void a(a aVar) {
        this.dhx = aVar;
    }

    static final View a(VipFirstListenDialogFragment vipFirstListenDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = com.ximalaya.ting.android.a.a.h.main_dialog_vip_first_listen;
        View view = (View) com.ximalaya.a.c.Hm().a(new d(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.dhu = (LinearLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ll_close);
        this.dhv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_buy_vip);
        com.ximalaya.ting.android.host.model.l.d dVar = this.dhw;
        if (dVar != null && !TextUtils.isEmpty(dVar.buttonContent)) {
            this.dhv.setText(this.dhw.buttonContent);
        }
        this.dhv.setOnClickListener(new AnonymousClass1());
        AutoTraceHelper.a(this.dhv, "default", "");
        view.setOnClickListener(new AnonymousClass2());
        AutoTraceHelper.a(view, "default", "");
        this.dhu.setOnClickListener(new AnonymousClass3());
        AutoTraceHelper.a(this.dhu, "default", "");
        new g.j().nl(12739).mO("dialogView").bj(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, String.valueOf(this.ddL)).ath();
        return view;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.album.dialog.VipFirstListenDialogFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("VipFirstListenDialogFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.dialog.VipFirstListenDialogFragment$1", "android.view.View", "v", "", "void"), 70);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (q.KC().cV(view)) {
                VipFirstListenDialogFragment.this.dismissAllowingStateLoss();
                if (VipFirstListenDialogFragment.this.dhx == null || VipFirstListenDialogFragment.this.dhw == null || TextUtils.isEmpty(VipFirstListenDialogFragment.this.dhw.url)) {
                    return;
                }
                VipFirstListenDialogFragment.this.dhx.no(VipFirstListenDialogFragment.this.dhw.url);
                new g.j().nl(12740).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "购买").bj(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, String.valueOf(VipFirstListenDialogFragment.this.ddL)).ath();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new com.ximalaya.ting.lite.main.album.dialog.a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.album.dialog.VipFirstListenDialogFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("VipFirstListenDialogFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.dialog.VipFirstListenDialogFragment$2", "android.view.View", "v", "", "void"), 92);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            VipFirstListenDialogFragment.this.dismissAllowingStateLoss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.album.dialog.VipFirstListenDialogFragment$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("VipFirstListenDialogFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.dialog.VipFirstListenDialogFragment$3", "android.view.View", "v", "", "void"), 99);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            VipFirstListenDialogFragment.this.dismissAllowingStateLoss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.requestWindowFeature(1);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
        return dialogOnCreateDialog;
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        this.bGV = false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment
    public void a(j jVar, String str) {
        if (this.bGV) {
            return;
        }
        this.bGV = true;
        super.a(jVar, str);
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, android.support.v4.app.DialogFragment
    public void dismiss() {
        super.dismiss();
    }

    public void setAlbumId(long j) {
        this.ddL = j;
    }
}
