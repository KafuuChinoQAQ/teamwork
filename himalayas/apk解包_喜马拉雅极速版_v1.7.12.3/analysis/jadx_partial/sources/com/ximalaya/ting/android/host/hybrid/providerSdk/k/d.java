package com.ximalaya.ting.android.host.hybrid.providerSdk.k;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.q;
import com.ximalaya.ting.android.hybridview.z;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d extends com.ximalaya.ting.android.hybridview.e.c {
    private WeakHashMap<p, a> bRm = new WeakHashMap<>();

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        a aVarRemove = this.bRm.remove(pVar);
        if (aVarRemove != null) {
            aVarRemove.a(aVar);
        } else {
            a aVar2 = new a(aVar);
            pVar.a(aVar2);
            this.bRm.put(pVar, aVar2);
        }
        com.ximalaya.ting.android.host.hybrid.providerSdk.b.c(aVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        a aVarRemove = this.bRm.remove(pVar);
        if (aVarRemove != null) {
            aVarRemove.a((com.ximalaya.ting.android.hybridview.e.d.a) null);
        }
        super.a(pVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        a aVarRemove = this.bRm.remove(pVar);
        if (aVarRemove != null) {
            aVarRemove.a((com.ximalaya.ting.android.hybridview.e.d.a) null);
        }
        super.b(pVar);
    }

    class a extends q.a {
        com.ximalaya.ting.android.hybridview.e.d.a bOO;

        public void a(com.ximalaya.ting.android.hybridview.e.d.a aVar) {
            this.bOO = aVar;
        }

        public a(com.ximalaya.ting.android.hybridview.e.d.a aVar) {
            this.bOO = aVar;
        }

        @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
        public void onResume() {
            com.ximalaya.ting.android.hybridview.e.d.a aVar = this.bOO;
            if (aVar != null) {
                aVar.b(z.ajq());
            }
        }

        @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
        public void dK(boolean z) {
            if (this.bOO == null || !z) {
                return;
            }
            com.ximalaya.ting.android.xmutil.d.e("HybridFragment", "PageResumeAction call");
            this.bOO.b(z.ajq());
        }
    }
}
