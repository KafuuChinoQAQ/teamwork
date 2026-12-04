package com.xiaomi.push;

import com.xiaomi.push.dd.c;
import java.io.File;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
class de extends dd.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f4582a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ dd f250a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    File f251a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f252a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Date f253a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ boolean f254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f4583b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    final /* synthetic */ Date f255b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    de(dd ddVar, int i, Date date, Date date2, String str, String str2, boolean z) {
        super();
        this.f250a = ddVar;
        this.f4582a = i;
        this.f253a = date;
        this.f255b = date2;
        this.f252a = str;
        this.f4583b = str2;
        this.f254a = z;
    }

    @Override // com.xiaomi.push.dd.b, com.xiaomi.push.al.b
    public void b() {
        if (aa.d()) {
            try {
                File file = new File(this.f250a.f243a.getExternalFilesDir(null) + "/.logcache");
                file.mkdirs();
                if (file.isDirectory()) {
                    dc dcVar = new dc();
                    dcVar.a(this.f4582a);
                    this.f251a = dcVar.a(this.f250a.f243a, this.f253a, this.f255b, file);
                }
            } catch (NullPointerException unused) {
            }
        }
    }

    @Override // com.xiaomi.push.al.b
    /* JADX INFO: renamed from: c */
    public void mo192c() {
        File file = this.f251a;
        if (file != null && file.exists()) {
            this.f250a.f244a.add(this.f250a.new c(this.f252a, this.f4583b, this.f251a, this.f254a));
        }
        this.f250a.a(0L);
    }
}
