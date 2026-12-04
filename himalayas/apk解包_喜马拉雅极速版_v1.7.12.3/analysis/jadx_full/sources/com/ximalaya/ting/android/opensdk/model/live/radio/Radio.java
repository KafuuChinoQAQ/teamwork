package com.ximalaya.ting.android.opensdk.model.live.radio;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.a.c;
import com.umeng.analytics.pro.b;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;

/* JADX INFO: loaded from: classes2.dex */
public class Radio extends PlayableModel implements Parcelable {
    public static final Parcelable.Creator<Radio> CREATOR = new Parcelable.Creator<Radio>() { // from class: com.ximalaya.ting.android.opensdk.model.live.radio.Radio.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Radio[] newArray(int i) {
            return new Radio[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Radio createFromParcel(Parcel parcel) {
            Radio radio = new Radio();
            radio.readFromParcel(parcel);
            return radio;
        }
    };
    private long activityId;

    @c("cover_url_large")
    private String coverUrlLarge;

    @c("cover_url_small")
    private String coverUrlSmall;

    @c(b.q)
    private long endTime;
    private boolean isActivityLive = false;

    @c("update_at")
    private long programId;

    @c("program_name")
    private String programName;

    @c("radio_desc")
    private String radioDesc;

    @c("radio_name")
    private String radioName;

    @c("radio_play_count")
    private int radioPlayCount;
    private String radioType;

    @c("rate24_aac_url")
    private String rate24AacUrl;

    @c("rate24_ts_url")
    private String rate24TsUrl;

    @c("rate64_aac_url")
    private String rate64AacUrl;

    @c("rate64_ts_url")
    private String rate64TsUrl;

    @c("schedule_id")
    private long scheduleID;
    private String shareUrl;

    @c(b.p)
    private long startTime;

    @c("support_bitrates")
    private int[] supportBitrates;
    private long updateAt;

    @Override // com.ximalaya.ting.android.opensdk.model.PlayableModel, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getRadioName() {
        return this.radioName;
    }

    public void setRadioName(String str) {
        this.radioName = str;
    }

    public String getRadioDesc() {
        return this.radioDesc;
    }

    public void setRadioDesc(String str) {
        this.radioDesc = str;
    }

    public String getProgramName() {
        return this.programName;
    }

    public long getProgramId() {
        return this.programId;
    }

    public void setProgramId(long j) {
        this.programId = j;
    }

    public void setProgramName(String str) {
        this.programName = str;
    }

    public long getScheduleID() {
        return this.scheduleID;
    }

    public void setScheduleID(long j) {
        this.scheduleID = j;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public void setStartTime(long j) {
        this.startTime = j;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public void setEndTime(long j) {
        this.endTime = j;
    }

    public int[] getSupportBitrates() {
        return this.supportBitrates;
    }

    public void setSupportBitrates(int[] iArr) {
        this.supportBitrates = iArr;
    }

    public String getRate24AacUrl() {
        return this.rate24AacUrl;
    }

    public void setRate24AacUrl(String str) {
        this.rate24AacUrl = str;
    }

    public String getRate24TsUrl() {
        return this.rate24TsUrl;
    }

    public void setRate24TsUrl(String str) {
        this.rate24TsUrl = str;
    }

    public String getRate64AacUrl() {
        return this.rate64AacUrl;
    }

    public void setRate64AacUrl(String str) {
        this.rate64AacUrl = str;
    }

    public String getRate64TsUrl() {
        return this.rate64TsUrl;
    }

    public void setRate64TsUrl(String str) {
        this.rate64TsUrl = str;
    }

    public int getRadioPlayCount() {
        return this.radioPlayCount;
    }

    public void setRadioPlayCount(int i) {
        this.radioPlayCount = i;
    }

    public String getCoverUrlSmall() {
        return this.coverUrlSmall;
    }

    public void setCoverUrlSmall(String str) {
        this.coverUrlSmall = str;
    }

    public String getCoverUrlLarge() {
        return this.coverUrlLarge;
    }

    public void setCoverUrlLarge(String str) {
        this.coverUrlLarge = str;
    }

    public long getUpdateAt() {
        return this.updateAt;
    }

    public void setUpdateAt(long j) {
        this.updateAt = j;
    }

    public String getRadioType() {
        return this.radioType;
    }

    public Radio setRadioType(String str) {
        this.radioType = str;
        return this;
    }

    @Override // com.ximalaya.ting.android.opensdk.model.PlayableModel, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.radioName);
        parcel.writeString(this.radioDesc);
        parcel.writeString(this.programName);
        parcel.writeLong(this.scheduleID);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        int[] iArr = this.supportBitrates;
        int length = iArr == null ? 0 : iArr.length;
        parcel.writeInt(length);
        if (length > 0) {
            parcel.writeIntArray(this.supportBitrates);
        }
        parcel.writeString(this.rate24AacUrl);
        parcel.writeString(this.rate24TsUrl);
        parcel.writeString(this.rate64AacUrl);
        parcel.writeString(this.rate64TsUrl);
        parcel.writeInt(this.radioPlayCount);
        parcel.writeString(this.coverUrlSmall);
        parcel.writeString(this.coverUrlLarge);
        parcel.writeLong(this.updateAt);
        parcel.writeString(this.shareUrl);
        parcel.writeInt(this.isActivityLive ? 1 : 0);
        parcel.writeLong(this.activityId);
    }

    @Override // com.ximalaya.ting.android.opensdk.model.PlayableModel
    public void readFromParcel(Parcel parcel) {
        super.readFromParcel(parcel);
        setRadioName(parcel.readString());
        setRadioDesc(parcel.readString());
        setProgramName(parcel.readString());
        setScheduleID(parcel.readLong());
        setStartTime(parcel.readLong());
        setEndTime(parcel.readLong());
        int i = parcel.readInt();
        if (i > 0) {
            int[] iArr = new int[i];
            parcel.readIntArray(iArr);
            setSupportBitrates(iArr);
        }
        setRate24AacUrl(parcel.readString());
        setRate24TsUrl(parcel.readString());
        setRate64AacUrl(parcel.readString());
        setRate64TsUrl(parcel.readString());
        setRadioPlayCount(parcel.readInt());
        setCoverUrlSmall(parcel.readString());
        setCoverUrlLarge(parcel.readString());
        setUpdateAt(parcel.readLong());
        setShareUrl(parcel.readString());
        setActivityLive(parcel.readInt() != 0);
        setActivityId(parcel.readLong());
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public boolean isActivityLive() {
        return this.isActivityLive;
    }

    public void setActivityLive(boolean z) {
        this.isActivityLive = z;
    }

    public long getActivityId() {
        return this.activityId;
    }

    public void setActivityId(long j) {
        this.activityId = j;
    }

    public String getValidCover() {
        if (TextUtils.isEmpty(this.coverUrlSmall)) {
            return !TextUtils.isEmpty(this.coverUrlLarge) ? this.coverUrlLarge : "";
        }
        return this.coverUrlSmall;
    }
}
