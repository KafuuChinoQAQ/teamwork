package com.ximalaya.ting.android.host.util;

import android.content.SharedPreferences;
import com.ximalaya.ting.android.host.MainApplication;

/* JADX INFO: loaded from: classes2.dex */
public class v {
    private static volatile v cmH;

    public static v ZF() {
        if (cmH == null) {
            synchronized (v.class) {
                if (cmH == null) {
                    cmH = new v();
                }
            }
        }
        return cmH;
    }

    public synchronized void ZG() {
        if (MainApplication.getMyApplicationContext() == null) {
            return;
        }
        SharedPreferences sharedPreferences = MainApplication.getMyApplicationContext().getSharedPreferences("xdcs_data", com.ximalaya.ting.android.opensdk.util.m.bpf);
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putLong("downloadstarttime", System.currentTimeMillis());
        editorEdit.apply();
    }

    public static String getTraceId() {
        SharedPreferences sharedPreferences;
        return (MainApplication.getMyApplicationContext() == null || (sharedPreferences = MainApplication.getMyApplicationContext().getSharedPreferences("xdcs_data", com.ximalaya.ting.android.opensdk.util.m.bpf)) == null) ? "" : sharedPreferences.getString("traceId", "");
    }

    public static String getSpanId() {
        SharedPreferences sharedPreferences;
        return (MainApplication.getMyApplicationContext() == null || (sharedPreferences = MainApplication.getMyApplicationContext().getSharedPreferences("xdcs_data", com.ximalaya.ting.android.opensdk.util.m.bpf)) == null) ? "" : sharedPreferences.getString("spanId", "");
    }

    public static long ZH() {
        SharedPreferences sharedPreferences;
        if (MainApplication.getMyApplicationContext() == null || (sharedPreferences = MainApplication.getMyApplicationContext().getSharedPreferences("xdcs_data", com.ximalaya.ting.android.opensdk.util.m.bpf)) == null) {
            return 0L;
        }
        return sharedPreferences.getLong("downloadstarttime", 0L);
    }
}
