package com.ximalaya.ting.lite.main.model.rank;

import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.google.gson.Gson;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private String coverPath;
    private List<com.ximalaya.ting.android.host.model.q.g> focusImages;
    private long rankClusterId;
    public List<g> rankingList;
    private String subtitle;
    public String title;

    public static f create(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            f fVar = new f();
            fVar.rankClusterId = jSONObject.optLong("rankClusterId");
            fVar.title = jSONObject.optString(Message.TITLE);
            fVar.subtitle = jSONObject.optString("subtitle");
            fVar.coverPath = jSONObject.optString("coverPath");
            String strOptString = jSONObject.optString("rankingList");
            if (!TextUtils.isEmpty(strOptString)) {
                fVar.rankingList = (List) new Gson().fromJson(strOptString, new com.google.gson.c.a<List<g>>() { // from class: com.ximalaya.ting.lite.main.model.rank.f.1
                }.getType());
            }
            String strOptString2 = jSONObject.optString("images");
            if (!TextUtils.isEmpty(strOptString2)) {
                String strOptString3 = new JSONObject(strOptString2).optString("list");
                if (!TextUtils.isEmpty(strOptString3)) {
                    fVar.focusImages = (List) new Gson().fromJson(strOptString3, new com.google.gson.c.a<List<com.ximalaya.ting.android.host.model.q.g>>() { // from class: com.ximalaya.ting.lite.main.model.rank.f.2
                    }.getType());
                }
            }
            return fVar;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
