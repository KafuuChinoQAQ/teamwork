package com.ximalaya.ting.lite.main.model.album;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.host.model.ad.BannerModel;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private List<BannerModel> banners;
    private String gender;
    private String json;
    private List<com.ximalaya.ting.android.host.data.model.b.d> keywords;
    private List<g> list;
    private List<com.ximalaya.ting.android.host.model.q.a> oldBanners;
    private o userNovelInfo;

    public String getGender() {
        return this.gender;
    }

    public void setGender(String str) {
        this.gender = str;
    }

    public b(String str, boolean z) {
        try {
            setJson(str);
            JSONObject jSONObject = new JSONObject(str);
            if (z) {
                parseOldBanners(jSONObject.optJSONObject("focusImages"));
            } else {
                parseBanners(jSONObject.optJSONObject("focusImages"));
            }
            JSONArray jSONArrayOptJSONArray = null;
            if (jSONObject.has("categoryContents")) {
                jSONArrayOptJSONArray = jSONObject.optJSONObject("categoryContents").optJSONArray("list");
            } else if (jSONObject.has("content")) {
                jSONArrayOptJSONArray = jSONObject.optJSONObject("content").optJSONArray("list");
            }
            if (jSONObject.has("gender")) {
                setGender(jSONObject.optString("gender"));
            }
            if (jSONObject.has("userNovelInfo")) {
                try {
                    this.userNovelInfo = (o) new Gson().fromJson(jSONObject.optString("userNovelInfo"), o.class);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (jSONObject.has("keywords")) {
                try {
                    this.keywords = (List) new Gson().fromJson(jSONObject.optString("keywords"), new com.google.gson.c.a<List<com.ximalaya.ting.android.host.data.model.b.d>>() { // from class: com.ximalaya.ting.lite.main.model.album.b.1
                    }.getType());
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            if (jSONArrayOptJSONArray != null) {
                this.list = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    try {
                        this.list.add(new g(jSONArrayOptJSONArray.optJSONObject(i).toString()));
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
            }
        } catch (JSONException e4) {
            e4.printStackTrace();
        }
    }

    public List<com.ximalaya.ting.android.host.model.q.a> getOldBanners() {
        return this.oldBanners;
    }

    public void setOldBanners(List<com.ximalaya.ting.android.host.model.q.a> list) {
        this.oldBanners = list;
    }

    public List<g> getList() {
        return this.list;
    }

    public void setList(List<g> list) {
        this.list = list;
    }

    public List<BannerModel> getBanners() {
        return this.banners;
    }

    public void setBanners(List<BannerModel> list) {
        this.banners = list;
    }

    private void parseBanners(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            long jOptLong = jSONObject.optLong("responseId");
            String strOptString = jSONObject.optString("data");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            this.banners = (List) new Gson().fromJson(strOptString, new com.google.gson.c.a<List<BannerModel>>() { // from class: com.ximalaya.ting.lite.main.model.album.b.2
            }.getType());
            if (this.banners != null) {
                for (BannerModel bannerModel : this.banners) {
                    if (bannerModel != null) {
                        bannerModel.setResponseId(jOptLong);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void parseOldBanners(JSONObject jSONObject) {
        try {
            this.oldBanners = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("list");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.oldBanners.add(new com.ximalaya.ting.android.host.model.q.a(jSONArrayOptJSONArray.optString(i)));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public o getUserNovelInfo() {
        return this.userNovelInfo;
    }

    public void setUserNovelInfo(o oVar) {
        this.userNovelInfo = oVar;
    }

    public List<com.ximalaya.ting.android.host.data.model.b.d> getKeywords() {
        return this.keywords;
    }

    public void setKeywords(List<com.ximalaya.ting.android.host.data.model.b.d> list) {
        this.keywords = list;
    }

    public String getJson() {
        return this.json;
    }

    public void setJson(String str) {
        this.json = str;
    }
}
