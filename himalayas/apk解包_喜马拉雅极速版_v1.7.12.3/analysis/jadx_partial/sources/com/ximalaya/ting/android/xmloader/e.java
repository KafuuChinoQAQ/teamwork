package com.ximalaya.ting.android.xmloader;

import android.os.Build;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private static char[] aYf = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static String cSI = null;

    public static String apK() throws Exception {
        String str = cSI;
        if (str != null) {
            return str;
        }
        cSI = (String) Class.forName("dalvik.system.VMRuntime").getDeclaredMethod("getCurrentInstructionSet", new Class[0]).invoke(null, new Object[0]);
        c.d("Tinker.PatchFileUtil", "getCurrentInstructionSet:" + cSI);
        return cSI;
    }

    public static String f(File file, File file2) {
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
                throw new RuntimeException("getCurrentInstructionSet fail:", e);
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
}
