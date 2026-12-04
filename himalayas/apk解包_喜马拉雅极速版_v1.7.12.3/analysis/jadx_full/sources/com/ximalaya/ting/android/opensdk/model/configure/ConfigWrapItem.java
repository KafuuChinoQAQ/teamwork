package com.ximalaya.ting.android.opensdk.model.configure;

import android.os.Parcel;
import android.os.Parcelable;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.xmlog.XmLogger;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class ConfigWrapItem implements Parcelable {
    public static final Parcelable.Creator<ConfigWrapItem> CREATOR = new Parcelable.Creator<ConfigWrapItem>() { // from class: com.ximalaya.ting.android.opensdk.model.configure.ConfigWrapItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigWrapItem createFromParcel(Parcel parcel) {
            return new ConfigWrapItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigWrapItem[] newArray(int i) {
            return new ConfigWrapItem[i];
        }
    };
    public static final String TYPE_BOOL = "type_bool";
    public static final String TYPE_INT = "type_int";
    public static final String TYPE_STRING = "type_string";
    public String groupName;
    public String itemName;
    public String type;
    public String value;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ConfigWrapItem(String str, String str2, String str3, String str4) {
        this.groupName = str;
        this.itemName = str2;
        this.value = str3;
        this.type = str4;
    }

    protected ConfigWrapItem(Parcel parcel) {
        this.groupName = parcel.readString();
        this.itemName = parcel.readString();
        this.value = parcel.readString();
        this.type = parcel.readString();
    }

    public void onHandleItem() {
        try {
            if ("xmlog".equals(this.itemName)) {
                XmLogger.enableLog(Boolean.valueOf(this.value).booleanValue());
            } else if ("xmlogsync".equals(this.itemName)) {
                XmLogger.enableSyncLog(Boolean.valueOf(this.value).booleanValue());
            } else if ("xlog:android:send".equals(this.itemName)) {
                if ("true".equals(this.value)) {
                    XmLogger.setNotSend(true);
                } else {
                    XmLogger.setNotSend(false);
                }
            } else if ("xlog:android:write".equals(this.itemName) && this.value != null && !"__null__".equals(this.value)) {
                XmLogger.setCloseTypes(Arrays.asList(this.value.split(Constants.ACCEPT_TIME_SEPARATOR_SP)));
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.groupName);
        parcel.writeString(this.itemName);
        parcel.writeString(this.value);
        parcel.writeString(this.type);
    }
}
