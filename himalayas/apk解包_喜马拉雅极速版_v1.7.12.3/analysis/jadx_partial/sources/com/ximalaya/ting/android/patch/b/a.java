package com.ximalaya.ting.android.patch.b;

import android.content.Context;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.patch.b;
import com.ximalaya.ting.android.patch.j;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static void B(Map<String, String> map) {
        Context appContext;
        if (map == null || (appContext = j.apL().getAppContext()) == null) {
            return;
        }
        HashMap map2 = new HashMap(map);
        b bVarApM = j.apL().apM();
        if (bVarApM != null) {
            map2.putAll(bVarApM.TV());
        }
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, EncryptUtil.bH(appContext).e(appContext, map2));
    }

    public static String d(Map<String, String> map, boolean z) {
        Context appContext = j.apL().getAppContext();
        if (appContext == null) {
            return "";
        }
        if (z) {
            b bVarApM = j.apL().apM();
            HashMap map2 = new HashMap(map);
            if (bVarApM != null) {
                map2.putAll(bVarApM.TV());
            }
            String strF = EncryptUtil.bH(appContext).f(appContext, map2);
            map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, strF);
            return strF;
        }
        return EncryptUtil.bH(appContext).f(appContext, map);
    }
}
