package com.ximalaya.ting.android.hybridview.e;

import com.ximalaya.ting.android.hybridview.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends a {
    protected final a cHP;

    public b(a aVar) {
        this.cHP = aVar;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.a
    public void b(String str, d dVar) {
        this.cHP.b(str, dVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.a
    public void c(String str, Class<? extends d> cls) {
        this.cHP.c(str, cls);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.a
    public void a(String str, d dVar, String str2) {
        this.cHP.a(str, dVar, str2);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.a
    public void a(String str, d dVar) {
        this.cHP.a(str, dVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.a
    public void a(l lVar, String str, JSONObject jSONObject, String str2, d.a aVar) {
        this.cHP.a(lVar, str, jSONObject, str2, aVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.a
    public d kQ(String str) {
        return this.cHP.kQ(str);
    }
}
