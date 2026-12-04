package com.ximalaya.ting.android.player;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class v {
    public static boolean cVt = false;
    public static int cVu = 30;
    public static String cVv = Environment.getExternalStorageDirectory().getPath() + "/ting";
    public static String cVw = cVv + "/player_caching";
    public static String cVx = cVw + "/audio";
    public static String cVy = "playcache.info";
    public static String cVz = cVx + File.separator + cVy;
    public static boolean isDebug = false;

    public static void fw(Context context) {
        if (context == null || context.getExternalFilesDir("") == null) {
            return;
        }
        try {
            cVv = context.getExternalFilesDir("") + "";
            cVw = cVv + "/player_caching";
            cVx = cVw + "/audio";
            cVz = cVx + File.separator + cVy;
            new File(cVx).mkdirs();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
