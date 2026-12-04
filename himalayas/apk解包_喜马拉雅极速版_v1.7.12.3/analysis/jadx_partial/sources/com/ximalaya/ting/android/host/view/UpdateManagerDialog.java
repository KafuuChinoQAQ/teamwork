package com.ximalaya.ting.android.host.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class UpdateManagerDialog extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private a csJ;
    private String mVersion = "";
    private boolean csG = false;
    private boolean csH = false;
    private boolean csI = true;

    public interface a {
        void YB();
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("UpdateManagerDialog.java", UpdateManagerDialog.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 51);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        getDialog().setCanceledOnTouchOutside(false);
        int i = com.ximalaya.ting.android.host.a.f.view_custom_update_dialog;
        return (View) com.ximalaya.a.c.Hm().a(new p(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
    }

    static final View a(UpdateManagerDialog updateManagerDialog, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ImageView imageView = (ImageView) findViewById(com.ximalaya.ting.android.host.a.e.host_dialog_update_cancel_iv);
        TextView textView = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_update_msg_tv);
        TextView textView2 = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_update_confirm_tv);
        TextView textView3 = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_update_package_size);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("update_dialog_content");
            if (!TextUtils.isEmpty(string)) {
                textView.setText(Html.fromHtml(string));
            }
            String string2 = arguments.getString("update_dialog_version");
            if (string2 != null) {
                this.mVersion = string2;
            }
            int i = arguments.getInt("update_dialog_package_size");
            if (i > 0) {
                textView3.setText(String.format(Locale.getDefault(), "安装包仅%.2fM", Float.valueOf((i / 1024.0f) / 1024.0f)));
            }
            this.csG = arguments.getBoolean("is_auto_update", false);
            this.csH = arguments.getBoolean("is_force_update", false);
        }
        if (this.csH) {
            imageView.setVisibility(8);
            getDialog().setCancelable(false);
        } else {
            imageView.setVisibility(0);
            imageView.setOnClickListener(new AnonymousClass1());
        }
        textView2.setOnClickListener(new AnonymousClass2());
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.view.UpdateManagerDialog$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("UpdateManagerDialog.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.view.UpdateManagerDialog$1", "android.view.View", "v", "", "void"), 100);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            UpdateManagerDialog.this.csI = true;
            UpdateManagerDialog.this.dismiss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new n(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.view.UpdateManagerDialog$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("UpdateManagerDialog.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.view.UpdateManagerDialog$2", "android.view.View", "v", "", "void"), 110);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            new com.ximalaya.ting.android.xmtrace.g.j().nl(6031).mO("dialogClick").bj("currPage", UpdateManagerDialog.this.agF()).bj("dialogTitle", com.ximalaya.ting.lite.main.model.album.h.ALBUM_INFO_TYPE_UPDATE).bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, com.ximalaya.ting.lite.main.model.album.h.ALBUM_INFO_TYPE_UPDATE).ath();
            com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext()).av("key_update_dialog_shown_version", UpdateManagerDialog.this.mVersion);
            UpdateManagerDialog.this.csI = false;
            UpdateManagerDialog.this.csJ.YB();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new o(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        if (this.csI) {
            new com.ximalaya.ting.android.xmtrace.g.j().nl(6031).mO("dialogClick").bj("currPage", agF()).bj("dialogTitle", com.ximalaya.ting.lite.main.model.album.h.ALBUM_INFO_TYPE_UPDATE).bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "close").ath();
            com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext()).j(com.ximalaya.ting.android.host.a.a.gb(this.mVersion), System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String agF() {
        return this.csG ? "listeningToBook" : "setting";
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        if (getDialog().getWindow() != null) {
            getDialog().getWindow().setLayout(-1, -2);
            getDialog().getWindow().setBackgroundDrawableResource(com.ximalaya.ting.android.host.a.b.host_transparent);
        }
        new com.ximalaya.ting.android.xmtrace.g.j().nl(6030).mO("dialogView").bj("currPage", agF()).bj("dialogTitle", com.ximalaya.ting.lite.main.model.album.h.ALBUM_INFO_TYPE_UPDATE).ath();
    }

    public void a(a aVar) {
        this.csJ = aVar;
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.ximalaya.ting.android.host.manager.a.Sg().b(new com.ximalaya.ting.android.host.manager.a.b("final_dialog_dismiss"));
    }
}
