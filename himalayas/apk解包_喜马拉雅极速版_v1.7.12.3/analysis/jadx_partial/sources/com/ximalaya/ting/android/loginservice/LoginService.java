package com.ximalaya.ting.android.loginservice;

import android.app.Activity;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.xiaomi.account.openauth.XiaomiOAuthConstants;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.hybridview.e.a;
import com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin;
import com.ximalaya.ting.android.loginservice.base.ILogin;
import com.ximalaya.ting.android.loginservice.base.ILoginStrategy;
import com.ximalaya.ting.android.loginservice.base.IRequestData;
import com.ximalaya.ting.android.loginservice.base.IThirdLoginStrategyFactory;
import com.ximalaya.ting.android.loginservice.base.LoginFailMsg;
import com.ximalaya.ting.android.loginservice.bindstrategy.AbBindStrategy;
import com.ximalaya.ting.android.loginservice.bindstrategy.AuthorizationInfo;
import com.ximalaya.ting.android.loginservice.bindstrategy.BindFailMsg;
import com.ximalaya.ting.android.loginservice.bindstrategy.IBindCallBack;
import com.ximalaya.ting.android.loginservice.model.BindToken;
import com.ximalaya.ting.android.loginservice.model.VerifySmsResponse;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class LoginService implements ILogin {
    private IRequestData mRequestData;

    @Override // com.ximalaya.ting.android.loginservice.base.ILogin
    public void release() {
    }

    private static class HolderClass {
        private static final LoginService instance = new LoginService();

        private HolderClass() {
        }
    }

    public static LoginService getInstance() {
        return HolderClass.instance;
    }

    @Override // com.ximalaya.ting.android.loginservice.base.ILogin
    public void init(Context context, IRequestData iRequestData) {
        this.mRequestData = iRequestData;
    }

    @Override // com.ximalaya.ting.android.loginservice.base.ILogin
    public void loginWithPswd(FragmentActivity fragmentActivity, String str, String str2, ILogin.LoginCallBack loginCallBack) {
        login(0, null, fragmentActivity, new XmLoginInfo.InputLoginInfo(str, str2), loginCallBack);
    }

    @Override // com.ximalaya.ting.android.loginservice.base.ILogin
    public void loginQuick(FragmentActivity fragmentActivity, String str, String str2, ILogin.LoginCallBack loginCallBack) {
        login(6, null, fragmentActivity, new XmLoginInfo.InputLoginInfo(str, str2), loginCallBack);
    }

    @Override // com.ximalaya.ting.android.loginservice.base.ILogin
    public void loginWithThirdSdk(int i, IThirdLoginStrategyFactory iThirdLoginStrategyFactory, FragmentActivity fragmentActivity, ILogin.LoginCallBack loginCallBack) {
        login(i, iThirdLoginStrategyFactory.getLoginStrategyByType(i), fragmentActivity, null, loginCallBack);
    }

    private void login(final int i, ILoginStrategy iLoginStrategy, FragmentActivity fragmentActivity, final XmLoginInfo.InputLoginInfo inputLoginInfo, ILogin.LoginCallBack loginCallBack) {
        if (loginCallBack != null) {
            loginCallBack.onLoginBegin();
        }
        if (fragmentActivity == null || fragmentActivity.isFinishing()) {
            if (loginCallBack != null) {
                loginCallBack.onLoginFailed(new LoginFailMsg(1, "activity不能为空！"));
                return;
            }
            return;
        }
        final XMLoginCallBack xMLoginCallBack = (XMLoginCallBack) loginCallBack;
        if (i == 0) {
            HashMap map = new HashMap();
            map.put("account", inputLoginInfo.getName());
            map.put("password", LoginHelper.encryPsw(inputLoginInfo.getPass()));
            final XmLoginInfo xmLoginInfo = new XmLoginInfo();
            xmLoginInfo.normalLoginInfo = new XmLoginInfo.NormalLoginInfo((String) map.get("account"), (String) map.get("password"));
            LoginRequest.loginByPsw(fragmentActivity, this.mRequestData, map, new IDataCallBackUseLogin<LoginInfoModelNew>() { // from class: com.ximalaya.ting.android.loginservice.LoginService.1
                @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
                public void onSuccess(LoginInfoModelNew loginInfoModelNew) {
                    XMLoginCallBack xMLoginCallBack2 = xMLoginCallBack;
                    if (xMLoginCallBack2 != null) {
                        xMLoginCallBack2.onXMLoginSuccess(loginInfoModelNew, xmLoginInfo);
                    }
                }

                @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
                public void onError(int i2, String str) {
                    XMLoginCallBack xMLoginCallBack2 = xMLoginCallBack;
                    if (xMLoginCallBack2 != null) {
                        xMLoginCallBack2.onLoginFailed(new LoginFailMsg(i2, str));
                    }
                }
            });
            return;
        }
        if (i != 6) {
            if (iLoginStrategy != null) {
                iLoginStrategy.login(fragmentActivity, inputLoginInfo, new ILoginStrategy.AuthCodeCallBack() { // from class: com.ximalaya.ting.android.loginservice.LoginService.3
                    @Override // com.ximalaya.ting.android.loginservice.base.ILoginStrategy.AuthCodeCallBack
                    public void onFail(LoginFailMsg loginFailMsg) {
                        XMLoginCallBack xMLoginCallBack2 = xMLoginCallBack;
                        if (xMLoginCallBack2 != null) {
                            xMLoginCallBack2.onLoginFailed(loginFailMsg);
                        }
                    }

                    @Override // com.ximalaya.ting.android.loginservice.base.ILoginStrategy.AuthCodeCallBack
                    public void onSuccess(XmLoginInfo xmLoginInfo2) {
                        LoginService.this.onGetLoginInfoSuccess(i, xmLoginInfo2, xMLoginCallBack);
                    }
                });
            }
        } else {
            HashMap map2 = new HashMap();
            map2.put("mobile", inputLoginInfo.getName());
            map2.put("code", inputLoginInfo.getPass());
            final XmLoginInfo xmLoginInfo2 = new XmLoginInfo();
            xmLoginInfo2.normalLoginInfo = new XmLoginInfo.NormalLoginInfo((String) map2.get("mobile"), (String) map2.get("code"));
            LoginRequest.verifySms(this.mRequestData, map2, new IDataCallBackUseLogin<VerifySmsResponse>() { // from class: com.ximalaya.ting.android.loginservice.LoginService.2
                @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
                public void onSuccess(VerifySmsResponse verifySmsResponse) {
                    if (verifySmsResponse != null && verifySmsResponse.getRet() == 0 && !TextUtils.isEmpty(verifySmsResponse.getBizKey())) {
                        HashMap map3 = new HashMap();
                        map3.put("mobile", inputLoginInfo.getName());
                        map3.put("smsKey", verifySmsResponse.getBizKey());
                        LoginRequest.loginQuick(LoginService.this.mRequestData, map3, new IDataCallBackUseLogin<LoginInfoModelNew>() { // from class: com.ximalaya.ting.android.loginservice.LoginService.2.1
                            @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
                            public void onSuccess(LoginInfoModelNew loginInfoModelNew) {
                                if (xMLoginCallBack != null) {
                                    xMLoginCallBack.onXMLoginSuccess(loginInfoModelNew, xmLoginInfo2);
                                }
                            }

                            @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
                            public void onError(int i2, String str) {
                                if (xMLoginCallBack != null) {
                                    xMLoginCallBack.onLoginFailed(new LoginFailMsg(i2, str));
                                }
                            }
                        });
                        return;
                    }
                    XMLoginCallBack xMLoginCallBack2 = xMLoginCallBack;
                    if (xMLoginCallBack2 != null) {
                        if (verifySmsResponse != null) {
                            xMLoginCallBack2.onLoginFailed(new LoginFailMsg(verifySmsResponse.getRet(), TextUtils.isEmpty(verifySmsResponse.getMsg()) ? "服务端错误" : verifySmsResponse.getMsg()));
                        } else {
                            xMLoginCallBack2.onLoginFailed(new LoginFailMsg(-1, "服务端错误"));
                        }
                    }
                }

                @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
                public void onError(int i2, String str) {
                    XMLoginCallBack xMLoginCallBack2 = xMLoginCallBack;
                    if (xMLoginCallBack2 != null) {
                        xMLoginCallBack2.onLoginFailed(new LoginFailMsg(i2, str));
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGetLoginInfoSuccess(int i, final XmLoginInfo xmLoginInfo, final XMLoginCallBack xMLoginCallBack) {
        if (i == 4) {
            HashMap map = new HashMap();
            map.put("thirdpartyId", ConstantsForLogin.getThirdIdByLoginFlag(i) + "");
            map.put("code", xmLoginInfo.authInfo.getBackCode());
            LoginRequest.requestTokenByCode(this.mRequestData, i, map, new IDataCallBackUseLogin<AuthorizationInfo>() { // from class: com.ximalaya.ting.android.loginservice.LoginService.4
                @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
                public void onSuccess(AuthorizationInfo authorizationInfo) {
                    if (authorizationInfo != null && authorizationInfo.getCode() == 0) {
                        LoginService.this.thirdSdkLoginWithAuthInfo(authorizationInfo.getKey(), xmLoginInfo, xMLoginCallBack);
                        return;
                    }
                    XMLoginCallBack xMLoginCallBack2 = xMLoginCallBack;
                    if (xMLoginCallBack2 != null) {
                        if (authorizationInfo == null) {
                            xMLoginCallBack2.onLoginFailed(new LoginFailMsg(-1, "请求异常"));
                        } else {
                            xMLoginCallBack2.onLoginFailed(new LoginFailMsg(authorizationInfo.getCode(), authorizationInfo.getMsg()));
                        }
                    }
                }

                @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
                public void onError(int i2, String str) {
                    XMLoginCallBack xMLoginCallBack2 = xMLoginCallBack;
                    if (xMLoginCallBack2 != null) {
                        xMLoginCallBack2.onLoginFailed(new LoginFailMsg(i2, str));
                    }
                }
            });
            return;
        }
        accessByToken(i, xmLoginInfo, xMLoginCallBack);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void thirdSdkLoginWithAuthInfo(String str, final XmLoginInfo xmLoginInfo, final XMLoginCallBack xMLoginCallBack) {
        HashMap map = new HashMap();
        map.put(a.KEY, str);
        LoginRequest.thirdPartyLogin(this.mRequestData, map, new IDataCallBackUseLogin<LoginInfoModelNew>() { // from class: com.ximalaya.ting.android.loginservice.LoginService.5
            @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
            public void onSuccess(LoginInfoModelNew loginInfoModelNew) {
                XMLoginCallBack xMLoginCallBack2 = xMLoginCallBack;
                if (xMLoginCallBack2 != null) {
                    xMLoginCallBack2.onXMLoginSuccess(loginInfoModelNew, xmLoginInfo);
                }
            }

            @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
            public void onError(int i, String str2) {
                XMLoginCallBack xMLoginCallBack2 = xMLoginCallBack;
                if (xMLoginCallBack2 != null) {
                    xMLoginCallBack2.onLoginFailed(new LoginFailMsg(i, str2));
                }
            }
        });
    }

    private void accessByToken(int i, final XmLoginInfo xmLoginInfo, final XMLoginCallBack xMLoginCallBack) {
        HashMap map = new HashMap();
        map.put("thirdpartyId", ConstantsForLogin.getThirdIdByLoginFlag(i) + "");
        if (xmLoginInfo.authInfo != null) {
            map.put("accessToken", xmLoginInfo.authInfo.getAccess_token());
            if (!TextUtils.isEmpty(xmLoginInfo.authInfo.getRefreshToken())) {
                map.put("refreshToken", xmLoginInfo.authInfo.getRefreshToken());
            }
            if (!TextUtils.isEmpty(xmLoginInfo.authInfo.getExpires_in())) {
                map.put("expireIn", xmLoginInfo.authInfo.getExpires_in());
            }
            if (!TextUtils.isEmpty(xmLoginInfo.authInfo.getOpenid())) {
                map.put("openId", xmLoginInfo.authInfo.getOpenid());
            }
        }
        LoginRequest.accessByToken(this.mRequestData, i, map, new IDataCallBackUseLogin<AuthorizationInfo>() { // from class: com.ximalaya.ting.android.loginservice.LoginService.6
            @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
            public void onSuccess(AuthorizationInfo authorizationInfo) {
                if (authorizationInfo != null && authorizationInfo.getCode() == 0) {
                    LoginService.this.thirdSdkLoginWithAuthInfo(authorizationInfo.getKey(), xmLoginInfo, xMLoginCallBack);
                    return;
                }
                XMLoginCallBack xMLoginCallBack2 = xMLoginCallBack;
                if (xMLoginCallBack2 != null) {
                    if (authorizationInfo == null) {
                        xMLoginCallBack2.onLoginFailed(new LoginFailMsg(-1, "请求异常"));
                    } else {
                        xMLoginCallBack2.onLoginFailed(new LoginFailMsg(authorizationInfo.getCode(), authorizationInfo.getMsg()));
                    }
                }
            }

            @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
            public void onError(int i2, String str) {
                XMLoginCallBack xMLoginCallBack2 = xMLoginCallBack;
                if (xMLoginCallBack2 != null) {
                    xMLoginCallBack2.onLoginFailed(new LoginFailMsg(i2, str));
                }
            }
        });
    }

    @Override // com.ximalaya.ting.android.loginservice.base.ILogin
    public void bindQQ(Activity activity, AbBindStrategy abBindStrategy, IDataCallBackUseLogin<BaseResponse> iDataCallBackUseLogin) {
        bind(activity, 2, abBindStrategy, iDataCallBackUseLogin);
    }

    @Override // com.ximalaya.ting.android.loginservice.base.ILogin
    public void bindWeibo(Activity activity, AbBindStrategy abBindStrategy, IDataCallBackUseLogin<BaseResponse> iDataCallBackUseLogin) {
        bind(activity, 1, abBindStrategy, iDataCallBackUseLogin);
    }

    @Override // com.ximalaya.ting.android.loginservice.base.ILogin
    public void bindWx(Activity activity, AbBindStrategy abBindStrategy, final IDataCallBackUseLogin<BaseResponse> iDataCallBackUseLogin) {
        abBindStrategy.bind(activity, new IBindCallBack() { // from class: com.ximalaya.ting.android.loginservice.LoginService.7
            @Override // com.ximalaya.ting.android.loginservice.bindstrategy.IBindCallBack
            public void onBindInfoCallBack(final Map<String, String> map) {
                LoginRequest.getThirdPartyBindToken(LoginService.getInstance().getRquestData(), 4, new HashMap(), new IDataCallBackUseLogin<BindToken>() { // from class: com.ximalaya.ting.android.loginservice.LoginService.7.1
                    @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
                    public void onSuccess(BindToken bindToken) {
                        if (bindToken != null && bindToken.getRet() == 0 && !TextUtils.isEmpty(bindToken.getNonce())) {
                            HashMap map2 = new HashMap();
                            map2.put(XiaomiOAuthConstants.EXTRA_STATE_2, bindToken.getNonce());
                            map2.putAll(map);
                            LoginRequest.requestTokenByCode(LoginService.getInstance().getRquestData(), 4, map2, LoginService.getAuthorizationInfoCallBack(iDataCallBackUseLogin));
                            return;
                        }
                        if (iDataCallBackUseLogin != null) {
                            if (bindToken != null) {
                                iDataCallBackUseLogin.onError(bindToken.getRet(), bindToken.getMsg());
                            } else {
                                iDataCallBackUseLogin.onError(-2, "网络错误,请重试");
                            }
                        }
                    }

                    @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
                    public void onError(int i, String str) {
                        if (iDataCallBackUseLogin != null) {
                            iDataCallBackUseLogin.onError(i, str);
                        }
                    }
                });
            }

            @Override // com.ximalaya.ting.android.loginservice.bindstrategy.IBindCallBack
            public void onBindError(BindFailMsg bindFailMsg) {
                IDataCallBackUseLogin iDataCallBackUseLogin2 = iDataCallBackUseLogin;
                if (iDataCallBackUseLogin2 != null) {
                    iDataCallBackUseLogin2.onError(bindFailMsg.getCode(), bindFailMsg.getMessage());
                }
            }
        });
    }

    private void bind(final Activity activity, final int i, AbBindStrategy abBindStrategy, final IDataCallBackUseLogin<BaseResponse> iDataCallBackUseLogin) {
        abBindStrategy.bind(activity, new IBindCallBack() { // from class: com.ximalaya.ting.android.loginservice.LoginService.8
            @Override // com.ximalaya.ting.android.loginservice.bindstrategy.IBindCallBack
            public void onBindInfoCallBack(Map<String, String> map) {
                LoginService.bindThirdPartByToken(activity, i, map, iDataCallBackUseLogin);
            }

            @Override // com.ximalaya.ting.android.loginservice.bindstrategy.IBindCallBack
            public void onBindError(BindFailMsg bindFailMsg) {
                IDataCallBackUseLogin iDataCallBackUseLogin2 = iDataCallBackUseLogin;
                if (iDataCallBackUseLogin2 != null) {
                    iDataCallBackUseLogin2.onError(bindFailMsg.getCode(), bindFailMsg.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void bindThirdPartByToken(Activity activity, final int i, final Map<String, String> map, final IDataCallBackUseLogin<BaseResponse> iDataCallBackUseLogin) {
        if (map == null || activity == null || activity.isFinishing()) {
            return;
        }
        LoginRequest.getThirdPartyBindToken(getInstance().getRquestData(), ConstantsForLogin.getThirdIdByLoginFlag(i), null, new IDataCallBackUseLogin<BindToken>() { // from class: com.ximalaya.ting.android.loginservice.LoginService.9
            @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
            public void onSuccess(BindToken bindToken) {
                if (bindToken != null && bindToken.getRet() == 0 && !TextUtils.isEmpty(bindToken.getNonce())) {
                    map.put(XiaomiOAuthConstants.EXTRA_STATE_2, bindToken.getNonce());
                    LoginRequest.accessByToken(LoginService.getInstance().getRquestData(), i, map, LoginService.getAuthorizationInfoCallBack(iDataCallBackUseLogin));
                    return;
                }
                IDataCallBackUseLogin iDataCallBackUseLogin2 = iDataCallBackUseLogin;
                if (iDataCallBackUseLogin2 != null) {
                    if (bindToken != null) {
                        iDataCallBackUseLogin2.onError(bindToken.getRet(), bindToken.getMsg());
                    } else {
                        iDataCallBackUseLogin2.onError(-2, "网络错误,请重试");
                    }
                }
            }

            @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
            public void onError(int i2, String str) {
                IDataCallBackUseLogin iDataCallBackUseLogin2 = iDataCallBackUseLogin;
                if (iDataCallBackUseLogin2 != null) {
                    iDataCallBackUseLogin2.onError(i2, str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IDataCallBackUseLogin<AuthorizationInfo> getAuthorizationInfoCallBack(final IDataCallBackUseLogin<BaseResponse> iDataCallBackUseLogin) {
        return new IDataCallBackUseLogin<AuthorizationInfo>() { // from class: com.ximalaya.ting.android.loginservice.LoginService.10
            @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
            public void onSuccess(AuthorizationInfo authorizationInfo) {
                if (authorizationInfo != null && authorizationInfo.getCode() == 0) {
                    LoginService.bindByKey(authorizationInfo.getKey(), new IDataCallBackUseLogin<BaseResponse>() { // from class: com.ximalaya.ting.android.loginservice.LoginService.10.1
                        @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
                        public void onSuccess(BaseResponse baseResponse) {
                            if (iDataCallBackUseLogin != null) {
                                iDataCallBackUseLogin.onSuccess(baseResponse);
                            }
                        }

                        @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
                        public void onError(int i, String str) {
                            if (iDataCallBackUseLogin != null) {
                                iDataCallBackUseLogin.onError(i, str);
                            }
                        }
                    });
                    return;
                }
                IDataCallBackUseLogin iDataCallBackUseLogin2 = iDataCallBackUseLogin;
                if (iDataCallBackUseLogin2 != null) {
                    if (authorizationInfo != null) {
                        iDataCallBackUseLogin2.onError(authorizationInfo.getCode(), authorizationInfo.getMsg());
                    } else {
                        iDataCallBackUseLogin2.onError(-2, "请求异常");
                    }
                }
            }

            @Override // com.ximalaya.ting.android.loginservice.base.IDataCallBackUseLogin
            public void onError(int i, String str) {
                IDataCallBackUseLogin iDataCallBackUseLogin2 = iDataCallBackUseLogin;
                if (iDataCallBackUseLogin2 != null) {
                    iDataCallBackUseLogin2.onError(i, str);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void bindByKey(String str, IDataCallBackUseLogin<BaseResponse> iDataCallBackUseLogin) {
        HashMap map = new HashMap();
        map.put(a.KEY, str);
        LoginRequest.bind(getInstance().getRquestData(), map, iDataCallBackUseLogin);
    }

    @Override // com.ximalaya.ting.android.loginservice.base.ILogin
    public IRequestData getRquestData() {
        return this.mRequestData;
    }
}
