package com.cm.base.infoc.d;

import android.text.TextUtils;
import com.cm.base.infoc.e.h;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2514a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2515b = 0;

    public static a be(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("\r\n");
        a aVar = new a();
        if (strArrSplit != null && strArrSplit.length >= 3) {
            if (!strArrSplit[0].contains("[common]") || !strArrSplit[1].startsWith("result=")) {
                return null;
            }
            try {
                aVar.f2515b = Integer.parseInt(strArrSplit[1].substring(7).trim());
            } catch (NumberFormatException e) {
                h.a(e);
            }
            if (!strArrSplit[2].startsWith("time=")) {
                return null;
            }
            try {
                aVar.f2514a = Long.parseLong(strArrSplit[2].substring(5).trim());
            } catch (NumberFormatException e2) {
                h.a(e2);
            }
        }
        return aVar;
    }
}
