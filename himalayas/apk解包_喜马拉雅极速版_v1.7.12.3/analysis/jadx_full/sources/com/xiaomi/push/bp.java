package com.xiaomi.push;

import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class bp implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4533a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private WeakReference<Context> f179a;

    public bp(String str, WeakReference<Context> weakReference) {
        this.f4533a = str;
        this.f179a = weakReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        WeakReference<Context> weakReference = this.f179a;
        if (weakReference == null || (context = weakReference.get()) == null) {
            return;
        }
        if (cc.a(this.f4533a) <= bo.f177a) {
            com.xiaomi.channel.commonutils.logger.b.b("=====> do not need clean db");
            return;
        }
        bs bsVarA = bs.a(this.f4533a);
        br brVarA = br.a(this.f4533a);
        bsVarA.a(brVarA);
        brVarA.a(bq.a(context, this.f4533a, 1000));
        bw.a(context).a((bw.a) bsVarA);
    }
}
