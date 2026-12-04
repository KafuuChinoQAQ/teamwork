package com.xiaomi.push.service;

import android.content.Context;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static al f4870a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ConcurrentHashMap<String, HashMap<String, b>> f873a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<a> f872a = new ArrayList();

    public interface a {
        void a();
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public Context f874a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        Messenger f876a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private XMPushService f878a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public d f881a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f882a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public boolean f884a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public String f885b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        c f880a = c.unbind;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4871a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private List<a> f883a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c f4872b = null;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f886b = false;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private XMPushService.b f877a = new XMPushService.b(this);

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        IBinder.DeathRecipient f875a = null;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        final C0183b f879a = new C0183b();

        public interface a {
            void a(c cVar, c cVar2, int i);
        }

        /* JADX INFO: renamed from: com.xiaomi.push.service.al$b$b, reason: collision with other inner class name */
        class C0183b extends XMPushService.i {

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            String f887a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f4874b;

            /* JADX INFO: renamed from: b, reason: collision with other field name */
            String f888b;
            int c;

            public C0183b() {
                super(0);
            }

            public XMPushService.i a(int i, int i2, String str, String str2) {
                this.f4874b = i;
                this.c = i2;
                this.f888b = str2;
                this.f887a = str;
                return this;
            }

            @Override // com.xiaomi.push.service.XMPushService.i
            public String a() {
                return "notify job";
            }

            @Override // com.xiaomi.push.service.XMPushService.i
            /* JADX INFO: renamed from: a */
            public void mo320a() {
                if (b.this.a(this.f4874b, this.c, this.f888b)) {
                    b.this.a(this.f4874b, this.c, this.f887a, this.f888b);
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.b(" ignore notify client :" + b.this.g);
            }
        }

        class c implements IBinder.DeathRecipient {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Messenger f4875a;

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            final b f889a;

            c(b bVar, Messenger messenger) {
                this.f889a = bVar;
                this.f4875a = messenger;
            }

            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                com.xiaomi.channel.commonutils.logger.b.b("peer died, chid = " + this.f889a.g);
                b.this.f878a.a(new an(this, 0), 0L);
                if ("9".equals(this.f889a.g) && "com.xiaomi.xmsf".equals(b.this.f878a.getPackageName())) {
                    b.this.f878a.a(new ao(this, 0), 60000L);
                }
            }
        }

        public b() {
        }

        public b(XMPushService xMPushService) {
            this.f878a = xMPushService;
            a(new am(this));
        }

        public static String a(String str) {
            int iLastIndexOf;
            return (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf("/")) == -1) ? "" : str.substring(iLastIndexOf + 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i, int i2, String str, String str2) {
            c cVar = this.f880a;
            this.f4872b = cVar;
            if (i == 2) {
                this.f881a.a(this.f874a, this, i2);
                return;
            }
            if (i == 3) {
                this.f881a.a(this.f874a, this, str2, str);
                return;
            }
            if (i == 1) {
                boolean z = cVar == c.binded;
                if (!z && "wait".equals(str2)) {
                    this.f4871a++;
                } else if (z) {
                    this.f4871a = 0;
                    if (this.f876a != null) {
                        try {
                            this.f876a.send(Message.obtain(null, 16, this.f878a.f833a));
                        } catch (RemoteException unused) {
                        }
                    }
                }
                this.f881a.a(this.f878a, this, z, i2, str);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(int i, int i2, String str) {
            boolean z;
            StringBuilder sb;
            String str2;
            c cVar = this.f4872b;
            if (cVar == null || !(z = this.f886b)) {
                return true;
            }
            if (cVar == this.f880a) {
                sb = new StringBuilder();
                str2 = " status recovered, don't notify client:";
            } else {
                if (this.f876a != null && z) {
                    com.xiaomi.channel.commonutils.logger.b.b("Peer alive notify status to client:" + this.g);
                    return true;
                }
                sb = new StringBuilder();
                str2 = "peer died, ignore notify ";
            }
            sb.append(str2);
            sb.append(this.g);
            com.xiaomi.channel.commonutils.logger.b.b(sb.toString());
            return false;
        }

        private boolean b(int i, int i2, String str) {
            switch (i) {
                case 1:
                    return (this.f880a == c.binded || !this.f878a.m534c() || i2 == 21 || (i2 == 7 && "wait".equals(str))) ? false : true;
                case 2:
                    return this.f878a.m534c();
                case 3:
                    return !"wait".equals(str);
                default:
                    return false;
            }
        }

        public long a() {
            return (((long) ((Math.random() * 20.0d) - 10.0d)) + ((long) ((this.f4871a + 1) * 15))) * 1000;
        }

        public String a(int i) {
            switch (i) {
                case 1:
                    return "OPEN";
                case 2:
                    return "CLOSE";
                case 3:
                    return "KICK";
                default:
                    return "unknown";
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        void m545a() {
            try {
                Messenger messenger = this.f876a;
                if (messenger != null && this.f875a != null) {
                    messenger.getBinder().unlinkToDeath(this.f875a, 0);
                }
            } catch (Exception unused) {
            }
            this.f4872b = null;
        }

        void a(Messenger messenger) {
            m545a();
            try {
                if (messenger != null) {
                    this.f876a = messenger;
                    this.f886b = true;
                    this.f875a = new c(this, messenger);
                    messenger.getBinder().linkToDeath(this.f875a, 0);
                } else {
                    com.xiaomi.channel.commonutils.logger.b.b("peer linked with old sdk chid = " + this.g);
                }
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.b("peer linkToDeath err: " + e.getMessage());
                this.f876a = null;
                this.f886b = false;
            }
        }

        public void a(a aVar) {
            synchronized (this.f883a) {
                this.f883a.add(aVar);
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        public void a(c cVar, int i, int i2, String str, String str2) {
            boolean z;
            synchronized (this.f883a) {
                Iterator<a> it = this.f883a.iterator();
                while (it.hasNext()) {
                    it.next().a(this.f880a, cVar, i2);
                }
            }
            c cVar2 = this.f880a;
            int i3 = 0;
            if (cVar2 != cVar) {
                com.xiaomi.channel.commonutils.logger.b.m17a(String.format("update the client %7$s status. %1$s->%2$s %3$s %4$s %5$s %6$s", cVar2, cVar, a(i), ap.a(i2), str, str2, this.g));
                this.f880a = cVar;
            }
            if (this.f881a == null) {
                com.xiaomi.channel.commonutils.logger.b.d("status changed while the client dispatcher is missing");
                return;
            }
            if (cVar == c.binding) {
                return;
            }
            if (this.f4872b != null && (z = this.f886b)) {
                i3 = (this.f876a == null || !z) ? 10100 : 1000;
            }
            this.f878a.b(this.f879a);
            if (b(i, i2, str2)) {
                a(i, i2, str, str2);
            } else {
                this.f878a.a(this.f879a.a(i, i2, str, str2), i3);
            }
        }

        public void b(a aVar) {
            synchronized (this.f883a) {
                this.f883a.remove(aVar);
            }
        }
    }

    public enum c {
        unbind,
        binding,
        binded
    }

    private al() {
    }

    public static synchronized al a() {
        if (f4870a == null) {
            f4870a = new al();
        }
        return f4870a;
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("@");
        return iIndexOf > 0 ? str.substring(0, iIndexOf) : str;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized int m537a() {
        return this.f873a.size();
    }

    public synchronized b a(String str, String str2) {
        HashMap<String, b> map = this.f873a.get(str);
        if (map == null) {
            return null;
        }
        return map.get(a(str2));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized ArrayList<b> m538a() {
        ArrayList<b> arrayList;
        arrayList = new ArrayList<>();
        Iterator<HashMap<String, b>> it = this.f873a.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().values());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized Collection<b> m539a(String str) {
        if (this.f873a.containsKey(str)) {
            return ((HashMap) this.f873a.get(str).clone()).values();
        }
        return new ArrayList();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized List<String> m540a(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<HashMap<String, b>> it = this.f873a.values().iterator();
        while (it.hasNext()) {
            for (b bVar : it.next().values()) {
                if (str.equals(bVar.f882a)) {
                    arrayList.add(bVar.g);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m541a() {
        Iterator<b> it = m538a().iterator();
        while (it.hasNext()) {
            it.next().m545a();
        }
        this.f873a.clear();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void a(Context context) {
        Iterator<HashMap<String, b>> it = this.f873a.values().iterator();
        while (it.hasNext()) {
            Iterator<b> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                it2.next().a(c.unbind, 1, 3, (String) null, (String) null);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void a(Context context, int i) {
        Iterator<HashMap<String, b>> it = this.f873a.values().iterator();
        while (it.hasNext()) {
            Iterator<b> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                it2.next().a(c.unbind, 2, i, (String) null, (String) null);
            }
        }
    }

    public synchronized void a(a aVar) {
        this.f872a.add(aVar);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void a(b bVar) {
        HashMap<String, b> map = this.f873a.get(bVar.g);
        if (map == null) {
            map = new HashMap<>();
            this.f873a.put(bVar.g, map);
        }
        map.put(a(bVar.f885b), bVar);
        Iterator<a> it = this.f872a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m542a(String str) {
        HashMap<String, b> map = this.f873a.get(str);
        if (map != null) {
            Iterator<b> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().m545a();
            }
            map.clear();
            this.f873a.remove(str);
        }
        Iterator<a> it2 = this.f872a.iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m543a(String str, String str2) {
        HashMap<String, b> map = this.f873a.get(str);
        if (map != null) {
            b bVar = map.get(a(str2));
            if (bVar != null) {
                bVar.m545a();
            }
            map.remove(a(str2));
            if (map.isEmpty()) {
                this.f873a.remove(str);
            }
        }
        Iterator<a> it = this.f872a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public synchronized void b() {
        this.f872a.clear();
    }
}
