package com.ximalaya.ting.httpclient;

import android.content.Context;
import java.util.concurrent.TimeUnit;
import okhttp3.x;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private static e dco;
    public final x cJN;
    public final Context context;
    final x dcp;
    public final int dcq;
    public final int dcr;

    public e(a aVar) {
        this.context = aVar.context;
        if (aVar.cJN == null) {
            this.cJN = atv();
        } else {
            this.cJN = aVar.cJN;
        }
        this.dcp = this.cJN.aDk().b(15L, TimeUnit.SECONDS).c(60L, TimeUnit.SECONDS).d(60L, TimeUnit.SECONDS).aDl();
        this.dcq = aVar.dcq;
        this.dcr = aVar.dcr;
    }

    public static synchronized e fQ(Context context) {
        if (dco == null) {
            dco = new a(context.getApplicationContext()).atw();
        }
        return dco;
    }

    private static x atv() {
        x xVarADl = new x.a().b(15L, TimeUnit.SECONDS).c(20L, TimeUnit.SECONDS).d(20L, TimeUnit.SECONDS).aDl();
        xVarADl.aDg().oq(64);
        xVarADl.aDg().or(5);
        return xVarADl;
    }

    public static final class a {
        private x cJN;
        private Context context;
        private int dcq = 10485760;
        private int dcr = 104857600;

        public a(Context context) {
            this.context = context;
        }

        public a b(x xVar) {
            this.cJN = xVar;
            return this;
        }

        public e atw() {
            return new e(this);
        }
    }
}
