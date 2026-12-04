package com.ximalaya.ting.android.host.model.album;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private List<AlbumM> albumRecommends;
    private int maxPageId;
    private int pageId;
    private int pageSize;
    private int totalCount;

    public int getPageId() {
        return this.pageId;
    }

    public void setPageId(int i) {
        this.pageId = i;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(int i) {
        this.pageSize = i;
    }

    public int getMaxPageId() {
        return this.maxPageId;
    }

    public void setMaxPageId(int i) {
        this.maxPageId = i;
    }

    public List<AlbumM> getAlbumRecommendsList() {
        return this.albumRecommends;
    }

    public void setAlbumRecommendsList(List<AlbumM> list) {
        this.albumRecommends = list;
    }

    public g() {
    }

    public g(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null) {
            return;
        }
        setPageId(jSONObject.optInt("pageId", -1));
        setPageSize(jSONObject.optInt("pageSize", -1));
        setMaxPageId(jSONObject.optInt("pageSize", -1));
        setTotalCount(jSONObject.optInt("totalCount", -1));
        if (!jSONObject.has("list") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("list")) == null || jSONArrayOptJSONArray.length() <= 0) {
            return;
        }
        this.albumRecommends = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                AlbumM albumM = new AlbumM();
                albumM.parseAlbum(jSONArrayOptJSONArray.getJSONObject(i));
                this.albumRecommends.add(albumM);
            } catch (JSONException e) {
                com.ximalaya.ting.android.xmutil.d.e("AlbumRecommends", com.ximalaya.ting.android.player.a.d.r(e));
            }
        }
    }

    public g(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        this.albumRecommends = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                AlbumM albumM = new AlbumM();
                albumM.parseAlbum(jSONArray.getJSONObject(i));
                this.albumRecommends.add(albumM);
            } catch (JSONException e) {
                com.ximalaya.ting.android.xmutil.d.e("AlbumRecommends", com.ximalaya.ting.android.player.a.d.r(e));
            }
        }
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(int i) {
        this.totalCount = i;
    }
}
