package com.sina.util.dnscache.b.a;

import com.google.gson.Gson;
import com.sina.util.dnscache.c.e;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c implements com.sina.util.dnscache.b.d {
    public int FE;
    public String aWe;
    private String aWf = "";

    @Override // com.sina.util.dnscache.b.d
    public e cw(String str) {
        String str2;
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(com.sina.util.dnscache.b.a.aVS);
        e eVar = null;
        while (eVar == null && arrayList.size() > 0) {
            try {
                int iIndexOf = arrayList.indexOf(this.aWf);
                if (iIndexOf != -1) {
                    str2 = (String) arrayList.remove(iIndexOf);
                } else {
                    str2 = (String) arrayList.remove(0);
                }
                e eVar2 = (e) new Gson().fromJson(com.sina.util.dnscache.net.c.Aw().a(str2 + str, null, null), e.class);
                if (eVar2 != null) {
                    try {
                        if (eVar2.aWR != null) {
                            ArrayList arrayList2 = new ArrayList();
                            z = false;
                            for (int i = 0; i < eVar2.aWR.length; i++) {
                                if (eVar2.aWR[i] != null && com.sina.util.dnscache.net.a.Av().g(eVar2.aWR[i].ip, str, this.aWe)) {
                                    arrayList2.add(eVar2.aWR[i]);
                                    z = true;
                                }
                            }
                            eVar2.aWR = null;
                            if (arrayList2.size() > 0) {
                                eVar2.aWR = new e.a[arrayList2.size()];
                                arrayList2.toArray(eVar2.aWR);
                            }
                        } else {
                            z = false;
                        }
                        if (eVar2.aWS != null) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i2 = 0; i2 < eVar2.aWS.length; i2++) {
                                if (eVar2.aWS[i2] != null && com.sina.util.dnscache.net.a.Av().g(eVar2.aWS[i2].ip, str, this.aWe)) {
                                    arrayList3.add(eVar2.aWS[i2]);
                                    z = true;
                                }
                            }
                            eVar2.aWS = null;
                            if (arrayList3.size() > 0) {
                                eVar2.aWS = new e.a[arrayList3.size()];
                                arrayList3.toArray(eVar2.aWS);
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        eVar = eVar2;
                        e.printStackTrace();
                        this.aWf = "";
                    }
                } else {
                    z = false;
                }
                if (!z) {
                    return null;
                }
                this.aWf = str2;
                eVar = eVar2;
            } catch (Exception e2) {
                e = e2;
            }
        }
        return eVar;
    }

    @Override // com.sina.util.dnscache.b.d
    public boolean Au() {
        return com.sina.util.dnscache.b.a.aVP;
    }

    @Override // com.sina.util.dnscache.b.d
    public int getPriority() {
        return this.FE;
    }
}
