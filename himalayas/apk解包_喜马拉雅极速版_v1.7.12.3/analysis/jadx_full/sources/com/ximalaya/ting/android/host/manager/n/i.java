package com.ximalaya.ting.android.host.manager.n;

import java.io.IOException;
import java.util.Map;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.ae;

/* JADX INFO: loaded from: classes2.dex */
public class i implements okhttp3.b {
    private f cek;

    public i(f fVar) {
        this.cek = fVar;
    }

    @Override // okhttp3.b
    public aa a(ae aeVar, ac acVar) throws IOException {
        Map<String, String> mapA;
        aa.a aVarADx = acVar.aCa().aDx();
        try {
            if (this.cek != null && (mapA = this.cek.a(new d(acVar))) != null && !mapA.isEmpty()) {
                for (Map.Entry<String, String> entry : mapA.entrySet()) {
                    aVarADx.bz(entry.getKey(), entry.getValue());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return aVarADx.aDB();
    }
}
