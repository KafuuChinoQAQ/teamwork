package com.ximalaya.ting.lite.main.model.album;

import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private int id;
    private String title;
    private List<Track> trackMList;

    public m(JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("list");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return;
            }
            this.trackMList = new ArrayList(jSONArrayOptJSONArray.length());
            this.id = jSONObject.optInt("id");
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                this.trackMList.add(new TrackM(jSONArrayOptJSONArray.optJSONObject(i).toString()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getId() {
        return this.id;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getTitle() {
        return this.title;
    }

    public List<Track> getTrackMList() {
        return this.trackMList;
    }
}
