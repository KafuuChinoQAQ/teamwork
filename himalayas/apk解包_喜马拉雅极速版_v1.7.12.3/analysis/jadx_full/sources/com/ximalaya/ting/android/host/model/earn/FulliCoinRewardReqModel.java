package com.ximalaya.ting.android.host.model.earn;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class FulliCoinRewardReqModel implements Parcelable {
    public static final Parcelable.Creator<FulliCoinRewardReqModel> CREATOR = new Parcelable.Creator<FulliCoinRewardReqModel>() { // from class: com.ximalaya.ting.android.host.model.earn.FulliCoinRewardReqModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FulliCoinRewardReqModel createFromParcel(Parcel parcel) {
            return new FulliCoinRewardReqModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FulliCoinRewardReqModel[] newArray(int i) {
            return new FulliCoinRewardReqModel[i];
        }
    };
    public JssdkFulliBallAwardModel ballAward;
    public String ballGenerateTime;
    public String ballKey;
    public int ballType;
    public JssdkFulliStepAwardModel stepAward;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FulliCoinRewardReqModel() {
        this.ballGenerateTime = "";
        this.ballKey = "";
        this.ballType = 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.ballGenerateTime);
        parcel.writeString(this.ballKey);
        parcel.writeInt(this.ballType);
        parcel.writeParcelable(this.ballAward, i);
        parcel.writeParcelable(this.stepAward, i);
    }

    protected FulliCoinRewardReqModel(Parcel parcel) {
        this.ballGenerateTime = "";
        this.ballKey = "";
        this.ballType = 0;
        this.ballGenerateTime = parcel.readString();
        this.ballKey = parcel.readString();
        this.ballType = parcel.readInt();
        this.ballAward = (JssdkFulliBallAwardModel) parcel.readParcelable(JssdkFulliBallAwardModel.class.getClassLoader());
        this.stepAward = (JssdkFulliStepAwardModel) parcel.readParcelable(JssdkFulliStepAwardModel.class.getClassLoader());
    }
}
