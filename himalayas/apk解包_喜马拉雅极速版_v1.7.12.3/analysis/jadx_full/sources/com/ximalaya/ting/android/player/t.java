package com.ximalaya.ting.android.player;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class t {
    public static k cPn;
    public static com.ximalaya.ting.android.player.b.d cVh;
    public static String cVi;
    public static com.ximalaya.ting.android.player.model.a cVj;
    public static Map<String, String> cVk;
    public static com.ximalaya.ting.android.player.c.b cVl;

    public static void a(k kVar) {
        cPn = kVar;
    }

    public static void release() {
        cPn = null;
        cVj = null;
        cVl = null;
        cVh = null;
    }

    public static void a(com.ximalaya.ting.android.player.b.d dVar) {
        cVh = dVar;
    }

    public static void mh(String str) {
        cVi = str;
    }

    public static void b(com.ximalaya.ting.android.player.model.a aVar) {
        cVj = aVar;
    }

    public static void a(com.ximalaya.ting.android.player.c.b bVar) {
        cVl = bVar;
    }
}
