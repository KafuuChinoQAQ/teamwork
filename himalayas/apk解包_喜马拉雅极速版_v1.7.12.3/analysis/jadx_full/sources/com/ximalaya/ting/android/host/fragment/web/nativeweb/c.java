package com.ximalaya.ting.android.host.fragment.web.nativeweb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.webkit.WebView;
import com.ximalaya.ting.android.host.b.n;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.other.web.js.JSInterface;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;

/* JADX INFO: loaded from: classes2.dex */
class c implements com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a {
    private NativeHybridFragment bLg;
    private String bLj;
    private Advertis bLk;
    private n bLl;
    private String sourceId;

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public void dy(boolean z) {
    }

    c(NativeHybridFragment nativeHybridFragment) {
        this.bLg = null;
        this.bLg = nativeHybridFragment;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public Context getContext() {
        return this.bLg.getContext();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public Activity getActivity() {
        return this.bLg.eY();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public JSInterface Os() {
        return this.bLg.Os();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public WebView getWebView() {
        return this.bLg.getWebView();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public String getUrl() {
        return this.bLg.getUrl();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public void startActivity(Intent intent) {
        this.bLg.startActivity(intent);
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public boolean isAdded() {
        return this.bLg.isAdded();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public void finish() {
        this.bLg.close();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public boolean Ot() {
        return this.bLg.bLB.bLZ;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public n Ou() {
        if (this.bLg.bLF != null && this.bLg.bLF.bLl != null) {
            this.bLl = this.bLg.bLF.bLl;
        }
        return this.bLl;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public void gs(String str) {
        NativeHybridFragment nativeHybridFragment = this.bLg;
        if (nativeHybridFragment == null || nativeHybridFragment.OZ() == null) {
            return;
        }
        this.bLg.h("recordpaper", str);
        this.bLg.finish();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public void jV(int i) {
        NativeHybridFragment nativeHybridFragment = this.bLg;
        if (nativeHybridFragment != null) {
            nativeHybridFragment.OY().jV(i);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public boolean IX() {
        return this.bLg.IX();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public String Ov() {
        return this.bLj;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public void gt(String str) {
        this.bLj = str;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public com.ximalaya.ting.android.host.manager.share.d Ow() {
        return this.bLg.bLz;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public void a(com.ximalaya.ting.android.host.manager.share.d dVar) {
        this.bLg.bLz = dVar;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public Advertis getAdvertis() {
        return this.bLk;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public void setAdvertis(Advertis advertis) {
        this.bLk = advertis;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public void Ox() {
        this.bLk = null;
        if (this.bLg.bLz != null) {
            this.bLg.bLz.a(null, 4, null);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public String getSourceId() {
        return this.sourceId;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public void setSourceId(String str) {
        this.sourceId = str;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public BaseFragment2 Oy() {
        return this.bLg;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public void NV() {
        this.bLg.NV();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a
    public void a(View.OnClickListener onClickListener) {
        this.bLg.a(onClickListener);
    }
}
