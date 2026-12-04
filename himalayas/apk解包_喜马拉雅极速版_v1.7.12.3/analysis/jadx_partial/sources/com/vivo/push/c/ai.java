package com.vivo.push.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.tencent.bugly.CrashModule;
import com.tencent.smtt.sdk.TbsListener;
import com.vivo.push.cache.ClientConfigManagerImpl;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class ai extends com.vivo.push.v {
    ai(com.vivo.push.y yVar) {
        super(yVar);
    }

    @Override // com.vivo.push.v
    protected final void a(com.vivo.push.y yVar) {
        if (this.f4386a == null) {
            com.vivo.push.util.o.d("SendCommandTask", "SendCommandTask " + yVar + " ; mContext is Null");
            return;
        }
        if (yVar == null) {
            com.vivo.push.util.o.d("SendCommandTask", "SendCommandTask pushCommand is Null");
            return;
        }
        com.vivo.push.model.b bVarA = com.vivo.push.util.r.a(this.f4386a);
        int iB = yVar.b();
        if (iB != 0) {
            if (iB != 2009) {
                if (iB == 2011) {
                    com.vivo.push.util.o.a(ClientConfigManagerImpl.getInstance(this.f4386a).isDebug(((com.vivo.push.b.x) yVar).d()));
                } else {
                    switch (iB) {
                        case 2002:
                        case 2003:
                        case 2004:
                        case 2005:
                            if (bVarA == null || bVarA.c()) {
                                com.vivo.push.p.a().a(((com.vivo.push.b.c) yVar).h(), 1005);
                            } else {
                                com.vivo.push.b.c cVar = (com.vivo.push.b.c) yVar;
                                int iA = com.vivo.push.util.q.a(cVar);
                                if (iA != 0) {
                                    com.vivo.push.p.a().a(cVar.h(), iA);
                                    return;
                                }
                            }
                            break;
                    }
                }
            } else {
                com.vivo.push.util.o.a(ClientConfigManagerImpl.getInstance(this.f4386a).isDebug());
                if (com.vivo.push.util.o.a()) {
                    com.vivo.push.p.a().k();
                    com.vivo.push.util.a aVar = new com.vivo.push.util.a();
                    aVar.a(this.f4386a, "com.vivo.push_preferences.hybridapptoken_v1");
                    aVar.a();
                    com.vivo.push.util.a aVar2 = new com.vivo.push.util.a();
                    aVar2.a(this.f4386a, "com.vivo.push_preferences.appconfig_v1");
                    aVar2.a();
                    if (!com.vivo.push.p.a().e()) {
                        ClientConfigManagerImpl.getInstance(this.f4386a).clearPush();
                    }
                }
            }
        } else if (com.vivo.push.p.a().e()) {
            Context context = this.f4386a;
            Intent intent = new Intent();
            intent.setPackage(context.getPackageName());
            intent.setClassName(context.getPackageName(), "com.vivo.push.sdk.service.CommandService");
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
                com.vivo.push.util.o.d("ModuleUtil", "disableDeprecatedService is null");
            } else {
                PackageManager packageManager = context.getPackageManager();
                ComponentName componentName = new ComponentName(context, listQueryIntentServices.get(0).serviceInfo.name);
                if (packageManager.getComponentEnabledSetting(componentName) != 2) {
                    packageManager.setComponentEnabledSetting(componentName, 2, 1);
                }
            }
            Context context2 = this.f4386a;
            Intent intent2 = new Intent();
            intent2.setPackage(context2.getPackageName());
            intent2.setClassName(context2.getPackageName(), "com.vivo.push.sdk.service.LinkProxyActivity");
            List<ResolveInfo> listQueryIntentActivities = context2.getPackageManager().queryIntentActivities(intent2, TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 0) {
                com.vivo.push.util.o.d("ModuleUtil", "disableDeprecatedActivity is null");
            } else {
                PackageManager packageManager2 = context2.getPackageManager();
                ComponentName componentName2 = new ComponentName(context2, listQueryIntentActivities.get(0).activityInfo.name);
                if (packageManager2.getComponentEnabledSetting(componentName2) != 2) {
                    packageManager2.setComponentEnabledSetting(componentName2, 2, 1);
                }
            }
        }
        if (bVarA == null) {
            com.vivo.push.util.o.d("SendCommandTask", "SendCommandTask " + yVar + " ; pushPkgInfo is Null");
            return;
        }
        String strA = bVarA.a();
        if (bVarA.c()) {
            com.vivo.push.p.a().a(((com.vivo.push.b.c) yVar).h(), CrashModule.MODULE_ID);
            yVar = new com.vivo.push.b.e();
            com.vivo.push.util.o.d("SendCommandTask", "SendCommandTask " + yVar + " ; pkgName is InBlackList ");
        }
        com.vivo.push.a.a.a(this.f4386a, strA, yVar);
    }
}
