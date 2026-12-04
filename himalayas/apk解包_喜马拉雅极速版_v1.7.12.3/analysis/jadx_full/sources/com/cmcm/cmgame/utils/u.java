package com.cmcm.cmgame.utils;

import com.cmcm.cmgame.activity.H5GameActivity;

/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f2630a;

    public static void a(com.cmcm.cmgame.gamedata.b.i iVar, com.cmcm.cmgame.report.a.C0098a c0098a) {
        com.cmcm.cmgame.e.a.aNL.f();
        H5GameActivity.b(m.a(), iVar, c0098a);
    }

    public static boolean a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = jCurrentTimeMillis - f2630a <= 1000;
        f2630a = jCurrentTimeMillis;
        return z;
    }
}
