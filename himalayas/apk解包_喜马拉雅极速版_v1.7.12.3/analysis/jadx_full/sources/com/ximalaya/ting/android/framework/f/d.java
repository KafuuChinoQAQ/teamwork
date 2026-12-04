package com.ximalaya.ting.android.framework.f;

/* JADX INFO: loaded from: classes2.dex */
class d {
    static void a(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }
}
