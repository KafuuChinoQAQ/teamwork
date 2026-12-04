package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ek {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ek f4634a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f336a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f337a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private eo f338a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f339a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private HashMap<em, en> f340a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4635b;

    private ek(Context context) {
        this.f337a = context;
        this.f340a.put(em.SERVICE_ACTION, new eq());
        this.f340a.put(em.SERVICE_COMPONENT, new er());
        this.f340a.put(em.ACTIVITY, new ei());
        this.f340a.put(em.PROVIDER, new ep());
    }

    public static ek a(Context context) {
        if (f4634a == null) {
            synchronized (ek.class) {
                if (f4634a == null) {
                    f4634a = new ek(context);
                }
            }
        }
        return f4634a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(em emVar, Context context, ej ejVar) {
        this.f340a.get(emVar).a(context, ejVar);
    }

    public int a() {
        return this.f336a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public eo m279a() {
        return this.f338a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m280a() {
        return this.f339a;
    }

    public void a(int i) {
        this.f336a = i;
    }

    public void a(Context context, String str, int i, String str2, String str3) {
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            a(i);
            ai.a(this.f337a).a(new el(this, str, context, str2, str3));
        } else {
            eg.a(context, "" + str, 1008, "A receive a incorrect message");
        }
    }

    public void a(em emVar, Context context, Intent intent, String str) {
        if (emVar != null) {
            this.f340a.get(emVar).a(context, intent, str);
        } else {
            eg.a(context, "null", 1008, "A receive a incorrect message with empty type");
        }
    }

    public void a(eo eoVar) {
        this.f338a = eoVar;
    }

    public void a(String str) {
        this.f339a = str;
    }

    public void a(String str, String str2, int i, eo eoVar) {
        a(str);
        b(str2);
        a(i);
        a(eoVar);
    }

    public String b() {
        return this.f4635b;
    }

    public void b(String str) {
        this.f4635b = str;
    }
}
