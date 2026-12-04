package com.sdk.base.framework.g.h;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b extends com.sdk.base.framework.g.a {
    static {
        b.class.getName();
        boolean z = com.sdk.base.framework.d.f.f3030b;
    }

    public static c a(Context context, ArrayList<String> arrayList) {
        boolean z;
        c cVar = c.c;
        if (arrayList != null) {
            z = true;
        } else {
            arrayList = null;
            z = false;
        }
        return a.a(context, arrayList, z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0032  */
    public static String a(Context context, String str) {
        g gVar;
        int iB;
        g gVar2;
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            String strSubstring = null;
            if (com.sdk.base.framework.b.a.c.b(str).booleanValue()) {
                String strSubstring2 = str.substring(3);
                strSubstring = strSubstring2.substring(0, strSubstring2.length() - 10);
            }
            if (com.sdk.base.framework.b.a.c.a(strSubstring).booleanValue() || com.sdk.base.framework.b.a.c.a(strSubstring).booleanValue()) {
                iB = -1;
            } else {
                if ("01".equals(strSubstring) || "06".equals(strSubstring) || "09".equals(strSubstring)) {
                    gVar = g.f3060b;
                } else if ("00".equals(strSubstring) || "02".equals(strSubstring) || "04".equals(strSubstring) || "07".equals(strSubstring)) {
                    gVar = g.f3059a;
                } else if ("03".equals(strSubstring) || "05".equals(strSubstring) || "11".equals(strSubstring)) {
                    gVar = g.c;
                } else {
                    iB = -1;
                }
                iB = gVar.b();
            }
            if (iB == -1 && activeNetworkInfo != null) {
                String typeName = activeNetworkInfo.getTypeName();
                if (!"WIFI".equalsIgnoreCase(typeName) && "MOBILE".equalsIgnoreCase(typeName)) {
                    String extraInfo = activeNetworkInfo.getExtraInfo();
                    if ("cmnet".equals(extraInfo) || "cmwap".equals(extraInfo)) {
                        gVar2 = g.f3059a;
                    } else if ("3gwap".equals(extraInfo) || "uniwap".equals(extraInfo) || "3gnet".equals(extraInfo) || "uninet".equals(extraInfo)) {
                        gVar2 = g.f3060b;
                    } else if ("ctnet".equals(extraInfo) || "ctwap".equals(extraInfo)) {
                        gVar2 = g.c;
                    }
                    iB = gVar2.b();
                }
            }
            if (iB == g.f3060b.b()) {
                return g.f3060b.a();
            }
            if (iB == g.c.b()) {
                return g.c.a();
            }
            return iB == g.f3059a.b() ? g.f3059a.a() : "UNKOWN";
        } catch (Exception unused) {
            return "UNKOWN";
        }
    }
}
