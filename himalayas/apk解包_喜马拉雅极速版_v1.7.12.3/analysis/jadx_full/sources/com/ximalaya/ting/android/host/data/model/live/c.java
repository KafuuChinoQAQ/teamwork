package com.ximalaya.ting.android.host.data.model.live;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    @com.google.gson.a.c("recommandRadioList")
    private List<RecommendRadio> recommandRadioList;

    @com.google.gson.a.c("topRadioList")
    private List<RadioM> topRadioList;

    public c() {
    }

    public c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(new JSONObject(str).optString("result"));
            this.topRadioList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("topRadioList");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.topRadioList.add(new RadioM(jSONArrayOptJSONArray.getString(i)));
                }
            }
            setTopRadioList(this.topRadioList);
            this.recommandRadioList = new ArrayList();
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("recommandRadioList");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    this.recommandRadioList.add(new RecommendRadio(jSONArrayOptJSONArray2.getString(i2)));
                }
            }
            setRecommandRadioList(this.recommandRadioList);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public List<RecommendRadio> getRecommandRadioList() {
        return this.recommandRadioList;
    }

    public void setRecommandRadioList(List<RecommendRadio> list) {
        this.recommandRadioList = list;
    }

    public List<RadioM> getTopRadioList() {
        return this.topRadioList;
    }

    public void setTopRadioList(List<RadioM> list) {
        this.topRadioList = list;
    }
}
