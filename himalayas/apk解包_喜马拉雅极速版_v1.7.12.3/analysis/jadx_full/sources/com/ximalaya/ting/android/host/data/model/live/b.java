package com.ximalaya.ting.android.host.data.model.live;

import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    @com.google.gson.a.c("categoryList")
    private List<a> categoryList;

    @com.google.gson.a.c("location")
    private String location;

    @com.google.gson.a.c("radioSquareResults")
    private List<f> radioSquareResults;

    @com.google.gson.a.c("recommandRadioList")
    private List<Radio> recommandRadioList;

    @com.google.gson.a.c("topRadioList")
    private List<Radio> topRadioList;

    public void setCategoryList(List<a> list) {
        this.categoryList = list;
    }

    public List<a> getCategoryList() {
        return this.categoryList;
    }

    public void setRecommandRadioList(List<Radio> list) {
        this.recommandRadioList = list;
    }

    public List<Radio> getRecommandRadioList() {
        return this.recommandRadioList;
    }

    public void setTopRadioList(List<Radio> list) {
        this.topRadioList = list;
    }

    public List<Radio> getTopRadioList() {
        return this.topRadioList;
    }

    public List<f> getRadioSquareResults() {
        return this.radioSquareResults;
    }

    public void setRadioSquareResults(List<f> list) {
        this.radioSquareResults = list;
    }

    public String getLocation() {
        return this.location;
    }

    public b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(new JSONObject(str).optString("data"));
            this.location = jSONObject.optString("location");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("categories");
            this.categoryList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.categoryList.add(new a(jSONArrayOptJSONArray.getString(i)));
                }
            }
            setCategoryList(this.categoryList);
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("localRadios");
            this.recommandRadioList = new ArrayList();
            if (jSONArrayOptJSONArray2 != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    this.recommandRadioList.add(parse(jSONArrayOptJSONArray2.getString(i2)));
                }
            }
            setRecommandRadioList(this.recommandRadioList);
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("topRadios");
            this.topRadioList = new ArrayList();
            if (jSONArrayOptJSONArray3 != null) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                    this.topRadioList.add(parse(jSONArrayOptJSONArray3.getString(i3)));
                }
            }
            setTopRadioList(this.topRadioList);
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("radioSquareResults");
            this.radioSquareResults = new ArrayList();
            if (jSONArrayOptJSONArray4 != null) {
                for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                    this.radioSquareResults.add(new f(jSONArrayOptJSONArray4.getString(i4)));
                }
            }
            setRadioSquareResults(this.radioSquareResults);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private Radio parse(String str) {
        Radio radio = new Radio();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("coverSmall")) {
                radio.setCoverUrlSmall(jSONObject.optString("coverSmall"));
            } else {
                radio.setCoverUrlSmall(jSONObject.optString("radioCoverSmall"));
            }
            if (jSONObject.has("coverLarge")) {
                radio.setCoverUrlLarge(jSONObject.optString("coverLarge"));
            } else {
                radio.setCoverUrlLarge(jSONObject.optString("radioCoverLarge"));
            }
            if (jSONObject.has("id")) {
                radio.setDataId(jSONObject.optLong("id"));
            } else {
                radio.setDataId(jSONObject.optInt("radioId"));
            }
            if (jSONObject.has("name")) {
                radio.setRadioName(jSONObject.optString("name"));
            } else {
                radio.setRadioName(jSONObject.optString("rname"));
            }
            if (jSONObject.has("playCount")) {
                radio.setRadioPlayCount(jSONObject.optInt("playCount"));
            } else {
                radio.setRadioPlayCount(jSONObject.optInt("radioPlayCount"));
            }
            if (jSONObject.has("playUrl")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("playUrl");
                if (jSONObjectOptJSONObject != null) {
                    radio.setRate24AacUrl(jSONObjectOptJSONObject.optString("aac24"));
                    radio.setRate24TsUrl(jSONObjectOptJSONObject.optString("ts24"));
                    radio.setRate64AacUrl(jSONObjectOptJSONObject.optString("aac64"));
                    radio.setRate64TsUrl(jSONObjectOptJSONObject.optString("ts64"));
                }
            } else {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("radioPlayUrl");
                if (jSONObjectOptJSONObject2 != null) {
                    radio.setRate24AacUrl(jSONObjectOptJSONObject2.optString("radio_24_aac"));
                    radio.setRate24TsUrl(jSONObjectOptJSONObject2.optString("radio_24_ts"));
                    radio.setRate64AacUrl(jSONObjectOptJSONObject2.optString("radio_64_aac"));
                    radio.setRate64TsUrl(jSONObjectOptJSONObject2.optString("radio_64_ts"));
                }
            }
            radio.setProgramName(jSONObject.optString("programName"));
            radio.setScheduleID(jSONObject.optInt("programScheduleId"));
            radio.setKind(PlayableModel.KIND_RADIO);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return radio;
    }
}
