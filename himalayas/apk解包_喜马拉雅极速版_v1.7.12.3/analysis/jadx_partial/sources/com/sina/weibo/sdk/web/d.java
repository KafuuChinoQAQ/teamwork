package com.sina.weibo.sdk.web;

import android.text.TextUtils;
import com.sina.weibo.sdk.auth.WbAuthListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private static d aYm;
    private Map<String, WbAuthListener> aYn = new HashMap();

    private d() {
    }

    public static synchronized d AW() {
        if (aYm == null) {
            aYm = new d();
        }
        return aYm;
    }

    public synchronized WbAuthListener cO(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.aYn.get(str);
    }

    public synchronized void a(String str, WbAuthListener wbAuthListener) {
        if (!TextUtils.isEmpty(str) && wbAuthListener != null) {
            this.aYn.put(str, wbAuthListener);
        }
    }

    public synchronized void cP(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.aYn.remove(str);
    }

    public String AX() {
        return String.valueOf(System.currentTimeMillis());
    }
}
