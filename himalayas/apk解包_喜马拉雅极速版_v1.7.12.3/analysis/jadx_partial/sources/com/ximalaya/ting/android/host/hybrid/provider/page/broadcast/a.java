package com.ximalaya.ting.android.host.hybrid.provider.page.broadcast;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.support.v4.f.j;
import com.ximalaya.ting.android.hybridview.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static Map<p, List<j<String, BroadcastReceiver>>> bOW = new HashMap();

    public static boolean a(p pVar, BroadcastReceiver broadcastReceiver, String str) {
        List<j<String, BroadcastReceiver>> arrayList = bOW.get(pVar);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            bOW.put(pVar, arrayList);
        } else {
            Iterator<j<String, BroadcastReceiver>> it = arrayList.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().first)) {
                    return false;
                }
            }
        }
        android.support.v4.content.c.N(pVar.getActivityContext()).a(broadcastReceiver, new IntentFilter(str));
        arrayList.add(new j<>(str, broadcastReceiver));
        return true;
    }

    public static BroadcastReceiver c(p pVar, String str) {
        List<j<String, BroadcastReceiver>> list = bOW.get(pVar);
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (j<String, BroadcastReceiver> jVar : list) {
            if (str.equals(jVar.first)) {
                return jVar.second;
            }
        }
        return null;
    }

    public static void j(p pVar) {
        List<j<String, BroadcastReceiver>> list = bOW.get(pVar);
        if (list == null || list.isEmpty()) {
            return;
        }
        android.support.v4.content.c cVarN = android.support.v4.content.c.N(pVar.getActivityContext());
        for (j<String, BroadcastReceiver> jVar : list) {
            if (jVar.second != null) {
                cVarN.unregisterReceiver(jVar.second);
            }
        }
        list.clear();
    }

    public static void d(p pVar, String str) {
        Iterator<j<String, BroadcastReceiver>> it = bOW.get(pVar).iterator();
        while (it.hasNext()) {
            j<String, BroadcastReceiver> next = it.next();
            if (str.equals(next.first)) {
                if (next.second != null) {
                    android.support.v4.content.c.N(pVar.getActivityContext()).unregisterReceiver(next.second);
                }
                it.remove();
                return;
            }
        }
    }

    public static void k(p pVar) {
        j(pVar);
        bOW.remove(pVar);
    }
}
