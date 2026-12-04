package com.cmgame.x5fit;

import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.cmcm.cmgame.activity.H5GameActivity;
import com.tencent.smtt.export.external.interfaces.SslError;
import com.tencent.smtt.export.external.interfaces.SslErrorHandler;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.WebViewClient;

/* JADX INFO: loaded from: classes.dex */
public class c extends WebViewClient {
    private H5GameActivity aQi;
    private com.cmcm.cmgame.activity.d aQj = new com.cmcm.cmgame.activity.d();
    private String aQk;

    public c(H5GameActivity h5GameActivity) {
        this.aQi = h5GameActivity;
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Log.d("gamesdk_WebViewClient", "onPageStarted");
        super.onPageStarted(webView, str, bitmap);
        if (this.aQi.xA() == null) {
            return;
        }
        Log.i("gamesdk_WebViewClient", "onPageStarted is be called url is " + str);
        this.aQi.aZ(false);
        this.aQi.xA().setVisibility(4);
        this.aQj.setStartTime(System.currentTimeMillis());
        if (!this.aQi.xJ() || TextUtils.equals(this.aQk, this.aQi.getGameId())) {
            return;
        }
        d.h(this.aQi.xE(), str, this.aQi.xI());
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Log.d("gamesdk_WebViewClient", "onReceivedSslError");
        sslErrorHandler.proceed();
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        d.a(webView, sslError, this.aQi.xE(), this.aQi.xI());
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        if (this.aQi.xA() == null) {
            return;
        }
        String strXC = this.aQi.xC() != null ? this.aQi.xC() : "";
        if (!TextUtils.equals(this.aQk, this.aQi.getGameId())) {
            this.aQj.c(this.aQi.xE(), strXC, "pagefinish", this.aQi.xI());
        }
        this.aQi.ba(true);
        if (!this.aQi.xw()) {
            this.aQi.xv();
        }
        Log.i("gamesdk_WebViewClient", "onPageFinished is be called url is " + str);
        this.aQk = this.aQi.getGameId();
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Log.d("gamesdk_WebViewClient", "onReceivedError");
        if (Build.VERSION.SDK_INT >= 23) {
            Log.i("gamesdk_WebViewClient", "onReceivedError request url: " + webResourceRequest.getUrl().toString() + " code: " + webResourceError.getErrorCode() + " desc: " + ((Object) webResourceError.getDescription()));
        } else if (Build.VERSION.SDK_INT >= 21) {
            Log.i("gamesdk_WebViewClient", "onReceivedError request url: " + webResourceRequest.getUrl().toString());
        }
        if (webView == null || !com.cmcm.cmgame.utils.b.aE(webView.getContext())) {
            this.aQi.aY(true);
            this.aQi.xD().setRefreshText(a.b.cmgame_sdk_net_error_text);
            this.aQi.xD().setRefreshImage(a.C0100a.cmgame_sdk_net_error_icon);
        }
        d.a(webResourceRequest, webResourceError, this.aQi.xE(), this.aQi.xI());
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        d.a(webResourceRequest, webResourceResponse, this.aQi.xE(), this.aQi.xI());
    }
}
