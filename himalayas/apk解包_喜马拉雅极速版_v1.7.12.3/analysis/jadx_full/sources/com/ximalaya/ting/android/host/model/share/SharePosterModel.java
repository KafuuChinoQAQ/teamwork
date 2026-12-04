package com.ximalaya.ting.android.host.model.share;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class SharePosterModel implements Parcelable {
    public static final Parcelable.Creator<SharePosterModel> CREATOR = new Parcelable.Creator<SharePosterModel>() { // from class: com.ximalaya.ting.android.host.model.share.SharePosterModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SharePosterModel createFromParcel(Parcel parcel) {
            return new SharePosterModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SharePosterModel[] newArray(int i) {
            return new SharePosterModel[i];
        }
    };
    public static final int TYPE_ALL_COMMENT = 1;
    public static final int TYPE_MY_COMMENT = 0;
    public String albumCoverUrl;
    public String albumTitle;
    public String author;
    public String avatarUrl;
    public long commentId;
    public String content;
    public long id;
    public int myComment;
    public long playCount;
    public String trackCoverUrl;
    public String trackTitle;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SharePosterModel() {
        this.myComment = 0;
    }

    public SharePosterModel(Parcel parcel) {
        this.myComment = 0;
        this.id = parcel.readLong();
        this.avatarUrl = parcel.readString();
        this.author = parcel.readString();
        this.content = parcel.readString();
        this.albumCoverUrl = parcel.readString();
        this.albumTitle = parcel.readString();
        this.playCount = parcel.readLong();
        this.commentId = parcel.readLong();
        this.trackTitle = parcel.readString();
        this.trackCoverUrl = parcel.readString();
        this.myComment = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.avatarUrl);
        parcel.writeString(this.author);
        parcel.writeString(this.content);
        parcel.writeString(this.albumCoverUrl);
        parcel.writeString(this.albumTitle);
        parcel.writeLong(this.playCount);
        parcel.writeLong(this.commentId);
        parcel.writeString(this.trackTitle);
        parcel.writeString(this.trackCoverUrl);
        parcel.writeInt(this.myComment);
    }
}
