package com.ss.android.downloadlib.c;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.downloadlib.a.k;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static volatile a bdq;
    private final Map<Long, com.ss.android.downloadlib.a.c.c> c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SharedPreferences f3192b = k.a().getSharedPreferences("sp_download_finish_cache", 0);

    private a() {
        c();
    }

    public static a CR() {
        if (bdq == null) {
            synchronized (a.class) {
                if (bdq == null) {
                    bdq = new a();
                }
            }
        }
        return bdq;
    }

    private void c() {
        String string = this.f3192b.getString("key_download_finish", "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject != null) {
                    com.ss.android.downloadlib.a.c.c cVar = new com.ss.android.downloadlib.a.c.c();
                    cVar.a(jSONObject);
                    this.c.put(cVar.Ad(), cVar);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(Long l, String str) {
        com.ss.android.downloadlib.a.c.c cVar = this.c.get(l);
        if (cVar == null) {
            cVar = new com.ss.android.downloadlib.a.c.c(l, str);
        } else {
            cVar.a(str);
        }
        this.c.put(l, cVar);
        b();
    }

    public void b() {
        if (this.c == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<Map.Entry<Long, com.ss.android.downloadlib.a.c.c>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(it.next().getValue().a());
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        this.f3192b.edit().putString("key_download_finish", jSONArray.toString()).apply();
    }

    public boolean b(Long l, String str) {
        com.ss.android.downloadlib.a.c.c cVar = this.c.get(l);
        return cVar != null && TextUtils.equals(str, cVar.b());
    }

    public void c(Long l) {
        Map<Long, com.ss.android.downloadlib.a.c.c> map = this.c;
        if (map == null) {
            return;
        }
        map.remove(l);
    }
}
