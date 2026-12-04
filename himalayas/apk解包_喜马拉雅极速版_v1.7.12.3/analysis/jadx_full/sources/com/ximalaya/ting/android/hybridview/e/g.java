package com.ximalaya.ting.android.hybridview.e;

import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.model.JsCmdArgs;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private static g cHY;
    private android.support.v4.f.a<String, a> cHZ = new android.support.v4.f.a<>();
    private android.support.v4.f.a<String, Class<? extends a>> cIa = new android.support.v4.f.a<>();
    private h cIb;

    private g() {
    }

    public static g akk() {
        return cHY;
    }

    public a kR(String str) {
        a aVarNewInstance = null;
        try {
            a aVar = this.cHZ.get(str);
            if (aVar == null) {
                try {
                    if (this.cIa.containsKey(str)) {
                        aVarNewInstance = this.cIa.get(str).newInstance();
                        aVarNewInstance.kP(str);
                        c(str, aVarNewInstance);
                        return aVarNewInstance;
                    }
                } catch (Exception e) {
                    e = e;
                    aVarNewInstance = aVar;
                    e.printStackTrace();
                    return aVarNewInstance;
                }
            }
            return aVar;
        } catch (Exception e2) {
            e = e2;
        }
    }

    public a a(JsCmdArgs jsCmdArgs) {
        if (jsCmdArgs == null || TextUtils.isEmpty(jsCmdArgs.service)) {
            return null;
        }
        String str = jsCmdArgs.service;
        try {
            a aVar = this.cHZ.get(str);
            if (aVar != null || !this.cIa.containsKey(str)) {
                return aVar;
            }
            a aVarNewInstance = this.cIa.get(str).newInstance();
            aVarNewInstance.kP(str);
            c(str, aVarNewInstance);
            return aVarNewInstance;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void b(String str, String str2, d dVar) {
        if (str == null || str2 == null || dVar == null) {
            return;
        }
        a aVarKR = kR(str);
        if (aVarKR == null) {
            aVarKR = new a();
            c(str, aVarKR);
        }
        aVarKR.a(str2, dVar);
    }

    public void d(String str, Class<? extends a> cls) {
        this.cIa.put(str, cls);
        this.cHZ.remove(str);
    }

    public void c(String str, a aVar) {
        b bVarA;
        if (aVar != null) {
            h hVar = this.cIb;
            if (hVar != null && (bVarA = hVar.a(str, aVar)) != null) {
                aVar = bVarA;
            }
            this.cHZ.put(str, aVar);
        }
    }

    public void c(HashMap<String, a> map) {
        if (map != null) {
            for (String str : map.keySet()) {
                if (str != null && map.get(str) != null) {
                    c(str, map.get(str));
                }
            }
        }
    }

    public static void a(h hVar) {
        if (cHY == null) {
            cHY = new g();
        }
        cHY.cIb = hVar;
    }

    public static void init() {
        if (cHY == null) {
            cHY = new g();
        }
    }
}
