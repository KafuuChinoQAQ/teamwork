package com.ximalaya.ting.android.opensdk.httputil;

import android.text.TextUtils;
import java.io.IOException;
import okhttp3.ac;
import okhttp3.u;

/* JADX INFO: loaded from: classes2.dex */
public class l implements u {
    @Override // okhttp3.u
    public ac a(u.a aVar) throws IOException {
        ac acVarH = aVar.h(aVar.aCa());
        if (acVarH.aDD() != 200 || TextUtils.isEmpty(acVarH.ov("XmSonicRemoteCode"))) {
            return acVarH;
        }
        ac.a aVarADF = acVarH.aDF();
        aVarADF.ov(Integer.parseInt(acVarH.ov("XmSonicRemoteCode")));
        aVarADF.oA("XmSonicRemoteCode");
        return aVarADF.aDL();
    }
}
