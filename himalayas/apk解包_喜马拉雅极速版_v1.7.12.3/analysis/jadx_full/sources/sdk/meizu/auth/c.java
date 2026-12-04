package sdk.meizu.auth;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static final String TAG = "c";
    private OAuthToken dUY;
    private OAuthError dUZ;

    public c(String str) {
        int iIndexOf;
        String strSubstring = (str == null || (iIndexOf = str.indexOf(35) + 1) <= 0 || iIndexOf >= str.length()) ? null : str.substring(iIndexOf);
        if (!TextUtils.isEmpty(strSubstring)) {
            if (strSubstring.contains("access_token")) {
                try {
                    this.dUY = OAuthToken.e(ph(strSubstring));
                    return;
                } catch (Exception e) {
                    Log.e(TAG, "ImplictAuthResponse parse:" + e.getMessage());
                    this.dUZ = new OAuthError("response_error", e.getMessage());
                    return;
                }
            }
            return;
        }
        this.dUZ = OAuthError.x(Uri.parse(str));
    }

    private HashMap<String, String> ph(String str) throws sdk.meizu.auth.a.a {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str2 : str.split("&")) {
            int iIndexOf = str2.indexOf("=");
            linkedHashMap.put(str2.substring(0, iIndexOf), str2.substring(iIndexOf + 1));
        }
        return linkedHashMap;
    }

    public OAuthToken aHd() {
        return this.dUY;
    }

    public OAuthError aHe() {
        return this.dUZ;
    }

    public boolean isSuccess() {
        return this.dUY != null;
    }
}
