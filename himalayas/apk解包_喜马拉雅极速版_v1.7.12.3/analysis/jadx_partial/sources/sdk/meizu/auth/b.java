package sdk.meizu.auth;

import android.content.Intent;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public enum b {
    AUTH_CODE("code"),
    IMPLICT("token");

    private static final String TAG = b.class.getSimpleName();
    String dUW;

    b(String str) {
        this.dUW = str;
    }

    public String aHc() {
        return this.dUW;
    }

    public static b t(Intent intent) {
        try {
            return valueOf(intent.getStringExtra("auth_type"));
        } catch (IllegalArgumentException e) {
            Log.e(TAG, e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
