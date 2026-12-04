package com.ximalaya.ting.android.host.manager.bundleframework;

import android.content.Context;
import com.ximalaya.ting.android.framework.g.b;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.xmutil.d;

/* JADX INFO: loaded from: classes.dex */
public class HostApplication implements com.ximalaya.ting.android.host.manager.bundleframework.a.a {
    private boolean isMainProcess = false;

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.a.a
    public void attachBaseContext(Context context) {
        com.ximalaya.ting.android.host.manager.bundleframework.a.a aVarB;
        this.isMainProcess = b.isMainProcess(context);
        if (!com.ximalaya.ting.android.opensdk.a.b.cJz) {
            a.bZp.bZM = b(a.bZp);
            if (a.bZp.bZM != null) {
                a.bZp.bZM.attachBaseContext(context);
            }
            if (this.isMainProcess) {
                a.bZH.bZM = b(a.bZH);
                if (a.bZH.bZM != null) {
                    a.bZH.bZM.attachBaseContext(context);
                }
                com.ximalaya.ting.android.host.manager.bundleframework.a.a aVarB2 = b(a.bZw);
                if (aVarB2 != null) {
                    aVarB2.attachBaseContext(context);
                    a.bZw.bZM = aVarB2;
                }
            }
        } else if (this.isMainProcess && (aVarB = b(a.bZw)) != null) {
            aVarB.attachBaseContext(context);
            a.bZw.bZM = aVarB;
        }
        d.logToSd("MainApplication_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = HostApplication attachBaseContext finish");
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.a.a
    public void onCreate() {
        if (!com.ximalaya.ting.android.opensdk.a.b.cJz) {
            if (a.bZp.bZM != null) {
                a.bZp.bZM.onCreate();
            }
            if (a.bZy.bZM != null) {
                a.bZy.bZM.onCreate();
            }
            if (this.isMainProcess && !com.ximalaya.ting.android.opensdk.a.b.cJz && a.bZI != null) {
                for (com.ximalaya.ting.android.host.manager.bundleframework.model.a aVar : a.bZI) {
                    if (aVar != null && aVar.bZM != null && !a.bZp.bundleName.equals(aVar.bundleName) && !a.bZy.bundleName.equals(aVar.bundleName)) {
                        aVar.bZM.onCreate();
                    }
                }
            }
        } else if (this.isMainProcess && a.bZw.bZM != null) {
            a.bZw.bZM.onCreate();
        }
        d.logToSd("MainApplication_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = HostApplication onCreate finish");
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.a.a
    public void initApp() {
        if (this.isMainProcess && !com.ximalaya.ting.android.opensdk.a.b.cJz) {
            if (a.bZp.bZM != null) {
                a.bZp.bZM.initApp();
            }
            if (a.bZI != null) {
                for (com.ximalaya.ting.android.host.manager.bundleframework.model.a aVar : a.bZI) {
                    if (aVar != null && aVar.bZM != null && !a.bZp.bundleName.equals(aVar.bundleName)) {
                        aVar.bZM.initApp();
                    }
                }
            }
        } else if (this.isMainProcess && a.bZw.bZM != null) {
            a.bZw.bZM.initApp();
        }
        d.logToSd("MainApplication_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = HostApplication initApp finish");
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.a.a
    public void exitApp() {
        if (this.isMainProcess) {
            if (a.bZp.bZM != null) {
                a.bZp.bZM.exitApp();
            }
            if (a.bZI != null) {
                for (com.ximalaya.ting.android.host.manager.bundleframework.model.a aVar : a.bZI) {
                    if (aVar != null && aVar.bZM != null && !a.bZp.bundleName.equals(aVar.bundleName)) {
                        aVar.bZM.exitApp();
                    }
                }
            }
        }
    }

    private com.ximalaya.ting.android.host.manager.bundleframework.a.a b(com.ximalaya.ting.android.host.manager.bundleframework.model.a aVar) {
        if (com.ximalaya.ting.android.opensdk.a.b.cJz && aVar.bZP) {
            return null;
        }
        try {
            return (com.ximalaya.ting.android.host.manager.bundleframework.a.a) Class.forName(aVar.bZV).newInstance();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
