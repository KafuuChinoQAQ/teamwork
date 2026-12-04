package com.vivo.push.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.vivo.push.b;
import com.vivo.push.cache.e;
import com.vivo.push.sdk.LinkProxyClientActivity;
import com.vivo.push.sdk.service.LinkProxyActivity;
import com.vivo.push.util.j;
import com.vivo.push.util.o;
import com.vivo.push.util.r;
import com.vivo.push.y;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static void a(Context context, String str, y yVar) {
        boolean zC = yVar.c();
        b bVarA = b.a(context, zC ? "com.vivo.vms.upstageservice" : "com.vivo.vms.aidlservice");
        boolean zA = bVarA.a();
        if (TextUtils.isEmpty(yVar.a())) {
            yVar.a(context.getPackageName());
        }
        if (zA && !"com.vivo.pushservice".equals(context.getPackageName())) {
            com.vivo.push.a aVar = new com.vivo.push.a(yVar.a(), str, new Bundle());
            yVar.a(aVar);
            if (bVarA.a(aVar.b())) {
                return;
            }
            o.b("CommandBridge", "send command error by aidl");
            o.c(context, "send command error by aidl");
        }
        Intent intent = new Intent("com.vivo.pushservice.action.METHOD");
        intent.setPackage(str);
        intent.setClassName(str, zC ? "com.vivo.push.sdk.service.UpstageService" : "com.vivo.push.sdk.service.PushService");
        yVar.a(intent);
        try {
            a(context, intent, false);
        } catch (Exception e) {
            o.a("CommandBridge", "CommandBridge startService exception: ", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    private static void a(Context context, Intent intent, boolean z) throws Exception {
        ComponentName componentName;
        String suitTag;
        boolean z2;
        if (context == null) {
            o.d("CommandBridge", "enter startLinkProxyActivityOrService context is null");
            throw new Exception("context is null");
        }
        String str = intent.getPackage();
        boolean z3 = true;
        if (!context.getPackageName().equals(str)) {
            e eVarA = com.vivo.push.cache.b.a().a(context);
            if (eVarA != null) {
                suitTag = eVarA.getSuitTag();
                o.d("CommandBridge", "get app suit Tag success");
            } else {
                o.d("CommandBridge", "get app suit Tag is null");
                suitTag = null;
            }
            if ("1".equals(suitTag)) {
                z2 = false;
            } else if (com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(suitTag)) {
                z2 = true;
            } else if ((j.b() && com.vivo.push.util.y.c(context, str)) || j.c()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                z3 = z2;
            } else {
                long jA = com.vivo.push.util.y.a(context, str);
                if (jA >= 100 && jA < 200) {
                    jA -= 100;
                } else if ((jA / 1000) % 2 == 1) {
                    jA -= 1000;
                }
                if (jA >= 50) {
                    z3 = z2;
                }
            }
        }
        if (z3) {
            try {
                context.startService(intent);
                return;
            } catch (Exception e) {
                o.a("CommandBridge", "start service error", e);
                intent.setComponent(null);
                context.sendBroadcast(intent);
                return;
            }
        }
        try {
            Intent intent2 = new Intent();
            if (z) {
                componentName = new ComponentName(str, LinkProxyClientActivity.class.getName());
            } else {
                componentName = new ComponentName(str, LinkProxyActivity.class.getName());
            }
            intent2.setComponent(componentName);
            intent2.addFlags(402653184);
            intent2.putExtra("previous_intent", intent);
            context.startActivity(intent2);
        } catch (Exception unused) {
            o.d("CommandBridge", "start activity error");
            try {
                context.startService(intent);
            } catch (Exception e2) {
                o.a("CommandBridge", "start service error", e2);
                intent.setComponent(null);
                context.sendBroadcast(intent);
            }
        }
    }

    public static void a(Context context, y yVar, String str) {
        try {
            boolean zB = r.b(context, str);
            String str2 = zB ? "com.vivo.pushclient.action.RECEIVE" : "com.vivo.pushservice.action.RECEIVE";
            if (TextUtils.isEmpty(str)) {
                o.c(context, "消息接受者包名为空！");
                throw new Exception("消息接受者包名为空！");
            }
            if (!a(context, str2, str)) {
                throw new Exception("校验action异常");
            }
            if (TextUtils.isEmpty(yVar.a())) {
                yVar.a(context.getPackageName());
            }
            Intent intent = new Intent();
            intent.setFlags(1048576);
            if (!TextUtils.isEmpty(str2)) {
                intent.setAction(str2);
            }
            intent.setPackage(str);
            intent.setClassName(str, zB ? "com.vivo.push.sdk.service.CommandClientService" : "com.vivo.push.sdk.service.CommandService");
            yVar.b(intent);
            intent.putExtra("command_type", "reflect_receiver");
            a(context, intent, zB);
        } catch (Exception e) {
            o.a("CommandBridge", "CommandBridge sendCommandToClient exception", e);
        }
    }

    private static boolean a(Context context, String str, String str2) {
        Intent intent = new Intent(str);
        intent.setPackage(str2);
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 576);
            if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
                return true;
            }
            o.b("CommandBridge", "action check error：action>>" + str + ";pkgname>>" + str2);
            return false;
        } catch (Exception unused) {
            o.b("CommandBridge", "queryBroadcastReceivers error");
            return false;
        }
    }
}
