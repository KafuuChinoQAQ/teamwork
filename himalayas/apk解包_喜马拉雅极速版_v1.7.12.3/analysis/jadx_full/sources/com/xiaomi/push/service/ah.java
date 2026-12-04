package com.xiaomi.push.service;

import android.util.Pair;
import com.xiaomi.push.hm;
import com.xiaomi.push.hn;
import com.xiaomi.push.hp;
import com.xiaomi.push.hr;
import com.xiaomi.push.id;
import com.xiaomi.push.ie;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ah {
    public static int a(ag agVar, hm hmVar) {
        String strA = a(hmVar);
        int i = 0;
        switch (hmVar) {
            case MISC_CONFIG:
                i = 1;
                break;
        }
        return agVar.f868a.getInt(strA, i);
    }

    private static String a(hm hmVar) {
        return "oc_version_" + hmVar.a();
    }

    private static List<Pair<Integer, Object>> a(List<hr> list, boolean z) {
        Pair pair;
        if (com.xiaomi.push.ad.a(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (hr hrVar : list) {
            int iA = hrVar.a();
            hn hnVarA = hn.a(hrVar.b());
            if (hnVarA != null) {
                if (z && hrVar.f517a) {
                    arrayList.add(new Pair(Integer.valueOf(iA), null));
                } else {
                    switch (hnVarA) {
                        case INT:
                            pair = new Pair(Integer.valueOf(iA), Integer.valueOf(hrVar.c()));
                            break;
                        case LONG:
                            pair = new Pair(Integer.valueOf(iA), Long.valueOf(hrVar.m378a()));
                            break;
                        case STRING:
                            pair = new Pair(Integer.valueOf(iA), hrVar.m379a());
                            break;
                        case BOOLEAN:
                            pair = new Pair(Integer.valueOf(iA), Boolean.valueOf(hrVar.g()));
                            break;
                        default:
                            pair = null;
                            break;
                    }
                    arrayList.add(pair);
                }
            }
        }
        return arrayList;
    }

    public static void a(ag agVar, hm hmVar, int i) {
        agVar.f868a.edit().putInt(a(hmVar), i).commit();
    }

    public static void a(ag agVar, id idVar) {
        agVar.b(a(idVar.a(), true));
        agVar.b();
    }

    public static void a(ag agVar, ie ieVar) {
        for (hp hpVar : ieVar.a()) {
            if (hpVar.a() > a(agVar, hpVar.m374a())) {
                a(agVar, hpVar.m374a(), hpVar.a());
                agVar.a(a(hpVar.f509a, false));
            }
        }
        agVar.b();
    }
}
