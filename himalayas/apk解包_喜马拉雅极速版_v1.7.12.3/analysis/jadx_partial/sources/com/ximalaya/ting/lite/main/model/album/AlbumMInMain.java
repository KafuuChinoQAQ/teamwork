package com.ximalaya.ting.lite.main.model.album;

import com.google.gson.Gson;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AlbumMInMain extends AlbumM {
    public List<e> dislikeReasons;

    public AlbumMInMain() {
    }

    public AlbumMInMain(String str) {
        super(str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("dislikeReasons")) {
                this.dislikeReasons = (List) new Gson().fromJson(jSONObject.optString("dislikeReasons"), new com.google.gson.c.a<List<e>>() { // from class: com.ximalaya.ting.lite.main.model.album.AlbumMInMain.1
                }.getType());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ximalaya.ting.android.host.model.album.AlbumM
    public void parseAlbum(JSONObject jSONObject) throws JSONException {
        super.parseAlbum(jSONObject);
        if (jSONObject.has("dislikeReasons")) {
            this.dislikeReasons = (List) new Gson().fromJson(jSONObject.optString("dislikeReasons"), new com.google.gson.c.a<List<e>>() { // from class: com.ximalaya.ting.lite.main.model.album.AlbumMInMain.2
            }.getType());
        }
    }
}
