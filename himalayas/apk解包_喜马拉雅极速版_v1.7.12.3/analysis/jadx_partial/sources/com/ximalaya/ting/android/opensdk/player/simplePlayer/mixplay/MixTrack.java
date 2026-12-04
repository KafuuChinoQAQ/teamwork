package com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MixTrack implements Parcelable {
    public static final Parcelable.Creator<MixTrack> CREATOR = new Parcelable.Creator<MixTrack>() { // from class: com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.MixTrack.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: af, reason: merged with bridge method [inline-methods] */
        public MixTrack createFromParcel(Parcel parcel) {
            return new MixTrack(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: mC, reason: merged with bridge method [inline-methods] */
        public MixTrack[] newArray(int i) {
            return new MixTrack[i];
        }
    };
    private String coverUrl;
    private double[] keys;
    private int kind;
    private String title;
    private List<String> urls;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MixTrack() {
    }

    protected MixTrack(Parcel parcel) {
        this.urls = parcel.createStringArrayList();
        this.keys = parcel.createDoubleArray();
        this.coverUrl = parcel.readString();
        this.kind = parcel.readInt();
        this.title = parcel.readString();
    }

    public void aC(List<String> list) {
        this.urls = list;
    }

    public void a(double[] dArr) {
        this.keys = dArr;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.urls);
        parcel.writeDoubleArray(this.keys);
        parcel.writeString(this.coverUrl);
        parcel.writeInt(this.kind);
        parcel.writeString(this.title);
    }
}
