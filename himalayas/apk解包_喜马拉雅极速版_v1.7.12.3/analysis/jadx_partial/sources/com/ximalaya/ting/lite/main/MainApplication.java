package com.ximalaya.ting.lite.main;

import android.content.Context;
import android.os.Handler;
import com.tencent.bugly.crashreport.CrashReport;
import com.ximalaya.ting.android.host.manager.bundleframework.a.a;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.f;
import com.ximalaya.ting.android.opensdk.util.c;
import com.ximalaya.ting.lite.main.b.d;
import com.ximalaya.ting.lite.main.b.e;

/* JADX INFO: loaded from: classes2.dex */
public class MainApplication implements a {
    private Context mContext;
    private Handler mHandler;

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.a.a
    public void exitApp() {
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.a.a
    public void attachBaseContext(Context context) {
        this.mContext = context;
        this.mHandler = com.ximalaya.ting.android.host.manager.p.a.Xs();
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.a.a
    public void onCreate() {
        try {
            f.UD().b("fragment_action", new com.ximalaya.ting.lite.main.b.f());
            f.UD().b("funtion_action", new d());
            f.UD().b("activity_action", new e());
        } catch (Exception e) {
            e.printStackTrace();
            CrashReport.postCatchedException(e);
        }
        if (c.isMainProcess(this.mContext)) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).a(new com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a() { // from class: com.ximalaya.ting.lite.main.MainApplication.1
                @Override // com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a
                public void onConnected() {
                    com.ximalaya.ting.android.opensdk.player.a.eS(MainApplication.this.mContext).setHttpConfig(com.ximalaya.ting.android.opensdk.httputil.e.cKo);
                }
            });
        }
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.a.a
    public void initApp() {
        com.ximalaya.ting.android.opensdk.player.e.f.apk().init(this.mContext);
        com.ximalaya.ting.android.opensdk.player.e.f.apk().a(new com.ximalaya.ting.android.host.manager.statistic.e());
        com.ximalaya.ting.android.opensdk.player.e.f.apk().apm();
    }
}
