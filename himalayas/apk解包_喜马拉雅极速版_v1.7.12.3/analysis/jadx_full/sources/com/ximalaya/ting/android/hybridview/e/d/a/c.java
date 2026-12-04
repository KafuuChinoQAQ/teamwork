package com.ximalaya.ting.android.hybridview.e.d.a;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.e.d;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.ximalaya.ting.android.hybridview.e.c {
    public static final String bNn = "MD5";
    public static final String cIq = "SHA";

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        a(jSONObject, aVar);
    }

    /* JADX WARN: switch over string: strings are not added: [[SHA]] */
    void a(JSONObject jSONObject, d.a aVar) {
        String upperCase;
        String strGQ = "";
        String string = null;
        try {
            upperCase = jSONObject.getString("type").toUpperCase();
            try {
                string = jSONObject.getString("data");
            } catch (JSONException e) {
                e = e;
                e.printStackTrace();
            }
        } catch (JSONException e2) {
            e = e2;
            upperCase = null;
        }
        switch (upperCase) {
            case "MD5":
                strGQ = gQ(string);
                break;
        }
        aVar.b(z.bp(strGQ));
    }

    private String gQ(String str) {
        return com.ximalaya.ting.android.hybridview.h.a.kU(str);
    }
}
