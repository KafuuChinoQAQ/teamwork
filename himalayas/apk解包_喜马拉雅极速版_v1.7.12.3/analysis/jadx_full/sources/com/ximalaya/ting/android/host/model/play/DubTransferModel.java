package com.ximalaya.ting.android.host.model.play;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class DubTransferModel implements Parcelable {
    public static final Parcelable.Creator<DubTransferModel> CREATOR = new Parcelable.Creator<DubTransferModel>() { // from class: com.ximalaya.ting.android.host.model.play.DubTransferModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DubTransferModel createFromParcel(Parcel parcel) {
            return new DubTransferModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DubTransferModel[] newArray(int i) {
            return new DubTransferModel[i];
        }
    };
    private long auditionId;
    private long currentVideoId;
    private String dialectJsonStr;
    private int fromPageType;
    private int fromType;
    private long materialId;
    private String source;
    private int teamDub;
    private long topicId;
    private String topicName;
    private int topicUploadType;
    private long trackId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static Parcelable.Creator<DubTransferModel> getCREATOR() {
        return CREATOR;
    }

    public DubTransferModel() {
    }

    public DubTransferModel(Parcel parcel) {
        this.trackId = parcel.readLong();
        this.materialId = parcel.readLong();
        this.topicId = parcel.readLong();
        this.topicName = parcel.readString();
        this.topicUploadType = parcel.readInt();
        this.auditionId = parcel.readLong();
        this.source = parcel.readString();
        this.dialectJsonStr = parcel.readString();
        this.fromType = parcel.readInt();
        this.fromPageType = parcel.readInt();
        this.currentVideoId = parcel.readLong();
        this.teamDub = parcel.readInt();
    }

    public long getTrackId() {
        return this.trackId;
    }

    public long getTopicId() {
        return this.topicId;
    }

    public String getTopicName() {
        return this.topicName;
    }

    public int getTopicUploadType() {
        return this.topicUploadType;
    }

    public long getAuditionId() {
        return this.auditionId;
    }

    public String getSource() {
        return this.source;
    }

    public String getDialectJsonStr() {
        return this.dialectJsonStr;
    }

    public int getFromType() {
        return this.fromType;
    }

    public void setFromType(int i) {
        this.fromType = i;
    }

    public int getFromPageType() {
        return this.fromPageType;
    }

    public void setFromPageType(int i) {
        this.fromPageType = i;
    }

    public void setTrackId(long j) {
        this.trackId = j;
    }

    public long getMaterialId() {
        return this.materialId;
    }

    public void setMaterialId(long j) {
        this.materialId = j;
    }

    public void setTopicId(long j) {
        this.topicId = j;
    }

    public void setTopicName(String str) {
        this.topicName = str;
    }

    public void setTopicUploadType(int i) {
        this.topicUploadType = i;
    }

    public void setAuditionId(long j) {
        this.auditionId = j;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setDialectJsonStr(String str) {
        this.dialectJsonStr = str;
    }

    public long getCurrentVideoId() {
        return this.currentVideoId;
    }

    public void setCurrentVideoId(long j) {
        this.currentVideoId = j;
    }

    public int getTeamDub() {
        return this.teamDub;
    }

    public void setTeamDub(int i) {
        this.teamDub = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.trackId);
        parcel.writeLong(this.materialId);
        parcel.writeLong(this.topicId);
        parcel.writeString(this.topicName);
        parcel.writeInt(this.topicUploadType);
        parcel.writeLong(this.auditionId);
        parcel.writeString(this.source);
        parcel.writeString(this.dialectJsonStr);
        parcel.writeInt(this.fromType);
        parcel.writeInt(this.fromPageType);
        parcel.writeLong(this.currentVideoId);
        parcel.writeInt(this.teamDub);
    }
}
