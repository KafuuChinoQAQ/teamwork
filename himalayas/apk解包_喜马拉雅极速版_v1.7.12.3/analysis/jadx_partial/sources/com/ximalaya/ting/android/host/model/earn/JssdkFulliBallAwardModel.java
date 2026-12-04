package com.ximalaya.ting.android.host.model.earn;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class JssdkFulliBallAwardModel implements Parcelable {
    public static final Parcelable.Creator<JssdkFulliBallAwardModel> CREATOR = new Parcelable.Creator<JssdkFulliBallAwardModel>() { // from class: com.ximalaya.ting.android.host.model.earn.JssdkFulliBallAwardModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public JssdkFulliBallAwardModel createFromParcel(Parcel parcel) {
            return new JssdkFulliBallAwardModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public JssdkFulliBallAwardModel[] newArray(int i) {
            return new JssdkFulliBallAwardModel[i];
        }
    };
    public boolean isAdListeLimitFinish;

    @com.google.gson.a.c(com.ximalaya.ting.android.hybridview.e.a.KEY)
    public String key;

    @com.google.gson.a.c("type")
    public int type;

    @com.google.gson.a.c("value")
    public int value;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public JssdkFulliBallAwardModel() {
        this.isAdListeLimitFinish = false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.key);
        parcel.writeInt(this.type);
        parcel.writeInt(this.value);
        parcel.writeByte(this.isAdListeLimitFinish ? (byte) 1 : (byte) 0);
    }

    protected JssdkFulliBallAwardModel(Parcel parcel) {
        this.isAdListeLimitFinish = false;
        this.key = parcel.readString();
        this.type = parcel.readInt();
        this.value = parcel.readInt();
        this.isAdListeLimitFinish = parcel.readByte() != 0;
    }
}
