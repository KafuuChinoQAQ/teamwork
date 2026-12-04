package com.ximalaya.ting.android.opensdk.model.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.a.c;
import com.ximalaya.ting.android.opensdk.util.n;

/* JADX INFO: loaded from: classes2.dex */
public class Announcer extends n implements Parcelable {
    public static final Parcelable.Creator<Announcer> CREATOR = new Parcelable.Creator<Announcer>() { // from class: com.ximalaya.ting.android.opensdk.model.album.Announcer.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Announcer[] newArray(int i) {
            return new Announcer[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Announcer createFromParcel(Parcel parcel) {
            Announcer announcer = new Announcer();
            announcer.readFromParcel(parcel);
            return announcer;
        }
    };
    private int anchorGrade;

    @c("id")
    private long announcerId;

    @c("announcer_position")
    private String announcerPosition;

    @c("avatar_url")
    private String avatarUrl;

    @c("follower_count")
    private long followerCount;

    @c("following_count")
    private long followingCount;
    private String kind;
    private String nickname;

    @c("released_album_count")
    private long releasedAlbumCount;

    @c("released_track_count")
    private long releasedTrackCount;

    @c("vcategory_id")
    private long vCategoryId;
    private String vdesc;

    @c("is_verified")
    private boolean verified;
    private int verifyType;
    private String vsignature;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getAnnouncerId() {
        return this.announcerId;
    }

    public void setAnnouncerId(long j) {
        this.announcerId = j;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public boolean isVerified() {
        return this.verified;
    }

    public void setVerified(boolean z) {
        this.verified = z;
    }

    public String getKind() {
        return this.kind;
    }

    public void setKind(String str) {
        this.kind = str;
    }

    public long getvCategoryId() {
        return this.vCategoryId;
    }

    public void setvCategoryId(long j) {
        this.vCategoryId = j;
    }

    public String getVdesc() {
        return this.vdesc;
    }

    public void setVdesc(String str) {
        this.vdesc = str;
    }

    public String getVsignature() {
        return this.vsignature;
    }

    public void setVsignature(String str) {
        this.vsignature = str;
    }

    public String getAnnouncerPosition() {
        return this.announcerPosition;
    }

    public void setAnnouncerPosition(String str) {
        this.announcerPosition = str;
    }

    public long getFollowerCount() {
        return this.followerCount;
    }

    public void setFollowerCount(long j) {
        this.followerCount = j;
    }

    public long getFollowingCount() {
        return this.followingCount;
    }

    public void setFollowingCount(long j) {
        this.followingCount = j;
    }

    public long getReleasedAlbumCount() {
        return this.releasedAlbumCount;
    }

    public void setReleasedAlbumCount(long j) {
        this.releasedAlbumCount = j;
    }

    public long getReleasedTrackCount() {
        return this.releasedTrackCount;
    }

    public void setReleasedTrackCount(long j) {
        this.releasedTrackCount = j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.announcerId);
        parcel.writeString(this.nickname);
        parcel.writeString(this.avatarUrl);
        parcel.writeBooleanArray(new boolean[]{this.verified});
        parcel.writeString(this.kind);
        parcel.writeLong(this.vCategoryId);
        parcel.writeString(this.vdesc);
        parcel.writeString(this.vsignature);
        parcel.writeString(this.announcerPosition);
        parcel.writeLong(this.followerCount);
        parcel.writeLong(this.followingCount);
        parcel.writeLong(this.releasedAlbumCount);
        parcel.writeLong(this.releasedTrackCount);
        parcel.writeInt(this.anchorGrade);
        parcel.writeInt(this.verifyType);
    }

    public void readFromParcel(Parcel parcel) {
        this.announcerId = parcel.readLong();
        this.nickname = parcel.readString();
        this.avatarUrl = parcel.readString();
        boolean[] zArr = new boolean[1];
        parcel.readBooleanArray(zArr);
        this.verified = zArr[0];
        this.kind = parcel.readString();
        this.vCategoryId = parcel.readLong();
        this.vdesc = parcel.readString();
        this.vsignature = parcel.readString();
        this.announcerPosition = parcel.readString();
        this.followerCount = parcel.readLong();
        this.followingCount = parcel.readLong();
        this.releasedAlbumCount = parcel.readLong();
        this.releasedTrackCount = parcel.readLong();
        this.anchorGrade = parcel.readInt();
        this.verifyType = parcel.readInt();
    }

    public String toString() {
        return "Announcer [id=" + this.announcerId + ", nickname=" + this.nickname + ", avatarUrl=" + this.avatarUrl + ", isVerified=" + this.verified + "]";
    }

    public int getAnchorGrade() {
        return this.anchorGrade;
    }

    public void setAnchorGrade(int i) {
        this.anchorGrade = i;
    }

    public int getVerifyType() {
        return this.verifyType;
    }

    public void setVerifyType(int i) {
        this.verifyType = i;
    }
}
