package com.ximalaya.ting.android.hybridview.e.e;

import android.net.Uri;
import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.z;
import java.io.UnsupportedEncodingException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    public String a(Component component, String str) {
        if (str.startsWith("http://") || str.startsWith("https://")) {
            return Uri.parse(str).getHost();
        }
        return component == null ? "" : component.getID();
    }

    protected void a(JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, String str) {
        if (jSONObject == null) {
            aVar.b(z.g(60011L, "args is illeg:alarges is null"));
            return;
        }
        String strOptString = jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.KEY, null);
        String strOptString2 = jSONObject.optString("value", null);
        if (TextUtils.isEmpty(strOptString)) {
            aVar.b(z.g(60011L, "args is illegal:key is empty"));
            return;
        }
        if (TextUtils.isEmpty(strOptString2)) {
            aVar.b(z.g(60011L, "args is illegal:value is empty"));
            return;
        }
        try {
            if (com.ximalaya.ting.android.hybridview.g.a.akr().a(strOptString, str, strOptString2.getBytes("UTF-8"), System.currentTimeMillis())) {
                aVar.b(z.ajq());
            } else {
                aVar.b(z.g(30013L, "cache failed!"));
            }
        } catch (UnsupportedEncodingException e) {
            aVar.b(z.g(30012L, "Encoding value failed:" + e.getMessage()));
        }
    }

    protected void b(JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, String str) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            aVar.b(z.g(60011L, "args is illegal:args is illegal"));
            return;
        }
        String strOptString = jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.KEY, null);
        if (TextUtils.isEmpty(strOptString)) {
            aVar.b(z.g(60011L, "args is illegal:key is empty"));
            return;
        }
        Object objAL = com.ximalaya.ting.android.hybridview.g.a.akr().aL(strOptString, str);
        if (objAL == null) {
            aVar.b(z.g(60011L, "args is illegal:key isinvalid"));
            return;
        }
        try {
            Object str2 = new String((byte[]) objAL, "UTF-8");
            try {
                jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(com.ximalaya.ting.android.hybridview.e.a.KEY, strOptString);
                    jSONObject2.put("value", str2);
                    jSONObject2.put("host", str);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                jSONObject2 = null;
            }
            if (jSONObject2 != null) {
                str2 = jSONObject2;
            }
            aVar.b(z.bp(str2));
        } catch (UnsupportedEncodingException e) {
            aVar.b(z.g(30012L, "Encoding value failed:" + e.getMessage()));
        }
    }

    protected void c(JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, String str) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            aVar.b(z.g(60011L, "args is illegal:args is illegal"));
            return;
        }
        String strOptString = jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.KEY, null);
        if (TextUtils.isEmpty(strOptString)) {
            aVar.b(z.g(60011L, "args is illegal:key is empty"));
            return;
        }
        com.ximalaya.ting.android.hybridview.g.a.akr().aM(strOptString, str);
        try {
            jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("host", str);
                jSONObject2.put(com.ximalaya.ting.android.hybridview.e.a.KEY, strOptString);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            jSONObject2 = null;
        }
        aVar.b(z.bp(jSONObject2));
    }
}
