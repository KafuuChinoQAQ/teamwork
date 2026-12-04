package com.ximalaya.ting.lite.main.model.rank;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class AggregateRankArgsModel implements Parcelable {
    public static final Parcelable.Creator<AggregateRankArgsModel> CREATOR = new Parcelable.Creator<AggregateRankArgsModel>() { // from class: com.ximalaya.ting.lite.main.model.rank.AggregateRankArgsModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AggregateRankArgsModel createFromParcel(Parcel parcel) {
            return new AggregateRankArgsModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AggregateRankArgsModel[] newArray(int i) {
            return new AggregateRankArgsModel[i];
        }
    };
    public long selectClusterType;
    public long selectRankClusterId;
    public long selectRankingListId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AggregateRankArgsModel() {
        this.selectClusterType = -1L;
        this.selectRankClusterId = -1L;
        this.selectRankingListId = -1L;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.selectClusterType);
        parcel.writeLong(this.selectRankClusterId);
        parcel.writeLong(this.selectRankingListId);
    }

    protected AggregateRankArgsModel(Parcel parcel) {
        this.selectClusterType = -1L;
        this.selectRankClusterId = -1L;
        this.selectRankingListId = -1L;
        this.selectClusterType = parcel.readLong();
        this.selectRankClusterId = parcel.readLong();
        this.selectRankingListId = parcel.readLong();
    }
}
