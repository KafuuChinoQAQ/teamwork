package com.ximalaya.ting.android.opensdk.httputil.util.freeflow;

import android.content.Context;
import android.text.TextUtils;
import com.ximalaya.ting.android.loginservice.ILoginResultCode;
import com.ximalaya.ting.android.opensdk.a.b;
import com.ximalaya.ting.android.opensdk.httputil.Config;
import com.ximalaya.ting.android.player.l;
import com.ximalaya.ting.android.xmutil.d;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.x;

/* JADX INFO: loaded from: classes.dex */
public class a {
    /* JADX WARN: Multi-variable type inference failed */
    public static com.ximalaya.ting.android.routeservice.service.b.a akW() {
        com.ximalaya.ting.android.routeservice.service.b.a aVar = (com.ximalaya.ting.android.routeservice.service.b.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.b.a.class);
        if (aVar != null) {
            return aVar;
        }
        try {
            com.ximalaya.ting.android.routeservice.a.arl().a(com.ximalaya.ting.android.routeservice.service.b.a.class, Class.forName("com.ximalaya.ting.android.host.manager.n.e"));
            return (com.ximalaya.ting.android.routeservice.service.b.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.b.a.class);
        } catch (Exception e) {
            e.printStackTrace();
            if (b.isDebug) {
                throw new RuntimeException("FreeFlowService 路径发生了变化");
            }
            return aVar;
        }
    }

