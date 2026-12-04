package com.ximalaya.ting.android.opensdk.player.service;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class XmPlayerException extends Exception implements Parcelable {
    public static final Parcelable.Creator<XmPlayerException> CREATOR = new Parcelable.Creator<XmPlayerException>() { // from class: com.ximalaya.ting.android.opensdk.player.service.XmPlayerException.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: mA, reason: merged with bridge method [inline-methods] */
        public XmPlayerException[] newArray(int i) {
            return new XmPlayerException[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ae, reason: merged with bridge method [inline-methods] */
        public XmPlayerException createFromParcel(Parcel parcel) {
            return new XmPlayerException(parcel);
        }
    };
    private static final long serialVersionUID = 8102305468025663148L;
    private String mCause;
    private int mExtra;
    private int mWhat;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public XmPlayerException() {
        this("");
    }

    public XmPlayerException(Parcel parcel) {
        this(parcel.readString());
        this.mWhat = parcel.readInt();
        this.mExtra = parcel.readInt();
    }

    public XmPlayerException(int i, int i2) {
        this("Player Status Exception, what = " + i + ", extra = " + i2);
        this.mWhat = i;
        this.mExtra = i2;
    }

    public XmPlayerException(int i, String str) {
        this("Player Status Exception, what = " + i + ", cause = " + str);
        this.mWhat = i;
        this.mCause = str;
    }

    public XmPlayerException(String str) {
        super(str);
        this.mCause = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        if (!TextUtils.isEmpty(this.mCause)) {
            return this.mCause;
        }
        return super.getMessage();
    }

    public int anV() {
        return this.mWhat;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mCause);
        parcel.writeInt(this.mWhat);
        parcel.writeInt(this.mExtra);
    }

    public void readFromParcel(Parcel parcel) {
        this.mCause = parcel.readString();
        this.mWhat = parcel.readInt();
        this.mExtra = parcel.readInt();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "XmPlayerException{mWhat=" + this.mWhat + ", mExtra=" + this.mExtra + ", mCause='" + this.mCause + "'}";
    }
}
