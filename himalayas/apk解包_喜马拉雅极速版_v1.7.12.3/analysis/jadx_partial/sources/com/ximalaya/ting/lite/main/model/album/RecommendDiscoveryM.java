package com.ximalaya.ting.lite.main.model.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.coloros.mcssdk.mode.Message;
import com.google.gson.Gson;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class RecommendDiscoveryM implements Parcelable {
    public static final Parcelable.Creator<RecommendDiscoveryM> CREATOR = new Parcelable.Creator<RecommendDiscoveryM>() { // from class: com.ximalaya.ting.lite.main.model.album.RecommendDiscoveryM.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RecommendDiscoveryM createFromParcel(Parcel parcel) {
            return new RecommendDiscoveryM(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RecommendDiscoveryM[] newArray(int i) {
            return new RecommendDiscoveryM[i];
        }
    };

    @com.google.gson.a.c("bubbleText")
    private String bubbleText;

    @com.google.gson.a.c(com.ximalaya.ting.android.host.xdcs.a.b.CHANNEL_ID)
    private long channelId;

    @com.google.gson.a.c("contentType")
    private String contentType;

    @com.google.gson.a.c("contentUpdatedAt")
    private long contentUpdatedAt;

    @com.google.gson.a.c("coverPath")
    private String coverPath;

    @com.google.gson.a.c("displayClass")
    private String displayClass;

    @com.google.gson.a.c("enableShare")
    private boolean enableShare;

    @com.google.gson.a.c("id")
    private int id;

    @com.google.gson.a.c("isExternalUrl")
    private boolean isExternalUrl;

    @com.google.gson.a.c("isHot")
    private boolean isHot;

    @com.google.gson.a.c("properties")
    private RecommendDiscoveryProps properties;

    @com.google.gson.a.c("sharePic")
    private String sharePic;

    @com.google.gson.a.c("subtitle")
    private String subtitle;

    @com.google.gson.a.c(Message.TITLE)
    private String title;

    @com.google.gson.a.c(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL)
    private String url;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RecommendDiscoveryM() {
    }

    public RecommendDiscoveryM(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                setId(jSONObject.optInt("id", 0));
                setTitle(jSONObject.optString(Message.TITLE, ""));
                setSubtitle(jSONObject.optString("subtitle", ""));
                setContentUpdatedAt(jSONObject.optLong("contentUpdatedAt"));
                setCoverPath(jSONObject.optString("coverPath", ""));
                setContentType(jSONObject.optString("contentType", ""));
                setUrl(jSONObject.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL));
                setEnableShare(jSONObject.optBoolean("enableShare"));
                setIsExternalUrl(jSONObject.optBoolean("isExternalUrl"));
                setSharePic(jSONObject.optString("sharePic"));
                setBubbleText(jSONObject.optString("bubbleText"));
                setProperties((RecommendDiscoveryProps) new Gson().fromJson(jSONObject.optString("properties"), RecommendDiscoveryProps.class));
                setChannelId(jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.CHANNEL_ID));
                setDisplayClass(jSONObject.optString("displayClass"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public String getContentType() {
        return this.contentType;
    }

    public void setContentType(String str) {
        this.contentType = str;
    }

    public String getCoverPath() {
        return this.coverPath;
    }

    public void setCoverPath(String str) {
        this.coverPath = str;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getUrl() {
        return this.url;
    }

    private void setUrl(String str) {
        this.url = str;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    private void setSubtitle(String str) {
        this.subtitle = str;
    }

    public boolean isHot() {
        return this.isHot;
    }

    public String getBubbleText() {
        return this.bubbleText;
    }

    private void setBubbleText(String str) {
        this.bubbleText = str;
    }

    public void setIsHot(boolean z) {
        this.isHot = z;
    }

    public boolean isEnableShare() {
        return this.enableShare;
    }

    private void setEnableShare(boolean z) {
        this.enableShare = z;
    }

    public String getSharePic() {
        return this.sharePic;
    }

    private void setSharePic(String str) {
        this.sharePic = str;
    }

    public boolean isExternalUrl() {
        return this.isExternalUrl;
    }

    private void setIsExternalUrl(boolean z) {
        this.isExternalUrl = z;
    }

    public long getContentUpdatedAt() {
        return this.contentUpdatedAt;
    }

    private void setContentUpdatedAt(long j) {
        this.contentUpdatedAt = j;
    }

    public RecommendDiscoveryProps getProperties() {
        return this.properties;
    }

    public void setProperties(RecommendDiscoveryProps recommendDiscoveryProps) {
        this.properties = recommendDiscoveryProps;
    }

    public long getChannelId() {
        return this.channelId;
    }

    public RecommendDiscoveryM setChannelId(long j) {
        this.channelId = j;
        return this;
    }

    public String getDisplayClass() {
        return this.displayClass;
    }

    public void setDisplayClass(String str) {
        this.displayClass = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeString(this.title);
        parcel.writeString(this.subtitle);
        parcel.writeString(this.coverPath);
        parcel.writeString(this.contentType);
        parcel.writeString(this.url);
        parcel.writeString(this.sharePic);
        parcel.writeByte(this.enableShare ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isHot ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isExternalUrl ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.contentUpdatedAt);
        parcel.writeString(this.bubbleText);
        parcel.writeParcelable(this.properties, i);
        parcel.writeLong(this.channelId);
        parcel.writeString(this.displayClass);
    }

    protected RecommendDiscoveryM(Parcel parcel) {
        this.id = parcel.readInt();
        this.title = parcel.readString();
        this.subtitle = parcel.readString();
        this.coverPath = parcel.readString();
        this.contentType = parcel.readString();
        this.url = parcel.readString();
        this.sharePic = parcel.readString();
        this.enableShare = parcel.readByte() != 0;
        this.isHot = parcel.readByte() != 0;
        this.isExternalUrl = parcel.readByte() != 0;
        this.contentUpdatedAt = parcel.readLong();
        this.bubbleText = parcel.readString();
        this.properties = (RecommendDiscoveryProps) parcel.readParcelable(RecommendDiscoveryProps.class.getClassLoader());
        this.channelId = parcel.readLong();
        this.displayClass = parcel.readString();
    }
}
