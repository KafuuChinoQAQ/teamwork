package com.ximalaya.ting.android.hybridview.component;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.n;
import com.google.gson.o;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class PresetComponent extends Component {
    public static final Parcelable.Creator<PresetComponent> CREATOR = new Parcelable.Creator<PresetComponent>() { // from class: com.ximalaya.ting.android.hybridview.component.PresetComponent.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ac, reason: merged with bridge method [inline-methods] */
        public PresetComponent createFromParcel(Parcel parcel) {
            return new PresetComponent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: lY, reason: merged with bridge method [inline-methods] */
        public PresetComponent[] newArray(int i) {
            return new PresetComponent[i];
        }
    };
    private String presetFiles;

    @Override // com.ximalaya.ting.android.hybridview.component.Component, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PresetComponent(JSONObject jSONObject, String str) throws JSONException {
        super(jSONObject, str);
        this.presetFiles = jSONObject.getString("files");
    }

    public PresetComponent(n nVar, String str) throws o {
        super(nVar, str);
        this.presetFiles = com.ximalaya.ting.android.hybridview.component.a.a.c(nVar, "files");
    }

    public String[] ake() {
        return this.presetFiles.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
    }

    @Override // com.ximalaya.ting.android.hybridview.component.Component, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.presetFiles);
    }

    protected PresetComponent(Parcel parcel) {
        super(parcel);
        this.presetFiles = parcel.readString();
    }
}
