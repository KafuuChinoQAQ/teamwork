package com.ximalaya.ting.android.host.hybrid.providerSdk.b;

import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(final p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) throws Throwable {
        super.a(pVar, jSONObject, aVar, component, str);
        if (pVar != null) {
            com.ximalaya.ting.android.host.manager.statistic.j.a(pVar.getActivityContext(), new com.ximalaya.ting.android.host.manager.statistic.j.b() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.b.e.1
                @Override // com.ximalaya.ting.android.host.manager.statistic.j.b
                public void gv(String str2) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("onDayListenTime", TextUtils.isEmpty(str2) ? "" : new JSONObject(str2));
                        try {
                            jSONObject2.put("dailyListeningTask", com.ximalaya.ting.android.host.c.p.RD().cX(pVar.getActivityContext()));
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        com.ximalaya.ting.android.host.c.e.log("JSSKD收听时长==" + jSONObject2);
                        aVar.b(z.bp(jSONObject2));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            });
        }
    }
}
