package com.ximalaya.ting.android.host.manager.w;

import android.content.Context;
import android.text.TextUtils;
import com.ximalaya.ting.android.host.b.i;
import com.ximalaya.ting.android.host.manager.a.b;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.search.h;
import com.ximalaya.ting.android.host.util.a.c;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmutil.d;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final String TAG = "a";
    public static int cho = 1;
    public static int chp = 1;
    public static boolean chq = false;
    public static i chr = new i() { // from class: com.ximalaya.ting.android.host.manager.w.a.4
        @Override // com.ximalaya.ting.android.host.b.i
        public void a(LoginInfoModelNew loginInfoModelNew) {
            a.XY();
        }

        @Override // com.ximalaya.ting.android.host.b.i
        public void b(LoginInfoModelNew loginInfoModelNew) {
            a.XY();
        }

        @Override // com.ximalaya.ting.android.host.b.i
        public void a(LoginInfoModelNew loginInfoModelNew, LoginInfoModelNew loginInfoModelNew2) {
            if (loginInfoModelNew2 == null || loginInfoModelNew2.equals(loginInfoModelNew)) {
                return;
            }
            a.XY();
        }
    };
    public static boolean isNewUser = false;

    public static void dN(final Context context) {
        if (context == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("search_version", "2.3");
        map.put("deviceId", c.getDeviceToken(context));
        CommonRequestM.getSearchAbTest(map, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.w.a.1
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(String str) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has("plan")) {
                        m.fr(context).av("search_ab_test", jSONObject.optString("plan"));
                    }
                    if (jSONObject.has("voiceConfig")) {
                        m.fr(context).av("search_voice_config", jSONObject.optString("voiceConfig"));
                    }
                    if (jSONObject.has("android")) {
                        m.fr(context).j("search_voice", TextUtils.equals("true", jSONObject.optString("android")));
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public static void XY() {
        CommonRequestM.getSearchHotWordAbTest(new com.ximalaya.ting.android.opensdk.b.c<h>() { // from class: com.ximalaya.ting.android.host.manager.w.a.2
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(h hVar) {
                if (hVar != null) {
                    a.isNewUser = hVar.isNewUser();
                    a.chq = TextUtils.equals(hVar.getPlan(), b.TAG);
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                d.e(a.TAG, String.valueOf(str));
            }
        });
    }

    public static void XZ() {
        com.ximalaya.ting.android.host.manager.a.c.SH().a(chr);
    }

    public static void Ya() {
        com.ximalaya.ting.android.host.manager.a.c.SH().b(chr);
    }

    public static void dO(final Context context) {
        if (context == null) {
            return;
        }
        long j = m.fr(context).getLong("key_recommend_albums_time");
        String string = com.ximalaya.ting.android.host.util.database.c.ex(context).getString("key_recommend_albums");
        double dCurrentTimeMillis = (System.currentTimeMillis() - j) / 86400000;
        Double.isNaN(dCurrentTimeMillis);
        if (((long) (dCurrentTimeMillis + 0.5d)) > 0 || !TextUtils.isEmpty(string)) {
            CommonRequestM.getRecommendAlbumIds(new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.w.a.3
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onSuccess(String str) {
                    JSONArray jSONArrayOptJSONArray;
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.has("ret") && jSONObject.optInt("ret") == 0 && jSONObject.has("frDatas") && (jSONArrayOptJSONArray = jSONObject.optJSONArray("frDatas")) != null && jSONArrayOptJSONArray.length() > 0) {
                            m.fr(context).av("key_recommend_albums", jSONObject.optString("frDatas"));
                            m.fr(context).j("key_recommend_albums_time", System.currentTimeMillis());
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }
}
