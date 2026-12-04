package com.cmgame.x5fit;

import android.content.Context;
import com.tencent.smtt.sdk.TbsShareManager;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static int aPc;
    public static String aPd;

    public static void aH(Context context) {
        aPc = aJ(context);
        aPd = aI(context);
        com.cmcm.cmgame.utils.c.aPc = aPc;
        com.cmcm.cmgame.utils.c.aPd = aPd;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0045 A[Catch: Exception -> 0x0049, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x0049, blocks: (B:14:0x0031, B:25:0x0045), top: B:41:0x0003 }] */
    private static String aI(Context context) throws Throwable {
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                try {
                    File tbsShareFile = TbsShareManager.getTbsShareFile(context, "core_info");
                    if (tbsShareFile == null) {
                        return "";
                    }
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(tbsShareFile));
                    try {
                        Properties properties = new Properties();
                        properties.load(bufferedInputStream2);
                        String property = properties.getProperty("core_packagename", "");
                        if (property == null) {
                            bufferedInputStream2.close();
                            return "";
                        }
                        try {
                            bufferedInputStream2.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        return property;
                    } catch (Throwable th) {
                        bufferedInputStream = bufferedInputStream2;
                        th = th;
                        th.printStackTrace();
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        return "";
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                return "";
            } catch (Throwable th3) {
                th = th3;
            }
            th.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2 */
    private static int aJ(Context context) throws Throwable {
        Throwable th;
        Throwable th2;
        BufferedInputStream bufferedInputStream;
        try {
            try {
                File tbsShareFile = TbsShareManager.getTbsShareFile(context, "core_info");
                if (tbsShareFile == null) {
                    return 0;
                }
                bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    String property = properties.getProperty("core_version", "");
                    if ("".equals(property)) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        return 0;
                    }
                    int iMax = Math.max(Integer.parseInt(property), 0);
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    return iMax;
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                if (context != 0) {
                    try {
                        context.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            context = 0;
            if (context != 0) {
                context.close();
            }
            throw th;
        }
        th2.printStackTrace();
        if (bufferedInputStream == null) {
            return -2;
        }
        try {
            bufferedInputStream.close();
            return -2;
        } catch (Exception e4) {
            e4.printStackTrace();
            return -2;
        }
    }
}
