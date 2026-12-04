package com.sina.util.dnscache;

import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private static final String TAG = "e";
    private ConcurrentHashMap<String, com.sina.util.dnscache.c.b> aVG = new ConcurrentHashMap<>();
    private Random aVH = new Random();

    public Map<String, com.sina.util.dnscache.c.b> Aq() {
        return this.aVG;
    }

    public void m(Map<String, com.sina.util.dnscache.c.b> map) {
        List<com.sina.util.dnscache.c.f> list;
        if (map == null) {
            return;
        }
        for (Map.Entry<String, com.sina.util.dnscache.c.b> entry : map.entrySet()) {
            String key = entry.getKey();
            com.sina.util.dnscache.c.b value = entry.getValue();
            if (entry != null && !TextUtils.isEmpty(key) && value != null && ((list = value.aWI) != null || list.size() != 0)) {
                if (c(key, list)) {
                    this.aVG.put(entry.getKey(), value);
                }
            }
        }
        e(TAG, "idc group " + this.aVG.toString());
    }

    private boolean c(String str, List<com.sina.util.dnscache.c.f> list) {
        Iterator<com.sina.util.dnscache.c.f> it = list.iterator();
        while (it.hasNext()) {
            if (!a(it.next())) {
                it.remove();
            }
        }
        if (list.size() == 0) {
            return false;
        }
        int iNextInt = this.aVH.nextInt(100);
        e(TAG, "sortIDCGroup for domain :" + str + " random num : " + iNextInt);
        ArrayList<com.sina.util.dnscache.c.f> arrayList = new ArrayList();
        int i = iNextInt;
        int i2 = 0;
        for (com.sina.util.dnscache.c.f fVar : list) {
            i2 += fVar.weight;
            if (i < i2) {
                arrayList.add(0, fVar);
                i = Integer.MAX_VALUE;
            } else {
                arrayList.add(fVar);
            }
        }
        for (com.sina.util.dnscache.c.f fVar2 : arrayList) {
            e(TAG, "sort idc weight  :" + fVar2.weight);
        }
        e(TAG, " ********* ");
        list.clear();
        list.addAll(arrayList);
        return true;
    }

    private boolean a(com.sina.util.dnscache.c.f fVar) {
        if (fVar == null) {
            return false;
        }
        return (TextUtils.isEmpty(fVar.domain) && TextUtils.isEmpty(fVar.aWW)) ? false : true;
    }

    public static void e(String str, String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return;
        }
        if (str2.length() <= 3072) {
            Log.e(str, str2);
            return;
        }
        while (str2.length() > 3072) {
            String strSubstring = str2.substring(0, 3072);
            str2 = str2.replace(strSubstring, "");
            Log.e(str, strSubstring);
        }
        Log.e(str, str2);
    }
}
