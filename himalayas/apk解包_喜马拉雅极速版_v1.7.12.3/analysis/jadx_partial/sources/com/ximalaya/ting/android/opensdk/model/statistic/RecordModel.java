package com.ximalaya.ting.android.opensdk.model.statistic;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class RecordModel implements Parcelable {
    public static final Parcelable.Creator<RecordModel> CREATOR = new Parcelable.Creator<RecordModel>() { // from class: com.ximalaya.ting.android.opensdk.model.statistic.RecordModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RecordModel createFromParcel(Parcel parcel) {
            RecordModel recordModel = new RecordModel();
            recordModel.readFromParcel(parcel);
            return recordModel;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RecordModel[] newArray(int i) {
            return new RecordModel[i];
        }
    };
    public static final int DEVICE_ABQ = 9;
    public static final int DEVICE_CC = 5;
    public static final int DEVICE_FORD = 4;
    public static final int DEVICE_MY_SPIN = 10;
    public static final int TYPE_BLUETOOTH = 1;
    public static final int TYPE_MY_SPIN = 3;
    public static final int TYPE_USB = 4;
    public static final int TYPE_WIFI = 2;
    int device;
    String deviceName;
    int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RecordModel() {
    }

    public RecordModel(int i, int i2, String str) {
        this.type = i;
        this.device = i2;
        this.deviceName = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getDevice() {
        return this.device;
    }

    public void setDevice(int i) {
        this.device = i;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeInt(this.device);
        parcel.writeString(this.deviceName);
    }

    public void readFromParcel(Parcel parcel) {
        setType(parcel.readInt());
        setDevice(parcel.readInt());
        setDeviceName(parcel.readString());
    }
}
