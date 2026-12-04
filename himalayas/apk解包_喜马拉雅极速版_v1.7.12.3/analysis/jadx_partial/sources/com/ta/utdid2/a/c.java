package com.ta.utdid2.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import com.ta.utdid2.b.a.d;
import com.ta.utdid2.b.a.h;
import com.ta.utdid2.b.a.i;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final String TAG = "com.ta.utdid2.a.c";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, String> f3339a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<String, Long> f3340b = new ConcurrentHashMap();

    public static void a(Context context, String str, String str2, String str3) {
        if (context == null) {
            Log.e(TAG, "no context!");
            return;
        }
        String strC = c(str, str3);
        long jCurrentTimeMillis = System.currentTimeMillis();
        f3339a.put(strC, str2);
        f3340b.put(strC, Long.valueOf(jCurrentTimeMillis));
        SharedPreferences sharedPreferences = context.getSharedPreferences("OfJbkLdFbPOMbGyP", 0);
        if (Build.VERSION.SDK_INT >= 9) {
            h.a(sharedPreferences.edit().putString("EvQwnbilKezpOJey".concat(strC), str2));
            h.a(sharedPreferences.edit().putLong("rKrMJgyAEbVtSQGi".concat(strC), jCurrentTimeMillis));
        } else {
            sharedPreferences.edit().putString("EvQwnbilKezpOJey".concat(strC), str2).commit();
            sharedPreferences.edit().putLong("rKrMJgyAEbVtSQGi".concat(strC), jCurrentTimeMillis).commit();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m5a(Context context, String str, String str2) {
        if (context == null) {
            Log.e(TAG, "no context!");
            return "";
        }
        String strC = c(str, str2);
        String str3 = f3339a.get(strC);
        if (d.e) {
            Log.d(TAG, "cache AID:" + str3);
        }
        if (!i.m8a(str3)) {
            return str3;
        }
        String string = context.getSharedPreferences("OfJbkLdFbPOMbGyP", 0).getString("EvQwnbilKezpOJey".concat(strC), "");
        f3339a.put(strC, string);
        return string;
    }

    public static long a(Context context, String str, String str2) {
        if (context == null) {
            Log.e(TAG, "no context!");
            return 0L;
        }
        String strC = c(str, str2);
        Long lValueOf = Long.valueOf(f3340b.containsKey(strC) ? f3340b.get(strC).longValue() : 0L);
        if (d.e) {
            Log.d(TAG, "cache AIDGenTime:" + lValueOf);
        }
        if (lValueOf.longValue() == 0) {
            lValueOf = Long.valueOf(context.getSharedPreferences("OfJbkLdFbPOMbGyP", 0).getLong("rKrMJgyAEbVtSQGi".concat(strC), 0L));
            f3340b.put(strC, lValueOf);
        }
        return lValueOf.longValue();
    }

    private static String c(String str, String str2) {
        String strEncodeToString;
        if (Build.VERSION.SDK_INT >= 8) {
            strEncodeToString = com.ta.utdid2.b.a.c.encodeToString(str.concat(str2).getBytes(), 2);
        } else {
            strEncodeToString = com.ta.utdid2.b.a.b.encodeToString(str.concat(str2).getBytes(), 2);
        }
        if (d.e) {
            Log.d(TAG, "encodedName:" + strEncodeToString);
        }
        return strEncodeToString;
    }
}
