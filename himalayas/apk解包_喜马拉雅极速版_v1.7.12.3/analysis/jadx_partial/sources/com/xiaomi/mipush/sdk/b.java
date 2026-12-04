package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.xiaomi.push.hl;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static StackTraceElement[] f4439a;

    public static void a() {
        try {
            f4439a = Thread.getAllStackTraces().get(Thread.currentThread());
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context) {
        com.xiaomi.push.ai.a(context).a(new c(context), 20);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(int i) {
        StackTraceElement[] stackTraceElementArr = f4439a;
        if (stackTraceElementArr == null || stackTraceElementArr.length <= 4) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 4; i2 < f4439a.length && i2 < i + 4; i2++) {
            try {
                arrayList.add(f4439a[i2].toString());
            } catch (Exception unused) {
                return "";
            }
        }
        return arrayList.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m54b(Context context) {
        com.xiaomi.push.service.ag agVarA = com.xiaomi.push.service.ag.a(context);
        if (!agVarA.a(hl.AggregationSdkMonitorSwitch.a(), false)) {
            return false;
        }
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_upload_call_stack_timestamp", 0L)) >= ((long) Math.max(60, agVarA.a(hl.AggregationSdkMonitorFrequency.a(), 86400)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.putLong("last_upload_call_stack_timestamp", System.currentTimeMillis());
        editorEdit.commit();
    }
}
