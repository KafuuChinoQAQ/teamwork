package com.vivo.push.c;

import com.vivo.push.util.VivoPushException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class ab extends aa {
    ab(com.vivo.push.y yVar) {
        super(yVar);
    }

    @Override // com.vivo.push.v
    protected final void a(com.vivo.push.y yVar) {
        com.vivo.push.b.t tVar = (com.vivo.push.b.t) yVar;
        ArrayList<String> arrayListD = tVar.d();
        List<String> listE = tVar.e();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int iH = tVar.h();
        String strG = tVar.g();
        if (arrayListD != null) {
            for (String str : arrayListD) {
                if (str.startsWith("ali/")) {
                    arrayList2.add(str.replace("ali/", ""));
                } else if (str.startsWith("tag/")) {
                    arrayList.add(str.replace("tag/", ""));
                }
            }
        }
        if (listE != null) {
            for (String str2 : listE) {
                if (str2.startsWith("ali/")) {
                    arrayList4.add(str2.replace("ali/", ""));
                } else if (str2.startsWith("tag/")) {
                    arrayList3.add(str2.replace("tag/", ""));
                }
            }
        }
        if (arrayList.size() > 0 || arrayList3.size() > 0) {
            if (arrayList.size() > 0) {
                com.vivo.push.p.a().a(arrayList);
            }
            com.vivo.push.p.a().a(tVar.g(), arrayList3.size() > 0 ? VivoPushException.REASON_CODE_ACCESS : iH);
            com.vivo.push.w.b(new ac(this, iH, arrayList, arrayList3, strG));
        }
        if (arrayList2.size() > 0 || arrayList4.size() > 0) {
            if (arrayList2.size() > 0) {
                com.vivo.push.p.a().b((String) arrayList2.get(0));
            }
            com.vivo.push.p.a().a(tVar.g(), iH);
            com.vivo.push.w.b(new ad(this, iH, arrayList2, arrayList4, strG));
        }
    }
}
