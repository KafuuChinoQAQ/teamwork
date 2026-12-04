package com.ximalaya.ting.android.host.model.h;

import com.google.gson.a.c;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.album.SubordinatedAlbum;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    @c(value = "activityTag", zk = {"activityLabel"})
    private String activityTag;
    private int breakSecond;
    private long campGroupId;
    private long childId;
    private String childTitle;
    private long deleteTime;
    private String deviceId;
    private String deviceName;
    private int deviceType;
    private int direction = 0;
    private long endedAt;
    private boolean isPaid;
    private boolean isSubscribe;
    private boolean isVipFree;
    private String itemCoverUrl;
    private long itemId;
    private String itemTitle;
    private int length;
    private int platform;
    private long startedAt;
    private int type;
    private long uid;
    private int vipFreeType;

    public b() {
    }

    public b(long j, long j2, int i, long j3, long j4, int i2, long j5) {
        this.startedAt = j;
        this.endedAt = j2;
        this.type = i;
        this.itemId = j3;
        this.childId = j4;
        this.breakSecond = i2;
        this.deleteTime = j5;
    }

    public JSONObject getMergeHistoryJsonObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.startedAt == this.endedAt) {
                jSONObject.put("endedAt", String.valueOf(System.currentTimeMillis()));
            } else {
                jSONObject.put("endedAt", String.valueOf(this.endedAt));
            }
            jSONObject.put("startedAt", String.valueOf(this.startedAt));
            jSONObject.put("type", String.valueOf(this.type));
            jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_ID, String.valueOf(this.itemId));
            jSONObject.put("childId", String.valueOf(this.childId));
            jSONObject.put("breakSecond", String.valueOf(this.breakSecond));
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public JSONObject getBatchDeleteHistoryJsonObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", String.valueOf(this.type));
            jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_ID, String.valueOf(this.itemId));
            jSONObject.put("childId", String.valueOf(this.childId));
            jSONObject.put("deleteTime", String.valueOf(this.deleteTime));
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public Track getCloudTrack() {
        Track track = new Track();
        track.setKind("track");
        SubordinatedAlbum subordinatedAlbum = new SubordinatedAlbum();
        subordinatedAlbum.setAlbumTitle(this.itemTitle);
        subordinatedAlbum.setAlbumId(this.itemId);
        subordinatedAlbum.setCoverUrlSmall(this.itemCoverUrl);
        track.setCoverUrlLarge(this.itemCoverUrl);
        track.setAlbum(subordinatedAlbum);
        track.setDataId(this.childId);
        track.setTrackTitle(this.childTitle);
        track.setUid(this.uid);
        track.setPaid(this.isPaid);
        track.setDuration(this.length);
        track.setLastPlayedMills(this.breakSecond * 1000);
        return track;
    }

    public Track getLiveTrack() {
        Track track = new Track();
        track.setKind(PlayableModel.KIND_LIVE_FLV);
        track.setDataId(this.itemId);
        track.setTrackTitle(this.itemTitle);
        track.setTrackIntro(this.childTitle);
        track.setCoverUrlSmall(this.itemCoverUrl);
        track.setCreatedAt(this.startedAt);
        return track;
    }

    public Radio getCloudRadio() {
        Radio radio = new Radio();
        radio.setKind(PlayableModel.KIND_SCHEDULE);
        radio.setCoverUrlSmall(this.itemCoverUrl);
        radio.setDataId(this.itemId);
        radio.setProgramId(this.childId);
        radio.setRadioName(this.itemTitle);
        radio.setProgramName(this.childTitle);
        radio.setUpdateAt(this.endedAt);
        return radio;
    }

    public String getChildTitle() {
        return this.childTitle;
    }

    public void setChildTitle(String str) {
        this.childTitle = str;
    }

    public String getItemCoverUrl() {
        return this.itemCoverUrl;
    }

    public void setItemCoverUrl(String str) {
        this.itemCoverUrl = str;
    }

    public String getItemTitle() {
        return this.itemTitle;
    }

    public void setItemTitle(String str) {
        this.itemTitle = str;
    }

    public long getUid() {
        return this.uid;
    }

    public void setUid(long j) {
        this.uid = j;
    }

    public boolean isSubscribe() {
        return this.isSubscribe;
    }

    public void setSubscribe(boolean z) {
        this.isSubscribe = z;
    }

    public long getDeleteTime() {
        return this.deleteTime;
    }

    public void setDeleteTime(long j) {
        this.deleteTime = j;
    }

    public int getDeviceType() {
        return this.deviceType;
    }

    public void setDeviceType(int i) {
        this.deviceType = i;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public int getPlatform() {
        return this.platform;
    }

    public int getLength() {
        return this.length;
    }

    public void setLength(int i) {
        this.length = i;
    }

    public int getDirection() {
        return this.direction;
    }

    public void setDirection(int i) {
        this.direction = i;
    }

    public void setPlatform(int i) {
        this.platform = i;
    }

    public long getStartedAt() {
        return this.startedAt;
    }

    public void setStartedAt(long j) {
        this.startedAt = j;
    }

    public long getEndedAt() {
        return this.endedAt;
    }

    public void setEndedAt(long j) {
        this.endedAt = j;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public long getItemId() {
        return this.itemId;
    }

    public void setItemId(long j) {
        this.itemId = j;
    }

    public long getChildId() {
        return this.childId;
    }

    public void setChildId(long j) {
        this.childId = j;
    }

    public int getBreakSecond() {
        return this.breakSecond;
    }

    public void setBreakSecond(int i) {
        this.breakSecond = i;
    }

    public boolean isPaid() {
        return this.isPaid;
    }

    public void setPaid(boolean z) {
        this.isPaid = z;
    }

    public String getActivityTag() {
        return this.activityTag;
    }

    public long getCampGroupId() {
        return this.campGroupId;
    }

    public int getVipFreeType() {
        return this.vipFreeType;
    }

    public void setVipFreeType(int i) {
        this.vipFreeType = i;
    }

    public boolean isVipFree() {
        return this.isVipFree;
    }

    public void setVipFree(boolean z) {
        this.isVipFree = z;
    }
}
