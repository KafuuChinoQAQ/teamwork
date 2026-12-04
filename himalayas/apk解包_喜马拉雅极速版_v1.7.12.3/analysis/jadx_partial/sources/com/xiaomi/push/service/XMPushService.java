package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.Cif;
import com.xiaomi.push.cu;
import com.xiaomi.push.dd;
import com.xiaomi.push.ek;
import com.xiaomi.push.eu;
import com.xiaomi.push.ev;
import com.xiaomi.push.ew;
import com.xiaomi.push.ff;
import com.xiaomi.push.fk;
import com.xiaomi.push.fm;
import com.xiaomi.push.fn;
import com.xiaomi.push.fp;
import com.xiaomi.push.fr;
import com.xiaomi.push.fs;
import com.xiaomi.push.fx;
import com.xiaomi.push.gb;
import com.xiaomi.push.gc;
import com.xiaomi.push.gd;
import com.xiaomi.push.gf;
import com.xiaomi.push.gr;
import com.xiaomi.push.gy;
import com.xiaomi.push.ha;
import com.xiaomi.push.hb;
import com.xiaomi.push.he;
import com.xiaomi.push.hg;
import com.xiaomi.push.hk;
import com.xiaomi.push.hl;
import com.xiaomi.push.ic;
import com.xiaomi.push.ig;
import com.xiaomi.push.iq;
import com.xiaomi.push.iw;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class XMPushService extends Service implements fp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f4837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f4838b = Process.myPid();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ContentObserver f832a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fk f834a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fm f835a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fn f836a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private e f838a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private av f840a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.d f841a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f844a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f831a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Class f843a = XMJobService.class;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ak f839a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.g f842a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    Messenger f833a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Collection<ae> f846a = Collections.synchronizedCollection(new ArrayList());

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ArrayList<l> f845a = new ArrayList<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fr f837a = new bh(this);

    class a extends i {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        al.b f847a;

        public a(al.b bVar) {
            super(9);
            this.f847a = null;
            this.f847a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "bind the client. " + this.f847a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo320a() {
            String str;
            try {
                if (!XMPushService.this.m534c()) {
                    com.xiaomi.channel.commonutils.logger.b.d("trying bind while the connection is not created, quit!");
                    return;
                }
                al.b bVarA = al.a().a(this.f847a.g, this.f847a.f885b);
                if (bVarA == null) {
                    str = "ignore bind because the channel " + this.f847a.g + " is removed ";
                } else if (bVarA.f880a == al.c.unbind) {
                    bVarA.a(al.c.binding, 0, 0, (String) null, (String) null);
                    XMPushService.this.f835a.a(bVarA);
                    ha.a(XMPushService.this, bVarA);
                    return;
                } else {
                    str = "trying duplicate bind, ingore! " + bVarA.f880a;
                }
                com.xiaomi.channel.commonutils.logger.b.m17a(str);
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                XMPushService.this.a(10, e);
            } catch (Throwable unused) {
            }
        }
    }

    static class b extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final al.b f4840a;

        public b(al.b bVar) {
            super(12);
            this.f4840a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "bind time out. chid=" + this.f4840a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo320a() {
            this.f4840a.a(al.c.unbind, 1, 21, (String) null, (String) null);
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return TextUtils.equals(((b) obj).f4840a.g, this.f4840a.g);
            }
            return false;
        }

        public int hashCode() {
            return this.f4840a.g.hashCode();
        }
    }

    class c extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ff f4841a;

        public c(ff ffVar) {
            super(8);
            this.f4841a = null;
            this.f4841a = ffVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "receive a message.";
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo320a() {
            XMPushService.this.f839a.a(this.f4841a);
        }
    }

    public class d extends i {
        d() {
            super(1);
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "do reconnect..";
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo320a() {
            if (XMPushService.this.m530a()) {
                XMPushService.this.f();
            } else {
                com.xiaomi.channel.commonutils.logger.b.m17a("should not connect. quit the job.");
            }
        }
    }

    class e extends BroadcastReceiver {
        e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            XMPushService.this.onStart(intent, XMPushService.f4837a);
        }
    }

    public class f extends i {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public Exception f849a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4845b;

        f(int i, Exception exc) {
            super(2);
            this.f4845b = i;
            this.f849a = exc;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "disconnect the connection.";
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo320a() {
            XMPushService.this.a(this.f4845b, this.f849a);
        }
    }

    class g extends i {
        g() {
            super(65535);
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "Init Job";
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo320a() {
            XMPushService.this.c();
        }
    }

    class h extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Intent f4847a;

        public h(Intent intent) {
            super(15);
            this.f4847a = null;
            this.f4847a = intent;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "Handle intent action = " + this.f4847a.getAction();
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo320a() {
            XMPushService.this.c(this.f4847a);
        }
    }

    public static abstract class i extends com.xiaomi.push.service.g.b {
        public i(int i) {
            super(i);
        }

        public abstract String a();

        /* JADX INFO: renamed from: a */
        public abstract void mo320a();

        @Override // java.lang.Runnable
        public void run() {
            if (this.f4923a != 4 && this.f4923a != 8) {
                com.xiaomi.channel.commonutils.logger.b.m17a("JOB: " + a());
            }
            mo320a();
        }
    }

    class j extends i {
        public j() {
            super(5);
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "ask the job queue to quit";
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo320a() {
            XMPushService.this.f842a.m561a();
        }
    }

    class k extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private gd f4849a;

        public k(gd gdVar) {
            super(8);
            this.f4849a = null;
            this.f4849a = gdVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "receive a message.";
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo320a() {
            XMPushService.this.f839a.a(this.f4849a);
        }
    }

    public interface l {
        /* JADX INFO: renamed from: a */
        void mo357a();
    }

    class m extends i {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f852a;

        public m(boolean z) {
            super(4);
            this.f852a = z;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "send ping..";
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo320a() {
            if (XMPushService.this.m534c()) {
                try {
                    if (!this.f852a) {
                        ha.a();
                    }
                    XMPushService.this.f835a.b(this.f852a);
                } catch (fx e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    XMPushService.this.a(10, e);
                }
            }
        }
    }

    class n extends i {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        al.b f853a;

        public n(al.b bVar) {
            super(4);
            this.f853a = null;
            this.f853a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "rebind the client. " + this.f853a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo320a() {
            try {
                this.f853a.a(al.c.unbind, 1, 16, (String) null, (String) null);
                XMPushService.this.f835a.a(this.f853a.g, this.f853a.f885b);
                this.f853a.a(al.c.binding, 1, 16, (String) null, (String) null);
                XMPushService.this.f835a.a(this.f853a);
            } catch (fx e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                XMPushService.this.a(10, e);
            }
        }
    }

    class o extends i {
        o() {
            super(3);
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "reset the connection.";
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo320a() {
            XMPushService.this.a(11, (Exception) null);
            if (XMPushService.this.m530a()) {
                XMPushService.this.f();
            }
        }
    }

    class p extends i {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        al.b f854a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f4854b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        String f856b;

        public p(al.b bVar, int i, String str, String str2) {
            super(9);
            this.f854a = null;
            this.f854a = bVar;
            this.f4854b = i;
            this.f855a = str;
            this.f856b = str2;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        public String a() {
            return "unbind the channel. " + this.f854a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.i
        /* JADX INFO: renamed from: a */
        public void mo320a() {
            if (this.f854a.f880a != al.c.unbind && XMPushService.this.f835a != null) {
                try {
                    XMPushService.this.f835a.a(this.f854a.g, this.f854a.f885b);
                } catch (fx e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    XMPushService.this.a(10, e);
                }
            }
            this.f854a.a(al.c.unbind, this.f4854b, 0, this.f856b, this.f855a);
        }
    }

    static {
        cu.a("cn.app.chat.xiaomi.net", "cn.app.chat.xiaomi.net");
        f4837a = 1;
    }

    @TargetApi(11)
    public static Notification a(Context context) {
        Intent intent = new Intent(context, (Class<?>) XMPushService.class);
        if (Build.VERSION.SDK_INT >= 11) {
            Notification.Builder builder = new Notification.Builder(context);
            builder.setSmallIcon(context.getApplicationInfo().icon);
            builder.setContentTitle("Push Service");
            builder.setContentText("Push Service");
            builder.setContentIntent(PendingIntent.getActivity(context, 0, intent, 0));
            return builder.getNotification();
        }
        Notification notification = new Notification();
        try {
            notification.getClass().getMethod("setLatestEventInfo", Context.class, CharSequence.class, CharSequence.class, PendingIntent.class).invoke(notification, context, "Push Service", "Push Service", PendingIntent.getService(context, 0, intent, 0));
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
        }
        return notification;
    }

    private gd a(gd gdVar, String str, String str2) {
        StringBuilder sb;
        String str3;
        al alVarA = al.a();
        List<String> listM540a = alVarA.m540a(str);
        if (listM540a.isEmpty()) {
            sb = new StringBuilder();
            str3 = "open channel should be called first before sending a packet, pkg=";
        } else {
            gdVar.o(str);
            str = gdVar.k();
            if (TextUtils.isEmpty(str)) {
                str = listM540a.get(0);
                gdVar.l(str);
            }
            al.b bVarA = alVarA.a(str, gdVar.m());
            if (m534c()) {
                if (bVarA == null || bVarA.f880a != al.c.binded) {
                    sb = new StringBuilder();
                    str3 = "drop a packet as the channel is not opened, chid=";
                } else {
                    if (TextUtils.equals(str2, bVarA.i)) {
                        return gdVar;
                    }
                    sb = new StringBuilder();
                    sb.append("invalid session. ");
                    sb.append(str2);
                }
                com.xiaomi.channel.commonutils.logger.b.m17a(sb.toString());
                return null;
            }
            sb = new StringBuilder();
            str3 = "drop a packet as the channel is not connected, chid=";
        }
        sb.append(str3);
        sb.append(str);
        com.xiaomi.channel.commonutils.logger.b.m17a(sb.toString());
        return null;
    }

    private al.b a(String str, Intent intent) {
        al.b bVarA = al.a().a(str, intent.getStringExtra(ap.p));
        if (bVarA == null) {
            bVarA = new al.b(this);
        }
        bVarA.g = intent.getStringExtra(ap.r);
        bVarA.f885b = intent.getStringExtra(ap.p);
        bVarA.c = intent.getStringExtra(ap.t);
        bVarA.f882a = intent.getStringExtra(ap.z);
        bVarA.e = intent.getStringExtra(ap.x);
        bVarA.f = intent.getStringExtra(ap.y);
        bVarA.f884a = intent.getBooleanExtra(ap.w, false);
        bVarA.h = intent.getStringExtra(ap.v);
        bVarA.i = intent.getStringExtra(ap.C);
        bVarA.d = intent.getStringExtra(ap.u);
        bVarA.f881a = this.f841a;
        bVarA.a((Messenger) intent.getParcelableExtra(ap.G));
        bVarA.f874a = getApplicationContext();
        al.a().a(bVarA);
        return bVarA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private String m518a() {
        String strB;
        com.xiaomi.push.ao.a();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Object obj = new Object();
        String strName = null;
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            as asVarA = as.a(this);
            strB = null;
            while (true) {
                if (!TextUtils.isEmpty(strB) && asVarA.a() != 0) {
                    break;
                }
                if (TextUtils.isEmpty(strB)) {
                    strB = com.xiaomi.push.l.m509a("ro.miui.region");
                    if (TextUtils.isEmpty(strB)) {
                        strB = com.xiaomi.push.l.m509a("ro.product.locale.region");
                    }
                }
                try {
                    synchronized (obj) {
                        try {
                            obj.wait(100L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (InterruptedException unused) {
                }
            }
        } else {
            strB = com.xiaomi.push.l.b();
        }
        if (!TextUtils.isEmpty(strB)) {
            com.xiaomi.push.service.a.a(getApplicationContext()).b(strB);
            strName = com.xiaomi.push.l.a(strB).name();
        }
        com.xiaomi.channel.commonutils.logger.b.m17a("wait region :" + strName + " cost = " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return strName;
    }

    private void a(BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e2) {
                com.xiaomi.channel.commonutils.logger.b.a(e2);
            }
        }
    }

    private void a(Intent intent) {
        String stringExtra = intent.getStringExtra(ap.z);
        String stringExtra2 = intent.getStringExtra(ap.C);
        Bundle bundleExtra = intent.getBundleExtra("ext_packet");
        al alVarA = al.a();
        ff ffVarA = null;
        if (bundleExtra != null) {
            gc gcVar = (gc) a(new gc(bundleExtra), stringExtra, stringExtra2);
            if (gcVar == null) {
                return;
            } else {
                ffVarA = ff.a(gcVar, alVarA.a(gcVar.k(), gcVar.m()).h);
            }
        } else {
            byte[] byteArrayExtra = intent.getByteArrayExtra("ext_raw_packet");
            if (byteArrayExtra != null) {
                long longExtra = intent.getLongExtra(ap.p, 0L);
                String stringExtra3 = intent.getStringExtra(ap.q);
                String stringExtra4 = intent.getStringExtra("ext_chid");
                al.b bVarA = alVarA.a(stringExtra4, Long.toString(longExtra));
                if (bVarA != null) {
                    ff ffVar = new ff();
                    try {
                        ffVar.a(Integer.parseInt(stringExtra4));
                    } catch (NumberFormatException unused) {
                    }
                    ffVar.a("SECMSG", (String) null);
                    ffVar.a(longExtra, "xiaomi.com", stringExtra3);
                    ffVar.a(intent.getStringExtra("ext_pkt_id"));
                    ffVar.a(byteArrayExtra, bVarA.h);
                    ffVarA = ffVar;
                }
            }
        }
        if (ffVarA != null) {
            c(new aw(this, ffVarA));
        }
    }

    private void a(Intent intent, int i2) {
        byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
        boolean booleanExtra = intent.getBooleanExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
        Cif cif = new Cif();
        try {
            iq.a(cif, byteArrayExtra);
            com.xiaomi.push.ai.a(getApplicationContext()).a((com.xiaomi.push.ai.a) new com.xiaomi.push.service.b(cif, new WeakReference(this), booleanExtra), i2);
        } catch (iw unused) {
            com.xiaomi.channel.commonutils.logger.b.d("aw_ping : send help app ping  error");
        }
    }

    private void a(String str, int i2) {
        Collection<al.b> collectionM539a = al.a().m539a(str);
        if (collectionM539a != null) {
            for (al.b bVar : collectionM539a) {
                if (bVar != null) {
                    a(new p(bVar, i2, null, null));
                }
            }
        }
        al.a().m542a(str);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m522a(String str, Intent intent) {
        al.b bVarA = al.a().a(str, intent.getStringExtra(ap.p));
        boolean z = false;
        if (bVarA == null || str == null) {
            return false;
        }
        String stringExtra = intent.getStringExtra(ap.C);
        String stringExtra2 = intent.getStringExtra(ap.v);
        if (!TextUtils.isEmpty(bVarA.i) && !TextUtils.equals(stringExtra, bVarA.i)) {
            com.xiaomi.channel.commonutils.logger.b.m17a("session changed. old session=" + bVarA.i + ", new session=" + stringExtra + " chid = " + str);
            z = true;
        }
        if (stringExtra2.equals(bVarA.h)) {
            return z;
        }
        com.xiaomi.channel.commonutils.logger.b.m17a("security changed. chid = " + str + " sechash = " + com.xiaomi.push.ax.a(stringExtra2));
        return true;
    }

    private void b(Intent intent) {
        String stringExtra = intent.getStringExtra(ap.z);
        String stringExtra2 = intent.getStringExtra(ap.C);
        Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("ext_packets");
        gc[] gcVarArr = new gc[parcelableArrayExtra.length];
        intent.getBooleanExtra("ext_encrypt", true);
        for (int i2 = 0; i2 < parcelableArrayExtra.length; i2++) {
            gcVarArr[i2] = new gc((Bundle) parcelableArrayExtra[i2]);
            gcVarArr[i2] = (gc) a(gcVarArr[i2], stringExtra, stringExtra2);
            if (gcVarArr[i2] == null) {
                return;
            }
        }
        al alVarA = al.a();
        ff[] ffVarArr = new ff[gcVarArr.length];
        for (int i3 = 0; i3 < gcVarArr.length; i3++) {
            gc gcVar = gcVarArr[i3];
            ffVarArr[i3] = ff.a(gcVar, alVarA.a(gcVar.k(), gcVar.m()).h);
        }
        c(new com.xiaomi.push.service.c(this, ffVarArr));
    }

    private void b(boolean z) {
        this.f831a = System.currentTimeMillis();
        if (m534c()) {
            if (this.f835a.m313d() || this.f835a.e() || com.xiaomi.push.as.d(this)) {
                c(new m(z));
                return;
            }
            c(new f(17, null));
        }
        a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        String str;
        com.xiaomi.push.service.a aVarA = com.xiaomi.push.service.a.a(getApplicationContext());
        String strA = aVarA.a();
        com.xiaomi.channel.commonutils.logger.b.m17a("region of cache is " + strA);
        if (TextUtils.isEmpty(strA)) {
            strA = m518a();
        }
        if (TextUtils.isEmpty(strA)) {
            this.f844a = com.xiaomi.push.o.China.name();
        } else {
            this.f844a = strA;
            aVarA.a(strA);
            if (com.xiaomi.push.o.Global.name().equals(this.f844a)) {
                str = "app.chat.global.xiaomi.net";
            } else if (com.xiaomi.push.o.Europe.name().equals(this.f844a)) {
                str = "fr.app.chat.global.xiaomi.net";
            } else if (com.xiaomi.push.o.Russia.name().equals(this.f844a)) {
                str = "ru.app.chat.global.xiaomi.net";
            } else if (com.xiaomi.push.o.India.name().equals(this.f844a)) {
                str = "idmb.app.chat.global.xiaomi.net";
            }
            fn.a(str);
        }
        if (com.xiaomi.push.o.China.name().equals(this.f844a)) {
            fn.a("cn.app.chat.xiaomi.net");
        }
        if (m525g()) {
            bp bpVar = new bp(this, 11);
            a(bpVar);
            com.xiaomi.push.service.l.a(new bq(this, bpVar));
        }
        try {
            if (com.xiaomi.push.t.m591a()) {
                this.f841a.a(this);
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Intent intent) {
        String str;
        com.xiaomi.push.service.d dVar;
        boolean z;
        int i2;
        String str2;
        i nVar;
        String strB;
        int intExtra;
        String str3;
        aw awVar;
        al alVarA = al.a();
        boolean z2 = true;
        if (ap.d.equalsIgnoreCase(intent.getAction()) || ap.j.equalsIgnoreCase(intent.getAction())) {
            String stringExtra = intent.getStringExtra(ap.r);
            if (!TextUtils.isEmpty(intent.getStringExtra(ap.v))) {
                if (stringExtra == null) {
                    str = "channel id is empty, do nothing!";
                    com.xiaomi.channel.commonutils.logger.b.d(str);
                    return;
                }
                boolean zM522a = m522a(stringExtra, intent);
                al.b bVarA = a(stringExtra, intent);
                if (com.xiaomi.push.as.b(this)) {
                    if (!m534c()) {
                        a(true);
                        return;
                    }
                    if (bVarA.f880a == al.c.unbind) {
                        nVar = new a(bVarA);
                    } else if (zM522a) {
                        nVar = new n(bVarA);
                    } else if (bVarA.f880a == al.c.binding) {
                        str2 = String.format("the client is binding. %1$s %2$s.", bVarA.g, al.b.a(bVarA.f885b));
                    } else {
                        if (bVarA.f880a != al.c.binded) {
                            return;
                        }
                        dVar = this.f841a;
                        z = true;
                        i2 = 0;
                    }
                    c(nVar);
                    return;
                }
                dVar = this.f841a;
                z = false;
                i2 = 2;
                dVar.a(this, bVarA, z, i2, null);
                return;
            }
            str2 = "security is empty. ignore.";
            com.xiaomi.channel.commonutils.logger.b.m17a(str2);
            return;
        }
        if (ap.i.equalsIgnoreCase(intent.getAction())) {
            String stringExtra2 = intent.getStringExtra(ap.z);
            String stringExtra3 = intent.getStringExtra(ap.r);
            String stringExtra4 = intent.getStringExtra(ap.p);
            com.xiaomi.channel.commonutils.logger.b.m17a("Service called close channel chid = " + stringExtra3 + " res = " + al.b.a(stringExtra4));
            if (TextUtils.isEmpty(stringExtra3)) {
                Iterator<String> it = alVarA.m540a(stringExtra2).iterator();
                while (it.hasNext()) {
                    a(it.next(), 2);
                }
                return;
            } else if (TextUtils.isEmpty(stringExtra4)) {
                a(stringExtra3, 2);
                return;
            } else {
                a(stringExtra3, stringExtra4, 2, null, null);
                return;
            }
        }
        if (ap.e.equalsIgnoreCase(intent.getAction())) {
            a(intent);
            return;
        }
        if (ap.g.equalsIgnoreCase(intent.getAction())) {
            b(intent);
            return;
        }
        if (ap.f.equalsIgnoreCase(intent.getAction())) {
            gd gdVarA = a(new gb(intent.getBundleExtra("ext_packet")), intent.getStringExtra(ap.z), intent.getStringExtra(ap.C));
            if (gdVarA == null) {
                return;
            } else {
                awVar = new aw(this, ff.a(gdVarA, alVarA.a(gdVarA.k(), gdVarA.m()).h));
            }
        } else {
            if (!ap.h.equalsIgnoreCase(intent.getAction())) {
                if (!ap.k.equals(intent.getAction())) {
                    al.b bVarA2 = null;
                    if (ap.l.equals(intent.getAction())) {
                        String stringExtra5 = intent.getStringExtra(ap.z);
                        List<String> listM540a = alVarA.m540a(stringExtra5);
                        if (!listM540a.isEmpty()) {
                            String stringExtra6 = intent.getStringExtra(ap.r);
                            String stringExtra7 = intent.getStringExtra(ap.p);
                            if (TextUtils.isEmpty(stringExtra6)) {
                                stringExtra6 = listM540a.get(0);
                            }
                            if (TextUtils.isEmpty(stringExtra7)) {
                                Collection<al.b> collectionM539a = alVarA.m539a(stringExtra6);
                                if (collectionM539a != null && !collectionM539a.isEmpty()) {
                                    bVarA2 = collectionM539a.iterator().next();
                                }
                            } else {
                                bVarA2 = alVarA.a(stringExtra6, stringExtra7);
                            }
                            if (bVarA2 != null) {
                                if (intent.hasExtra(ap.x)) {
                                    bVarA2.e = intent.getStringExtra(ap.x);
                                }
                                if (intent.hasExtra(ap.y)) {
                                    bVarA2.f = intent.getStringExtra(ap.y);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        str3 = "open channel should be called first before update info, pkg=" + stringExtra5;
                    } else if ("com.xiaomi.mipush.REGISTER_APP".equals(intent.getAction())) {
                        if (as.a(getApplicationContext()).m547a() && as.a(getApplicationContext()).a() == 0) {
                            str3 = "register without being provisioned. " + intent.getStringExtra("mipush_app_package");
                        } else {
                            byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
                            String stringExtra8 = intent.getStringExtra("mipush_app_package");
                            boolean booleanExtra = intent.getBooleanExtra("mipush_env_chanage", false);
                            int intExtra2 = intent.getIntExtra("mipush_env_type", 1);
                            com.xiaomi.push.service.m.a(this).d(stringExtra8);
                            if (!booleanExtra || "com.xiaomi.xmsf".equals(getPackageName())) {
                                a(byteArrayExtra, stringExtra8);
                                return;
                            }
                            nVar = new br(this, 14, intExtra2, byteArrayExtra, stringExtra8);
                        }
                    } else {
                        if ("com.xiaomi.mipush.SEND_MESSAGE".equals(intent.getAction()) || "com.xiaomi.mipush.UNREGISTER_APP".equals(intent.getAction())) {
                            String stringExtra9 = intent.getStringExtra("mipush_app_package");
                            byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                            boolean booleanExtra2 = intent.getBooleanExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                            if ("com.xiaomi.mipush.UNREGISTER_APP".equals(intent.getAction())) {
                                com.xiaomi.push.service.m.a(this).a(stringExtra9);
                            }
                            a(stringExtra9, byteArrayExtra2, booleanExtra2);
                            return;
                        }
                        if (!at.f4886a.equals(intent.getAction())) {
                            if ("com.xiaomi.mipush.CLEAR_NOTIFICATION".equals(intent.getAction())) {
                                String stringExtra10 = intent.getStringExtra(ap.z);
                                int intExtra3 = intent.getIntExtra(ap.A, -2);
                                if (TextUtils.isEmpty(stringExtra10)) {
                                    return;
                                }
                                if (intExtra3 >= -1) {
                                    z.a(this, stringExtra10, intExtra3);
                                    return;
                                } else {
                                    z.a(this, stringExtra10, intent.getStringExtra(ap.E), intent.getStringExtra(ap.F));
                                    return;
                                }
                            }
                            if ("com.xiaomi.mipush.SET_NOTIFICATION_TYPE".equals(intent.getAction())) {
                                String stringExtra11 = intent.getStringExtra(ap.z);
                                String stringExtra12 = intent.getStringExtra(ap.D);
                                if (intent.hasExtra(ap.B)) {
                                    intExtra = intent.getIntExtra(ap.B, 0);
                                    strB = com.xiaomi.push.ax.b(stringExtra11 + intExtra);
                                    z2 = false;
                                } else {
                                    strB = com.xiaomi.push.ax.b(stringExtra11);
                                    intExtra = 0;
                                }
                                if (!TextUtils.isEmpty(stringExtra11) && TextUtils.equals(stringExtra12, strB)) {
                                    if (z2) {
                                        z.m585b((Context) this, stringExtra11);
                                        return;
                                    } else {
                                        z.b(this, stringExtra11, intExtra);
                                        return;
                                    }
                                }
                                str = "invalid notification for " + stringExtra11;
                                com.xiaomi.channel.commonutils.logger.b.d(str);
                                return;
                            }
                            if ("com.xiaomi.mipush.DISABLE_PUSH".equals(intent.getAction())) {
                                String stringExtra13 = intent.getStringExtra("mipush_app_package");
                                if (!TextUtils.isEmpty(stringExtra13)) {
                                    com.xiaomi.push.service.m.a(this).b(stringExtra13);
                                }
                                if ("com.xiaomi.xmsf".equals(getPackageName())) {
                                    return;
                                }
                                a(19, (Exception) null);
                                e();
                                stopSelf();
                                return;
                            }
                            if ("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE".equals(intent.getAction()) || "com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                                String stringExtra14 = intent.getStringExtra("mipush_app_package");
                                byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
                                String stringExtra15 = intent.getStringExtra("mipush_app_id");
                                String stringExtra16 = intent.getStringExtra("mipush_app_token");
                                if ("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                                    com.xiaomi.push.service.m.a(this).c(stringExtra14);
                                }
                                if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                                    com.xiaomi.push.service.m.a(this).e(stringExtra14);
                                    com.xiaomi.push.service.m.a(this).f(stringExtra14);
                                }
                                if (byteArrayExtra3 == null) {
                                    com.xiaomi.push.service.o.a(this, stringExtra14, byteArrayExtra3, ErrorCode.ERROR_INVALID_PAYLOAD, "null payload");
                                    return;
                                }
                                com.xiaomi.push.service.o.b(stringExtra14, byteArrayExtra3);
                                a(new com.xiaomi.push.service.n(this, stringExtra14, stringExtra15, stringExtra16, byteArrayExtra3));
                                if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction()) && this.f838a == null) {
                                    this.f838a = new e();
                                    registerReceiver(this.f838a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                                    return;
                                }
                                return;
                            }
                            if ("com.xiaomi.mipush.SEND_TINYDATA".equals(intent.getAction())) {
                                String stringExtra17 = intent.getStringExtra("mipush_app_package");
                                byte[] byteArrayExtra4 = intent.getByteArrayExtra("mipush_payload");
                                hk hkVar = new hk();
                                try {
                                    iq.a(hkVar, byteArrayExtra4);
                                    he.a(this).a(hkVar, stringExtra17);
                                    return;
                                } catch (iw e2) {
                                    com.xiaomi.channel.commonutils.logger.b.a(e2);
                                    return;
                                }
                            }
                            if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction())) {
                                com.xiaomi.channel.commonutils.logger.b.m17a("Service called on timer");
                                ew.a(false);
                                if (!m523e()) {
                                    return;
                                }
                            } else {
                                if (!"com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                                    if ("com.xiaomi.mipush.thirdparty".equals(intent.getAction())) {
                                        com.xiaomi.channel.commonutils.logger.b.m17a("on thirdpart push :" + intent.getStringExtra("com.xiaomi.mipush.thirdparty_DESC"));
                                        ew.a(this, intent.getIntExtra("com.xiaomi.mipush.thirdparty_LEVEL", 0));
                                        return;
                                    }
                                    if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                                        d();
                                        return;
                                    }
                                    if ("action_cr_config".equals(intent.getAction())) {
                                        boolean booleanExtra3 = intent.getBooleanExtra("action_cr_event_switch", false);
                                        long longExtra = intent.getLongExtra("action_cr_event_frequency", 86400L);
                                        boolean booleanExtra4 = intent.getBooleanExtra("action_cr_perf_switch", false);
                                        long longExtra2 = intent.getLongExtra("action_cr_perf_frequency", 86400L);
                                        boolean booleanExtra5 = intent.getBooleanExtra("action_cr_event_en", true);
                                        long longExtra3 = intent.getLongExtra("action_cr_max_file_size", Config.DEFAULT_MAX_FILE_LENGTH);
                                        Config configBuild = Config.getBuilder().setEventUploadSwitchOpen(booleanExtra3).setEventUploadFrequency(longExtra).setPerfUploadSwitchOpen(booleanExtra4).setPerfUploadFrequency(longExtra2).setAESKey(com.xiaomi.push.be.a(getApplicationContext())).setEventEncrypted(booleanExtra5).setMaxFileLength(longExtra3).build(getApplicationContext());
                                        if ("com.xiaomi.xmsf".equals(getPackageName()) || longExtra <= 0 || longExtra2 <= 0 || longExtra3 <= 0) {
                                            return;
                                        }
                                        eu.a(getApplicationContext(), configBuild);
                                        return;
                                    }
                                    if (!"action_help_ping".equals(intent.getAction())) {
                                        if ("action_aw_app_logic".equals(intent.getAction())) {
                                            d(intent);
                                            return;
                                        }
                                        return;
                                    }
                                    boolean booleanExtra6 = intent.getBooleanExtra("extra_help_ping_switch", false);
                                    int intExtra4 = intent.getIntExtra("extra_help_ping_frequency", 0);
                                    if (intExtra4 >= 0 && intExtra4 < 30) {
                                        com.xiaomi.channel.commonutils.logger.b.c("aw_ping: frquency need > 30s.");
                                        intExtra4 = 30;
                                    }
                                    if (intExtra4 < 0) {
                                        booleanExtra6 = false;
                                    }
                                    com.xiaomi.channel.commonutils.logger.b.m17a("aw_ping: receive a aw_ping message. switch: " + booleanExtra6 + " frequency: " + intExtra4);
                                    if (!booleanExtra6 || intExtra4 <= 0 || "com.xiaomi.xmsf".equals(getPackageName())) {
                                        return;
                                    }
                                    a(intent, intExtra4);
                                    return;
                                }
                                com.xiaomi.channel.commonutils.logger.b.m17a("Service called on check alive.");
                                if (!m523e()) {
                                    return;
                                }
                            }
                            b(false);
                            return;
                        }
                        String stringExtra18 = intent.getStringExtra("uninstall_pkg_name");
                        if (stringExtra18 == null || TextUtils.isEmpty(stringExtra18.trim())) {
                            return;
                        }
                        try {
                            getPackageManager().getPackageInfo(stringExtra18, 0);
                            z2 = false;
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        if (!"com.xiaomi.channel".equals(stringExtra18) || al.a().m539a("1").isEmpty() || !z2) {
                            SharedPreferences sharedPreferences = getSharedPreferences("pref_registered_pkg_names", 0);
                            String string = sharedPreferences.getString(stringExtra18, null);
                            if (TextUtils.isEmpty(string) || !z2) {
                                return;
                            }
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.remove(stringExtra18);
                            editorEdit.commit();
                            if (z.m586b((Context) this, stringExtra18)) {
                                z.m585b((Context) this, stringExtra18);
                            }
                            z.m580a((Context) this, stringExtra18);
                            if (!m534c() || string == null) {
                                return;
                            }
                            try {
                                w.a(this, w.a(stringExtra18, string));
                                com.xiaomi.channel.commonutils.logger.b.m17a("uninstall " + stringExtra18 + " msg sent");
                                return;
                            } catch (fx e3) {
                                com.xiaomi.channel.commonutils.logger.b.d("Fail to send Message: " + e3.getMessage());
                                a(10, e3);
                                return;
                            }
                        }
                        a("1", 0);
                        str3 = "close the miliao channel as the app is uninstalled.";
                    }
                    com.xiaomi.channel.commonutils.logger.b.m17a(str3);
                    return;
                }
                String stringExtra19 = intent.getStringExtra(ap.r);
                String stringExtra20 = intent.getStringExtra(ap.p);
                if (stringExtra19 == null) {
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.m17a("request reset connection from chid = " + stringExtra19);
                al.b bVarA3 = al.a().a(stringExtra19, stringExtra20);
                if (bVarA3 == null || !bVarA3.h.equals(intent.getStringExtra(ap.v)) || bVarA3.f880a != al.c.binded) {
                    return;
                }
                fm fmVarM527a = m527a();
                if (fmVarM527a != null && fmVarM527a.a(System.currentTimeMillis() - 15000)) {
                    return;
                } else {
                    nVar = new o();
                }
                c(nVar);
                return;
            }
            gd gdVarA2 = a(new gf(intent.getBundleExtra("ext_packet")), intent.getStringExtra(ap.z), intent.getStringExtra(ap.C));
            if (gdVarA2 == null) {
                return;
            } else {
                awVar = new aw(this, ff.a(gdVarA2, alVarA.a(gdVarA2.k(), gdVarA2.m()).h));
            }
        }
        c(awVar);
    }

    private void c(i iVar) {
        this.f842a.a(iVar);
    }

    private void c(boolean z) {
        try {
            if (com.xiaomi.push.t.m591a()) {
                if (!z) {
                    sendBroadcast(new Intent("miui.intent.action.NETWORK_BLOCKED"));
                    return;
                }
                sendBroadcast(new Intent("miui.intent.action.NETWORK_CONNECTED"));
                for (ae aeVar : (ae[]) this.f846a.toArray(new ae[0])) {
                    aeVar.mo560a();
                }
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
        }
    }

    private void d() {
        NetworkInfo activeNetworkInfo;
        try {
            activeNetworkInfo = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("network changed,");
            sb.append("[type: " + activeNetworkInfo.getTypeName() + "[" + activeNetworkInfo.getSubtypeName() + "], state: " + activeNetworkInfo.getState() + "/" + activeNetworkInfo.getDetailedState());
            com.xiaomi.channel.commonutils.logger.b.m17a(sb.toString());
            NetworkInfo.State state = activeNetworkInfo.getState();
            if (state == NetworkInfo.State.SUSPENDED || state == NetworkInfo.State.UNKNOWN) {
                return;
            }
        } else {
            com.xiaomi.channel.commonutils.logger.b.m17a("network changed, no active network");
        }
        if (gy.a() != null) {
            gy.a().m349a();
        }
        gr.m346a((Context) this);
        this.f834a.d();
        if (com.xiaomi.push.as.b(this)) {
            if (m534c() && m523e()) {
                b(false);
            }
            if (!m534c() && !m535d()) {
                this.f842a.a(1);
                a(new d());
            }
            dd.a(this).a();
        } else {
            a(new f(2, null));
        }
        e();
    }

    private void d(Intent intent) {
        int i2;
        try {
            ek.a(getApplicationContext()).a(new ar());
            String stringExtra = intent.getStringExtra("mipush_app_package");
            byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
            if (byteArrayExtra == null) {
                return;
            }
            Cif cif = new Cif();
            iq.a(cif, byteArrayExtra);
            String strB = cif.b();
            Map<String, String> mapM443a = cif.m443a();
            if (mapM443a != null) {
                String str = mapM443a.get("extra_help_aw_info");
                String str2 = mapM443a.get("extra_aw_app_online_cmd");
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                try {
                    i2 = Integer.parseInt(str2);
                } catch (NumberFormatException unused) {
                    i2 = 0;
                }
                if (TextUtils.isEmpty(stringExtra) || TextUtils.isEmpty(strB) || TextUtils.isEmpty(str)) {
                    return;
                }
                ek.a(getApplicationContext()).a(this, str, i2, stringExtra, strB);
            }
        } catch (iw e2) {
            com.xiaomi.channel.commonutils.logger.b.d("aw_logic: translate fail. " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (!m530a()) {
            ew.a();
        } else {
            if (ew.m285a()) {
                return;
            }
            ew.a(true);
        }
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    private boolean m523e() {
        if (System.currentTimeMillis() - this.f831a < com.umeng.commonsdk.proguard.c.d) {
            return false;
        }
        return com.xiaomi.push.as.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        String str;
        fm fmVar = this.f835a;
        if (fmVar == null || !fmVar.m311b()) {
            fm fmVar2 = this.f835a;
            if (fmVar2 == null || !fmVar2.m312c()) {
                this.f836a.b(com.xiaomi.push.as.m102a((Context) this));
                g();
                if (this.f835a == null) {
                    al.a().a(this);
                    c(false);
                    return;
                }
                return;
            }
            str = "try to connect while is connected.";
        } else {
            str = "try to connect while connecting.";
        }
        com.xiaomi.channel.commonutils.logger.b.d(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    public boolean m524f() {
        return "com.xiaomi.xmsf".equals(getPackageName()) && Settings.Secure.getInt(getContentResolver(), "EXTREME_POWER_MODE_ENABLE", 0) == 1;
    }

    private void g() {
        try {
            this.f834a.a(this.f837a, new bj(this));
            this.f834a.e();
            this.f835a = this.f834a;
        } catch (fx e2) {
            com.xiaomi.channel.commonutils.logger.b.a("fail to create Slim connection", e2);
            this.f834a.b(3, e2);
        }
    }

    /* JADX INFO: renamed from: g, reason: collision with other method in class */
    private boolean m525g() {
        return "com.xiaomi.xmsf".equals(getPackageName()) || !com.xiaomi.push.service.m.a(this).m575b(getPackageName());
    }

    private void h() {
        if (Build.VERSION.SDK_INT < 18) {
            startForeground(f4838b, new Notification());
        } else {
            bindService(new Intent(this, (Class<?>) this.f843a), new bk(this), 1);
        }
    }

    /* JADX INFO: renamed from: h, reason: collision with other method in class */
    private boolean m526h() {
        if (TextUtils.equals(getPackageName(), "com.xiaomi.xmsf")) {
            return false;
        }
        return ag.a(this).a(hl.ForegroundServiceSwitch.a(), false);
    }

    private void i() {
        synchronized (this.f845a) {
            this.f845a.clear();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public fm m527a() {
        return this.f835a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public com.xiaomi.push.service.d m528a() {
        return new com.xiaomi.push.service.d();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    void m529a() {
        if (System.currentTimeMillis() - this.f831a >= fs.a() && com.xiaomi.push.as.c(this)) {
            b(true);
        }
    }

    public void a(int i2) {
        this.f842a.a(i2);
    }

    public void a(int i2, Exception exc) {
        StringBuilder sb = new StringBuilder();
        sb.append("disconnect ");
        sb.append(hashCode());
        sb.append(", ");
        fm fmVar = this.f835a;
        sb.append(fmVar == null ? null : Integer.valueOf(fmVar.hashCode()));
        com.xiaomi.channel.commonutils.logger.b.m17a(sb.toString());
        fm fmVar2 = this.f835a;
        if (fmVar2 != null) {
            fmVar2.b(i2, exc);
            this.f835a = null;
        }
        a(7);
        a(4);
        al.a().a(this, i2);
    }

    public void a(ff ffVar) throws fx {
        fm fmVar = this.f835a;
        if (fmVar == null) {
            throw new fx("try send msg while connection is null.");
        }
        fmVar.b(ffVar);
    }

    @Override // com.xiaomi.push.fp
    public void a(fm fmVar) {
        gy.a().a(fmVar);
        c(true);
        this.f840a.m549a();
        Iterator<al.b> it = al.a().m538a().iterator();
        while (it.hasNext()) {
            a(new a(it.next()));
        }
    }

    @Override // com.xiaomi.push.fp
    public void a(fm fmVar, int i2, Exception exc) {
        gy.a().a(fmVar, i2, exc);
        a(false);
    }

    @Override // com.xiaomi.push.fp
    public void a(fm fmVar, Exception exc) {
        gy.a().a(fmVar, exc);
        c(false);
        a(false);
    }

    public void a(i iVar) {
        a(iVar, 0L);
    }

    public void a(i iVar, long j2) {
        try {
            this.f842a.a(iVar, j2);
        } catch (IllegalStateException e2) {
            com.xiaomi.channel.commonutils.logger.b.m17a("can't execute job err = " + e2.getMessage());
        }
    }

    public void a(l lVar) {
        synchronized (this.f845a) {
            this.f845a.add(lVar);
        }
    }

    public void a(al.b bVar) {
        if (bVar != null) {
            long jA = bVar.a();
            com.xiaomi.channel.commonutils.logger.b.m17a("schedule rebind job in " + (jA / 1000));
            a(new a(bVar), jA);
        }
    }

    public void a(String str, String str2, int i2, String str3, String str4) {
        al.b bVarA = al.a().a(str, str2);
        if (bVarA != null) {
            a(new p(bVarA, i2, str4, str3));
        }
        al.a().m543a(str, str2);
    }

    void a(String str, byte[] bArr, boolean z) {
        Collection<al.b> collectionM539a = al.a().m539a("5");
        if (collectionM539a.isEmpty()) {
            if (!z) {
                return;
            }
        } else if (collectionM539a.iterator().next().f880a == al.c.binded) {
            a(new bs(this, 4, str, bArr));
            return;
        } else if (!z) {
            return;
        }
        com.xiaomi.push.service.o.b(str, bArr);
    }

    public void a(boolean z) {
        this.f840a.a(z);
    }

    public void a(byte[] bArr, String str) {
        if (bArr == null) {
            com.xiaomi.push.service.o.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, "null payload");
            com.xiaomi.channel.commonutils.logger.b.m17a("register request without payload");
            return;
        }
        ic icVar = new ic();
        try {
            iq.a(icVar, bArr);
            if (icVar.f632a == hg.Registration) {
                ig igVar = new ig();
                try {
                    iq.a(igVar, icVar.m434a());
                    com.xiaomi.push.service.o.a(icVar.b(), bArr);
                    a(new com.xiaomi.push.service.n(this, icVar.b(), igVar.b(), igVar.c(), bArr));
                    ev.a(getApplicationContext()).a(icVar.b(), "E100003", igVar.a(), 6002, "send a register message to server");
                } catch (iw e2) {
                    com.xiaomi.channel.commonutils.logger.b.a(e2);
                    com.xiaomi.push.service.o.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " data action error.");
                }
            } else {
                com.xiaomi.push.service.o.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " registration action required.");
                com.xiaomi.channel.commonutils.logger.b.m17a("register request with invalid payload");
            }
        } catch (iw e3) {
            com.xiaomi.channel.commonutils.logger.b.a(e3);
            com.xiaomi.push.service.o.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " data container error.");
        }
    }

    public void a(ff[] ffVarArr) throws fx {
        fm fmVar = this.f835a;
        if (fmVar == null) {
            throw new fx("try send msg while connection is null.");
        }
        fmVar.a(ffVarArr);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m530a() {
        return com.xiaomi.push.as.b(this) && al.a().m537a() > 0 && !m533b() && m525g() && !m524f();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m531a(int i2) {
        return this.f842a.m563a(i2);
    }

    public com.xiaomi.push.service.d b() {
        return this.f841a;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    void m532b() {
        Iterator it = new ArrayList(this.f845a).iterator();
        while (it.hasNext()) {
            ((l) it.next()).mo357a();
        }
    }

    @Override // com.xiaomi.push.fp
    public void b(fm fmVar) {
        com.xiaomi.channel.commonutils.logger.b.c("begin to connect...");
        gy.a().b(fmVar);
    }

    public void b(i iVar) {
        this.f842a.a(iVar.f4923a, iVar);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m533b() {
        try {
            Class<?> cls = Class.forName("miui.os.Build");
            return cls.getField("IS_CM_CUSTOMIZATION_TEST").getBoolean(null) || cls.getField("IS_CU_CUSTOMIZATION_TEST").getBoolean(null) || cls.getField("IS_CT_CUSTOMIZATION_TEST").getBoolean(null);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m534c() {
        fm fmVar = this.f835a;
        return fmVar != null && fmVar.m312c();
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m535d() {
        fm fmVar = this.f835a;
        return fmVar != null && fmVar.m311b();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f833a.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        Uri uriFor;
        super.onCreate();
        com.xiaomi.push.t.m590a((Context) this);
        com.xiaomi.push.service.k kVarA = com.xiaomi.push.service.l.a((Context) this);
        if (kVarA != null) {
            com.xiaomi.push.ab.a(kVarA.f4933a);
        }
        this.f833a = new Messenger(new bl(this));
        aq.a(this);
        this.f836a = new bm(this, null, 5222, "xiaomi.com", null);
        this.f836a.a(true);
        this.f834a = new fk(this, this.f836a);
        this.f841a = m528a();
        ew.a(this);
        this.f834a.a(this);
        this.f839a = new ak(this);
        this.f840a = new av(this);
        new com.xiaomi.push.service.e().a();
        gy.m350a().a(this);
        this.f842a = new com.xiaomi.push.service.g("Connection Controller Thread");
        al alVarA = al.a();
        alVarA.b();
        alVarA.a(new bn(this));
        if (m526h()) {
            h();
        }
        he.a(this).a(new com.xiaomi.push.service.i(this), "UPLOADER_PUSH_CHANNEL");
        a(new hb(this));
        a(new g());
        this.f846a.add(bc.a(this));
        if (m525g()) {
            this.f838a = new e();
            registerReceiver(this.f838a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
        if ("com.xiaomi.xmsf".equals(getPackageName()) && (uriFor = Settings.Secure.getUriFor("EXTREME_POWER_MODE_ENABLE")) != null) {
            this.f832a = new bo(this, new Handler(Looper.getMainLooper()));
            try {
                getContentResolver().registerContentObserver(uriFor, false, this.f832a);
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.m17a("register observer err:" + th.getMessage());
            }
        }
        com.xiaomi.channel.commonutils.logger.b.m17a("XMPushService created pid = " + f4838b);
    }

    @Override // android.app.Service
    public void onDestroy() {
        e eVar = this.f838a;
        if (eVar != null) {
            a(eVar);
            this.f838a = null;
        }
        if ("com.xiaomi.xmsf".equals(getPackageName()) && this.f832a != null) {
            try {
                getContentResolver().unregisterContentObserver(this.f832a);
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.m17a("unregister observer err:" + th.getMessage());
            }
        }
        this.f846a.clear();
        this.f842a.m564b();
        a(new bi(this, 2));
        a(new j());
        al.a().b();
        al.a().a(this, 15);
        al.a().m541a();
        this.f834a.b(this);
        ba.a().m558a();
        ew.a();
        i();
        super.onDestroy();
        com.xiaomi.channel.commonutils.logger.b.m17a("Service destroyed");
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i2) {
        h hVar;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (intent == null) {
            com.xiaomi.channel.commonutils.logger.b.d("onStart() with intent NULL");
        } else {
            com.xiaomi.channel.commonutils.logger.b.c(String.format("onStart() with intent.Action = %s, chid = %s, pkg = %s|%s, from-bridge = %s", intent.getAction(), intent.getStringExtra(ap.r), intent.getStringExtra(ap.z), intent.getStringExtra("mipush_app_package"), intent.getStringExtra("ext_is_xmpushservice_bridge")));
        }
        if (intent != null && intent.getAction() != null) {
            if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction()) || "com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                if (this.f842a.m562a()) {
                    com.xiaomi.channel.commonutils.logger.b.d("ERROR, the job controller is blocked.");
                    al.a().a(this, 14);
                    stopSelf();
                } else {
                    hVar = new h(intent);
                    a(hVar);
                }
            } else if (!"com.xiaomi.push.network_status_changed".equalsIgnoreCase(intent.getAction())) {
                hVar = new h(intent);
                a(hVar);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 50) {
            com.xiaomi.channel.commonutils.logger.b.c("[Prefs] spend " + jCurrentTimeMillis2 + " ms, too more times.");
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        onStart(intent, i3);
        return f4837a;
    }
}
