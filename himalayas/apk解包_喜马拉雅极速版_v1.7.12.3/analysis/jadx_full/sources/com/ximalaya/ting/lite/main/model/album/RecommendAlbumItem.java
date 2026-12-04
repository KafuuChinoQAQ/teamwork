package com.ximalaya.ting.lite.main.model.album;

import com.google.gson.Gson;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class RecommendAlbumItem extends AlbumMInMain {
    public static final String HOT_ALBUM = "HOT_ALBUM";
    public static final String NORMAL_ALBUM = "COMMON_ALBUM";
    private boolean clicked;
    private List<f> friendsFocus;
    private int mModuleIndex;
    private String mModuleTitle;
    private boolean mShowLongClickGuide;
    private String uiType;

    public RecommendAlbumItem(String str) {
        super(str);
    }

    @Override // com.ximalaya.ting.lite.main.model.album.AlbumMInMain, com.ximalaya.ting.android.host.model.album.AlbumM
    public void parseAlbum(JSONObject jSONObject) throws JSONException {
        super.parseAlbum(jSONObject);
        setUiType(jSONObject.optString("uiType"));
        if (jSONObject.has("friendsFocus")) {
            this.friendsFocus = (List) new Gson().fromJson(jSONObject.optString("friendsFocus"), new com.google.gson.c.a<List<f>>() { // from class: com.ximalaya.ting.lite.main.model.album.RecommendAlbumItem.1
            }.getType());
        }
    }

    public String getUiType() {
        return this.uiType;
    }

    public void setUiType(String str) {
        this.uiType = str;
    }

    public boolean isClicked() {
        return this.clicked;
    }

    public void setClicked(boolean z) {
        this.clicked = z;
    }

    public boolean isShowLongClickGuide() {
        return this.mShowLongClickGuide;
    }

    public void setShowLongClickGuide(boolean z) {
        this.mShowLongClickGuide = z;
    }

    public List<f> getFriendsFocus() {
        return this.friendsFocus;
    }

    public void setFriendsFocus(List<f> list) {
        this.friendsFocus = list;
    }

    public String getModuleTitle() {
        return this.mModuleTitle;
    }

    public void setModuleTitle(String str) {
        this.mModuleTitle = str;
    }

    public int getModuleIndex() {
        return this.mModuleIndex;
    }

    public void setModuleIndex(int i) {
        this.mModuleIndex = i;
    }
}
