package com.sina.weibo.sdk.web.a;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.sina.weibo.sdk.b.l;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;

/* JADX INFO: loaded from: classes.dex */
public class d extends b {
    private Activity aYD;
    private boolean aYE;

    public d(Activity activity, com.sina.weibo.sdk.web.c cVar, com.sina.weibo.sdk.web.b.b bVar) {
        super(cVar, bVar);
        this.aYE = false;
        this.aYD = activity;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        if (this.aYC != null) {
            this.aYC.b(webView, str, bitmap);
        }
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
        if (!str.startsWith("sinaweibo://browser/close")) {
            return false;
        }
        Bundle bundleCM = l.cM(str);
        if (this.aYB.Bi() != null && !TextUtils.isEmpty(this.aYB.Bi().AR())) {
            String strAR = this.aYB.Bi().AR();
            com.sina.weibo.sdk.web.d dVarAW = com.sina.weibo.sdk.web.d.AW();
            if (dVarAW.cO(strAR) != null && !bundleCM.isEmpty()) {
                dVarAW.cP(strAR);
            }
        }
        String string = bundleCM.getString("code");
        String string2 = bundleCM.getString("msg");
        if (TextUtils.isEmpty(string)) {
            m(this.aYD);
        } else if (!com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(string)) {
            e(this.aYD, string2);
        } else {
            n(this.aYD);
        }
        if (this.aYC == null) {
            return true;
        }
        this.aYC.AV();
        return true;
    }

    private void a(Activity activity, int i, String str) {
        Bundle extras = activity.getIntent().getExtras();
        if (extras == null || this.aYE) {
            return;
        }
        Intent intent = new Intent("com.sina.weibo.sdk.action.ACTION_SDK_REQ_ACTIVITY");
        String string = extras.getString("packageName");
        intent.setFlags(WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT);
        intent.setPackage(string);
        intent.putExtras(extras);
        intent.putExtra("_weibo_appPackage", activity.getPackageName());
        intent.putExtra("_weibo_resp_errcode", i);
        intent.putExtra("_weibo_resp_errstr", str);
        try {
            activity.startActivityForResult(intent, 765);
        } catch (ActivityNotFoundException unused) {
        }
        this.aYE = true;
    }

    public void m(Activity activity) {
        a(activity, 1, "send cancel!!!");
    }

    public void n(Activity activity) {
        a(activity, 0, "send ok!!!");
    }

    public void e(Activity activity, String str) {
        a(activity, 2, str);
    }

    @Override // com.sina.weibo.sdk.web.a.b
    public void d(Activity activity, String str) {
        super.d(activity, str);
        e(activity, str);
    }

    @Override // com.sina.weibo.sdk.web.a.b
    public void Be() {
        super.Be();
        m(this.aYD);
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
