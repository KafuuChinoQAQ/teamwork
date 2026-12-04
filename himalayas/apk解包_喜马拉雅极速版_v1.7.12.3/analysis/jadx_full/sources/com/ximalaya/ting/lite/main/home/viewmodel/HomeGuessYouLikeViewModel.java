package com.ximalaya.ting.lite.main.home.viewmodel;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class HomeGuessYouLikeViewModel implements Parcelable {
    public static final Parcelable.Creator<HomeGuessYouLikeViewModel> CREATOR = new Parcelable.Creator<HomeGuessYouLikeViewModel>() { // from class: com.ximalaya.ting.lite.main.home.viewmodel.HomeGuessYouLikeViewModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HomeGuessYouLikeViewModel createFromParcel(Parcel parcel) {
            return new HomeGuessYouLikeViewModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HomeGuessYouLikeViewModel[] newArray(int i) {
            return new HomeGuessYouLikeViewModel[i];
        }
    };
    public int categoryId;
    public int keywordId;
    public int moduleType;
    public String personalRecSubType;
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.categoryId);
        parcel.writeInt(this.keywordId);
        parcel.writeInt(this.moduleType);
        parcel.writeString(this.personalRecSubType);
        parcel.writeString(this.title);
    }

    public HomeGuessYouLikeViewModel() {
    }

    protected HomeGuessYouLikeViewModel(Parcel parcel) {
        this.categoryId = parcel.readInt();
        this.keywordId = parcel.readInt();
        this.moduleType = parcel.readInt();
        this.personalRecSubType = parcel.readString();
        this.title = parcel.readString();
    }
}
