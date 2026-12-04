package com.ximalaya.ting.android.host.fragment.web.nativeweb;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes2.dex */
public class a extends h {
    private FuliNativeHybridFragment bLf;

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.h
    public /* bridge */ /* synthetic */ void dA(boolean z) {
        super.dA(z);
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.h
    public /* bridge */ /* synthetic */ void dz(boolean z) {
        super.dz(z);
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.h, com.ximalaya.ting.android.host.fragment.web.a.c
    public /* bridge */ /* synthetic */ void eO(String str) {
        super.eO(str);
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.h, com.ximalaya.ting.android.host.fragment.web.a.c
    public /* bridge */ /* synthetic */ FragmentActivity eY() {
        return super.eY();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.h, com.ximalaya.ting.android.host.fragment.web.a.c
    public /* bridge */ /* synthetic */ Bundle getArguments() {
        return super.getArguments();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.h
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.h
    public /* bridge */ /* synthetic */ String getUrl() {
        return super.getUrl();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.h
    public /* bridge */ /* synthetic */ WebView getWebView() {
        return super.getWebView();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.h, com.ximalaya.ting.android.host.fragment.web.a.d
    public /* bridge */ /* synthetic */ void gu(String str) {
        super.gu(str);
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.h, com.ximalaya.ting.android.host.fragment.web.a.c
    public /* bridge */ /* synthetic */ boolean isAdded() {
        return super.isAdded();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.h, com.ximalaya.ting.android.host.fragment.web.a.c
    public /* bridge */ /* synthetic */ boolean isExternalUrl() {
        return super.isExternalUrl();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.h, com.ximalaya.ting.android.host.fragment.web.a.c
    public /* bridge */ /* synthetic */ void startActivity(Intent intent) {
        super.startActivity(intent);
    }

    public a(FuliNativeHybridFragment fuliNativeHybridFragment) {
        super(fuliNativeHybridFragment);
        this.bLf = fuliNativeHybridFragment;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.h, com.ximalaya.ting.android.host.fragment.web.a.d
    public void g(String str, Bitmap bitmap) {
        super.g(str, bitmap);
        FuliNativeHybridFragment fuliNativeHybridFragment = this.bLf;
        if (fuliNativeHybridFragment != null) {
            fuliNativeHybridFragment.gE(str);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.h, com.ximalaya.ting.android.host.fragment.web.a.d
    public void Y(String str, String str2) {
        super.Y(str, str2);
        FuliNativeHybridFragment fuliNativeHybridFragment = this.bLf;
        if (fuliNativeHybridFragment != null) {
            fuliNativeHybridFragment.gD(str2);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.h, com.ximalaya.ting.android.host.fragment.web.a.d
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        FuliNativeHybridFragment fuliNativeHybridFragment = this.bLf;
        if (fuliNativeHybridFragment != null) {
            fuliNativeHybridFragment.OP();
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.h, com.ximalaya.ting.android.host.fragment.web.a.d
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        FuliNativeHybridFragment fuliNativeHybridFragment = this.bLf;
        if (fuliNativeHybridFragment != null) {
            fuliNativeHybridFragment.OP();
        }
    }
}
