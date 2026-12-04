package com.huawei.hms.support.api.push.a.a.a;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected SharedPreferences f2872a;

    public boolean a(String str) {
        SharedPreferences sharedPreferences = this.f2872a;
        return sharedPreferences != null && sharedPreferences.getBoolean(str, false);
    }

    public String b(String str) {
        SharedPreferences sharedPreferences = this.f2872a;
        return sharedPreferences != null ? sharedPreferences.getString(str, "") : "";
    }

    public c(Context context, String str) {
        if (context == null) {
            throw new NullPointerException("context is null!");
        }
        this.f2872a = context.getSharedPreferences(str, 4);
    }

    public boolean a(String str, Object obj) {
        SharedPreferences.Editor editorEdit = this.f2872a.edit();
        if (obj instanceof String) {
            editorEdit.putString(str, String.valueOf(obj));
        } else if (obj instanceof Integer) {
            editorEdit.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Short) {
            editorEdit.putInt(str, ((Short) obj).shortValue());
        } else if (obj instanceof Byte) {
            editorEdit.putInt(str, ((Byte) obj).byteValue());
        } else if (obj instanceof Long) {
            editorEdit.putLong(str, ((Long) obj).longValue());
        } else if (obj instanceof Float) {
            editorEdit.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof Double) {
            editorEdit.putFloat(str, (float) ((Double) obj).doubleValue());
        } else if (obj instanceof Boolean) {
            editorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
        }
        return editorEdit.commit();
    }

    public boolean a(String str, String str2) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = this.f2872a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return false;
        }
        return editorEdit.putString(str, str2).commit();
    }

    public void a(String str, boolean z) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = this.f2872a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putBoolean(str, z).commit();
    }

    public boolean c(String str) {
        SharedPreferences sharedPreferences = this.f2872a;
        return sharedPreferences != null && sharedPreferences.contains(str);
    }

    public boolean d(String str) {
        SharedPreferences sharedPreferences = this.f2872a;
        if (sharedPreferences == null || !sharedPreferences.contains(str)) {
            return false;
        }
        SharedPreferences.Editor editorRemove = this.f2872a.edit().remove(str);
        editorRemove.commit();
        return editorRemove.commit();
    }

    public Map<String, ?> a() {
        SharedPreferences sharedPreferences = this.f2872a;
        if (sharedPreferences != null) {
            return sharedPreferences.getAll();
        }
        return new HashMap();
    }
}
