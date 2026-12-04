package com.cm.base.infoc.e;

import android.content.Context;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static boolean a(Context context, String str, String str2, byte[] bArr) {
        boolean z;
        if (context == null || bArr == null) {
            return false;
        }
        File file = new File(context.getFilesDir(), "infoc_sdk");
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(file, str);
        if (!file2.exists()) {
            file2.mkdir();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file2, str2 + '_' + UUID.randomUUID().toString() + '_' + System.currentTimeMillis() + "_0.ich"));
            FileLock fileLockTryLock = fileOutputStream.getChannel().tryLock();
            if (fileLockTryLock != null) {
                fileOutputStream.write(bArr);
                fileLockTryLock.release();
                z = true;
            } else {
                z = false;
            }
            fileOutputStream.close();
            return z;
        } catch (IOException e) {
            h.a(e);
            return false;
        }
    }

    public static byte[] a(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        int iAvailable = fileInputStream.available();
        if (iAvailable > 1024) {
            iAvailable = WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (iAvailable <= 0) {
            fileInputStream.close();
            return null;
        }
        byte[] bArr = new byte[iAvailable];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                fileInputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public static File a(Context context, String str) {
        return new File(context.getFilesDir() + File.separator + "infoc_sdk" + File.separator + str);
    }

    public static void b(File file) {
        try {
            String name = file.getName();
            Matcher matcher = Pattern.compile(".*_(\\d+).ich").matcher(name);
            String strReplaceAll = name.replaceAll("_(\\d+).ich", "_" + ((matcher.matches() ? Integer.parseInt(matcher.group(1)) : 0) + 1) + ".ich");
            if (file.renameTo(new File(file.getParent() + File.separator + strReplaceAll))) {
                h.a("重命名：" + name + "  --> " + strReplaceAll);
            }
        } catch (Exception e) {
            h.a(e);
        }
    }

    public static boolean a(File file, int i, int i2) {
        long j;
        int i3;
        try {
            Matcher matcher = Pattern.compile(".*_(\\d+)_(\\d+).ich").matcher(file.getName());
            if (matcher.matches()) {
                j = Long.parseLong(matcher.group(1));
                try {
                    i3 = Integer.parseInt(matcher.group(2));
                    try {
                        matcher.reset(String.valueOf(i3 + 1));
                    } catch (Exception e) {
                        e = e;
                        try {
                            h.a(e);
                        } catch (Exception e2) {
                            e = e2;
                            h.a(e);
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    i3 = 0;
                }
            } else {
                j = 0;
                i3 = 0;
            }
        } catch (Exception e4) {
            e = e4;
            j = 0;
            i3 = 0;
        }
        if (j > 0) {
            double dCurrentTimeMillis = (System.currentTimeMillis() - j) / 86400000;
            Double.isNaN(dCurrentTimeMillis);
            if (((long) (dCurrentTimeMillis + 0.5d)) < i && i3 < i2) {
                return false;
            }
        }
        return true;
    }
}
