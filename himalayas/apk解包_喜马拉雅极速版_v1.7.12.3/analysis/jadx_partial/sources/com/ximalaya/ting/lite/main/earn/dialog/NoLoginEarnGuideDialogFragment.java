package com.ximalaya.ting.lite.main.earn.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public class NoLoginEarnGuideDialogFragment extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private boolean bGV = false;
    private boolean doN = false;
    private com.ximalaya.ting.android.host.b.h doO;
    private ImageView doi;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("NoLoginEarnGuideDialogFragment.java", NoLoginEarnGuideDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 54);
    }

    static final View a(NoLoginEarnGuideDialogFragment noLoginEarnGuideDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = com.ximalaya.ting.android.a.a.h.main_fra_dialog_no_login_earn_guide;
        View view = (View) com.ximalaya.a.c.Hm().a(new am(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.doi = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_guide_banner);
        View viewFindViewById = view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_close);
        awR();
        this.doi.setOnClickListener(new AnonymousClass1());
        viewFindViewById.setOnClickListener(new AnonymousClass2());
        AutoTraceHelper.a(this.doi, "default", "");
        AutoTraceHelper.a(viewFindViewById, "default", "");
        new com.ximalaya.ting.android.xmtrace.g.j().nl(6190).mO("dialogView").bj("currPage", "homePage").bj("dialogTitle", "登录引导").ath();
        return view;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.NoLoginEarnGuideDialogFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("NoLoginEarnGuideDialogFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.NoLoginEarnGuideDialogFragment$1", "android.view.View", "v", "", "void"), 64);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
                    NoLoginEarnGuideDialogFragment.this.doN = true;
                    Bundle bundle = new Bundle();
                    com.ximalaya.ting.android.host.manager.login.b.f(bundle, "登录领取现金红包");
                    com.ximalaya.ting.android.host.manager.a.c.a(NoLoginEarnGuideDialogFragment.this.eY(), 0, bundle);
                }
                new com.ximalaya.ting.android.xmtrace.g.j().nl(6191).mO("dialogClick").bj("currPage", "homePage").bj("dialogTitle", "登录引导").ath();
                NoLoginEarnGuideDialogFragment.this.dismissAllowingStateLoss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new ak(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.earn.dialog.NoLoginEarnGuideDialogFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("NoLoginEarnGuideDialogFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.earn.dialog.NoLoginEarnGuideDialogFragment$2", "android.view.View", "v", "", "void"), 86);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
                NoLoginEarnGuideDialogFragment.this.dismissAllowingStateLoss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new al(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    void awR() {
        com.ximalaya.ting.android.host.model.earn.k kVarWg = com.ximalaya.ting.android.host.manager.l.i.Wg();
        if (kVarWg == null) {
            return;
        }
        com.ximalaya.ting.android.framework.c.h.bZ(eY()).a(this.doi, kVarWg.image, -1, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.lite.main.earn.dialog.NoLoginEarnGuideDialogFragment.3
            @Override // com.ximalaya.ting.android.framework.c.h.a
            public void e(String str, Bitmap bitmap) {
                if (NoLoginEarnGuideDialogFragment.this.doi == null || bitmap == null) {
                    return;
                }
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                com.ximalaya.ting.android.host.c.e.log("未登录弹框==宽度=" + width + "  高度==" + height);
                if (width <= 0 || height <= 0) {
                    return;
                }
                int iD = com.ximalaya.ting.android.framework.g.b.d(NoLoginEarnGuideDialogFragment.this.eY(), 300.0f);
                int i = (height * iD) / width;
                ViewGroup.LayoutParams layoutParams = NoLoginEarnGuideDialogFragment.this.doi.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = iD;
                    layoutParams.height = i;
                    NoLoginEarnGuideDialogFragment.this.doi.setLayoutParams(layoutParams);
                }
                com.ximalaya.ting.android.host.c.e.log("设置==宽度=" + iD + "  高度==" + i);
            }
        });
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
        com.ximalaya.ting.android.host.b.h hVar;
        super.onDismiss(dialogInterface);
        this.bGV = false;
        if (!this.doN && (hVar = this.doO) != null) {
            hVar.MI();
        }
        this.doN = false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment
    public void a(android.support.v4.app.j jVar, String str) {
        if (this.bGV) {
            return;
        }
        this.bGV = true;
        super.a(jVar, str);
    }

    public void b(com.ximalaya.ting.android.host.b.h hVar) {
        this.doO = hVar;
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, android.support.v4.app.DialogFragment
    public void dismiss() {
        super.dismiss();
    }
}
