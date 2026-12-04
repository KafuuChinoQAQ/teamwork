package com.vivo.push.util;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class x implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashMap<String, Integer> f4382a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap<String, Long> f4383b = new HashMap<>();
    private static final HashMap<String, String> c = new HashMap<>();
    private static x d;
    private Context e;
    private c f;
    private boolean g;

    private x(Context context) {
        this.g = false;
        this.e = context;
        this.g = a(context);
        o.d("SystemCache", "init status is " + this.g + ";  curCache is " + this.f);
    }

    public static synchronized x b(Context context) {
        if (d == null) {
            d = new x(context.getApplicationContext());
        }
        return d;
    }

    public final void a() {
        w wVar = new w();
        if (wVar.a(this.e)) {
            wVar.a();
            o.d("SystemCache", "sp cache is cleared");
        }
    }

    @Override // com.vivo.push.util.c
    public final boolean a(Context context) {
        this.f = new u();
        boolean zA = this.f.a(context);
        if (!zA) {
            this.f = new t();
            zA = this.f.a(context);
        }
        if (!zA) {
            this.f = new w();
            zA = this.f.a(context);
        }
        if (!zA) {
            this.f = null;
        }
        return zA;
    }

    @Override // com.vivo.push.util.c
    public final String a(String str, String str2) {
        c cVar;
        String str3 = c.get(str);
        return (str3 != null || (cVar = this.f) == null) ? str3 : cVar.a(str, str2);
    }

    @Override // com.vivo.push.util.c
    public final void b(String str, String str2) {
        c cVar;
        c.put(str, str2);
        if (!this.g || (cVar = this.f) == null) {
            return;
        }
        cVar.b(str, str2);
    }
}
