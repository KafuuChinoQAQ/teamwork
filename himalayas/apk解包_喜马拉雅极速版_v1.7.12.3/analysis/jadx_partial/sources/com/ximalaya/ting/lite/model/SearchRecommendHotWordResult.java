package com.ximalaya.ting.lite.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ximalaya.ting.android.host.model.search.SearchHotWord;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SearchRecommendHotWordResult implements Parcelable {
    public static final Parcelable.Creator<SearchRecommendHotWordResult> CREATOR = new Parcelable.Creator<SearchRecommendHotWordResult>() { // from class: com.ximalaya.ting.lite.model.SearchRecommendHotWordResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchRecommendHotWordResult createFromParcel(Parcel parcel) {
            return new SearchRecommendHotWordResult(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchRecommendHotWordResult[] newArray(int i) {
            return new SearchRecommendHotWordResult[i];
        }
    };
    private int code;
    private List<SearchHotWord> hotWordList;
    private boolean isNewUser;
    private List<SearchHotWord> liveWordList;
    private List<SearchHotWord> totalWordList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<SearchHotWord> getTotalWordList() {
        return this.totalWordList;
    }

    public void setTotalWordList(List<SearchHotWord> list) {
        this.totalWordList = list;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public List<SearchHotWord> getLiveWordList() {
        return this.liveWordList;
    }

    public void setLiveWordList(List<SearchHotWord> list) {
        this.liveWordList = list;
    }

    public List<SearchHotWord> getHotWordList() {
        return this.hotWordList;
    }

    public void setHotWordList(List<SearchHotWord> list) {
        this.hotWordList = list;
    }

    public boolean isNewUser() {
        return this.isNewUser;
    }

    public void setNewUser(boolean z) {
        this.isNewUser = z;
    }

    protected SearchRecommendHotWordResult(Parcel parcel) {
        this.code = parcel.readInt();
        this.liveWordList = parcel.createTypedArrayList(SearchHotWord.CREATOR);
        this.hotWordList = parcel.createTypedArrayList(SearchHotWord.CREATOR);
        this.totalWordList = parcel.createTypedArrayList(SearchHotWord.CREATOR);
        this.isNewUser = parcel.readByte() != 0;
    }

    public SearchRecommendHotWordResult() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.code);
        parcel.writeTypedList(this.liveWordList);
        parcel.writeTypedList(this.hotWordList);
        parcel.writeTypedList(this.totalWordList);
        parcel.writeByte(this.isNewUser ? (byte) 1 : (byte) 0);
    }
}
