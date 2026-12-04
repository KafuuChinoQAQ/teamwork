package com.ximalaya.ting.android.opensdk.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static final int bpf;
    private SharedPreferences coM;

    static {
        bpf = Build.VERSION.SDK_INT >= 24 ? 4 : 7;
    }

    public b(Context context, String str) {
        this.coM = context.getSharedPreferences(str, bpf);
    }

    public b(Context context, String str, int i) {
        this.coM = context.getSharedPreferences(str, i);
    }

    public void j(String str, long j) {
        b(this.coM.edit().putLong(str, j));
    }

    public void d(String str, float f) {
        b(this.coM.edit().putFloat(str, f));
    }

    public float getFloat(String str) {
        return this.coM.getFloat(str, -1.0f);
    }

    @SuppressLint({"NewApi"})
    public void b(SharedPreferences.Editor editor) {
        if (Build.VERSION.SDK_INT >= 9) {
            editor.apply();
        } else {
            editor.commit();
        }
    }

    public boolean apw() {
        SharedPreferences sharedPreferences = this.coM;
        if (sharedPreferences == null || sharedPreferences.edit() == null) {
            return false;
        }
        return this.coM.edit().commit();
    }

    public SharedPreferences apx() {
        return this.coM;
    }

    public long getLong(String str) {
        return this.coM.getLong(str, -1L);
    }

    public long getLong(String str, long j) {
        return this.coM.getLong(str, j);
    }

    public void av(String str, String str2) {
        b(this.coM.edit().putString(str, str2));
    }

    public String getString(String str) {
        return this.coM.getString(str, "");
    }

    public void m(String str, int i) {
        b(this.coM.edit().putInt(str, i));
    }

    public int getInt(String str, int i) {
        return this.coM.getInt(str, i);
    }

    public void o(String str, Map<String, String> map) {
        b(this.coM.edit().putString(str, new JSONObject(map).toString()));
    }

    public HashMap<String, String> lC(String str) {
        HashMap<String, String> map = new HashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(this.coM.getString(str, "{}"));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
            return map;
        } catch (Exception unused) {
            return map;
        }
    }

    public void j(String str, boolean z) {
        b(this.coM.edit().putBoolean(str, z));
    }

    public boolean getBoolean(String str) {
        return this.coM.getBoolean(str, false);
    }

    public boolean getBoolean(String str, boolean z) {
        return this.coM.getBoolean(str, z);
    }

    public void c(String str, ArrayList<String> arrayList) {
        b(this.coM.edit().putString(str, new Gson().toJson(arrayList)));
    }

    public ArrayList<String> lD(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArray = new JSONArray(this.coM.getString(str, "{}"));
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.optString(i));
            }
            return arrayList;
        } catch (Exception unused) {
            return arrayList;
        }
    }

    public void aQ(String str, String str2) {
        ArrayList<String> arrayListLD = lD(str);
        if (arrayListLD != null && !arrayListLD.contains(str2)) {
            arrayListLD.add(str2);
        }
        c(str, arrayListLD);
    }

    public void jW(String str) {
        b(this.coM.edit().remove(str));
    }

    public boolean contains(String str) {
        return this.coM.contains(str);
    }

    public void clear() {
        b(this.coM.edit().clear());
    }

    public Map<String, ?> getAll() {
        return this.coM.getAll();
    }
}
