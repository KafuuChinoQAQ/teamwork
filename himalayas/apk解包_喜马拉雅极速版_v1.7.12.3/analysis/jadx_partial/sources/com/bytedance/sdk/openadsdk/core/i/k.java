package com.bytedance.sdk.openadsdk.core.i;

import android.text.TextUtils;
import com.bytedance.sdk.a.d.q;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ad;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f1758b;

    @Override // com.bytedance.sdk.openadsdk.core.i.e
    public void a() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            this.f1757a = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_dns_settings", "dnsinfo", "");
            c();
        } else {
            this.f1757a = e().b("dnsinfo", "");
            c();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.i.e
    public void a(JSONObject jSONObject) {
        this.f1758b = c.a(jSONObject);
        c cVar = this.f1758b;
        if (cVar != null) {
            this.f1757a = cVar.c().toString();
        }
        d();
    }

    private void c() {
        if (TextUtils.isEmpty(this.f1757a)) {
            return;
        }
        try {
            this.f1758b = c.a(new JSONObject(this.f1757a));
        } catch (Exception unused) {
        }
    }

    private void d() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            if (TextUtils.isEmpty(this.f1757a)) {
                return;
            }
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_dns_settings", "dnsinfo", this.f1757a);
        } else {
            ad adVarE = e();
            if (TextUtils.isEmpty(this.f1757a)) {
                return;
            }
            adVarE.a("dnsinfo", this.f1757a);
        }
    }

    private ad e() {
        return ad.a("tt_dns_settings", n.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        d dVar = null;
        c cVar = this.f1758b;
        if (cVar != null && cVar.f1741b != null) {
            dVar = this.f1758b.f1741b.get(str);
        }
        if (dVar == null) {
            if (str.equals("is.snssdk.com")) {
                h.a(this).a();
            }
            return str;
        }
        if (dVar.d()) {
            h.a(this).a();
            return str;
        }
        String strE = dVar.e();
        if (TextUtils.isEmpty(strE)) {
            h.a(this).a();
        } else {
            a(dVar, System.currentTimeMillis() - jCurrentTimeMillis);
        }
        return strE;
    }

    private void a(d dVar, long j) {
        if (dVar == null || dVar.g() || TextUtils.isEmpty(dVar.a())) {
            return;
        }
        dVar.a(true);
        com.bytedance.sdk.openadsdk.f.a.a aVar = new com.bytedance.sdk.openadsdk.f.a.a();
        aVar.a("dns_resolution_time");
        aVar.a("dns_host", dVar.a());
        aVar.a("dns_duration", Long.valueOf(j));
        com.bytedance.sdk.openadsdk.f.a.a().a(aVar);
    }

    public void b() {
        com.bytedance.sdk.openadsdk.g.e.a(n.a()).a(new q() { // from class: com.bytedance.sdk.openadsdk.core.i.k.1
            @Override // com.bytedance.sdk.a.d.q
            public String a(String str) {
                return k.this.a(str);
            }
        });
    }
}
