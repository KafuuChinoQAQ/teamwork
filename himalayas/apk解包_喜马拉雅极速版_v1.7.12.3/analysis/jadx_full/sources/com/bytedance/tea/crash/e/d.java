package com.bytedance.tea.crash.e;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2384a;

    public d(Context context) {
        this.f2384a = context;
    }

    public void a(boolean z) {
        a();
        if (z) {
            b();
        }
    }

    private void a() {
        try {
            SharedPreferences sharedPreferences = this.f2384a.getSharedPreferences("npth", 0);
            long j = sharedPreferences.getLong("history_time", -1L);
            if (j < 0) {
                sharedPreferences.edit().putLong("history_time", System.currentTimeMillis()).apply();
            } else if (System.currentTimeMillis() - j > 86400000) {
                com.bytedance.tea.crash.g.d.a(com.bytedance.tea.crash.g.h.b(this.f2384a));
                sharedPreferences.edit().putLong("history_time", System.currentTimeMillis()).apply();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void b() {
        File[] fileArrC = c(com.bytedance.tea.crash.g.h.a(this.f2384a), ".npth");
        if (fileArrC == null) {
            return;
        }
        Arrays.sort(fileArrC, Collections.reverseOrder());
        for (int i = 0; i < fileArrC.length && i < 50; i++) {
            File file = fileArrC[i];
            try {
                if (com.bytedance.tea.crash.b.a.vi().a(file.getAbsolutePath())) {
                    com.bytedance.tea.crash.g.d.a(file);
                } else {
                    com.bytedance.tea.crash.c.c cVarAZ = com.bytedance.tea.crash.g.d.aZ(file.getAbsolutePath());
                    if (cVarAZ != null && cVarAZ.b() != null) {
                        JSONObject jSONObjectB = cVarAZ.b();
                        i(file.getName(), jSONObjectB);
                        cVarAZ.b().put("upload_scene", "launch_scan");
                        if (com.bytedance.tea.crash.upload.b.f(cVarAZ.a(), jSONObjectB.toString(), cVarAZ.c()).a() && !com.bytedance.tea.crash.g.d.a(file)) {
                            com.bytedance.tea.crash.b.a.vi().a(com.bytedance.tea.crash.b.a.a.aW(file.getAbsolutePath()));
                        }
                    }
                }
            } catch (Exception e) {
                com.bytedance.tea.crash.g.j.h(e);
            }
        }
    }

    private com.bytedance.tea.crash.c i(String str, JSONObject jSONObject) {
        if (jSONObject == null && TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("launch_")) {
            return com.bytedance.tea.crash.c.LAUNCH;
        }
        if (str.startsWith("anr_")) {
            return com.bytedance.tea.crash.c.ANR;
        }
        if (str.startsWith("java_")) {
            if (jSONObject.optInt("is_dart") == 1) {
                return com.bytedance.tea.crash.c.DART;
            }
            if (jSONObject.optInt("isJava") == 1) {
                return com.bytedance.tea.crash.c.JAVA;
            }
        }
        return null;
    }

    private File[] c(File file, String str) {
        if (!file.exists()) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return file.listFiles();
        }
        return file.listFiles(new FilenameFilter() { // from class: com.bytedance.tea.crash.e.d.1
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str2) {
                return str2 != null && str2.endsWith(".npth");
            }
        });
    }
}
