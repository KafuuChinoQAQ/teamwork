package com.ximalaya.ting.android.opensdk.httputil;

import android.content.Context;
import android.text.TextUtils;
import com.ximalaya.ting.android.loginservice.LoginRequest;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.u;
import okhttp3.x;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static int ERROR_CODE_DEFALUT = 603;
    public static String aWl = "x-a1-httpdns-switch";
    public static int cJK = 0;
    public static int cJL = 3000;
    private static volatile b cJM = null;
    public static String cJP = "x-a1-xdcs-collector-switch";
    public static String cJQ = "x-a1-xdcs-business-switch";
    public static String cJR = "x-a1-xdcs-all-log-switch";
    public static boolean cJS = false;
    public static boolean cJT = true;
    public static boolean cJU = true;
    public static boolean cJV = true;
    private static Class cJW;
    private static final Set<String> cJY = new HashSet<String>() { // from class: com.ximalaya.ting.android.opensdk.httputil.b.6
        {
            add("api.weibo.com");
            add("graph.qq.com");
            add("open-api.flyme.cn");
            add("openapi.gi.igexin.com");
        }
    };
    private static Context mContext;
    private a cJO;
    private x cdS;
    private com.ximalaya.ting.android.routeservice.service.b.a.InterfaceC0287a cJX = new com.ximalaya.ting.android.routeservice.service.b.a.InterfaceC0287a() { // from class: com.ximalaya.ting.android.opensdk.httputil.b.5
        @Override // com.ximalaya.ting.android.routeservice.service.b.a.InterfaceC0287a
        public void a(boolean z, Config config) {
            b.akQ().setHttpConfig(config);
            b.akQ().a(z ? null : b.this.cJZ);
        }
    };
    private a cJZ = new a() { // from class: com.ximalaya.ting.android.opensdk.httputil.b.7
        @Override // com.ximalaya.ting.android.opensdk.httputil.b.a
        public boolean c(URL url) {
            if (url != null) {
                return b.cJY.contains(url.getHost());
            }
            return false;
        }
    };
    private x cJN = new x().aDk().a(new HostnameVerifier() { // from class: com.ximalaya.ting.android.opensdk.httputil.b.1
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }).a(new n(10000)).aDl();

    public interface a {
        boolean c(URL url);
    }

    private b() {
        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
        if (aVarAkW != null) {
            aVarAkW.a(this.cJX);
        }
    }

    public static synchronized b akQ() {
        if (cJM == null) {
            synchronized (b.class) {
                if (cJM == null) {
                    cJM = new b();
                }
            }
        }
        return cJM;
    }

    public static synchronized void release() {
        if (cJM != null) {
            com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
            if (aVarAkW != null) {
                aVarAkW.b(cJM.cJX);
            }
            cJM = null;
        }
    }

    public static void init(Context context) {
        mContext = context;
    }

    public void setHttpConfig(Config config) {
        x.a aVarADk = this.cJN.aDk();
        b(mContext, config, aVarADk, false);
        this.cJN = aVarADk.aDl();
    }

    private void b(Context context, Config config, x.a aVar, boolean z) {
        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
        if (config != null && config.cKd) {
            if (aVarAkW != null) {
                aVarAkW.ej(true);
            }
            com.sina.util.dnscache.a.Ag().bn(false);
        } else {
            if (aVarAkW != null) {
                aVarAkW.ej(false);
            }
            com.sina.util.dnscache.a.Ag().bn(true);
        }
        com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.a(context, config, aVar, z);
        Context context2 = mContext;
        if (context2 != null) {
            aVar.a(new okhttp3.c(new File(context2.getCacheDir(), "request_cache"), 10485760L));
        }
    }

    public synchronized void a(u uVar) {
        if (this.cJN == null) {
            return;
        }
        x.a aVarADk = this.cJN.aDk();
        if (!aVarADk.aDh().contains(uVar)) {
            aVarADk.d(uVar);
        }
        this.cJN = aVarADk.aDl();
    }

    public synchronized void b(u uVar) {
        if (this.cJN == null) {
            return;
        }
        x.a aVarADk = this.cJN.aDk();
        if (!aVarADk.aDh().contains(uVar)) {
            aVarADk.c(uVar);
        }
        this.cJN = aVarADk.aDl();
    }

    private x c(aa aaVar) {
        x xVarHW;
        if (this.cJO == null || aaVar.aBA() == null || !this.cJO.c(aaVar.aBA().aCz())) {
            return (aaVar == null || aaVar.aBA() == null || com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW() == null || !com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW().Xe() || (xVarHW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW().hW(aaVar.aBA().toString())) == null) ? this.cJN : xVarHW;
        }
        return Xq();
    }

    public x LF() {
        return this.cJN;
    }

    public x akR() {
        return this.cJN;
    }

    public ac d(aa aaVar) throws Exception {
        if (this.cJN == null) {
            return null;
        }
        return c(aaVar).g(aaVar).aCb();
    }

    public ac a(aa aaVar, int i) throws IOException {
        x xVarC = c(aaVar);
        if (i != cJK) {
            x.a aVarADk = xVarC.aDk();
            long j = i;
            aVarADk.b(j, TimeUnit.MILLISECONDS);
            aVarADk.c(j, TimeUnit.MILLISECONDS);
            aVarADk.d(j, TimeUnit.MILLISECONDS);
            xVarC = aVarADk.aDl();
        }
        return xVarC.g(aaVar).aCb();
    }

    public void a(aa aaVar, g gVar, int i) {
        x xVarC = c(aaVar);
        if (i != cJK) {
            x.a aVarADk = xVarC.aDk();
            long j = i;
            aVarADk.b(j, TimeUnit.MILLISECONDS);
            aVarADk.c(j, TimeUnit.MILLISECONDS);
            aVarADk.d(j, TimeUnit.MILLISECONDS);
            xVarC = aVarADk.aDl();
        }
        try {
            ac acVarACb = xVarC.g(aaVar).aCb();
            b(acVarACb);
            if (gVar == null) {
                acVarACb.aDE().close();
                return;
            }
            if (acVarACb.aDD() >= 400) {
                String strAkU = new c(acVarACb).akU();
                if (TextUtils.isEmpty(strAkU) || !strAkU.contains("ret")) {
                    gVar.s(acVarACb.aDD(), "网络请求失败(" + acVarACb.aDD() + ")");
                } else {
                    gVar.s(acVarACb.aDD(), strAkU);
                }
            } else {
                gVar.a(acVarACb);
            }
            acVarACb.aDE().close();
        } catch (Exception e) {
            if (gVar == null) {
                return;
            }
            String message = LoginRequest.NET_ERR_CONTENT;
            if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                message = e.getMessage();
                if (TextUtils.isEmpty(message)) {
                    message = LoginRequest.NET_ERR_CONTENT;
                }
            }
            gVar.s(604, message);
        }
    }

    public void b(aa aaVar, g gVar, int i) {
        x xVarC = c(aaVar);
        if (i != cJK) {
            x.a aVarADk = xVarC.aDk();
            long j = i;
            aVarADk.b(j, TimeUnit.MILLISECONDS);
            aVarADk.c(j, TimeUnit.MILLISECONDS);
            aVarADk.d(j, TimeUnit.MILLISECONDS);
            xVarC = aVarADk.aDl();
        }
        a(xVarC, aaVar, gVar);
    }

    public void a(x xVar, aa aaVar, final g gVar) {
        if (xVar == null) {
            a(aaVar, gVar);
            return;
        }
        try {
            xVar.g(aaVar).a(new okhttp3.f() { // from class: com.ximalaya.ting.android.opensdk.httputil.b.2
                @Override // okhttp3.f
                public void a(okhttp3.e eVar, ac acVar) throws IOException {
                    if (gVar != null) {
                        b.this.b(acVar);
                        if (acVar.aDD() >= 400) {
                            String strAkU = new c(acVar).akU();
                            if (TextUtils.isEmpty(strAkU) || !strAkU.contains("ret")) {
                                gVar.s(acVar.aDD(), "网络请求失败(" + acVar.aDD() + ")");
                            } else {
                                gVar.s(acVar.aDD(), strAkU);
                            }
                        } else {
                            gVar.a(acVar);
                        }
                        acVar.aDE().close();
                        return;
                    }
                    acVar.aDE().close();
                }

                @Override // okhttp3.f
                public void a(okhttp3.e eVar, IOException iOException) {
                    if (gVar == null) {
                        return;
                    }
                    String message = LoginRequest.NET_ERR_CONTENT;
                    if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                        message = iOException.getMessage();
                        if (TextUtils.isEmpty(message)) {
                            message = LoginRequest.NET_ERR_CONTENT;
                        }
                    }
                    gVar.s(604, message);
                }
            });
        } catch (Exception unused) {
            if (gVar != null) {
                gVar.s(604, LoginRequest.NET_ERR_CONTENT);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(ac acVar) {
        if (acVar != null) {
            String strOv = acVar.ov(aWl);
            String strOv2 = acVar.ov(cJP);
            String strOv3 = acVar.ov(cJR);
            String strOv4 = acVar.ov(cJQ);
            com.ximalaya.ting.android.xmutil.d.i("SAVE_LIFE", strOv + "   " + strOv2);
            if (!TextUtils.isEmpty(strOv)) {
                if ("on".equals(strOv)) {
                    com.sina.util.dnscache.a.Ag().bm(true);
                } else if ("off".equals(strOv)) {
                    com.sina.util.dnscache.a.Ag().bm(false);
                }
            }
            if (!TextUtils.isEmpty(strOv2)) {
                if ("on".equals(strOv2)) {
                    cJT = true;
                } else if ("off".equals(strOv2)) {
                    cJT = false;
                }
            }
            if (!TextUtils.isEmpty(strOv3)) {
                if ("on".equals(strOv3)) {
                    cJV = true;
                } else if ("off".equals(strOv3)) {
                    cJV = false;
                }
            }
            if (TextUtils.isEmpty(strOv4)) {
                return;
            }
            if ("on".equals(strOv4)) {
                cJU = true;
            } else if ("off".equals(strOv4)) {
                cJU = false;
            }
        }
    }

    public void a(aa aaVar, final g gVar) {
        if (this.cJN == null) {
            return;
        }
        try {
            c(aaVar).g(aaVar).a(new okhttp3.f() { // from class: com.ximalaya.ting.android.opensdk.httputil.b.3
                @Override // okhttp3.f
                public void a(okhttp3.e eVar, ac acVar) throws IOException {
                    if (gVar == null) {
                        acVar.aDE().close();
                        return;
                    }
                    if (acVar.aDD() >= 400) {
                        String strAkU = new c(acVar).akU();
                        if (TextUtils.isEmpty(strAkU) || !strAkU.contains("ret")) {
                            gVar.s(acVar.aDD(), "网络请求失败(" + acVar.aDD() + ")");
                        } else {
                            gVar.s(acVar.aDD(), strAkU);
                        }
                    } else {
                        gVar.a(acVar);
                    }
                    acVar.aDE().close();
                }

                @Override // okhttp3.f
                public void a(okhttp3.e eVar, IOException iOException) {
                    if (gVar == null) {
                        return;
                    }
                    String message = LoginRequest.NET_ERR_CONTENT;
                    if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                        message = iOException.getMessage();
                        if (TextUtils.isEmpty(message)) {
                            message = LoginRequest.NET_ERR_CONTENT;
                        }
                    }
                    gVar.s(604, message);
                }
            });
        } catch (Exception unused) {
            if (gVar != null) {
                gVar.s(604, LoginRequest.NET_ERR_CONTENT);
            }
        }
    }

    public static Class akS() {
        Class cls = cJW;
        if (cls != null) {
            return cls;
        }
        try {
            Class<?> cls2 = Class.forName("com.ximalaya.ting.android.host.manager.request.CommonRequestM");
            cJW = cls2;
            return cls2;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void la(String str) {
        okhttp3.n nVarADg;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        x xVar = this.cJN;
        if (xVar != null && (nVarADg = xVar.aDg()) != null) {
            for (okhttp3.e eVar : nVarADg.aCo()) {
                aa aaVarACa = eVar.aCa();
                if (aaVarACa != null && str.equals(aaVarACa.aDw())) {
                    eVar.cancel();
                    return;
                }
            }
            for (okhttp3.e eVar2 : nVarADg.aCn()) {
                aa aaVarACa2 = eVar2.aCa();
                if (aaVarACa2 != null && str.equals(aaVarACa2.aDw())) {
                    eVar2.cancel();
                    return;
                }
            }
        }
    }

    public void a(a aVar) {
        this.cJO = aVar;
    }

    public x Xq() {
        x xVar = this.cdS;
        if (xVar != null) {
            return xVar;
        }
        this.cdS = new x.a().a(new n(10000L)).b(new okhttp3.j(1, 1L, TimeUnit.MINUTES)).a(new HostnameVerifier() { // from class: com.ximalaya.ting.android.opensdk.httputil.b.4
            @Override // javax.net.ssl.HostnameVerifier
            public boolean verify(String str, SSLSession sSLSession) {
                return true;
            }
        }).aDl();
        return this.cdS;
    }

    public x b(URL url) {
        x xVarHW;
        if (url == null) {
            return this.cJN;
        }
        a aVar = this.cJO;
        if (aVar == null || !aVar.c(url)) {
            return (com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW() == null || !com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW().Xe() || (xVarHW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW().hW(url.toString())) == null) ? this.cJN : xVarHW;
        }
        return Xq();
    }
}
