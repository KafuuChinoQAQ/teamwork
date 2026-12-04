package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile u f4466a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Object f97a = new Object();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f98a;

    private u(Context context) {
        this.f98a = context;
    }

    public static u a(Context context) {
        if (f4466a == null) {
            synchronized (u.class) {
                if (f4466a == null) {
                    f4466a = new u(context);
                }
            }
        }
        return f4466a;
    }

    private File a(String str) {
        File file = new File(this.f98a.getFilesDir() + "/crash");
        if (!file.exists()) {
            file.mkdirs();
            return null;
        }
        File[] fileArrListFiles = file.listFiles();
        for (int i = 0; i < fileArrListFiles.length; i++) {
            if (fileArrListFiles[i].isFile() && fileArrListFiles[i].getName().startsWith(str)) {
                return fileArrListFiles[i];
            }
        }
        return null;
    }

    public String a(File file) {
        if (file == null) {
            return "";
        }
        String[] strArrSplit = file.getName().split(Constants.COLON_SEPARATOR);
        return strArrSplit.length != 2 ? "" : strArrSplit[0];
    }

    public ArrayList<File> a() {
        ArrayList<File> arrayList = new ArrayList<>();
        File file = new File(this.f98a.getFilesDir() + "/crash");
        if (!file.exists()) {
            file.mkdirs();
            return arrayList;
        }
        File[] fileArrListFiles = file.listFiles();
        for (int i = 0; i < fileArrListFiles.length; i++) {
            String[] strArrSplit = fileArrListFiles[i].getName().split(Constants.COLON_SEPARATOR);
            if (strArrSplit.length >= 2 && Integer.parseInt(strArrSplit[1]) >= 1 && fileArrListFiles[i].isFile()) {
                arrayList.add(fileArrListFiles[i]);
            }
        }
        return arrayList;
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (f97a) {
            File fileA = a(str2);
            if (fileA != null) {
                String[] strArrSplit = fileA.getName().split(Constants.COLON_SEPARATOR);
                if (strArrSplit.length < 2) {
                    return;
                }
                fileA.renameTo(new File(this.f98a.getFilesDir() + "/crash/" + str2 + Constants.COLON_SEPARATOR + String.valueOf(Integer.parseInt(strArrSplit[1]) + 1)));
            } else {
                FileOutputStream fileOutputStream = null;
                try {
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(new File(this.f98a.getFilesDir() + "/crash/" + str2 + Constants.COLON_SEPARATOR + "1"));
                        try {
                            fileOutputStream2.write(str.getBytes());
                            fileOutputStream2.flush();
                            com.xiaomi.push.y.a(fileOutputStream2);
                        } catch (Exception e) {
                            e = e;
                            fileOutputStream = fileOutputStream2;
                            com.xiaomi.channel.commonutils.logger.b.a(e);
                            com.xiaomi.push.y.a(fileOutputStream);
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                            com.xiaomi.push.y.a(fileOutputStream);
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
    }
}
