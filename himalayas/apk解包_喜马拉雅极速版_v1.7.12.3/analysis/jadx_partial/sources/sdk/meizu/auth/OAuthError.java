package sdk.meizu.auth;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class OAuthError implements Parcelable {
    public static final Parcelable.Creator<OAuthError> CREATOR = new Parcelable.Creator<OAuthError>() { // from class: sdk.meizu.auth.OAuthError.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ai, reason: merged with bridge method [inline-methods] */
        public OAuthError createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            parcel.readMap(linkedHashMap, OAuthError.class.getClassLoader());
            return new OAuthError(linkedHashMap);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: po, reason: merged with bridge method [inline-methods] */
        public OAuthError[] newArray(int i) {
            return new OAuthError[i];
        }
    };
    private static final String PARAM_ERROR_DESCRIPTION = "error_description";
    private static final String PARAM_ERROR_TYPE = "error_type";
    private String mErrorDescription;
    private String mErrorType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public OAuthError(String str) {
        this(str, "");
    }

    protected OAuthError(HashMap<String, String> map) {
        this(map.get("error_type"), map.get("error_description"));
    }

    public OAuthError(String str, String str2) {
        this.mErrorType = str;
        this.mErrorDescription = str2;
    }

    public static OAuthError x(Uri uri) {
        return new OAuthError(uri.getQueryParameter("error_type"), uri.getQueryParameter("error_description"));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("error_type", this.mErrorType);
        linkedHashMap.put("error_description", this.mErrorDescription);
        parcel.writeMap(linkedHashMap);
    }
}
