package com.vivo.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.vivo.push.b.ab;
import com.vivo.push.sdk.PushMessageCallback;
import com.vivo.push.util.VivoPushException;
import com.ximalaya.ting.android.loginservice.ILoginResultCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f4339a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile p f4340b;
    private Context i;
    private com.vivo.push.util.a k;
    private String l;
    private String m;
    private boolean p;
    private long q;
    private boolean r;
    private int t;
    private long c = -1;
    private long d = -1;
    private long e = -1;
    private long f = -1;
    private long g = -1;
    private long h = -1;
    private boolean j = true;
    private SparseArray<a> n = new SparseArray<>();
    private int o = 0;
    private IPushClientFactory s = new o();

    private p() {
    }

    public static p a() {
        if (f4340b == null) {
            synchronized (f4339a) {
                if (f4340b == null) {
                    f4340b = new p();
                }
            }
        }
        return f4340b;
    }

    protected final void b() throws VivoPushException {
        Context context = this.i;
        if (context != null) {
            com.vivo.push.util.y.c(context);
        }
    }

    public final void a(Context context) {
        if (this.i == null) {
            this.i = context.getApplicationContext();
            this.q = com.vivo.push.util.y.b(context);
            this.p = this.q >= 1230 && com.vivo.push.util.y.e(this.i);
            this.r = com.vivo.push.util.r.b(context, context.getPackageName());
            com.vivo.push.util.v.b().a(this.i);
            a(new com.vivo.push.b.g());
            this.k = new com.vivo.push.util.a();
            this.k.a(context, "com.vivo.push_preferences.appconfig_v1");
            this.l = f();
            this.m = this.k.a("APP_ALIAS");
        }
    }

    public final List<String> c() {
        String strA = this.k.a("APP_TAGS");
        ArrayList arrayList = new ArrayList();
        try {
            if (TextUtils.isEmpty(strA)) {
                return arrayList;
            }
            Iterator<String> itKeys = new JSONObject(strA).keys();
            while (itKeys.hasNext()) {
                arrayList.add(itKeys.next());
            }
        } catch (JSONException unused) {
            this.k.c("APP_TAGS");
            arrayList.clear();
            com.vivo.push.util.o.d("PushClientManager", "getTags error");
        }
        return arrayList;
    }

    public final void a(List<String> list) {
        JSONObject jSONObject;
        try {
            if (list.size() <= 0) {
                return;
            }
            String strA = this.k.a("APP_TAGS");
            if (TextUtils.isEmpty(strA)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(strA);
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                jSONObject.put(it.next(), System.currentTimeMillis());
            }
            String string = jSONObject.toString();
            if (TextUtils.isEmpty(string)) {
                this.k.c("APP_TAGS");
            } else {
                this.k.a("APP_TAGS", string);
            }
        } catch (JSONException e) {
            e.printStackTrace();
            this.k.c("APP_TAGS");
        }
    }

    public final void b(List<String> list) {
        JSONObject jSONObject;
        try {
            if (list.size() <= 0) {
                return;
            }
            String strA = this.k.a("APP_TAGS");
            if (TextUtils.isEmpty(strA)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(strA);
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                jSONObject.remove(it.next());
            }
            String string = jSONObject.toString();
            if (TextUtils.isEmpty(string)) {
                this.k.c("APP_TAGS");
            } else {
                this.k.a("APP_TAGS", string);
            }
        } catch (JSONException e) {
            e.printStackTrace();
            this.k.c("APP_TAGS");
        }
    }

    public final boolean d() {
        Context context = this.i;
        boolean z = false;
        if (context == null) {
            com.vivo.push.util.o.d("PushClientManager", "support:context is null");
            return false;
        }
        this.q = com.vivo.push.util.y.b(context);
        if (this.q >= 1230 && com.vivo.push.util.y.e(this.i)) {
            z = true;
        }
        this.p = z;
        return this.p;
    }

    public final void c(List<String> list) {
        if (list.contains(this.m)) {
            u();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        this.m = null;
        this.k.c("APP_ALIAS");
    }

    public final boolean e() {
        return this.r;
    }

    final String f() {
        String strA = this.k.a("APP_TOKEN");
        if (TextUtils.isEmpty(strA)) {
            return strA;
        }
        Context context = this.i;
        if (!com.vivo.push.util.y.a(context, context.getPackageName(), strA)) {
            return strA;
        }
        this.k.a();
        return null;
    }

    public final void a(String str) {
        this.l = str;
        this.k.a("APP_TOKEN", this.l);
    }

    protected final void a(boolean z) {
        this.j = z;
    }

    public final boolean g() {
        return this.j;
    }

    public final Context h() {
        return this.i;
    }

    final void i() {
        a(new com.vivo.push.b.f());
    }

    final void j() {
        a(new com.vivo.push.b.aa());
    }

    final void a(IPushActionListener iPushActionListener) {
        if (this.i == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
                return;
            }
            return;
        }
        this.l = f();
        if (!TextUtils.isEmpty(this.l)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(0);
                return;
            }
            return;
        }
        if (!a(this.c)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(1002);
                return;
            }
            return;
        }
        this.c = SystemClock.elapsedRealtime();
        String packageName = this.i.getPackageName();
        a aVar = null;
        if (this.i != null) {
            com.vivo.push.b.b bVar = new com.vivo.push.b.b(true, packageName);
            bVar.g();
            bVar.d();
            bVar.e();
            bVar.a(100);
            if (this.r) {
                if (this.p) {
                    aVar = new a(bVar, iPushActionListener);
                    String strA = a(aVar);
                    bVar.b(strA);
                    aVar.a(new r(this, bVar, strA));
                } else if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(101);
                }
            } else {
                a(bVar);
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(0);
                }
            }
        } else if (iPushActionListener != null) {
            iPushActionListener.onStateChanged(102);
        }
        if (aVar == null) {
            return;
        }
        aVar.a(new q(this, aVar));
        aVar.a();
    }

    final void b(IPushActionListener iPushActionListener) {
        if (this.i == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
                return;
            }
            return;
        }
        if ("".equals(this.l)) {
            iPushActionListener.onStateChanged(0);
            return;
        }
        if (!a(this.d)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(1002);
                return;
            }
            return;
        }
        this.d = SystemClock.elapsedRealtime();
        String packageName = this.i.getPackageName();
        a aVar = null;
        if (this.i != null) {
            com.vivo.push.b.b bVar = new com.vivo.push.b.b(false, packageName);
            bVar.d();
            bVar.e();
            bVar.g();
            bVar.a(100);
            if (this.r) {
                if (this.p) {
                    aVar = new a(bVar, iPushActionListener);
                    String strA = a(aVar);
                    bVar.b(strA);
                    aVar.a(new t(this, bVar, strA));
                } else if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(101);
                }
            } else {
                a(bVar);
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(0);
                }
            }
        } else if (iPushActionListener != null) {
            iPushActionListener.onStateChanged(102);
        }
        if (aVar == null) {
            return;
        }
        aVar.a(new s(this));
        aVar.a();
    }

    public final void a(String str, int i, Object... objArr) {
        a aVarC = c(str);
        if (aVarC != null) {
            aVarC.a(i, objArr);
        } else {
            com.vivo.push.util.o.d("PushClientManager", "notifyApp token is null");
        }
    }

    public final void k() {
        this.k.a();
    }

    final void a(String str, String str2) {
        if (this.i == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        com.vivo.push.b.a aVar = new com.vivo.push.b.a(true, str, this.i.getPackageName(), arrayList);
        aVar.a(100);
        a(aVar);
    }

    final void a(String str, IPushActionListener iPushActionListener) {
        if (this.i == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(this.m) && this.m.equals(str)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(0);
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        com.vivo.push.b.a aVar = new com.vivo.push.b.a(true, null, this.i.getPackageName(), arrayList);
        aVar.a(100);
        if (this.r) {
            if (!this.p) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(101);
                    return;
                }
                return;
            }
            if (!a(this.e)) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(1002);
                    return;
                }
                return;
            }
            this.e = SystemClock.elapsedRealtime();
            String strA = a(new a(aVar, iPushActionListener));
            aVar.b(strA);
            if (TextUtils.isEmpty(this.l)) {
                a(strA, 30001);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                a(strA, 30002);
                return;
            } else if (str.length() > 70) {
                a(strA, 30003);
                return;
            } else {
                a(aVar);
                d(strA);
                return;
            }
        }
        a(aVar);
        if (iPushActionListener != null) {
            iPushActionListener.onStateChanged(0);
        }
    }

    private static boolean a(long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        return j == -1 || jElapsedRealtime <= j || jElapsedRealtime >= j + 2000;
    }

    final void b(String str, String str2) {
        if (this.i == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        com.vivo.push.b.a aVar = new com.vivo.push.b.a(false, str, this.i.getPackageName(), arrayList);
        aVar.a(100);
        a(aVar);
    }

    final void b(String str, IPushActionListener iPushActionListener) {
        if (this.i == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(this.m)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(0);
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        com.vivo.push.b.a aVar = new com.vivo.push.b.a(false, null, this.i.getPackageName(), arrayList);
        aVar.a(100);
        if (this.r) {
            if (!this.p) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(101);
                    return;
                }
                return;
            }
            if (!a(this.f)) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(1002);
                    return;
                }
                return;
            }
            this.f = SystemClock.elapsedRealtime();
            String strA = a(new a(aVar, iPushActionListener));
            aVar.b(strA);
            if (TextUtils.isEmpty(this.l)) {
                a(strA, 30001);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                a(strA, 30002);
                return;
            } else if (str.length() > 70) {
                a(strA, 30003);
                return;
            } else {
                a(aVar);
                d(strA);
                return;
            }
        }
        a(aVar);
        if (iPushActionListener != null) {
            iPushActionListener.onStateChanged(0);
        }
    }

    public final String l() {
        return this.m;
    }

    public final void b(String str) {
        this.m = str;
        this.k.a("APP_ALIAS", str);
    }

    public final void a(String str, int i) {
        a aVarC = c(str);
        if (aVarC != null) {
            aVarC.a(i, new Object[0]);
        } else {
            com.vivo.push.util.o.d("PushClientManager", "notifyStatusChanged token is null");
        }
    }

    private synchronized String a(a aVar) {
        int i;
        this.n.put(this.o, aVar);
        i = this.o;
        this.o = i + 1;
        return Integer.toString(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized a c(String str) {
        if (str != null) {
            try {
                int i = Integer.parseInt(str);
                a aVar = this.n.get(i);
                this.n.delete(i);
                return aVar;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    final void m() {
        a(new com.vivo.push.b.z());
    }

    final void a(ArrayList<String> arrayList, IPushActionListener iPushActionListener) {
        Context context = this.i;
        if (context == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
                return;
            }
            return;
        }
        ab abVar = new ab(true, null, context.getPackageName(), arrayList);
        abVar.a(500);
        if (this.r) {
            if (!this.p) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(101);
                    return;
                }
                return;
            }
            if (!a(this.g)) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(1002);
                    return;
                }
                return;
            }
            this.g = SystemClock.elapsedRealtime();
            String strA = a(new a(abVar, iPushActionListener));
            abVar.b(strA);
            if (TextUtils.isEmpty(this.l)) {
                a(strA, 20001);
                return;
            }
            if (arrayList.size() < 0) {
                a(strA, 20002);
                return;
            }
            if (arrayList.size() + c().size() > 500) {
                a(strA, ILoginResultCode.ACCOUNT_NO_BIND_PHONE);
                return;
            }
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next().length() > 70) {
                    a(strA, 20003);
                    return;
                }
            }
            a(abVar);
            d(strA);
            return;
        }
        a(abVar);
        if (iPushActionListener != null) {
            iPushActionListener.onStateChanged(0);
        }
    }

    final void a(String str, ArrayList<String> arrayList) {
        Context context = this.i;
        if (context == null) {
            return;
        }
        ab abVar = new ab(true, str, context.getPackageName(), arrayList);
        abVar.a(500);
        a(abVar);
    }

    final void b(String str, ArrayList<String> arrayList) {
        Context context = this.i;
        if (context == null) {
            return;
        }
        ab abVar = new ab(false, str, context.getPackageName(), arrayList);
        abVar.a(500);
        a(abVar);
    }

    final void b(ArrayList<String> arrayList, IPushActionListener iPushActionListener) {
        Context context = this.i;
        if (context == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
                return;
            }
            return;
        }
        ab abVar = new ab(false, null, context.getPackageName(), arrayList);
        abVar.a(500);
        if (this.r) {
            if (!this.p) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(101);
                    return;
                }
                return;
            }
            if (!a(this.h)) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(1002);
                    return;
                }
                return;
            }
            this.h = SystemClock.elapsedRealtime();
            String strA = a(new a(abVar, iPushActionListener));
            abVar.b(strA);
            if (TextUtils.isEmpty(this.l)) {
                a(strA, 20001);
                return;
            }
            if (arrayList.size() < 0) {
                a(strA, 20002);
                return;
            }
            if (arrayList.size() > 500) {
                a(strA, ILoginResultCode.ACCOUNT_NO_BIND_PHONE);
                return;
            }
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next().length() > 70) {
                    a(strA, 20003);
                    return;
                }
            }
            a(abVar);
            d(strA);
            return;
        }
        a(abVar);
        if (iPushActionListener != null) {
            iPushActionListener.onStateChanged(0);
        }
    }

    public final void a(Intent intent, PushMessageCallback pushMessageCallback) {
        y yVarCreateReceiverCommand = this.s.createReceiverCommand(intent);
        Context context = a().i;
        if (yVarCreateReceiverCommand == null) {
            com.vivo.push.util.o.a("PushClientManager", "sendCommand, null command!");
            if (context != null) {
                com.vivo.push.util.o.c(context, "[执行指令失败]指令空！");
                return;
            }
            return;
        }
        com.vivo.push.c.aa aaVarCreateReceiveTask = this.s.createReceiveTask(yVarCreateReceiverCommand);
        if (aaVarCreateReceiveTask == null) {
            com.vivo.push.util.o.a("PushClientManager", "sendCommand, null command task! pushCommand = " + yVarCreateReceiverCommand);
            if (context != null) {
                com.vivo.push.util.o.c(context, "[执行指令失败]指令" + yVarCreateReceiverCommand + "任务空！");
                return;
            }
            return;
        }
        if (context != null && !(yVarCreateReceiverCommand instanceof com.vivo.push.b.n)) {
            com.vivo.push.util.o.a(context, "[接收指令]" + yVarCreateReceiverCommand);
        }
        aaVarCreateReceiveTask.a(pushMessageCallback);
        w.a((v) aaVarCreateReceiveTask);
    }

    public final void a(y yVar) {
        Context context = a().i;
        if (yVar == null) {
            com.vivo.push.util.o.a("PushClientManager", "sendCommand, null command!");
            if (context != null) {
                com.vivo.push.util.o.c(context, "[执行指令失败]指令空！");
                return;
            }
            return;
        }
        v vVarCreateTask = this.s.createTask(yVar);
        if (vVarCreateTask == null) {
            com.vivo.push.util.o.a("PushClientManager", "sendCommand, null command task! pushCommand = " + yVar);
            if (context != null) {
                com.vivo.push.util.o.c(context, "[执行指令失败]指令" + yVar + "任务空！");
                return;
            }
            return;
        }
        com.vivo.push.util.o.d("PushClientManager", "client--sendCommand, command = " + yVar);
        w.a(vVarCreateTask);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        w.a(new u(this, str));
    }

    public final void n() {
        a(new com.vivo.push.b.d(true));
    }

    public final void o() {
        a(new com.vivo.push.b.d(false));
    }

    public final void b(boolean z) {
        com.vivo.push.util.o.a(z);
        com.vivo.push.b.x xVar = new com.vivo.push.b.x();
        xVar.a(z ? 1 : 0);
        a(xVar);
    }

    public final void a(int i) {
        if (i >= 4 && this.q < 1260) {
            com.vivo.push.util.o.b("PushClientManager", "current push version " + this.q + " is not support this mode");
            return;
        }
        com.vivo.push.util.o.a((i & 1) != 0);
        com.vivo.push.b.x xVar = new com.vivo.push.b.x();
        xVar.a(i);
        a(xVar);
    }

    public final void p() {
        a(new com.vivo.push.b.w());
    }

    public final boolean q() {
        return this.i.getPackageManager().getComponentEnabledSetting(new ComponentName(this.i, "com.vivo.push.sdk.service.PushService")) != 2;
    }

    public final void r() {
        a(new com.vivo.push.b.h());
    }

    public final int s() {
        return this.t;
    }

    public final void b(int i) {
        this.t = i;
    }

    final Map<String, String> t() {
        return com.vivo.push.util.y.f(this.i);
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private IPushActionListener f4341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.vivo.push.b.c f4342b;
        private IPushActionListener c;
        private Runnable d;
        private Object[] e;

        public a(com.vivo.push.b.c cVar, IPushActionListener iPushActionListener) {
            this.f4342b = cVar;
            this.f4341a = iPushActionListener;
        }

        public final void a(int i, Object... objArr) {
            this.e = objArr;
            IPushActionListener iPushActionListener = this.c;
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(i);
            }
            IPushActionListener iPushActionListener2 = this.f4341a;
            if (iPushActionListener2 != null) {
                iPushActionListener2.onStateChanged(i);
            }
        }

        public final void a(Runnable runnable) {
            this.d = runnable;
        }

        public final void a() {
            Runnable runnable = this.d;
            if (runnable == null) {
                com.vivo.push.util.o.a("PushClientManager", "task is null");
            } else {
                runnable.run();
            }
        }

        public final void a(IPushActionListener iPushActionListener) {
            this.c = iPushActionListener;
        }

        public final Object[] b() {
            return this.e;
        }
    }
}
