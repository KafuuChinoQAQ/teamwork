package com.sina.util.dnscache.a;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.sina.util.dnscache.c.d;
import com.sina.util.dnscache.c.e;
import com.sina.util.dnscache.c.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class a implements b {
    private static volatile a aVK;
    private Map<String, d> aVM;
    private long aVJ = 3600000;
    private ConcurrentHashMap<String, d> aVL = new ConcurrentHashMap<>();
    private List<String> aVN = new ArrayList();

    private a() {
        this.aVM = new HashMap();
        try {
            SharedPreferences sharedPreferences = com.sina.util.dnscache.a.Ag().getSharedPreferences();
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("dnscachevalue", "");
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                this.aVM = (Map) new Gson().fromJson(string, new com.google.gson.c.a<HashMap<String, d>>() { // from class: com.sina.util.dnscache.a.a.1
                }.getType());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static a Ar() {
        if (aVK == null) {
            synchronized (a.class) {
                if (aVK == null) {
                    aVK = new a();
                }
            }
        }
        return aVK;
    }

    public void F(long j) {
        this.aVJ = j;
    }

    @Override // com.sina.util.dnscache.a.b
    public synchronized d cs(String str) {
        d dVarCu = cu(str);
        if (!TextUtils.isEmpty(str) && this.aVN.size() > 0 && this.aVN.contains(str)) {
            return dVarCu;
        }
        if (d(dVarCu)) {
            return null;
        }
        return dVarCu;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.sina.util.dnscache.a.b
    public synchronized boolean ct(String str) {
        d dVar = this.aVL.get(str);
        if (dVar != null) {
            Iterator<g> it = dVar.aWN.iterator();
            while (it.hasNext()) {
                String str2 = it.next().ip;
                if (!TextUtils.isEmpty(str2) && com.sina.util.dnscache.a.Ag().Aj().ck(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    private synchronized d cu(String str) {
        d dVar;
        dVar = this.aVL.get(str);
        if (dVar != null) {
            if (b(dVar)) {
                dVar.aWO = true;
            }
        } else {
            dVar = this.aVM.get(str);
            if (dVar != null) {
                if (b(dVar)) {
                    dVar.aWO = true;
                    com.ximalaya.ting.android.xmutil.d.i("DnsCacheManager", "saveData expire :" + dVar);
                } else {
                    com.ximalaya.ting.android.xmutil.d.i("DnsCacheManager", "saveData not expire :" + dVar);
                }
            }
        }
        return dVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.sina.util.dnscache.a.b
    public synchronized d a(e eVar) {
        d dVar;
        dVar = new d();
        dVar.domain = eVar.domain;
        dVar.aWL = eVar.aWT;
        dVar.time = String.valueOf(System.currentTimeMillis());
        dVar.aWN = new ArrayList<>();
        com.ximalaya.ting.android.xmutil.d.i("DnsCacheManager", "get ip for domain " + dVar.domain);
        int iMin = Integer.MAX_VALUE;
        if (eVar.aWR.length > 1) {
            List listAsList = Arrays.asList(eVar.aWR);
            Collections.shuffle(listAsList);
            listAsList.toArray(eVar.aWR);
        }
        for (int i = 0; i < eVar.aWR.length; i++) {
            e.a aVar = eVar.aWR[i];
            if (aVar != null) {
                g gVar = new g();
                gVar.ip = aVar.ip;
                gVar.aWV = aVar.aWV;
                gVar.aWM = aVar.aWM;
                gVar.port = 80;
                gVar.aWL = dVar.aWL;
                com.ximalaya.ting.android.xmutil.d.i("DnsCacheManager", " ip  : " + gVar.ip);
                dVar.aWN.add(gVar);
                iMin = Math.min(iMin, Integer.valueOf(gVar.aWM).intValue());
                if (i == com.sina.util.dnscache.b.a.aVZ - 1) {
                    break;
                }
            }
        }
        dVar.aWM = String.valueOf(iMin);
        if (dVar.aWN != null && dVar.aWN.size() > 0) {
            a(dVar.domain, dVar);
        }
        return dVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.sina.util.dnscache.a.b
    public synchronized ArrayList<d> As() {
        ArrayList<d> arrayList;
        try {
            arrayList = new ArrayList<>();
            try {
                for (Map.Entry<String, d> entry : this.aVL.entrySet()) {
                    if (entry.getValue() != null) {
                        arrayList.add(entry.getValue());
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    @Override // com.sina.util.dnscache.a.b
    public synchronized void At() {
        this.aVL.clear();
    }

    private void a(String str, d dVar) {
        for (int i = 0; i < dVar.aWN.size(); i++) {
            try {
                if (dVar.aWN.get(i) == null) {
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (this.aVL.get(str) != null) {
            this.aVL.remove(str);
        }
        this.aVL.put(str, dVar);
        SharedPreferences sharedPreferences = com.sina.util.dnscache.a.Ag().getSharedPreferences();
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("dnscachevalue", new Gson().toJson(this.aVL)).apply();
        }
    }

    private boolean b(d dVar) {
        if (dVar == null) {
            return true;
        }
        return System.currentTimeMillis() - Long.parseLong(dVar.time) > this.aVJ;
    }

    @Override // com.sina.util.dnscache.a.b
    public synchronized void c(d dVar) {
        if (dVar != null) {
            try {
                if (!TextUtils.isEmpty(dVar.domain) && this.aVL.get(dVar.domain) != null) {
                    this.aVL.put(dVar.domain, dVar);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private boolean d(d dVar) {
        if (!com.sina.util.dnscache.b.a.aWa) {
            return false;
        }
        if (dVar == null || dVar.aWN == null || dVar.aWN.size() == 0) {
            return true;
        }
        ArrayList<g> arrayList = dVar.aWN;
        for (int i = 0; i < arrayList.size(); i++) {
            g gVar = arrayList.get(i);
            if (gVar != null && !"9999".equals(gVar.aWY)) {
                return false;
            }
        }
        return true;
    }

    public synchronized boolean cv(String str) {
        if (!TextUtils.isEmpty(str) && this.aVN.size() >= 1) {
            return this.aVN.contains(str);
        }
        return false;
    }
}
