package com.ximalaya.ting.android.host.hybrid.providerSdk.notify;

import com.ximalaya.ting.android.host.util.m;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.q;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e extends com.ximalaya.ting.android.hybridview.e.c {
    private q.a bRj;

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(final p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        if (pVar == null || aVar == null) {
            return;
        }
        if ("get".equals(jSONObject.optString("mode"))) {
            if (m.cF(pVar.getActivityContext())) {
                aVar.b(z.bp(dJ(true)));
                return;
            } else {
                aVar.b(z.bp(dJ(false)));
                return;
            }
        }
        if (m.cF(pVar.getActivityContext())) {
            aVar.b(z.bp(dJ(true)));
            return;
        }
        com.ximalaya.ting.android.host.util.a.c.el(pVar.getActivityContext());
        this.bRj = new q.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.notify.e.1
            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void onResume() {
                super.onResume();
                if (m.cF(pVar.getActivityContext())) {
                    aVar.b(z.bp(e.this.dJ(true)));
                } else {
                    aVar.b(z.bp(e.this.dJ(false)));
                }
            }
        };
        pVar.a(this.bRj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject dJ(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", z);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
