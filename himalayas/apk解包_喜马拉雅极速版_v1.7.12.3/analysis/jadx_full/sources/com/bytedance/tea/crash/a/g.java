package com.bytedance.tea.crash.a;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import android.util.Printer;
import com.bytedance.tea.crash.e.h;
import com.bytedance.tea.crash.g.j;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g {
    private static HandlerThread aGj = null;
    private static boolean c = false;
    private static boolean d = true;
    private static int e;
    private static List<a> f;
    private static long i;
    private static long k;
    private static long l;
    private static Handler m;
    private static int n;
    private static boolean o;
    private static volatile AtomicLong aGi = new AtomicLong(-1);
    private static long h = 100;
    private static volatile String p = null;
    private static volatile boolean q = false;
    private static int r = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f2359a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f2360b = -1;
    private static int s = -1;
    private static MessageQueue aGk = null;
    private static Field aGl = null;
    private static Field aGm = null;

    static /* synthetic */ int j() {
        int i2 = n;
        n = i2 + 1;
        return i2;
    }

    public static void a(int i2, int i3) {
        if (d) {
            if (i2 > 10) {
                e = i2;
            }
            if (i3 > 10) {
                h = i3;
            }
            f = new ArrayList();
            a();
            a(vd());
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2362b;
        public long c;
        public long d;
        public long e;
        public boolean f;
        public String g;

        public String toString() {
            int i = this.f2362b;
            if (i == 0) {
                return "[[[ IDLE  ]]] cost " + this.c + " tick , mDuration：" + this.d + ",cpuTime:" + this.e;
            }
            if (i == 1) {
                return "[[[ Long IDLE  ]]] cost " + this.c + " tick , mDuration：" + this.d + ",cpuTime:" + this.e;
            }
            if (i == 2) {
                return "[[[  1 msg  ]]] cost " + this.c + " tick , mDuration：" + this.d + ",cpuTime:" + this.e + ", msg:" + this.g;
            }
            if (i == 3) {
                return "[[[ 1 msg + IDLE  ]]] cost " + this.c + " tick , mDuration：" + this.d + ",cpuTime:" + this.e;
            }
            if (i == 4) {
                return "[[[ " + (this.f2361a - 1) + " msgs  ]]] cost less than 1 tick, [[[  last msg ]]] cost more than " + (this.c - 1) + "tick ,, mDuration：" + this.d + "cpuTime:" + this.e + " msg:" + this.g;
            }
            if (i == 5) {
                return "[[[ " + this.f2361a + " msgs ]]] cost less than 1 tick but [[[  IDLE ]]] cost more than" + (this.c - 1) + " ticks, , mDuration：" + this.d + "cpuTime:" + this.e;
            }
            if (i == 6) {
                return "[[[  1 msg  ]]] cost less than 1 tick , but [[[  IDLE ]]] cost more than" + (this.c - 1) + ", , mDuration：" + this.d + "cpuTime:" + this.e;
            }
            if (i == 7) {
                return "[[[ " + this.f2361a + " msgs + IDLE  ]]] cost 1 tick , mDuration：" + this.d + " cost cpuTime:" + this.e;
            }
            if (i == 8) {
                return "[[[ 1 msgs ]]] cost " + this.c + " ticks , mDuration：" + this.d + " cost cpuTime:" + this.e + " msg:" + this.g;
            }
            if (i == 9) {
                return "[[[ " + this.f2361a + " msgs ]]] cost 1 tick , mDuration：" + this.d + " cost cpuTime:" + this.e;
            }
            return "=========   UNKNOW =========  Type:" + this.f2362b + " cost ticks " + this.c + " msgs:" + this.f2361a;
        }
    }

    public static void a() {
        com.bytedance.tea.crash.e.g.a(4L);
        com.bytedance.tea.crash.e.f.vp().b();
        com.bytedance.tea.crash.e.f.vp().b(new Printer() { // from class: com.bytedance.tea.crash.a.g.1
            @Override // android.util.Printer
            public void println(String str) {
                int i2;
                if (g.d) {
                    String unused = g.p = str;
                    if (!g.o) {
                        boolean unused2 = g.o = true;
                        int unused3 = g.r = Process.myTid();
                        g.u();
                    }
                    g.f2359a = g.aGi.get();
                    if (g.f2360b == -1) {
                        return;
                    }
                    long j = g.f2359a - g.f2360b;
                    if (j > 0) {
                        if (j == 1) {
                            if (g.n > 1) {
                                i2 = 7;
                            } else {
                                i2 = g.n == 1 ? 3 : 0;
                            }
                        } else if (g.n > 1) {
                            i2 = 5;
                        } else {
                            i2 = g.n == 1 ? 6 : 1;
                        }
                        long jUC = g.uC();
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        if (!g.q) {
                            g.a(g.vc(), jUC - g.k, jUptimeMillis - g.l, j, i2, g.n, null);
                        }
                        long unused4 = g.k = jUC;
                        long unused5 = g.l = jUptimeMillis;
                        int unused6 = g.n = 1;
                        return;
                    }
                    g.j();
                }
            }
        });
        com.bytedance.tea.crash.e.f.vp().a(new Printer() { // from class: com.bytedance.tea.crash.a.g.2
            @Override // android.util.Printer
            public void println(String str) {
                int i2;
                g.f2360b = g.aGi.get();
                if (g.f2359a <= 0) {
                    return;
                }
                long j = g.f2360b - g.f2359a;
                if (j <= 0) {
                    return;
                }
                long jUC = g.uC();
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (j == 1 && g.n > 1) {
                    i2 = 9;
                } else if (j == 1 && g.n == 1) {
                    i2 = 2;
                } else if (j <= 1 || g.n <= 1) {
                    i2 = (j <= 1 || g.n != 1) ? 0 : 8;
                } else {
                    i2 = 4;
                }
                if (!g.q) {
                    g.a(g.vc(), jUC - g.k, jUptimeMillis - g.l, j, i2, g.n, str);
                }
                long unused = g.k = jUC;
                long unused2 = g.l = jUptimeMillis;
                int unused3 = g.n = 0;
                g.f2359a = -1L;
            }
        });
        k = uC();
        l = SystemClock.uptimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static a vc() {
        int size = f.size();
        int i2 = e;
        if (size == i2) {
            s = (s + 1) % i2;
            return f.get(s);
        }
        a aVar = new a();
        f.add(aVar);
        s++;
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(a aVar, long j, long j2, long j3, int i2, int i3, String str) {
        aVar.e = j;
        aVar.c = j3;
        aVar.d = j2;
        aVar.f = false;
        aVar.f2361a = i3;
        if (str != null) {
            aVar.g = str;
        }
        aVar.f2362b = i2;
    }

    public static JSONArray b() {
        JSONArray jSONArray = new JSONArray();
        List<a> listC = c();
        if (listC == null) {
            return jSONArray;
        }
        int i2 = 0;
        for (a aVar : listC) {
            if (aVar != null) {
                i2++;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("msg", aVar.g);
                    jSONObject.put("cpuDuration", aVar.e);
                    jSONObject.put("duration", aVar.d);
                    jSONObject.put("tick", aVar.c);
                    jSONObject.put("type", aVar.f2362b);
                    jSONObject.put("count", aVar.f2361a);
                    jSONObject.put("id", i2);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    public static List<a> c() {
        if (f == null) {
            return null;
        }
        q = true;
        ArrayList arrayList = new ArrayList();
        if (f.size() == e) {
            for (int i2 = s; i2 < f.size(); i2++) {
                arrayList.add(f.get(i2));
            }
            for (int i3 = 0; i3 < s; i3++) {
                arrayList.add(f.get(i3));
            }
        } else {
            arrayList.addAll(f);
        }
        q = false;
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void u() {
        aGj = h.vt();
        i = SystemClock.uptimeMillis();
        m = new Handler(aGj.getLooper());
        com.bytedance.tea.crash.e.g.a(8L);
        m.postDelayed(new Runnable() { // from class: com.bytedance.tea.crash.a.g.3
            @Override // java.lang.Runnable
            public void run() {
                long j;
                g.aGi.set((SystemClock.uptimeMillis() - g.i) / g.h);
                long jUptimeMillis = (SystemClock.uptimeMillis() - g.i) % g.h;
                if (jUptimeMillis >= 95) {
                    g.aGi.incrementAndGet();
                    j = (g.h << 1) - jUptimeMillis;
                } else {
                    j = g.h - jUptimeMillis;
                }
                g.m.postDelayed(this, j);
            }
        }, h);
    }

    public static MessageQueue vd() {
        if (aGk == null && Looper.getMainLooper() != null) {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper == Looper.myLooper()) {
                aGk = Looper.myQueue();
            } else if (Build.VERSION.SDK_INT >= 23) {
                aGk = mainLooper.getQueue();
            } else {
                try {
                    Field declaredField = mainLooper.getClass().getDeclaredField("mQueue");
                    declaredField.setAccessible(true);
                    aGk = (MessageQueue) declaredField.get(mainLooper);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        return aGk;
    }

    private static Message a(MessageQueue messageQueue) {
        Field field = aGl;
        if (field == null) {
            try {
                aGl = Class.forName("android.os.MessageQueue").getDeclaredField("mMessages");
                aGl.setAccessible(true);
                return (Message) aGl.get(messageQueue);
            } catch (Exception unused) {
                return null;
            }
        }
        try {
            return (Message) field.get(messageQueue);
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static JSONArray g(int i2, long j) {
        MessageQueue messageQueueVd = vd();
        JSONArray jSONArray = new JSONArray();
        if (messageQueueVd == null) {
            return jSONArray;
        }
        synchronized (messageQueueVd) {
            Message messageA = a(messageQueueVd);
            if (messageA == null) {
                return jSONArray;
            }
            int i3 = 0;
            int i4 = 0;
            while (messageA != null && i3 < i2) {
                i3++;
                i4++;
                JSONObject jSONObjectA = a(messageA, j);
                try {
                    jSONObjectA.put("id", i4);
                } catch (JSONException unused) {
                }
                jSONArray.put(jSONObjectA);
                messageA = c(messageA);
            }
            return jSONArray;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long uC() {
        return com.bytedance.tea.crash.e.c.a(r);
    }

    public static JSONObject a(long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(com.coloros.mcssdk.mode.Message.MESSAGE, p);
            jSONObject.put("currentMessageCost", e());
            jSONObject.put("currentMessageCpu", uC() - k);
            jSONObject.put("currentTick", aGi.get());
        } catch (Throwable th) {
            j.a(th);
        }
        return jSONObject;
    }

    private static JSONObject a(Message message, long j) {
        JSONObject jSONObject = new JSONObject();
        if (message == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("when", message.getWhen() - j);
            if (message.getCallback() != null) {
                jSONObject.put("callback", message.getCallback());
            }
            jSONObject.put("what", message.what);
            if (message.getTarget() != null) {
                jSONObject.put("target", message.getTarget());
            } else {
                jSONObject.put("barrier", message.arg1);
            }
            jSONObject.put("arg1", message.arg1);
            jSONObject.put("arg2", message.arg2);
            if (message.obj != null) {
                jSONObject.put("obj", message.obj);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public static long e() {
        if (f2359a < 0) {
            return (SystemClock.uptimeMillis() - i) - (f2360b * h);
        }
        return (SystemClock.uptimeMillis() - i) - (f2359a * h);
    }

    private static Message c(Message message) {
        Field field = aGm;
        if (field == null) {
            try {
                aGm = Class.forName("android.os.Message").getDeclaredField("next");
                aGm.setAccessible(true);
                Message message2 = (Message) aGm.get(message);
                if (c) {
                    Log.i("LooperMonitor", "[getNextMessage] success get next msg :" + message2);
                }
                return message2;
            } catch (Exception unused) {
                return null;
            }
        }
        try {
            return (Message) field.get(message);
        } catch (Exception unused2) {
            return null;
        }
    }
}
