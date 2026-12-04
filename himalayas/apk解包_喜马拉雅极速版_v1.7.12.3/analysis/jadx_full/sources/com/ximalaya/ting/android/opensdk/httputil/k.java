package com.ximalaya.ting.android.opensdk.httputil;

import android.text.TextUtils;
import java.io.IOException;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.u;

/* JADX INFO: loaded from: classes2.dex */
public class k implements u {
    @Override // okhttp3.u
    public ac a(u.a aVar) throws IOException {
        aa aaVarACa = aVar.aCa();
        String strACE = aaVarACa.aBA().aCE();
        if (!com.sina.util.dnscache.g.cn(strACE)) {
            String strOv = aaVarACa.ov("Host");
            if (!TextUtils.isEmpty(strOv) && !strACE.equalsIgnoreCase(strOv)) {
                aa.a aVarADx = aaVarACa.aDx();
                aVarADx.bz("Host", strACE);
                aaVarACa = aVarADx.aDB();
            }
        }
        boolean z = false;
        if (!TextUtils.isEmpty(aaVarACa.ov("WEB_VIEW_DNS_PROXY")) && "yes".equals(aaVarACa.ov("WEB_VIEW_DNS_PROXY"))) {
            z = true;
            aa.a aVarADx2 = aaVarACa.aDx();
            aVarADx2.oy("WEB_VIEW_DNS_PROXY");
            aaVarACa = aVarADx2.aDB();
        }
        ac acVarH = aVar.h(aaVarACa);
        if (acVarH.aDD() == 200 || !z) {
            return acVarH;
        }
        if (acVarH.aDD() != 300 && acVarH.aDD() != 301 && acVarH.aDD() != 302 && acVarH.aDD() != 303) {
            return acVarH;
        }
        ac.a aVarADF = acVarH.aDF();
        aVarADF.bD("XmSonicRemoteCode", String.valueOf(acVarH.aDD()));
        aVarADF.ov(200);
        return aVarADF.aDL();
    }
}
