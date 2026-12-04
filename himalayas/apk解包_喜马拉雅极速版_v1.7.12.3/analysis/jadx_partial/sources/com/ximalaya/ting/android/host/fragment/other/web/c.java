package com.ximalaya.ting.android.host.fragment.other.web;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.host.activity.web.WebActivity;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.opensdk.util.m;
import java.nio.charset.Charset;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class c extends WebViewClient {
    private static final String DEFAULT_CHARSET = Charset.defaultCharset().name();
    private NativeHybridFragment bIA;
    private com.ximalaya.ting.android.host.fragment.web.a.c bID;
    private WebViewClient bIE;
    private d bIF;
    private boolean bIG;

    public void onDestroy() {
    }

    private c() {
    }

    public c(NativeHybridFragment nativeHybridFragment, com.ximalaya.ting.android.host.fragment.web.a.c cVar, WebViewClient webViewClient) {
        this.bIA = nativeHybridFragment;
        this.bID = cVar;
        this.bIE = webViewClient;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.bID.g(str, bitmap);
        this.bIG = false;
        if (this.bID.isAdded()) {
            WebViewClient webViewClient = this.bIE;
            if (webViewClient != null) {
                webViewClient.onPageStarted(webView, str, bitmap);
            }
            if (this.bIA.Pl() != null) {
                this.bIA.Pl().i(webView, str);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        WebViewClient webViewClient = this.bIE;
        if (webViewClient != null && webViewClient.shouldOverrideUrlLoading(webView, str)) {
            return true;
        }
        this.bID.gu(str);
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith(com.tencent.smtt.sdk.WebView.SCHEME_TEL) || str.startsWith(com.tencent.smtt.sdk.WebView.SCHEME_MAILTO) || str.startsWith("sms:")) {
                gn(str);
                return true;
            }
            if (str.startsWith("iting://")) {
                Uri uri = Uri.parse(str);
                if (uri.getScheme().startsWith("file://") || "component.xm".equals(uri.getHost())) {
                    return false;
                }
                if (str.contains("msg_type=21")) {
                    com.ximalaya.ting.android.host.manager.a.c.bWQ = webView.getUrl();
                }
                this.bID.eO(str);
                return true;
            }
            if (str.startsWith("http:") || str.startsWith("https")) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            if (str.contains("koudaitong.com") || str.contains("youzan.com") || str.contains("kdt.im")) {
                com.ximalaya.ting.android.host.fragment.web.a.c cVar = this.bID;
                if (cVar != null && cVar.eY() != null) {
                    Intent intent = new Intent(this.bID.eY(), (Class<?>) WebActivity.class);
                    Bundle arguments = this.bID.getArguments();
                    if (arguments == null) {
                        arguments = new Bundle();
                    }
                    arguments.putString("extra_url", str);
                    intent.putExtras(arguments);
                    this.bID.eY().startActivity(intent);
                    return true;
                }
            } else {
                if (str.startsWith("file://") || str.contains("component.xm")) {
                    return false;
                }
                com.ximalaya.ting.android.host.fragment.web.a.c cVar2 = this.bID;
                if (cVar2 != null && !cVar2.isExternalUrl()) {
                    gn(str);
                    return true;
                }
                com.ximalaya.ting.android.host.fragment.web.a.c cVar3 = this.bID;
                if (cVar3 != null && cVar3.isExternalUrl()) {
                    return true;
                }
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    private void gn(String str) {
        ComponentName componentNameResolveActivity;
        if (this.bID != null) {
            try {
                try {
                    final Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(str));
                    final FragmentActivity fragmentActivityEY = this.bID.eY();
                    if (fragmentActivityEY == null || (componentNameResolveActivity = intent.resolveActivity(fragmentActivityEY.getPackageManager())) == null) {
                        return;
                    }
                    final String strAk = ak(fragmentActivityEY, componentNameResolveActivity.getPackageName());
                    if (aj(fragmentActivityEY, strAk)) {
                        String str2 = "是否跳出喜马拉雅?";
                        if (!TextUtils.isEmpty(strAk)) {
                            str2 = "\"喜马拉雅\"将要打开\"" + strAk + "\"";
                        }
                        new com.ximalaya.ting.android.framework.view.dialog.a(fragmentActivityEY).D(str2).a("打开", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.fragment.other.web.c.1
                            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                            public void Li() {
                                try {
                                    c.this.bID.startActivity(intent);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                HashMap<String, String> mapLC = m.fr(fragmentActivityEY).lC("open_other_app");
                                if (mapLC == null) {
                                    mapLC = new HashMap<>();
                                }
                                mapLC.put(strAk, System.currentTimeMillis() + "");
                                m.fr(fragmentActivityEY).o("open_other_app", mapLC);
                            }
                        }).Ld();
                        return;
                    }
                    try {
                        this.bID.startActivity(intent);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (ActivityNotFoundException e2) {
                    e2.printStackTrace();
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    private static boolean aj(Context context, String str) {
        long j;
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        HashMap<String, String> mapLC = m.fr(context).lC("open_other_app");
        if (mapLC == null) {
            mapLC = new HashMap<>();
        }
        String str2 = mapLC.get(str);
        if (TextUtils.isEmpty(str2)) {
            return true;
        }
        try {
            j = Long.parseLong(str2);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            j = 0;
        }
        return j <= 0;
    }

    private static String ak(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        try {
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, TbsListener.ErrorCode.DOWNLOAD_INTERRUPT)).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        NativeHybridFragment nativeHybridFragment;
        super.onPageFinished(webView, str);
        com.ximalaya.ting.android.xmutil.d.d("WebClient", "onPageFinished");
        if (!this.bIG && (nativeHybridFragment = this.bIA) != null && nativeHybridFragment.Pk() != null) {
            this.bIA.Pk().Ig();
        }
        this.bID.Y(webView.getTitle(), str);
        WebViewClient webViewClient = this.bIE;
        if (webViewClient != null) {
            webViewClient.onPageFinished(webView, str);
        }
        if (this.bIA.Pl() == null || this.bIG) {
            return;
        }
        this.bIA.Pl().j(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        this.bIG = true;
        NativeHybridFragment nativeHybridFragment = this.bIA;
        if (nativeHybridFragment != null && nativeHybridFragment.Pk() != null) {
            this.bIA.Pk().Ih();
        }
        WebViewClient webViewClient = this.bIE;
        if (webViewClient != null) {
            webViewClient.onReceivedError(webView, i, str, str2);
        }
        com.ximalaya.ting.android.host.fragment.web.a.c cVar = this.bID;
        if (cVar != null) {
            cVar.onReceivedError(webView, i, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    @SuppressLint({"NewApi"})
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        com.ximalaya.ting.android.host.fragment.web.a.c cVar = this.bID;
        if (cVar != null) {
            cVar.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        WebViewClient webViewClient = this.bIE;
        WebResourceResponse webResourceResponseShouldInterceptRequest = webViewClient != null ? webViewClient.shouldInterceptRequest(webView, webResourceRequest) : null;
        String lowerCase = webResourceRequest.getMethod().toLowerCase();
        Uri url = webResourceRequest.getUrl();
        if (webResourceResponseShouldInterceptRequest != null || !"get".equals(lowerCase) || url == null || TextUtils.isEmpty(url.getScheme()) || !url.getScheme().startsWith("http") || url.getScheme().startsWith("https")) {
            return webResourceResponseShouldInterceptRequest;
        }
        NativeHybridFragment nativeHybridFragment = this.bIA;
        if (!(nativeHybridFragment != null ? nativeHybridFragment.Pf() : false)) {
            return webResourceResponseShouldInterceptRequest;
        }
        if (this.bIF == null) {
            this.bIF = new d();
        }
        return this.bIF.shouldInterceptRequest(webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebViewClient webViewClient = this.bIE;
        WebResourceResponse webResourceResponseShouldInterceptRequest = webViewClient != null ? webViewClient.shouldInterceptRequest(webView, str) : null;
        return webResourceResponseShouldInterceptRequest != null ? webResourceResponseShouldInterceptRequest : super.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        sslErrorHandler.cancel();
    }
}
