package com.cmic.sso.sdk.a;

import android.annotation.SuppressLint;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public class a {

    /* JADX INFO: renamed from: com.cmic.sso.sdk.a.a$a, reason: collision with other inner class name */
    public enum EnumC0102a {
        UNKNOWN,
        SAMSUNG,
        HUAWEI
    }

    static int a() {
        return a(b());
    }

    private static int a(EnumC0102a enumC0102a) {
        switch (enumC0102a) {
            case HUAWEI:
                return 0;
            case SAMSUNG:
                return 1;
            default:
                return -1;
        }
    }

    private static EnumC0102a b() {
        String str = Build.BRAND;
        if (str.equalsIgnoreCase("samsung")) {
            return EnumC0102a.SAMSUNG;
        }
        return str.equalsIgnoreCase("Huawei") ? EnumC0102a.HUAWEI : EnumC0102a.UNKNOWN;
    }
}
