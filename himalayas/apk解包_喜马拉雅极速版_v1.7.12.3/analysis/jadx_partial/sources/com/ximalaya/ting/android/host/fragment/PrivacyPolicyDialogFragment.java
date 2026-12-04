package com.ximalaya.ting.android.host.fragment;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Process;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class PrivacyPolicyDialogFragment extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private android.support.v4.app.j Ef;
    private a bHK;
    private String bHL;

    public interface a {
        void MX();
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("PrivacyPolicyDialogFragment.java", PrivacyPolicyDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 84);
    }

    public static PrivacyPolicyDialogFragment a(a aVar) {
        PrivacyPolicyDialogFragment privacyPolicyDialogFragment = new PrivacyPolicyDialogFragment();
        privacyPolicyDialogFragment.b(aVar);
        return privacyPolicyDialogFragment;
    }

    private void b(a aVar) {
        this.bHK = aVar;
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment
    public void a(android.support.v4.app.j jVar, String str) {
        this.Ef = jVar;
        this.bHL = str;
        super.a(this.Ef, this.bHL);
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        this.Ef = null;
        com.ximalaya.ting.android.host.manager.a.Sg().b(new com.ximalaya.ting.android.host.manager.a.b("final_dialog_dismiss"));
        super.onDestroyView();
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        setCancelable(false);
        if (getDialog().getWindow() != null) {
            getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
            getDialog().getWindow().setLayout(-2, -2);
        }
        int i = com.ximalaya.ting.android.host.a.f.host_dialog_privacy_policy;
        View view = (View) com.ximalaya.a.c.Hm().a(new r(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        TextView textView = (TextView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_content);
        SpannableString spannableStringNH = NH();
        if (spannableStringNH != null) {
            textView.setText(spannableStringNH);
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        View viewFindViewById = view.findViewById(com.ximalaya.ting.android.host.a.e.host_btn_agree);
        viewFindViewById.setOnClickListener(new AnonymousClass1());
        AutoTraceHelper.d(viewFindViewById, "");
        View viewFindViewById2 = view.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_disagree);
        viewFindViewById2.setOnClickListener(new AnonymousClass2());
        AutoTraceHelper.d(viewFindViewById2, "");
        return view;
    }

    static final View a(PrivacyPolicyDialogFragment privacyPolicyDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.PrivacyPolicyDialogFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PrivacyPolicyDialogFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.PrivacyPolicyDialogFragment$1", "android.view.View", "v", "", "void"), 98);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            PrivacyPolicyDialogFragment.this.dismissAllowingStateLoss();
            com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext()).j("key_privacy_policy_agreed_new_v2", true);
            if (PrivacyPolicyDialogFragment.this.bHK != null) {
                PrivacyPolicyDialogFragment.this.bHK.MX();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new n(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.PrivacyPolicyDialogFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PrivacyPolicyDialogFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.PrivacyPolicyDialogFragment$2", "android.view.View", "v", "", "void"), 115);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            Process.killProcess(Process.myPid());
            System.exit(0);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new o(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private SpannableString NH() {
        String string = Ja().getText(com.ximalaya.ting.android.host.a.h.host_privacy_policy).toString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        SpannableString spannableString = new SpannableString(string);
        Matcher matcher = Pattern.compile("用户服务协议").matcher(string);
        if (matcher.find()) {
            spannableString.setSpan(new AnonymousClass3(eY()), matcher.start() - 1, matcher.end() + 1, 33);
        }
        Matcher matcher2 = Pattern.compile("隐私政策").matcher(string);
        if (matcher2.find()) {
            spannableString.setSpan(new AnonymousClass4(eY()), matcher2.start() - 1, matcher2.end() + 1, 33);
        }
        return spannableString;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.PrivacyPolicyDialogFragment$3, reason: invalid class name */
    class AnonymousClass3 extends b {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PrivacyPolicyDialogFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.PrivacyPolicyDialogFragment$3", "android.view.View", "widget", "", "void"), 137);
        }

        AnonymousClass3(Context context) {
            super(context);
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            PrivacyPolicyDialogFragment.this.gh(com.ximalaya.ting.android.host.manager.login.m.XD());
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            boolean z = this instanceof View.OnClickListener;
            if (z) {
                PluginAgent.aspectOf().onClick(aVarA);
            }
            if (z) {
                com.ximalaya.a.f.Hn().b(new p(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.PrivacyPolicyDialogFragment$4, reason: invalid class name */
    class AnonymousClass4 extends b {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PrivacyPolicyDialogFragment.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.PrivacyPolicyDialogFragment$4", "android.view.View", "widget", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_10);
        }

        AnonymousClass4(Context context) {
            super(context);
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            PrivacyPolicyDialogFragment.this.gh(com.ximalaya.ting.android.host.manager.login.m.XE());
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            boolean z = this instanceof View.OnClickListener;
            if (z) {
                PluginAgent.aspectOf().onClick(aVarA);
            }
            if (z) {
                com.ximalaya.a.f.Hn().b(new q(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gh(String str) {
        if (com.ximalaya.ting.android.host.util.a.l.h(eY(), str)) {
            return;
        }
        com.ximalaya.ting.android.framework.g.g.fz("打开系统浏览器失败，请稍后重试");
    }

    public static abstract class b extends ClickableSpan {
        private Context context;

        public b(Context context) {
            this.context = context;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(android.support.v4.content.a.m(this.context, com.ximalaya.ting.android.host.a.b.host_theme_text_link));
            textPaint.setUnderlineText(false);
        }
    }
}
