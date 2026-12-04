package com.ximalaya.ting.android.host.model.k;

import com.coloros.mcssdk.mode.Message;
import com.google.gson.a.c;
import com.ximalaya.ting.lite.main.model.album.h;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static final int CHECKIN_DISABLE = 0;
    public static final int CHECKIN_DONE = 2;
    public static final int CHECKIN_UNDONE = 1;

    @c(Message.MESSAGE)
    private String checkInMessage;

    @c("checkInStatus")
    private int checkInStatus;
    private String coverPath;
    private boolean hasGroupInfo;

    @c(value = "id", zk = {h.RECOMMEND_TARGET_GROUP_ID})
    private long id;
    private String intro;
    private int memberCount;
    private String name;
    private int openType;
    private int status;

    public long getId() {
        return this.id;
    }

    public void setId(long j) {
        this.id = j;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getIntro() {
        return this.intro;
    }

    public void setIntro(String str) {
        this.intro = str;
    }

    public int getOpenType() {
        return this.openType;
    }

    public void setOpenType(int i) {
        this.openType = i;
    }

    public int getMemberCount() {
        return this.memberCount;
    }

    public void setMemberCount(int i) {
        this.memberCount = i;
    }

    public String getCoverPath() {
        return this.coverPath;
    }

    public void setCoverPath(String str) {
        this.coverPath = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public a() {
    }

    public a(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.has("id")) {
                setId(jSONObject.optLong("id", 0L));
            } else if (jSONObject.has(h.RECOMMEND_TARGET_GROUP_ID)) {
                setId(jSONObject.optLong(h.RECOMMEND_TARGET_GROUP_ID, 0L));
            }
            setName(jSONObject.optString("name"));
            setIntro(jSONObject.optString("intro"));
            setOpenType(jSONObject.optInt("openType"));
            setMemberCount(jSONObject.optInt("memberCount"));
            setCoverPath(jSONObject.optString("coverPath"));
            setStatus(jSONObject.optInt("status"));
            setCheckInStatus(jSONObject.optInt("checkInStatus"));
            setCheckInMessage(jSONObject.optString(Message.MESSAGE));
        }
    }

    public boolean isHasGroupInfo() {
        return this.hasGroupInfo;
    }

    public void setHasGroupInfo(boolean z) {
        this.hasGroupInfo = z;
    }

    public String getCheckInMessage() {
        return this.checkInMessage;
    }

    public void setCheckInMessage(String str) {
        this.checkInMessage = str;
    }

    public int getCheckInStatus() {
        return this.checkInStatus;
    }

    public void setCheckInStatus(int i) {
        this.checkInStatus = i;
    }
}
