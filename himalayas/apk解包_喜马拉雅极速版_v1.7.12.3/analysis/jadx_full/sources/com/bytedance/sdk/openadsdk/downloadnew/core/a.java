package com.bytedance.sdk.openadsdk.downloadnew.core;

import android.app.Activity;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.core.e.k;

/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.downloadnew.core.a$a, reason: collision with other inner class name */
    public interface InterfaceC0068a {
        boolean a(int i, k kVar, String str, String str2, Object obj);
    }

    void a();

    void a(int i, InterfaceC0068a interfaceC0068a);

    void a(Activity activity);

    void a(View view);

    void a(TTAppDownloadListener tTAppDownloadListener);

    void a(TTAppDownloadListener tTAppDownloadListener, boolean z);

    boolean a(boolean z);

    void b();

    boolean b(boolean z);

    void c();

    void d();

    boolean e();

    void f();

    void g();

    void h();

    boolean i();

    boolean j();

    boolean k();
}
