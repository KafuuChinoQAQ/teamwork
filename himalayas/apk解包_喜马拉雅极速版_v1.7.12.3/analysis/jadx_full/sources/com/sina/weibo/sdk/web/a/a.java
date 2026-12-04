package com.sina.weibo.sdk.web.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.sina.weibo.sdk.auth.AccessTokenKeeper;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.sina.weibo.sdk.auth.WbAuthListener;
import com.sina.weibo.sdk.auth.WbConnectErrorMessage;
import com.sina.weibo.sdk.b.k;
import com.xiaomi.account.openauth.XiaomiOAuthConstants;

/* JADX INFO: loaded from: classes.dex */
public class a extends b {
    private boolean aYA;
    private Context context;

    public a(com.sina.weibo.sdk.web.c cVar, Context context, com.sina.weibo.sdk.web.b.b bVar) {
        super(cVar, bVar);
        this.aYA = false;
        this.context = context;
    }

    @Override // com.sina.weibo.sdk.web.a.b, android.webkit.WebViewClient
    @TargetApi(24)
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return cR(webResourceRequest.getUrl().toString());
    }

    @Override // com.sina.weibo.sdk.web.a.b, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (this.aYC != null) {
            this.aYC.b(webView, str);
        }
        return cR(str);
    }

    private boolean cR(String str) {
        if (str.startsWith("sms:")) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.putExtra("address", str.replace("sms:", ""));
                intent.setType("vnd.android-dir/mms-sms");
                this.context.startActivity(intent);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
        if (!str.startsWith("sinaweibo://browser/close")) {
            return false;
        }
        if (this.aYB.Bi() != null && !TextUtils.isEmpty(this.aYB.Bi().AR())) {
            String strAR = this.aYB.Bi().AR();
            com.sina.weibo.sdk.web.d dVarAW = com.sina.weibo.sdk.web.d.AW();
            if (dVarAW.cO(strAR) != null) {
                dVarAW.cO(strAR).cancel();
            }
            dVarAW.cP(strAR);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (this.aYC != null) {
            this.aYC.b(webView, str, bitmap);
        }
        if (str.startsWith(this.aYB.Bi().getAuthInfo().getRedirectUrl()) && !this.aYA) {
            this.aYA = true;
            cS(str);
            webView.stopLoading();
            if (this.aYC != null) {
                this.aYC.AV();
                return;
            }
            return;
        }
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (this.aYC != null) {
            this.aYC.c(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (this.aYC != null) {
            this.aYC.b(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        if (this.aYC != null) {
            this.aYC.b(webView, i, str, str2);
        }
    }

    private void cS(String str) {
        WbAuthListener wbAuthListenerCO;
        Bundle url = k.parseUrl(str);
        String string = url.getString("error");
        String string2 = url.getString("error_code");
        String string3 = url.getString(XiaomiOAuthConstants.EXTRA_ERROR_DESCRIPTION_2);
        if (this.aYB.Bi() == null || TextUtils.isEmpty(this.aYB.Bi().AR())) {
            wbAuthListenerCO = null;
        } else {
            String strAR = this.aYB.Bi().AR();
            com.sina.weibo.sdk.web.d dVarAW = com.sina.weibo.sdk.web.d.AW();
            wbAuthListenerCO = dVarAW.cO(strAR);
            dVarAW.cP(strAR);
        }
        if (string != null || string2 != null) {
            if (wbAuthListenerCO != null) {
                wbAuthListenerCO.onFailure(new WbConnectErrorMessage(string2, string3));
            }
        } else if (wbAuthListenerCO != null) {
            Oauth2AccessToken accessToken = Oauth2AccessToken.parseAccessToken(url);
            AccessTokenKeeper.writeAccessToken(this.context, accessToken);
            wbAuthListenerCO.onSuccess(accessToken);
        }
    }

    @Override // com.sina.weibo.sdk.web.a.b
    public void Be() {
        super.Be();
        if (this.aYB.Bi() == null || TextUtils.isEmpty(this.aYB.Bi().AR())) {
            return;
        }
        String strAR = this.aYB.Bi().AR();
        com.sina.weibo.sdk.web.d dVarAW = com.sina.weibo.sdk.web.d.AW();
        if (dVarAW.cO(strAR) != null) {
            dVarAW.cO(strAR).cancel();
        }
        dVarAW.cP(strAR);
    }

    @Override // com.sina.weibo.sdk.web.a.b
    public boolean Bf() {
        Be();
        if (this.aYC == null) {
            return true;
        }
        this.aYC.AV();
        return true;
    }
}
