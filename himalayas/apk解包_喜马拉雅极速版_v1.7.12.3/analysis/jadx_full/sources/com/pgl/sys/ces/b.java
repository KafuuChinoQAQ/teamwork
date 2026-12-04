package com.pgl.sys.ces;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.pgl.a.b.e;
import com.pgl.sys.ces.a.f;
import com.pgl.sys.ces.out.ISdkLite;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b extends Thread implements ISdkLite {
    public static boolean g = false;
    public static boolean h = false;
    private static volatile b i = null;
    private static boolean j = false;
    private static boolean l = false;
    private static Map<String, Object> m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f2962b;
    public String c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2961a = false;
    public String d = "";
    public String e = "";
    public String f = "";
    private boolean k = false;

    private b(Context context, String str) {
        this.f2962b = null;
        this.c = "";
        setName("CZL-00");
        this.f2962b = context;
        this.c = str;
    }

    public static b a() {
        return i;
    }

    public static b a(Context context, String str, int i2) {
        if (i == null) {
            synchronized (b.class) {
                if (i == null) {
                    if (context == null) {
                        context = com.pgl.sys.ces.a.a.a().getApplicationContext();
                    }
                    if (context == null) {
                        return null;
                    }
                    i = new b(context, str);
                }
                com.pgl.a.a.a.a(i2);
                e.a(context, "nms");
                a(context);
            }
        }
        return i;
    }

    private static void a(Context context) {
        synchronized (b.class) {
            if (context != null) {
                if (!j) {
                    try {
                        a.meta(101, null, com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                        a.meta(1020, null, "" + b());
                        a.meta(105, null, "" + com.pgl.sys.ces.a.a.b(context));
                        a.meta(106, null, "" + com.pgl.sys.ces.a.a.a(context));
                        a.meta(107, null, "" + com.pgl.sys.ces.a.a.c(context));
                        a.meta(108, null, "" + com.pgl.sys.ces.a.a.d(context));
                        a.meta(109, null, "" + com.pgl.sys.ces.a.a.b());
                        a.meta(110, null, "" + com.pgl.sys.ces.a.a.c());
                        j = true;
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.pgl.sys.ces.b$1] */
    public void a(String str) {
        new Thread("CZL-" + str) { // from class: com.pgl.sys.ces.b.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                d.f2970a = 0;
                d.a(b.this.f2962b);
            }
        }.start();
    }

    public static String b() {
        return a().c;
    }

    public static String c() {
        return a().e;
    }

    public static String d() {
        return a().d;
    }

    private boolean e() {
        return this.k;
    }

    private void f() {
        com.pgl.sys.a.a.a(this.f2962b, b(), new com.pgl.sys.a.a.a() { // from class: com.pgl.sys.ces.b.2
            @Override // com.pgl.sys.a.a.a
            public void a(String str) {
                boolean unused = b.l = true;
            }
        });
    }

    private boolean g() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f2962b.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null || activeNetworkInfo.isConnected();
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.pgl.sys.ces.out.ISdkLite
    public void SetRegionType(int i2) {
        com.pgl.a.a.a.a(i2);
    }

    public Object a(int i2, Object obj) {
        String strTrim;
        String string = null;
        if (i2 == 123) {
            return com.pgl.sys.ces.a.e.a(this.f2962b);
        }
        if (i2 == 121) {
            return com.pgl.sys.ces.a.c.c(this.f2962b);
        }
        if (i2 == 122) {
            return com.pgl.sys.ces.a.c.a();
        }
        if (i2 == 126) {
            return com.pgl.sys.ces.a.c.d(this.f2962b);
        }
        if (i2 == 127) {
            return com.pgl.sys.ces.a.c.a(this.f2962b);
        }
        if (i2 == 128) {
            return com.pgl.sys.ces.a.c.b(this.f2962b);
        }
        if (i2 == 120) {
            return com.pgl.sys.ces.a.b.a();
        }
        if (i2 == 124) {
            return f.b(this.f2962b);
        }
        if (i2 == 130) {
            return f.a(this.f2962b);
        }
        if (i2 == 125) {
            return f.c(this.f2962b);
        }
        if (i2 == 129) {
            return com.pgl.sys.ces.a.d.a(this.f2962b);
        }
        if (i2 == 131) {
            return com.pgl.sys.a.a.a();
        }
        if (i2 == 132) {
            reportNow((String) obj);
            return null;
        }
        if (i2 == 134) {
            return com.pgl.sys.ces.b.a.aO(this.f2962b).a();
        }
        if (i2 == 133) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, Object> entry : m.entrySet()) {
                    if (entry.getValue() == null) {
                        jSONObject.put(entry.getKey(), "");
                    } else {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
                string = jSONObject.toString();
            } catch (Throwable unused) {
            }
            strTrim = string == null ? "{}" : string.trim();
        } else {
            if (i2 != 135) {
                if (i2 != 136) {
                    return null;
                }
                try {
                    return this.f2962b.getPackageManager().getPackageInfo(this.f2962b.getPackageName(), 64).signatures[0].toByteArray();
                } catch (Throwable th) {
                    th.printStackTrace();
                    return null;
                }
            }
            String strA = c.a();
            strTrim = strA == null ? "0000000000000000000000000000000000000000" : strA.trim();
        }
        return strTrim;
    }

    @Override // com.pgl.sys.ces.out.ISdkLite
    public String debugEntry(Context context, int i2) {
        return (String) a.meta(1024768, null, null);
    }

    @Override // com.pgl.sys.ces.out.ISdkLite
    public String onEvent() {
        return com.pgl.sys.a.a.a();
    }

    @Override // com.pgl.sys.ces.out.ISdkLite
    public String pullSg() {
        return c.a();
    }

    @Override // com.pgl.sys.ces.out.ISdkLite
    public String pullVer(String str) {
        return c.a(str);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.pgl.sys.ces.b$3] */
    @Override // com.pgl.sys.ces.out.ISdkLite
    public void reportNow(final String str) {
        try {
            new Thread("CZL-LRT") { // from class: com.pgl.sys.ces.b.3
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        if (!b.h) {
                            b.this.a("RPT-S");
                        }
                        long timeInMillis = b.a().f2961a ? Calendar.getInstance().getTimeInMillis() : 0L;
                        byte[] bArr = (byte[]) a.meta(TbsListener.ErrorCode.UNLZMA_FAIURE, b.this.f2962b, str);
                        long timeInMillis2 = b.a().f2961a ? Calendar.getInstance().getTimeInMillis() : 0L;
                        if (b.a().f2961a) {
                            Log.d("CZL_Efficient", "[Efficient] report : " + (timeInMillis2 - timeInMillis));
                        }
                        if (bArr == null || bArr.length <= 0) {
                            throw new NullPointerException("NullPointerException");
                        }
                        new com.pgl.sys.ces.c.a(b.this.f2962b, b.this.d).b(1, 2, bArr);
                    } catch (Throwable unused) {
                    }
                }
            }.start();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.k = true;
        com.pgl.a.b.f.a(60000L);
        reportNow("CZL-L1st");
        while (true) {
            com.pgl.a.b.f.a(7200000L);
            if (g()) {
                reportNow("CZL-LLP");
                com.pgl.a.b.f.a(60000L);
                a("CZL-LSP");
            }
        }
    }

    @Override // com.pgl.sys.ces.out.ISdkLite
    public void setCustomInfo(HashMap<String, Object> map) {
        if (map != null) {
            m = map;
        }
    }

    @Override // com.pgl.sys.ces.out.ISdkLite
    public void setEfficientDebug(boolean z) {
        this.f2961a = z;
    }

    @Override // com.pgl.sys.ces.out.ISdkLite
    public void setParams(String str, String str2) {
        if (str != null && str.length() > 0) {
            this.e = str;
            a.meta(103, null, str);
        }
        if (str2 != null && str2.length() > 0) {
            this.f = str2;
            a.meta(104, null, str2);
        }
        a("SP1");
        f();
        if (isAlive() && e()) {
            return;
        }
        try {
            start();
        } catch (Throwable unused) {
        }
    }
}
