package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.util.Pair;
import com.xiaomi.push.fx;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Map<String, byte[]> f944a = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ArrayList<Pair<String, byte[]>> f4940a = new ArrayList<>();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(Context context, int i, String str) {
        synchronized (f944a) {
            for (String str2 : f944a.keySet()) {
                a(context, str2, f944a.get(str2), i, str);
            }
            f944a.clear();
        }
    }

    public static void a(Context context, String str, byte[] bArr, int i, String str2) {
        Intent intent = new Intent("com.xiaomi.mipush.ERROR");
        intent.setPackage(str);
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mipush_error_code", i);
        intent.putExtra("mipush_error_msg", str2);
        context.sendBroadcast(intent, w.a(str));
    }

    public static void a(XMPushService xMPushService) {
        try {
            synchronized (f944a) {
                for (String str : f944a.keySet()) {
                    w.a(xMPushService, str, f944a.get(str));
                }
                f944a.clear();
            }
        } catch (fx e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            xMPushService.a(10, e);
        }
    }

    public static void a(String str, byte[] bArr) {
        synchronized (f944a) {
            f944a.put(str, bArr);
        }
    }

    public static void b(XMPushService xMPushService) {
        ArrayList<Pair<String, byte[]>> arrayList;
        try {
            synchronized (f4940a) {
                arrayList = f4940a;
                f4940a = new ArrayList<>();
            }
            for (Pair<String, byte[]> pair : arrayList) {
                w.a(xMPushService, (String) pair.first, (byte[]) pair.second);
            }
        } catch (fx e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            xMPushService.a(10, e);
        }
    }

    public static void b(String str, byte[] bArr) {
        synchronized (f4940a) {
            f4940a.add(new Pair<>(str, bArr));
            if (f4940a.size() > 50) {
                f4940a.remove(0);
            }
        }
    }
}
