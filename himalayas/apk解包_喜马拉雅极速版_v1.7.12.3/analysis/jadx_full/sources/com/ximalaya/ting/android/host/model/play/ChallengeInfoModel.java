package com.ximalaya.ting.android.host.model.play;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class ChallengeInfoModel implements Parcelable {
    public static final Parcelable.Creator<ChallengeInfoModel> CREATOR = new Parcelable.Creator<ChallengeInfoModel>() { // from class: com.ximalaya.ting.android.host.model.play.ChallengeInfoModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChallengeInfoModel createFromParcel(Parcel parcel) {
            return new ChallengeInfoModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChallengeInfoModel[] newArray(int i) {
            return new ChallengeInfoModel[i];
        }
    };
    private String creator;
    private String creatorName;
    private String description;
    private long joinCount;
    private long modelTrackId;
    private String name;
    private int status;
    private long topicId;
    private int topicType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChallengeInfoModel() {
    }

    protected ChallengeInfoModel(Parcel parcel) {
        this.topicId = parcel.readLong();
        this.name = parcel.readString();
        this.description = parcel.readString();
        this.status = parcel.readInt();
        this.creator = parcel.readString();
        this.creatorName = parcel.readString();
        this.modelTrackId = parcel.readLong();
        this.joinCount = parcel.readLong();
        this.topicType = parcel.readInt();
    }

    public int getTopicType() {
        return this.topicType;
    }

    public void setTopicType(int i) {
        this.topicType = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public long getTopicId() {
        return this.topicId;
    }

    public void setTopicId(long j) {
        this.topicId = j;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String getCreator() {
        return this.creator;
    }

    public void setCreator(String str) {
        this.creator = str;
    }

    public String getCreatorName() {
        return this.creatorName;
    }

    public void setCreatorName(String str) {
        this.creatorName = str;
    }

    public long getModelTrackId() {
        return this.modelTrackId;
    }

    public void setModelTrackId(long j) {
        this.modelTrackId = j;
    }

    public long getJoinCount() {
        return this.joinCount;
    }

    public void setJoinCount(long j) {
        this.joinCount = j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.topicId);
        parcel.writeString(this.name);
        parcel.writeString(this.description);
        parcel.writeInt(this.status);
        parcel.writeString(this.creator);
        parcel.writeString(this.creatorName);
        parcel.writeLong(this.modelTrackId);
        parcel.writeLong(this.joinCount);
        parcel.writeInt(this.topicType);
    }
}
