package com.bytedance.sdk.openadsdk.h.e;

import com.bytedance.sdk.openadsdk.h.i;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g extends a {
    private com.bytedance.sdk.a.d.b c;

    @Override // com.bytedance.sdk.openadsdk.h.e.a
    public String e() {
        return "http/1.1";
    }

    public g(com.bytedance.sdk.a.d.b bVar, f fVar) {
        this.c = bVar;
        this.f2147a = new ArrayList();
        for (int i = 0; i < this.c.uZ().size(); i++) {
            com.bytedance.sdk.a.d.a aVar = this.c.uZ().get(i);
            if (aVar != null) {
                this.f2147a.add(new i.b(aVar.getName(), aVar.getValue()));
            }
        }
        this.f2148b = fVar;
    }

    @Override // com.bytedance.sdk.openadsdk.h.e.a
    public int a() {
        return this.c.getStatusCode();
    }

    @Override // com.bytedance.sdk.openadsdk.h.e.a
    public boolean b() {
        return this.c.getStatusCode() >= 200 && this.c.getStatusCode() < 300;
    }

    @Override // com.bytedance.sdk.openadsdk.h.e.a
    public String a(String str, String str2) {
        return a(str) != null ? a(str).f2188b : str2;
    }

    @Override // com.bytedance.sdk.openadsdk.h.e.a
    public List<i.b> c() {
        return this.f2147a;
    }

    @Override // com.bytedance.sdk.openadsdk.h.e.a
    public InputStream d() {
        return this.c.getContent();
    }

    @Override // com.bytedance.sdk.openadsdk.h.e.a
    public String f() {
        return a(this.c.getStatusCode());
    }
}
