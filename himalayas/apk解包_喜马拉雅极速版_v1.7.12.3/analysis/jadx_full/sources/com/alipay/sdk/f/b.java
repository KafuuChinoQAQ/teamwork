package com.alipay.sdk.f;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private a aBK;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1163b;
    private String[] c;

    public b(String str, a aVar) {
        this.f1163b = str;
        this.aBK = aVar;
    }

    public static void b(b bVar) {
        String[] strArrUg = bVar.ug();
        if (strArrUg.length == 3 && TextUtils.equals("tid", strArrUg[0])) {
            com.alipay.sdk.h.b bVarAg = com.alipay.sdk.h.b.ag(com.alipay.sdk.g.b.uh().b());
            if (TextUtils.isEmpty(strArrUg[1]) || TextUtils.isEmpty(strArrUg[2])) {
                return;
            }
            bVarAg.a(strArrUg[1], strArrUg[2]);
        }
    }

    public static List<b> o(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null) {
            return arrayList;
        }
        String[] strArrAG = aG(jSONObject.optString("name", ""));
        for (int i = 0; i < strArrAG.length; i++) {
            a aVarAF = a.aF(strArrAG[i]);
            if (aVarAF != a.None) {
                b bVar = new b(strArrAG[i], aVarAF);
                bVar.c = a(strArrAG[i]);
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    private static String[] a(String str) {
        ArrayList arrayList = new ArrayList();
        int iIndexOf = str.indexOf(40);
        int iLastIndexOf = str.lastIndexOf(41);
        if (iIndexOf == -1 || iLastIndexOf == -1 || iLastIndexOf <= iIndexOf) {
            return null;
        }
        for (String str2 : str.substring(iIndexOf + 1, iLastIndexOf).split("' *, *'", -1)) {
            arrayList.add(str2.trim().replaceAll("'", "").replaceAll("\"", ""));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    private static String[] aG(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.split(";");
    }

    public a uf() {
        return this.aBK;
    }

    public String[] ug() {
        return this.c;
    }
}
