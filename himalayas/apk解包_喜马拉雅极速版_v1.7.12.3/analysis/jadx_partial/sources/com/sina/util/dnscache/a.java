package com.sina.util.dnscache;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.sina.util.dnscache.net.networktype.NetworkStateReceiver;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class a {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile a aUO = null;
    private static String aVc = null;
    private static f aVf = null;
    private static String aVi = "http://linkeye.ximalaya.com/checkIP";
    private static String aVj = "http://linkeye.test.ximalaya.com/checkIP";
    private static String aVk = "http://linkeye.uat.ximalaya.com/checkIP";
    public static int environmentId = 1;
    public static boolean isMainProcess = true;
    private static String mAppId = "";
    private static String mAppName = "";

    @SuppressLint({"StaticFieldLeak"})
    public static Context sContext;
    private e aUT;
    private com.sina.util.dnscache.c aUU;
    private ThreadPoolExecutor aUW;
    private com.sina.util.dnscache.b aUX;
    private SharedPreferences aUY;
    private long aVe;
    private com.sina.util.dnscache.a.b aUP = null;
    private com.sina.util.dnscache.d.b aUQ = null;
    private com.sina.util.dnscache.b.c aUR = null;
    private com.sina.util.dnscache.e.b aUS = null;
    private ConcurrentHashMap<String, c> aUV = new ConcurrentHashMap<>();
    private boolean aUZ = true;
    private boolean aVa = true;
    private boolean aVb = false;
    private Timer aVd = null;
    private TimerTask aVg = new TimerTask() { // from class: com.sina.util.dnscache.a.2
        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (com.sina.util.dnscache.net.networktype.b.a.getNetworkType() == -1 || com.sina.util.dnscache.net.networktype.b.a.getNetworkType() == 0) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!com.sina.util.dnscache.b.a.aWa || jCurrentTimeMillis - a.this.aVe <= com.sina.util.dnscache.e.c.aXI - 3) {
                return;
            }
            a.this.aVe = jCurrentTimeMillis;
            com.sina.util.dnscache.f.a.AG().execute(a.this.new b());
        }
    };
    private Map<String, Long> aVh = new ConcurrentHashMap();
    private String aVl = "gslbali.ximalaya.com";
    private String aVm = "gslbtx.ximalaya.com";
    private String aVn = "114.55.194.203";
    private String aVo = "118.25.119.177";
    private String aVp = this.aVl;

    /* JADX INFO: renamed from: com.sina.util.dnscache.a$a, reason: collision with other inner class name */
    public interface InterfaceC0117a {
        void a(com.sina.util.dnscache.c.d dVar);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [com.sina.util.dnscache.a$1] */
    private a() {
        new Thread("dnscache init") { // from class: com.sina.util.dnscache.a.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                a.this.Am();
                if (a.isMainProcess) {
                    a.this.aUY = a.sContext.getSharedPreferences("HttpDNSConstantsJson_main", 0);
                } else {
                    a.this.aUY = a.sContext.getSharedPreferences("HttpDNSConstantsJson_player", 0);
                }
                com.sina.util.dnscache.net.networktype.b.Ax();
                a.this.aUT = new e();
                a.this.aUU = new com.sina.util.dnscache.c();
                a.this.aUW = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, new LinkedBlockingDeque(10), new ThreadPoolExecutor.DiscardPolicy());
                a.this.aUP = com.sina.util.dnscache.a.a.Ar();
                a.this.aUQ = com.sina.util.dnscache.d.d.AE();
                a.this.aUS = new com.sina.util.dnscache.e.c();
                a.this.aUX = new com.sina.util.dnscache.b(a.aVf, a.this.aUT);
                a.this.aUX.aP(a.sContext);
                a.this.aUR = new com.sina.util.dnscache.b.b();
            }
        }.start();
    }

    public static a Ag() {
        if (aUO == null) {
            synchronized (a.class) {
                if (aUO == null) {
                    aUO = new a();
                }
            }
        }
        return aUO;
    }

    public static void d(Context context, String str, String str2, String str3) {
        if (context == null) {
            throw new RuntimeException("dnscache init params context can not be null!!!");
        }
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("dnscache init params app name can not be null");
        }
        mAppName = str;
        if (TextUtils.isEmpty(str2)) {
            throw new RuntimeException("dnscache init params app id can not be null");
        }
        mAppId = str2;
        if (!com.ximalaya.ting.android.xmutil.g.isMainProcess(context)) {
            isMainProcess = false;
        }
        sContext = context.getApplicationContext();
        Ag();
        NetworkStateReceiver.register(sContext);
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        aVc = str3;
    }

    public SharedPreferences getSharedPreferences() {
        return this.aUY;
    }

    public boolean Ah() {
        return this.aUZ && this.aVa && this.aVb;
    }

    public void bm(boolean z) {
        this.aUZ = z;
    }

    public void bn(boolean z) {
        this.aVa = z;
    }

    void bo(boolean z) {
        this.aVb = z;
    }

    public void f(String str, long j) {
        this.aUU.a(str, Long.valueOf(j));
    }

    public com.sina.util.dnscache.c.c a(String str, InterfaceC0117a interfaceC0117a) {
        com.sina.util.dnscache.c.c cVar = new com.sina.util.dnscache.c.c();
        if (!Ah()) {
            if (interfaceC0117a != null) {
                interfaceC0117a.a(null);
            }
            return cVar;
        }
        if (sContext == null) {
            if (interfaceC0117a != null) {
                interfaceC0117a.a(null);
            }
            return cVar;
        }
        String strCl = g.cl(str);
        if (!ch(strCl)) {
            if (interfaceC0117a != null) {
                interfaceC0117a.a(null);
            }
            return cVar;
        }
        com.sina.util.dnscache.c.b bVar = this.aUT.Aq().get(strCl);
        if (bVar == null || bVar.aWI.size() <= 0) {
            if (interfaceC0117a != null) {
                interfaceC0117a.a(null);
            }
            return cVar;
        }
        for (com.sina.util.dnscache.c.f fVar : bVar.aWI) {
            String str2 = fVar.domain;
            if (!TextUtils.isEmpty(str2)) {
                com.sina.util.dnscache.c.d dVarCs = this.aUP.cs(str2);
                if (dVarCs == null) {
                    a(str2, !((com.sina.util.dnscache.a.a) this.aUP).cv(strCl), interfaceC0117a, strCl);
                }
                if (dVarCs != null && dVarCs.aWO && !this.aUP.ct(str2)) {
                    a(str2, !((com.sina.util.dnscache.a.a) this.aUP).cv(strCl), interfaceC0117a, strCl);
                }
                if (dVarCs != null) {
                    ArrayList<com.sina.util.dnscache.c.g> arrayList = dVarCs.aWN;
                    ArrayList arrayList2 = new ArrayList();
                    if (arrayList != null && arrayList.size() > 0) {
                        for (com.sina.util.dnscache.c.g gVar : arrayList) {
                            if (gVar != null && !TextUtils.isEmpty(gVar.ip) && !this.aUU.ck(gVar.ip)) {
                                arrayList2.add(gVar.ip);
                            }
                        }
                        if (arrayList2.size() > 0) {
                            List<d> listA = d.a(arrayList2, str, strCl, str2);
                            ArrayList arrayList3 = new ArrayList();
                            int i = 0;
                            if (str.contains("https")) {
                                for (d dVar : listA) {
                                    if (dVar != null && !TextUtils.isEmpty(dVar.aVF) && com.sina.util.dnscache.net.a.Av().cB(dVar.aVF)) {
                                        arrayList3.add(dVar);
                                    }
                                }
                                if (arrayList3.size() > 0) {
                                    if (arrayList3.size() > com.sina.util.dnscache.b.a.aVY) {
                                        ArrayList arrayList4 = new ArrayList();
                                        while (i < com.sina.util.dnscache.b.a.aVY) {
                                            arrayList4.add(arrayList3.get(i));
                                            i++;
                                        }
                                        cVar.aWK.addAll(arrayList4);
                                    } else {
                                        cVar.aWK.addAll(arrayList3);
                                    }
                                }
                            } else if (listA.size() > com.sina.util.dnscache.b.a.aVY) {
                                ArrayList arrayList5 = new ArrayList();
                                while (i < com.sina.util.dnscache.b.a.aVY) {
                                    arrayList5.add(listA.get(i));
                                    i++;
                                }
                                cVar.aWK.addAll(arrayList5);
                            } else {
                                cVar.aWK.addAll(listA);
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(fVar.aWW)) {
                    for (String str3 : g.cr(fVar.aWW)) {
                        if (!this.aUU.ck(str3)) {
                            cVar.aWK.add(d.e(str3, str, strCl));
                        }
                    }
                }
                if (!this.aUU.ck(fVar.domain)) {
                    cVar.aWK.add(d.e(fVar.domain, str, strCl));
                }
            }
        }
        return cVar;
    }

    public e Ai() {
        return this.aUT;
    }

    public com.sina.util.dnscache.c Aj() {
        return this.aUU;
    }

    public com.sina.util.dnscache.c.c cg(String str) {
        return a(str, (InterfaceC0117a) null);
    }

    private boolean ch(String str) {
        return com.sina.util.dnscache.b.aVx.contains(str);
    }

    private void a(final String str, final boolean z, final InterfaceC0117a interfaceC0117a, final String str2) {
        c cVar = this.aUV.get(str);
        if (cVar == null) {
            c cVar2 = new c(new Runnable() { // from class: com.sina.util.dnscache.a.3
                @Override // java.lang.Runnable
                public void run() {
                    Thread.currentThread().setName("Get Http Dns Data");
                    a.this.a(str, interfaceC0117a, str2);
                    a.this.aUV.remove(str);
                    if (z && com.sina.util.dnscache.b.a.aWa) {
                        com.sina.util.dnscache.f.a.AG().execute(a.this.new b());
                    }
                }
            });
            this.aUV.put(str, cVar2);
            cVar2.b(this.aUW);
        } else {
            if (System.currentTimeMillis() - cVar.Ap() > com.umeng.commonsdk.proguard.c.d) {
                cVar.b(this.aUW);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, InterfaceC0117a interfaceC0117a, String str2) {
        try {
            com.sina.util.dnscache.c.e eVarT = this.aUR.t(str, str2);
            if (eVarT == null) {
                return;
            }
            com.sina.util.dnscache.c.d dVarA = this.aUP.a(eVarT);
            if (interfaceC0117a != null) {
                interfaceC0117a.a(dVarA);
            }
        } catch (Exception unused) {
            if (interfaceC0117a != null) {
                interfaceC0117a.a(null);
            }
        }
    }

    public void Ak() {
        this.aVd = new Timer();
        com.ximalaya.ting.android.xmutil.d.i("startTimer", com.sina.util.dnscache.b.a.aVW + "");
        this.aVd.schedule(this.aVg, 0L, (long) com.sina.util.dnscache.b.a.aVW);
    }

    public void b(NetworkInfo networkInfo) {
        com.sina.util.dnscache.a.b bVar = this.aUP;
        if (bVar != null) {
            bVar.At();
        }
    }

    static class c {
        public Runnable aVv;
        public long aVw = System.currentTimeMillis();

        public c(Runnable runnable) {
            this.aVv = runnable;
        }

        public void b(ThreadPoolExecutor threadPoolExecutor) {
            try {
                threadPoolExecutor.execute(this.aVv);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        public long Ap() {
            return this.aVw;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread.currentThread().setName("DNSCache-SpeedTestTask");
            e(a.this.aUP.As());
        }

        private void e(ArrayList<com.sina.util.dnscache.c.d> arrayList) {
            ArrayList<com.sina.util.dnscache.c.g> arrayList2;
            for (int i = 0; i < arrayList.size(); i++) {
                com.sina.util.dnscache.c.d dVar = arrayList.get(i);
                if (dVar != null && (arrayList2 = dVar.aWN) != null && arrayList2.size() >= 1) {
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        com.sina.util.dnscache.c.g gVar = arrayList2.get(i2);
                        try {
                            if (a.this.aVh.containsKey(gVar.ip)) {
                                if (System.currentTimeMillis() - ((Long) a.this.aVh.get(gVar.ip)).longValue() < com.sina.util.dnscache.b.a.aVW) {
                                }
                            }
                            a.this.aVh.put(gVar.ip, Long.valueOf(System.currentTimeMillis()));
                        } catch (Exception unused) {
                        }
                        int iY = a.this.aUS.y(gVar.ip, dVar.domain);
                        if (iY > -1) {
                            gVar.aWY = String.valueOf(iY);
                            gVar.aWZ = String.valueOf(Integer.valueOf(gVar.aWZ).intValue() + 1);
                            gVar.aXb = String.valueOf(System.currentTimeMillis());
                        } else {
                            gVar.aWY = String.valueOf(9999);
                            gVar.aXa = String.valueOf(Integer.valueOf(gVar.aXa).intValue() + 1);
                            gVar.aXc = String.valueOf(System.currentTimeMillis());
                        }
                    }
                    a.this.aUQ.e(dVar);
                    a.this.aUP.c(dVar);
                }
            }
        }
    }

    public String Al() {
        int i = environmentId;
        if (1 != i) {
            if (4 == i) {
                return aVj;
            }
            if (6 == i) {
                return aVk;
            }
            return aVi;
        }
        aVi = "http://" + this.aVp + "/linkeye-cloud/checkIP";
        return aVi;
    }

    public void ci(String str) {
        this.aVp = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Am() {
        if (new Random().nextBoolean()) {
            this.aVl = "gslbali.ximalaya.com";
            this.aVm = "gslbtx.ximalaya.com";
        } else {
            this.aVl = "gslbtx.ximalaya.com";
            this.aVm = "gslbali.ximalaya.com";
        }
        if (new Random().nextBoolean()) {
            this.aVn = "114.55.194.203";
            this.aVo = "118.25.119.177";
        } else {
            this.aVn = "118.25.119.177";
            this.aVo = "114.55.194.203";
        }
        this.aVp = this.aVl;
    }

    List<String> s(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        int i = environmentId;
        if (1 != i) {
            if (4 == i) {
                StringBuilder sb = new StringBuilder();
                sb.append("http://linkeye.test.ximalaya.com/httpdns/v3/init/");
                sb.append(str2);
                sb.append("?app=");
                sb.append(mAppName);
                sb.append("&appId=");
                sb.append(mAppId);
                sb.append("&device=");
                String str3 = aVc;
                if (str3 == null) {
                    str3 = "android";
                }
                sb.append(str3);
                sb.append("&version=");
                sb.append(str);
                sb.append("e");
                arrayList.add(sb.toString());
                return arrayList;
            }
            if (6 == i) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("http://linkeye.uat.ximalaya.com/httpdns/v3/init/");
                sb2.append(str2);
                sb2.append("?app=");
                sb2.append(mAppName);
                sb2.append("&appId=");
                sb2.append(mAppId);
                sb2.append("&device=");
                String str4 = aVc;
                if (str4 == null) {
                    str4 = "android";
                }
                sb2.append(str4);
                sb2.append("&version=");
                sb2.append(str);
                sb2.append("e");
                arrayList.add(sb2.toString());
                return arrayList;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("http://gslbtx.ximalaya.com/linkeye-cloud/httpdns/v3/init/");
            sb3.append(str2);
            sb3.append("?app=");
            sb3.append(mAppName);
            sb3.append("&appId=");
            sb3.append(mAppId);
            sb3.append("&device=");
            String str5 = aVc;
            if (str5 == null) {
                str5 = "android";
            }
            sb3.append(str5);
            sb3.append("&version=");
            sb3.append(str);
            sb3.append("e");
            arrayList.add(sb3.toString());
            StringBuilder sb4 = new StringBuilder();
            sb4.append("http://gslbali.ximalaya.com/linkeye-cloud/httpdns/v3/init/");
            sb4.append(str2);
            sb4.append("?app=");
            sb4.append(mAppName);
            sb4.append("&appId=");
            sb4.append(mAppId);
            sb4.append("&device=");
            String str6 = aVc;
            if (str6 == null) {
                str6 = "android";
            }
            sb4.append(str6);
            sb4.append("&version=");
            sb4.append(str);
            sb4.append("e");
            arrayList.add(sb4.toString());
            return arrayList;
        }
        if (new Random().nextBoolean()) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append("http://");
            sb5.append(this.aVl);
            sb5.append("/linkeye-cloud/httpdns/v3/init/");
            sb5.append(str2);
            sb5.append("?app=");
            sb5.append(mAppName);
            sb5.append("&appId=");
            sb5.append(mAppId);
            sb5.append("&device=");
            String str7 = aVc;
            if (str7 == null) {
                str7 = "android";
            }
            sb5.append(str7);
            sb5.append("&version=");
            sb5.append(str);
            sb5.append("e");
            arrayList.add(sb5.toString());
            StringBuilder sb6 = new StringBuilder();
            sb6.append("http://");
            sb6.append(this.aVm);
            sb6.append("/linkeye-cloud/httpdns/v3/init/");
            sb6.append(str2);
            sb6.append("?app=");
            sb6.append(mAppName);
            sb6.append("&appId=");
            sb6.append(mAppId);
            sb6.append("&device=");
            String str8 = aVc;
            if (str8 == null) {
                str8 = "android";
            }
            sb6.append(str8);
            sb6.append("&version=");
            sb6.append(str);
            sb6.append("e");
            arrayList.add(sb6.toString());
            StringBuilder sb7 = new StringBuilder();
            sb7.append("http://");
            sb7.append(this.aVn);
            sb7.append("/linkeye-cloud/httpdns/v3/init/");
            sb7.append(str2);
            sb7.append("?app=");
            sb7.append(mAppName);
            sb7.append("&appId=");
            sb7.append(mAppId);
            sb7.append("&device=");
            String str9 = aVc;
            if (str9 == null) {
                str9 = "android";
            }
            sb7.append(str9);
            sb7.append("&version=");
            sb7.append(str);
            sb7.append("e");
            arrayList.add(sb7.toString());
            StringBuilder sb8 = new StringBuilder();
            sb8.append("http://");
            sb8.append(this.aVo);
            sb8.append("/linkeye-cloud/httpdns/v3/init/");
            sb8.append(str2);
            sb8.append("?app=");
            sb8.append(mAppName);
            sb8.append("&appId=");
            sb8.append(mAppId);
            sb8.append("&device=");
            String str10 = aVc;
            if (str10 == null) {
                str10 = "android";
            }
            sb8.append(str10);
            sb8.append("&version=");
            sb8.append(str);
            sb8.append("e");
            arrayList.add(sb8.toString());
        } else {
            StringBuilder sb9 = new StringBuilder();
            sb9.append("http://");
            sb9.append(this.aVl);
            sb9.append("/linkeye-cloud/httpdns/v3/init/");
            sb9.append(str2);
            sb9.append("?app=");
            sb9.append(mAppName);
            sb9.append("&appId=");
            sb9.append(mAppId);
            sb9.append("&device=");
            String str11 = aVc;
            if (str11 == null) {
                str11 = "android";
            }
            sb9.append(str11);
            sb9.append("&version=");
            sb9.append(str);
            sb9.append("e");
            arrayList.add(sb9.toString());
            StringBuilder sb10 = new StringBuilder();
            sb10.append("http://");
            sb10.append(this.aVm);
            sb10.append("/linkeye-cloud/httpdns/v3/init/");
            sb10.append(str2);
            sb10.append("?app=");
            sb10.append(mAppName);
            sb10.append("&appId=");
            sb10.append(mAppId);
            sb10.append("&device=");
            String str12 = aVc;
            if (str12 == null) {
                str12 = "android";
            }
            sb10.append(str12);
            sb10.append("&version=");
            sb10.append(str);
            sb10.append("e");
            arrayList.add(sb10.toString());
            StringBuilder sb11 = new StringBuilder();
            sb11.append("http://");
            sb11.append(this.aVn);
            sb11.append("/linkeye-cloud/httpdns/v3/init/");
            sb11.append(str2);
            sb11.append("?app=");
            sb11.append(mAppName);
            sb11.append("&appId=");
            sb11.append(mAppId);
            sb11.append("&device=");
            String str13 = aVc;
            if (str13 == null) {
                str13 = "android";
            }
            sb11.append(str13);
            sb11.append("&version=");
            sb11.append(str);
            sb11.append("e");
            arrayList.add(sb11.toString());
            StringBuilder sb12 = new StringBuilder();
            sb12.append("http://");
            sb12.append(this.aVo);
            sb12.append("/linkeye-cloud/httpdns/v3/init/");
            sb12.append(str2);
            sb12.append("?app=");
            sb12.append(mAppName);
            sb12.append("&appId=");
            sb12.append(mAppId);
            sb12.append("&device=");
            String str14 = aVc;
            if (str14 == null) {
                str14 = "android";
            }
            sb12.append(str14);
            sb12.append("&version=");
            sb12.append(str);
            sb12.append("e");
            arrayList.add(sb12.toString());
        }
        return arrayList;
    }

    public String An() {
        int i = environmentId;
        if (1 == i) {
            return "http://xdcs-collector.ximalaya.com/api/v1/realtime";
        }
        if (4 == i) {
            return "http://xdcs-collector.test.ximalaya.com/api/v1/realtime";
        }
        return 6 == i ? "http://xdcs-collector.uat.ximalaya.com/api/v1/realtime" : "http://xdcs-collector.ximalaya.com/api/v1/realtime";
    }
}
