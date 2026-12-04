package com.ss.android.downloadlib.a.e;

import android.text.TextUtils;
import android.util.Base64;
import com.sdk.mobile.manager.login.cucc.ConstantCucc;
import com.ss.android.downloadlib.a.k;
import com.ss.android.downloadlib.d.h;
import com.ss.android.socialbase.downloader.f.c;
import com.ss.android.socialbase.downloader.f.e;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static void a(c cVar, long j, String str, String str2) {
        if (cVar == null || k.CI() == null) {
            return;
        }
        try {
            final HashMap map = new HashMap();
            String str3 = k.CL().f3117b;
            map.put("from", str3);
            String strValueOf = String.valueOf(System.currentTimeMillis());
            map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, strValueOf);
            map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, a(str3, strValueOf));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad_id", j);
            jSONObject.put("log_extra", str);
            jSONObject.put("download_url", cVar.j());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(ConstantCucc.APP_NAME, cVar.i());
            jSONObject2.put("package_name", str2);
            jSONObject2.put("package_size", cVar.ED());
            List<e> listEu = cVar.Eu();
            if (listEu != null && !listEu.isEmpty()) {
                for (e eVar : listEu) {
                    if (TextUtils.equals(eVar.a(), "User-Agent")) {
                        jSONObject2.put("User-Agent", eVar.b());
                        break;
                    }
                }
            }
            jSONObject.put("request_info", jSONObject2.toString());
            map.put("info", jSONObject.toString());
            com.ss.android.downloadlib.c.CP().a(new Runnable() { // from class: com.ss.android.downloadlib.a.e.a.1
                @Override // java.lang.Runnable
                public void run() {
                    k.CI().a("POST", "https://crm.bytedance.com/audit/inspect/client/app/resend/", map, null);
                }
            });
        } catch (Exception unused) {
        }
    }

    private static String a(String str, String str2) {
        try {
            return Base64.encodeToString(h.a((str + "|" + str2).getBytes(), "596f823f283d4af73ead3ea6".getBytes(), "HmacSHA1"), 2);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
