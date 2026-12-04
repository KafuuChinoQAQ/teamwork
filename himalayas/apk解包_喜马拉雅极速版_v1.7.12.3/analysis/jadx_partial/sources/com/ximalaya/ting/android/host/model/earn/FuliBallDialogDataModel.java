package com.ximalaya.ting.android.host.model.earn;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class FuliBallDialogDataModel implements Parcelable {
    public static final Parcelable.Creator<FuliBallDialogDataModel> CREATOR = new Parcelable.Creator<FuliBallDialogDataModel>() { // from class: com.ximalaya.ting.android.host.model.earn.FuliBallDialogDataModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FuliBallDialogDataModel createFromParcel(Parcel parcel) {
            return new FuliBallDialogDataModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FuliBallDialogDataModel[] newArray(int i) {
            return new FuliBallDialogDataModel[i];
        }
    };
    public String adCSJCode;
    public String adPositionName;
    public int amount;
    public String awardDesc;
    public String awardReceiveId;
    public String awardSubTile;
    public int awardType;
    public int ballType;
    public FulliCoinRewardReqModel fulliCoinRewardReqModel;
    public int myCoinBalance;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FuliBallDialogDataModel(int i, int i2) {
        this.awardType = 0;
        this.ballType = 0;
        this.awardDesc = "";
        this.awardSubTile = "";
        this.amount = 0;
        this.myCoinBalance = 0;
        this.ballType = i;
        this.awardType = i2;
    }

    public int getAwardType() {
        return this.awardType;
    }

    public void setAwardType(int i) {
        this.awardType = i;
    }

    public int getBallType() {
        return this.ballType;
    }

    public void setBallType(int i) {
        this.ballType = i;
    }

    public String getAwardDesc() {
        return this.awardDesc;
    }

    public void setAwardDesc(String str) {
        this.awardDesc = str;
    }

    public String getAwardSubTile() {
        return this.awardSubTile;
    }

    public void setAwardSubTile(String str) {
        this.awardSubTile = str;
    }

    public int getAmount() {
        return this.amount;
    }

    public void setAmount(int i) {
        this.amount = i;
    }

    public String getAwardReceiveId() {
        return this.awardReceiveId;
    }

    public void setAwardReceiveId(String str) {
        this.awardReceiveId = str;
    }

    public FulliCoinRewardReqModel getFulliCoinRewardReqModel() {
        return this.fulliCoinRewardReqModel;
    }

    public void setFulliCoinRewardReqModel(FulliCoinRewardReqModel fulliCoinRewardReqModel) {
        this.fulliCoinRewardReqModel = fulliCoinRewardReqModel;
    }

    public int getMyCoinBalance() {
        return this.myCoinBalance;
    }

    public void setMyCoinBalance(int i) {
        this.myCoinBalance = i;
    }

    public String getAdPositionName() {
        return this.adPositionName;
    }

    public void setAdPositionName(String str) {
        this.adPositionName = str;
    }

    public String getAdCSJCode() {
        return this.adCSJCode;
    }

    public void setAdCSJCode(String str) {
        this.adCSJCode = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.awardType);
        parcel.writeInt(this.ballType);
        parcel.writeString(this.awardDesc);
        parcel.writeString(this.awardSubTile);
        parcel.writeInt(this.amount);
        parcel.writeString(this.awardReceiveId);
        parcel.writeParcelable(this.fulliCoinRewardReqModel, i);
        parcel.writeInt(this.myCoinBalance);
    }

    protected FuliBallDialogDataModel(Parcel parcel) {
        this.awardType = 0;
        this.ballType = 0;
        this.awardDesc = "";
        this.awardSubTile = "";
        this.amount = 0;
        this.myCoinBalance = 0;
        this.awardType = parcel.readInt();
        this.ballType = parcel.readInt();
        this.awardDesc = parcel.readString();
        this.awardSubTile = parcel.readString();
        this.amount = parcel.readInt();
        this.awardReceiveId = parcel.readString();
        this.fulliCoinRewardReqModel = (FulliCoinRewardReqModel) parcel.readParcelable(FulliCoinRewardReqModel.class.getClassLoader());
        this.myCoinBalance = parcel.readInt();
    }
}
