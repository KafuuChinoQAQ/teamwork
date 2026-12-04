package com.ximalaya.ting.lite.main.model.album;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.host.model.ad.AnchorAlbumAd;
import com.ximalaya.ting.android.host.model.album.r;
import com.ximalaya.ting.android.host.model.track.TrackM;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class RecommendTrackItem extends TrackM {
    private AnchorAlbumAd adInfo;
    private boolean clicked;
    private List<e> dislikeReasons;
    private List<f> friendsFocus;
    private int mModuleIndex;
    private String mModuleTitle;
    private boolean mShowDivider;
    private boolean mShowLongClickGuide;
    private r recInfo;

    public RecommendTrackItem(String str) {
        super(str);
    }

    @Override // com.ximalaya.ting.android.host.model.track.TrackM
    public void fillProperties(JSONObject jSONObject) {
        super.fillProperties(jSONObject);
        if (jSONObject.has("dislikeReasons")) {
            this.dislikeReasons = (List) new Gson().fromJson(jSONObject.optString("dislikeReasons"), new com.google.gson.c.a<List<e>>() { // from class: com.ximalaya.ting.lite.main.model.album.RecommendTrackItem.1
            }.getType());
        }
        if (jSONObject.has("recInfo")) {
            this.recInfo = (r) new Gson().fromJson(jSONObject.optString("recInfo"), r.class);
        }
        if (jSONObject.has("adInfo")) {
            this.adInfo = (AnchorAlbumAd) new Gson().fromJson(jSONObject.optString("adInfo"), AnchorAlbumAd.class);
        }
        if (jSONObject.has("friendsFocus")) {
            this.friendsFocus = (List) new Gson().fromJson(jSONObject.optString("friendsFocus"), new com.google.gson.c.a<List<f>>() { // from class: com.ximalaya.ting.lite.main.model.album.RecommendTrackItem.2
            }.getType());
        }
    }

    public List<e> getDislikeReasons() {
        return this.dislikeReasons;
    }

    public r getRecInfo() {
        return this.recInfo;
    }

    public void setRecInfo(r rVar) {
        this.recInfo = rVar;
    }

    public boolean isClicked() {
        return this.clicked;
    }

    public void setClicked(boolean z) {
        this.clicked = z;
    }

    public AnchorAlbumAd getAdInfo() {
        return this.adInfo;
    }

    public void setAdInfo(AnchorAlbumAd anchorAlbumAd) {
        this.adInfo = anchorAlbumAd;
    }

    @Override // com.ximalaya.ting.android.opensdk.model.track.Track
    public String getTrackTitle() {
        AnchorAlbumAd anchorAlbumAd = this.adInfo;
        if (anchorAlbumAd != null && !TextUtils.isEmpty(anchorAlbumAd.getName())) {
            return this.adInfo.getName();
        }
        return super.getTrackTitle();
    }

    @Override // com.ximalaya.ting.android.opensdk.model.track.Track
    public String getTrackIntro() {
        AnchorAlbumAd anchorAlbumAd = this.adInfo;
        if (anchorAlbumAd != null && !TextUtils.isEmpty(anchorAlbumAd.getDescription())) {
            return this.adInfo.getDescription();
        }
        return super.getTrackIntro();
    }

    @Override // com.ximalaya.ting.android.opensdk.model.track.Track
    public String getCoverUrlSmall() {
        AnchorAlbumAd anchorAlbumAd = this.adInfo;
        if (anchorAlbumAd != null && !TextUtils.isEmpty(anchorAlbumAd.getImageUrl())) {
            return this.adInfo.getImageUrl();
        }
        return super.getCoverUrlSmall();
    }

    @Override // com.ximalaya.ting.android.opensdk.model.track.Track
    public String getCoverUrlMiddle() {
        AnchorAlbumAd anchorAlbumAd = this.adInfo;
        if (anchorAlbumAd != null && !TextUtils.isEmpty(anchorAlbumAd.getImageUrl())) {
            return this.adInfo.getImageUrl();
        }
        return super.getCoverUrlMiddle();
    }

    @Override // com.ximalaya.ting.android.opensdk.model.track.Track
    public String getCoverUrlLarge() {
        AnchorAlbumAd anchorAlbumAd = this.adInfo;
        if (anchorAlbumAd != null && !TextUtils.isEmpty(anchorAlbumAd.getImageUrl())) {
            return this.adInfo.getImageUrl();
        }
        return super.getCoverUrlLarge();
    }

    @Override // com.ximalaya.ting.android.opensdk.model.track.Track
    public String getValidCover() {
        if (!TextUtils.isEmpty(getCoverUrlLarge())) {
            return getCoverUrlLarge();
        }
        if (TextUtils.isEmpty(getCoverUrlMiddle())) {
            return !TextUtils.isEmpty(getCoverUrlSmall()) ? getCoverUrlSmall() : "";
        }
        return getCoverUrlMiddle();
    }

    public boolean isShowLongClickGuide() {
        return this.mShowLongClickGuide;
    }

    public void setShowLongClickGuide(boolean z) {
        this.mShowLongClickGuide = z;
    }

    public void setModuleTitle(String str) {
        this.mModuleTitle = str;
    }

    public String getModuleTitle() {
        return this.mModuleTitle;
    }

    public boolean isShowDivider() {
        return this.mShowDivider;
    }

    public void setShowDivider(boolean z) {
        this.mShowDivider = z;
    }

    public List<f> getFriendsFocus() {
        return this.friendsFocus;
    }

    public void setFriendsFocus(List<f> list) {
        this.friendsFocus = list;
    }

    public int getModuleIndex() {
        return this.mModuleIndex;
    }

    public void setModuleIndex(int i) {
        this.mModuleIndex = i;
    }
}
