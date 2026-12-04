package com.bytedance.embed_device_register;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.bytedance.embedapplog.IOaidObserver;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1181a = b.class.getSimpleName() + "#";

    @AnyThread
    public static void a(@NonNull Context context, @NonNull SharedPreferences sharedPreferences) {
        g.a(context, sharedPreferences);
    }

    @WorkerThread
    public static String a(SharedPreferences sharedPreferences) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strA = a.a(sharedPreferences);
        c.a("TrackerDr", f1181a + "getCdid takes " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        return strA;
    }

    @Nullable
    @WorkerThread
    public static Map<String, String> b(@NonNull Context context, @NonNull SharedPreferences sharedPreferences) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Map<String, String> mapB = g.b(context, sharedPreferences);
        c.a("TrackerDr", f1181a + "getOaid takes " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
        return mapB;
    }

    @Nullable
    @AnyThread
    public static String p(@Nullable JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optString("id", null);
        }
        return null;
    }

    @AnyThread
    public static void a(@Nullable IOaidObserver iOaidObserver) {
        g.a(iOaidObserver);
    }
}
