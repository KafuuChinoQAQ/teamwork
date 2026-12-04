package com.cmcm.cmgame.f;

import android.accounts.NetworkErrorException;
import android.util.Log;
import com.cmcm.cmgame.utils.m;
import java.io.IOException;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.ad;
import okhttp3.x;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final d aON = new d();
    private static x aOM = yp();
    private static final int[] c = {5101001, 5001001, 5101005};

    static final class b extends a.b.b.d implements a.b.a.a<a.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f2572a;
        final /* synthetic */ aa aOQ;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z, aa aaVar, String str) {
            super(0);
            this.f2572a = z;
            this.aOQ = aaVar;
            this.c = str;
        }

        @Override // a.b.a.a
        public /* synthetic */ a.e invoke() {
            a();
            return a.e.dGz;
        }

        public final void a() {
            if (this.f2572a) {
                d dVar = d.aON;
                String string = this.aOQ.aBA().toString();
                a.b.b.c.h(string, "request.url().toString()");
                dVar.a(string, this.c);
            }
        }
    }

    private d() {
    }

    public final int[] yo() {
        return c;
    }

    private static final x yp() {
        x xVarADl = new x.a().aDl();
        a.b.b.c.h(xVarADl, "OkHttpClient.Builder().build()");
        return xVarADl;
    }

    public static /* synthetic */ e a(d dVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return dVar.bd(z);
    }

    public final e bd(boolean z) {
        if (z) {
            return new e(h.POST).bn(new i().b());
        }
        return new e(h.POST);
    }

    public final void a(aa aaVar, com.cmcm.cmgame.f.a.a aVar) {
        a.b.b.c.i(aaVar, "request");
        if (aVar != null) {
            aVar.a();
        }
        if (com.cmcm.cmgame.utils.b.isNetworkAvailable(m.a())) {
            aOM.g(aaVar).a(new a(aaVar, aVar, false));
            return;
        }
        if (aVar != null) {
            aVar.a(-101, new NetworkErrorException("No network."));
        }
        if (aVar != null) {
            aVar.b();
        }
    }

    public static final class a implements okhttp3.f {
        final /* synthetic */ aa aOO;
        final /* synthetic */ com.cmcm.cmgame.f.a.a aOP;
        final /* synthetic */ boolean c;

        a(aa aaVar, com.cmcm.cmgame.f.a.a aVar, boolean z) {
            this.aOO = aaVar;
            this.aOP = aVar;
            this.c = z;
        }

        @Override // okhttp3.f
        public void a(okhttp3.e eVar, ac acVar) {
            if (acVar == null || !acVar.isSuccessful()) {
                d.aON.a(this.aOP);
            } else {
                d.aON.a(this.aOO, acVar, this.aOP, this.c);
            }
            com.cmcm.cmgame.f.a.a aVar = this.aOP;
            if (aVar != null) {
                aVar.b();
            }
        }

        @Override // okhttp3.f
        public void a(okhttp3.e eVar, IOException iOException) {
            com.cmcm.cmgame.f.a.a aVar = this.aOP;
            if (aVar != null) {
                aVar.a(-100, iOException != null ? iOException : new RuntimeException("Response was failure and IOException was null."));
            }
            com.cmcm.cmgame.f.a.a aVar2 = this.aOP;
            if (aVar2 != null) {
                aVar2.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(aa aaVar, ac acVar, com.cmcm.cmgame.f.a.a aVar, boolean z) {
        String strString;
        ad adVarADE = acVar.aDE();
        if (adVarADE == null || (strString = adVarADE.string()) == null) {
            strString = "";
        }
        String str = strString;
        if (str.length() == 0) {
            if (aVar != null) {
                aVar.a(-104, new RuntimeException("Response's body was empty."));
            }
        } else if (aVar != null) {
            aVar.a(str, false, new b(z, aaVar, str), new c(aaVar), z);
        }
    }

    static final class c extends a.b.b.d implements a.b.a.a<String> {
        final /* synthetic */ aa aOO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(aa aaVar) {
            super(0);
            this.aOO = aaVar;
        }

        @Override // a.b.a.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            d dVar = d.aON;
            String string = this.aOO.aBA().toString();
            a.b.b.c.h(string, "request.url().toString()");
            return dVar.a(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.cmcm.cmgame.f.a.a aVar) {
        if (aVar != null) {
            aVar.a(-100, new RuntimeException("Response was failure."));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2) {
        Log.d("gamesdk_HappyHttp", "saveCache url: " + str + " + responseBody: " + str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(String str) {
        Log.d("gamesdk_HappyHttp", "readCache url: " + str);
        return "";
    }
}
