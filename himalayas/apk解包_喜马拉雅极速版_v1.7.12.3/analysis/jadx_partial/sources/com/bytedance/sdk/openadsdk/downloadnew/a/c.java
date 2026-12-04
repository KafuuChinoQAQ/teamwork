package com.bytedance.sdk.openadsdk.downloadnew.a;

import android.app.Activity;
import android.content.Context;
import android.os.Environment;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class c implements com.bytedance.sdk.openadsdk.downloadnew.core.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<Context> f2041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2042b;
    private String c;
    private AtomicBoolean d = new AtomicBoolean(false);
    private com.ss.android.a.a.b.c e;

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(int i, com.bytedance.sdk.openadsdk.downloadnew.core.a.InterfaceC0068a interfaceC0068a) {
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(Activity activity) {
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(View view) {
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(TTAppDownloadListener tTAppDownloadListener) {
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(TTAppDownloadListener tTAppDownloadListener, boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean a(boolean z) {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean b(boolean z) {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void c() {
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean e() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void h() {
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean i() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean j() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean k() {
        return false;
    }

    public c(Context context, String str, String str2) {
        this.f2041a = new WeakReference<>(context);
        this.f2042b = str;
        this.c = str2;
        this.e = com.bytedance.sdk.openadsdk.downloadnew.a.b.b.a(str, str2).Ck();
        a();
    }

    private Context l() {
        WeakReference<Context> weakReference = this.f2041a;
        return (weakReference == null || weakReference.get() == null) ? n.a() : this.f2041a.get();
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a() {
        n();
    }

    private synchronized void m() {
        if (this.d.get()) {
            this.d.set(false);
            d.d().a(this.f2042b, hashCode());
        }
    }

    private synchronized void n() {
        this.d.get();
        this.d.set(true);
        d.d().a(l(), hashCode(), null, this.e);
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void b() {
        n();
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void d() {
        m();
        WeakReference<Context> weakReference = this.f2041a;
        if (weakReference != null) {
            weakReference.clear();
            this.f2041a = null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void f() {
        TTCustomController tTCustomControllerC = h.b().c();
        if (tTCustomControllerC != null && !tTCustomControllerC.isCanUseWriteExternal()) {
            try {
                String str = d.f2043a;
                String absolutePath = Environment.getDataDirectory().getAbsolutePath();
                if (str != null && !str.startsWith(absolutePath)) {
                    return;
                }
            } catch (Throwable unused) {
            }
        }
        d.d().a(this.f2042b, this.e.b(), 2);
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void g() {
        a(0L);
    }

    public void a(long j) {
        d.d().a(this.f2042b, true);
    }
}
