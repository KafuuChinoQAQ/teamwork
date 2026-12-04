package com.ximalaya.ting.android.host.manager.ad;

import android.content.Context;
import com.tencent.bugly.crashreport.CrashReport;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.configurecenter.base.IConfigureCenter;
import com.ximalaya.ting.android.configurecenter.d;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.opensdk.model.configure.ConfigWrapItem;
import com.ximalaya.ting.android.xmlog.XmLogger;
import com.ximalaya.ting.android.xmlog.manager.XmLogConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static String ckF = "http://mermaid.ximalaya.com/collector/xl/v2";
    private static String ckG = "http://mermaid.ximalaya.com/collector/xls/v1";
    private static com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a ckH = new com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a() { // from class: com.ximalaya.ting.android.host.manager.ad.c.2
        @Override // com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a
        public void onConnected() {
            boolean bool = d.Hu().getBool("android", "xmlog", true);
            boolean bool2 = d.Hu().getBool("android", "xmlogsync", true);
            ConfigWrapItem configWrapItem = new ConfigWrapItem("android", "xmlog", String.valueOf(bool), ConfigWrapItem.TYPE_BOOL);
            ConfigWrapItem configWrapItem2 = new ConfigWrapItem("android", "xmlogsync", String.valueOf(bool2), ConfigWrapItem.TYPE_BOOL);
            com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).a(configWrapItem);
            com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).a(configWrapItem2);
            String string = d.Hu().getString("mermaid", "xlog:android:send", null);
            String string2 = d.Hu().getString("mermaid", "xlog:android:write", null);
            ConfigWrapItem configWrapItem3 = new ConfigWrapItem("mermaid", "xlog:android:send", string, ConfigWrapItem.TYPE_STRING);
            ConfigWrapItem configWrapItem4 = new ConfigWrapItem("mermaid", "xlog:android:write", string2, ConfigWrapItem.TYPE_STRING);
            com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).a(configWrapItem3);
            com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).a(configWrapItem4);
        }
    };

    public static void YK() {
        if (com.ximalaya.ting.android.host.util.b.c.environmentId != 1) {
            ckF = "http://test.9nali.com/mermaid/collector/xl/v2";
            ckG = "http://test.9nali.com/mermaid/collector/xls/v1";
        }
    }

    public static void init(Context context) {
        com.ximalaya.ting.android.xmlogmanager.uploadlog.c cVar;
        com.ximalaya.ting.android.xmlogmanager.uploadlog.c cVar2;
        a aVar = new a();
        boolean bool = d.Hu().getBool("android", "xmlog", true);
        boolean bool2 = d.Hu().getBool("android", "xmlogsync", true);
        try {
            cVar2 = new com.ximalaya.ting.android.xmlogmanager.uploadlog.c(context, ckF, aVar, true);
        } catch (Throwable th) {
            try {
                cVar = new com.ximalaya.ting.android.xmlogmanager.uploadlog.c(context, ckF, aVar, false);
            } catch (Throwable unused) {
                cVar = null;
            }
            CrashReport.postCatchedException(th);
            cVar2 = cVar;
        }
        XmLogger.init(context, new XmLogConfig.Builder().setSyncEnable(bool2).setWritFileEnable(bool).setEncryptEnable(true).setUploadHandler(cVar2).setUploadSyncLogHandler(new com.ximalaya.ting.android.xmlogmanager.uploadlog.d(context, ckG, aVar)).build());
        if ("true".equals(d.Hu().getString("mermaid", "xlog:android:send", null))) {
            XmLogger.setNotSend(true);
        } else {
            XmLogger.setNotSend(false);
        }
        String string = d.Hu().getString("mermaid", "xlog:android:write", null);
        if (string != null && !"__null__".equals(string)) {
            XmLogger.setCloseTypes(Arrays.asList(string.split(Constants.ACCEPT_TIME_SEPARATOR_SP)));
        }
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(context)) {
            d.Hu().registerConfigFetchCallback(new IConfigureCenter.ConfigFetchCallback() { // from class: com.ximalaya.ting.android.host.manager.ad.c.1
                @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter.ConfigFetchCallback
                public void onRequestError() {
                }

                @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter.ConfigFetchCallback
                public void onUpdateSuccess() {
                    c.YL();
                    c.YM();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void YL() {
        boolean bool = d.Hu().getBool("android", "xmlog", true);
        boolean bool2 = d.Hu().getBool("android", "xmlogsync", true);
        XmLogger.enableLog(bool);
        XmLogger.enableSyncLog(bool2);
        ConfigWrapItem configWrapItem = new ConfigWrapItem("android", "xmlog", String.valueOf(bool), ConfigWrapItem.TYPE_BOOL);
        ConfigWrapItem configWrapItem2 = new ConfigWrapItem("android", "xmlogsync", String.valueOf(bool2), ConfigWrapItem.TYPE_BOOL);
        if (com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).isConnected()) {
            com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).a(configWrapItem);
            com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).a(configWrapItem2);
        } else {
            com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).a(ckH);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void YM() {
        String string = d.Hu().getString("mermaid", "xlog:android:send", null);
        if ("true".equals(string)) {
            XmLogger.setNotSend(true);
        } else {
            XmLogger.setNotSend(false);
        }
        String string2 = d.Hu().getString("mermaid", "xlog:android:write", null);
        if (string2 != null && !"__null__".equals(string2)) {
            XmLogger.setCloseTypes(Arrays.asList(string2.split(Constants.ACCEPT_TIME_SEPARATOR_SP)));
        }
        ConfigWrapItem configWrapItem = new ConfigWrapItem("mermaid", "xlog:android:send", string, ConfigWrapItem.TYPE_STRING);
        ConfigWrapItem configWrapItem2 = new ConfigWrapItem("mermaid", "xlog:android:write", string2, ConfigWrapItem.TYPE_STRING);
        if (com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).isConnected()) {
            com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).a(configWrapItem);
            com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).a(configWrapItem2);
        } else {
            com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).a(ckH);
        }
    }
}
