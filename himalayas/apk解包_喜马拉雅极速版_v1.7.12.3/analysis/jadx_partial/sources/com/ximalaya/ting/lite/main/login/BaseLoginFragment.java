package com.ximalaya.ting.lite.main.login;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.activity.SmsLoginDialogActivity;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragmentNew;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.loginservice.BaseResponse;
import com.ximalaya.ting.android.loginservice.IHandleRequestCode;
import com.ximalaya.ting.android.loginservice.LoginRequest;
import com.ximalaya.ting.android.loginservice.LoginService;
import com.ximalaya.ting.android.loginservice.XMLoginCallBack;
import com.ximalaya.ting.android.loginservice.XmLoginInfo;
import com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin;
import com.ximalaya.ting.android.loginservice.base.IRequestData;
import com.ximalaya.ting.android.loginservice.base.LoginFailMsg;
import com.ximalaya.ting.android.loginservice.callback.IRequestCallBack;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class BaseLoginFragment extends BaseFragment2 {
    private static final String TAG;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private Activity aYD;
    private String countryCode;
    protected String dvh;
    protected Bundle dvi;
    private int dvj;
    private String dvk;
    private com.ximalaya.ting.android.framework.view.dialog.j dvl;
    XMLoginCallBack dvm;
    private IHandleRequestCode dvn;
    private com.ximalaya.ting.android.framework.view.dialog.j dvo;
    private LoginInfoModelNew loginInfoModel;
    private String name;

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("BaseLoginFragment.java", BaseLoginFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.framework.view.dialog.MyProgressDialog", "", "", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_7);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.framework.view.dialog.MyProgressDialog", "", "", "", "void"), 643);
    }

    private void axO() {
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "baseLogin";
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return 0;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nq() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void dc(View view) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
    }

    static {
        ajc$preClinit();
        TAG = BaseLoginFragment.class.getSimpleName();
    }

    public BaseLoginFragment() {
        this.dvh = "86";
        this.dvn = new IHandleRequestCode() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.2
            @Override // com.ximalaya.ting.android.loginservice.IHandleRequestCode
            public void gotoVerficate(LoginInfoModelNew loginInfoModelNew) {
            }

            @Override // com.ximalaya.ting.android.loginservice.IHandleRequestCode
            public void noBindPhone(LoginInfoModelNew loginInfoModelNew) {
            }

            @Override // com.ximalaya.ting.android.loginservice.IHandleRequestCode
            public void noSetPswd() {
            }

            @Override // com.ximalaya.ting.android.loginservice.IHandleRequestCode
            public void accountFroze(String str) {
                com.ximalaya.ting.android.framework.view.dialog.a aVarCX = new com.ximalaya.ting.android.framework.view.dialog.a(BaseLoginFragment.this.eY()).cX(false);
                if (TextUtils.isEmpty(str)) {
                    str = "很抱歉，您的账号存在违规操作，已被冻结，请联系客服解封";
                }
                aVarCX.D(str).jA(17).fO("知道了").a("去解封", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.2.1
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                        com.ximalaya.ting.android.host.manager.m.a.WA();
                    }
                }).Ld();
            }

            @Override // com.ximalaya.ting.android.loginservice.IHandleRequestCode
            public void imageVerificationCode(IRequestData iRequestData, JSONObject jSONObject, String str, Map<String, String> map, IDataCallBackUseLogin iDataCallBackUseLogin, IRequestCallBack iRequestCallBack, String str2) {
                if (BaseLoginFragment.this.aYD instanceof FragmentActivity) {
                    VerifyCodeDialogFragmentNew.a((FragmentActivity) BaseLoginFragment.this.aYD, jSONObject.optString("captchaInfo"), iRequestData, str, map, iDataCallBackUseLogin, iRequestCallBack, str2);
                }
            }

            @Override // com.ximalaya.ting.android.loginservice.IHandleRequestCode
            public void alreadyBinded(final LoginInfoModelNew loginInfoModelNew, final IRequestData iRequestData, String str, final Map<String, String> map, final IDataCallBackUseLogin iDataCallBackUseLogin, IRequestCallBack iRequestCallBack, String str2) {
                String msg = "该手机已绑定,是否换绑";
                if (loginInfoModelNew != null && !TextUtils.isEmpty(loginInfoModelNew.getMsg())) {
                    msg = loginInfoModelNew.getMsg();
                }
                com.ximalaya.ting.android.framework.view.dialog.a aVarA = new com.ximalaya.ting.android.framework.view.dialog.a(BaseLoginFragment.this.axP()).D(msg).c("否", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.2.3
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                    }
                }).a("是", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.2.2
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                        map.put("forceBind", "true");
                        LoginInfoModelNew loginInfoModelNew2 = loginInfoModelNew;
                        if (loginInfoModelNew2 != null) {
                            map.put("bizKey", loginInfoModelNew2.getBizKey());
                            map.put("smsKey", loginInfoModelNew.getSmsKey());
                        }
                        LoginRequest.bindPhone(iRequestData, map, iDataCallBackUseLogin);
                    }
                });
                aVarA.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.2.4
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialogInterface) {
                        BaseLoginFragment.this.axN();
                    }
                });
                aVarA.Ld();
            }

            @Override // com.ximalaya.ting.android.loginservice.IHandleRequestCode
            public void resetPsw(LoginInfoModelNew loginInfoModelNew) {
                String msg = "账户存在风险，请修改密码";
                if (loginInfoModelNew != null && !TextUtils.isEmpty(loginInfoModelNew.getMsg())) {
                    msg = loginInfoModelNew.getMsg();
                }
                com.ximalaya.ting.android.framework.view.dialog.a aVarA = new com.ximalaya.ting.android.framework.view.dialog.a(BaseLoginFragment.this.axP()).D(msg).c("取消", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.2.6
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                    }
                }).a("去修改", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.2.5
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setData(Uri.parse("iting://open?msg_type=94&bundle=account&pageName=forgetPassword"));
                        intent.addFlags(268435456);
                        BaseLoginFragment.this.startActivity(intent);
                    }
                });
                aVarA.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.2.7
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialogInterface) {
                        BaseLoginFragment.this.axN();
                    }
                });
                aVarA.Ld();
            }
        };
    }

    @SuppressLint({"ValidFragment"})
    public BaseLoginFragment(boolean z, SlideView.a aVar) {
        super(z, aVar);
        this.dvh = "86";
        this.dvn = new IHandleRequestCode() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.2
            @Override // com.ximalaya.ting.android.loginservice.IHandleRequestCode
            public void gotoVerficate(LoginInfoModelNew loginInfoModelNew) {
            }

            @Override // com.ximalaya.ting.android.loginservice.IHandleRequestCode
            public void noBindPhone(LoginInfoModelNew loginInfoModelNew) {
            }

            @Override // com.ximalaya.ting.android.loginservice.IHandleRequestCode
            public void noSetPswd() {
            }

            @Override // com.ximalaya.ting.android.loginservice.IHandleRequestCode
            public void accountFroze(String str) {
                com.ximalaya.ting.android.framework.view.dialog.a aVarCX = new com.ximalaya.ting.android.framework.view.dialog.a(BaseLoginFragment.this.eY()).cX(false);
                if (TextUtils.isEmpty(str)) {
                    str = "很抱歉，您的账号存在违规操作，已被冻结，请联系客服解封";
                }
                aVarCX.D(str).jA(17).fO("知道了").a("去解封", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.2.1
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                        com.ximalaya.ting.android.host.manager.m.a.WA();
                    }
                }).Ld();
            }

            @Override // com.ximalaya.ting.android.loginservice.IHandleRequestCode
            public void imageVerificationCode(IRequestData iRequestData, JSONObject jSONObject, String str, Map<String, String> map, IDataCallBackUseLogin iDataCallBackUseLogin, IRequestCallBack iRequestCallBack, String str2) {
                if (BaseLoginFragment.this.aYD instanceof FragmentActivity) {
                    VerifyCodeDialogFragmentNew.a((FragmentActivity) BaseLoginFragment.this.aYD, jSONObject.optString("captchaInfo"), iRequestData, str, map, iDataCallBackUseLogin, iRequestCallBack, str2);
                }
            }

            @Override // com.ximalaya.ting.android.loginservice.IHandleRequestCode
            public void alreadyBinded(final LoginInfoModelNew loginInfoModelNew, final IRequestData iRequestData, String str, final Map map, final IDataCallBackUseLogin iDataCallBackUseLogin, IRequestCallBack iRequestCallBack, String str2) {
                String msg = "该手机已绑定,是否换绑";
                if (loginInfoModelNew != null && !TextUtils.isEmpty(loginInfoModelNew.getMsg())) {
                    msg = loginInfoModelNew.getMsg();
                }
                com.ximalaya.ting.android.framework.view.dialog.a aVarA = new com.ximalaya.ting.android.framework.view.dialog.a(BaseLoginFragment.this.axP()).D(msg).c("否", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.2.3
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                    }
                }).a("是", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.2.2
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                        map.put("forceBind", "true");
                        LoginInfoModelNew loginInfoModelNew2 = loginInfoModelNew;
                        if (loginInfoModelNew2 != null) {
                            map.put("bizKey", loginInfoModelNew2.getBizKey());
                            map.put("smsKey", loginInfoModelNew.getSmsKey());
                        }
                        LoginRequest.bindPhone(iRequestData, map, iDataCallBackUseLogin);
                    }
                });
                aVarA.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.2.4
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialogInterface) {
                        BaseLoginFragment.this.axN();
                    }
                });
                aVarA.Ld();
            }

            @Override // com.ximalaya.ting.android.loginservice.IHandleRequestCode
            public void resetPsw(LoginInfoModelNew loginInfoModelNew) {
                String msg = "账户存在风险，请修改密码";
                if (loginInfoModelNew != null && !TextUtils.isEmpty(loginInfoModelNew.getMsg())) {
                    msg = loginInfoModelNew.getMsg();
                }
                com.ximalaya.ting.android.framework.view.dialog.a aVarA = new com.ximalaya.ting.android.framework.view.dialog.a(BaseLoginFragment.this.axP()).D(msg).c("取消", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.2.6
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                    }
                }).a("去修改", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.2.5
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setData(Uri.parse("iting://open?msg_type=94&bundle=account&pageName=forgetPassword"));
                        intent.addFlags(268435456);
                        BaseLoginFragment.this.startActivity(intent);
                    }
                });
                aVarA.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.2.7
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialogInterface) {
                        BaseLoginFragment.this.axN();
                    }
                });
                aVarA.Ld();
            }
        };
    }

    @Nullable
    private LoginService axL() {
        return LoginService.getInstance();
    }

    private void axM() {
        this.dvm = new XMLoginCallBack() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.1
            @Override // com.ximalaya.ting.android.loginservice.XMLoginCallBack, com.ximalaya.ting.android.loginservice.base.ILogin.LoginCallBack
            public void onLoginSuccess(XmLoginInfo xmLoginInfo) {
            }

            @Override // com.ximalaya.ting.android.loginservice.XMLoginCallBack
            public void onXMLoginSuccess(LoginInfoModelNew loginInfoModelNew, XmLoginInfo xmLoginInfo) {
                BaseLoginFragment.this.axN();
                BaseLoginFragment.this.e(loginInfoModelNew);
            }

            @Override // com.ximalaya.ting.android.loginservice.base.ILogin.LoginCallBack
            public void onLoginBegin() {
                BaseLoginFragment baseLoginFragment = BaseLoginFragment.this;
                baseLoginFragment.Y(baseLoginFragment.axP());
            }

            @Override // com.ximalaya.ting.android.loginservice.base.ILogin.LoginCallBack
            public void onLoginFailed(LoginFailMsg loginFailMsg) {
                BaseLoginFragment.this.axN();
                BaseLoginFragment.this.a(loginFailMsg);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        com.ximalaya.ting.android.framework.view.dialog.j jVar = this.dvl;
        if (jVar == null) {
            this.dvl = new com.ximalaya.ting.android.framework.view.dialog.j(activity);
        } else {
            jVar.cancel();
        }
        this.dvl.setTitle("登录");
        this.dvl.setMessage("正在登录...");
        com.ximalaya.ting.android.framework.view.dialog.j jVar2 = this.dvl;
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, jVar2);
        try {
            jVar2.show();
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void axN() {
        com.ximalaya.ting.android.framework.view.dialog.j jVar = this.dvl;
        if (jVar != null) {
            jVar.dismiss();
            this.dvl = null;
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    private static String bo(String str, String str2) {
        if (TextUtils.equals("86", str)) {
            return str2;
        }
        return str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2;
    }

    protected void bp(String str, String str2) {
        v(str, str2, "");
    }

    protected void v(String str, String str2, String str3) {
        this.dvi = getArguments();
        this.dvj = 6;
        this.name = str;
        this.dvk = str2;
        this.countryCode = str3;
        com.ximalaya.ting.android.opensdk.util.m.fr(axP()).j("login_from_xmly", false);
        com.ximalaya.ting.android.opensdk.util.m.fr(axP().getApplicationContext()).av("account", str);
        if (!TextUtils.isEmpty(str3)) {
            com.ximalaya.ting.android.opensdk.util.m.fr(axP().getApplicationContext()).av("countryCode", str3);
            str = bo(str3, str);
        }
        if (axL() != null) {
            axL().loginQuick(eY(), str, str2, this.dvm);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(LoginInfoModelNew loginInfoModelNew) {
        a(loginInfoModelNew, false);
    }

    protected void a(LoginInfoModelNew loginInfoModelNew, boolean z) {
        axO();
        b(loginInfoModelNew, z);
        if (loginInfoModelNew == null) {
            return;
        }
        String str = this.mActivity instanceof SmsLoginDialogActivity ? "引导用户登录半屏" : "引导用户登录全屏";
        new com.ximalaya.ting.android.host.xdcs.a.b().setItem(com.ximalaya.ting.android.host.xdcs.a.b.USER).setItemId(loginInfoModelNew.getUid()).setThirdParty(loginInfoModelNew.getLoginType()).setThirdPartyId(this.dvj + "").setSrcPage(str).statIting("lite-event", "login");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(LoginFailMsg loginFailMsg) {
        axO();
        LoginInfoModelNew loginInfoModelNew = new LoginInfoModelNew();
        loginInfoModelNew.setRet(loginFailMsg.getErrorCode());
        loginInfoModelNew.setMsg("" + loginFailMsg.getErrorMsg());
        b(loginInfoModelNew, true);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.aYD = activity;
        if (this.dvm == null) {
            axM();
        }
        LoginRequest.setHandleRequestCode(new WeakReference(this.dvn));
    }

    public Activity axP() {
        return this.aYD;
    }

    private void b(LoginInfoModelNew loginInfoModelNew, boolean z) {
        this.loginInfoModel = loginInfoModelNew;
        if (axP() == null || axP().isFinishing()) {
            return;
        }
        if (loginInfoModelNew != null) {
            if (loginInfoModelNew.getRet() == 0) {
                if (axL() != null) {
                    com.ximalaya.ting.android.opensdk.util.m.fr(axP().getApplicationContext()).m("preloginway", this.dvj);
                }
                com.ximalaya.ting.android.host.util.a.l.aab();
                com.ximalaya.ting.android.host.manager.a.c.SH().d(loginInfoModelNew);
                if (loginInfoModelNew.isFirst()) {
                    new com.ximalaya.ting.android.host.util.database.a(axP().getApplicationContext()).o(new Void[0]);
                }
                com.ximalaya.ting.android.host.manager.a.b bVarDc = com.ximalaya.ting.android.host.manager.a.b.dc(axP().getApplicationContext());
                if (bVarDc != null) {
                    bVarDc.SD();
                    bVarDc.SE();
                }
                new Intent(axP(), (Class<?>) MainActivity.class).putExtra(com.ximalaya.ting.android.host.xdcs.a.b.IS_LOGIN, true);
                com.ximalaya.ting.android.opensdk.util.m.fr(axP()).av("account", this.name);
                if (z) {
                    fA("登录成功");
                }
                if (this.mActivity != null) {
                    this.mActivity.finish();
                    return;
                }
                return;
            }
            if (20000 == loginInfoModelNew.getRet()) {
                com.ximalaya.ting.android.xmutil.d.e("login", loginInfoModelNew.getMsg());
                new com.ximalaya.ting.android.framework.view.dialog.a(eY()).cX(false).D(TextUtils.isEmpty(loginInfoModelNew.getMsg()) ? "很抱歉，您的账号存在违规操作，已被冻结，请联系客服解封" : loginInfoModelNew.getMsg()).jA(17).fO("知道了").a("去解封", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.3
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                        com.ximalaya.ting.android.host.manager.m.a.WA();
                    }
                }).Ld();
                return;
            }
            com.ximalaya.ting.android.xmutil.d.e("login", loginInfoModelNew.getMsg());
            if (getClass() == LoginFragment.class && this.dvj == 0 && !TextUtils.isEmpty(this.countryCode)) {
                return;
            }
            fz(TextUtils.isEmpty(loginInfoModelNew.getMsg()) ? "请稍后再试……" : loginInfoModelNew.getMsg());
            return;
        }
        fz("网络超时，请稍候再试！");
    }

    protected void fz(String str) {
        if (eY() instanceof SmsLoginDialogActivity) {
            try {
                com.ximalaya.ting.android.framework.g.a.c.a(eY(), str, 0).show();
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        com.ximalaya.ting.android.framework.g.g.fz(str);
    }

    protected void fA(String str) {
        try {
            com.ximalaya.ting.android.framework.g.b.h.z(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void a(String str, String str2, SoftReference<? extends BaseLoginFragment> softReference, com.ximalaya.ting.android.framework.a.a aVar) {
        BaseLoginFragment baseLoginFragment = softReference.get();
        if (baseLoginFragment == null) {
            return;
        }
        this.dvj = 6;
        com.ximalaya.ting.android.opensdk.util.m.fr(axP().getApplicationContext()).av("account", str);
        this.name = str;
        if (!TextUtils.isEmpty(str2)) {
            com.ximalaya.ting.android.opensdk.util.m.fr(axP().getApplicationContext()).av("countryCode", str2);
        }
        com.ximalaya.ting.android.framework.view.dialog.j jVar = baseLoginFragment.dvo;
        if (jVar == null) {
            baseLoginFragment.dvo = new com.ximalaya.ting.android.framework.view.dialog.j(baseLoginFragment.eY());
        } else {
            jVar.cancel();
        }
        baseLoginFragment.dvo.setMessage("请稍候");
        com.ximalaya.ting.android.framework.view.dialog.j jVar2 = baseLoginFragment.dvo;
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, jVar2);
        try {
            jVar2.show();
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            a(str, str2, aVar, baseLoginFragment);
        } catch (Throwable th) {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            throw th;
        }
    }

    private void a(String str, String str2, final com.ximalaya.ting.android.framework.a.a aVar, final BaseLoginFragment baseLoginFragment) {
        HashMap map = new HashMap();
        map.put("mobile", bo(str2, str));
        map.put("sendType", "1");
        LoginRequest.sendSms(eY(), 1, LoginService.getInstance().getRquestData(), map, new IDataCallBackUseLogin<BaseResponse>() { // from class: com.ximalaya.ting.lite.main.login.BaseLoginFragment.4
            @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
            public void onSuccess(BaseResponse baseResponse) {
                com.ximalaya.ting.android.framework.a.a aVar2;
                if (baseLoginFragment.dvo != null) {
                    baseLoginFragment.dvo.cancel();
                }
                if (!baseLoginFragment.IX() || baseResponse == null || (aVar2 = aVar) == null) {
                    return;
                }
                aVar2.onReady();
            }

            @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
            public void onError(int i, String str3) {
                if (baseLoginFragment.dvo != null) {
                    baseLoginFragment.dvo.cancel();
                }
                if (baseLoginFragment.IX()) {
                    com.ximalaya.ting.android.framework.g.g.fz(str3);
                }
            }
        });
    }
}
