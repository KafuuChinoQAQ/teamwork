package com.airbnb.lottie;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class r {
    private final Map<String, String> avv;
    private boolean avw;

    private String ax(String str) {
        return str;
    }

    public final String ay(String str) {
        if (this.avw && this.avv.containsKey(str)) {
            return this.avv.get(str);
        }
        String strAx = ax(str);
        if (this.avw) {
            this.avv.put(str, strAx);
        }
        return strAx;
    }
}
