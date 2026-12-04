package com.bytedance.sdk.a.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Address;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.a.c.f;
import com.bytedance.sdk.a.d.h;
import com.bytedance.sdk.a.d.p;
import com.bytedance.sdk.a.e.d;
import com.bytedance.sdk.a.e.g;
import com.bytedance.sdk.a.e.i;
import com.bytedance.sdk.a.e.j;
import com.vivo.push.util.VivoPushException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a implements com.bytedance.sdk.a.c.a, j.a {
    private static a aEC;
    private final boolean c;
    private final Context j;
    private volatile boolean d = false;
    private boolean e = true;
    private boolean f = false;
    private long g = 0;
    private long h = 0;
    private AtomicBoolean aED = new AtomicBoolean(false);
    private volatile boolean k = false;
    final j aEE = new j(Looper.getMainLooper(), this);

    public static a at(Context context) {
        a aVar;
        synchronized (a.class) {
            if (aEC == null) {
                aEC = new a(context.getApplicationContext(), g.b(context));
                com.bytedance.sdk.a.a.a(aEC);
            }
            aVar = aEC;
        }
        return aVar;
    }

    private a(Context context, boolean z) {
        this.j = context;
        this.c = z;
    }

    public void a() {
        a(false);
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [com.bytedance.sdk.a.a.a$1] */
    public synchronized void a(boolean z) {
        if (this.c) {
            d(z);
        } else if (this.g <= 0) {
            try {
                new Thread("LoadDomainConfig4Other-Thread") { // from class: com.bytedance.sdk.a.a.a.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        a.this.b();
                    }
                }.start();
            } catch (Throwable unused) {
            }
        }
    }

    public static void b(Context context) {
        a aVar = aEC;
        if (aVar != null) {
            if (g.b(context)) {
                aVar.a(true);
            } else {
                aVar.a();
            }
        }
    }

    synchronized void b() {
        if (System.currentTimeMillis() - this.g > 3600000) {
            this.g = System.currentTimeMillis();
            try {
                if (f.uW().uY() != null) {
                    f.uW().uY().b();
                }
            } catch (Exception unused) {
            }
        }
    }

    private void d(boolean z) {
        if (this.f) {
            return;
        }
        if (this.e) {
            this.e = false;
            this.g = 0L;
            this.h = 0L;
        }
        long j = z ? 10800000L : 43200000L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.g <= j || jCurrentTimeMillis - this.h <= 120000) {
            return;
        }
        boolean zA = com.bytedance.sdk.a.e.f.a(this.j);
        if (!this.k || zA) {
            b(zA);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.sdk.a.a.a$2] */
    public boolean b(final boolean z) {
        d.b("TNCManager", "doRefresh: updating state" + this.aED.get());
        if (!this.aED.compareAndSet(false, true)) {
            d.b("TNCManager", "doRefresh, already running");
            return false;
        }
        if (z) {
            this.h = System.currentTimeMillis();
        }
        new Thread("AppConfigThread") { // from class: com.bytedance.sdk.a.a.a.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                a.this.c(z);
            }
        }.start();
        return true;
    }

    @Override // com.bytedance.sdk.a.e.j.a
    public void a(Message message) {
        switch (message.what) {
            case 101:
                this.f = false;
                this.g = System.currentTimeMillis();
                d.b("TNCManager", "doRefresh, succ");
                if (this.e) {
                    a();
                }
                this.aED.set(false);
                break;
            case 102:
                this.f = false;
                if (this.e) {
                    a();
                }
                d.b("TNCManager", "doRefresh, error");
                this.aED.set(false);
                break;
        }
    }

    public synchronized void c() {
        if (this.k) {
            return;
        }
        this.k = true;
        long j = this.j.getSharedPreferences("ss_app_config", 0).getLong("last_refresh_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j > jCurrentTimeMillis) {
            j = jCurrentTimeMillis;
        }
        this.g = j;
        if (f.uW().uY() != null) {
            f.uW().uY().a();
        }
    }

    @Override // com.bytedance.sdk.a.c.a
    public String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            try {
                return f.uW().a(str);
            } catch (Throwable unused) {
                return str;
            }
        }
        try {
            if (this.c) {
                c();
            } else {
                b();
            }
            return f.uW().a(str);
        } catch (Throwable unused2) {
            return str;
        }
    }

    void c(boolean z) {
        d.b("TNCManager", "doRefresh, actual request");
        c();
        this.f = true;
        if (!z) {
            this.aEE.sendEmptyMessage(102);
            return;
        }
        try {
            e();
        } catch (Exception unused) {
            this.aED.set(false);
        }
    }

    public String[] d() {
        String[] strArrF = com.bytedance.sdk.a.a.uO().f();
        return (strArrF == null || strArrF.length <= 0) ? new String[0] : strArrF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean aG(Object obj) throws Exception {
        JSONObject jSONObject;
        if (obj instanceof String) {
            String str = (String) obj;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            jSONObject = new JSONObject(str);
            if (!"success".equals(jSONObject.getString(com.coloros.mcssdk.mode.Message.MESSAGE))) {
                return false;
            }
        } else {
            jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        }
        if (jSONObject == null) {
            return false;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        synchronized (this) {
            SharedPreferences.Editor editorEdit = this.j.getSharedPreferences("ss_app_config", 0).edit();
            editorEdit.putLong("last_refresh_time", System.currentTimeMillis());
            editorEdit.apply();
        }
        if (f.uW().uY() == null) {
            return true;
        }
        f.uW().uY().a(jSONObject2);
        return true;
    }

    private boolean e() {
        String[] strArrD = d();
        if (strArrD == null || strArrD.length == 0) {
            return false;
        }
        a(0);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final int i) {
        String[] strArrD = d();
        if (strArrD == null || strArrD.length <= i) {
            b(102);
            return;
        }
        String str = strArrD[i];
        if (TextUtils.isEmpty(str)) {
            b(102);
            return;
        }
        try {
            String strB = b(str);
            if (TextUtils.isEmpty(strB)) {
                b(102);
            } else {
                new com.bytedance.sdk.a.b.f(0, strB, new JSONObject(), new p.a<JSONObject>() { // from class: com.bytedance.sdk.a.a.a.3
                    @Override // com.bytedance.sdk.a.d.p.a
                    public void a(p<JSONObject> pVar) {
                        JSONObject jSONObject = pVar.f1294a;
                        if (jSONObject == null) {
                            a.this.a(i + 1);
                            return;
                        }
                        String string = null;
                        try {
                            string = jSONObject.getString(com.coloros.mcssdk.mode.Message.MESSAGE);
                        } catch (Exception unused) {
                        }
                        if (!"success".equals(string)) {
                            a.this.a(i + 1);
                            return;
                        }
                        try {
                            if (a.this.aG(jSONObject)) {
                                a.this.b(101);
                            } else {
                                a.this.a(i + 1);
                            }
                        } catch (Exception unused2) {
                        }
                    }

                    @Override // com.bytedance.sdk.a.d.p.a
                    public void b(p<JSONObject> pVar) {
                        a.this.a(i + 1);
                    }
                }).setRetryPolicy(new h().fh(VivoPushException.REASON_CODE_ACCESS).fi(0)).build(com.bytedance.sdk.a.a.as(this.j));
            }
        } catch (Throwable th) {
            d.b("AppConfig", "try app config exception: " + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        j jVar = this.aEE;
        if (jVar != null) {
            jVar.sendEmptyMessage(i);
        }
    }

    private String b(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Address addressA = com.bytedance.sdk.a.a.uO().a(this.j);
        i iVar = new i("https://" + str + "/get_domains/v4/");
        if (addressA != null && addressA.hasLatitude() && addressA.hasLongitude()) {
            iVar.a("latitude", addressA.getLatitude());
            iVar.a("longitude", addressA.getLongitude());
            String locality = addressA.getLocality();
            if (!TextUtils.isEmpty(locality)) {
                iVar.a("city", Uri.encode(locality));
            }
        }
        if (this.d) {
            iVar.a("force", 1);
        }
        try {
            if (Build.VERSION.SDK_INT < 21) {
                str2 = Build.CPU_ABI;
            } else {
                str2 = Build.SUPPORTED_ABIS[0];
            }
            iVar.a("abi", str2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        iVar.a("aid", com.bytedance.sdk.a.a.uO().a());
        iVar.a("device_platform", com.bytedance.sdk.a.a.uO().c());
        iVar.a("channel", com.bytedance.sdk.a.a.uO().b());
        iVar.a("version_code", com.bytedance.sdk.a.a.uO().d());
        iVar.a("device_id", com.bytedance.sdk.a.a.uO().e());
        return iVar.toString();
    }
}
