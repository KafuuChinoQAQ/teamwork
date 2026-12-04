package com.ximalaya.ting.android.hybridview.e;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.l;
import com.ximalaya.ting.android.hybridview.p;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends d {
    protected abstract boolean PE();

    public void a(p pVar) {
    }

    public void a(p pVar, JSONObject jSONObject, d.a aVar, Component component, String str) {
    }

    public void b(p pVar) {
    }

    @Override // com.ximalaya.ting.android.hybridview.e.d
    public void a(l lVar, JSONObject jSONObject, d.a aVar, String str) {
        super.a(lVar, jSONObject, aVar, str);
        if (lVar instanceof p) {
            p pVar = (p) lVar;
            a(pVar, jSONObject, aVar, pVar.getComp(), pVar.getCompPage());
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.e.d, com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
    public void a(l lVar) {
        a((p) lVar);
        super.a(lVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.d, com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
    public void b(l lVar) {
        b((p) lVar);
        super.b(lVar);
    }
}
