package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ag f4864a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected SharedPreferences f868a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private HashSet<a> f869a = new HashSet<>();

    public static abstract class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4865a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f870a;

        public a(int i, String str) {
            this.f4865a = i;
            this.f870a = str;
        }

        protected abstract void a();

        public boolean equals(Object obj) {
            return (obj instanceof a) && this.f4865a == ((a) obj).f4865a;
        }

        public int hashCode() {
            return this.f4865a;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a();
        }
    }

    private ag(Context context) {
        this.f868a = context.getSharedPreferences("mipush_oc", 0);
    }

    public static ag a(Context context) {
        if (f4864a == null) {
            synchronized (ag.class) {
                if (f4864a == null) {
                    f4864a = new ag(context);
                }
            }
        }
        return f4864a;
    }

    private String a(int i) {
        return "normal_oc_" + i;
    }

    private void a(SharedPreferences.Editor editor, Pair<Integer, Object> pair, String str) {
        if (pair.second instanceof Integer) {
            editor.putInt(str, ((Integer) pair.second).intValue());
            return;
        }
        if (pair.second instanceof Long) {
            editor.putLong(str, ((Long) pair.second).longValue());
        } else if (pair.second instanceof String) {
            editor.putString(str, (String) pair.second);
        } else if (pair.second instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) pair.second).booleanValue());
        }
    }

    private String b(int i) {
        return "custom_oc_" + i;
    }

    public int a(int i, int i2) {
        String strB = b(i);
        if (this.f868a.contains(strB)) {
            return this.f868a.getInt(strB, 0);
        }
        String strA = a(i);
        return this.f868a.contains(strA) ? this.f868a.getInt(strA, 0) : i2;
    }

    public synchronized void a() {
        this.f869a.clear();
    }

    public synchronized void a(a aVar) {
        if (!this.f869a.contains(aVar)) {
            this.f869a.add(aVar);
        }
    }

    public void a(List<Pair<Integer, Object>> list) {
        if (com.xiaomi.push.ad.a(list)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f868a.edit();
        for (Pair<Integer, Object> pair : list) {
            if (pair.first != null && pair.second != null) {
                a(editorEdit, pair, a(((Integer) pair.first).intValue()));
            }
        }
        editorEdit.commit();
    }

    public boolean a(int i, boolean z) {
        String strB = b(i);
        if (this.f868a.contains(strB)) {
            return this.f868a.getBoolean(strB, false);
        }
        String strA = a(i);
        return this.f868a.contains(strA) ? this.f868a.getBoolean(strA, false) : z;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    void b() {
        com.xiaomi.channel.commonutils.logger.b.c("OC_Callback : receive new oc data");
        HashSet<a> hashSet = new HashSet();
        synchronized (this) {
            hashSet.addAll(this.f869a);
        }
        for (a aVar : hashSet) {
            if (aVar != null) {
                aVar.run();
            }
        }
        hashSet.clear();
    }

    public void b(List<Pair<Integer, Object>> list) {
        if (com.xiaomi.push.ad.a(list)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f868a.edit();
        for (Pair<Integer, Object> pair : list) {
            if (pair.first != null) {
                String strB = b(((Integer) pair.first).intValue());
                if (pair.second == null) {
                    editorEdit.remove(strB);
                } else {
                    a(editorEdit, pair, strB);
                }
            }
        }
        editorEdit.commit();
    }
}
