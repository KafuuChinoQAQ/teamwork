package com.ximalaya.ting.android.host.hybridviewmodule;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.hybrid.c;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.d;
import com.ximalaya.ting.android.host.util.b.e;
import com.ximalaya.ting.android.hybridview.ac;
import com.ximalaya.ting.android.hybridview.f;
import com.ximalaya.ting.android.hybridview.i;

/* JADX INFO: loaded from: classes2.dex */
public class HybridViewApplication implements com.ximalaya.ting.android.host.manager.bundleframework.a.a, i {
    private Context context;
    private static final Object object = new Object();
    private static com.ximalaya.ting.android.host.f.a bSZ = null;

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.a.a
    public void attachBaseContext(Context context) {
        this.context = context;
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.a.a
    public void onCreate() {
        try {
            d.Uy().a("fragment_action", new b());
            d.Uy().a("funtion_action", new a());
        } catch (Exception unused) {
        }
        f.f(MainApplication.getInstance().realApplication);
        cL(this.context);
        com.ximalaya.ting.android.hybridview.b.a((Application) this.context.getApplicationContext(), com.ximalaya.ting.android.host.hybrid.provider.a.class);
        com.ximalaya.ting.android.hybridview.b.a(com.ximalaya.ting.android.host.hybrid.d.cH(this.context));
        com.ximalaya.ting.android.hybridview.b.a(this);
        com.ximalaya.ting.android.hybridview.b.a(new c());
    }

    private static com.ximalaya.ting.android.host.f.a cL(Context context) {
        if (bSZ == null) {
            synchronized (object) {
                if (bSZ == null) {
                    bSZ = new com.ximalaya.ting.android.host.f.a(context.getApplicationContext(), e.aad().aaw() + "api/v1/realtime");
                }
            }
        }
        return bSZ;
    }

    public static com.ximalaya.ting.android.host.f.a QL() {
        return bSZ;
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.a.a
    public void initApp() {
        if (!com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            f.setDebug(false);
        } else {
            f.setDebug(true);
            f.a(new f.a() { // from class: com.ximalaya.ting.android.host.hybridviewmodule.HybridViewApplication.1
                @Override // com.ximalaya.ting.android.hybridview.f.a
                public boolean QN() {
                    return com.ximalaya.ting.android.host.util.b.c.environmentId == 1;
                }
            });
        }
        String str = "";
        try {
            str = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("\\.");
            try {
                if (strArrSplit.length >= 3) {
                    str = strArrSplit[0] + "." + strArrSplit[1] + "." + strArrSplit[2];
                }
            } catch (Exception unused) {
            }
            str = "/" + str;
        }
        f.setUserAgent("iting(main)" + str + (f.aiW() ? "/android_1" : "/android_4"));
        com.ximalaya.ting.android.hybridview.b.a((ac) null);
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.a.a
    public void exitApp() {
        com.ximalaya.ting.android.hybridview.b.aiS();
        com.ximalaya.ting.android.host.hybrid.providerSdk.c.Qp().dI(false);
    }

    @Override // com.ximalaya.ting.android.hybridview.i
    public boolean QM() {
        return com.ximalaya.ting.android.host.manager.a.c.SI();
    }
}
