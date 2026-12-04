package com.ximalaya.ting.android.hybridview.component;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.umeng.analytics.pro.b;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CompConfig implements Parcelable {
    public static final Parcelable.Creator<CompConfig> CREATOR = new Parcelable.Creator<CompConfig>() { // from class: com.ximalaya.ting.android.hybridview.component.CompConfig.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public CompConfig createFromParcel(Parcel parcel) {
            return new CompConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: lU, reason: merged with bridge method [inline-methods] */
        public CompConfig[] newArray(int i) {
            return new CompConfig[i];
        }
    };
    private static final String KEY_COMPILE_VERSION = "apiVersion";
    private CompResource compResource;
    private String compileVersion;
    private int defaultUserAgent;
    private String[] https;
    private String id;
    private CompPage[] pages;
    private String[] resources;
    private String version;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CompConfig(JSONObject jSONObject, String str) throws JSONException {
        this.id = jSONObject.getString("id");
        this.version = jSONObject.getString(com.ximalaya.ting.android.hybridview.e.a.cHK);
        this.compileVersion = jSONObject.optString("apiVersion", null);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(b.s);
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(new CompPage(jSONArrayOptJSONArray.getJSONObject(i), str));
            }
            this.pages = (CompPage[]) arrayList.toArray(new CompPage[0]);
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("https");
        if (jSONArrayOptJSONArray2 != null) {
            this.https = new String[jSONArrayOptJSONArray2.length()];
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                this.https[i2] = jSONArrayOptJSONArray2.getString(i2);
            }
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("resources");
        if (jSONArrayOptJSONArray3 != null) {
            this.resources = new String[jSONArrayOptJSONArray3.length()];
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                this.resources[i3] = jSONArrayOptJSONArray3.getString(i3);
            }
        }
        String strOptString = jSONObject.optString("resource_path");
        if (!TextUtils.isEmpty(strOptString)) {
            this.compResource = new CompResource(str, this.id, this.version, strOptString);
        }
        this.defaultUserAgent = jSONObject.optInt("default_ua", 0);
    }

    public CompPage[] ajM() {
        return this.pages;
    }

    public String[] ajN() {
        return this.https;
    }

    public String[] getResources() {
        return this.resources;
    }

    public int ajO() {
        return this.defaultUserAgent;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{id:");
        sb.append(this.id);
        sb.append(", version:");
        sb.append(this.version);
        sb.append(", ");
        sb.append("apiVersion");
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(this.compileVersion);
        sb.append(", page:[");
        CompPage[] compPageArr = this.pages;
        if (compPageArr != null) {
            for (CompPage compPage : compPageArr) {
                sb.append(compPage);
                sb.append(", ");
            }
        }
        sb.append("]}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.version);
        parcel.writeTypedArray(this.pages, i);
        parcel.writeString(this.compileVersion);
        String[] strArr = this.https;
        if (strArr == null || strArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(strArr.length);
            parcel.writeStringArray(this.https);
        }
        String[] strArr2 = this.resources;
        if (strArr2 == null || strArr2.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(strArr2.length);
            parcel.writeStringArray(this.resources);
        }
        parcel.writeInt(this.defaultUserAgent);
    }

    protected CompConfig(Parcel parcel) {
        this.id = parcel.readString();
        this.version = parcel.readString();
        this.pages = (CompPage[]) parcel.createTypedArray(CompPage.CREATOR);
        this.compileVersion = parcel.readString();
        int i = parcel.readInt();
        if (i <= 0) {
            this.https = null;
        } else {
            this.https = new String[i];
            parcel.readStringArray(this.https);
        }
        int i2 = parcel.readInt();
        if (i <= 0) {
            this.resources = null;
        } else {
            this.resources = new String[i2];
            parcel.readStringArray(this.resources);
        }
        this.defaultUserAgent = parcel.readInt();
    }
}
