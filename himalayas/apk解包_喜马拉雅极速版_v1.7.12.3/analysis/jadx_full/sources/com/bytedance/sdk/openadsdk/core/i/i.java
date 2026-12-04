package com.bytedance.sdk.openadsdk.core.i;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.a.d.p;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.w;
import com.bytedance.sdk.openadsdk.utils.x;
import com.coloros.mcssdk.mode.Message;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class i implements Runnable {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile i e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f1752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1753b;
    private final Executor c;
    private static final AtomicLong d = new AtomicLong(0);
    private static boolean f = true;
    private static volatile boolean g = false;

    public static i a(e eVar) {
        if (e == null) {
            synchronized (i.class) {
                if (e == null) {
                    e = new i(eVar);
                }
            }
        }
        return e;
    }

    public static void a() {
        File file;
        try {
            Context contextA = n.a();
            if (Build.VERSION.SDK_INT >= 24) {
                file = new File(contextA.getDataDir(), "shared_prefs");
            } else {
                file = new File(contextA.getDatabasePath("1").getParentFile().getParentFile(), "shared_prefs");
            }
            File file2 = new File(file, "tt_sdk_settings.xml");
            if (file2.exists() && file2.isFile()) {
                String strReplace = file2.getName().replace(".xml", "");
                if (Build.VERSION.SDK_INT >= 24) {
                    contextA.deleteSharedPreferences(strReplace);
                } else {
                    contextA.getSharedPreferences(strReplace, 0).edit().clear().apply();
                    com.bytedance.sdk.openadsdk.utils.k.c(file2);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private i(e eVar) {
        this.f1752a = eVar == null ? n.h() : eVar;
        this.f1753b = n.a();
        this.c = Executors.newSingleThreadExecutor();
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            try {
                this.f1753b.registerReceiver(new a(), new IntentFilter("com.bytedance.openadsdk.settingReceiver"));
            } catch (Throwable unused) {
            }
        }
    }

    private class a extends BroadcastReceiver {
        private a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            int intExtra = intent.getIntExtra("b_msg_id", -1);
            if (intExtra == 1) {
                long longExtra = intent.getLongExtra("b_msg_time", -1L);
                if (longExtra > 0) {
                    i.d.set(longExtra);
                    return;
                }
                return;
            }
            if (intExtra == 2) {
                try {
                    if (i.this.f1752a != null) {
                        i.this.f1752a.a();
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static void b() {
        if (n.a() != null) {
            try {
                Intent intent = new Intent();
                intent.setAction("com.bytedance.openadsdk.settingReceiver");
                intent.putExtra("b_msg_id", 2);
                n.a().sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(long j) {
        if (j > 0 && n.a() != null) {
            try {
                Intent intent = new Intent();
                intent.setAction("com.bytedance.openadsdk.settingReceiver");
                intent.putExtra("b_msg_id", 1);
                intent.putExtra("b_msg_time", j);
                n.a().sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        }
    }

    public void c() {
        try {
            if (g()) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - d.get() < 600000) {
                return;
            }
            d.set(jCurrentTimeMillis);
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                a(jCurrentTimeMillis);
            }
            this.c.execute(this);
        } catch (Throwable th) {
            t.a("SdkSettingsHelper", "load sdk settings error: ", th);
        }
    }

    private boolean g() {
        return TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.h.b().d());
    }

    public static boolean d() {
        return g;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!w.a(this.f1753b)) {
            try {
                this.f1752a.a();
            } catch (Throwable unused) {
            }
        } else {
            if (g()) {
                return;
            }
            new com.bytedance.sdk.a.b.f(1, "https://is.snssdk.com/api/ad/union/sdk/settings/", a(h()), new p.a<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.i.i.1
                @Override // com.bytedance.sdk.a.d.p.a
                public void a(p<JSONObject> pVar) {
                    String strK;
                    if (pVar == null || pVar.f1294a == null) {
                        try {
                            i.this.f1752a.a();
                            return;
                        } catch (Throwable unused2) {
                            return;
                        }
                    }
                    int iOptInt = pVar.f1294a.optInt("cypher", -1);
                    JSONObject jSONObject = pVar.f1294a;
                    Map<String, String> map = null;
                    if (iOptInt == 1) {
                        strK = com.bytedance.sdk.openadsdk.core.a.b(pVar.f1294a.optString(Message.MESSAGE), com.bytedance.sdk.openadsdk.core.b.a());
                        if (!TextUtils.isEmpty(strK)) {
                            try {
                                t.b("SdkSettingsHelper", "setting data : " + strK.toString());
                                jSONObject = new JSONObject(strK);
                            } catch (Throwable th) {
                                t.a("SdkSettingsHelper", "setting data error: ", th);
                            }
                        }
                    } else if (iOptInt == 2) {
                        strK = ah.k(pVar.f1294a.optString(Message.MESSAGE));
                        if (!TextUtils.isEmpty(strK)) {
                            try {
                                t.b("SdkSettingsHelper", "setting data1 : " + strK.toString());
                                jSONObject = new JSONObject(strK);
                            } catch (Throwable th2) {
                                t.a("SdkSettingsHelper", "setting data error2: ", th2);
                            }
                        }
                    } else {
                        strK = null;
                    }
                    try {
                        if (pVar.aFQ != null) {
                            map = pVar.aFQ.h;
                        }
                        i.this.a(strK, map);
                    } catch (Throwable unused3) {
                    }
                    try {
                        if (!i.g) {
                            boolean unused4 = i.g = true;
                        }
                        i.this.f1752a.a(jSONObject);
                    } catch (Throwable unused5) {
                    }
                    com.bytedance.sdk.openadsdk.f.a.a().b();
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        i.b();
                    }
                }

                @Override // com.bytedance.sdk.a.d.p.a
                public void b(p<JSONObject> pVar) {
                    try {
                        i.this.f1752a.a();
                    } catch (Throwable unused2) {
                    }
                }
            }).setResponseOnMain(false).setShouldCache(false).build(com.bytedance.sdk.openadsdk.g.e.a(this.f1753b).d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Map<String, String> map) {
        int i = 1;
        try {
            if (!TextUtils.isEmpty(str) && map != null) {
                int iIntValue = Integer.valueOf(map.get("active-control")).intValue();
                long jLongValue = Long.valueOf(map.get("ts")).longValue();
                String str2 = map.get("pst");
                String strA = com.bytedance.sdk.openadsdk.h.g.b.a(str + iIntValue + jLongValue);
                if (strA != null && strA.equalsIgnoreCase(str2)) {
                    i = iIntValue;
                }
            }
        } catch (Throwable unused) {
        }
        j.a(i);
    }

    private JSONObject h() {
        JSONObject jSONObject = new JSONObject();
        try {
            com.bytedance.sdk.openadsdk.utils.c cVarA = com.bytedance.sdk.openadsdk.utils.d.a(this.f1753b);
            if (cVarA != null) {
                jSONObject.put("latitude", cVarA.f2310a);
                jSONObject.put("longitude", cVarA.f2311b);
            }
        } catch (Exception unused) {
        }
        try {
            int i = 1;
            jSONObject.put("ip", com.bytedance.sdk.openadsdk.utils.i.a(true));
            jSONObject.put("imei", com.bytedance.sdk.openadsdk.core.i.d(this.f1753b));
            jSONObject.put("oaid", x.a());
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("conn_type", w.b(this.f1753b));
            jSONObject.put(com.umeng.commonsdk.proguard.e.w, 1);
            jSONObject.put("oversea_version_type", 0);
            jSONObject.put(com.umeng.commonsdk.proguard.e.x, String.valueOf(Build.VERSION.RELEASE));
            jSONObject.put("sdk_version", "2.8.0.2");
            jSONObject.put("download_sdk_version", com.bytedance.sdk.openadsdk.downloadnew.a.a());
            jSONObject.put("package_name", ah.d());
            if (!ah.d(this.f1753b, ah.d())) {
                i = 2;
            }
            jSONObject.put("position", i);
            jSONObject.put("app_version", ah.f());
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put(Constants.APP_ID, com.bytedance.sdk.openadsdk.core.h.b().d());
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put("ts", jCurrentTimeMillis);
            jSONObject.put("req_sign", com.bytedance.sdk.openadsdk.utils.j.a(com.bytedance.sdk.openadsdk.core.h.b().d() != null ? com.bytedance.sdk.openadsdk.core.h.b().d().concat(String.valueOf(jCurrentTimeMillis)).concat("2.8.0.2") : ""));
            t.c("isApplicationForeground", "app_version:" + ah.f() + "，vendor:" + Build.MANUFACTURER);
        } catch (Exception unused2) {
        }
        return jSONObject;
    }

    private JSONObject a(JSONObject jSONObject) {
        return f ? ah.a(jSONObject) : jSONObject;
    }
}
