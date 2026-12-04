package com.ximalaya.ting.android.host.model.album;

import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private String coverSmall;
    private String name;
    private String nickName;
    private long playCount;
    private long roomId;
    private long uid;

    public e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        setUid(jSONObject.optLong(Oauth2AccessToken.KEY_UID));
        setNickName(jSONObject.optString("nickname"));
        setRoomId(jSONObject.optLong("roomId"));
        setName(jSONObject.optString("name"));
        setCoverSmall(jSONObject.optString("coverSmall"));
        setPlayCount(jSONObject.optLong("playCount"));
    }

    public long getUid() {
        return this.uid;
    }

    public void setUid(long j) {
        this.uid = j;
    }

    public String getNickName() {
        return this.nickName;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public long getRoomId() {
        return this.roomId;
    }

    public void setRoomId(long j) {
        this.roomId = j;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getCoverSmall() {
        return this.coverSmall;
    }

    public void setCoverSmall(String str) {
        this.coverSmall = str;
    }

    public long getPlayCount() {
        return this.playCount;
    }

    public void setPlayCount(long j) {
        this.playCount = j;
    }
}
