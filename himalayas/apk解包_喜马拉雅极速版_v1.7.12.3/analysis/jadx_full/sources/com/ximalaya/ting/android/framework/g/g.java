package com.ximalaya.ting.android.framework.g;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.view.snackbar.Snackbar;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private static final int bwn = Color.parseColor("#ffffff");
    private static final int bwo = Color.parseColor("#000000");
    private static final int bwp = Color.parseColor("#000000");
    private static int bwq = bwo;
    private static int bwr = bwp;
    private static int bws = bwn;
    private static final int bwt = Color.parseColor("#ffffff");
    private static final int bwu = Color.parseColor("#000000");
    private static final int bwv = Color.parseColor("#000000");
    private static int bww = bwu;
    private static int bwx = bwv;
    private static int bwy = bwt;
    private static final int bwz = Color.parseColor("#f43530");
    private static final int bwA = Color.parseColor("#ffffff");
    private static final int bwB = Color.parseColor("#ffffff");
    private static int bwC = bwA;
    private static int bwD = bwB;
    private static int bwE = bwz;
    private static int bwF = Color.parseColor("#f8e71c");
    private static Handler mHandler = new Handler(Looper.getMainLooper());

    public static void eQ(String str) {
        com.ximalaya.ting.android.framework.g.b.h.b(str, 0);
    }

    public static void fy(String str) {
        if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            com.ximalaya.ting.android.framework.g.b.h.b(str, 0);
        }
    }

    public static void fz(String str) {
        com.ximalaya.ting.android.framework.g.b.h.d(str, 0);
    }

    public static void fA(String str) {
        com.ximalaya.ting.android.framework.g.b.h.c(str, 0);
    }

    public static void jr(int i) {
        com.ximalaya.ting.android.framework.g.b.h.b(ju(i), 0);
    }

    public static void js(int i) {
        com.ximalaya.ting.android.framework.g.b.h.c(ju(i), 0);
    }

    public static void jt(int i) {
        com.ximalaya.ting.android.framework.g.b.h.d(ju(i), 0);
    }

    public static void dismiss() {
        v.dismiss();
    }

    public static void a(Context context, String str, ViewGroup viewGroup) {
        a(context, str, viewGroup, false);
    }

    public static void a(Context context, String str, ViewGroup viewGroup, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.ximalaya.ting.android.framework.view.snackbar.i.a(Snackbar.cG(context).dh(false).E(str).dk(z).jH(bwy).jI(bww).jJ(com.ximalaya.ting.android.framework.c.f.framework_snackbar_success).a(Snackbar.a.LENGTH_SHORT).a(Snackbar.b.TOP), viewGroup, true);
    }

    public static void b(Context context, String str, ViewGroup viewGroup) {
        b(context, str, viewGroup, false);
    }

    public static void b(Context context, String str, ViewGroup viewGroup, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.ximalaya.ting.android.framework.view.snackbar.i.a(Snackbar.cG(context).dh(false).E(str).dk(z).jH(bwE).jI(bwC).jJ(com.ximalaya.ting.android.framework.c.f.framework_snackbar_fail).a(Snackbar.a.LENGTH_SHORT).a(Snackbar.b.TOP), viewGroup, true);
    }

    public static void g(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.ximalaya.ting.android.framework.g.b.h.c(str, j <= 0 ? 0 : 1);
    }

    public static void h(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.ximalaya.ting.android.framework.g.b.h.d(str, j <= 0 ? 0 : 1);
    }

    public static void i(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.ximalaya.ting.android.framework.g.b.h.b(str, j <= 0 ? 0 : 1);
    }

    private static String ju(int i) {
        Activity topActivity;
        return (i == 0 || i == -1 || (topActivity = BaseApplication.getTopActivity()) == null) ? "" : topActivity.getString(i);
    }

    public static void Kw() {
        v.dismiss();
    }
}
