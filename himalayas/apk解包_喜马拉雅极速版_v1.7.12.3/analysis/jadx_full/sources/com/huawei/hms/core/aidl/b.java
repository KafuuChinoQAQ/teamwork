package com.huawei.hms.core.aidl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f2841b;
    private int c;
    private Bundle d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* synthetic */ b(Parcel parcel, c cVar) {
        this(parcel);
    }

    private b(Parcel parcel) {
        this.c = 1;
        this.f2841b = null;
        this.d = null;
        a(parcel);
    }

    public b() {
        this.c = 1;
        this.f2841b = null;
        this.d = null;
    }

    public b(String str, int i) {
        this.c = 1;
        this.f2841b = null;
        this.d = null;
        this.f2840a = str;
        this.c = i;
    }

    public b a(Bundle bundle) {
        this.d = bundle;
        return this;
    }

    public Bundle a() {
        return this.d;
    }

    public int b() {
        return this.d == null ? 0 : 1;
    }

    private void a(Parcel parcel) {
        this.c = parcel.readInt();
        this.f2840a = parcel.readString();
        this.f2841b = parcel.readBundle(a(Bundle.class));
        this.d = parcel.readBundle(a(Bundle.class));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.c);
        parcel.writeString(this.f2840a);
        parcel.writeBundle(this.f2841b);
        parcel.writeBundle(this.d);
    }

    public int c() {
        return this.c;
    }

    private static ClassLoader a(Class cls) {
        return cls.getClassLoader();
    }
}
