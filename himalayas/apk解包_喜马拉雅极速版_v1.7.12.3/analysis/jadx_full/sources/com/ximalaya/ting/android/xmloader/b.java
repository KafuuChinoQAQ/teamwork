package com.ximalaya.ting.android.xmloader;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static String cSI;
    private static final boolean cSJ = lO(System.getProperty("java.vm.version"));

    public static void bf(String str, String str2) throws Exception {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            File file = new File(f(new File(str), new File(str2)));
            ArrayList arrayList = new ArrayList();
            arrayList.add("dex2oat");
            if (Build.VERSION.SDK_INT >= 24) {
                arrayList.add("--runtime-arg");
                arrayList.add("-classpath");
                arrayList.add("--runtime-arg");
                arrayList.add("&");
            }
            arrayList.add("--dex-file=" + str);
            arrayList.add("--oat-file=" + file.getAbsolutePath());
            arrayList.add("--instruction-set=" + apK());
            if (Build.VERSION.SDK_INT > 25) {
                arrayList.add("--compiler-filter=quicken");
            } else {
                arrayList.add("--compiler-filter=verify-none");
            }
            ProcessBuilder processBuilder = new ProcessBuilder(arrayList);
            processBuilder.redirectErrorStream(true);
            Process processStart = processBuilder.start();
            a.p(processStart.getInputStream());
            a.p(processStart.getErrorStream());
            try {
                int iWaitFor = processStart.waitFor();
                if (iWaitFor != 0) {
                    throw new Exception("dex2oat works unsuccessfully, exit code: " + iWaitFor);
                }
                c.i("DexInstaller_dex", (System.currentTimeMillis() - jCurrentTimeMillis) + "");
            } catch (InterruptedException e) {
                throw new IOException("dex2oat is interrupted, msg: " + e.getMessage(), e);
            }
        } catch (Exception e2) {
            throw e2;
        }
    }

    private static class a {
        static final Executor cYz = Executors.newSingleThreadExecutor();

        static void p(final InputStream inputStream) {
            cYz.execute(new Runnable() { // from class: com.ximalaya.ting.android.xmloader.b.a.1
                @Override // java.lang.Runnable
                public void run() {
                    if (inputStream == null) {
                        return;
                    }
                    do {
                        try {
                        } catch (IOException unused) {
                        } finally {
                            try {
                                inputStream.close();
                            } catch (Exception unused2) {
                            }
                        }
                    } while (inputStream.read(new byte[256]) > 0);
                }
            });
        }
    }

    public static String apK() throws Exception {
        String str = cSI;
        if (str != null) {
            return str;
        }
        cSI = (String) Class.forName("dalvik.system.VMRuntime").getDeclaredMethod("getCurrentInstructionSet", new Class[0]).invoke(null, new Object[0]);
        c.d("DexInstaller", "getCurrentInstructionSet:" + cSI);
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
