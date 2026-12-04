package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.xiaomi.push.Cif;
import com.xiaomi.push.hg;
import com.xiaomi.push.hk;
import com.xiaomi.push.ht;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class MiTinyDataClient {
    public static final String PENDING_REASON_APPID = "com.xiaomi.xmpushsdk.tinydataPending.appId";
    public static final String PENDING_REASON_CHANNEL = "com.xiaomi.xmpushsdk.tinydataPending.channel";
    public static final String PENDING_REASON_INIT = "com.xiaomi.xmpushsdk.tinydataPending.init";

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static a f4412a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private Context f44a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private Boolean f46a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f47a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private C0181a f45a = new C0181a();

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private final ArrayList<hk> f48a = new ArrayList<>();

        /* JADX INFO: renamed from: com.xiaomi.mipush.sdk.MiTinyDataClient$a$a, reason: collision with other inner class name */
        public class C0181a {

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            private ScheduledFuture<?> f51a;

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            private ScheduledThreadPoolExecutor f52a = new ScheduledThreadPoolExecutor(1);

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            public final ArrayList<hk> f50a = new ArrayList<>();

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            private final Runnable f49a = new am(this);

            public C0181a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a() {
                if (this.f51a == null) {
                    this.f51a = this.f52a.scheduleAtFixedRate(this.f49a, 1000L, 1000L, TimeUnit.MILLISECONDS);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void b() {
                hk hkVarRemove = this.f50a.remove(0);
                for (Cif cif : com.xiaomi.push.service.be.a(Arrays.asList(hkVarRemove), a.this.f44a.getPackageName(), d.m55a(a.this.f44a).m56a(), 30720)) {
                    com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient Send item by PushServiceClient.sendMessage(XmActionNotification)." + hkVarRemove.d());
                    ay.a(a.this.f44a).a(cif, hg.Notification, true, (ht) null);
                }
            }

            public void a(hk hkVar) {
                this.f52a.execute(new al(this, hkVar));
            }
        }

        public static a a() {
            if (f4412a == null) {
                synchronized (a.class) {
                    if (f4412a == null) {
                        f4412a = new a();
                    }
                }
            }
            return f4412a;
        }

        private void a(hk hkVar) {
            synchronized (this.f48a) {
                if (!this.f48a.contains(hkVar)) {
                    this.f48a.add(hkVar);
                    if (this.f48a.size() > 100) {
                        this.f48a.remove(0);
                    }
                }
            }
        }

        private boolean a(Context context) {
            if (!ay.a(context).m46a()) {
                return true;
            }
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
                return packageInfo != null && packageInfo.versionCode >= 108;
            } catch (Exception unused) {
                return false;
            }
        }

        private boolean b(Context context) {
            return d.m55a(context).m56a() == null && !a(this.f44a);
        }

        private boolean b(hk hkVar) {
            if (com.xiaomi.push.service.be.a(hkVar, false)) {
                return false;
            }
            if (!this.f46a.booleanValue()) {
                this.f45a.a(hkVar);
                return true;
            }
            com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient Send item by PushServiceClient.sendTinyData(ClientUploadDataItem)." + hkVar.d());
            ay.a(this.f44a).a(hkVar);
            return true;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public void m27a(Context context) {
            if (context == null) {
                com.xiaomi.channel.commonutils.logger.b.m17a("context is null, MiTinyDataClientImp.init() failed.");
                return;
            }
            this.f44a = context;
            this.f46a = Boolean.valueOf(a(context));
            b(MiTinyDataClient.PENDING_REASON_INIT);
        }

        public synchronized void a(String str) {
            if (TextUtils.isEmpty(str)) {
                com.xiaomi.channel.commonutils.logger.b.m17a("channel is null, MiTinyDataClientImp.setChannel(String) failed.");
            } else {
                this.f47a = str;
                b(MiTinyDataClient.PENDING_REASON_CHANNEL);
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m28a() {
            return this.f44a != null;
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public synchronized boolean m29a(hk hkVar) {
            String str;
            if (hkVar == null) {
                return false;
            }
            if (com.xiaomi.push.service.be.a(hkVar, true)) {
                return false;
            }
            boolean z = TextUtils.isEmpty(hkVar.m362a()) && TextUtils.isEmpty(this.f47a);
            boolean z2 = !m28a();
            boolean z3 = this.f44a == null || b(this.f44a);
            if (!z2 && !z && !z3) {
                com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient Send item immediately." + hkVar.d());
                if (TextUtils.isEmpty(hkVar.d())) {
                    hkVar.f(com.xiaomi.push.service.aj.a());
                }
                if (TextUtils.isEmpty(hkVar.m362a())) {
                    hkVar.a(this.f47a);
                }
                if (TextUtils.isEmpty(hkVar.c())) {
                    hkVar.e(this.f44a.getPackageName());
                }
                if (hkVar.a() <= 0) {
                    hkVar.b(System.currentTimeMillis());
                }
                return b(hkVar);
            }
            if (z) {
                str = "MiTinyDataClient Pending " + hkVar.b() + " reason is " + MiTinyDataClient.PENDING_REASON_CHANNEL;
            } else {
                if (!z2) {
                    if (z3) {
                        str = "MiTinyDataClient Pending " + hkVar.b() + " reason is " + MiTinyDataClient.PENDING_REASON_APPID;
                    }
                    a(hkVar);
                    return true;
                }
                str = "MiTinyDataClient Pending " + hkVar.b() + " reason is " + MiTinyDataClient.PENDING_REASON_INIT;
            }
            com.xiaomi.channel.commonutils.logger.b.c(str);
            a(hkVar);
            return true;
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        public void b(String str) {
            com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient.processPendingList(" + str + ")");
            ArrayList arrayList = new ArrayList();
            synchronized (this.f48a) {
                arrayList.addAll(this.f48a);
                this.f48a.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m29a((hk) it.next());
            }
        }
    }

    public static void init(Context context, String str) {
        if (context == null) {
            com.xiaomi.channel.commonutils.logger.b.m17a("context is null, MiTinyDataClient.init(Context, String) failed.");
            return;
        }
        a.a().m27a(context);
        if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m17a("channel is null or empty, MiTinyDataClient.init(Context, String) failed.");
        } else {
            a.a().a(str);
        }
    }

    public static boolean upload(Context context, hk hkVar) {
        com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient.upload " + hkVar.d());
        if (!a.a().m28a()) {
            a.a().m27a(context);
        }
        return a.a().m29a(hkVar);
    }

    public static boolean upload(Context context, String str, String str2, long j, String str3) {
        hk hkVar = new hk();
        hkVar.d(str);
        hkVar.c(str2);
        hkVar.a(j);
        hkVar.b(str3);
        hkVar.a(true);
        hkVar.a("push_sdk_channel");
        return upload(context, hkVar);
    }

    public static boolean upload(String str, String str2, long j, String str3) {
        hk hkVar = new hk();
        hkVar.d(str);
        hkVar.c(str2);
        hkVar.a(j);
        hkVar.b(str3);
        return a.a().m29a(hkVar);
    }
}
