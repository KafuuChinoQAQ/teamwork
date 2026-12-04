package com.ximalaya.ting.android.framework.g;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Stack;

/* JADX INFO: loaded from: classes2.dex */
public class k extends com.ximalaya.ting.android.opensdk.util.e {
    public static boolean KA() {
        return "mounted".equals(Environment.getExternalStorageState()) && Environment.getExternalStorageDirectory().canWrite();
    }

    public static final long KB() {
        float fAlu = 0.0f;
        if (KA()) {
            fAlu = com.ximalaya.ting.android.opensdk.player.a.alu() + y(new File(com.ximalaya.ting.android.framework.c.h.bto)) + 0.0f;
        }
        return (long) fAlu;
    }

    public static long y(File file) {
        long length;
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            String str = null;
            if (!file.exists()) {
                str = file + " does not exist";
            } else if (!file.isDirectory()) {
                str = file + " is not a directory";
            }
            return str != null ? 0L : 0L;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                length = y(file2);
            } else {
                length = file2.length();
            }
            j += length;
        }
        return j;
    }

    public static String ah(Context context, String str) {
        StringBuilder sb;
        if (context == null) {
            return "";
        }
        String strB = "";
        if ("".equals("")) {
            InputStream inputStreamOpen = null;
            try {
                try {
                    inputStreamOpen = context.getResources().getAssets().open(str);
                    strB = b(inputStreamOpen, "UTF-8");
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException e) {
                            e = e;
                            sb = new StringBuilder();
                            sb.append("close getAssets 发生异常:");
                            sb.append(e.toString());
                            com.ximalaya.ting.android.xmutil.d.log(sb.toString());
                        }
                    }
                } catch (Throwable th) {
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException e2) {
                            com.ximalaya.ting.android.xmutil.d.log("close getAssets 发生异常:" + e2.toString());
                        }
                    }
                    throw th;
                }
            } catch (Exception e3) {
                com.ximalaya.ting.android.xmutil.d.log("getAssets 发生异常:" + e3.toString());
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e4) {
                        e = e4;
                        sb = new StringBuilder();
                        sb.append("close getAssets 发生异常:");
                        sb.append(e.toString());
                        com.ximalaya.ting.android.xmutil.d.log(sb.toString());
                    }
                }
            }
        }
        return strB == null ? "" : strB;
    }

    public static String b(InputStream inputStream, String str) {
        try {
            byte[] bArr = new byte[inputStream.available()];
            inputStream.read(bArr);
            return new String(bArr, str);
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static long z(File file) {
        if (file != null) {
            try {
                if (file.exists()) {
                    StatFs statFs = new StatFs(file.getPath());
                    return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
                }
            } catch (Exception unused) {
                return -1L;
            }
        }
        return -1L;
    }

    public static boolean A(File file) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    A(file2);
                }
            }
            if (file.getPath().contains("download")) {
                return true;
            }
            file.delete();
            return true;
        }
        if (file.getPath().contains("download")) {
            return true;
        }
        file.delete();
        return true;
    }

    public static boolean fB(String str) {
        return A(new File(str));
    }

    public static long fC(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return B(new File(str));
    }

    public static long B(File file) {
        long length = 0;
        if (file == null || !file.exists() || !file.canRead()) {
            return 0L;
        }
        if (file.isFile()) {
            return file.length();
        }
        Stack stack = new Stack();
        stack.push(file);
        while (!stack.empty()) {
            File file2 = (File) stack.pop();
            if (file2 != null) {
                if (file2.isFile()) {
                    length += file2.length();
                } else {
                    File[] fileArrListFiles = file2.listFiles();
                    if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                        for (File file3 : fileArrListFiles) {
                            if (file3 != null) {
                                if (file3.isFile()) {
                                    length += file3.length();
                                } else {
                                    stack.push(file3);
                                }
                            }
                        }
                    }
                }
            }
        }
        return length;
    }

    public static boolean c(InputStream inputStream, String str) throws Throwable {
        if (inputStream == null || TextUtils.isEmpty(str)) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(fD(str));
                try {
                    byte[] bArr = new byte[WXMediaMessage.TITLE_LENGTH_LIMIT];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i);
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    try {
                        fileOutputStream2.close();
                        return true;
                    } catch (IOException e2) {
                        e2.printStackTrace();
                        return true;
                    }
                } catch (IOException e3) {
                    e = e3;
                    fileOutputStream = fileOutputStream2;
                    e.printStackTrace();
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException e7) {
                            e7.printStackTrace();
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (IOException e8) {
                e = e8;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String e(Context context, long j) {
        File file = new File(cv(context));
        if (!file.exists()) {
            file.mkdirs();
        }
        return cv(context) + File.separator + "track" + j;
    }

    public static String cv(Context context) {
        if (context == null) {
            return "";
        }
        String externalStorageState = "";
        try {
            externalStorageState = Environment.getExternalStorageState();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if ("mounted".equals(externalStorageState)) {
            return Environment.getExternalStorageDirectory().getPath() + "/Android/data/" + context.getPackageName() + "/files/playinfo";
        }
        return context.getFilesDir().getPath() + "/playinfo";
    }

    public static File fD(String str) {
        return com.ximalaya.ting.android.player.p.fD(str);
    }

    public static void T(String str, String str2) throws Throwable {
        com.ximalaya.ting.android.player.p.T(str, str2);
    }

    public static String fE(String str) {
        return com.ximalaya.ting.android.player.p.fE(str);
    }

    public static String fF(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf == -1) {
            return null;
        }
        return com.ximalaya.ting.android.player.n.jr(str) + str.substring(iLastIndexOf);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void C(File file) throws IOException {
        for (File file2 : file.listFiles()) {
            if (file2.isDirectory()) {
                C(file2);
            } else if (!file2.delete()) {
                throw new IOException();
            }
        }
        if (!file.delete()) {
            throw new IOException();
        }
    }
}
