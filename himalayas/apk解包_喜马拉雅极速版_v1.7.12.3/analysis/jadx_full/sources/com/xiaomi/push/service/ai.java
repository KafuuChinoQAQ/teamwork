package com.xiaomi.push.service;

import com.xiaomi.push.hm;
import com.xiaomi.push.hn;

/* JADX INFO: loaded from: classes.dex */
/* synthetic */ class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f4866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ int[] f4867b = new int[hn.values().length];

    static {
        try {
            f4867b[hn.INT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f4867b[hn.LONG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f4867b[hn.STRING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f4867b[hn.BOOLEAN.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f4866a = new int[hm.values().length];
        try {
            f4866a[hm.MISC_CONFIG.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f4866a[hm.PLUGIN_CONFIG.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
