package com.cmic.sso.sdk.utils;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public class u {
    private static String a(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        try {
            Process processStart = new ProcessBuilder(strArr).start();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream()));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
            }
            processStart.getInputStream().close();
            processStart.destroy();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sb.toString();
    }

    public static boolean a() {
        try {
            for (String str : new String[]{"/system/xbin/", "/system/bin/", "/system/sbin/", "/sbin/", "/vendor/bin/", "/su/bin/"}) {
                String str2 = str + "su";
                if (new File(str2).exists()) {
                    String strA = a(new String[]{"ls", "-l", str2});
                    g.b("cyb", "isRooted=" + strA);
                    return (TextUtils.isEmpty(strA) || strA.indexOf("root") == strA.lastIndexOf("root")) ? false : true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
