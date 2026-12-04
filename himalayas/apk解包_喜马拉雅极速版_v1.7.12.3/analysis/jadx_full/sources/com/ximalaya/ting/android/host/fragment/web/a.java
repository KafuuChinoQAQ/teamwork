package com.ximalaya.ting.android.host.fragment.web;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.ximalaya.ting.android.host.b.n;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.other.web.js.JSInterface;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;

/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.web.a$a, reason: collision with other inner class name */
    public interface InterfaceC0208a {
        boolean IX();

        void NV();

        JSInterface Os();

        boolean Ot();

        n Ou();

        String Ov();

        com.ximalaya.ting.android.host.manager.share.d Ow();

        void Ox();

        BaseFragment2 Oy();

        void a(View.OnClickListener onClickListener);

        void a(com.ximalaya.ting.android.host.manager.share.d dVar);

        void dy(boolean z);

        void finish();

        Activity getActivity();

        Advertis getAdvertis();

        Context getContext();

        String getSourceId();

        String getUrl();

        WebView getWebView();

        void gs(String str);

        void gt(String str);

        boolean isAdded();

        void jV(int i);

        void setAdvertis(Advertis advertis);

        void setSourceId(String str);

        void startActivity(Intent intent);
    }

    public interface b {
        ValueCallback Oz();

        void c(ValueCallback valueCallback);

        Activity getActivity();

        boolean isAdded();

        void p(Uri uri);

        void q(Uri uri);
    }

    public interface c extends d {
        void eO(String str);

        FragmentActivity eY();

        Bundle getArguments();

        boolean isAdded();

        boolean isExternalUrl();

        void startActivity(Intent intent);
    }

    public interface d {
        void Y(String str, String str2);

        void g(String str, Bitmap bitmap);

        void gu(String str);

        void onReceivedError(WebView webView, int i, String str, String str2);

        void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError);
    }

    public interface e {
        boolean IX();

        Activity getActivity();

        WebView getWebView();
    }
}
