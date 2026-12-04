package com.ximalaya.ting.android.host.model.search;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.ximalaya.ting.android.opensdk.model.c.c {

    @com.google.gson.a.c("albumResultList")
    private List<a> albumList;

    @com.google.gson.a.c("albumResultNum")
    private int albumTotalCount;

    @com.google.gson.a.c("categoryResult")
    private b categoryResult;

    @com.google.gson.a.c("delivery")
    private c delivery;

    @com.google.gson.a.c("ebookList")
    private List<d> ebookList;

    @com.google.gson.a.c("queryResultList")
    private List<f> keyWordList;

    @com.google.gson.a.c("queryResultNum")
    private int keywordTotalCount;

    public j() {
    }

    public j(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.albumList = new ArrayList();
            setAlbumTotalCount(jSONObject.optInt("albumResultNum"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("albumResultList");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.albumList.add(new a(jSONArrayOptJSONArray.getString(i)));
                }
            }
            setAlbumListM(this.albumList);
            setKeywordTotalCount(jSONObject.optInt("queryResultNum"));
            this.keyWordList = new ArrayList();
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("queryResultList");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    this.keyWordList.add(new f(jSONArrayOptJSONArray2.getString(i2)));
                }
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("ebookList");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray3 != null) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                    String string = jSONArrayOptJSONArray3.getString(i3);
                    if (!TextUtils.isEmpty(string)) {
                        arrayList.add(new d(string));
                    }
                }
            }
            setEbookList(arrayList);
            setKeyWordListM(this.keyWordList);
            if (jSONObject.has("categoryResult")) {
                setCategoryResult(new b(jSONObject.optString("categoryResult")));
            }
            if (jSONObject.has("delivery")) {
                setDelivery(new c(jSONObject.optString("delivery")));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public List<a> getAlbumListM() {
        return this.albumList;
    }

    public void setAlbumListM(List<a> list) {
        this.albumList = list;
    }

    public List<f> getKeyWordListM() {
        return this.keyWordList;
    }

    public void setKeyWordListM(List<f> list) {
        this.keyWordList = list;
    }

    public b getCategoryResult() {
        return this.categoryResult;
    }

    public void setCategoryResult(b bVar) {
        this.categoryResult = bVar;
    }

    public c getDelivery() {
        return this.delivery;
    }

    public void setDelivery(c cVar) {
        this.delivery = cVar;
    }

    public List<d> getEbookList() {
        return this.ebookList;
    }

    public void setEbookList(List<d> list) {
        this.ebookList = list;
    }
}
