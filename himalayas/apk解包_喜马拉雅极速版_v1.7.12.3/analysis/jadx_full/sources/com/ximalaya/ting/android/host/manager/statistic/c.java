package com.ximalaya.ting.android.host.manager.statistic;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends com.ximalaya.ting.android.opensdk.player.e.a {
    public c(Looper looper) {
        super(looper);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected boolean Ym() {
        return com.ximalaya.ting.android.xmutil.f.fN(BaseApplication.getMyApplicationContext());
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected <T> void a(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<T> cVar) {
        CommonRequestM.basePostRequest(str, map, this, null);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected void B(Map<String, String> map) {
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (Yn()) {
            EncryptUtil.bH(myApplicationContext).i(myApplicationContext, map);
        } else {
            com.ximalaya.ting.android.host.util.g.G(map);
        }
        com.ximalaya.ting.android.host.util.g.es(false);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected boolean Yn() {
        return !TextUtils.isEmpty(Yk());
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected void Yo() {
        CommonRequestM.getNonceRequest(null, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.statistic.c.1
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(String str) {
                JSONArray jSONArrayOptJSONArray;
                if (TextUtils.isEmpty(str) || !str.contains(com.ximalaya.ting.android.hybridview.e.a.a.cIg)) {
                    return;
                }
                try {
                    c.this.cRe = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has(com.ximalaya.ting.android.hybridview.e.a.a.cIg) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(com.ximalaya.ting.android.hybridview.e.a.a.cIg)) != null) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            Object obj = jSONArrayOptJSONArray.get(i);
                            if (obj instanceof String) {
                                c.this.cRd.add((String) obj);
                            }
                        }
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                if (c.this.cRd.size() > 0) {
                    c.this.apj();
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                c.this.apj();
            }
        });
    }
}
