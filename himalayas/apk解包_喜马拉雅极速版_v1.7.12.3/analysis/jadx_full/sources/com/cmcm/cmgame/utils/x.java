package com.cmcm.cmgame.utils;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public class x {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }
}
