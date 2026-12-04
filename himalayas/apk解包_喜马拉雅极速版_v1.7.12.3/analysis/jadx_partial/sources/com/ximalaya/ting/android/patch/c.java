package com.ximalaya.ting.android.patch;

import android.os.Build;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static String cSI;
    private static final boolean cSJ = lO(System.getProperty("java.vm.version"));

    public static String apK() throws Exception {
        String str = cSI;
        if (str != null) {
            return str;
        }
        cSI = (String) Class.forName("dalvik.system.VMRuntime").getDeclaredMethod("getCurrentInstructionSet", new Class[0]).invoke(null, new Object[0]);
        com.ximalaya.ting.android.xmutil.d.d("DexInstaller", "getCurrentInstructionSet:" + cSI);
        return cSI;
    }

    public static String f(File file, File file2) throws Exception {
        if (Build.VERSION.SDK_INT > 25) {
            try {
                String strApK = apK();
                File parentFile = file.getParentFile();
                String name = file.getName();
                int iLastIndexOf = name.lastIndexOf(46);
                if (iLastIndexOf > 0) {
                    name = name.substring(0, iLastIndexOf);
                }
                return parentFile.getAbsolutePath() + "/oat/" + strApK + "/" + name + ".odex";
            } catch (Exception e) {
                throw e;
            }
        }
        String name2 = file.getName();
        if (!name2.endsWith(".dex")) {
            int iLastIndexOf2 = name2.lastIndexOf(".");
            if (iLastIndexOf2 < 0) {
                name2 = name2 + ".dex";
            } else {
                StringBuilder sb = new StringBuilder(iLastIndexOf2 + 4);
                sb.append((CharSequence) name2, 0, iLastIndexOf2);
                sb.append(".dex");
                name2 = sb.toString();
            }
        }
        return new File(file2, name2).getPath();
    }

    private static boolean lO(String str) {
        if (str == null) {
            return false;
        }
        Matcher matcher = Pattern.compile("(\\d+)\\.(\\d+)(\\.\\d+)?").matcher(str);
        if (!matcher.matches()) {
            return false;
        }
        try {
            int i = Integer.parseInt(matcher.group(1));
            return i > 2 || (i == 2 && Integer.parseInt(matcher.group(2)) >= 1);
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
