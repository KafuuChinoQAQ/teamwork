package com.ximalaya.ting.android.host.hybrid.providerSdk.o;

import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.z;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.ximalaya.ting.android.hybridview.e.c {
    private com.ximalaya.ting.android.host.view.datepicker.b.f bRD;

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(com.ximalaya.ting.android.hybridview.p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString = jSONObject.optString("selectedKey");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
        if (strOptString == null || jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            aVar.b(z.g(-1L, "params error"));
            return;
        }
        com.ximalaya.ting.android.host.view.datepicker.b.f fVar = this.bRD;
        if (fVar != null && fVar.isShowing()) {
            this.bRD.dismiss();
            this.bRD = null;
        }
        final HashMap map = new HashMap(jSONArrayOptJSONArray.length());
        final ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
        int i = 0;
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject != null) {
                String strOptString2 = jSONObjectOptJSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.KEY);
                String strOptString3 = jSONObjectOptJSONObject.optString("value");
                if (TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
                    aVar.b(z.g(-1L, "key and value can not be null"));
                    return;
                }
                map.put(strOptString2, strOptString3);
                arrayList.add(strOptString2);
                if (strOptString2 != null && strOptString2.equals(strOptString)) {
                    i = i2;
                }
            } else {
                aVar.b(z.g(-1L, "options must be object"));
                return;
            }
        }
        com.ximalaya.ting.android.host.view.datepicker.b.f.a aVar2 = new com.ximalaya.ting.android.host.view.datepicker.b.f.a(pVar.getActivityContext());
        aVar2.aq(arrayList).lr(i).lp(pVar.getActivityContext().getResources().getColor(com.ximalaya.ting.android.host.a.b.host_orange)).lq(pVar.getActivityContext().getResources().getColor(com.ximalaya.ting.android.host.a.b.host_text_color)).a(new com.ximalaya.ting.android.host.view.datepicker.b.f.b() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.o.b.1
            @Override // com.ximalaya.ting.android.host.view.datepicker.b.f.b
            public void kb(int i3) {
                if (i3 >= 0) {
                    try {
                        if (i3 < arrayList.size()) {
                            String str2 = (String) arrayList.get(i3);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(com.ximalaya.ting.android.hybridview.e.a.KEY, str2);
                            jSONObject2.put("value", map.get(str2));
                            aVar.b(z.bp(jSONObject2));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        z.g(-1L, e.getMessage());
                    }
                }
                b.this.bRD.dismiss();
            }
        });
        this.bRD = aVar2.ahl();
        this.bRD.a(new com.ximalaya.ting.android.host.view.datepicker.b.a.InterfaceC0261a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.o.b.2
            @Override // com.ximalaya.ting.android.host.view.datepicker.b.a.InterfaceC0261a
            public void onCancel() {
                aVar.b(z.g(-1L, "用户取消"));
            }
        });
        this.bRD.show();
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(com.ximalaya.ting.android.hybridview.p pVar) {
        super.b(pVar);
        QD();
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(com.ximalaya.ting.android.hybridview.p pVar) {
        QD();
        super.a(pVar);
    }

    private void QD() {
        com.ximalaya.ting.android.host.view.datepicker.b.f fVar = this.bRD;
        if (fVar != null && fVar.isShowing()) {
            this.bRD.dismiss();
        }
        this.bRD = null;
    }
}
