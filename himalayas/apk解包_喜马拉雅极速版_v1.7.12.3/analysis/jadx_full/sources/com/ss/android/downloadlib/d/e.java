package com.ss.android.downloadlib.d;

import android.text.TextUtils;
import com.ss.android.downloadlib.a.k;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, a> f3199a = Collections.synchronizedMap(new HashMap());

    public interface a {
        void a();

        void a(String str);
    }

    public static void a(String[] strArr, a aVar) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        a(strValueOf, aVar);
        TTDelegateActivity.a(strValueOf, strArr);
    }

    public static void a(String str) {
        a aVarDQ;
        if (TextUtils.isEmpty(str) || (aVarDQ = dQ(str)) == null) {
            return;
        }
        aVarDQ.a();
    }

    public static void a(String str, String str2) {
        a aVarDQ;
        if (TextUtils.isEmpty(str) || (aVarDQ = dQ(str)) == null) {
            return;
        }
        aVarDQ.a(str2);
    }

    private static void a(String str, a aVar) {
        if (TextUtils.isEmpty(str) || aVar == null) {
            return;
        }
        f3199a.put(str, aVar);
    }

    private static a dQ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return f3199a.remove(str);
    }

    public static boolean b(String str) {
        return k.CJ().a(k.a(), str);
    }
}
