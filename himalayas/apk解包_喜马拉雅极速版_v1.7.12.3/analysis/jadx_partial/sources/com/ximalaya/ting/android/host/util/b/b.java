package com.ximalaya.ting.android.host.util.b;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final String MEIZU_CLIENT_ID;
    public static final String MEIZU_CLIENT_SECRET;
    public static final String QQ_APP_ID;
    public static final String SINA_CONSUMER_KEY;
    public static String WEIXIN_APP_ID;
    public static String cns;
    public static String cnt;
    public static String cnu;
    public static List<String> cnv;

    static {
        SINA_CONSUMER_KEY = c.bzr ? "2379703992" : "36370827";
        QQ_APP_ID = c.bzr ? "101126117" : "100261563";
        MEIZU_CLIENT_ID = c.environmentId == 1 ? "bKpnutKyiLjo3p6zgHvZ" : "x2w8UPJwza3JUMraZEq2";
        MEIZU_CLIENT_SECRET = c.environmentId == 1 ? "FIr8b0RLNY6IXNjPeEK4Pk6yAOJczf" : "tQq1G6SOUncOgVk2SJ3esPxrT2Qw5V";
        cns = "com.igexin.sdk.action.PYl50KpbSK9irMiCfGfCR7";
        cnt = "pKWDuh1n2013_!^%$";
        WEIXIN_APP_ID = c.bzr ? "wx5f1f2d18a7c9d884" : "wx31f50a50576d5216";
        cnu = c.bzr ? "wx5f1f2d18a7c9d884" : "wxb9371ecb5f0f05b1";
        cnv = new ArrayList();
    }

    public static long ev(Context context) {
        return (com.ximalaya.ting.android.opensdk.a.b.isDebug && context.getPackageName().endsWith("dev")) ? 2882303761518010738L : 2882303761518010735L;
    }

    public static String ew(Context context) {
        return (com.ximalaya.ting.android.opensdk.a.b.isDebug && context.getPackageName().endsWith("dev")) ? "5851801069738" : "5921801082735";
    }
}
