package com.ximalaya.ting.httpclient;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public final boolean dbL;
    public final boolean dbM;
    public final boolean dbN;
    public final long dbO;
    public final EnumC0298a dbP;
    public final b dbQ;
    public final c dbR;

    /* JADX INFO: renamed from: com.ximalaya.ting.httpclient.a$a, reason: collision with other inner class name */
    public enum EnumC0298a {
        ON_ERROR,
        IMMEDIATELY
    }

    public static class b {
        public boolean a(Map<String, ?> map, Map<String, String> map2, Map<String, ?> map3, Map<String, String> map4) {
            if (map != null && map.size() > 0) {
                if (map2 == null || map2.size() < map.size()) {
                    return false;
                }
                for (String str : map.keySet()) {
                    if (!TextUtils.equals(String.valueOf(map.get(str)), map2.get(str))) {
                        return false;
                    }
                }
            }
            if (map3 == null || map3.size() <= 0) {
                return true;
            }
            if (map4 == null || map4.size() < map3.size()) {
                return false;
            }
            for (String str2 : map3.keySet()) {
                if (!TextUtils.equals(String.valueOf(map3.get(str2)), map4.get(str2))) {
                    return false;
                }
            }
            return true;
        }
    }

    public static class c {
        public boolean c(Map<String, ?> map, Map<String, String> map2) {
            if (map == null || map.size() <= 0) {
                return true;
            }
            if (map2 == null || map2.size() < map.size()) {
                return false;
            }
            for (String str : map.keySet()) {
                if (!TextUtils.equals(String.valueOf(map.get(str)), map2.get(str))) {
                    return false;
                }
            }
            return true;
        }
    }
}
