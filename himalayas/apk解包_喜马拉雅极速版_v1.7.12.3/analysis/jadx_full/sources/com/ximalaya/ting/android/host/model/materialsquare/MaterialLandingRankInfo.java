package com.ximalaya.ting.android.host.model.materialsquare;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialLandingRankInfo implements Parcelable {
    public static final Parcelable.Creator<MaterialLandingRankInfo> CREATOR = new Parcelable.Creator<MaterialLandingRankInfo>() { // from class: com.ximalaya.ting.android.host.model.materialsquare.MaterialLandingRankInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MaterialLandingRankInfo createFromParcel(Parcel parcel) {
            MaterialLandingRankInfo materialLandingRankInfo = new MaterialLandingRankInfo();
            materialLandingRankInfo.readFromParcel(parcel);
            return materialLandingRankInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MaterialLandingRankInfo[] newArray(int i) {
            return new MaterialLandingRankInfo[i];
        }
    };
    private boolean availablePlay;
    private String intro;
    private boolean isLike;
    private boolean isModel;
    private boolean isRichAudio;
    private long likes;
    private String nickname;
    private long playtimes;
    private String smallLogo;
    private long trackId;
    private long uid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isAvailablePlay() {
        return this.availablePlay;
    }

    public void setAvailablePlay(boolean z) {
        this.availablePlay = z;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public long getPlaytimes() {
        return this.playtimes;
    }

    public void setPlaytimes(long j) {
        this.playtimes = j;
    }

    public long getTrackId() {
        return this.trackId;
    }

    public void setTrackId(long j) {
        this.trackId = j;
    }

    public String getIntro() {
        return this.intro;
    }

    public void setIntro(String str) {
        this.intro = str;
    }

    public boolean isRichAudio() {
        return this.isRichAudio;
    }

    public void setRichAudio(boolean z) {
        this.isRichAudio = z;
    }

    public long getLikes() {
        return this.likes;
    }

    public void setLikes(long j) {
        this.likes = j;
    }

    public boolean isLike() {
        return this.isLike;
    }

    public void setLike(boolean z) {
        this.isLike = z;
    }

    public long getUid() {
        return this.uid;
    }

    public void setUid(long j) {
        this.uid = j;
    }

    public String getSmallLogo() {
        return this.smallLogo;
    }

    public void setSmallLogo(String str) {
        this.smallLogo = str;
    }

    public boolean isModel() {
        return this.isModel;
    }

    public void setModel(boolean z) {
        this.isModel = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void readFromParcel(Parcel parcel) {
        setTrackId(parcel.readLong());
        setUid(parcel.readLong());
        setLikes(parcel.readLong());
        setPlaytimes(parcel.readLong());
        setIntro(parcel.readString());
        setSmallLogo(parcel.readString());
        setNickname(parcel.readString());
        setRichAudio(parcel.readByte() != 0);
        setLike(parcel.readByte() != 0);
        setModel(parcel.readByte() != 0);
        setAvailablePlay(parcel.readByte() != 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.trackId);
        parcel.writeLong(this.uid);
        parcel.writeLong(this.likes);
        parcel.writeLong(this.playtimes);
        parcel.writeString(this.intro);
        parcel.writeString(this.smallLogo);
        parcel.writeString(this.nickname);
        parcel.writeByte(this.isRichAudio ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isLike ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isModel ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.availablePlay ? (byte) 1 : (byte) 0);
    }
}