    public static x.a a(Context context, final Config config, x.a aVar, boolean z) {
        if (akW() != null) {
            return akW().a(context, config, aVar, z);
        }
        if (aVar == null) {
            return null;
        }
        aVar.gB(true);
        if (config != null) {
            aVar.b(config.cKi, TimeUnit.MILLISECONDS);
            aVar.c(config.cKi, TimeUnit.MILLISECONDS);
            aVar.d(config.cKk, TimeUnit.MILLISECONDS);
        }
        if (config != null && config.cKd && !TextUtils.isEmpty(config.cKe) && config.cKf > 0) {
            final int i = config.cKf;
            if (z) {
                i = config.cKg > 0 ? config.cKg : config.cKf;
            }
            final Proxy[] proxyArr = new Proxy[1];
            Thread thread = new Thread(new Runnable() { // from class: com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        proxyArr[0] = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(config.cKe, i));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }, "Config.java Create Proxy");
            thread.start();
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            aVar.a(proxyArr[0]);
        } else {
            aVar.a((Proxy) null);
            aVar.a(okhttp3.b.dGP);
            aVar.b(okhttp3.b.dGP);
        }
        return aVar;
    }

    public static HttpURLConnection a(Config config, String str, String str2, com.ximalaya.ting.android.routeservice.service.b.a.b bVar) throws IOException {
        HttpURLConnection httpURLConnection;
        if (akW() != null) {
            return akW().a(config, str, str2, bVar);
        }
        Proxy proxyA = null;
        if (str == null) {
            return null;
        }
        try {
            URL url = new URL(str);
            try {
                proxyA = a(config, "https".equalsIgnoreCase(url.toURI().getScheme()));
            } catch (Exception e) {
                e.printStackTrace();
            }
            boolean z = false;
            if (config != null && config.cKd && TextUtils.isEmpty(config.cKe)) {
                z = true;
            }
            if (proxyA == null || proxyA == Proxy.NO_PROXY || !z) {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            } else {
                httpURLConnection = (HttpURLConnection) url.openConnection(proxyA);
            }
            if (config != null) {
                httpURLConnection.setConnectTimeout(config.cKi);
                httpURLConnection.setReadTimeout(config.cKj);
            }
            httpURLConnection.setRequestMethod(str2);
            if (bVar != null) {
                bVar.e(httpURLConnection);
            }
            return httpURLConnection;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static Proxy a(Config config, boolean z) {
        if (config == null || !config.cKd) {
            return null;
        }
        int i = config.cKf;
        if (z && config.cKg > 0) {
            i = config.cKg;
        }
        return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(config.cKe, i));
    }

    public static com.ximalaya.ting.android.player.model.a b(final Config config) {
        if (config == null) {
            config = new Config();
        }
        com.ximalaya.ting.android.player.model.a aVar = new com.ximalaya.ting.android.player.model.a();
        aVar.cKd = config.cKd;
        aVar.useCache = config.useCache;
        aVar.cKe = config.cKe;
        aVar.cKf = config.cKf;
        aVar.cKg = config.cKg;
        aVar.cKh = config.cKh;
        aVar.cKi = config.cKi;
        aVar.cKj = config.cKj;
        aVar.cKk = config.cKk;
        aVar.method = config.method;
        aVar.cKl = config.cKl;
        aVar.cKm = config.cKm;
        aVar.cXd = new l() { // from class: com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.2
            @Override // com.ximalaya.ting.android.player.l
            public x a(String str, com.ximalaya.ting.android.player.model.a aVar2, int i) throws Throwable {
                String str2;
                StringBuilder sb = new StringBuilder();
                sb.append("mGetHttpUrlConnectByUrl = getOkHttpClient Url:");
                sb.append(str);
                sb.append("   httpRequestType:");
                sb.append(i);
                if (aVar2 != null) {
                    str2 = "   config:  useProxy:" + aVar2.cKd + ";proxyHost:" + aVar2.cKe + ";connectionTimeOut:" + aVar2.cKi + ";readTimeOut:" + aVar2.cKj + ";writeTimeOut:" + aVar2.cKk;
                } else {
                    str2 = "";
                }
                sb.append(str2);
                d.logToSd(sb.toString());
                if ((aVar2 != null && aVar2.cKm == 1 && 3 == i) || (TextUtils.isEmpty(str) && str.endsWith("#ximalaya-taihe"))) {
                    return com.ximalaya.ting.android.opensdk.httputil.b.akQ().Xq();
                }
                URL url = null;
                try {
                    url = new URL(str);
                } catch (MalformedURLException e) {
                    e.printStackTrace();
                }
                return com.ximalaya.ting.android.opensdk.httputil.b.akQ().b(url);
            }

            @Override // com.ximalaya.ting.android.player.l
            public HttpURLConnection a(String str, String str2, final com.ximalaya.ting.android.player.model.a aVar2, int i) throws Throwable {
                StringBuilder sb = new StringBuilder();
                sb.append("mGetHttpUrlConnectByUrl = getHttpUrlConnect Url:");
                sb.append(str);
                sb.append("  method:");
                sb.append(str2);
                sb.append("   httpRequestType:");
                sb.append(i);
                sb.append(aVar2 != null ? "   config:  useProxy:" + aVar2.cKd + ";proxyHost:" + aVar2.cKe + ";connectionTimeOut:" + aVar2.cKi + ";readTimeOut:" + aVar2.cKj + ";writeTimeOut:" + aVar2.cKk : "");
                d.logToSd(sb.toString());
                if ((aVar2 != null && aVar2.cKm == 1 && 3 == i) || (TextUtils.isEmpty(str) && str.endsWith("#ximalaya-taihe"))) {
                    try {
                        URL url = new URL(str);
                        okhttp3.internal.f.b bVar = new okhttp3.internal.f.b(url, com.ximalaya.ting.android.opensdk.httputil.b.akQ().b(url));
                        bVar.setConnectTimeout(ILoginResultCode.ACCOUNT_FROZE);
                        bVar.setReadTimeout(ILoginResultCode.ACCOUNT_FROZE);
                        bVar.setUseCaches(true);
                        bVar.setRequestMethod(str2);
                        if (aVar2 != null && aVar2.cKl != null) {
                            for (Map.Entry<String, String> entry : aVar2.cKl.entrySet()) {
                                if (entry != null) {
                                    bVar.setRequestProperty(entry.getKey(), entry.getValue());
                                }
                            }
                        }
                        return bVar;
                    } catch (MalformedURLException | ProtocolException e) {
                        e.printStackTrace();
                        return null;
                    }
                }
                try {
                    return a.a(config, str, str2, new com.ximalaya.ting.android.routeservice.service.b.a.b() { // from class: com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.2.1
                        @Override // com.ximalaya.ting.android.routeservice.service.b.a.b
                        public void e(HttpURLConnection httpURLConnection) {
                            com.ximalaya.ting.android.player.model.a aVar3 = aVar2;
                            if (aVar3 != null) {
                                httpURLConnection.setReadTimeout(aVar3.cKj);
                                httpURLConnection.setConnectTimeout(aVar2.cKi);
                                if (aVar2.cKl != null) {
                                    for (Map.Entry<String, String> entry2 : aVar2.cKl.entrySet()) {
                                        httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
                                    }
                                }
                            }
                        }
                    });
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return null;
                }
            }
        };
        return aVar;
    }
}
