package com.ximalaya.ting.lite.main.model.album;

import com.google.gson.Gson;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class l<T> extends com.ximalaya.ting.android.host.model.e.b<T> {
    public List<Object> keywords;

    public l(List<T> list, List<Object> list2) {
        setList(list);
        this.keywords = list2;
    }

    public l(String str, Class<T> cls, String str2) throws JSONException {
        super(str, cls, str2);
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("keywords")) {
                this.keywords = (List) new Gson().fromJson(jSONObject.optString("keywords"), new com.google.gson.c.a<List<Object>>() { // from class: com.ximalaya.ting.lite.main.model.album.l.1
                }.getType());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
