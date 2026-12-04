package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ao f4427a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f58a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<ab> f59a = new ArrayList();

    private ao(Context context) {
        this.f58a = context.getApplicationContext();
        if (this.f58a == null) {
            this.f58a = context;
        }
    }

    public static ao a(Context context) {
        if (f4427a == null) {
            synchronized (ao.class) {
                if (f4427a == null) {
                    f4427a = new ao(context);
                }
            }
        }
        return f4427a;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public int a(String str) {
        synchronized (this.f59a) {
            ab abVar = new ab();
            abVar.f54a = str;
            if (this.f59a.contains(abVar)) {
                for (ab abVar2 : this.f59a) {
                    if (abVar2.equals(abVar)) {
                        return abVar2.f4417a;
                    }
                }
            }
            return 0;
        }
    }

    public synchronized String a(bd bdVar) {
        return this.f58a.getSharedPreferences("mipush_extra", 0).getString(bdVar.name(), "");
    }

    public synchronized void a(bd bdVar, String str) {
        SharedPreferences sharedPreferences = this.f58a.getSharedPreferences("mipush_extra", 0);
        sharedPreferences.edit().putString(bdVar.name(), str).commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m32a(String str) {
        synchronized (this.f59a) {
            ab abVar = new ab();
            abVar.f4417a = 0;
            abVar.f54a = str;
            if (this.f59a.contains(abVar)) {
                this.f59a.remove(abVar);
            }
            this.f59a.add(abVar);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m33a(String str) {
        synchronized (this.f59a) {
            ab abVar = new ab();
            abVar.f54a = str;
            return this.f59a.contains(abVar);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void b(String str) {
        synchronized (this.f59a) {
            ab abVar = new ab();
            abVar.f54a = str;
            if (this.f59a.contains(abVar)) {
                for (ab abVar2 : this.f59a) {
                    if (abVar.equals(abVar2)) {
                        abVar = abVar2;
                        break;
                    }
                }
            }
            abVar.f4417a++;
            this.f59a.remove(abVar);
            this.f59a.add(abVar);
        }
    }

    public void c(String str) {
        synchronized (this.f59a) {
            ab abVar = new ab();
            abVar.f54a = str;
            if (this.f59a.contains(abVar)) {
                this.f59a.remove(abVar);
            }
        }
    }
}
