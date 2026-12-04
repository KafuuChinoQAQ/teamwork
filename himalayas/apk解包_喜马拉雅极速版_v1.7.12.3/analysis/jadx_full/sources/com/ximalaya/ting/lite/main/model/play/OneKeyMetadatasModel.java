package com.ximalaya.ting.lite.main.model.play;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class OneKeyMetadatasModel implements Parcelable {
    public static final Parcelable.Creator<OneKeyMetadatasModel> CREATOR = new Parcelable.Creator<OneKeyMetadatasModel>() { // from class: com.ximalaya.ting.lite.main.model.play.OneKeyMetadatasModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OneKeyMetadatasModel createFromParcel(Parcel parcel) {
            return new OneKeyMetadatasModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OneKeyMetadatasModel[] newArray(int i) {
            return new OneKeyMetadatasModel[i];
        }
    };
    public String displayName;
    public long id;
    public String name;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public OneKeyMetadatasModel() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.displayName);
    }

    protected OneKeyMetadatasModel(Parcel parcel) {
        this.id = parcel.readLong();
        this.name = parcel.readString();
        this.displayName = parcel.readString();
    }
}
