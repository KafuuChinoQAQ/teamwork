package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.statistics.common.d;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f4148a = "native";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f4149b = "";
    public static int c;
    private static String d;

    public static String a(Context context) {
        if (TextUtils.isEmpty(d)) {
            d = d.a(context).b();
        }
        return d;
    }
}
