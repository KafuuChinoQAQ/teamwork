package com.sina.util.dnscache.net;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.tencent.bugly.Bugly;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.ac;
import okhttp3.ad;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static volatile a aXg;
    private ConcurrentHashMap<String, C0121a> aXe = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, C0121a> aXf = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.sina.util.dnscache.net.a$a, reason: collision with other inner class name */
    public class C0121a {
        public String aXi;
        public String aXj;
        public String ip;

        public C0121a() {
        }
    }

    private a() {
    }

    public void cA(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.aXe = (ConcurrentHashMap) new Gson().fromJson(str, new com.google.gson.c.a<ConcurrentHashMap<String, C0121a>>() { // from class: com.sina.util.dnscache.net.a.1
            }.getType());
        } catch (Exception unused) {
        }
    }

    public static a Av() {
        if (aXg == null) {
            synchronized (a.class) {
                if (aXg == null) {
                    aXg = new a();
                }
            }
        }
        return aXg;
    }

    public boolean cB(String str) {
        C0121a c0121a;
        return !TextUtils.isEmpty(str) && (c0121a = this.aXe.get(str)) != null && (c0121a instanceof C0121a) && "true".equalsIgnoreCase(c0121a.aXj);
    }

    public synchronized boolean g(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            C0121a c0121a = this.aXe.get(str);
            if (c0121a != null && (c0121a instanceof C0121a)) {
                if ("true".equalsIgnoreCase(c0121a.aXi)) {
                    return true;
                }
                C0121a c0121a2 = this.aXf.get(str);
                if (c0121a2 != null) {
                    if (Bugly.SDK_IS_DEV.equalsIgnoreCase(c0121a2.aXi)) {
                        return false;
                    }
                    if ("true".equalsIgnoreCase(c0121a2.aXi)) {
                        return true;
                    }
                }
            }
            HashMap map = new HashMap();
            map.put("ip", str);
            map.put("domain", str2);
            HashMap map2 = new HashMap();
            map2.put(com.umeng.analytics.pro.b.L, str3);
            System.currentTimeMillis();
            try {
                ac acVarB = c.Aw().b(com.sina.util.dnscache.a.Ag().Al(), map, map2);
                if (acVarB != null && acVarB.isSuccessful()) {
                    if (acVarB != null && acVarB.aCa() != null && acVarB.aCa().aBA() != null) {
                        acVarB.aCa().aBA().toString();
                    }
                    ad adVarADE = acVarB.aDE();
                    if (adVarADE != null) {
                        String strString = adVarADE.string();
                        if (!TextUtils.isEmpty(strString)) {
                            new Gson();
                            Map map3 = (Map) new Gson().fromJson(strString, new com.google.gson.c.a<HashMap<String, String>>() { // from class: com.sina.util.dnscache.net.a.2
                            }.getType());
                            String str4 = (String) map3.get("check");
                            String str5 = (String) map3.get("realCheck");
                            C0121a c0121a3 = new C0121a();
                            c0121a3.ip = str;
                            c0121a3.aXi = str4;
                            c0121a3.aXj = str5;
                            this.aXe.put(str, c0121a3);
                            this.aXf.put(str, c0121a3);
                            com.sina.util.dnscache.a.Ag().getSharedPreferences().edit().putString("dnscache_checked_ip", new Gson().toJson(this.aXe)).apply();
                            if ("true".equalsIgnoreCase(str4)) {
                                return true;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return false;
        }
        return false;
    }
}
