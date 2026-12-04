package com.ximalaya.ting.android.host.hybrid.providerSdk.c;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.xmutil.f;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        String name = f.fM(MainApplication.getMyApplicationContext()).getName();
        switch (name) {
            case "no_network":
                name = "none";
                break;
            case "2g":
            case "wifi":
                break;
            case "3g":
                if (cK(MainApplication.getMyApplicationContext())) {
                    name = "4g";
                    break;
                }
                break;
            default:
                name = "unknown";
                break;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("networkType", name);
            aVar.b(z.bp(jSONObject2));
        } catch (JSONException e) {
            e.printStackTrace();
            aVar.b(z.g(-1L, e.getMessage()));
        }
    }

    private boolean cK(Context context) {
        int networkType;
        try {
            networkType = ((TelephonyManager) context.getSystemService("phone")).getNetworkType();
        } catch (Exception unused) {
            networkType = 0;
        }
        return networkType == 13;
    }
}
