package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.hk;
import com.xiaomi.push.iq;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f4903a = new Object();

    public static void a(Context context, hk hkVar) {
        if (be.a(hkVar.e())) {
            com.xiaomi.channel.commonutils.logger.b.m17a("TinyData TinyDataStorage.cacheTinyData cache data to file begin item:" + hkVar.d() + "  ts:" + System.currentTimeMillis());
            com.xiaomi.push.ai.a(context).a(new bg(context, hkVar));
        }
    }

    public static byte[] a(Context context) {
        String strA = com.xiaomi.push.p.a(context).a("mipush", "td_key", "");
        if (TextUtils.isEmpty(strA)) {
            strA = com.xiaomi.push.ay.a(20);
            com.xiaomi.push.p.a(context).m514a("mipush", "td_key", strA);
        }
        return a(strA);
    }

    private static byte[] a(String str) {
        byte[] bArrCopyOf = Arrays.copyOf(com.xiaomi.push.av.a(str), 16);
        bArrCopyOf[0] = 68;
        bArrCopyOf[15] = 84;
        return bArrCopyOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.Closeable] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void c(Context context, hk hkVar) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        String str;
        String str2;
        ?? A = a(context);
        try {
            try {
                byte[] bArrB = com.xiaomi.push.h.b(A, iq.a(hkVar));
                if (bArrB == null || bArrB.length < 1) {
                    str2 = "TinyData write to cache file failed case encryption fail item:" + hkVar.d() + "  ts:" + System.currentTimeMillis();
                } else {
                    if (bArrB.length <= 10240) {
                        BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(new FileOutputStream(new File(context.getFilesDir(), "tiny_data.data"), true));
                        try {
                            bufferedOutputStream3.write(com.xiaomi.push.ac.a(bArrB.length));
                            bufferedOutputStream3.write(bArrB);
                            bufferedOutputStream3.flush();
                            com.xiaomi.channel.commonutils.logger.b.m17a("TinyData write to cache file success item:" + hkVar.d() + "  ts:" + System.currentTimeMillis());
                            com.xiaomi.push.y.a((Closeable) null);
                            com.xiaomi.push.y.a(bufferedOutputStream3);
                            return;
                        } catch (IOException e) {
                            bufferedOutputStream2 = bufferedOutputStream3;
                            e = e;
                            str = "TinyData write to cache file failed cause io exception item:" + hkVar.d();
                            A = bufferedOutputStream2;
                            com.xiaomi.channel.commonutils.logger.b.a(str, e);
                            com.xiaomi.push.y.a((Closeable) null);
                            com.xiaomi.push.y.a((Closeable) A);
                            return;
                        } catch (Exception e2) {
                            bufferedOutputStream = bufferedOutputStream3;
                            e = e2;
                            str = "TinyData write to cache file  failed item:" + hkVar.d();
                            A = bufferedOutputStream;
                            com.xiaomi.channel.commonutils.logger.b.a(str, e);
                            com.xiaomi.push.y.a((Closeable) null);
                            com.xiaomi.push.y.a((Closeable) A);
                            return;
                        } catch (Throwable th) {
                            A = bufferedOutputStream3;
                            th = th;
                            com.xiaomi.push.y.a((Closeable) null);
                            com.xiaomi.push.y.a((Closeable) A);
                            throw th;
                        }
                    }
                    str2 = "TinyData write to cache file failed case too much data content item:" + hkVar.d() + "  ts:" + System.currentTimeMillis();
                }
                com.xiaomi.channel.commonutils.logger.b.m17a(str2);
                com.xiaomi.push.y.a((Closeable) null);
                com.xiaomi.push.y.a((Closeable) null);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e = e3;
            bufferedOutputStream2 = null;
        } catch (Exception e4) {
            e = e4;
            bufferedOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            A = 0;
        }
    }
}
