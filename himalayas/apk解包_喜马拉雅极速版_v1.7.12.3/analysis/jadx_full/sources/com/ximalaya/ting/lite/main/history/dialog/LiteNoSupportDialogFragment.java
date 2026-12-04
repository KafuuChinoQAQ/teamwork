package com.ximalaya.ting.lite.main.history.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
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
import com.ximalaya.ting.android.host.manager.j.j;
import com.ximalaya.ting.android.host.util.a.h;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.g;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public class LiteNoSupportDialogFragment extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private LinearLayout dhu;
    private TextView dhv;
    private TextView dpO;
    private int dpR;
    private boolean bGV = false;
    private long dpP = -1;
    private long dpQ = -1;
    private long ddL = -1;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("LiteNoSupportDialogFragment.java", LiteNoSupportDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 62);
    }

    static final View a(LiteNoSupportDialogFragment liteNoSupportDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = com.ximalaya.ting.android.a.a.h.main_dialog_lite_no_support;
        View view = (View) com.ximalaya.a.c.Hm().a(new d(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.dhu = (LinearLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ll_close);
        this.dpO = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_hint_content);
        this.dhv = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_download_full_xmly);
        boolean zEq = h.eq(eY());
        if (zEq) {
            this.dpO.setText("极速版无法播放该节目，可打开喜马拉雅完整版播放哦");
            this.dhv.setText("打开喜马拉雅完整版");
        } else {
            this.dpO.setText("极速版无法播放该节目，可下载喜马拉雅完整版播放哦");
            this.dhv.setText("下载喜马拉雅完整版");
        }
        this.dhv.setOnClickListener(new AnonymousClass1(zEq));
        AutoTraceHelper.a(this.dhv, "default", "");
        view.setOnClickListener(new AnonymousClass2());
        AutoTraceHelper.a(view, "default", "");
        this.dhu.setOnClickListener(new AnonymousClass3());
        AutoTraceHelper.a(this.dhu, "default", "");
        if (this.dpR == 1) {
            new g.j().nl(12741).mO("dialogView").bj(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, String.valueOf(this.ddL)).ath();
        }
        return view;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.history.dialog.LiteNoSupportDialogFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ boolean dpS;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("LiteNoSupportDialogFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.history.dialog.LiteNoSupportDialogFragment$1", "android.view.View", "v", "", "void"), 80);
        }

        AnonymousClass1(boolean z) {
            this.dpS = z;
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (q.KC().cV(view)) {
                LiteNoSupportDialogFragment.this.dismissAllowingStateLoss();
                LiteNoSupportDialogFragment.this.dQ(view);
                if (LiteNoSupportDialogFragment.this.dpR == 1) {
                    new g.j().nl(12742).mO("dialogClick").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, anonymousClass1.dpS ? "打开" : "下载").ath();
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.history.dialog.LiteNoSupportDialogFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("LiteNoSupportDialogFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.history.dialog.LiteNoSupportDialogFragment$2", "android.view.View", "v", "", "void"), 101);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            LiteNoSupportDialogFragment.this.dismissAllowingStateLoss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.history.dialog.LiteNoSupportDialogFragment$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("LiteNoSupportDialogFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.history.dialog.LiteNoSupportDialogFragment$3", "android.view.View", "v", "", "void"), 108);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            LiteNoSupportDialogFragment.this.dismissAllowingStateLoss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dQ(View view) {
        String str;
        if (!h.eq(eY())) {
            j.VG().VH();
            return;
        }
        if (this.ddL > 0) {
            str = "iting://open?msg_type=13&album_id=" + this.ddL;
            com.ximalaya.ting.android.xmutil.d.d("LiteNoSupportDialogFragment", "albumId=" + this.ddL);
        } else if (this.dpP > 0) {
            str = "iting://open?msg_type=11&track_id=" + this.dpP;
            com.ximalaya.ting.android.xmutil.d.d("LiteNoSupportDialogFragment", "trackId=" + this.dpP);
        } else if (this.dpQ > 0) {
            str = "iting://open?msg_type=50&radio_id=" + this.dpQ;
            com.ximalaya.ting.android.xmutil.d.d("LiteNoSupportDialogFragment", "radioId=" + this.dpQ);
        } else {
            str = "iting://open";
            com.ximalaya.ting.android.xmutil.d.d("LiteNoSupportDialogFragment", "无id");
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            com.ximalaya.ting.android.framework.g.g.fz("打开失败");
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
    public void a(android.support.v4.app.j jVar, String str) {
        if (this.bGV) {
            return;
        }
        this.bGV = true;
        super.a(jVar, str);
    }

    public void setRadioId(long j) {
        this.dpQ = j;
    }

    public void setAlbumId(long j) {
        this.ddL = j;
    }

    public void setTrackId(long j) {
        this.dpP = j;
    }

    public void nK(int i) {
        this.dpR = i;
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, android.support.v4.app.DialogFragment
    public void dismiss() {
        super.dismiss();
    }
}
