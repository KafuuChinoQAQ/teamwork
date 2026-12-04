package com.xiaomi.push;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ea extends dx {
    public ea(Context context, int i) {
        super(context, i);
    }

    private double a(double d) {
        int i = 1;
        while (true) {
            double d2 = i;
            if (d2 >= d) {
                return d2;
            }
            i <<= 1;
        }
    }

    private long a(File file) {
        StatFs statFs = new StatFs(file.getPath());
        return ((long) statFs.getBlockSize()) * ((long) statFs.getBlockCount());
    }

    private String b() throws Throwable {
        BufferedReader bufferedReader;
        String[] strArrSplit;
        String str = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        if (new File("/proc/meminfo").exists()) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
                    try {
                        String line = bufferedReader.readLine();
                        if (!TextUtils.isEmpty(line) && (strArrSplit = line.split("\\s+")) != null && strArrSplit.length >= 2) {
                            double dDoubleValue = (Double.valueOf(strArrSplit[1]).doubleValue() / 1024.0d) / 1024.0d;
                            if (dDoubleValue > 0.5d) {
                                dDoubleValue = Math.ceil(dDoubleValue);
                            }
                            str = dDoubleValue + "";
                        }
                        bufferedReader.close();
                    } catch (Exception unused) {
                        bufferedReader2 = bufferedReader;
                        str = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                        if (bufferedReader2 != null) {
                            bufferedReader2.close();
                        }
                        return str + "GB";
                    } catch (Throwable th) {
                        th = th;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused3) {
                }
            } catch (Exception unused4) {
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        }
        return str + "GB";
    }

    private String c() {
        double dA = a(Environment.getDataDirectory());
        Double.isNaN(dA);
        return a(((dA / 1024.0d) / 1024.0d) / 1024.0d) + "GB";
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public int mo127a() {
        return 23;
    }

    @Override // com.xiaomi.push.dx
    public hi a() {
        return hi.Storage;
    }

    @Override // com.xiaomi.push.dx
    /* JADX INFO: renamed from: a */
    public String mo198a() {
        return "ram:" + b() + Constants.ACCEPT_TIME_SEPARATOR_SP + "rom:" + c();
    }
}
