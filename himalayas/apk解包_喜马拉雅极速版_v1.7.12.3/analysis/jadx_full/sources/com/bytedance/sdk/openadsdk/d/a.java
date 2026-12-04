package com.bytedance.sdk.openadsdk.d;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.t;
import com.coloros.mcssdk.mode.Message;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f1968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f1969b;
    private final Map<String, com.bytedance.sdk.openadsdk.downloadnew.core.b> c = new HashMap();

    private a(b bVar, k kVar) {
        this.f1969b = bVar;
        this.f1968a = kVar;
    }

    public static a a(b bVar, k kVar) {
        return new a(bVar, kVar);
    }

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void a() {
        for (com.bytedance.sdk.openadsdk.downloadnew.core.b bVar : this.c.values()) {
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void b() {
        for (com.bytedance.sdk.openadsdk.downloadnew.core.b bVar : this.c.values()) {
            if (bVar != null) {
                bVar.c();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void c() {
        b();
        for (com.bytedance.sdk.openadsdk.downloadnew.core.b bVar : this.c.values()) {
            if (bVar != null) {
                bVar.d();
            }
        }
        this.c.clear();
    }

    private k a(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        k kVar = new k();
        kVar.a(jSONObject);
        if (!TextUtils.isEmpty(str)) {
            kVar.i(str);
        }
        if (this.f1968a == null) {
            return kVar;
        }
        String strB = kVar.K() != null ? kVar.K().b() : null;
        if (TextUtils.isEmpty(strB)) {
            return this.f1968a;
        }
        return (this.f1968a.K() == null || !strB.equals(this.f1968a.K().b())) ? kVar : this.f1968a;
    }

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void a(Context context, JSONObject jSONObject, String str, int i, boolean z) {
        JSONObject jSONObjectOptJSONObject;
        if (context == null || jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        a(context, a(jSONObjectOptJSONObject, str), jSONObjectOptJSONObject, i, z);
    }

    private void a(Context context, k kVar, JSONObject jSONObject, int i, boolean z) {
        if (context == null || kVar == null || kVar.K() == null || jSONObject == null || this.f1969b == null || this.c.get(kVar.K().b()) != null) {
            return;
        }
        String strA = ah.a(i);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        this.c.put(kVar.K().b(), a(context, kVar, jSONObject, strA, z));
    }

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void a(Context context, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (context == null || jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        a(context, a(jSONObjectOptJSONObject, (String) null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(Context context, k kVar) {
        if (context == 0 || kVar == null || kVar.K() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.downloadnew.core.b bVar = this.c.get(kVar.K().b());
        if (bVar != null) {
            bVar.h();
        }
        if (context instanceof com.bytedance.sdk.openadsdk.core.video.b.b) {
            ((com.bytedance.sdk.openadsdk.core.video.b.b) context).N();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        a(a(jSONObjectOptJSONObject, (String) null), jSONObjectOptJSONObject);
    }

    private void a(k kVar, JSONObject jSONObject) {
        if (this.f1969b == null || kVar == null || kVar.K() == null) {
            return;
        }
        String strB = kVar.K().b();
        if (this.c.containsKey(strB)) {
            this.c.remove(strB);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(Message.MESSAGE, "success");
                jSONObject2.put("status", "unsubscribed");
                jSONObject2.put("appad", jSONObject);
                this.f1969b.a("app_ad_event", jSONObject2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void b(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || this.f1969b == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.downloadnew.core.b bVar = this.c.get(a(jSONObjectOptJSONObject, (String) null).K().b());
        if (bVar != null) {
            bVar.g();
        }
    }

    private com.bytedance.sdk.openadsdk.downloadnew.core.b a(final Context context, final k kVar, final JSONObject jSONObject, String str, final boolean z) {
        com.bytedance.sdk.openadsdk.downloadnew.core.b bVarB = com.bytedance.sdk.openadsdk.downloadnew.a.b(context, kVar, str);
        bVarB.a(new TTAppDownloadListener() { // from class: com.bytedance.sdk.openadsdk.d.a.1
            @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
            public void onIdle() {
                a("status", "idle");
            }

            @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
            public void onDownloadActive(long j, long j2, String str2, String str3) {
                a("status", "download_active", "total_bytes", String.valueOf(j), "current_bytes", String.valueOf(j2));
            }

            @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
            public void onDownloadPaused(long j, long j2, String str2, String str3) {
                a("status", "download_paused", "total_bytes", String.valueOf(j), "current_bytes", String.valueOf(j2));
            }

            @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
            public void onDownloadFailed(long j, long j2, String str2, String str3) {
                a("status", "download_failed", "total_bytes", String.valueOf(j), "current_bytes", String.valueOf(j2));
            }

            @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
            public void onDownloadFinished(long j, String str2, String str3) {
                a("status", "download_finished", "total_bytes", String.valueOf(j), "current_bytes", String.valueOf(j));
            }

            @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
            public void onInstalled(String str2, String str3) {
                a("status", "installed");
            }

            private void a(String... strArr) {
                if (strArr == null || strArr.length % 2 != 0) {
                    return;
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(Message.MESSAGE, "success");
                    jSONObject2.put("appad", jSONObject);
                    for (int i = 0; i < strArr.length; i += 2) {
                        jSONObject2.put(strArr[i], strArr[i + 1]);
                    }
                    a.this.f1969b.a("app_ad_event", jSONObject2);
                } catch (JSONException unused) {
                    t.b("JsAppAdDownloadManager", "JSONException");
                }
            }
        }, false);
        bVarB.a(new com.bytedance.sdk.openadsdk.downloadnew.core.b.a() { // from class: com.bytedance.sdk.openadsdk.d.a.2
        });
        bVarB.a(3, new com.bytedance.sdk.openadsdk.downloadnew.core.a.InterfaceC0068a() { // from class: com.bytedance.sdk.openadsdk.d.a.3
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code duplicated, block: B:31:0x0053  */
            @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a.InterfaceC0068a
            public boolean a(int i, k kVar2, String str2, String str3, Object obj) {
                if (i != 3 || kVar2 == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                    return true;
                }
                if (z) {
                    if (!str3.equals("click_start")) {
                        return true;
                    }
                    com.bytedance.sdk.openadsdk.c.d.a(context, kVar, str2, "click_start_detail", (JSONObject) null);
                    return false;
                }
                switch (str3) {
                    case "click_start_detail":
                    case "click_start":
                    case "click_pause":
                    case "click_continue":
                    case "click_open":
                        return false;
                    default:
                        return true;
                }
            }
        });
        return bVarB;
    }
}
