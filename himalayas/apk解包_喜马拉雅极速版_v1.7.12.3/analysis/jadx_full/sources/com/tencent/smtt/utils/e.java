package com.tencent.smtt.utils;

import android.content.Context;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.smtt.sdk.WebView;

/* JADX INFO: loaded from: classes.dex */
class e implements d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ WebView f3842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Context f3843b;
    final /* synthetic */ RelativeLayout c;
    final /* synthetic */ String d;
    final /* synthetic */ TextView e;
    final /* synthetic */ d f;

    e(d dVar, WebView webView, Context context, RelativeLayout relativeLayout, String str, TextView textView) {
        this.f = dVar;
        this.f3842a = webView;
        this.f3843b = context;
        this.c = relativeLayout;
        this.d = str;
        this.e = textView;
    }

    @Override // com.tencent.smtt.utils.d.a
    public void a() {
        this.f3842a.post(new f(this));
    }

    @Override // com.tencent.smtt.utils.d.a
    public void a(int i) {
        this.f3842a.post(new g(this, i));
    }

    @Override // com.tencent.smtt.utils.d.a
    public void a(Throwable th) {
        this.f3842a.post(new h(this));
    }
}
