package com.ximalaya.ting.android.host.fragment.web.nativeweb;

import android.app.Activity;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.WindowManager;
import android.webkit.JsResult;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.tencent.bugly.crashreport.CrashReport;
import com.ximalaya.ting.android.hybridview.HybridView;

/* JADX INFO: loaded from: classes2.dex */
class b extends HybridView.e {
    private NativeHybridFragment bLg;

    b(NativeHybridFragment nativeHybridFragment) {
        this.bLg = nativeHybridFragment;
    }

    @Override // com.ximalaya.ting.android.hybridview.HybridView.e, android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
    }

    @Override // com.ximalaya.ting.android.hybridview.HybridView.e, android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        com.ximalaya.ting.android.hybridview.view.h titleView;
        super.onReceivedTitle(webView, str);
        NativeHybridFragment nativeHybridFragment = this.bLg;
        if (nativeHybridFragment == null || (titleView = nativeHybridFragment.getTitleView()) == null) {
            return;
        }
        titleView.setTitle(str);
    }

    @Override // com.ximalaya.ting.android.hybridview.HybridView.e, android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        NativeHybridFragment nativeHybridFragment = this.bLg;
        if (nativeHybridFragment != null) {
            nativeHybridFragment.a(valueCallback, 1);
        }
        return super.onShowFileChooser(webView, valueCallback, fileChooserParams);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, final JsResult jsResult) {
        Uri uri;
        if (webView != null && webView.getContext() != null && (webView.getContext() instanceof Activity)) {
            if (!((Activity) webView.getContext()).isFinishing()) {
                com.ximalaya.ting.android.framework.view.dialog.a aVarD = new com.ximalaya.ting.android.framework.view.dialog.a(webView.getContext()).a("确定", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.fragment.web.nativeweb.b.1
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                        jsResult.confirm();
                    }
                }).D(str2);
                String host = "";
                if (str != null && (uri = Uri.parse(str)) != null && uri.getHost() != null) {
                    host = uri.getHost();
                }
                aVarD.fM("网址为" + host + "的页面显示");
                aVarD.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.ximalaya.ting.android.host.fragment.web.nativeweb.b.2
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialogInterface) {
                        jsResult.cancel();
                    }
                });
                try {
                    aVarD.Lc();
                    return true;
                } catch (WindowManager.BadTokenException e) {
                    e.printStackTrace();
                    CrashReport.postCatchedException(new Exception("onJsAlert url badToken" + str + " message " + str2 + "context " + webView.getContext().getClass().getCanonicalName()));
                    return true;
                }
            }
            CrashReport.postCatchedException(new Exception("onJsAlert activity isFinishing url " + str + " message " + str2 + "context " + webView.getContext().getClass().getCanonicalName()));
            jsResult.cancel();
            return true;
        }
        jsResult.cancel();
        StringBuilder sb = new StringBuilder();
        if (webView != null) {
            sb.append("view != null");
            if (webView.getContext() != null) {
                sb.append("context " + webView.getContext().getClass().getCanonicalName());
            } else {
                sb.append("context == null");
            }
        } else {
            sb.append("view == null");
        }
        NativeHybridFragment nativeHybridFragment = this.bLg;
        if (nativeHybridFragment != null) {
            if (nativeHybridFragment.eY() != null) {
                sb.append("mFragment getActivity " + this.bLg.eY().getClass().getCanonicalName() + " isFinishing " + this.bLg.eY().isFinishing());
            } else {
                sb.append("mFragment getActivity == null");
            }
        } else {
            sb.append("mFragment == null");
        }
        CrashReport.postCatchedException(new Exception("onJsAlert Error url " + str + " message " + str2 + "context " + sb.toString()));
        return true;
    }
}
