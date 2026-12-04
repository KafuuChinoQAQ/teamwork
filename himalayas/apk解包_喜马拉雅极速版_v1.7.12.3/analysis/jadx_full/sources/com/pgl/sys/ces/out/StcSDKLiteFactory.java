package com.pgl.sys.ces.out;

import android.content.Context;
import com.pgl.sys.ces.b;

/* JADX INFO: loaded from: classes.dex */
public class StcSDKLiteFactory {
    private static ISdkLite aUJ;

    public static ISdkLite getInstance() {
        return aUJ;
    }

    @Deprecated
    public static ISdkLite getSDK(Context context, String str) {
        if (aUJ == null) {
            synchronized (StcSDKLiteFactory.class) {
                if (aUJ == null) {
                    aUJ = b.a(context, str, 255);
                }
            }
        }
        return aUJ;
    }

    public static ISdkLite getSDK(Context context, String str, int i) {
        if (aUJ == null) {
            synchronized (StcSDKLiteFactory.class) {
                if (aUJ == null) {
                    aUJ = b.a(context, str, i);
                }
            }
        }
        return aUJ;
    }
}
