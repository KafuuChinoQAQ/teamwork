package com.tencent.bugly.crashreport.common.info;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class PlugInBean implements Parcelable {
    public static final Parcelable.Creator<PlugInBean> CREATOR = new Parcelable.Creator<PlugInBean>() { // from class: com.tencent.bugly.crashreport.common.info.PlugInBean.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PlugInBean createFromParcel(Parcel parcel) {
            return new PlugInBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ PlugInBean[] newArray(int i) {
            return new PlugInBean[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3390b;
    public final String c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PlugInBean(String str, String str2, String str3) {
        this.f3389a = str;
        this.f3390b = str2;
        this.c = str3;
    }

    public String toString() {
        return "plid:" + this.f3389a + " plV:" + this.f3390b + " plUUID:" + this.c;
    }

    public PlugInBean(Parcel parcel) {
        this.f3389a = parcel.readString();
        this.f3390b = parcel.readString();
        this.c = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3389a);
        parcel.writeString(this.f3390b);
        parcel.writeString(this.c);
    }
}
