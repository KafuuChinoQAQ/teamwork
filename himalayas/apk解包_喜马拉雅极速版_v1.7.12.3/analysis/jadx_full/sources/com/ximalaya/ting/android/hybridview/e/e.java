package com.ximalaya.ting.android.hybridview.e;

import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.l;
import com.ximalaya.ting.android.hybridview.t;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e extends a {
    @Override // com.ximalaya.ting.android.hybridview.e.a
    public void a(l lVar, String str, JSONObject jSONObject, String str2, d.a aVar) {
        a(lVar, str, jSONObject, aVar, System.currentTimeMillis(), akj(), lVar.getWebView().getUrl());
    }

    private void a(final l lVar, final String str, JSONObject jSONObject, final d.a aVar, final long j, final String str2, final String str3) {
        final String strB = t.ajh().ajj().b(lVar, str3);
        if (a(lVar, str, strB, aVar, j, str2, str3)) {
            final String strOptString = ("common".equals(str2) && "config".equals(str)) ? jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.a.cIc) : "";
            d dVarKQ = kQ(str);
            if (dVarKQ != null) {
                final z[] zVarArr = new z[1];
                try {
                    dVarKQ.a(lVar, jSONObject, new d.a() { // from class: com.ximalaya.ting.android.hybridview.e.e.1
                        @Override // com.ximalaya.ting.android.hybridview.e.d.a
                        protected void c(z zVar) {
                            if (!i.d(zVar)) {
                                aVar.b(zVar);
                            }
                            z[] zVarArr2 = zVarArr;
                            if (zVarArr2[0] == null) {
                                zVarArr2[0] = zVar;
                                e.this.a(zVar, lVar, strOptString, str2, str, j, str3, strB);
                            }
                        }
                    }, str3);
                } catch (Throwable th) {
                    th.printStackTrace();
                    t.ajh().aji().ag("JSSDK", "action[" + str2 + "." + str + "], Error " + th.toString());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(z zVar, l lVar, String str, String str2, String str3, long j, String str4, String str5) {
        t.ajh().aji().a(lVar, TextUtils.isEmpty(str) ? com.ximalaya.ting.android.hybridview.e.a.b.akm().e(lVar, str5) : str, str4, aJ(str2, str3), System.currentTimeMillis() - j, zVar);
    }

    private String aJ(String str, String str2) {
        return str + "." + str2;
    }

    private boolean a(l lVar, String str, String str2, d.a aVar, long j, String str3, String str4) {
        if (com.ximalaya.ting.android.hybridview.e.a.b.akm().b(lVar, str2, str3, str)) {
            return true;
        }
        z zVarG = z.g(401L, "jsApi " + akj() + "." + str + " not authorized");
        aVar.b(zVarG);
        if (!com.ximalaya.ting.android.hybridview.e.a.b.akm().i(lVar)) {
            return false;
        }
        if (com.ximalaya.ting.android.hybridview.e.a.b.akm().f(lVar, str2)) {
            a(zVarG, lVar, "", str3, str, j, str4, str2);
            return false;
        }
        t.ajh().aji().ag("JSSDK_CONFIG", a(lVar, str4, str2, str3, str));
        return false;
    }

    private String akj() {
        String strAkh = akh();
        return (strAkh == null || !strAkh.startsWith("oxm_")) ? "" : strAkh.substring(4);
    }

    private String a(l lVar, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        sb.append("url=");
        sb.append(str);
        sb.append(",savedUrl=");
        sb.append(com.ximalaya.ting.android.hybridview.e.a.b.akm().j(lVar));
        sb.append(",checkUrl=");
        sb.append(str2);
        sb.append(",api=");
        sb.append(str3 + "." + str4);
        sb.append(",optRecord=");
        sb.append(com.ximalaya.ting.android.hybridview.e.a.b.akm().k(lVar));
        return sb.toString();
    }
}
