package com.ximalaya.ting.android.host.fragment.verify;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.loginservice.LoginRequest;
import com.ximalaya.ting.android.loginservice.LoginService;
import com.ximalaya.ting.android.loginservice.LoginUrlConstants;
import com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin;
import com.ximalaya.ting.android.loginservice.base.IRequestData;
import com.ximalaya.ting.android.loginservice.callback.IRequestCallBack;
import com.ximalaya.ting.android.loginservice.model.BitmapCaptcha;
import com.ximalaya.ting.android.loginservice.model.CheckCaptchaModel;
import com.ximalaya.ting.android.opensdk.httputil.m;
import com.ximalaya.ting.android.opensdk.util.j;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class VerifyCodeDialogFragmentNew extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static VerifyCodeDialogFragmentNew bJR;
    private static final Map<Integer, String> bJS;
    private String bJA;
    private ImageView bJC;
    private EditText bJE;
    private BitmapCaptcha bJO;
    private a bJP;
    private String bJQ;
    private View bJw;
    private View bJx;
    private View bJy;
    private View bJz;

    public interface a {
        void Oo();

        void gq(String str);
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("VerifyCodeDialogFragmentNew.java", VerifyCodeDialogFragmentNew.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 293);
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
    }

    public VerifyCodeDialogFragmentNew() {
    }

    public VerifyCodeDialogFragmentNew(String str, BitmapCaptcha bitmapCaptcha, String str2, a aVar) {
        this.bJA = str;
        this.bJQ = str2;
        this.bJO = bitmapCaptcha;
        this.bJP = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Op() {
        EditText editText = this.bJE;
        if (editText != null) {
            editText.setText("");
        }
        ImageView imageView = this.bJC;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        BitmapCaptcha bitmapCaptcha = this.bJO;
        if (bitmapCaptcha == null || TextUtils.isEmpty(bitmapCaptcha.getBackground())) {
            return;
        }
        Oj();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Oq() {
        EditText editText = this.bJE;
        if (editText != null) {
            editText.setText("");
        }
        ImageView imageView = this.bJC;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        HashMap map = new HashMap();
        map.put("captchaInfo", this.bJQ);
        map.put("captchaId", "10086");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.coloros.mcssdk.a.f);
        LoginRequest.getBitmapCaptcha(LoginService.getInstance().getRquestData(), map, new IDataCallBackUseLogin<BitmapCaptcha>() { // from class: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragmentNew.1
            @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(BitmapCaptcha bitmapCaptcha) {
                if (bitmapCaptcha == null || TextUtils.isEmpty(bitmapCaptcha.getBackground())) {
                    return;
                }
                VerifyCodeDialogFragmentNew.this.bJO = bitmapCaptcha;
                VerifyCodeDialogFragmentNew.this.Oj();
            }

            @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
            public void onError(int i, String str) {
                com.ximalaya.ting.android.framework.g.g.fz(str);
            }
        });
    }

    public void Oj() {
        new j<Void, Void, Bitmap>() { // from class: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragmentNew.2
            @Override // android.os.AsyncTask
            protected void onPreExecute() {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public Bitmap doInBackground(Void... voidArr) {
                try {
                    return com.ximalaya.ting.android.framework.c.h.bZ(VerifyCodeDialogFragmentNew.this.eY()).fb(com.ximalaya.ting.android.opensdk.util.c.chooseEnvironmentUrl("https://www.ximalaya.com/xmcaptcha-service") + VerifyCodeDialogFragmentNew.this.bJO.getBackground());
                } catch (m e) {
                    e = e;
                    e.printStackTrace();
                    return null;
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                    return null;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Bitmap bitmap) {
                if (!VerifyCodeDialogFragmentNew.this.isAdded() || VerifyCodeDialogFragmentNew.this.eY() == null || bitmap == null) {
                    return;
                }
                VerifyCodeDialogFragmentNew.this.bJC.setImageBitmap(bitmap);
            }
        }.o(new Void[0]);
    }

    private void Ok() {
        this.bJx = this.bJw.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_change_verification_code);
        this.bJy = this.bJw.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_cancel);
        this.bJz = this.bJw.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_affirm);
        this.bJC = (ImageView) this.bJw.findViewById(com.ximalaya.ting.android.host.a.e.host_iv_verification_code);
        this.bJE = (EditText) this.bJw.findViewById(com.ximalaya.ting.android.host.a.e.host_et_verification_code);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ol() {
        if (this.bJP != null) {
            if (this.bJE.getText().length() == 0) {
                com.ximalaya.ting.android.framework.g.a.c.a(getContext(), "请输入验证码", 0).show();
                return;
            }
            HashMap map = new HashMap();
            map.put("token", this.bJO.getToken());
            map.put("captchaType", this.bJO.getCaptchaType() + "");
            map.put("checkCode", this.bJE.getText().toString());
            LoginRequest.checkCaptcha(LoginService.getInstance().getRquestData(), map, new IDataCallBackUseLogin<CheckCaptchaModel>() { // from class: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragmentNew.3
                @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(CheckCaptchaModel checkCaptchaModel) {
                    if (checkCaptchaModel != null && checkCaptchaModel.getRet() == 0) {
                        VerifyCodeDialogFragmentNew.this.bJP.gq(VerifyCodeDialogFragmentNew.this.bJE.getText().toString());
                        VerifyCodeDialogFragmentNew.this.bJE.setText("");
                        VerifyCodeDialogFragmentNew.this.dismiss();
                    } else {
                        if (VerifyCodeDialogFragmentNew.this.getView() instanceof ViewGroup) {
                            com.ximalaya.ting.android.framework.g.g.b(VerifyCodeDialogFragmentNew.this.getContext(), checkCaptchaModel == null ? "请稍后重试" : checkCaptchaModel.getMsg(), (ViewGroup) VerifyCodeDialogFragmentNew.this.getView());
                        }
                        VerifyCodeDialogFragmentNew.this.Oq();
                    }
                }

                @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
                public void onError(int i, String str) {
                    if (VerifyCodeDialogFragmentNew.this.getView() instanceof ViewGroup) {
                        com.ximalaya.ting.android.framework.g.g.b(VerifyCodeDialogFragmentNew.this.getContext(), str, (ViewGroup) VerifyCodeDialogFragmentNew.this.getView());
                    }
                    VerifyCodeDialogFragmentNew.this.Oq();
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragmentNew$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("VerifyCodeDialogFragmentNew.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragmentNew$4", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.EXCEED_INCR_UPDATE);
        }

        AnonymousClass4() {
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            if (VerifyCodeDialogFragmentNew.this.bJP != null) {
                VerifyCodeDialogFragmentNew.this.bJP.Oo();
            }
            VerifyCodeDialogFragmentNew.this.bJE.setText("");
            VerifyCodeDialogFragmentNew.this.dismiss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void Om() {
        this.bJy.setOnClickListener(new AnonymousClass4());
        this.bJz.setOnClickListener(new AnonymousClass5());
        this.bJx.setOnClickListener(new AnonymousClass6());
        Oj();
        AutoTraceHelper.d(this.bJy, "");
        AutoTraceHelper.d(this.bJz, "");
        AutoTraceHelper.d(this.bJx, "");
        this.bJE.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragmentNew.7
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                InputMethodManager inputMethodManager;
                if (i != 6 || (inputMethodManager = (InputMethodManager) VerifyCodeDialogFragmentNew.this.eY().getSystemService("input_method")) == null) {
                    return false;
                }
                inputMethodManager.hideSoftInputFromWindow(textView.getWindowToken(), 0);
                VerifyCodeDialogFragmentNew.this.Ol();
                return true;
            }
        });
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragmentNew$5, reason: invalid class name */
    class AnonymousClass5 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("VerifyCodeDialogFragmentNew.java", AnonymousClass5.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragmentNew$5", "android.view.View", "v", "", "void"), 236);
        }

        AnonymousClass5() {
        }

        static final void a(AnonymousClass5 anonymousClass5, View view, org.a.a.a aVar) {
            VerifyCodeDialogFragmentNew.this.Ol();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new f(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragmentNew$6, reason: invalid class name */
    class AnonymousClass6 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("VerifyCodeDialogFragmentNew.java", AnonymousClass6.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragmentNew$6", "android.view.View", "v", "", "void"), 244);
        }

        AnonymousClass6() {
        }

        static final void a(AnonymousClass6 anonymousClass6, View view, org.a.a.a aVar) {
            VerifyCodeDialogFragmentNew.this.Op();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new g(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Ok();
        Om();
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.requestFeature(1);
            window.setBackgroundDrawableResource(com.ximalaya.ting.android.host.a.b.host_transparent);
        }
        setCancelable(false);
        return dialogOnCreateDialog;
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        int i = com.ximalaya.ting.android.host.a.f.host_check_code_layout;
        this.bJw = (View) com.ximalaya.a.c.Hm().a(new h(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflater, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        return this.bJw;
    }

    static final View a(VerifyCodeDialogFragmentNew verifyCodeDialogFragmentNew, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    public static synchronized <T> void a(FragmentActivity fragmentActivity, String str, IRequestData iRequestData, String str2, Map<String, String> map, IDataCallBackUseLogin<T> iDataCallBackUseLogin, IRequestCallBack<T> iRequestCallBack, String str3) {
        if (TextUtils.isEmpty(str)) {
            if (iDataCallBackUseLogin != null) {
                iDataCallBackUseLogin.onError(-1, "网络错误");
            }
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("captchaInfo", str);
        map2.put("captchaId", "10086");
        map2.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.coloros.mcssdk.a.f);
        LoginRequest.getBitmapCaptcha(LoginService.getInstance().getRquestData(), map2, new AnonymousClass8(iDataCallBackUseLogin, fragmentActivity, str, map, str2, iRequestData, iRequestCallBack, str3));
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragmentNew$8, reason: invalid class name */
    static class AnonymousClass8 implements IDataCallBackUseLogin<BitmapCaptcha> {
        final /* synthetic */ FragmentActivity bJK;
        final /* synthetic */ IDataCallBackUseLogin bJU;
        final /* synthetic */ String bJV;
        final /* synthetic */ IRequestData val$requestData;
        final /* synthetic */ String val$requestType;
        final /* synthetic */ Map val$specificParams;
        final /* synthetic */ IRequestCallBack val$successCallBack;
        final /* synthetic */ String val$url;

        AnonymousClass8(IDataCallBackUseLogin iDataCallBackUseLogin, FragmentActivity fragmentActivity, String str, Map map, String str2, IRequestData iRequestData, IRequestCallBack iRequestCallBack, String str3) {
            this.bJU = iDataCallBackUseLogin;
            this.bJK = fragmentActivity;
            this.bJV = str;
            this.val$specificParams = map;
            this.val$url = str2;
            this.val$requestData = iRequestData;
            this.val$successCallBack = iRequestCallBack;
            this.val$requestType = str3;
        }

        @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(final BitmapCaptcha bitmapCaptcha) {
            if (bitmapCaptcha == null || TextUtils.isEmpty(bitmapCaptcha.getBackground())) {
                IDataCallBackUseLogin iDataCallBackUseLogin = this.bJU;
                if (iDataCallBackUseLogin != null) {
                    iDataCallBackUseLogin.onError(-1, "网络错误");
                    return;
                }
                return;
            }
            this.bJK.runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragmentNew.8.1
                private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

                static {
                    ajc$preClinit();
                }

                private static void ajc$preClinit() {
                    org.a.b.b.b bVar = new org.a.b.b.b("VerifyCodeDialogFragmentNew.java", AnonymousClass1.class);
                    ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragmentNew", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 378);
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (VerifyCodeDialogFragmentNew.bJR == null) {
                            VerifyCodeDialogFragmentNew unused = VerifyCodeDialogFragmentNew.bJR = new VerifyCodeDialogFragmentNew("from_other", bitmapCaptcha, AnonymousClass8.this.bJV, new a() { // from class: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragmentNew.8.1.1
                                @Override // com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragmentNew.a
                                public void Oo() {
                                    if (VerifyCodeDialogFragmentNew.bJR != null) {
                                        VerifyCodeDialogFragmentNew.bJR.dismissAllowingStateLoss();
                                        VerifyCodeDialogFragmentNew unused2 = VerifyCodeDialogFragmentNew.bJR = null;
                                    }
                                    if (AnonymousClass8.this.bJU != null) {
                                        AnonymousClass8.this.bJU.onError(-2, "取消验证");
                                    }
                                }

                                @Override // com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragmentNew.a
                                public void gq(String str) {
                                    try {
                                        HashMap map = new HashMap();
                                        if (AnonymousClass8.this.val$specificParams != null) {
                                            map.putAll(AnonymousClass8.this.val$specificParams);
                                        }
                                        if (!VerifyCodeDialogFragmentNew.a(AnonymousClass8.this.val$url, (Map<String, String>) AnonymousClass8.this.val$specificParams, AnonymousClass8.this.bJU)) {
                                            LoginRequest.baseRequest(AnonymousClass8.this.val$requestData, AnonymousClass8.this.val$url, map, AnonymousClass8.this.bJU, AnonymousClass8.this.val$successCallBack, AnonymousClass8.this.val$requestType);
                                        }
                                        if (VerifyCodeDialogFragmentNew.bJR != null) {
                                            VerifyCodeDialogFragmentNew.bJR.dismissAllowingStateLoss();
                                            VerifyCodeDialogFragmentNew unused2 = VerifyCodeDialogFragmentNew.bJR = null;
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                }
                            });
                        }
                        VerifyCodeDialogFragmentNew verifyCodeDialogFragmentNew = VerifyCodeDialogFragmentNew.bJR;
                        android.support.v4.app.j supportFragmentManager = AnonymousClass8.this.bJK.getSupportFragmentManager();
                        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, verifyCodeDialogFragmentNew, supportFragmentManager, "verifyCodeDialogFragmentNew");
                        try {
                            verifyCodeDialogFragmentNew.a(supportFragmentManager, "verifyCodeDialogFragmentNew");
                        } finally {
                            PluginAgent.aspectOf().afterDFShow(aVarA);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }

        @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
        public void onError(int i, String str) {
            com.ximalaya.ting.android.framework.g.g.fz(str);
        }
    }

    static {
        ajc$preClinit();
        bJS = new HashMap<Integer, String>() { // from class: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragmentNew.9
            {
                put(1, VerifyCodeDialogFragmentNew.subUrlCore(LoginUrlConstants.getInstanse().loginByPsw()));
                put(2, VerifyCodeDialogFragmentNew.subUrlCore(LoginUrlConstants.getInstanse().quickLogin()));
                put(3, VerifyCodeDialogFragmentNew.subUrlCore(LoginUrlConstants.getInstanse().sendSms()));
                put(4, VerifyCodeDialogFragmentNew.subUrlCore(LoginUrlConstants.getInstanse().verifySms()));
                put(5, VerifyCodeDialogFragmentNew.subUrlCore(LoginUrlConstants.getInstanse().bindPhone()));
                put(6, VerifyCodeDialogFragmentNew.subUrlCore(LoginUrlConstants.getInstanse().loginValidateMobile()));
                put(7, VerifyCodeDialogFragmentNew.subUrlCore(LoginUrlConstants.getInstanse().setPwd()));
                put(8, VerifyCodeDialogFragmentNew.subUrlCore(LoginUrlConstants.getInstanse().updatePwd()));
                put(9, VerifyCodeDialogFragmentNew.subUrlCore(LoginUrlConstants.getInstanse().authenticationLogin()));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String subUrlCore(String str) {
        return str.substring(str.indexOf("/", 7), str.length());
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    public static boolean a(String str, Map<String, String> map, IDataCallBackUseLogin iDataCallBackUseLogin) {
        int i;
        for (Map.Entry<Integer, String> entry : bJS.entrySet()) {
            if (str.contains(entry.getValue())) {
                Integer key = entry.getKey();
                if (key.intValue() == 1) {
                    Activity topActivity = BaseApplication.getTopActivity();
                    if (topActivity instanceof FragmentActivity) {
                        LoginRequest.loginByPsw((FragmentActivity) topActivity, LoginService.getInstance().getRquestData(), map, iDataCallBackUseLogin);
                    }
                } else if (key.intValue() == 2) {
                    LoginRequest.loginQuick(LoginService.getInstance().getRquestData(), map, iDataCallBackUseLogin);
                } else if (key.intValue() == 3) {
                    if (map != null) {
                        String str2 = map.get("biz");
                        if (TextUtils.isEmpty(str2)) {
                            i = 1;
                        } else {
                            try {
                                i = Integer.parseInt(str2);
                            } catch (Exception e) {
                                e.printStackTrace();
                                i = 1;
                            }
                        }
                    } else {
                        i = 1;
                    }
                    Activity topActivity2 = MainApplication.getTopActivity();
                    if (topActivity2 instanceof FragmentActivity) {
                        LoginRequest.sendSms((FragmentActivity) topActivity2, i, LoginService.getInstance().getRquestData(), map, iDataCallBackUseLogin);
                    }
                } else if (key.intValue() == 4) {
                    LoginRequest.verifySms(LoginService.getInstance().getRquestData(), map, iDataCallBackUseLogin);
                } else if (key.intValue() == 5) {
                    LoginRequest.bindPhone(LoginService.getInstance().getRquestData(), map, iDataCallBackUseLogin);
                } else if (key.intValue() == 6) {
                    LoginRequest.loginValidateMobile(LoginService.getInstance().getRquestData(), map, iDataCallBackUseLogin);
                } else if (key.intValue() == 7) {
                    LoginRequest.setPwd(LoginService.getInstance().getRquestData(), map, iDataCallBackUseLogin);
                } else if (key.intValue() == 8) {
                    LoginRequest.updatePwd(LoginService.getInstance().getRquestData(), map, iDataCallBackUseLogin);
                } else {
                    if (key.intValue() != 9) {
                        return false;
                    }
                    LoginRequest.authenticationLogin(LoginService.getInstance().getRquestData(), map, iDataCallBackUseLogin);
                }
                return true;
            }
        }
        return false;
    }
}
