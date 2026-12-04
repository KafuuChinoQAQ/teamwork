package com.ximalaya.ting.android.host.service.xmcontrolapi;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class Singer implements Parcelable {
    public static final Parcelable.Creator<Singer> CREATOR = new Parcelable.Creator<Singer>() { // from class: com.ximalaya.ting.android.host.service.xmcontrolapi.Singer.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public Singer createFromParcel(Parcel parcel) {
            return new Singer(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: kM, reason: merged with bridge method [inline-methods] */
        public Singer[] newArray(int i) {
            return new Singer[i];
        }
    };
    private long id;
    private String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.title);
    }

    public Singer() {
    }

    protected Singer(Parcel parcel) {
        this.id = parcel.readLong();
        this.title = parcel.readString();
    }
}
