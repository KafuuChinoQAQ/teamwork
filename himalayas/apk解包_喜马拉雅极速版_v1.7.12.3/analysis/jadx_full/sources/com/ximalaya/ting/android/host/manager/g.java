package com.ximalaya.ting.android.host.manager;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private Map<String, Boolean> bWb;
    private Map<String, Integer> bWc;
    private Map<String, WeakReference> bWd;

    private static class a {
        static g bWe = new g();
    }

    public static g St() {
        return a.bWe;
    }

    public void j(String str, boolean z) {
        if (this.bWb == null) {
            this.bWb = new HashMap();
        }
        this.bWb.put(str, Boolean.valueOf(z));
    }

    public void m(String str, int i) {
        if (this.bWc == null) {
            this.bWc = new HashMap();
        }
        this.bWc.put(str, Integer.valueOf(i));
    }

    public void d(String str, Object obj) {
        if (this.bWd == null) {
            this.bWd = new HashMap();
        }
        if (obj == null) {
            this.bWd.put(str, null);
        } else {
            this.bWd.put(str, new WeakReference(obj));
        }
    }

    public boolean getBoolean(String str) {
        Boolean bool;
        Map<String, Boolean> map = this.bWb;
        if (map == null || (bool = map.get(str)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public int getInt(String str) {
        Integer num;
        Map<String, Integer> map = this.bWc;
        if (map == null || (num = map.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
