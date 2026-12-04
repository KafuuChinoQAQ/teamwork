package com.ximalaya.ting.android.hybridview.component;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class CompResource implements Parcelable {
    public static final Parcelable.Creator<CompResource> CREATOR = new Parcelable.Creator<CompResource>() { // from class: com.ximalaya.ting.android.hybridview.component.CompResource.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aa, reason: merged with bridge method [inline-methods] */
        public CompResource createFromParcel(Parcel parcel) {
            return new CompResource(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: lW, reason: merged with bridge method [inline-methods] */
        public CompResource[] newArray(int i) {
            return new CompResource[i];
        }
    };
    private String id;
    private String installCompPath;
    private String matchRule;
    private String resourcePath;
    private String version;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CompResource(String str, String str2, String str3, String str4) {
        this.installCompPath = str;
        this.id = str2;
        this.version = str3;
        this.resourcePath = str4;
        if (!this.resourcePath.endsWith("/")) {
            this.resourcePath += "/";
        }
        this.matchRule = this.resourcePath + str2 + "/" + str3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.installCompPath);
        parcel.writeString(this.id);
        parcel.writeString(this.version);
        parcel.writeString(this.resourcePath);
        parcel.writeString(this.matchRule);
    }

    protected CompResource(Parcel parcel) {
        this.installCompPath = parcel.readString();
        this.id = parcel.readString();
        this.version = parcel.readString();
        this.resourcePath = parcel.readString();
        this.matchRule = parcel.readString();
    }
}
