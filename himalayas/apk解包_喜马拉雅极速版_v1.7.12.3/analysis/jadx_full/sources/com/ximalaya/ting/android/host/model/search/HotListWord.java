package com.ximalaya.ting.android.host.model.search;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class HotListWord implements Parcelable {
    public static final Parcelable.Creator<HotListWord> CREATOR = new Parcelable.Creator<HotListWord>() { // from class: com.ximalaya.ting.android.host.model.search.HotListWord.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HotListWord createFromParcel(Parcel parcel) {
            return new HotListWord(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HotListWord[] newArray(int i) {
            return new HotListWord[i];
        }
    };
    private int shift;
    private String word;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected HotListWord(Parcel parcel) {
        this.word = parcel.readString();
        this.shift = parcel.readInt();
    }

    public String getWord() {
        return this.word;
    }

    public void setWord(String str) {
        this.word = str;
    }

    public int getShift() {
        return this.shift;
    }

    public void setShift(int i) {
        this.shift = i;
    }

    public HotListWord(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("word")) {
                setWord(jSONObject.optString("word"));
            }
            if (jSONObject.has("shift")) {
                setShift(jSONObject.optInt("shift"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.word);
        parcel.writeInt(this.shift);
    }
}
