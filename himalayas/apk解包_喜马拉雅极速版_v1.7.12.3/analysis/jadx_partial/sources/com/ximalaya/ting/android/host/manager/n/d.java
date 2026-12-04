package com.ximalaya.ting.android.host.manager.n;

import java.util.List;
import java.util.Map;
import okhttp3.aa;
import okhttp3.ac;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    public Map<String, List<String>> cdJ;
    public Map<String, List<String>> cdK;
    public int code;
    public String method;
    public String url;

    public d() {
        this.code = -1;
    }

    public d(aa aaVar) {
        this.code = -1;
        if (aaVar == null) {
            return;
        }
        this.url = aaVar.aBA().toString();
        this.method = aaVar.aDt();
        this.cdJ = aaVar.aDu().aCx();
    }

    public d(ac acVar) {
        this.code = -1;
        if (acVar == null || acVar.aCa() == null || acVar.aCa().aBA() == null || acVar.aCa().aDu() == null) {
            return;
        }
        this.url = acVar.aCa().aBA().toString();
        this.method = acVar.aCa().aDt();
        this.code = acVar.aDD();
        this.cdK = acVar.aDu().aCx();
        this.cdJ = acVar.aCa().aDu().aCx();
    }
}
