package com.ximalaya.ting.android.firework.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class FireworkShowInfo implements Parcelable {
    public static final int CONTENT_TYPE_H5 = 3;
    public static final int CONTENT_TYPE_PIC = 1;
    public static final int CONTENT_TYPE_VIDEO = 2;
    public static final Parcelable.Creator<FireworkShowInfo> CREATOR = new Parcelable.Creator<FireworkShowInfo>() { // from class: com.ximalaya.ting.android.firework.model.FireworkShowInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FireworkShowInfo createFromParcel(Parcel parcel) {
            return new FireworkShowInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FireworkShowInfo[] newArray(int i) {
            return new FireworkShowInfo[i];
        }
    };
    public static final int STATUS_SHOW_AND_CLOSE = 2;
    public static final int STATUS_SHOW_AND_JUMP = 3;
    public static final int STATUS_UNKNOW = 0;
    public static final int STATUS_UN_SHOW = 1;
    public static boolean changed;
    protected int contentType;
    protected boolean hasShow;
    protected long jumpTime;
    protected String locationId;
    protected long realEndTime;
    protected long realStartTime;
    protected int status;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getId() {
        return 0;
    }

    public String getName() {
        return null;
    }

    protected FireworkShowInfo(Parcel parcel) {
        this.hasShow = parcel.readByte() != 0;
        this.realStartTime = parcel.readLong();
        this.realEndTime = parcel.readLong();
        this.jumpTime = parcel.readLong();
        this.status = parcel.readInt();
    }

    public long getRealStartTime() {
        return this.realStartTime;
    }

    public void setRealStartTime(long j) {
        if (this.realStartTime != j) {
            changed = true;
        }
        this.realStartTime = j;
    }

    public long getRealEndTime() {
        return this.realEndTime;
    }

    public void setRealEndTime(long j) {
        if (this.realEndTime != j) {
            changed = true;
        }
        this.realEndTime = j;
    }

    public void setJumpTime(long j) {
        changed = true;
        this.jumpTime = j;
    }

    public long getJumpTime() {
        return this.jumpTime;
    }

    public void setStatus(int i) {
        if (this.status != i) {
            changed = true;
        }
        this.status = i;
    }

    public int getContentType() {
        return this.contentType;
    }

    public int getStatus() {
        return this.status;
    }

    public void setHasShow(boolean z) {
        if ((!this.hasShow) == z) {
            changed = true;
        }
        this.hasShow = z;
    }

    public void setLocationId(String str) {
        this.locationId = str;
    }

    public String getLocationId() {
        return this.locationId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.hasShow ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.realStartTime);
        parcel.writeLong(this.realEndTime);
        parcel.writeLong(this.jumpTime);
        parcel.writeInt(this.status);
    }
}
