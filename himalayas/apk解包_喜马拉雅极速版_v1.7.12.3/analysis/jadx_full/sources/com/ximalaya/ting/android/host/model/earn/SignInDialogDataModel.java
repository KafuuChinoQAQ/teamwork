package com.ximalaya.ting.android.host.model.earn;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class SignInDialogDataModel implements Parcelable {
    public static final Parcelable.Creator<SignInDialogDataModel> CREATOR = new Parcelable.Creator<SignInDialogDataModel>() { // from class: com.ximalaya.ting.android.host.model.earn.SignInDialogDataModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SignInDialogDataModel createFromParcel(Parcel parcel) {
            return new SignInDialogDataModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SignInDialogDataModel[] newArray(int i) {
            return new SignInDialogDataModel[i];
        }
    };
    public int amount;
    public int myCoinBalance;
    public String signInDay;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.signInDay);
        parcel.writeInt(this.amount);
        parcel.writeInt(this.myCoinBalance);
    }

    public SignInDialogDataModel() {
        this.amount = 0;
        this.myCoinBalance = 0;
    }

    protected SignInDialogDataModel(Parcel parcel) {
        this.amount = 0;
        this.myCoinBalance = 0;
        this.signInDay = parcel.readString();
        this.amount = parcel.readInt();
        this.myCoinBalance = parcel.readInt();
    }
}
