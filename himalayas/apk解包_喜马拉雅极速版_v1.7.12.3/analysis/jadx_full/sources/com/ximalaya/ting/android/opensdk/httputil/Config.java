package com.ximalaya.ting.android.opensdk.httputil;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Config implements Parcelable {
    public static final Parcelable.Creator<Config> CREATOR = new Parcelable.Creator<Config>() { // from class: com.ximalaya.ting.android.opensdk.httputil.Config.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ad, reason: merged with bridge method [inline-methods] */
        public Config createFromParcel(Parcel parcel) {
            return new Config(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: mc, reason: merged with bridge method [inline-methods] */
        public Config[] newArray(int i) {
            return new Config[i];
        }
    };
    public String cKe;
    public int cKf;
    public int cKg;
    public String cKh;
    public boolean cKd = false;
    public boolean useCache = true;
    public int cKi = 30000;
    public int cKj = 30000;
    public int cKk = 30000;
    public String method = "GET";
    public Map<String, String> cKl = new HashMap();
    public int cKm = -1;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static Config a(Config config) {
        if (config == null) {
            config = new Config();
        }
        config.cKi = 30000;
        config.cKj = 30000;
        return config;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.cKd ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.useCache ? (byte) 1 : (byte) 0);
        parcel.writeString(this.cKe);
        parcel.writeInt(this.cKf);
        parcel.writeInt(this.cKg);
        parcel.writeString(this.cKh);
        parcel.writeInt(this.cKi);
        parcel.writeInt(this.cKj);
        parcel.writeInt(this.cKk);
        parcel.writeString(this.method);
        parcel.writeInt(this.cKl.size());
        for (Map.Entry<String, String> entry : this.cKl.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
        parcel.writeInt(this.cKm);
    }

    public Config() {
    }

    public void readFromParcel(Parcel parcel) {
        this.cKd = parcel.readByte() != 0;
        this.useCache = parcel.readByte() != 0;
        this.cKe = parcel.readString();
        this.cKf = parcel.readInt();
        this.cKg = parcel.readInt();
        this.cKh = parcel.readString();
        this.cKi = parcel.readInt();
        this.cKj = parcel.readInt();
        this.cKk = parcel.readInt();
        this.method = parcel.readString();
        int i = parcel.readInt();
        this.cKl = new HashMap(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.cKl.put(parcel.readString(), parcel.readString());
        }
        this.cKm = parcel.readInt();
    }

    protected Config(Parcel parcel) {
        readFromParcel(parcel);
    }

    public String toString() {
        return "Config{useProxy=" + this.cKd + ", useCache=" + this.useCache + ", proxyHost='" + this.cKe + "', proxyPort=" + this.cKf + ", httpsProxyPort=" + this.cKg + ", authorization='" + this.cKh + "', connectionTimeOut=" + this.cKi + ", readTimeOut=" + this.cKj + ", writeTimeOut=" + this.cKk + ", method='" + this.method + "', property=" + this.cKl + '}';
    }
}
