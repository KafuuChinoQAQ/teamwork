package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class bk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile bk f4527a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f170a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bz f172a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ca f173a;
    private String e;
    private String f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final String f174a = "push_stat_sp";

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private final String f175b = "upload_time";

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private final String f176c = "delete_time";
    private final String d = "check_time";

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ai.a f171a = new bl(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ai.a f4528b = new bm(this);
    private ai.a c = new bn(this);

    private bk(Context context) {
        this.f170a = context;
    }

    public static bk a(Context context) {
        if (f4527a == null) {
            synchronized (bk.class) {
                if (f4527a == null) {
                    f4527a = new bk(context);
                }
            }
        }
        return f4527a;
    }

    private boolean a() {
        return com.xiaomi.push.service.ag.a(this.f170a).a(hl.StatDataSwitch.a(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        SharedPreferences.Editor editorEdit = this.f170a.getSharedPreferences("push_stat_sp", 0).edit();
        editorEdit.putLong(str, System.currentTimeMillis());
        r.a(editorEdit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c() {
        return this.f170a.getDatabasePath(bo.f178a).getAbsolutePath();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m137a() {
        return this.e;
    }

    public void a(bw.a aVar) {
        bw.a(this.f170a).a(aVar);
    }

    public void a(hk hkVar) {
        if (a() && com.xiaomi.push.service.be.a(hkVar.e())) {
            a(bt.a(this.f170a, c(), hkVar));
        }
    }

    public void a(String str) {
        if (a() && !TextUtils.isEmpty(str)) {
            a(cb.a(this.f170a, str));
        }
    }

    public void a(String str, String str2, Boolean bool) {
        if (this.f172a != null) {
            if (bool.booleanValue()) {
                this.f172a.a(this.f170a, str2, str);
            } else {
                this.f172a.b(this.f170a, str2, str);
            }
        }
    }

    public String b() {
        return this.f;
    }
}
