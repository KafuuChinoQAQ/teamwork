package com.ximalaya.ting.android.opensdk.httputil;

import android.text.TextUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.u;

/* JADX INFO: loaded from: classes2.dex */
public class i implements d.a {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ximalaya.ting.android.opensdk.httputil.d.a
    public ac a(u.a aVar, aa aaVar, List<com.sina.util.dnscache.d> list) throws IOException {
        String str;
        String string;
        ac acVarH;
        String strOv = aaVar.ov("retryType");
        if (TextUtils.isEmpty(strOv)) {
            return null;
        }
        aa aaVarADB = aaVar.aDx().oy("retryType").aDB();
        int i = 0;
        ArrayList arrayList = new ArrayList();
        String strCo = "";
        String str2 = "play request fail";
        for (com.sina.util.dnscache.d dVar : list) {
            int i2 = i + 1;
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                aa.a aVarADx = aaVarADB.aDx();
                aVarADx.ox(dVar.url);
                aVarADx.bz("Host", dVar.aVE);
                try {
                    acVarH = aVar.h(aVarADx.aDB());
                    if (!com.sina.util.dnscache.g.cn(com.sina.util.dnscache.g.cl(dVar.url))) {
                        strCo = com.sina.util.dnscache.g.co(dVar.url);
                    }
                    str = strCo;
                    string = str2;
                } catch (Throwable th) {
                    th = th;
                    com.ximalaya.ting.android.opensdk.model.xdcs.d dVarA = j.a(dVar.url, "fail", i2 + "", dVar.aVE, aaVarADB.ov("user-agent"), jCurrentTimeMillis + "", th.toString(), strCo);
                    arrayList.add(dVarA);
                    str = strCo;
                    string = dVarA.toString();
                    acVarH = null;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (acVarH != null) {
                if ("downloadDataForPlay".equals(strOv) && acVarH.aDD() == 206) {
                    return acVarH;
                }
                if ("commonRequestForPlay".equals(strOv) && acVarH.isSuccessful()) {
                    return acVarH;
                }
            }
            i = i2;
            str2 = string;
            strCo = str;
        }
        j.ay(arrayList);
        throw new IOException(str2);
    }
}
