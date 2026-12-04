package com.ximalaya.ting.android.host.model.live;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class LiveReportInfo implements Parcelable {
    public static final Parcelable.Creator<LiveReportInfo> CREATOR = new Parcelable.Creator<LiveReportInfo>() { // from class: com.ximalaya.ting.android.host.model.live.LiveReportInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LiveReportInfo createFromParcel(Parcel parcel) {
            return new LiveReportInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LiveReportInfo[] newArray(int i) {
            return new LiveReportInfo[i];
        }
    };
    private long beRepUid;
    private long liveId;
    private String liveName;
    private long uid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LiveReportInfo(long j, long j2, long j3, String str) {
        this.liveId = j;
        this.uid = j2;
        this.beRepUid = j3;
        this.liveName = str;
    }

    protected LiveReportInfo(Parcel parcel) {
        this.liveId = parcel.readLong();
        this.uid = parcel.readLong();
        this.beRepUid = parcel.readLong();
        this.liveName = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.liveId);
        parcel.writeLong(this.uid);
        parcel.writeLong(this.beRepUid);
        parcel.writeString(this.liveName);
    }

    public long getLiveId() {
        return this.liveId;
    }

    public void setLiveId(long j) {
        this.liveId = j;
    }

    public long getUid() {
        return this.uid;
    }

    public void setUid(long j) {
        this.uid = j;
    }

    public long getBeRepUid() {
        return this.beRepUid;
    }

    public void setBeRepUid(long j) {
        this.beRepUid = j;
    }

    public String getLiveName() {
        return this.liveName;
    }

    public void setLiveName(String str) {
        this.liveName = str;
    }
}
