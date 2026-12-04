package com.ximalaya.ting.android.host.manager.n;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.opensdk.httputil.Config;
import com.ximalaya.ting.android.opensdk.httputil.m;
import com.ximalaya.ting.android.opensdk.httputil.n;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.j;
import okhttp3.u;
import okhttp3.x;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e implements com.ximalaya.ting.android.routeservice.service.b.a {
    public static volatile boolean cdL = false;
    private static u cdM = null;
    public static String cdP = "ximalaya.gzproxy.10155.com";
    public static String cdQ = "ximalaya.gzproxy.10155.com";
    private f cdO;
    private x cdS;
    private Context mContext;
    private int cdN = -1;
    private Set<com.ximalaya.ting.android.routeservice.service.b.a.InterfaceC0287a> cdR = new CopyOnWriteArraySet();

    public interface a {
        void onError(int i, String str);

        void onSuccess(String str);
    }

    @Override // com.ximalaya.ting.android.routeservice.base.IService
    public void init(Context context) {
        this.mContext = context.getApplicationContext();
    }

    @Override // com.ximalaya.ting.android.routeservice.service.b.a
    public void c(boolean z, int i) {
        f fVar;
        if (!cdL || i <= 0) {
            String strWV = c.dH(this.mContext).WV();
            String strWX = c.dH(this.mContext).WX();
            if (!TextUtils.isEmpty(strWV)) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) this.mContext.getSystemService("phone");
                    if (telephonyManager != null && !strWX.equals(telephonyManager.getSubscriberId())) {
                        Xp();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            Xr();
            if (com.ximalaya.ting.android.xmutil.f.fP(this.mContext)) {
                Xg();
                String strWV2 = c.dH(this.mContext).WV();
                if (TextUtils.isEmpty(strWV2)) {
                    if (!(this.cdO instanceof com.ximalaya.ting.android.host.manager.n.a) || l(strWV2, false)) {
                        return;
                    }
                    this.cdO.WI();
                    return;
                }
                if (z) {
                    int iWW = c.dH(this.mContext).WW();
                    if (iWW != 1 && iWW != 2) {
                        if (iWW == 0) {
                            as("FreeFlowService", " orderStatus 2");
                            return;
                        }
                        return;
                    } else {
                        if (!l(strWV2, false) && (fVar = this.cdO) != null) {
                            fVar.WI();
                        }
                        as("FreeFlowService", " orderStatus 1");
                        return;
                    }
                }
                l(strWV2, false);
                return;
            }
            Xh();
        }
    }

    public boolean Xc() {
        Context context = this.mContext;
        if (context != null && com.ximalaya.ting.android.xmutil.f.fP(context)) {
            return Xd();
        }
        return false;
    }

    @Override // com.ximalaya.ting.android.routeservice.service.b.a
    public boolean Xd() {
        if (this.cdN == -1) {
            this.cdN = c.dH(this.mContext).WW();
        }
        int i = this.cdN;
        return ((i == 1 || i == 2) && c.dH(this.mContext).getRemaining() != 0) || c.dH(this.mContext).A(com.ximalaya.ting.android.xmutil.f.eF(this.mContext), c.dH(this.mContext).Xa()) == 1;
    }

    @Override // com.ximalaya.ting.android.routeservice.service.b.a
    public void ej(boolean z) {
        cdL = z;
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).ej(z);
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.b.a
    public boolean Xe() {
        return cdL;
    }

    public synchronized void Xf() {
        as("FreeFlowService", " setProxy 设置代理开始");
        if (this.cdO != null || Xg()) {
            if (!Xc()) {
                Xh();
                return;
            }
            if (cdL) {
                return;
            }
            as("FreeFlowService", " setProxy 设置代理开始1");
            Config configWF = this.cdO.WF();
            com.ximalaya.ting.android.opensdk.httputil.e.cKo = configWF;
            a(false, configWF);
            cdL = true;
            as("FreeFlowService", " 设置了代理结束" + configWF);
        }
    }

    private boolean Xg() {
        int iWS = c.dH(this.mContext).WS();
        this.cdO = null;
        ky(iWS);
        if (this.cdO == null) {
            ky(com.ximalaya.ting.android.xmutil.f.eF(this.mContext));
        }
        return this.cdO != null;
    }

    private void ky(int i) {
        if (i == 1) {
            this.cdO = new h(this.mContext, this);
        } else if (i == 2) {
            this.cdO = new g(this.mContext, this);
        } else if (i == 0) {
            this.cdO = new com.ximalaya.ting.android.host.manager.n.a(this.mContext, this);
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.b.a
    public void Xh() {
        as("FreeFlowService", " removeProxy 开始删除代理");
        if (cdL) {
            Config config = new Config();
            config.cKd = false;
            com.ximalaya.ting.android.opensdk.httputil.e.cKo = new Config();
            a(true, config);
            as("FreeFlowService", "删除代理完成");
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.b.a
    public Config WF() {
        f fVar;
        if (Xc() && (fVar = this.cdO) != null) {
            return fVar.WF();
        }
        return null;
    }

    private boolean Xi() {
        String[] strArrXm = Xm();
        String strWX = c.dH(this.mContext).WX();
        String strWV = c.dH(this.mContext).WV();
        if (TextUtils.isEmpty(strArrXm[0]) || TextUtils.isEmpty(strArrXm[1])) {
            return true;
        }
        return (strArrXm[0].equalsIgnoreCase(strWX) || strArrXm[1].equalsIgnoreCase(strWV)) ? false : true;
    }

    @Override // com.ximalaya.ting.android.routeservice.service.b.a
    public String Xj() {
        if (Xi()) {
            return Xm()[1];
        }
        return c.dH(this.mContext).WV();
    }

    @Override // com.ximalaya.ting.android.routeservice.service.b.a
    public x.a a(Context context, final Config config, x.a aVar, boolean z) {
        aVar.gB(true);
        if (config != null) {
            aVar.b(config.cKi, TimeUnit.MILLISECONDS);
            aVar.c(config.cKi, TimeUnit.MILLISECONDS);
            aVar.d(config.cKk, TimeUnit.MILLISECONDS);
        }
        if (config != null && config.cKd && !TextUtils.isEmpty(config.cKe) && config.cKf > 0) {
            if (a(aVar, TimeUnit.SECONDS.toNanos(10L))) {
                aVar.b(new j(10, 10L, TimeUnit.SECONDS));
            }
            final int i = config.cKf;
            if (z) {
                i = config.cKg > 0 ? config.cKg : config.cKf;
            }
            final Proxy[] proxyArr = new Proxy[1];
            Thread thread = new Thread(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.n.e.1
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
            as("FreeFlowService", "代理的端口是 === " + proxyArr[0]);
            aVar.a(proxyArr[0]);
            if (this.cdO == null) {
                Xg();
            }
            f fVar = this.cdO;
            if (config.cKm == 1) {
                i iVar = new i(fVar);
                aVar.a(iVar);
                aVar.b(iVar);
                aVar.gA(false);
            }
            if (this.cdO != null) {
                if (cdM == null) {
                    cdM = new u() { // from class: com.ximalaya.ting.android.host.manager.n.e.5
                        @Override // okhttp3.u
                        public ac a(u.a aVar2) throws IOException {
                            Map<String, String> mapA;
                            aa aaVarACa = aVar2.aCa();
                            aa.a aVarADx = aaVarACa.aDx();
                            if (e.this.cdO != null && (mapA = e.this.cdO.a(new d(aaVarACa))) != null) {
                                for (Map.Entry<String, String> entry : mapA.entrySet()) {
                                    if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                                        aVarADx.bz(entry.getKey(), entry.getValue());
                                    }
                                }
                            }
                            return aVar2.h(aVarADx.aDB());
                        }
                    };
                }
                if (!aVar.aDh().contains(cdM)) {
                    aVar.c(cdM);
                }
            }
        } else {
            aVar.a((Proxy) null);
            if (cdM != null) {
                aVar.aDh().remove(cdM);
            }
            if (a(aVar, TimeUnit.MINUTES.toNanos(5L))) {
                aVar.b(new j());
            }
            aVar.a(okhttp3.b.dGP);
            aVar.b(okhttp3.b.dGP);
        }
        return aVar;
    }

    private static boolean a(x.a aVar, long j) {
        try {
            Field declaredField = x.a.class.getDeclaredField("dLG");
            declaredField.setAccessible(true);
            j jVar = (j) declaredField.get(aVar);
            if (jVar == null) {
                return true;
            }
            Field declaredField2 = j.class.getDeclaredField("dKe");
            declaredField2.setAccessible(true);
            return ((Long) declaredField2.get(jVar)).longValue() != j;
        } catch (Exception e) {
            if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                throw new RuntimeException("Config -> OKHTTP 底层框架发生改变需要做相应的处理!!!");
            }
            e.printStackTrace();
            return true;
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.b.a
    public HttpURLConnection a(Config config, String str, String str2, com.ximalaya.ting.android.routeservice.service.b.a.b bVar) throws IOException {
        URL url;
        Proxy proxyA;
        boolean z;
        okhttp3.internal.f.b bVar2;
        d dVar = null;
        if (str == null) {
            return null;
        }
        try {
            if (str.startsWith("https")) {
                url = new URL(str.replaceFirst("https", "http"));
            } else {
                url = new URL(str);
            }
            try {
                proxyA = a(config, "https".equalsIgnoreCase(url.toURI().getScheme()));
            } catch (Exception e) {
                e.printStackTrace();
                proxyA = null;
            }
            if (config != null) {
                z = config.cKm == 1 || config.cKm == 2;
            } else {
                z = false;
            }
            if (proxyA == null || proxyA == Proxy.NO_PROXY || !z || c.dH(this.mContext).A(com.ximalaya.ting.android.xmutil.f.eF(this.mContext), c.dH(this.mContext).Xa()) == 1) {
                bVar2 = new okhttp3.internal.f.b(url, com.ximalaya.ting.android.opensdk.httputil.b.akQ().b(url));
            } else {
                bVar2 = new okhttp3.internal.f.b(url, com.ximalaya.ting.android.opensdk.httputil.b.akQ().b(url));
                f fVar = this.cdO;
                if (fVar != null) {
                    if (config.cKm == 1) {
                        dVar = new d();
                        dVar.method = str2;
                        dVar.url = str;
                        dVar.cdJ = bVar2.getRequestProperties();
                    } else if (config.cKm == 2) {
                        dVar = new d();
                        dVar.url = str;
                        dVar.method = str2;
                    }
                    for (Map.Entry<String, String> entry : fVar.a(dVar).entrySet()) {
                        bVar2.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                    bVar2.setInstanceFollowRedirects(false);
                }
            }
            if (config != null) {
                bVar2.setConnectTimeout(config.cKi);
                bVar2.setReadTimeout(config.cKj);
            }
            try {
                bVar2.setRequestMethod(str2);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (bVar != null) {
                bVar.e(bVar2);
            }
            if (proxyA != null && proxyA != Proxy.NO_PROXY && z && config != null && config.cKm == 1) {
                d dVar2 = new d();
                dVar2.method = str2;
                dVar2.url = str;
                try {
                    dVar2.cdJ = bVar2.getRequestProperties();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                try {
                    dVar2.code = bVar2.getResponseCode();
                    if (dVar2.code != 401 && dVar2.code != 407) {
                        return bVar2;
                    }
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                dVar2.cdK = bVar2.getHeaderFields();
                bVar2 = new okhttp3.internal.f.b(new URL(str), com.ximalaya.ting.android.opensdk.httputil.b.akQ().b(url));
                f fVar2 = this.cdO;
                if (fVar2 != null) {
                    for (Map.Entry<String, String> entry2 : fVar2.a(dVar2).entrySet()) {
                        bVar2.setRequestProperty(entry2.getKey(), entry2.getValue());
                    }
                }
                bVar2.setInstanceFollowRedirects(false);
                if (bVar != null) {
                    bVar.e(bVar2);
                }
            }
            return bVar2;
        } catch (Exception e4) {
            e4.printStackTrace();
            return null;
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.b.a
    public boolean Xk() {
        int iEF = com.ximalaya.ting.android.xmutil.f.eF(this.mContext);
        return iEF == 1 || iEF == 2 || iEF == 0;
    }

    @Override // com.ximalaya.ting.android.routeservice.service.b.a
    public void k(WebView webView, String str) {
        if (str != null) {
            if (str.startsWith(com.ximalaya.ting.android.host.util.b.c.environmentId != 1 ? "http://hybrid.test.ximalaya.com/hybrid/api/exemptFlow/index" : "http://hybrid.ximalaya.com/hybrid/api/exemptFlow/index")) {
                return;
            }
        }
        String cookie = CookieManager.getInstance().getCookie(str);
        com.ximalaya.ting.android.xmutil.d.log("cookie = " + cookie);
        if (!TextUtils.isEmpty(cookie)) {
            Map<String, String> mapE = e(cookie, "telecom_phonenum", "phonenum", "token", "partyId");
            if (mapE != null) {
                if (mapE.containsKey("phonenum") || mapE.containsKey("telecom_phonenum")) {
                    c.dH(this.mContext).hS(mapE.get("token"));
                    c.dH(this.mContext).hT(mapE.get("partyId"));
                    String str2 = mapE.get("phonenum");
                    if (TextUtils.isEmpty(str2)) {
                        str2 = mapE.get("telecom_phonenum");
                        if (!TextUtils.isEmpty(str2) && com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW() != null) {
                            com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW().kv(2);
                        }
                    } else if (com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW() != null) {
                        com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW().kv(1);
                    }
                    if (!TextUtils.isEmpty(str2) || com.ximalaya.ting.android.xmutil.f.eF(this.mContext) == 0) {
                        aw(this.mContext, str2);
                        if (!com.ximalaya.ting.android.xmutil.f.fP(this.mContext) || com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW() == null) {
                            return;
                        }
                        com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW().c(false, 0);
                        return;
                    }
                    l(webView, str);
                    return;
                }
                return;
            }
            l(webView, str);
            return;
        }
        l(webView, str);
    }

    @Override // com.ximalaya.ting.android.routeservice.service.b.a
    public void passCookie(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            str = URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = null;
            if (jSONObject.has("telecom_phonenum")) {
                try {
                    strOptString = new JSONObject(str).optString("telecom_phonenum", "");
                    if (!TextUtils.isEmpty(strOptString) && com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW() != null) {
                        com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW().kv(2);
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            } else if (jSONObject.has("phonenum")) {
                try {
                    strOptString = new JSONObject(str).optString("phonenum", "");
                    if (!TextUtils.isEmpty(strOptString) && com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW() != null) {
                        com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW().kv(1);
                    }
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
            }
            if (!TextUtils.isEmpty(strOptString) && strOptString.length() >= 11) {
                aw(this.mContext, strOptString);
                com.ximalaya.ting.android.xmutil.d.log("获取到的手机号是  " + strOptString);
                if (!com.ximalaya.ting.android.xmutil.f.fP(this.mContext) || com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW() == null) {
                    return;
                }
                com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW().c(false, 0);
            }
        } catch (Exception e4) {
            e4.printStackTrace();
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

    protected void hV(final String str) {
        Activity topActivity = MainApplication.getTopActivity();
        if (topActivity == null || topActivity.isFinishing()) {
            return;
        }
        new com.ximalaya.ting.android.framework.view.dialog.a(topActivity).D("免流量服务请求失败，是否重试？").cY(false).a("重试", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.manager.n.e.7
            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
            public void Li() {
                if (e.this.cdO != null) {
                    e.this.cdO.hO(str);
                }
            }
        }).b(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.manager.n.e.6
            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
            public void Li() {
            }
        }).Ld();
    }

    protected void Xl() {
        Activity topActivity = BaseApplication.getTopActivity();
        if (topActivity == null || topActivity.isFinishing()) {
            return;
        }
        Xp();
        new com.ximalaya.ting.android.framework.view.dialog.a(topActivity).D("你已开通免流量服务，是否立即激活").cY(false).a("立即激活", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.manager.n.e.9
            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
            public void Li() {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse("iting://open?msg_type=35"));
                intent.addFlags(268435456);
                try {
                    e.this.mContext.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).b(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.manager.n.e.8
            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
            public void Li() {
            }
        }).Ld();
    }

    public static void a(String str, Map<String, String> map, a aVar, Map<String, String> map2) {
        a(str, map, aVar, map2, com.ximalaya.ting.android.opensdk.httputil.b.cJL);
    }

    public static void a(String str, Map<String, String> map, final a aVar, Map<String, String> map2, int i) {
        try {
            aa.a aVarD = com.ximalaya.ting.android.opensdk.httputil.a.d(str, map);
            if (map2 != null && map2.size() > 0) {
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    aVarD.bA(entry.getKey(), entry.getValue());
                }
            }
            com.ximalaya.ting.android.opensdk.httputil.b.akQ().b(aVarD.aDB(), new com.ximalaya.ting.android.opensdk.httputil.g() { // from class: com.ximalaya.ting.android.host.manager.n.e.10
                @Override // com.ximalaya.ting.android.opensdk.httputil.g
                public void a(ac acVar) {
                    final com.ximalaya.ting.android.opensdk.httputil.c cVar = new com.ximalaya.ting.android.opensdk.httputil.c(acVar);
                    try {
                        final String strAkU = cVar.akU();
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.n.e.10.1
                            @Override // java.lang.Runnable
                            public void run() {
                                aVar.onSuccess(strAkU);
                            }
                        });
                    } catch (Exception e) {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.n.e.10.2
                            @Override // java.lang.Runnable
                            public void run() {
                                aVar.onError(cVar.getStatusCode(), e.getMessage());
                            }
                        });
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.httputil.g
                public void s(int i2, String str2) {
                    aVar.onError(i2, str2);
                }
            }, i);
        } catch (m unused) {
            aVar.onError(604, "syncGetAndAddHeader error");
        }
    }

    public static void a(String str, Map<String, String> map, a aVar) {
        a(str, map, aVar, (Map<String, String>) null);
    }

    public static void a(String str, Map<String, String> map, a aVar, int i) {
        a(str, map, aVar, null, i);
    }

    @SuppressLint({"MissingPermission"})
    protected String[] Xm() {
        String subscriberId;
        TelephonyManager telephonyManager = (TelephonyManager) this.mContext.getSystemService("phone");
        String line1Number = null;
        if (telephonyManager != null) {
            try {
                subscriberId = telephonyManager.getSubscriberId();
            } catch (Exception e) {
                e.printStackTrace();
                subscriberId = null;
            }
            try {
                line1Number = telephonyManager.getLine1Number();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else {
            subscriberId = null;
        }
        if (TextUtils.isEmpty(subscriberId)) {
            subscriberId = c.dH(this.mContext).WX();
        }
        if (TextUtils.isEmpty(line1Number)) {
            line1Number = c.dH(this.mContext).WV();
        }
        return new String[]{subscriberId, line1Number};
    }

    @Override // com.ximalaya.ting.android.routeservice.service.b.a
    public boolean l(String str, boolean z) {
        if (Xn() && !z) {
            return false;
        }
        if (this.cdO == null) {
            Xg();
        }
        f fVar = this.cdO;
        if (fVar == null) {
            return false;
        }
        fVar.hO(str);
        return true;
    }

    protected void kw(int i) {
        this.cdN = i;
        c.dH(this.mContext).kw(i);
        c.dH(this.mContext).WM();
    }

    private boolean Xn() {
        if (this.cdO == null) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        String str = "" + calendar.get(1) + (calendar.get(2) + 1) + calendar.get(5);
        String strWY = c.dH(this.mContext).WY();
        as("FreeFlowService", " currentDate = " + str + ", savedDate=" + strWY);
        return str.equals(strWY);
    }

    public static String Xo() {
        return new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
    }

    @Override // com.ximalaya.ting.android.routeservice.service.b.a
    public void kv(int i) {
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).mi(i);
        }
        c.dH(this.mContext).kv(i);
        this.cdO = null;
        Xg();
    }

    public void Xp() {
        c.dH(this.mContext).WP();
        c.dH(this.mContext).WO();
        c.dH(this.mContext).WR();
        c.dH(this.mContext).WL();
        c.dH(this.mContext).WN();
        c.dH(this.mContext).WQ();
    }

    @Override // com.ximalaya.ting.android.routeservice.service.b.a
    public void a(com.ximalaya.ting.android.routeservice.service.b.a.InterfaceC0287a interfaceC0287a) {
        if (interfaceC0287a != null) {
            this.cdR.add(interfaceC0287a);
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.b.a
    public void b(com.ximalaya.ting.android.routeservice.service.b.a.InterfaceC0287a interfaceC0287a) {
        if (interfaceC0287a != null) {
            this.cdR.remove(interfaceC0287a);
        }
    }

    public x Xq() {
        x xVar = this.cdS;
        if (xVar != null) {
            return xVar;
        }
        this.cdS = new x.a().a(new n(10000L)).b(new j(1, 1L, TimeUnit.MINUTES)).a(new HostnameVerifier() { // from class: com.ximalaya.ting.android.host.manager.n.e.11
            @Override // javax.net.ssl.HostnameVerifier
            public boolean verify(String str, SSLSession sSLSession) {
                return true;
            }
        }).aDl();
        return this.cdS;
    }

    @Override // com.ximalaya.ting.android.routeservice.service.b.a
    public x hW(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith("https")) {
            return Xq();
        }
        return null;
    }

    private void a(boolean z, Config config) {
        Iterator<com.ximalaya.ting.android.routeservice.service.b.a.InterfaceC0287a> it = this.cdR.iterator();
        while (it.hasNext()) {
            it.next().a(z, config);
        }
    }

    public static void as(String str, String str2) {
        com.ximalaya.ting.android.xmutil.d.d("FreeFlowService", str2);
    }

    private static Map<String, String> e(String str, String... strArr) {
        String[] strArrSplit;
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(";")) {
                if (!TextUtils.isEmpty(str2) && (strArrSplit = str2.split("=")) != null && strArrSplit.length == 2) {
                    for (String str3 : strArr) {
                        if (str3.equals(strArrSplit[0].trim())) {
                            map.put(strArrSplit[0].trim(), strArrSplit[1].trim());
                            break;
                        }
                    }
                }
            }
        }
        return map;
    }

    public static void aw(Context context, String str) {
        String strWV = c.dH(context).WV();
        c.dH(context).hR(str);
        try {
            TelephonyManager telephonyManager = (TelephonyManager) MainApplication.getMyApplicationContext().getSystemService("phone");
            if (telephonyManager != null) {
                String subscriberId = telephonyManager.getSubscriberId();
                if (!TextUtils.isEmpty(subscriberId)) {
                    c.dH(context).hQ(subscriberId);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (str.equals(strWV) || com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW() == null) {
            return;
        }
        com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW().l(str, true);
    }

    public static void l(final WebView webView, String str) {
        if (str == null || webView == null) {
            return;
        }
        if (str.startsWith("http://pv.p10155.cn")) {
            webView.post(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.n.e.2
                @Override // java.lang.Runnable
                public void run() {
                    webView.loadUrl("javascript:nativeCall.getCookie('phonenum')");
                }
            });
            return;
        }
        if (str.startsWith(com.ximalaya.ting.android.host.util.b.c.environmentId == 1 ? "http://hybrid.ximalaya.com/api/telecom/index" : "http://hybrid.test.ximalaya.com/api/telecom/index")) {
            webView.post(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.n.e.3
                @Override // java.lang.Runnable
                public void run() {
                    webView.loadUrl("javascript:nativeCall.getCookie('telecom_phonenum')");
                }
            });
        }
    }

    public void Xr() {
        com.ximalaya.ting.android.host.manager.n.a.a aVarDI;
        if (com.ximalaya.ting.android.xmutil.f.fP(this.mContext) && com.ximalaya.ting.android.host.manager.h.Su().Sv() && (aVarDI = new com.ximalaya.ting.android.host.manager.n.a.b().dI(this.mContext)) != null) {
            aVarDI.a(this.mContext, new com.ximalaya.ting.android.opensdk.b.c<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.n.e.4
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public void onSuccess(Boolean bool) {
                    if (bool == null || !bool.booleanValue()) {
                        return;
                    }
                    e.this.Xh();
                    e.this.ej(true);
                }
            });
        }
    }
}
