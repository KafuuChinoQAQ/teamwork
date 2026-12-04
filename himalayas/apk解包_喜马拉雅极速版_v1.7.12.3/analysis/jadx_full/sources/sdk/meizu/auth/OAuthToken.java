package sdk.meizu.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ximalaya.ting.android.loginservice.ConstantsForLogin;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class OAuthToken implements Parcelable {
    public static final Parcelable.Creator<OAuthToken> CREATOR = new Parcelable.Creator<OAuthToken>() { // from class: sdk.meizu.auth.OAuthToken.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aj, reason: merged with bridge method [inline-methods] */
        public OAuthToken createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            parcel.readMap(linkedHashMap, OAuthToken.class.getClassLoader());
            return new OAuthToken(linkedHashMap);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: pp, reason: merged with bridge method [inline-methods] */
        public OAuthToken[] newArray(int i) {
            return new OAuthToken[i];
        }
    };
    private String mAccessToken;
    private String mExpireIn;
    private String mOpenId;
    private String mTokenType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private OAuthToken(HashMap<String, String> map) throws IllegalArgumentException {
        this.mAccessToken = map.get("access_token");
        if (TextUtils.isEmpty(this.mAccessToken)) {
            throw new IllegalArgumentException("access_token is null");
        }
        this.mTokenType = map.get("token_type");
        this.mExpireIn = map.get("expires_in");
        this.mOpenId = map.get(ConstantsForLogin.OPEN_ID);
    }

    public static OAuthToken e(HashMap<String, String> map) throws IllegalArgumentException {
        return new OAuthToken(map);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("access_token", this.mAccessToken);
        linkedHashMap.put("token_type", this.mTokenType);
        linkedHashMap.put("expires_in", this.mExpireIn);
        linkedHashMap.put(ConstantsForLogin.OPEN_ID, this.mOpenId);
        parcel.writeMap(linkedHashMap);
    }
}
