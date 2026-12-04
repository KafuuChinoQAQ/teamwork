package com.cmcm.cmgame.utils;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f2622a;
    private static Application aPi;
    private static com.cmcm.cmgame.f aPk;
    private static com.cmcm.cmgame.j aPl;
    private static com.cmcm.cmgame.h aPm;
    private static com.cmcm.cmgame.g aPn;
    private static com.cmcm.cmgame.i aPo;
    private static boolean c;
    private static String d;
    private static String e;
    private static boolean k;
    private static com.cmcm.cmgame.k aPj = new r();
    private static boolean l = false;

    public static String d() {
        return "20191008165935";
    }

    public static void a(Context context) {
        f2622a = context;
    }

    public static Context a() {
        return f2622a;
    }

    public static Application yE() {
        return aPi;
    }

    public static void a(Application application) {
        aPi = application;
    }

    public static boolean c() {
        return c;
    }

    public static void a(boolean z) {
        c = z;
    }

    public static long e() {
        return com.cmcm.cmgame.e.a.aNL.b();
    }

    public static String f() {
        return d;
    }

    public static void a(String str) {
        d = str;
    }

    public static String g() {
        return e;
    }

    public static void b(String str) {
        e = str;
    }

    public static com.cmcm.cmgame.k yF() {
        return aPj;
    }

    public static void a(com.cmcm.cmgame.k kVar) {
        aPj = kVar;
    }

    public static com.cmcm.cmgame.f yG() {
        return aPk;
    }

    public static void b(com.cmcm.cmgame.f fVar) {
        aPk = fVar;
    }

    public static com.cmcm.cmgame.j yH() {
        return aPl;
    }

    public static void b(com.cmcm.cmgame.j jVar) {
        aPl = jVar;
    }

    public static com.cmcm.cmgame.i yI() {
        return aPo;
    }

    public static void b(com.cmcm.cmgame.i iVar) {
        aPo = iVar;
    }

    public static com.cmcm.cmgame.h yJ() {
        return aPm;
    }

    public static com.cmcm.cmgame.g yK() {
        return aPn;
    }

    public static void b(boolean z) {
        k = z;
    }

    public static boolean n() {
        return k;
    }

    public static void c(boolean z) {
        l = z;
    }

    public static boolean o() {
        return l;
    }
}
