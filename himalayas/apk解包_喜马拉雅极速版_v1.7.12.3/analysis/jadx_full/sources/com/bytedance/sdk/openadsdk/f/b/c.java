package com.bytedance.sdk.openadsdk.f.b;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.c.i;
import com.bytedance.sdk.openadsdk.core.i.j;
import com.bytedance.sdk.openadsdk.core.n;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c implements com.bytedance.sdk.openadsdk.f.b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a> f2065b = Collections.synchronizedList(new LinkedList());
    private final ExecutorService c = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f2064a = b.a();

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void a() {
        this.c.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.f.b.c.1
            @Override // java.lang.Runnable
            public void run() {
                List<a> listD = c.this.f2064a.d();
                if (listD != null) {
                    c.this.f2065b.addAll(listD);
                }
                c.this.f2064a.c();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void a(com.bytedance.sdk.openadsdk.f.a.b bVar) {
        a(bVar, false);
    }

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void a(com.bytedance.sdk.openadsdk.f.a.b bVar, boolean z) {
        if (bVar == null || !j.a()) {
            return;
        }
        a aVar = new a(UUID.randomUUID().toString(), bVar.a());
        if (z) {
            n.e().a(aVar);
        } else {
            n.d().a(aVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void b() {
        ExecutorService executorService = this.c;
        if (executorService != null) {
            executorService.shutdownNow();
        }
    }

    public static class a implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final JSONObject f2068b;

        public a(String str, JSONObject jSONObject) {
            this.f2067a = str;
            this.f2068b = jSONObject;
        }

        public static a a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("localId", null);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT);
                if (!TextUtils.isEmpty(strOptString) && jSONObjectOptJSONObject != null) {
                    return new a(strOptString, jSONObjectOptJSONObject);
                }
            } catch (Throwable unused) {
            }
            return null;
        }

        public String a() {
            if (TextUtils.isEmpty(this.f2067a) || this.f2068b == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("localId", this.f2067a);
                jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT, this.f2068b);
            } catch (Throwable unused) {
            }
            return jSONObject.toString();
        }

        @Override // com.bytedance.sdk.openadsdk.c.i
        public String b() {
            return this.f2067a;
        }
    }

    public static com.bytedance.sdk.openadsdk.f.b.a c() {
        return e.c();
    }
}
