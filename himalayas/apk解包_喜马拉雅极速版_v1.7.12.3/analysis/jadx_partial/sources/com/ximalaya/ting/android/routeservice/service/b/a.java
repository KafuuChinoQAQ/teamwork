package com.ximalaya.ting.android.routeservice.service.b;

import android.content.Context;
import android.webkit.WebView;
import com.ximalaya.ting.android.opensdk.httputil.Config;
import com.ximalaya.ting.android.routeservice.base.IService;
import java.io.IOException;
import java.net.HttpURLConnection;
import okhttp3.x;

/* JADX INFO: loaded from: classes.dex */
public interface a extends IService {

    /* JADX INFO: renamed from: com.ximalaya.ting.android.routeservice.service.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes2.dex */
    public interface InterfaceC0287a {
        void a(boolean z, Config config);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface b {
        void e(HttpURLConnection httpURLConnection);
    }

    Config WF();

    boolean Xd();

    boolean Xe();

    void Xh();

    String Xj();

    boolean Xk();

    HttpURLConnection a(Config config, String str, String str2, b bVar) throws IOException;

    x.a a(Context context, Config config, x.a aVar, boolean z);

    void a(InterfaceC0287a interfaceC0287a);

    void b(InterfaceC0287a interfaceC0287a);

    void c(boolean z, int i);

    void ej(boolean z);

    x hW(String str);

    void k(WebView webView, String str);

    void kv(int i);

    boolean l(String str, boolean z);

    void passCookie(String str);
}
