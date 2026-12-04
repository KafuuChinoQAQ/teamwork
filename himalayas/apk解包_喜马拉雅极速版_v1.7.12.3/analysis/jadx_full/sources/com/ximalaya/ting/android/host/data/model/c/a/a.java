package com.ximalaya.ting.android.host.data.model.c.a;

import com.ximalaya.ting.android.host.xdcs.a.b;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public List<C0202a> loginCsInfo;
    public String msg;
    public int ret;
    public long userId;

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.data.model.c.a.a$a, reason: collision with other inner class name */
    public static class C0202a {
        public String cstoken;
        public String ip;
        public int port;

        public static C0202a fromJson(JSONObject jSONObject) throws Exception {
            C0202a c0202a = new C0202a();
            c0202a.cstoken = jSONObject.getString("cstoken");
            c0202a.ip = jSONObject.getString("ip");
            c0202a.port = jSONObject.getInt("port");
            return c0202a;
        }
    }

    public static a fromJson(String str) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        a aVar = new a();
        aVar.ret = jSONObject.optInt("ret", -1);
        aVar.msg = jSONObject.optString("msg", "");
        aVar.userId = jSONObject.getLong(b.USER_ID);
        JSONArray jSONArray = jSONObject.getJSONArray("loginCsInfo");
        if (jSONArray != null) {
            aVar.loginCsInfo = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                C0202a c0202aFromJson = C0202a.fromJson(jSONArray.getJSONObject(i));
                if (c0202aFromJson != null) {
                    aVar.loginCsInfo.add(c0202aFromJson);
                }
            }
        }
        return aVar;
    }
}
