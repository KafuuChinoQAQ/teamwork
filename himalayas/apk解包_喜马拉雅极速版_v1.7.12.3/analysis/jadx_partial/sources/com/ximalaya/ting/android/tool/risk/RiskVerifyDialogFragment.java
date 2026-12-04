package com.ximalaya.ting.android.tool.risk;

import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public class RiskVerifyDialogFragment extends RickVerifyBaseDialogFragment implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private RiskVerifyWebView cYe;
    private ImageView cYf;
    private a cYg;
    private int mHeight;
    private String mUrl;
    private int mWidth;

    public interface a {
        void onFail(int i, String str);

        void onSuccess(String str);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("RiskVerifyDialogFragment.java", RiskVerifyDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 66);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.tool.risk.RiskVerifyDialogFragment", "android.view.View", "v", "", "void"), 159);
    }

    public static RiskVerifyDialogFragment mA(String str) {
        RiskVerifyDialogFragment riskVerifyDialogFragment = new RiskVerifyDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("ricky_verify_load_url", str);
        riskVerifyDialogFragment.setArguments(bundle);
        return riskVerifyDialogFragment;
    }

    public void a(a aVar) {
        this.cYg = aVar;
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mUrl = arguments.getString("ricky_verify_load_url");
        }
    }

    static final View a(RiskVerifyDialogFragment riskVerifyDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = c.C0291c.risk_verify_fragment_dialog;
        View view = (View) com.ximalaya.a.c.Hm().a(new e(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.cYe = (RiskVerifyWebView) view.findViewById(c.b.risk_verify_webview);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.cYe.getLayoutParams();
        layoutParams.width = this.mWidth;
        layoutParams.height = this.mHeight - h.d(eY(), 12.0f);
        layoutParams.addRule(12);
        this.cYe.setLayoutParams(layoutParams);
        this.cYe.setBackgroundColor(0);
        if (this.cYg != null) {
            this.cYe.setWebVerifyCallback(new RiskVerifyWebView.b() { // from class: com.ximalaya.ting.android.tool.risk.RiskVerifyDialogFragment.1
                @Override // com.ximalaya.ting.android.tool.risk.RiskVerifyWebView.b
                public void onSuccess(String str) {
                    if (RiskVerifyDialogFragment.this.cYg != null) {
                        RiskVerifyDialogFragment.this.cYg.onSuccess(str);
                    }
                    RiskVerifyDialogFragment.this.dismiss();
                }

                @Override // com.ximalaya.ting.android.tool.risk.RiskVerifyWebView.b
                public void hi(String str) {
                    if (RiskVerifyDialogFragment.this.cYg != null) {
                        RiskVerifyDialogFragment.this.cYg.onFail(1, str);
                    }
                    RiskVerifyDialogFragment.this.dismiss();
                }
            });
        }
        return view;
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.cYf = (ImageView) view.findViewById(c.b.risk_verify_iv_close);
        this.cYf.setOnClickListener(this);
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        arN();
    }

    private void arN() {
        if (this.cYe == null || TextUtils.isEmpty(this.mUrl)) {
            return;
        }
        d dVarArP = g.arO().arP();
        if (dVarArP != null && dVarArP.cYc != null) {
            this.cYe.setCookies(dVarArP.cYc.getCookie(this.mUrl).replace(".ximalaya.com", ""));
        }
        this.cYe.loadUrl(this.mUrl);
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (dialogOnCreateDialog == null) {
            return null;
        }
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.requestWindowFeature(1);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            int iMin = Math.min(h.cm(getContext()), h.cn(getContext()));
            int iD = h.d(eY(), 20.0f);
            this.mWidth = (iMin - iD) - iD;
            this.mHeight = iMin;
            attributes.width = this.mWidth;
            attributes.height = this.mHeight + h.d(eY(), 12.0f);
            attributes.gravity = 17;
            window.setAttributes(attributes);
            window.setBackgroundDrawableResource(c.a.risk_verify_transparent);
            window.setWindowAnimations(c.d.risk_verify_dialog_push_in_out);
        }
        setCancelable(false);
        return dialogOnCreateDialog;
    }

    static final void a(RiskVerifyDialogFragment riskVerifyDialogFragment, View view, org.a.a.a aVar) {
        if (view.getId() == c.b.risk_verify_iv_close) {
            a aVar2 = riskVerifyDialogFragment.cYg;
            if (aVar2 != null) {
                aVar2.onFail(2, "用户取消");
            }
            riskVerifyDialogFragment.dismiss();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new f(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // com.ximalaya.ting.android.tool.risk.RickVerifyBaseDialogFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RiskVerifyWebView riskVerifyWebView = this.cYe;
        if (riskVerifyWebView != null) {
            riskVerifyWebView.destroy();
        }
    }
}
