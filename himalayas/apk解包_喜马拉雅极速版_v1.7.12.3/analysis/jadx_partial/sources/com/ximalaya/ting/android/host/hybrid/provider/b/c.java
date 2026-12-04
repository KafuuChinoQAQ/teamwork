package com.ximalaya.ting.android.host.hybrid.provider.b;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.e.d;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.ximalaya.ting.android.hybridview.e.c {
    public static final String bNn = "MD5";
    public static final String bNo = "SHA1";

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        a(jSONObject, aVar);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    /* JADX WARN: switch over string: strings are not added: [[SHA1]] */
    void a(JSONObject jSONObject, d.a aVar) {
        String upperCase = jSONObject.optString("type", "MD5").toUpperCase();
        String strOptString = jSONObject.optString("data");
        String strGQ = "";
        switch (upperCase) {
            case "MD5":
                strGQ = gQ(strOptString);
                break;
        }
        aVar.b(z.bp(strGQ));
    }

    private String gQ(String str) {
        return com.ximalaya.ting.android.hybridview.h.a.kU(str);
    }
}
