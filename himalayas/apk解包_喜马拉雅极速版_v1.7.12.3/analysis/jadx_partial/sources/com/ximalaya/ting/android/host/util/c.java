package com.ximalaya.ting.android.host.util;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static final String[] clY = {"爱发言的人运气都不会太差", "万千思绪，下笔汇集评论一句", "我猜测，此刻你可能有话想说", "说点什么吧，也许Ta也正在看"};

    public static String er(boolean z) {
        if (z) {
            return "真不打算说点什么吗";
        }
        String[] strArr = clY;
        double dRandom = Math.random();
        double length = clY.length;
        Double.isNaN(length);
        return strArr[(int) (dRandom * length)];
    }
}
