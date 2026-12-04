package com.bytedance.tea.crash.a;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Looper;
import android.os.Process;
import com.bytedance.tea.crash.g.m;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static JSONObject a(boolean z) throws JSONException {
        StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("thread_number", 1);
        jSONObject.put("mainStackFromTrace", m.a(stackTrace));
        return jSONObject;
    }

    static String a(Context context, int i) {
        ActivityManager.ProcessErrorStateInfo processErrorStateInfoD = com.bytedance.tea.crash.g.a.D(context, i);
        if (processErrorStateInfoD == null || Process.myPid() != processErrorStateInfoD.pid) {
            return null;
        }
        return b.a(processErrorStateInfoD);
    }
}
