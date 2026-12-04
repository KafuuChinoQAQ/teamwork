package com.sdk.mobile.a;

import android.content.Context;
import com.sdk.base.framework.b.a.c;
import com.sdk.base.framework.b.f;
import com.sdk.base.framework.b.k;
import com.sdk.base.framework.bean.DataInfo;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static <T> f a(Context context, String str, String str2, com.sdk.base.framework.c.a<T> aVar) {
        String str3;
        DataInfo dataInfo;
        com.sdk.mobile.b.a aVar2 = new com.sdk.mobile.b.a(context, aVar);
        if (c.a(str2).booleanValue()) {
            str3 = "/api/netm/v1.0/qhbt";
            dataInfo = new DataInfo();
            dataInfo.putData("accessCode", str);
        } else {
            str3 = "/api/netm/v1.0/qhbv";
            dataInfo = new DataInfo();
            dataInfo.putData("accessCode", str);
            dataInfo.putData("mobile", str2);
        }
        return aVar2.a(aVar2.f3034b, str3, dataInfo, aVar2.a(), 0, k.f3013b);
    }
}
