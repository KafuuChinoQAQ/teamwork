package com.ximalaya.ting.android.host.model.earn;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class ListenEarnDialogDataModel implements Parcelable {
    public static final Parcelable.Creator<ListenEarnDialogDataModel> CREATOR = new Parcelable.Creator<ListenEarnDialogDataModel>() { // from class: com.ximalaya.ting.android.host.model.earn.ListenEarnDialogDataModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ListenEarnDialogDataModel createFromParcel(Parcel parcel) {
            return new ListenEarnDialogDataModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ListenEarnDialogDataModel[] newArray(int i) {
            return new ListenEarnDialogDataModel[i];
        }
    };
    public int amount;
    public String awardDesc;
    public String awardReceiveId;
    public long exchangeListenTime;
    public String multipleRate;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ListenEarnDialogDataModel(n nVar) {
        this.amount = 0;
        this.awardDesc = "";
        this.multipleRate = "1";
        this.awardReceiveId = "";
        if (nVar != null) {
            this.amount = nVar.amount;
            this.awardDesc = nVar.awardDesc;
            this.multipleRate = nVar.multipleRate;
            this.awardReceiveId = nVar.awardReceiveId;
        }
    }

    public ListenEarnDialogDataModel() {
        this.amount = 0;
        this.awardDesc = "";
        this.multipleRate = "1";
        this.awardReceiveId = "";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.amount);
        parcel.writeString(this.awardDesc);
        parcel.writeString(this.multipleRate);
        parcel.writeString(this.awardReceiveId);
        parcel.writeLong(this.exchangeListenTime);
    }

    protected ListenEarnDialogDataModel(Parcel parcel) {
        this.amount = 0;
        this.awardDesc = "";
        this.multipleRate = "1";
        this.awardReceiveId = "";
        this.amount = parcel.readInt();
        this.awardDesc = parcel.readString();
        this.multipleRate = parcel.readString();
        this.awardReceiveId = parcel.readString();
        this.exchangeListenTime = parcel.readLong();
    }
}
