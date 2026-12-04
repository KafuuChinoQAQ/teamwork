package com.ximalaya.ting.android.host.manager.login;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static Bundle a(Bundle bundle, int i) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putInt("login_by", i);
        return bundle;
    }

    public static int I(Bundle bundle) {
        if (bundle == null) {
            return 0;
        }
        return bundle.getInt("login_by", 0);
    }

    public static Bundle f(Bundle bundle, String str) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("login_title", str);
        return bundle;
    }

    public static String J(Bundle bundle) {
        String string = bundle.getString("login_title");
        return TextUtils.isEmpty(string) ? "登录" : string;
    }

    public static Bundle b(Bundle bundle, int i) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putInt("login_from", i);
        return bundle;
    }

    public static int K(Bundle bundle) {
        if (bundle == null) {
            return 0;
        }
        return bundle.getInt("login_from", 0);
    }
}
