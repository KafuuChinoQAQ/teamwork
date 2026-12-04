package com.ximalaya.ting.lite.main.login;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.ximalaya.ting.android.framework.activity.BaseFragmentActivity;
import com.ximalaya.ting.android.framework.g.r;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.view.VerticalSlideRelativeLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class SmsLoginProxyFragment extends BaseDialogFragment implements VerticalSlideRelativeLayout.a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    DialogInterface.OnKeyListener byO = new DialogInterface.OnKeyListener() { // from class: com.ximalaya.ting.lite.main.login.SmsLoginProxyFragment.2
        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (i == 4 && keyEvent.getAction() == 1 && SmsLoginProxyFragment.this.dvZ != null) {
                return SmsLoginProxyFragment.this.dvZ.jE();
            }
            return false;
        }
    };
    private SmsLoginFragment dvZ;
    private VerticalSlideRelativeLayout dwa;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("SmsLoginProxyFragment.java", SmsLoginProxyFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 43);
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
    }

    static final View a(SmsLoginProxyFragment smsLoginProxyFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = com.ximalaya.ting.android.a.a.h.main_sms_login_proxy_layout;
        View view = (View) com.ximalaya.a.c.Hm().a(new m(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflater, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        if (view == null) {
            dismiss();
            return null;
        }
        this.dwa = (VerticalSlideRelativeLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_sms_login_proxy_slide);
        this.dwa.setSlideListen(this);
        view.findViewById(com.ximalaya.ting.android.a.a.f.main_sms_login_click_view).setOnClickListener(new AnonymousClass1());
        try {
            this.dvZ = new SmsLoginFragment();
            this.dvZ.setArguments(getArguments());
            fa().fK().a(com.ximalaya.ting.android.a.a.f.main_sms_login_proxy_fra, this.dvZ).X(null).commit();
            fa().executePendingTransactions();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return view;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.login.SmsLoginProxyFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("SmsLoginProxyFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.login.SmsLoginProxyFragment$1", "android.view.View", "v", "", "void"), 55);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (SmsLoginProxyFragment.this.dvZ != null) {
                if (SmsLoginProxyFragment.this.dvZ.jE()) {
                    return;
                }
                SmsLoginProxyFragment.this.dismiss();
                return;
            }
            SmsLoginProxyFragment.this.dismiss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new l(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        com.ximalaya.ting.android.host.manager.p.a.k(new a(this));
    }

    static class a implements Runnable {
        WeakReference<SmsLoginProxyFragment> dwc;

        a(SmsLoginProxyFragment smsLoginProxyFragment) {
            this.dwc = new WeakReference<>(smsLoginProxyFragment);
        }

        @Override // java.lang.Runnable
        public void run() {
            Window window;
            WeakReference<SmsLoginProxyFragment> weakReference = this.dwc;
            if (weakReference == null || weakReference.get() == null || !this.dwc.get().IX()) {
                return;
            }
            SmsLoginProxyFragment smsLoginProxyFragment = this.dwc.get();
            if (smsLoginProxyFragment.getDialog() == null || (window = smsLoginProxyFragment.getDialog().getWindow()) == null) {
                return;
            }
            window.setSoftInputMode(3);
        }
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Dialog dialog = getDialog();
        if (dialog == null || dialog.getWindow() == null || dialog.getWindow().getAttributes() == null || !(eY() instanceof BaseFragmentActivity)) {
            return;
        }
        if (configuration.orientation == 2) {
            dialog.getWindow().getAttributes().width = Math.min(r.t(eY()), r.u(eY()));
        } else if (configuration.orientation == 1) {
            dialog.getWindow().getAttributes().width = -1;
        }
        dialog.getWindow().setAttributes(dialog.getWindow().getAttributes());
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (dialogOnCreateDialog == null) {
            return null;
        }
        dialogOnCreateDialog.setOnKeyListener(this.byO);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.requestWindowFeature(1);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.getDecorView().setPadding(0, 0, 0, 0);
            window.setGravity(80);
            window.setBackgroundDrawableResource(com.ximalaya.ting.android.a.a.c.host_transparent);
            if ((eY() instanceof BaseFragmentActivity) && r.cy(eY()) && getResources().getConfiguration().orientation == 2) {
                attributes.width = Math.min(r.t(eY()), r.u(eY()));
            } else {
                attributes.width = -1;
            }
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setWindowAnimations(com.ximalaya.ting.android.a.a.j.host_dialog_push_in_out);
            window.clearFlags(WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT);
            window.setSoftInputMode(21);
        }
        setCancelable(true);
        return dialogOnCreateDialog;
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (getDialog() != null) {
            getDialog().setOnKeyListener(null);
        }
        VerticalSlideRelativeLayout verticalSlideRelativeLayout = this.dwa;
        if (verticalSlideRelativeLayout != null) {
            verticalSlideRelativeLayout.setSlideListen(null);
            this.dwa = null;
        }
        super.onDestroy();
        if (this.bIg != null) {
            this.bIg.onReady();
            this.bIg = null;
        }
        this.dvZ = null;
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        com.ximalaya.ting.android.xmutil.d.log("SmsLoginFragment : onActivityResult " + i + "  " + i2);
        SmsLoginFragment smsLoginFragment = this.dvZ;
        if (smsLoginFragment != null) {
            smsLoginFragment.onActivityResult(i, i2, intent);
        }
    }

    @Override // com.ximalaya.ting.lite.main.view.VerticalSlideRelativeLayout.a
    public void ayb() {
        dismiss();
    }
}
