package com.ximalaya.ting.android.host.model.search;

import com.coloros.mcssdk.mode.Message;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.opensdk.model.c.a {
    private boolean isNoCopyright;
    private boolean isOfficialPublish;
    private boolean isPaid;
    private String keyword;
    private int originalStatus;
    private long play;
    private k trackDoc;
    private int tracks;
    private int vipFreeType;

    public long getPlay() {
        return this.play;
    }

    public void setPlay(long j) {
        this.play = j;
    }

    public k getTrackDoc() {
        return this.trackDoc;
    }

    public void setTrackDoc(k kVar) {
        this.trackDoc = kVar;
    }

    public boolean isOfficialPublish() {
        return this.isOfficialPublish;
    }

    public void setOfficialPublish(boolean z) {
        this.isOfficialPublish = z;
    }

    public boolean isPaid() {
        return this.isPaid;
    }

    public void setPaid(boolean z) {
        this.isPaid = z;
    }

    public int getVipFreeType() {
        return this.vipFreeType;
    }

    public void setVipFreeType(int i) {
        this.vipFreeType = i;
    }

    public a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            setCategoryName(jSONObject.optString(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY));
            setHightlightAlbumTitle(jSONObject.optString(Message.TITLE));
            setAlbumId(jSONObject.optLong("id"));
            setCoverUrlSmall(jSONObject.optString("cover_path"));
            setKeyword(jSONObject.optString(Message.TITLE));
            setTracks(jSONObject.optInt("trackCount"));
            setPlay(jSONObject.optLong("playCount"));
            setNoCopyright(jSONObject.optBoolean("isNoCopyright"));
            if (jSONObject.has("trackDoc")) {
                setTrackDoc(new k(jSONObject.optString("trackDoc")));
            }
            if (jSONObject.has("is_paid")) {
                setPaid(jSONObject.optBoolean("is_paid"));
            }
            if (jSONObject.has("vipFreeType")) {
                setVipFreeType(jSONObject.optInt("vipFreeType"));
            }
            if (jSONObject.has("originalStatus")) {
                setOriginalStatus(jSONObject.optInt("originalStatus"));
            }
            if (jSONObject.has("isOfficialPublish")) {
                setOfficialPublish(jSONObject.getBoolean("isOfficialPublish"));
            }
            if (jSONObject.has("contractStatus")) {
                int iOptInt = jSONObject.optInt("contractStatus");
                boolean z = true;
                if (iOptInt != 1) {
                    z = false;
                }
                setOfficialPublish(z);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public String getKeyword() {
        return this.keyword;
    }

    public void setKeyword(String str) {
        this.keyword = str;
    }

    public int getTracks() {
        return this.tracks;
    }

    public void setTracks(int i) {
        this.tracks = i;
    }

    public boolean isNoCopyright() {
        return this.isNoCopyright;
    }

    public void setNoCopyright(boolean z) {
        this.isNoCopyright = z;
    }

    public boolean isOriginal() {
        return this.originalStatus == 1;
    }

    public boolean canShowOriginalTag() {
        if (AlbumM.allowShowOriginalTag()) {
            return isOriginal();
        }
        return false;
    }

    public int getOriginalStatus() {
        return this.originalStatus;
    }

    public void setOriginalStatus(int i) {
        this.originalStatus = i;
    }
}
