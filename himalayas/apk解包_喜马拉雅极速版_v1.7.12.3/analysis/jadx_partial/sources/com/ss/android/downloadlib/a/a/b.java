package com.ss.android.downloadlib.a.a;

import android.text.TextUtils;
import com.ss.android.downloadlib.a.k;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class b {
    b() {
    }

    CopyOnWriteArrayList<com.ss.android.downloadlib.a.c.a> A(String str, String str2) {
        CopyOnWriteArrayList<com.ss.android.downloadlib.a.c.a> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        try {
            String string = k.a().getSharedPreferences(str, 0).getString(str2, "");
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    com.ss.android.downloadlib.a.c.a aVarC = com.ss.android.downloadlib.a.c.a.C(jSONObject.optJSONObject(itKeys.next()));
                    if (aVarC != null) {
                        copyOnWriteArrayList.add(aVarC);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return copyOnWriteArrayList;
    }

    void a(String str, String str2, CopyOnWriteArrayList<com.ss.android.downloadlib.a.c.a> copyOnWriteArrayList) {
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (com.ss.android.downloadlib.a.c.a aVar : copyOnWriteArrayList) {
                if (aVar != null) {
                    jSONObject.put(String.valueOf(aVar.f3166b), aVar.b());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        k.a().getSharedPreferences(str, 0).edit().putString(str2, jSONObject.toString()).apply();
    }
}
