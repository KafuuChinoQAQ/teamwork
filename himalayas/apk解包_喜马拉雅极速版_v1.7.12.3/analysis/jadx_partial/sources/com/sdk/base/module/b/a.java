package com.sdk.base.module.b;

import android.content.Context;
import com.sdk.base.framework.b.a.c;
import com.sdk.base.framework.d.e;
import com.sdk.base.framework.d.f;
import com.sdk.base.framework.d.g;
import com.sdk.base.module.manager.SDKManager;

/* JADX INFO: loaded from: classes.dex */
public class a<T> extends com.sdk.base.framework.e.a<T> {
    public a(Context context, com.sdk.base.framework.c.a<T> aVar, e eVar) {
        super(context, aVar, eVar);
        if (!f.d) {
            this.f3034b = g.f3032b.a();
            this.c = g.f3031a.a();
            return;
        }
        String testHost = SDKManager.getTestHost();
        String statisticalTestHost = SDKManager.getStatisticalTestHost();
        this.c = c.b(statisticalTestHost).booleanValue() ? statisticalTestHost : g.f3031a.a();
        if (c.b(testHost).booleanValue()) {
            this.f3034b = testHost;
        } else {
            this.f3034b = g.f3032b.a();
        }
    }
}
