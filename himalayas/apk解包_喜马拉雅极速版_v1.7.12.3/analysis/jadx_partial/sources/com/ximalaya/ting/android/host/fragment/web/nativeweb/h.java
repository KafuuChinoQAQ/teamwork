package com.ximalaya.ting.android.host.fragment.web.nativeweb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.tencent.bugly.crashreport.CrashReport;
import com.ximalaya.ting.android.host.hybrid.providerSdk.jsinterface.JsSdkInterface;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.ad.k;

/* JADX INFO: loaded from: classes2.dex */
class h implements com.ximalaya.ting.android.host.fragment.web.a.c {
    private NativeHybridFragment bLg;

    private void OW() {
    }

    public void dA(boolean z) {
    }

    public void dz(boolean z) {
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.d
    public void onReceivedError(WebView webView, int i, String str, String str2) {
    }

    h(NativeHybridFragment nativeHybridFragment) {
        this.bLg = nativeHybridFragment;
    }

    public Context getContext() {
        return this.bLg.getContext();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.c
    public boolean isAdded() {
        return this.bLg.isAdded();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.c
    public void eO(String str) {
        this.bLg.eO(str);
    }

    private void gG(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean zContains = this.bLg.bLB == null || this.bLg.bLB.Pm();
        if (str.contains("ximalaya.com")) {
            zContains = false;
        }
        if (str.contains("_ext=")) {
            zContains = str.contains("_ext=1");
        }
        if (this.bLg.getWebView() == null) {
            return;
        }
        if (this.bLg.Pt() != null) {
            this.bLg.getWebView().addJavascriptInterface(new JsSdkInterface(this.bLg.Pt()), "xmJsBridge");
        }
        if (!zContains) {
            this.bLg.getWebView().addJavascriptInterface(this.bLg.Os(), "jscall");
        } else {
            this.bLg.getWebView().removeJavascriptInterface("jscall");
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.c
    public FragmentActivity eY() {
        return this.bLg.eY();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.c
    public Bundle getArguments() {
        return this.bLg.getArguments();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.c
    public void startActivity(Intent intent) {
        this.bLg.startActivity(intent);
    }

    public WebView getWebView() {
        return this.bLg.getWebView();
    }

    public String getUrl() {
        return this.bLg.getUrl();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.c
    public boolean isExternalUrl() {
        NativeHybridFragment nativeHybridFragment = this.bLg;
        if (nativeHybridFragment == null || nativeHybridFragment.bLB == null) {
            return true;
        }
        return this.bLg.bLB.Pm();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.d
    public void g(String str, Bitmap bitmap) {
        Uri uri = Uri.parse(str);
        if (uri == null || !(str.startsWith("file://") || "component.xm".equals(uri.getHost()))) {
            CrashReport.putUserData(this.bLg.getContext(), "onPageStarted", str);
            if (this.bLg.isAdded()) {
                if (str != null && str.startsWith("iting://")) {
                    this.bLg.eO(str);
                }
                if (str != null) {
                    if (str.contains("pv.p10155.cn/Success_Status.aspx")) {
                        CommonRequestM.statCollectRegisterFlow(k.URLTYPE_SUBPRODUCT);
                    } else if (str.contains("pv.p10155.cn/TryOrderSuccess.aspx")) {
                        CommonRequestM.statCollectRegisterFlow(k.URLTYPE_TRYSUBPRODUCT);
                    }
                }
            }
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.d
    public void gu(String str) {
        com.ximalaya.ting.android.host.c.e.log("weburl拦截=" + str);
        Uri uri = Uri.parse(str);
        if (uri == null || !(str.startsWith("file://") || "component.xm".equals(uri.getHost()))) {
            CrashReport.putUserData(this.bLg.getContext(), "shouldOverrideUrlLoading", str);
            gG(str);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.d
    public void Y(String str, String str2) {
        Uri uri = Uri.parse(str2);
        if (uri == null || !(str2.startsWith("file://") || "component.xm".equals(uri.getHost()))) {
            CrashReport.putUserData(getContext(), "onPageFinished", str2);
            OW();
            if (str2.startsWith("iting://")) {
                this.bLg.eO(str2);
            }
            com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
            if (aVarAkW != null) {
                aVarAkW.k(getWebView(), str2);
            }
            com.ximalaya.ting.android.hybridview.view.h titleView = this.bLg.getTitleView();
            if (titleView != null) {
                titleView.setTitle(str);
            }
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.d
    @SuppressLint({"NewApi"})
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Uri url = webResourceRequest == null ? null : webResourceRequest.getUrl();
        if (url == null || !(url.getScheme().equalsIgnoreCase("file://") || "component.xm".equals(url.getHost()))) {
            if (!TextUtils.isEmpty(getUrl()) && getUrl().contains("iting://")) {
                dA(true);
            } else if (webResourceRequest == null || (webResourceRequest.isForMainFrame() && !webResourceRequest.hasGesture())) {
                dz(true);
            }
        }
    }
}
