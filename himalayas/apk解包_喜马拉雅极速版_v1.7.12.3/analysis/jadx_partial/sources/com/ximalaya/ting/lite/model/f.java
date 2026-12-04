package com.ximalaya.ting.lite.model;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f<T> {

    @com.google.gson.a.c("isNoCopyRightForAlbum")
    private boolean isNoCopyRightForAlbum;

    @com.google.gson.a.c("docs")
    private List<T> list;

    @com.google.gson.a.c("lowAlbum")
    private e lowAlbum;

    @com.google.gson.a.c("numFound")
    private int numFound;

    @com.google.gson.a.c("q")
    private String q;

    @com.google.gson.a.c("rq")
    private b rq;

    @com.google.gson.a.c(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY)
    private com.ximalaya.ting.android.host.model.search.g selectedSearchCategory;

    @com.google.gson.a.c("showNumFound")
    private int showNumFound;

    @com.google.gson.a.c("spellcheckerNumFound")
    private long spellcheckerNumFound;

    @com.google.gson.a.c("sq")
    private String sq;

    @com.google.gson.a.c("start")
    private int start;

    @com.google.gson.a.c("totalPage")
    private int totalPage;

    public long getSpellcheckerNumFound() {
        return this.spellcheckerNumFound;
    }

    public void setSpellcheckerNumFound(long j) {
        this.spellcheckerNumFound = j;
    }

    public String getSq() {
        return this.sq;
    }

    public void setSq(String str) {
        this.sq = str;
    }

    public int getNumFound() {
        return this.numFound;
    }

    public void setNumFound(int i) {
        this.numFound = i;
    }

    public int getStart() {
        return this.start;
    }

    public void setStart(int i) {
        this.start = i;
    }

    public List<T> getList() {
        return this.list;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

    public int getTotalPage() {
        return this.totalPage;
    }

    public void setTotalPage(int i) {
        this.totalPage = i;
    }

    public int getShowNumFound() {
        return this.showNumFound;
    }

    public void setShowNumFound(int i) {
        this.showNumFound = i;
    }

    public boolean isNoCopyRightForAlbum() {
        return this.isNoCopyRightForAlbum;
    }

    public void setNoCopyRightForAlbum(boolean z) {
        this.isNoCopyRightForAlbum = z;
    }

    public com.ximalaya.ting.android.host.model.search.g getSelectedSearchCategory() {
        return this.selectedSearchCategory;
    }

    public b getRq() {
        return this.rq;
    }

    public void setRq(b bVar) {
        this.rq = bVar;
    }

    public void setSelectedSearchCategory(com.ximalaya.ting.android.host.model.search.g gVar) {
        this.selectedSearchCategory = gVar;
    }

    public e getLowAlbum() {
        return this.lowAlbum;
    }

    public void setLowAlbum(e eVar) {
        this.lowAlbum = eVar;
    }

    public String getQ() {
        return this.q;
    }

    public void setQ(String str) {
        this.q = str;
    }

    public static <T> f<T> parse(String str, Class<T> cls) {
        JSONObject jSONObject;
        try {
            jSONObject = !TextUtils.isEmpty(str) ? new JSONObject(str) : null;
        } catch (JSONException e) {
            e.printStackTrace();
            jSONObject = null;
        }
        if (jSONObject == null) {
            return null;
        }
        f<T> fVar = new f<>();
        if (jSONObject.has("numFound")) {
            fVar.setNumFound(jSONObject.optInt("numFound"));
        }
        if (jSONObject.has("totalPage")) {
            fVar.setTotalPage(jSONObject.optInt("totalPage"));
        }
        if (jSONObject.has("start")) {
            fVar.setStart(jSONObject.optInt("start"));
        }
        if (jSONObject.has("isNoCopyRightForAlbum")) {
            fVar.setNoCopyRightForAlbum(jSONObject.optBoolean("isNoCopyRightForAlbum"));
        }
        if (jSONObject.has("showNumFound")) {
            fVar.setShowNumFound(jSONObject.optInt("showNumFound"));
        }
        if (jSONObject.has("q")) {
            fVar.setQ(jSONObject.optString("q"));
        }
        if (jSONObject.has("sq")) {
            fVar.setSq(jSONObject.optString("sq"));
        }
        if (jSONObject.has(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY)) {
            fVar.setSelectedSearchCategory(com.ximalaya.ting.android.host.model.search.g.parse(jSONObject.optString(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY)));
        }
        if (jSONObject.has("lowAlbum")) {
            fVar.setLowAlbum(e.parse(jSONObject.optString("lowAlbum")));
        }
        if (jSONObject.has("rq")) {
            String strOptString = jSONObject.optString("rq");
            fVar.setRq(TextUtils.isEmpty(strOptString) ? null : new b(strOptString));
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("docs");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return fVar;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                arrayList.add(com.ximalaya.ting.android.host.model.e.b.createInstance(cls, jSONArrayOptJSONArray.optString(i), true));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        fVar.setList(arrayList);
        return fVar;
    }
}
