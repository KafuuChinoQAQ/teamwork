package com.ximalaya.ting.android.host.hybrid.providerSdk.i;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.q;
import com.ximalaya.ting.android.hybridview.z;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.ximalaya.ting.android.hybridview.e.c {
    private WeakHashMap<p, a> bOM;

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        WeakHashMap<p, a> weakHashMap;
        a aVarRemove;
        super.a(pVar, jSONObject, aVar, component, str);
        if (this.bOM == null) {
            this.bOM = new WeakHashMap<>();
        }
        if (pVar.getTitleView() == null) {
            if (com.ximalaya.ting.android.hybridview.f.isDebug()) {
                com.ximalaya.ting.android.framework.g.g.fy("titleView is null!!");
            }
            aVar.b(z.g(-1L, "titleView is null!!"));
        } else {
            if (jSONObject.optBoolean("control", false)) {
                a aVar2 = this.bOM.get(pVar);
                if (aVar2 == null) {
                    a aVar3 = new a(aVar, pVar) { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.i.c.1
                        @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
                        public boolean Qi() {
                            if ((this.bOP != null ? this.bOP.get() : null) == null) {
                                return false;
                            }
                            if (this.bOO == null) {
                                return true;
                            }
                            this.bOO.b(z.ajq());
                            return true;
                        }
                    };
                    this.bOM.put(pVar, aVar3);
                    pVar.a(aVar3);
                } else {
                    aVar2.bOO = aVar;
                }
                com.ximalaya.ting.android.host.hybrid.providerSdk.b.c(aVar);
                return;
            }
            if (pVar != null && (weakHashMap = this.bOM) != null && (aVarRemove = weakHashMap.remove(pVar)) != null) {
                pVar.b(aVarRemove);
            }
            aVar.b(z.ajq());
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        WeakHashMap<p, a> weakHashMap;
        if (pVar != null && (weakHashMap = this.bOM) != null) {
            weakHashMap.remove(pVar);
        }
        super.b(pVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        WeakHashMap<p, a> weakHashMap;
        if (pVar != null && (weakHashMap = this.bOM) != null) {
            weakHashMap.remove(pVar);
        }
        super.a(pVar);
    }

    private class a extends q.a {
        com.ximalaya.ting.android.hybridview.e.d.a bOO;
        WeakReference<p> bOP;

        a(com.ximalaya.ting.android.hybridview.e.d.a aVar, p pVar) {
            this.bOO = aVar;
            this.bOP = new WeakReference<>(pVar);
        }
    }
}
