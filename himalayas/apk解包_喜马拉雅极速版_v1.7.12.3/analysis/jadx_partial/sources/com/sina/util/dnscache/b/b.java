package com.sina.util.dnscache.b;

import com.sina.util.dnscache.c.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b implements c {
    ArrayList<d> aWb = new ArrayList<>();
    private ArrayList<String> aWc = new ArrayList<>();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.sina.util.dnscache.b.c
    public synchronized e t(String str, String str2) {
        int length;
        int i;
        com.sina.util.dnscache.c.b bVar;
        this.aWb.clear();
        Map<String, com.sina.util.dnscache.c.b> mapAq = com.sina.util.dnscache.a.Ag().Ai().Aq();
        if (mapAq != null && mapAq.containsKey(str2) && (bVar = mapAq.get(str2)) != null) {
            for (Map.Entry<String, Integer> entry : bVar.aWJ.entrySet()) {
                if ("114".equals(entry.getKey())) {
                    com.sina.util.dnscache.b.a.d dVar = new com.sina.util.dnscache.b.a.d();
                    dVar.FE = entry.getValue().intValue();
                    dVar.aWe = entry.getKey();
                    this.aWb.add(dVar);
                } else if ("linkeye".equals(entry.getKey())) {
                    com.sina.util.dnscache.b.a.c cVar = new com.sina.util.dnscache.b.a.c();
                    cVar.FE = entry.getValue().intValue();
                    cVar.aWe = entry.getKey();
                    this.aWb.add(cVar);
                } else if ("local".equals(entry.getKey())) {
                    com.sina.util.dnscache.b.a.b bVar2 = new com.sina.util.dnscache.b.a.b();
                    bVar2.FE = entry.getValue().intValue();
                    bVar2.aWe = entry.getKey();
                    this.aWb.add(bVar2);
                } else if ("dnspod".equals(entry.getKey())) {
                    com.sina.util.dnscache.b.a.a aVar = new com.sina.util.dnscache.b.a.a();
                    aVar.FE = entry.getValue().intValue();
                    aVar.aWe = entry.getKey();
                    this.aWb.add(aVar);
                }
            }
        }
        if (this.aWb.size() == 0) {
            return null;
        }
        Collections.sort(this.aWb, new Comparator<d>() { // from class: com.sina.util.dnscache.b.b.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(d dVar2, d dVar3) {
                if (dVar2 == null || dVar3 == null) {
                    return 0;
                }
                return dVar3.getPriority() - dVar2.getPriority();
            }
        });
        for (int i2 = 0; i2 < this.aWb.size(); i2++) {
            d dVar2 = this.aWb.get(i2);
            if (dVar2 != null && dVar2.Au()) {
                e eVarCw = dVar2.cw(str);
                com.ximalaya.ting.android.xmutil.d.i("TAGTAGTAG", "访问" + dVar2.getClass().getSimpleName() + "接口结束,\n返回的结果是：" + eVarCw);
                if (eVarCw != null) {
                    if (eVarCw.aWR == null || eVarCw.aWR.length <= 0) {
                        length = 0;
                        i = 0;
                    } else {
                        length = eVarCw.aWR.length;
                        i = length;
                    }
                    if (eVarCw.aWS != null && eVarCw.aWS.length > 0) {
                        length += eVarCw.aWS.length;
                    }
                    e.a[] aVarArr = new e.a[length];
                    if (eVarCw.aWR != null && eVarCw.aWR.length > 0) {
                        for (int i3 = 0; i3 < eVarCw.aWR.length; i3++) {
                            aVarArr[i3] = eVarCw.aWR[i3];
                        }
                    }
                    if (eVarCw.aWS != null && eVarCw.aWS.length > 0) {
                        for (int i4 = 0; i4 < eVarCw.aWS.length; i4++) {
                            aVarArr[i + i4] = eVarCw.aWS[i4];
                        }
                    }
                    eVarCw.aWR = aVarArr;
                    eVarCw.aWT = com.sina.util.dnscache.net.networktype.b.Ax().Ay();
                    if (eVarCw.aWT.startsWith("\"") && eVarCw.aWT.endsWith("\"")) {
                        eVarCw.aWT = eVarCw.aWT.substring(1, eVarCw.aWT.length() - 1);
                    }
                    if (eVarCw.aWQ.startsWith("\"") && eVarCw.aWQ.endsWith("\"")) {
                        eVarCw.aWQ = eVarCw.aWQ.substring(1, eVarCw.aWQ.length() - 1);
                    }
                    eVarCw.aWQ.equals(eVarCw.aWT);
                    return eVarCw;
                }
            }
        }
        return null;
    }
}
