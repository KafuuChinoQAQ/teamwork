package com.vivo.push.c;

import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.coloros.mcssdk.PushManager;
import com.vivo.push.cache.ClientConfigManagerImpl;
import com.vivo.push.model.InsideNotificationItem;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
final class q extends aa {
    q(com.vivo.push.y yVar) {
        super(yVar);
    }

    @Override // com.vivo.push.v
    protected final void a(com.vivo.push.y yVar) {
        NotificationManager notificationManager;
        boolean zIsEnablePush = ClientConfigManagerImpl.getInstance(this.f4386a).isEnablePush();
        com.vivo.push.b.q qVar = (com.vivo.push.b.q) yVar;
        if (!com.vivo.push.util.r.c(this.f4386a, this.f4386a.getPackageName())) {
            com.vivo.push.b.y yVar2 = new com.vivo.push.b.y(2101L);
            HashMap<String, String> map = new HashMap<>();
            map.put("messageID", String.valueOf(qVar.f()));
            String strB = com.vivo.push.util.y.b(this.f4386a, this.f4386a.getPackageName());
            if (!TextUtils.isEmpty(strB)) {
                map.put("remoteAppId", strB);
            }
            yVar2.a(map);
            com.vivo.push.p.a().a(yVar2);
            return;
        }
        com.vivo.push.p.a().a(new com.vivo.push.b.i(String.valueOf(qVar.f())));
        com.vivo.push.util.o.d("OnNotificationArrivedTask", "PushMessageReceiver " + this.f4386a.getPackageName() + " isEnablePush :" + zIsEnablePush);
        if (!zIsEnablePush) {
            com.vivo.push.b.y yVar3 = new com.vivo.push.b.y(1020L);
            HashMap<String, String> map2 = new HashMap<>();
            map2.put("messageID", String.valueOf(qVar.f()));
            String strB2 = com.vivo.push.util.y.b(this.f4386a, this.f4386a.getPackageName());
            if (!TextUtils.isEmpty(strB2)) {
                map2.put("remoteAppId", strB2);
            }
            yVar3.a(map2);
            com.vivo.push.p.a().a(yVar3);
            return;
        }
        if (com.vivo.push.p.a().g() && !a(com.vivo.push.util.y.d(this.f4386a), qVar.e(), qVar.i())) {
            com.vivo.push.b.y yVar4 = new com.vivo.push.b.y(1021L);
            HashMap<String, String> map3 = new HashMap<>();
            map3.put("messageID", String.valueOf(qVar.f()));
            String strB3 = com.vivo.push.util.y.b(this.f4386a, this.f4386a.getPackageName());
            if (!TextUtils.isEmpty(strB3)) {
                map3.put("remoteAppId", strB3);
            }
            yVar4.a(map3);
            com.vivo.push.p.a().a(yVar4);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 && (notificationManager = (NotificationManager) this.f4386a.getSystemService(PushManager.MESSAGE_TYPE_NOTI)) != null && !notificationManager.areNotificationsEnabled()) {
            com.vivo.push.util.o.b("OnNotificationArrivedTask", "pkg name : " + this.f4386a.getPackageName() + " notify switch is false");
            com.vivo.push.util.o.b(this.f4386a, "通知开关关闭，导致通知无法展示，请到设置页打开应用通知开关");
            com.vivo.push.b.y yVar5 = new com.vivo.push.b.y(2104L);
            HashMap<String, String> map4 = new HashMap<>();
            map4.put("messageID", String.valueOf(qVar.f()));
            String strB4 = com.vivo.push.util.y.b(this.f4386a, this.f4386a.getPackageName());
            if (!TextUtils.isEmpty(strB4)) {
                map4.put("remoteAppId", strB4);
            }
            yVar5.a(map4);
            com.vivo.push.p.a().a(yVar5);
            return;
        }
        InsideNotificationItem insideNotificationItemD = qVar.d();
        if (insideNotificationItemD != null) {
            com.vivo.push.util.o.d("OnNotificationArrivedTask", "tragetType is " + insideNotificationItemD.getTargetType() + " ; target is " + insideNotificationItemD.getTragetContent());
            com.vivo.push.w.b(new r(this, insideNotificationItemD, qVar));
            return;
        }
        com.vivo.push.util.o.a("OnNotificationArrivedTask", "notify is null");
        com.vivo.push.util.o.c(this.f4386a, "通知内容为空，" + qVar.f());
        Context context = this.f4386a;
        long jF = qVar.f();
        com.vivo.push.util.o.d("ClientReportUtil", "report message: " + jF + ", reportType: 1027");
        com.vivo.push.b.y yVar6 = new com.vivo.push.b.y(1027L);
        HashMap<String, String> map5 = new HashMap<>();
        map5.put("messageID", String.valueOf(jF));
        String strB5 = com.vivo.push.util.y.b(context, context.getPackageName());
        if (!TextUtils.isEmpty(strB5)) {
            map5.put("remoteAppId", strB5);
        }
        yVar6.a(map5);
        com.vivo.push.p.a().a(yVar6);
    }
}
