package com.sdk.base.framework.g.f;

import android.content.Context;
import com.sdk.base.framework.b.a.c;
import com.sdk.base.framework.d.f;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3052a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f3053b = Boolean.valueOf(f.f3030b);

    public static int a(Context context, String str, String str2) {
        try {
            return context.getResources().getIdentifier(str2, str, context.getPackageName());
        } catch (Exception e) {
            c.c(f3052a, "获取" + str + "《" + str2 + "》失败！\n" + e.toString(), f3053b);
            return 0;
        }
    }
}
