package com.ximalaya.ting.android.host.model.play;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class DubMixSubtitleParams implements Parcelable {
    public static final Parcelable.Creator<DubMixSubtitleParams> CREATOR = new Parcelable.Creator<DubMixSubtitleParams>() { // from class: com.ximalaya.ting.android.host.model.play.DubMixSubtitleParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DubMixSubtitleParams createFromParcel(Parcel parcel) {
            return new DubMixSubtitleParams(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DubMixSubtitleParams[] newArray(int i) {
            return new DubMixSubtitleParams[i];
        }
    };
    public String mFontPath;
    public int mFontSize;
    public String mImageAPath;
    public String mImageBPath;
    public String mImageCPath;
    public String mImageDPath;
    public String mSrtPath;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DubMixSubtitleParams() {
    }

    protected DubMixSubtitleParams(Parcel parcel) {
        this.mFontSize = parcel.readInt();
        this.mSrtPath = parcel.readString();
        this.mFontPath = parcel.readString();
        this.mImageAPath = parcel.readString();
        this.mImageBPath = parcel.readString();
        this.mImageCPath = parcel.readString();
        this.mImageDPath = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mFontSize);
        parcel.writeString(this.mSrtPath);
        parcel.writeString(this.mFontPath);
        parcel.writeString(this.mImageAPath);
        parcel.writeString(this.mImageBPath);
        parcel.writeString(this.mImageCPath);
        parcel.writeString(this.mImageDPath);
    }
}
