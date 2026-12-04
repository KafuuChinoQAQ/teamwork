package com.vivo.push.util;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f4359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4360b;
    private volatile SharedPreferences c;
    private HashMap<String, String> d = new HashMap<>();
    private HashMap<String, Long> e = new HashMap<>();
    private HashMap<String, Integer> f = new HashMap<>();
    private HashMap<String, Boolean> g = new HashMap<>();

    public final void a(Context context, String str) {
        if (!(context instanceof Application)) {
            throw new RuntimeException("you can't invoke this in other sContext but Application, in case memory leak");
        }
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("sharedFileName can't be null");
        }
        this.f4360b = str;
        this.c = context.getSharedPreferences(this.f4360b, 0);
        this.f4359a = context;
    }

    public final void a(String str, String str2) {
        this.d.put(str, str2);
        b();
        if (this.c != null) {
            SharedPreferences.Editor editorEdit = this.c.edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        }
    }

    public final void a(String str, int i) {
        this.f.put(str, Integer.valueOf(i));
        b();
        if (this.c != null) {
            SharedPreferences.Editor editorEdit = this.c.edit();
            editorEdit.putInt(str, i);
            editorEdit.apply();
        }
    }

    public final void a(String str, long j) {
        this.e.put(str, Long.valueOf(j));
        b();
        if (this.c != null) {
            SharedPreferences.Editor editorEdit = this.c.edit();
            editorEdit.putLong(str, j);
            editorEdit.apply();
        }
    }

    public final String a(String str) {
        String string = this.d.get(str);
        if (string != null) {
            return string;
        }
        b();
        if (this.c != null) {
            string = this.c.getString(str, null);
            if (!TextUtils.isEmpty(string) && !string.equals(null)) {
                this.d.put(str, string);
            }
        }
        return string;
    }

    public final int b(String str) {
        Integer numValueOf = this.f.get(str);
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        b();
        if (this.c != null) {
            numValueOf = Integer.valueOf(this.c.getInt(str, 0));
            if (!numValueOf.equals(0)) {
                this.f.put(str, numValueOf);
            }
        }
        return numValueOf.intValue();
    }

    public final long b(String str, long j) {
        Long lValueOf = this.e.get(str);
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        b();
        if (this.c != null) {
            lValueOf = Long.valueOf(this.c.getLong(str, j));
            if (!lValueOf.equals(Long.valueOf(j))) {
                this.e.put(str, lValueOf);
            }
        }
        return lValueOf.longValue();
    }

    public final void c(String str) {
        this.e.remove(str);
        this.f.remove(str);
        this.g.remove(str);
        this.d.remove(str);
        b();
        if (this.c != null) {
            SharedPreferences.Editor editorEdit = this.c.edit();
            if (this.c.contains(str)) {
                editorEdit.remove(str);
                editorEdit.apply();
            }
        }
    }

    public final void a() {
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.d.clear();
        b();
        if (this.c != null) {
            this.c.edit().clear().apply();
        }
    }

    private void b() {
        if (this.c == null) {
            Context context = this.f4359a;
            if (context == null) {
                throw new RuntimeException("SharedPreferences is not init", new Throwable());
            }
            this.c = context.getSharedPreferences(this.f4360b, 0);
        }
    }
}
