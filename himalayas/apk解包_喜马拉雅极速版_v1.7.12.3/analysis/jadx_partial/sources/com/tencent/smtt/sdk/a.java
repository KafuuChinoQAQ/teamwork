package com.tencent.smtt.sdk;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f3677a = 600;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f3678b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int a() throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        IOException e;
        int i = f3678b;
        if (i > 0) {
            return i;
        }
        ?? r0 = "/proc/meminfo";
        int i2 = 0;
        try {
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            int iIndexOf = line.indexOf("MemTotal:");
                            if (-1 != iIndexOf) {
                                String strTrim = line.substring(iIndexOf + 9).trim();
                                if (strTrim != null && strTrim.length() != 0 && strTrim.contains("k")) {
                                    i2 = Integer.parseInt(strTrim.substring(0, strTrim.indexOf("k")).trim()) / WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
                                    break;
                                }
                                break;
                                break;
                                break;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            e.printStackTrace();
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            f3678b = i2;
                            return f3678b;
                        } catch (Throwable th2) {
                            th = th2;
                            th.printStackTrace();
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            f3678b = i2;
                            return f3678b;
                        }
                    }
                    bufferedReader.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            } catch (IOException e4) {
                e = e4;
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                r0 = 0;
                if (r0 != 0) {
                    try {
                        r0.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
            f3678b = i2;
            return f3678b;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
