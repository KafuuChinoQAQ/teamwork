package com.sina.weibo.sdk.auth;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.sina.weibo.sdk.WbSdk;
import com.sina.weibo.sdk.b;
import com.sina.weibo.sdk.b.a;
import com.sina.weibo.sdk.b.e;
import com.sina.weibo.sdk.b.g;
import com.sina.weibo.sdk.b.i;
import com.sina.weibo.sdk.b.j;
import com.sina.weibo.sdk.b.k;
import com.sina.weibo.sdk.net.WeiboParameters;
import com.sina.weibo.sdk.web.WeiboSdkWebActivity;
import com.sina.weibo.sdk.web.d;
import com.xiaomi.account.openauth.XiaomiOAuthConstants;
import com.xiaomi.mipush.sdk.PushMessageHelper;

/* JADX INFO: loaded from: classes.dex */
public class BaseSsoHandler {
    protected static final String OAUTH2_BASE_URL = "https://open.weibo.cn/oauth2/authorize?";
    protected WbAuthListener authListener;
    protected Context mAuthActivity;
    protected final int SSO_TYPE_INVALID = 3;
    protected int ssoRequestCode = -1;
    protected int ssoRequestType = 3;

    protected enum AuthType {
        ALL,
        SsoOnly,
        WebOnly
    }

    protected void couldNotStartWbSsoActivity() {
    }

    protected void fillExtraIntent(Intent intent, int i) {
    }

    public BaseSsoHandler(Activity activity) {
        this.mAuthActivity = activity;
        a.aU(this.mAuthActivity).cD(WbSdk.getAuthInfo().getAppKey());
    }

    public BaseSsoHandler(Context context) {
        this.mAuthActivity = context;
        a.aU(this.mAuthActivity).cD(WbSdk.getAuthInfo().getAppKey());
    }

    public void authorize(WbAuthListener wbAuthListener) {
        authorize(32973, wbAuthListener, AuthType.ALL);
    }

    public void authorizeClientSso(WbAuthListener wbAuthListener) {
        authorize(32973, wbAuthListener, AuthType.SsoOnly);
    }

    public void authorizeWeb(WbAuthListener wbAuthListener) {
        authorize(32973, wbAuthListener, AuthType.WebOnly);
    }

    private void authorize(int i, WbAuthListener wbAuthListener, AuthType authType) {
        resetIntentFillData();
        if (wbAuthListener == null) {
            throw new RuntimeException("please set auth listener");
        }
        this.authListener = wbAuthListener;
        if (authType == AuthType.WebOnly) {
            if (wbAuthListener != null) {
                startWebAuth();
                return;
            }
            return;
        }
        boolean z = authType == AuthType.SsoOnly;
        if (isWbAppInstalled()) {
            startClientAuth(i);
        } else if (z) {
            this.authListener.onFailure(new WbConnectErrorMessage());
        } else {
            startWebAuth();
        }
    }

    protected void startClientAuth(int i) {
        try {
            WbAppInfo wbAppInfoAH = b.aR(this.mAuthActivity).AH();
            Intent intent = new Intent();
            intent.setClassName(wbAppInfoAH.getPackageName(), wbAppInfoAH.getAuthActivityName());
            intent.putExtras(WbSdk.getAuthInfo().getAuthBundle());
            intent.putExtra("_weibo_command_type", 3);
            intent.putExtra("_weibo_transaction", String.valueOf(System.currentTimeMillis()));
            intent.putExtra("aid", k.J(this.mAuthActivity, WbSdk.getAuthInfo().getAppKey()));
            if (i.h(this.mAuthActivity, intent)) {
                fillExtraIntent(intent, i);
                try {
                    ((Activity) this.mAuthActivity).startActivityForResult(intent, this.ssoRequestCode);
                } catch (Exception unused) {
                    if (this.authListener != null) {
                        this.authListener.onFailure(new WbConnectErrorMessage());
                    }
                    couldNotStartWbSsoActivity();
                }
            }
        } catch (Exception unused2) {
        }
    }

    protected void resetIntentFillData() {
        this.ssoRequestCode = 32973;
    }

