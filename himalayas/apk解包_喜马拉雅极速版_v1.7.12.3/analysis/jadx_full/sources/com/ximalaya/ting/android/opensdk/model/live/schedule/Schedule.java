package com.ximalaya.ting.android.opensdk.model.live.schedule;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.a.c;
import com.umeng.analytics.pro.b;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.live.program.Program;

/* JADX INFO: loaded from: classes2.dex */
public class Schedule extends PlayableModel implements Parcelable {
    public static final Parcelable.Creator<Schedule> CREATOR = new Parcelable.Creator<Schedule>() { // from class: com.ximalaya.ting.android.opensdk.model.live.schedule.Schedule.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Schedule[] newArray(int i) {
            return new Schedule[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Schedule createFromParcel(Parcel parcel) {
            Schedule schedule = new Schedule();
            schedule.readFromParcel(parcel);
            return schedule;
        }
    };

    @c(b.q)
    private String endTime;

    @c("listen_back_url")
    private String listenBackUrl;

    @c("play_type")
    private int playType;

    @c("radio_id")
    private long radioId;
    private String radioName;
    private int radioPlayCount;

    @c("related_program")
    private Program relatedProgram;

    @c(b.p)
    private String startTime;

    @c("update_at")
    private long updateAt;

    @Override // com.ximalaya.ting.android.opensdk.model.PlayableModel, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getRealBeginTime() {
        int length;
        if (!TextUtils.isEmpty(this.startTime) && (length = this.startTime.split(Constants.COLON_SEPARATOR).length) > 2) {
            return this.startTime.split(Constants.COLON_SEPARATOR, length - 1)[length - 2];
        }
        return this.startTime;
    }

    public String getRealOverTime() {
        int length;
        if (!TextUtils.isEmpty(this.endTime) && (length = this.endTime.split(Constants.COLON_SEPARATOR).length) > 2) {
            return this.endTime.split(Constants.COLON_SEPARATOR, length - 1)[length - 2];
        }
        return this.endTime;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setStartTime(String str) {
        this.startTime = str;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public void setEndTime(String str) {
        this.endTime = str;
    }

    public Program getRelatedProgram() {
        return this.relatedProgram;
    }

    public void setRelatedProgram(Program program) {
        this.relatedProgram = program;
    }

    public long getUpdateAt() {
        return this.updateAt;
    }

    public void setUpdateAt(long j) {
        this.updateAt = j;
    }

    public int getPlayType() {
        return this.playType;
    }

    public void setPlayType(int i) {
        this.playType = i;
    }

    public String getListenBackUrl() {
        return this.listenBackUrl;
    }

    public void setListenBackUrl(String str) {
        this.listenBackUrl = str;
    }

    public long getRadioId() {
        return this.radioId;
    }

    public void setRadioId(long j) {
        this.radioId = j;
    }

    @Override // com.ximalaya.ting.android.opensdk.model.PlayableModel
    public void readFromParcel(Parcel parcel) {
        super.readFromParcel(parcel);
        setStartTime(parcel.readString());
        setEndTime(parcel.readString());
        setRadioId(parcel.readLong());
        setRadioName(parcel.readString());
        setRelatedProgram((Program) parcel.readParcelable(Schedule.class.getClassLoader()));
        setRadioPlayCount(parcel.readInt());
    }

    @Override // com.ximalaya.ting.android.opensdk.model.PlayableModel, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.startTime);
        parcel.writeString(this.endTime);
        parcel.writeLong(this.radioId);
        parcel.writeParcelable(this.relatedProgram, 0);
        parcel.writeString(this.radioName);
        parcel.writeInt(this.radioPlayCount);
    }

    public String getRadioName() {
        return this.radioName;
    }

    public void setRadioName(String str) {
        this.radioName = str;
    }

    public int getRadioPlayCount() {
        return this.radioPlayCount;
    }

    public void setRadioPlayCount(int i) {
        this.radioPlayCount = i;
    }
}
