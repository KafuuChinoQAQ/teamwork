package com.ximalaya.ting.android.host.model.album;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AlbumClickInfo implements Parcelable {
    public static final Parcelable.Creator<AlbumClickInfo> CREATOR = new Parcelable.Creator<AlbumClickInfo>() { // from class: com.ximalaya.ting.android.host.model.album.AlbumClickInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AlbumClickInfo createFromParcel(Parcel parcel) {
            return new AlbumClickInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AlbumClickInfo[] newArray(int i) {
            return new AlbumClickInfo[i];
        }
    };
    private String buttonText;
    private double clickRate;
    private double comparedCategoryRate;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AlbumClickInfo(JSONObject jSONObject) {
        if (jSONObject != null) {
            setClickRate(jSONObject.optDouble("clickRate"));
            setComparedCategoryRate(jSONObject.optDouble("comparedCategoryRate"));
            setButtonText(jSONObject.optString("buttonText"));
        }
    }

    protected AlbumClickInfo(Parcel parcel) {
        this.clickRate = parcel.readDouble();
        this.comparedCategoryRate = parcel.readDouble();
        this.buttonText = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.clickRate);
        parcel.writeDouble(this.comparedCategoryRate);
        parcel.writeString(this.buttonText);
    }

    public double getClickRate() {
        return this.clickRate;
    }

    public void setClickRate(double d) {
        this.clickRate = d;
    }

    public double getComparedCategoryRate() {
        return this.comparedCategoryRate;
    }

    public void setComparedCategoryRate(double d) {
        this.comparedCategoryRate = d;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public void setButtonText(String str) {
        this.buttonText = str;
    }
}