    protected void startWebAuth() {
        String str;
        AuthInfo authInfo = WbSdk.getAuthInfo();
        WeiboParameters weiboParameters = new WeiboParameters(authInfo.getAppKey());
        weiboParameters.put("client_id", authInfo.getAppKey());
        weiboParameters.put("redirect_uri", authInfo.getRedirectUrl());
        weiboParameters.put(XiaomiOAuthConstants.EXTRA_SCOPE_2, authInfo.getScope());
        weiboParameters.put("response_type", "code");
        weiboParameters.put(com.ximalaya.ting.android.hybridview.e.a.cHK, "0041005000");
        weiboParameters.put("luicode", "10000360");
        Oauth2AccessToken accessToken = AccessTokenKeeper.readAccessToken(this.mAuthActivity);
        if (accessToken != null && !TextUtils.isEmpty(accessToken.getToken())) {
            weiboParameters.put("trans_token", accessToken.getToken());
            weiboParameters.put("trans_access_token", accessToken.getToken());
        }
        weiboParameters.put("lfid", "OP_" + authInfo.getAppKey());
        String strJ = k.J(this.mAuthActivity, authInfo.getAppKey());
        if (!TextUtils.isEmpty(strJ)) {
            weiboParameters.put("aid", strJ);
        }
        weiboParameters.put("packagename", authInfo.getPackageName());
        weiboParameters.put("key_hash", authInfo.getKeyHash());
        String str2 = OAUTH2_BASE_URL + weiboParameters.encodeUrl();
        if (!g.bc(this.mAuthActivity)) {
            j.h(this.mAuthActivity, "Error", "Application requires permission to access the Internet");
            return;
        }
        if (this.authListener != null) {
            d dVarAW = d.AW();
            String strAX = dVarAW.AX();
            dVarAW.a(strAX, this.authListener);
            str = strAX;
        } else {
            str = null;
        }
        com.sina.weibo.sdk.web.b.a aVar = new com.sina.weibo.sdk.web.b.a(authInfo, com.sina.weibo.sdk.web.b.AUTH, str, "微博登录", str2, this.mAuthActivity);
        Intent intent = new Intent(this.mAuthActivity, (Class<?>) WeiboSdkWebActivity.class);
        Bundle bundle = new Bundle();
        aVar.x(bundle);
        intent.putExtras(bundle);
        this.mAuthActivity.startActivity(intent);
    }

    public void authorizeCallBack(int i, int i2, Intent intent) {
        if (32973 == i) {
            if (i2 != -1) {
                if (i2 == 0) {
                    if (intent != null) {
                        this.authListener.cancel();
                        return;
                    } else {
                        this.authListener.cancel();
                        return;
                    }
                }
                return;
            }
            Context context = this.mAuthActivity;
            if (!i.a(context, b.aR(context).AH(), intent)) {
                this.authListener.onFailure(new WbConnectErrorMessage("your install weibo app is counterfeit", "8001"));
                return;
            }
            String strCL = k.cL(intent.getStringExtra("error"));
            String strCL2 = k.cL(intent.getStringExtra(PushMessageHelper.ERROR_TYPE));
            String strCL3 = k.cL(intent.getStringExtra(XiaomiOAuthConstants.EXTRA_ERROR_DESCRIPTION_2));
            e.d("WBAgent", "error: " + strCL + ", error_type: " + strCL2 + ", error_description: " + strCL3);
            if (TextUtils.isEmpty(strCL) && TextUtils.isEmpty(strCL2) && TextUtils.isEmpty(strCL3)) {
                Oauth2AccessToken accessToken = Oauth2AccessToken.parseAccessToken(intent.getExtras());
                if (accessToken == null || !accessToken.isSessionValid()) {
                    return;
                }
                e.d("WBAgent", "Login Success! " + accessToken.toString());
                AccessTokenKeeper.writeAccessToken(this.mAuthActivity, accessToken);
                this.authListener.onSuccess(accessToken);
                return;
            }
            if ("access_denied".equals(strCL) || "OAuthAccessDeniedException".equals(strCL)) {
                e.d("WBAgent", "Login canceled by user.");
                this.authListener.cancel();
                return;
            }
            e.d("WBAgent", "Login failed: " + strCL);
            this.authListener.onFailure(new WbConnectErrorMessage(strCL2, strCL3));
        }
    }

    @Deprecated
    public boolean isWbAppInstalled() {
        return WbSdk.isWbInstall(this.mAuthActivity);
    }
}
