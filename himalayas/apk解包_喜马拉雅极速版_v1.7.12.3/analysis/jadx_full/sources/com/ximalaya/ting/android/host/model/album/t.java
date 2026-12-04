package com.ximalaya.ting.android.host.model.album;

import com.coloros.mcssdk.mode.Message;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class t {
    private long albumId;
    private String coverSmall;
    private String intro;
    private String recSrc;
    private String recTrack;
    private String title;

    public static t parseResult(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            t tVar = new t();
            tVar.setCoverSmall(jSONObject.optString("coverSmall"));
            tVar.setIntro(jSONObject.optString("intro"));
            tVar.setTitle(jSONObject.optString(Message.TITLE));
            tVar.setAlbumId(jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID));
            tVar.setRecSrc(jSONObject.optString("recSrc"));
            tVar.setRecTrack(jSONObject.optString("recTrack"));
            return tVar;
        } catch (Exception e) {
            com.ximalaya.ting.android.xmutil.d.e(e);
            return null;
        }
    }

    public long getAlbumId() {
        return this.albumId;
    }

    public void setAlbumId(long j) {
        this.albumId = j;
    }

    public String getCoverSmall() {
        return this.coverSmall;
    }

    public void setCoverSmall(String str) {
        this.coverSmall = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getIntro() {
        return this.intro;
    }

    public void setIntro(String str) {
        this.intro = str;
    }

    public String getRecSrc() {
        return this.recSrc;
    }

    public void setRecSrc(String str) {
        this.recSrc = str;
    }

    public String getRecTrack() {
        return this.recTrack;
    }

    public void setRecTrack(String str) {
        this.recTrack = str;
    }
}
