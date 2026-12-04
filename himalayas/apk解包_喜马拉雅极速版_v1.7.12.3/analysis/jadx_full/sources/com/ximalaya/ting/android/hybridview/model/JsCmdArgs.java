package com.ximalaya.ting.android.hybridview.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.c.b;
import com.ximalaya.ting.android.hybridview.e.a;
import com.ximalaya.ting.android.hybridview.v;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class JsCmdArgs implements Parcelable {
    private static final String CALL_NATIVE = "callNative";
    public static final Parcelable.Creator<JsCmdArgs> CREATOR = new Parcelable.Creator<JsCmdArgs>() { // from class: com.ximalaya.ting.android.hybridview.model.JsCmdArgs.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public JsCmdArgs createFromParcel(Parcel parcel) {
            return new JsCmdArgs(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public JsCmdArgs[] newArray(int i) {
            return new JsCmdArgs[i];
        }
    };
    private static final String TAG = "JsCmdArgs";
    public String action;
    public JSONObject actionArgs;
    public String callBackKey;
    public boolean isJsSdkArgs;
    public boolean isSync;
    public String originalCallArgs;
    public String service;
    public String version;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public JsCmdArgs(String str, boolean z, String str2, String str3, String str4) {
        this.isSync = true;
        this.isJsSdkArgs = true;
        this.originalCallArgs = str;
        this.isSync = z;
        this.action = str3;
        this.version = str4;
        if (!TextUtils.isEmpty(str4)) {
            this.service = str4 + "_" + str2;
        } else {
            this.service = str2;
        }
        this.isJsSdkArgs = TextUtils.equals(str4, "oxm");
    }

    public JsCmdArgs(String str, String str2, String str3, JSONObject jSONObject) {
        this.isSync = true;
        this.isJsSdkArgs = true;
        if (!TextUtils.isEmpty(str)) {
            if (!str.startsWith("oxm_")) {
                this.service = "oxm_" + str;
            } else {
                this.service = str;
            }
        }
        this.action = str2;
        this.callBackKey = str3;
        this.actionArgs = jSONObject;
        this.isSync = false;
        this.isJsSdkArgs = true;
    }

    public JsCmdArgs(String str, boolean z, String str2, String str3, String str4, String str5, JSONObject jSONObject) {
        this.isSync = true;
        this.isJsSdkArgs = true;
        this.originalCallArgs = str;
        this.isSync = z;
        this.action = str3;
        this.version = str4;
        this.callBackKey = str5;
        this.actionArgs = jSONObject;
        this.service = str2;
        if (!TextUtils.isEmpty(str4)) {
            this.service = str4 + "_" + str2;
        } else {
            this.service = str2;
        }
        this.isJsSdkArgs = TextUtils.equals(str4, "oxm");
    }

    public JsCmdArgs() {
        this.isSync = true;
        this.isJsSdkArgs = true;
    }

    protected JsCmdArgs(Parcel parcel) {
        this.isSync = true;
        this.isJsSdkArgs = true;
        this.isSync = parcel.readByte() != 0;
        this.isJsSdkArgs = parcel.readByte() != 0;
        this.service = parcel.readString();
        this.action = parcel.readString();
        this.version = parcel.readString();
        this.originalCallArgs = parcel.readString();
        this.callBackKey = parcel.readString();
    }

    public static JsCmdArgs parse(String str, String str2) throws b {
        if (!TextUtils.isEmpty(str2)) {
            if (CALL_NATIVE.equals(str) && isMatchArgs(str2)) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    JSONObject jSONObject2 = jSONObject.getJSONObject(a.cHI);
                    return new JsCmdArgs(str2, false, jSONObject2.getString(a.cHJ), jSONObject2.getString(a.ACTION), jSONObject2.optString(a.cHK), jSONObject.getString(a.KEY), jSONObject.getJSONObject(a.cHL));
                } catch (Exception e) {
                    v.w(TAG, "jsPromoteMessage: " + str + ",callArgs:" + str2, e);
                    throw new b(e);
                }
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject3 = new JSONObject(str);
                    return new JsCmdArgs(str2, true, jSONObject3.getString(a.cHJ), jSONObject3.getString(a.ACTION), jSONObject3.optString(a.cHK));
                } catch (Exception e2) {
                    v.w(TAG, "jsPromoteMessage: " + str + ",callArgs:" + str2, e2);
                    throw new b(e2);
                }
            }
        }
        v.w(TAG, "jsPromoteMessage: " + str + ",callArgs:" + str2);
        throw new b(new Exception());
    }

    public static boolean isMatchArgs(String str) {
        return (TextUtils.isEmpty(str) || str.equals("{}") || str.equals("undefined")) ? false : true;
    }

    public String toString() {
        return "JsCmdArgs{originalCallArgs=" + this.originalCallArgs + ", isSync=" + this.isSync + ", isJsSdkArgs=" + this.isJsSdkArgs + ", service='" + this.service + "', action='" + this.action + "', version='" + this.version + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isSync ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isJsSdkArgs ? (byte) 1 : (byte) 0);
        parcel.writeString(this.service);
        parcel.writeString(this.action);
        parcel.writeString(this.version);
        parcel.writeString(this.originalCallArgs);
        parcel.writeString(this.callBackKey);
    }
}
