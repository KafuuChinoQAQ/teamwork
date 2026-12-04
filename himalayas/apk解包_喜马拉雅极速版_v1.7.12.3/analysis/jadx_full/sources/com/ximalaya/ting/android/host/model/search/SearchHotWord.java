package com.ximalaya.ting.android.host.model.search;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class SearchHotWord implements Parcelable {
    public static final Parcelable.Creator<SearchHotWord> CREATOR = new Parcelable.Creator<SearchHotWord>() { // from class: com.ximalaya.ting.android.host.model.search.SearchHotWord.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchHotWord createFromParcel(Parcel parcel) {
            return new SearchHotWord(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchHotWord[] newArray(int i) {
            return new SearchHotWord[i];
        }
    };
    private int count;

    @com.google.gson.a.c("display_type")
    private int displayType;

    @com.google.gson.a.c("display_word")
    private String displayWord;
    private String intro;

    @com.google.gson.a.c("is_through")
    private boolean isThrough;

    @com.google.gson.a.c(value = "word", zk = {"searchWord"})
    private String searchWord;
    private int shift;

    @com.google.gson.a.c("tgt_id")
    private int tgId;

    @com.google.gson.a.c("through_type")
    private int throughType;
    private String url;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected SearchHotWord(Parcel parcel) {
        this.searchWord = parcel.readString();
        this.displayType = parcel.readInt();
        this.isThrough = parcel.readByte() != 0;
        this.throughType = parcel.readInt();
        this.tgId = parcel.readInt();
        this.url = parcel.readString();
        this.intro = parcel.readString();
        this.count = parcel.readInt();
        this.shift = parcel.readInt();
        this.displayWord = parcel.readString();
    }

    public SearchHotWord() {
    }

    public String getSearchWord() {
        return this.searchWord;
    }

    public void setSearchWord(String str) {
        this.searchWord = str;
    }

    public int getDisplayType() {
        return this.displayType;
    }

    public boolean isNewWord() {
        return this.displayType == 2;
    }

    public boolean isRecommendWord() {
        return this.displayType == 1;
    }

    public boolean isRedRecommend() {
        int i = this.displayType;
        return i == 1 || i == 2 || i == 3;
    }

    public void setDisplayType(int i) {
        this.displayType = i;
    }

    public boolean isIsThrough() {
        return this.isThrough;
    }

    public void setIsThrough(boolean z) {
        this.isThrough = z;
    }

    public int getThroughType() {
        return this.throughType;
    }

    public void setThroughType(int i) {
        this.throughType = i;
    }

    public int getTgId() {
        return this.tgId;
    }

    public void setTgId(int i) {
        this.tgId = i;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public boolean isThrough() {
        return this.isThrough;
    }

    public void setThrough(boolean z) {
        this.isThrough = z;
    }

    public String getIntro() {
        return this.intro;
    }

    public void setIntro(String str) {
        this.intro = str;
    }

    public int getCount() {
        return this.count;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public int getShift() {
        return this.shift;
    }

    public void setShift(int i) {
        this.shift = i;
    }

    public String getWord() {
        return this.searchWord;
    }

    public void setWord(String str) {
        this.searchWord = str;
    }

    public String getDisplayWord() {
        return this.displayWord;
    }

    public void setDisplayWord(String str) {
        this.displayWord = str;
    }

    public static SearchHotWord copy(SearchHotWord searchHotWord) {
        if (searchHotWord == null) {
            return null;
        }
        SearchHotWord searchHotWord2 = new SearchHotWord();
        searchHotWord2.setThroughType(searchHotWord.getThroughType());
        searchHotWord2.setThrough(searchHotWord.isIsThrough());
        searchHotWord2.setIsThrough(searchHotWord.isIsThrough());
        searchHotWord2.setUrl(searchHotWord.getUrl());
        searchHotWord2.setDisplayType(searchHotWord.getDisplayType());
        searchHotWord2.setCount(searchHotWord.getCount());
        searchHotWord2.setIntro(searchHotWord.getIntro());
        searchHotWord2.setSearchWord(searchHotWord.getSearchWord());
        searchHotWord2.setShift(searchHotWord.getShift());
        searchHotWord2.setTgId(searchHotWord.getTgId());
        searchHotWord2.setWord(searchHotWord.getWord());
        searchHotWord2.setDisplayWord(searchHotWord.getDisplayWord());
        return searchHotWord2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.searchWord);
        parcel.writeInt(this.displayType);
        parcel.writeByte(this.isThrough ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.throughType);
        parcel.writeInt(this.tgId);
        parcel.writeString(this.url);
        parcel.writeString(this.intro);
        parcel.writeInt(this.count);
        parcel.writeInt(this.shift);
        parcel.writeString(this.displayWord);
    }
}
