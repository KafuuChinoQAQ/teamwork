package com.ximalaya.ting.android.host.model.setting;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class InterestCardSwitchInfo implements Parcelable {
    public static final Parcelable.Creator<InterestCardSwitchInfo> CREATOR = new Parcelable.Creator<InterestCardSwitchInfo>() { // from class: com.ximalaya.ting.android.host.model.setting.InterestCardSwitchInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InterestCardSwitchInfo createFromParcel(Parcel parcel) {
            return new InterestCardSwitchInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InterestCardSwitchInfo[] newArray(int i) {
            return new InterestCardSwitchInfo[i];
        }
    };

    @com.google.gson.a.c("showInterestCard")
    public boolean showInterestCard;

    @com.google.gson.a.c("tocBreakCategory")
    public boolean tocBreakCategory;

    @com.google.gson.a.c("tocBreakGender")
    public boolean tocBreakGender;

    @com.google.gson.a.c("tocBreakage")
    public boolean tocBreakage;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.showInterestCard ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.tocBreakCategory ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.tocBreakage ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.tocBreakGender ? (byte) 1 : (byte) 0);
    }

    public InterestCardSwitchInfo() {
    }

    protected InterestCardSwitchInfo(Parcel parcel) {
        this.showInterestCard = parcel.readByte() != 0;
        this.tocBreakCategory = parcel.readByte() != 0;
        this.tocBreakage = parcel.readByte() != 0;
        this.tocBreakGender = parcel.readByte() != 0;
    }
}
