package com.bytedance.sdk.openadsdk.g;

import com.bytedance.sdk.a.d.k;
import com.bytedance.sdk.openadsdk.utils.aj;
import java.net.HttpURLConnection;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.security.cert.Certificate;

/* JADX INFO: loaded from: classes.dex */
public class c extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SSLSocketFactory f2095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HostnameVerifier f2096b;

    public c(k.b bVar, SSLSocketFactory sSLSocketFactory) {
        super(bVar, sSLSocketFactory);
        this.f2096b = new HostnameVerifier() { // from class: com.bytedance.sdk.openadsdk.g.c.1
            @Override // javax.net.ssl.HostnameVerifier
            public boolean verify(String str, SSLSession sSLSession) {
                try {
                    if ("is.snssdk.com".equalsIgnoreCase(str)) {
                        return aj.a((Certificate[]) sSLSession.getPeerCertificateChain());
                    }
                    return true;
                } catch (Throwable unused) {
                    return true;
                }
            }
        };
        this.f2095a = sSLSocketFactory;
    }

    @Override // com.bytedance.sdk.a.d.k
    protected boolean a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null || httpURLConnection.getURL() == null || !"https".equalsIgnoreCase(httpURLConnection.getURL().getProtocol())) {
            return super.a(httpURLConnection);
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
        httpsURLConnection.setHostnameVerifier(this.f2096b);
        httpsURLConnection.setSSLSocketFactory(this.f2095a);
        return true;
    }
}
