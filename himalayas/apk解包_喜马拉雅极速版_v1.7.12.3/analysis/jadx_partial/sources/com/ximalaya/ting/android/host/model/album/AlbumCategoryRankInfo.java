package com.ximalaya.ting.android.host.model.album;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class AlbumCategoryRankInfo implements Parcelable {
    public static final Parcelable.Creator<AlbumCategoryRankInfo> CREATOR = new Parcelable.Creator<AlbumCategoryRankInfo>() { // from class: com.ximalaya.ting.android.host.model.album.AlbumCategoryRankInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AlbumCategoryRankInfo createFromParcel(Parcel parcel) {
            return new AlbumCategoryRankInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AlbumCategoryRankInfo[] newArray(int i) {
            return new AlbumCategoryRankInfo[i];
        }
    };
    private String desc;
    private String logo;
    private String name;
    private String url;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected AlbumCategoryRankInfo(Parcel parcel) {
        this.logo = parcel.readString();
        this.name = parcel.readString();
        this.url = parcel.readString();
        this.desc = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.logo);
        parcel.writeString(this.name);
        parcel.writeString(this.url);
        parcel.writeString(this.desc);
    }

    public String getLogo() {
        return this.logo;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public boolean isValid() {
        return (TextUtils.isEmpty(this.logo) || TextUtils.isEmpty(this.name) || TextUtils.isEmpty(this.url) || TextUtils.isEmpty(this.desc)) ? false : true;
    }
}
