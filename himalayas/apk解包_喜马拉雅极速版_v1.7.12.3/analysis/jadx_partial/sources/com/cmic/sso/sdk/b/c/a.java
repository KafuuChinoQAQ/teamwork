package com.cmic.sso.sdk.b.c;

import android.os.Bundle;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static String d = "";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private X509Certificate f2732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SSLContext f2733b;
    private Bundle c;

    public a(Bundle bundle) throws Throwable {
        this.c = bundle;
        b();
        try {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null, null);
            keyStore.setCertificateEntry("cert", this.f2732a);
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(keyStore);
            this.f2733b = SSLContext.getInstance("SSL");
            this.f2733b.init(null, trustManagerFactory.getTrustManagers(), null);
        } catch (IOException | KeyManagementException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
            bundle.putBoolean("isNeedToGetCert", true);
            e.printStackTrace();
        }
    }

    public static void a(String str) {
        d = str;
    }

    private void b() throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        Exception e;
        if (this.f2732a != null) {
            return;
        }
        try {
            try {
                try {
                    byteArrayInputStream = new ByteArrayInputStream(Base64.decode(d.getBytes(), 0));
                    try {
                        this.f2732a = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream);
                        byteArrayInputStream.close();
                    } catch (Exception e2) {
                        e = e2;
                        this.c.putBoolean("isNeedToGetCert", true);
                        e.printStackTrace();
                        if (byteArrayInputStream != null) {
                            byteArrayInputStream.close();
                        }
                    }
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            } catch (Exception e4) {
                byteArrayInputStream = null;
                e = e4;
            } catch (Throwable th) {
                byteArrayInputStream = null;
                th = th;
                if (byteArrayInputStream != null) {
                    try {
                        byteArrayInputStream.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public SSLContext a() {
        return this.f2733b;
    }
}
