package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.Cif;
import com.xiaomi.push.hj;
import com.xiaomi.push.hk;
import com.xiaomi.push.hq;
import com.xiaomi.push.iq;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class be {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static AtomicLong f918a = new AtomicLong(0);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static SimpleDateFormat f917a = new SimpleDateFormat("yyyy/MM/dd");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f4902a = f917a.format(Long.valueOf(System.currentTimeMillis()));

    public static synchronized String a() {
        String str;
        str = f917a.format(Long.valueOf(System.currentTimeMillis()));
        if (!TextUtils.equals(f4902a, str)) {
            f918a.set(0L);
            f4902a = str;
        }
        return str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + f918a.incrementAndGet();
    }

    public static ArrayList<Cif> a(List<hk> list, String str, String str2, int i) {
        String str3;
        if (list == null) {
            str3 = "requests can not be null in TinyDataHelper.transToThriftObj().";
        } else {
            if (list.size() != 0) {
                ArrayList<Cif> arrayList = new ArrayList<>();
                hj hjVar = new hj();
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    hk hkVar = list.get(i3);
                    if (hkVar != null) {
                        int length = iq.a(hkVar).length;
                        if (length > i) {
                            com.xiaomi.channel.commonutils.logger.b.d("TinyData is too big, ignore upload request item:" + hkVar.d());
                        } else {
                            if (i2 + length > i) {
                                Cif cif = new Cif("-1", false);
                                cif.d(str);
                                cif.b(str2);
                                cif.c(hq.UploadTinyData.f511a);
                                cif.a(com.xiaomi.push.y.a(iq.a(hjVar)));
                                arrayList.add(cif);
                                hjVar = new hj();
                                i2 = 0;
                            }
                            hjVar.a(hkVar);
                            i2 += length;
                        }
                    }
                }
                if (hjVar.a() != 0) {
                    Cif cif2 = new Cif("-1", false);
                    cif2.d(str);
                    cif2.b(str2);
                    cif2.c(hq.UploadTinyData.f511a);
                    cif2.a(com.xiaomi.push.y.a(iq.a(hjVar)));
                    arrayList.add(cif2);
                }
                return arrayList;
            }
            str3 = "requests.length is 0 in TinyDataHelper.transToThriftObj().";
        }
        com.xiaomi.channel.commonutils.logger.b.d(str3);
        return null;
    }

    public static void a(Context context, String str, String str2, long j, String str3) {
        hk hkVar = new hk();
        hkVar.d(str);
        hkVar.c(str2);
        hkVar.a(j);
        hkVar.b(str3);
        hkVar.a("push_sdk_channel");
        hkVar.g(context.getPackageName());
        hkVar.e(context.getPackageName());
        hkVar.a(true);
        hkVar.b(System.currentTimeMillis());
        hkVar.f(a());
        bf.a(context, hkVar);
    }

    public static boolean a(hk hkVar, boolean z) {
        String str;
        if (hkVar == null) {
            str = "item is null, verfiy ClientUploadDataItem failed.";
        } else if (!z && TextUtils.isEmpty(hkVar.f483a)) {
            str = "item.channel is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (TextUtils.isEmpty(hkVar.f490d)) {
            str = "item.category is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (TextUtils.isEmpty(hkVar.f489c)) {
            str = "item.name is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (!com.xiaomi.push.ay.m110a(hkVar.f490d)) {
            str = "item.category can only contain ascii char, verfiy ClientUploadDataItem failed.";
        } else if (!com.xiaomi.push.ay.m110a(hkVar.f489c)) {
            str = "item.name can only contain ascii char, verfiy ClientUploadDataItem failed.";
        } else {
            if (hkVar.f488b == null || hkVar.f488b.length() <= 10240) {
                return false;
            }
            str = "item.data is too large(" + hkVar.f488b.length() + "), max size for data is 10240 , verfiy ClientUploadDataItem failed.";
        }
        com.xiaomi.channel.commonutils.logger.b.m17a(str);
        return true;
    }

    public static boolean a(String str) {
        return !com.xiaomi.push.t.m593b() || Constants.HYBRID_PACKAGE_NAME.equals(str);
    }
}
