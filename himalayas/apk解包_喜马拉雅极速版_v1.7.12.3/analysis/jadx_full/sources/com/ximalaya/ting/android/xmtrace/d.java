package com.ximalaya.ting.android.xmtrace;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.xmtrace.model.ConfigInfo;
import com.ximalaya.ting.android.xmtrace.model.RNInfo;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private ConcurrentMap<String, RNInfo> cZL = new ConcurrentHashMap();
    private Map<String, String> cZM = new HashMap();
    private AtomicIntegerArray cZN = new AtomicIntegerArray(2);
    public Object object = new Object();

    public static class a {
        public static d cZO = new d();
    }

    public static d asl() {
        return a.cZO;
    }

    public void asm() {
        this.cZN.set(1, 1);
    }

    public void a(String str, ConfigInfo.VersionInfo versionInfo) {
        RNInfo rNInfo;
        ConcurrentMap<String, RNInfo> concurrentMap = this.cZL;
        if (concurrentMap == null || versionInfo == null || (rNInfo = concurrentMap.get(str)) == null) {
            return;
        }
        if (!versionInfo.equals(rNInfo.getConfigVersion())) {
            rNInfo.setConfigVersion(versionInfo);
            a(rNInfo);
        } else if (this.cZN.get(0) == 1 && this.cZM.get(str) == null) {
            rNInfo.setConfigVersion(versionInfo);
            a(rNInfo);
        }
    }

    private void a(RNInfo rNInfo) {
        if (com.ximalaya.ting.android.xmtrace.c.e.isNetworkAvailable(g.asD().getContext()) && !TextUtils.isEmpty(rNInfo.getConfigVersion().versionValue)) {
            com.ximalaya.ting.android.xmtrace.a.a(new com.ximalaya.ting.android.xmtrace.a.b(rNInfo.getConfigVersion(), b(rNInfo.getConfigVersion()), rNInfo.getRnBundleName() + "_rn_config.cfg", true));
        }
    }

    public void a(ConfigInfo.VersionInfo versionInfo) {
        if (versionInfo == null || versionInfo.getBundle() == null) {
            return;
        }
        RNInfo rNInfo = this.cZL.get(versionInfo.getBundle());
        if (rNInfo != null) {
            rNInfo.setConfigVersion(versionInfo);
        }
        b(versionInfo.getBundle(), versionInfo);
    }

    public synchronized void t(String str, String str2, String str3) {
        this.cZM.put(str, str3);
    }

    public void clearCache(Context context) {
        ConcurrentMap<String, RNInfo> concurrentMap = this.cZL;
        if (concurrentMap == null) {
            return;
        }
        for (Map.Entry<String, RNInfo> entry : concurrentMap.entrySet()) {
            Y(context, entry.getKey());
            File file = new File(f.dao, entry.getKey() + "_rn_config.cfg");
            if (file.exists()) {
                file.delete();
            }
        }
    }

    private String b(ConfigInfo.VersionInfo versionInfo) {
        StringBuilder sb = new StringBuilder(g.asD().asL().asy());
        if (versionInfo == null || TextUtils.isEmpty(versionInfo.versionValue)) {
            return null;
        }
        sb.append(versionInfo.versionValue);
        return sb.toString();
    }

    public void b(String str, ConfigInfo.VersionInfo versionInfo) {
        try {
            SharedPreferences.Editor editorEdit = g.asD().getContext().getSharedPreferences("rn_trace_config.cfg", 0).edit();
            editorEdit.putString(str, new Gson().toJson(versionInfo));
            editorEdit.apply();
        } catch (Exception unused) {
        }
    }

    public void Y(Context context, String str) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("rn_trace_config.cfg", 0).edit();
            editorEdit.remove(str);
            editorEdit.apply();
        } catch (Exception unused) {
        }
    }
}
