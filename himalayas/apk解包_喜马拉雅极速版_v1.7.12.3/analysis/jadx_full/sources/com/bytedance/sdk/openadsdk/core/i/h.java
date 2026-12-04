package com.bytedance.sdk.openadsdk.core.i;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.bytedance.sdk.a.d.p;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.w;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h implements Runnable {
    private static final AtomicBoolean d = new AtomicBoolean(false);

    @SuppressLint({"StaticFieldLeak"})
    private static volatile h e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f1748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1749b;
    private final Executor c;

    public static h a(e eVar) {
        if (e == null) {
            synchronized (h.class) {
                if (e == null) {
                    e = new h(eVar);
                }
            }
        }
        return e;
    }

    private String a(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer("https://");
        if (!TextUtils.isEmpty(str)) {
            stringBuffer.append(str);
        } else {
            stringBuffer.append("dig.bdurl.net");
        }
        stringBuffer.append("/q?host=");
        if (!TextUtils.isEmpty(str2)) {
            stringBuffer.append(str2);
        } else {
            stringBuffer.append("is.snssdk.com");
        }
        stringBuffer.append("&aid=");
        stringBuffer.append("1371");
        return stringBuffer.toString();
    }

    private h(e eVar) {
        this.f1748a = eVar == null ? n.h() : eVar;
        this.f1749b = n.a();
        this.c = Executors.newSingleThreadExecutor();
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            try {
                this.f1749b.registerReceiver(new a(), new IntentFilter("com.bytedance.openadsdk.dnsSettingReceiver"));
            } catch (Throwable unused) {
            }
        }
    }

    private class a extends BroadcastReceiver {
        private a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && intent.getIntExtra("b_msg_id", -1) == 1) {
                String stringExtra = intent.getStringExtra("b_msg_data");
                if (TextUtils.isEmpty(stringExtra)) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(stringExtra);
                    if (h.this.f1748a != null) {
                        h.this.f1748a.a(jSONObject);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str) || n.a() == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("com.bytedance.openadsdk.dnsSettingReceiver");
            intent.putExtra("b_msg_id", 1);
            intent.putExtra("b_msg_data", str);
            n.a().sendBroadcast(intent);
        } catch (Throwable unused) {
        }
    }

    public void a() {
        try {
            if (d.getAndSet(true)) {
                return;
            }
            this.c.execute(this);
        } catch (Throwable th) {
            t.a("SdkDnsHelper", "load sdk dns settings error: ", th);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!w.a(this.f1749b)) {
            try {
                this.f1748a.a();
                d.set(false);
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        new com.bytedance.sdk.a.b.f(0, a(null, null), (String) null, new p.a<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.i.h.1
            @Override // com.bytedance.sdk.a.d.p.a
            public void a(p<JSONObject> pVar) {
                h.d.set(false);
                if (pVar == null || pVar.f1294a == null) {
                    try {
                        h.this.f1748a.a();
                        return;
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                JSONObject jSONObject = pVar.f1294a;
                try {
                    h.this.f1748a.a(jSONObject);
                } catch (Throwable unused3) {
                }
                if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                    h.a(jSONObject.toString());
                }
            }

            @Override // com.bytedance.sdk.a.d.p.a
            public void b(p<JSONObject> pVar) {
                h.d.set(false);
                try {
                    h.this.f1748a.a();
                } catch (Throwable unused2) {
                }
            }
        }).setResponseOnMain(false).setShouldCache(false).build(com.bytedance.sdk.openadsdk.g.e.a(this.f1749b).d());
    }
}
