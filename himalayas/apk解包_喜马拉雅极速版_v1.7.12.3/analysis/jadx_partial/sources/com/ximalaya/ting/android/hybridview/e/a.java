package com.ximalaya.ting.android.hybridview.e;

import com.ximalaya.ting.android.hybridview.l;
import com.ximalaya.ting.android.hybridview.model.JsCmdArgs;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static final String ACTION = "action";
    public static final String KEY = "key";
    private static final String TAG = "a";
    public static final String VERSION = "apiVersion";
    public static final String cHI = "cmd";
    public static final String cHJ = "service";
    public static final String cHK = "version";
    public static final String cHL = "args";
    protected String cHM;
    private android.support.v4.f.a<String, d> cHN = new android.support.v4.f.a<>();
    private android.support.v4.f.a<String, Class<? extends d>> cHO = new android.support.v4.f.a<>();

    public String akh() {
        return this.cHM;
    }

    public void kP(String str) {
        this.cHM = str;
    }

    public void a(String str, d dVar) {
        this.cHN.put(str, dVar);
    }

    public void c(String str, Class<? extends d> cls) {
        this.cHO.put(str, cls);
        this.cHN.remove(str);
    }

    public void b(String str, d dVar) {
        a(str, dVar);
    }

    public void a(String str, d dVar, String str2) {
        b(str, dVar);
    }

    public void a(l lVar, String str, JSONObject jSONObject, String str2, d.a aVar) {
        d dVarKQ = kQ(str);
        if (dVarKQ != null) {
            dVarKQ.a(lVar, jSONObject, aVar, str2);
        }
    }

    public d kQ(String str) {
        d dVarNewInstance = null;
        try {
            d dVar = this.cHN.get(str);
            if (dVar == null) {
                try {
                    if (this.cHO.containsKey(str)) {
                        dVarNewInstance = this.cHO.get(str).newInstance();
                        this.cHN.put(str, dVarNewInstance);
                        return dVarNewInstance;
                    }
                } catch (Exception e) {
                    e = e;
                    dVarNewInstance = dVar;
                    e.printStackTrace();
                    return dVarNewInstance;
                }
            }
            return dVar;
        } catch (Exception e2) {
            e = e2;
        }
    }

    public void a(l lVar, JsCmdArgs jsCmdArgs, String str, d.a aVar) {
        if (jsCmdArgs != null) {
            a(lVar, jsCmdArgs.action, jsCmdArgs.actionArgs, str, aVar);
        } else if (aVar != null) {
            aVar.b(z.ajr());
        }
    }

    @Deprecated
    public z a(l lVar, JsCmdArgs jsCmdArgs, String str) {
        d dVarKQ;
        if (jsCmdArgs != null && (dVarKQ = kQ(jsCmdArgs.action)) != null) {
            return dVarKQ.b(lVar, jsCmdArgs, str);
        }
        return z.ajr();
    }
}
