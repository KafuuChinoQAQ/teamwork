package com.ximalaya.ting.android.host.hybrid.provider.k;

import com.ximalaya.ting.android.host.hybridviewmodule.HybridViewApplication;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.e.d;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        HashMap map = new HashMap();
        map.put("compid", component.getID());
        map.put("pageid", str);
        map.put("compv", component.getVersion());
        map.put("jsv", com.ximalaya.ting.android.hybridview.b.aiR());
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY, jSONObject.optString(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY));
        map.put("runloop", jSONObject.optString("runloop"));
        map.put("note", jSONObject.optString("note"));
        HybridViewApplication.QL().k("jsevent", map);
        aVar.b(z.ajq());
    }
}
