package com.ximalaya.ting.android.hybridview.e.a;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.ximalaya.ting.android.hybridview.k;
import com.ximalaya.ting.android.hybridview.l;
import com.ximalaya.ting.android.hybridview.model.AuthorizedResult;
import com.ximalaya.ting.android.hybridview.model.ConfigArgs;
import com.ximalaya.ting.android.hybridview.t;
import com.ximalaya.ting.android.hybridview.z;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private Map<String, Long> cIk;

    private static class a {
        private static d cIp = new d();
    }

    private d() {
        this.cIk = new LinkedHashMap();
    }

    public static d ako() {
        return a.cIp;
    }

    public void a(l lVar, String str, ConfigArgs configArgs, com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        if (TextUtils.isEmpty(str)) {
            aVar.b(z.g(-1L, "get url error " + str));
            return;
        }
        if (TextUtils.isEmpty(Uri.parse(str).getHost())) {
            aVar.b(z.g(-1L, "get domain error " + str));
            return;
        }
        String strB = t.ajh().ajj().b(lVar, str);
        if (p(strB, configArgs.appKey, configArgs.jsApiList)) {
            aVar.b(z.ajq());
            c(lVar, strB, configArgs.appKey, configArgs.jsApiList);
        } else {
            b(lVar, str, configArgs, aVar);
        }
    }

    private void b(final l lVar, final String str, final ConfigArgs configArgs, final com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        t.ajh().aji().a(configArgs, new k<AuthorizedResult>() { // from class: com.ximalaya.ting.android.hybridview.e.a.d.1
            @Override // com.ximalaya.ting.android.hybridview.k
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(AuthorizedResult authorizedResult) {
                if (authorizedResult != null) {
                    if (authorizedResult.ret != 0) {
                        d.this.a(aVar, authorizedResult);
                        return;
                    }
                    String strB = t.ajh().ajj().b(lVar, str);
                    d.this.o(strB, configArgs.appKey, configArgs.jsApiList);
                    d.this.c(lVar, strB, configArgs.appKey, configArgs.jsApiList);
                    aVar.b(z.ajq());
                }
            }

            @Override // com.ximalaya.ting.android.hybridview.k
            public void onFail(int i, String str2) {
                Log.e("JsSdkConfigManager", "getCheckJsApiHost onError " + i + " " + str2);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("ret", i);
                    jSONObject.put("msg", str2);
                    aVar.b(z.a(-1L, " verify failed code:" + i + " msg : " + str2, jSONObject));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ximalaya.ting.android.hybridview.e.d.a aVar, AuthorizedResult authorizedResult) {
        aVar.b(z.g(authorizedResult.ret, authorizedResult.msg));
    }

    public void c(l lVar, String str, String str2, String str3) {
        if (lVar != null) {
            b.akm().a(lVar, str, str2, str3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(String str, String str2, String str3) {
        this.cIk.put(str + str2 + str3, Long.valueOf(System.currentTimeMillis()));
        if (this.cIk.size() > 30) {
            this.cIk.remove((String) this.cIk.keySet().toArray()[0]);
        }
    }

    private boolean p(String str, String str2, String str3) {
        Long l = this.cIk.get(str + str2 + str3);
        return l != null && System.currentTimeMillis() - l.longValue() <= ((long) t.ajh().ajj().aiO());
    }
}
