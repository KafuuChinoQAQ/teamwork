package com.huawei.hms.update.a;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class i implements com.huawei.hms.update.a.a.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Executor f2904b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.huawei.hms.update.a.a.a f2905a;

    public i(com.huawei.hms.update.a.a.a aVar) {
        com.huawei.hms.c.a.a(aVar, "update must not be null.");
        this.f2905a = aVar;
    }

    @Override // com.huawei.hms.update.a.a.a
    public Context a() {
        return this.f2905a.a();
    }

    @Override // com.huawei.hms.update.a.a.a
    public void b() {
        this.f2905a.b();
    }

    @Override // com.huawei.hms.update.a.a.a
    public void a(com.huawei.hms.update.a.a.b bVar) {
        f2904b.execute(new j(this, bVar));
    }

    @Override // com.huawei.hms.update.a.a.a
    public void a(com.huawei.hms.update.a.a.b bVar, com.huawei.hms.update.a.a.c cVar) {
        f2904b.execute(new k(this, bVar, cVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.huawei.hms.update.a.a.b c(com.huawei.hms.update.a.a.b bVar) {
        return new l(bVar);
    }
}
