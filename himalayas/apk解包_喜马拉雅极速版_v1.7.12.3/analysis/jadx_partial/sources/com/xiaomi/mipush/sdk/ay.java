package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.xiaomi.push.Cif;
import com.xiaomi.push.da;
import com.xiaomi.push.ev;
import com.xiaomi.push.hg;
import com.xiaomi.push.hh;
import com.xiaomi.push.hk;
import com.xiaomi.push.hl;
import com.xiaomi.push.hq;
import com.xiaomi.push.ht;
import com.xiaomi.push.ic;
import com.xiaomi.push.ig;
import com.xiaomi.push.im;
import com.xiaomi.push.iq;
import com.xiaomi.push.ir;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ay f4435a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ArrayList<a> f67a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f4436b = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f68a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Handler f70a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Messenger f71a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f75a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<Message> f74a = new ArrayList();
    private boolean c = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Intent f69a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Integer f72a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f73a = null;

    static class a<T extends ir<T, ?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        hg f4437a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        T f76a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f77a;

        a() {
        }
    }

    private ay(Context context) {
        this.f75a = false;
        this.f70a = null;
        this.f68a = context.getApplicationContext();
        this.f75a = m41c();
        f4436b = m42d();
        this.f70a = new az(this, Looper.getMainLooper());
        Intent intentB = b();
        if (intentB != null) {
            b(intentB);
        }
    }

    private synchronized int a() {
        return this.f68a.getSharedPreferences("mipush_extra", 0).getInt(Constants.EXTRA_KEY_BOOT_SERVICE_MODE, -1);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private Intent m36a() {
        return (!m46a() || "com.xiaomi.xmsf".equals(this.f68a.getPackageName())) ? e() : d();
    }

    private Message a(Intent intent) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 17;
        messageObtain.obj = intent;
        return messageObtain;
    }

    public static synchronized ay a(Context context) {
        if (f4435a == null) {
            f4435a = new ay(context);
        }
        return f4435a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private String m39a() {
        try {
            return this.f68a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 106 ? "com.xiaomi.push.service.XMPushService" : "com.xiaomi.xmsf.push.service.XMPushService";
        } catch (Exception unused) {
            return "com.xiaomi.xmsf.push.service.XMPushService";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, bd bdVar, boolean z, HashMap<String, String> map) {
        Cif cif;
        String str2;
        if (d.m55a(this.f68a).m62b() && com.xiaomi.push.as.b(this.f68a)) {
            Cif cif2 = new Cif();
            cif2.a(true);
            Intent intentM36a = m36a();
            if (TextUtils.isEmpty(str)) {
                str = com.xiaomi.push.service.aj.a();
                cif2.a(str);
                cif = z ? new Cif(str, true) : null;
                synchronized (ao.class) {
                    ao.a(this.f68a).m32a(str);
                }
            } else {
                cif2.a(str);
                cif = z ? new Cif(str, true) : null;
            }
            switch (bc.f4442a[bdVar.ordinal()]) {
                case 1:
                    cif2.c(hq.DisablePushMessage.f511a);
                    cif.c(hq.DisablePushMessage.f511a);
                    if (map != null) {
                        cif2.a(map);
                        cif.a(map);
                    }
                    str2 = "com.xiaomi.mipush.DISABLE_PUSH_MESSAGE";
                    intentM36a.setAction(str2);
                    break;
                case 2:
                    cif2.c(hq.EnablePushMessage.f511a);
                    cif.c(hq.EnablePushMessage.f511a);
                    if (map != null) {
                        cif2.a(map);
                        cif.a(map);
                    }
                    str2 = "com.xiaomi.mipush.ENABLE_PUSH_MESSAGE";
                    intentM36a.setAction(str2);
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    cif2.c(hq.ThirdPartyRegUpdate.f511a);
                    if (map != null) {
                        cif2.a(map);
                    }
                    break;
            }
            cif2.b(d.m55a(this.f68a).m56a());
            cif2.d(this.f68a.getPackageName());
            a(cif2, hg.Notification, false, (ht) null);
            if (z) {
                cif.b(d.m55a(this.f68a).m56a());
                cif.d(this.f68a.getPackageName());
                byte[] bArrA = iq.a(ar.a(this.f68a, cif, hg.Notification, false, this.f68a.getPackageName(), d.m55a(this.f68a).m56a()));
                if (bArrA != null) {
                    da.a(this.f68a.getPackageName(), this.f68a, cif, hg.Notification, bArrA.length);
                    intentM36a.putExtra("mipush_payload", bArrA);
                    intentM36a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                    intentM36a.putExtra("mipush_app_id", d.m55a(this.f68a).m56a());
                    intentM36a.putExtra("mipush_app_token", d.m55a(this.f68a).b());
                    c(intentM36a);
                }
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 19;
            int iOrdinal = bdVar.ordinal();
            messageObtain.obj = str;
            messageObtain.arg1 = iOrdinal;
            this.f70a.sendMessageDelayed(messageObtain, 5000L);
        }
    }

    private Intent b() {
        if (!"com.xiaomi.xmsf".equals(this.f68a.getPackageName())) {
            return c();
        }
        com.xiaomi.channel.commonutils.logger.b.c("pushChannel xmsf create own channel");
        return e();
    }

    private void b(Intent intent) {
        try {
            if (com.xiaomi.push.l.m511a() || Build.VERSION.SDK_INT < 26) {
                this.f68a.startService(intent);
            } else {
                d(intent);
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    private Intent c() {
        if (m46a()) {
            com.xiaomi.channel.commonutils.logger.b.c("pushChannel app start miui china channel");
            return d();
        }
        com.xiaomi.channel.commonutils.logger.b.c("pushChannel app start  own channel");
        return e();
    }

    private synchronized void c(int i) {
        this.f68a.getSharedPreferences("mipush_extra", 0).edit().putInt(Constants.EXTRA_KEY_BOOT_SERVICE_MODE, i).commit();
    }

    private void c(Intent intent) {
        int iA = com.xiaomi.push.service.ag.a(this.f68a).a(hl.ServiceBootMode.a(), hh.START.a());
        int iA2 = a();
        boolean z = iA == hh.BIND.a() && f4436b;
        int iA3 = (z ? hh.BIND : hh.START).a();
        if (iA3 != iA2) {
            m47a(iA3);
        }
        if (z) {
            d(intent);
        } else {
            b(intent);
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private boolean m41c() {
        try {
            PackageInfo packageInfo = this.f68a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
            return packageInfo != null && packageInfo.versionCode >= 105;
        } catch (Throwable unused) {
            return false;
        }
    }

    private Intent d() {
        Intent intent = new Intent();
        String packageName = this.f68a.getPackageName();
        intent.setPackage("com.xiaomi.xmsf");
        intent.setClassName("com.xiaomi.xmsf", m39a());
        intent.putExtra("mipush_app_package", packageName);
        f();
        return intent;
    }

    private synchronized void d(Intent intent) {
        try {
            if (this.c) {
                Message messageA = a(intent);
                if (this.f74a.size() >= 50) {
                    this.f74a.remove(0);
                }
                this.f74a.add(messageA);
                return;
            }
            if (this.f71a == null) {
                Context context = this.f68a;
                bb bbVar = new bb(this);
                Context context2 = this.f68a;
                context.bindService(intent, bbVar, 1);
                this.c = true;
                this.f74a.clear();
                this.f74a.add(a(intent));
            } else {
                try {
                    this.f71a.send(a(intent));
                } catch (RemoteException unused) {
                    this.f71a = null;
                    this.c = false;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    private boolean m42d() {
        if (m46a()) {
            try {
                return this.f68a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 108;
            } catch (Exception unused) {
            }
        }
        return true;
    }

    private Intent e() {
        Intent intent = new Intent();
        String packageName = this.f68a.getPackageName();
        g();
        intent.setComponent(new ComponentName(this.f68a, "com.xiaomi.push.service.XMPushService"));
        intent.putExtra("mipush_app_package", packageName);
        return intent;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    private boolean m43e() {
        String packageName = this.f68a.getPackageName();
        return packageName.contains("miui") || packageName.contains("xiaomi") || (this.f68a.getApplicationInfo().flags & 1) != 0;
    }

    private void f() {
        try {
            PackageManager packageManager = this.f68a.getPackageManager();
            ComponentName componentName = new ComponentName(this.f68a, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) == 2) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 2, 1);
        } catch (Throwable unused) {
        }
    }

    private void g() {
        try {
            PackageManager packageManager = this.f68a.getPackageManager();
            ComponentName componentName = new ComponentName(this.f68a, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) == 1) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 1, 1);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m44a() {
        b(m36a());
    }

    public void a(int i) {
        Intent intentM36a = m36a();
        intentM36a.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        intentM36a.putExtra(com.xiaomi.push.service.ap.z, this.f68a.getPackageName());
        intentM36a.putExtra(com.xiaomi.push.service.ap.A, i);
        c(intentM36a);
    }

    void a(int i, String str) {
        Intent intentM36a = m36a();
        intentM36a.setAction("com.xiaomi.mipush.thirdparty");
        intentM36a.putExtra("com.xiaomi.mipush.thirdparty_LEVEL", i);
        intentM36a.putExtra("com.xiaomi.mipush.thirdparty_DESC", str);
        b(intentM36a);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    void m45a(Intent intent) {
        intent.fillIn(m36a(), 24);
        c(intent);
    }

    public final void a(hk hkVar) {
        Intent intentM36a = m36a();
        byte[] bArrA = iq.a(hkVar);
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m17a("send TinyData failed, because tinyDataBytes is null.");
            return;
        }
        intentM36a.setAction("com.xiaomi.mipush.SEND_TINYDATA");
        intentM36a.putExtra("mipush_payload", bArrA);
        b(intentM36a);
    }

    public final void a(ig igVar, boolean z) {
        ev.a(this.f68a.getApplicationContext()).a(this.f68a.getPackageName(), "E100003", igVar.a(), 6001, "construct a register message");
        this.f69a = null;
        d.m55a(this.f68a).f82a = igVar.a();
        Intent intentM36a = m36a();
        byte[] bArrA = iq.a(ar.a(this.f68a, igVar, hg.Registration));
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m17a("register fail, because msgBytes is null.");
            return;
        }
        intentM36a.setAction("com.xiaomi.mipush.REGISTER_APP");
        intentM36a.putExtra("mipush_app_id", d.m55a(this.f68a).m56a());
        intentM36a.putExtra("mipush_payload", bArrA);
        intentM36a.putExtra("mipush_session", this.f73a);
        intentM36a.putExtra("mipush_env_chanage", z);
        intentM36a.putExtra("mipush_env_type", d.m55a(this.f68a).a());
        if (com.xiaomi.push.as.b(this.f68a) && m49b()) {
            c(intentM36a);
        } else {
            this.f69a = intentM36a;
        }
    }

    public final void a(im imVar) {
        byte[] bArrA = iq.a(ar.a(this.f68a, imVar, hg.UnRegistration));
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m17a("unregister fail, because msgBytes is null.");
            return;
        }
        Intent intentM36a = m36a();
        intentM36a.setAction("com.xiaomi.mipush.UNREGISTER_APP");
        intentM36a.putExtra("mipush_app_id", d.m55a(this.f68a).m56a());
        intentM36a.putExtra("mipush_payload", bArrA);
        c(intentM36a);
    }

    public final <T extends ir<T, ?>> void a(T t, hg hgVar, ht htVar) {
        a(t, hgVar, !hgVar.equals(hg.Registration), htVar);
    }

    public <T extends ir<T, ?>> void a(T t, hg hgVar, boolean z) {
        a aVar = new a();
        aVar.f76a = t;
        aVar.f4437a = hgVar;
        aVar.f77a = z;
        synchronized (f67a) {
            f67a.add(aVar);
            if (f67a.size() > 10) {
                f67a.remove(0);
            }
        }
    }

    public final <T extends ir<T, ?>> void a(T t, hg hgVar, boolean z, ht htVar) {
        a(t, hgVar, z, true, htVar, true);
    }

    public final <T extends ir<T, ?>> void a(T t, hg hgVar, boolean z, ht htVar, boolean z2) {
        a(t, hgVar, z, true, htVar, z2);
    }

    public final <T extends ir<T, ?>> void a(T t, hg hgVar, boolean z, boolean z2, ht htVar, boolean z3) {
        a(t, hgVar, z, z2, htVar, z3, this.f68a.getPackageName(), d.m55a(this.f68a).m56a());
    }

    public final <T extends ir<T, ?>> void a(T t, hg hgVar, boolean z, boolean z2, ht htVar, boolean z3, String str, String str2) {
        if (!d.m55a(this.f68a).m64c()) {
            if (z2) {
                a(t, hgVar, z);
                return;
            } else {
                com.xiaomi.channel.commonutils.logger.b.m17a("drop the message before initialization.");
                return;
            }
        }
        ic icVarA = ar.a(this.f68a, t, hgVar, z, str, str2);
        if (htVar != null) {
            icVarA.a(htVar);
        }
        byte[] bArrA = iq.a(icVarA);
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m17a("send message fail, because msgBytes is null.");
            return;
        }
        da.a(this.f68a.getPackageName(), this.f68a, t, hgVar, bArrA.length);
        Intent intentM36a = m36a();
        intentM36a.setAction("com.xiaomi.mipush.SEND_MESSAGE");
        intentM36a.putExtra("mipush_payload", bArrA);
        intentM36a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", z3);
        c(intentM36a);
    }

    public final void a(String str, bd bdVar, f fVar) {
        ao.a(this.f68a).a(bdVar, "syncing");
        a(str, bdVar, false, j.a(this.f68a, fVar));
    }

    public void a(String str, String str2) {
        Intent intentM36a = m36a();
        intentM36a.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        intentM36a.putExtra(com.xiaomi.push.service.ap.z, this.f68a.getPackageName());
        intentM36a.putExtra(com.xiaomi.push.service.ap.E, str);
        intentM36a.putExtra(com.xiaomi.push.service.ap.F, str2);
        c(intentM36a);
    }

    public final void a(boolean z) {
        a(z, (String) null);
    }

    public final void a(boolean z, String str) {
        bd bdVar;
        if (z) {
            ao.a(this.f68a).a(bd.DISABLE_PUSH, "syncing");
            ao.a(this.f68a).a(bd.ENABLE_PUSH, "");
            bdVar = bd.DISABLE_PUSH;
        } else {
            ao.a(this.f68a).a(bd.ENABLE_PUSH, "syncing");
            ao.a(this.f68a).a(bd.DISABLE_PUSH, "");
            bdVar = bd.ENABLE_PUSH;
        }
        a(str, bdVar, true, (HashMap<String, String>) null);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m46a() {
        return this.f75a && 1 == d.m55a(this.f68a).a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m47a(int i) {
        if (!d.m55a(this.f68a).m62b()) {
            return false;
        }
        c(i);
        Cif cif = new Cif();
        cif.a(com.xiaomi.push.service.aj.a());
        cif.b(d.m55a(this.f68a).m56a());
        cif.d(this.f68a.getPackageName());
        cif.c(hq.ClientABTest.f511a);
        cif.f651a = new HashMap();
        cif.f651a.put("boot_mode", i + "");
        a(this.f68a).a(cif, hg.Notification, false, (ht) null);
        return true;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final void m48b() {
        Intent intentM36a = m36a();
        intentM36a.setAction("com.xiaomi.mipush.DISABLE_PUSH");
        c(intentM36a);
    }

    public void b(int i) {
        Intent intentM36a = m36a();
        intentM36a.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        intentM36a.putExtra(com.xiaomi.push.service.ap.z, this.f68a.getPackageName());
        intentM36a.putExtra(com.xiaomi.push.service.ap.B, i);
        intentM36a.putExtra(com.xiaomi.push.service.ap.D, com.xiaomi.push.ax.b(this.f68a.getPackageName() + i));
        c(intentM36a);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m49b() {
        if (!m46a() || !m43e()) {
            return true;
        }
        if (this.f72a == null) {
            this.f72a = Integer.valueOf(com.xiaomi.push.service.as.a(this.f68a).a());
            if (this.f72a.intValue() == 0) {
                this.f68a.getContentResolver().registerContentObserver(com.xiaomi.push.service.as.a(this.f68a).m546a(), false, new ba(this, new Handler(Looper.getMainLooper())));
            }
        }
        return this.f72a.intValue() != 0;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m50c() {
        Intent intent = this.f69a;
        if (intent != null) {
            c(intent);
            this.f69a = null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public void m51d() {
        synchronized (f67a) {
            for (a aVar : f67a) {
                a(aVar.f76a, aVar.f4437a, aVar.f77a, false, null, true);
            }
            f67a.clear();
        }
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public void m52e() {
        Intent intentM36a = m36a();
        intentM36a.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        intentM36a.putExtra(com.xiaomi.push.service.ap.z, this.f68a.getPackageName());
        intentM36a.putExtra(com.xiaomi.push.service.ap.D, com.xiaomi.push.ax.b(this.f68a.getPackageName()));
        c(intentM36a);
    }
}
