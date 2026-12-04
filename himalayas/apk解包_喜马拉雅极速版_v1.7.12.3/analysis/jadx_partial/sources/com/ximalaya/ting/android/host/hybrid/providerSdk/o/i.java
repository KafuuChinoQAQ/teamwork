package com.ximalaya.ting.android.host.hybrid.providerSdk.o;

import android.content.res.Configuration;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.q;
import com.ximalaya.ting.android.hybridview.z;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class i extends com.ximalaya.ting.android.hybridview.e.c {
    private WeakHashMap<com.ximalaya.ting.android.hybridview.l, a> bOM;

    @Override // com.ximalaya.ting.android.hybridview.e.c
    protected boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(com.ximalaya.ting.android.hybridview.p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        WeakHashMap<com.ximalaya.ting.android.hybridview.l, a> weakHashMap;
        a aVarRemove;
        super.a(pVar, jSONObject, aVar, component, str);
        if (this.bOM == null) {
            this.bOM = new WeakHashMap<>();
        }
        if (!jSONObject.optBoolean("disable", false)) {
            if (pVar.getActivityContext() == null || pVar.getActivityContext().getResources() == null || pVar.getActivityContext().getResources().getConfiguration() == null) {
                return;
            }
            int i = pVar.getActivityContext().getResources().getConfiguration().orientation;
            a aVar2 = this.bOM.get(pVar);
            if (aVar2 == null) {
                a aVar3 = new a(aVar, pVar, i);
                this.bOM.put(pVar, aVar3);
                pVar.a(aVar3);
                return;
            } else {
                aVar2.bOO = aVar;
                aVar2.orientation = i;
                return;
            }
        }
        if (pVar != null && (weakHashMap = this.bOM) != null && (aVarRemove = weakHashMap.remove(pVar)) != null) {
            pVar.b(aVarRemove);
        }
        aVar.b(z.ajq());
    }

    class a extends q.a {
        com.ximalaya.ting.android.hybridview.e.d.a bOO;
        WeakReference<com.ximalaya.ting.android.hybridview.l> bOP;
        int orientation;

        a(com.ximalaya.ting.android.hybridview.e.d.a aVar, com.ximalaya.ting.android.hybridview.l lVar, int i) {
            this.bOO = aVar;
            this.bOP = new WeakReference<>(lVar);
            this.orientation = i;
        }

        @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
        public void onConfigurationChanged(Configuration configuration) {
            int i;
            if (this.bOP.get() == null || (i = configuration.orientation) == this.orientation) {
                return;
            }
            this.orientation = i;
            this.bOO.b(i.this.kc(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public z kc(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (i == 1) {
                jSONObject.put("orientation", "portrait");
            } else {
                jSONObject.put("orientation", "landscape");
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return z.bp(jSONObject);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(com.ximalaya.ting.android.hybridview.p pVar) {
        WeakHashMap<com.ximalaya.ting.android.hybridview.l, a> weakHashMap;
        if (pVar != null && (weakHashMap = this.bOM) != null) {
            weakHashMap.remove(pVar);
        }
        super.b(pVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(com.ximalaya.ting.android.hybridview.p pVar) {
        WeakHashMap<com.ximalaya.ting.android.hybridview.l, a> weakHashMap;
        if (pVar != null && (weakHashMap = this.bOM) != null) {
            weakHashMap.remove(pVar);
        }
        super.a(pVar);
    }
}
