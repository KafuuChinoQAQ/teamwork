package com.ximalaya.ting.android.opensdk.model.track;

import com.ximalaya.ting.android.opensdk.b.e;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class a<T extends PlayableModel> extends e {
    private Map<String, String> params;
    private int playIndex;

    @com.google.gson.a.c("total_count")
    private int totalCount;

    @com.google.gson.a.c("total_page")
    private int totalPage;

    @com.google.gson.a.c(value = "tracks", zk = {"paid_tracks"})
    private List<T> tracks;

    public void updateCommonTrackList(a aVar) {
        if (aVar == null) {
            return;
        }
        this.params = aVar.params;
        this.totalCount = aVar.totalCount;
        this.totalPage = aVar.totalPage;
        List<T> list = this.tracks;
        if (list != null) {
            list.addAll(aVar.tracks);
        } else {
            this.tracks = aVar.tracks;
        }
    }

    public void updateCommonTrackList(int i, a aVar) {
        this.params = aVar.params;
        this.totalCount = aVar.totalCount;
        this.totalPage = aVar.totalPage;
        List<T> list = this.tracks;
        if (list != null) {
            list.addAll(i, aVar.tracks);
        } else {
            this.tracks = aVar.tracks;
        }
    }

    public void cloneCommonTrackList(a aVar) {
        this.params = aVar.params;
        this.totalCount = aVar.totalCount;
        this.totalPage = aVar.totalPage;
        List<T> list = this.tracks;
        if (list != null) {
            list.clear();
        } else {
            this.tracks = new ArrayList();
        }
        this.tracks.addAll(aVar.tracks);
    }

    public void updateCommonParams(a aVar) {
        this.params = aVar.params;
        this.totalCount = aVar.totalCount;
        this.totalPage = aVar.totalPage;
    }

    public static a<Track> newInstance() {
        a<Track> aVar = new a<>();
        aVar.setTracks(new ArrayList());
        return aVar;
    }

    public List<T> getTracks() {
        return this.tracks;
    }

    public void setTracks(List<T> list) {
        this.tracks = list;
    }

    public Map<String, String> getParams() {
        return this.params;
    }

    public void setParams(Map<String, String> map) {
        this.params = map;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(int i) {
        this.totalCount = i;
    }

    public int getTotalPage() {
        return this.totalPage;
    }

    public void setTotalPage(int i) {
        this.totalPage = i;
    }

    public String toString() {
        return "CommonTrackList [tracks=" + this.tracks + ", params=" + this.params + ", totalCount=" + this.totalCount + ", totalPage=" + this.totalPage + "]";
    }

    public int getPlayIndex() {
        return this.playIndex;
    }

    public void setPlayIndex(int i) {
        this.playIndex = i;
    }
}
