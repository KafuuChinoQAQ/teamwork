package com.cmcm.cmgame.utils;

import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class ae {
    public static int a(int i) {
        if (i < 1) {
            return 0;
        }
        return a(0, i);
    }

    public static int a(int i, int i2) {
        if (i < 0 || i > i2) {
            return 0;
        }
        return i + new Random().nextInt(i2 - i);
    }
}
