package com.ss.android.socialbase.downloader.d;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class a extends Exception implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.ss.android.socialbase.downloader.d.a.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: gL, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i) {
            return new a[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3266b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public a() {
    }

    public a(int i, String str) {
        super("[d-ex]:" + str);
        this.f3266b = "[d-ex]:" + str;
        this.f3265a = i;
    }

    public void a(String str) {
        this.f3266b = str;
    }

    public a(int i, Throwable th) {
        this(i, com.ss.android.socialbase.downloader.j.d.p(th));
    }

    protected a(Parcel parcel) {
        a(parcel);
    }

    public void a(Parcel parcel) {
        this.f3265a = parcel.readInt();
        this.f3266b = parcel.readString();
    }

    public int a() {
        return this.f3265a;
    }

    public String b() {
        return this.f3266b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f3265a);
        parcel.writeString(this.f3266b);
    }
}
