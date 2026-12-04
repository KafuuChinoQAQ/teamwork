package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

/* JADX INFO: loaded from: classes.dex */
public class TbsVideoUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static bl f3652a;

    private static void a(Context context) {
        synchronized (TbsVideoUtils.class) {
            if (f3652a == null) {
                s.a(true).a(context, false, false);
                bn bnVarA = s.a(true).a();
                DexLoader dexLoaderB = bnVarA != null ? bnVarA.b() : null;
                if (dexLoaderB != null) {
                    f3652a = new bl(dexLoaderB);
                }
            }
        }
    }

    public static void deleteVideoCache(Context context, String str) {
        a(context);
        bl blVar = f3652a;
        if (blVar != null) {
            blVar.a(context, str);
        }
    }

    public static String getCurWDPDecodeType(Context context) {
        a(context);
        bl blVar = f3652a;
        return blVar != null ? blVar.a(context) : "";
    }
}
