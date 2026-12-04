package com.ss.android.socialbase.downloader.f;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new Parcelable.Creator<e>() { // from class: com.ss.android.socialbase.downloader.f.e.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: hx, reason: merged with bridge method [inline-methods] */
        public e[] newArray(int i) {
            return new e[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3297b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public e(String str, String str2) {
        this.f3296a = str;
        this.f3297b = str2;
    }

    protected e(Parcel parcel) {
        this.f3296a = parcel.readString();
        this.f3297b = parcel.readString();
    }

    public String a() {
        return this.f3296a;
    }

    public String b() {
        return this.f3297b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3296a);
        parcel.writeString(this.f3297b);
    }
}
