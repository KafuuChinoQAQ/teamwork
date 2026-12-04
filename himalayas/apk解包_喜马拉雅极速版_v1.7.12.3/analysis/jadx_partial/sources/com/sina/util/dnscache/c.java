package com.sina.util.dnscache;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private ConcurrentHashMap<String, Long> aVB = new ConcurrentHashMap<>();
    private long aVC = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;

    public void D(long j) {
        this.aVC = j;
    }

    public synchronized void a(String str, Long l) {
        this.aVB.put(str, l);
    }

    public synchronized boolean ck(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!this.aVB.containsKey(str)) {
            return false;
        }
        if (System.currentTimeMillis() - this.aVB.get(str).longValue() < this.aVC) {
            return true;
        }
        this.aVB.remove(str);
        return false;
    }
}
