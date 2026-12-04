package com.ximalaya.ting.android.host.fragment.other;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public class PrivacyPolicyConfirmDialogFragment extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("PrivacyPolicyConfirmDialogFragment.java", PrivacyPolicyConfirmDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 44);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        setCancelable(false);
        if (getDialog().getWindow() != null) {
            getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        int i = com.ximalaya.ting.android.host.a.f.host_dialog_privacy_policy;
        View view = (View) com.ximalaya.a.c.Hm().a(new o(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        ((TextView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_title)).setText("温馨提示");
        ((TextView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_content)).setText(getResources().getText(com.ximalaya.ting.android.host.a.h.host_privacy_policy_confirm));
        TextView textView = (TextView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_btn_agree);
        ScrollView scrollView = (ScrollView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_scroll_view);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, com.ximalaya.ting.android.framework.g.b.d(BaseApplication.getMyApplicationContext(), 64.0f));
        layoutParams.topMargin = com.ximalaya.ting.android.framework.g.b.d(BaseApplication.getMyApplicationContext(), 24.0f);
        layoutParams.addRule(3, com.ximalaya.ting.android.host.a.e.host_tv_title);
        scrollView.setLayoutParams(layoutParams);
        textView.setText("我知道了");
        textView.setOnClickListener(new AnonymousClass1());
        view.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_disagree).setVisibility(8);
        return view;
    }

    static final View a(PrivacyPolicyConfirmDialogFragment privacyPolicyConfirmDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.other.PrivacyPolicyConfirmDialogFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PrivacyPolicyConfirmDialogFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.other.PrivacyPolicyConfirmDialogFragment$1", "android.view.View", "v", "", "void"), 60);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            PrivacyPolicyConfirmDialogFragment.this.gi("再想想");
            PrivacyPolicyConfirmDialogFragment.this.dismissAllowingStateLoss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new n(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gi(String str) {
        com.ximalaya.ting.android.host.xdcs.a.b bVar = new com.ximalaya.ting.android.host.xdcs.a.b();
        bVar.setSrcPage("隐私保护提示弹窗");
        bVar.setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON);
        bVar.setItemId(str);
        bVar.statIting("lite-event", "appPushClick");
    }
}
