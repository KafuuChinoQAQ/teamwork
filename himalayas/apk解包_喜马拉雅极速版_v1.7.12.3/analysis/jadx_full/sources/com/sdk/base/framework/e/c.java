package com.sdk.base.framework.e;

import com.sdk.base.framework.b.m;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class c extends com.sdk.base.framework.c.b<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private /* synthetic */ a f3035a;

    c(a aVar) {
        this.f3035a = aVar;
    }

    @Override // com.sdk.base.framework.c.b
    public final void a(int i, Object obj) {
        a aVar = this.f3035a;
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        aVar.a(i, 302002, sb.toString());
        com.sdk.base.framework.g.h.a.a(this.f3035a.f3033a);
    }

    @Override // com.sdk.base.framework.c.b
    public final void a(m<String> mVar) {
        int i;
        try {
            JSONObject jSONObject = new JSONObject(mVar == null ? "" : mVar.b());
            int iOptInt = jSONObject.optInt("code");
            try {
                String strOptString = jSONObject.optString("msg");
                int iOptInt2 = jSONObject.optInt("status");
                String strOptString2 = jSONObject.optString("obj");
                String strOptString3 = jSONObject.optString("seq");
                if (com.sdk.base.framework.b.a.c.a(strOptString).booleanValue() && com.sdk.base.framework.b.a.c.a(strOptString3).booleanValue() && com.sdk.base.framework.b.a.c.a(strOptString2).booleanValue()) {
                    this.f3035a.a(1, "服务端数据格式出错", 302003, null, com.sdk.base.framework.g.g.b.b().a());
                    com.sdk.base.framework.b.a.c.b(a.d, "返回数据为空", Boolean.valueOf(a.e));
                } else {
                    this.f3035a.a(iOptInt, strOptString, iOptInt2, strOptString2, strOptString3);
                    com.sdk.base.framework.g.h.a.a(this.f3035a.f3033a);
                }
            } catch (Throwable th) {
                th = th;
                i = iOptInt;
                com.sdk.base.framework.g.g.b.c(th.toString());
                this.f3035a.a(i, "服务端数据格式出错", 302003, null, com.sdk.base.framework.g.g.b.b().a());
                com.sdk.base.framework.b.a.c.b(a.d, "返回数据解析异常：" + th.toString(), Boolean.valueOf(a.e));
            }
        } catch (Throwable th2) {
            th = th2;
            i = 1;
        }
    }
}
