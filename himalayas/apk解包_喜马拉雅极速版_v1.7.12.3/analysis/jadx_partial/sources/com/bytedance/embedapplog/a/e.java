package com.bytedance.embedapplog.a;

import android.app.Application;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.collector.Collector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class e implements Handler.Callback, Comparator<com.bytedance.embedapplog.d.a> {
    private static e aDJ;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Application f1208a;
    private a aDK;
    private com.bytedance.embedapplog.b.h aDL;
    private com.bytedance.embedapplog.d.b aDM;
    private com.bytedance.embedapplog.b.i aDN;
    private k aDO;
    private Handler aDP;
    private boolean d;
    private final ArrayList<com.bytedance.embedapplog.d.a> f = new ArrayList<>(32);
    private Handler i;

    public static void a() throws Throwable {
        e eVar = aDJ;
        if (eVar != null) {
            eVar.c(null);
        }
    }

    private e() {
    }

    public static e uv() {
        if (aDJ == null) {
            synchronized (e.class) {
                if (aDJ == null) {
                    aDJ = new e();
                }
            }
        }
        return aDJ;
    }

    public static String c() {
        return uw().f1211a;
    }

    public static k uw() {
        e eVar = aDJ;
        if (eVar != null) {
            return eVar.aDO;
        }
        com.bytedance.embedapplog.util.h.a(null);
        return null;
    }

    public void a(Application application, com.bytedance.embedapplog.b.h hVar, com.bytedance.embedapplog.b.i iVar, com.bytedance.embedapplog.collector.a aVar) {
        this.f1208a = application;
        this.aDM = new com.bytedance.embedapplog.d.b(application, iVar, hVar);
        this.aDL = hVar;
        this.aDN = iVar;
        this.aDO = new k(this.aDN, this.aDL);
        this.f1208a.registerActivityLifecycleCallbacks(aVar);
        HandlerThread handlerThread = new HandlerThread("bd_tracker_w");
        handlerThread.start();
        this.aDP = new Handler(handlerThread.getLooper(), this);
        this.aDP.sendEmptyMessage(1);
        com.bytedance.embedapplog.util.g.a(hVar.l() != 0);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        switch (message.what) {
            case 1:
                com.bytedance.embedapplog.util.h.f1235a = this.aDL.z();
                if (this.aDN.e()) {
                    if (this.aDL.u()) {
                        HandlerThread handlerThread = new HandlerThread("bd_tracker_n");
                        handlerThread.start();
                        this.i = new Handler(handlerThread.getLooper(), this);
                        this.i.sendEmptyMessage(2);
                        if (this.f.size() > 0) {
                            this.aDP.removeMessages(4);
                            this.aDP.sendEmptyMessageDelayed(4, 1000L);
                        }
                        com.bytedance.embedapplog.util.h.d("net|worker start", null);
                    }
                } else {
                    this.aDP.removeMessages(1);
                    this.aDP.sendEmptyMessageDelayed(1, 1000L);
                }
                com.bytedance.embedapplog.b.b.a();
                return true;
            case 2:
                ArrayList<c> arrayList = new ArrayList(4);
                arrayList.add(new i(this.f1208a, this.aDN, this.aDO));
                arrayList.add(new d(this.f1208a, this.aDN, this.aDL));
                arrayList.add(new h(this.f1208a, this.aDN, this.aDM));
                arrayList.add(new j(this.f1208a, this.aDM, this.aDL, this.aDN));
                for (c cVar : arrayList) {
                    long jH = cVar.h();
                    if (jH < 864000000) {
                        this.i.sendMessageDelayed(this.aDP.obtainMessage(6, cVar), jH);
                    }
                }
                f();
                return true;
            case 3:
            default:
                com.bytedance.embedapplog.util.h.a(null);
                return true;
            case 4:
                c(null);
                return true;
            case 5:
                c((String[]) message.obj);
                return true;
            case 6:
                c cVar2 = (c) message.obj;
                if (!cVar2.g()) {
                    long jH2 = cVar2.h();
                    if (jH2 < 864000000) {
                        this.i.sendMessageDelayed(this.aDP.obtainMessage(6, cVar2), jH2);
                    }
                    f();
                }
                return true;
            case 7:
                synchronized (this.f) {
                    this.f.add(k.uy());
                    break;
                }
                c(null);
                return true;
        }
    }

    private void f() {
        if (this.aDL.y()) {
            if (this.aDK == null) {
                this.aDK = new a(this.f1208a, this.aDN, this.aDL);
                this.i.obtainMessage(6, this.aDK).sendToTarget();
                return;
            }
            return;
        }
        a aVar = this.aDK;
        if (aVar != null) {
            aVar.f();
            this.aDK = null;
        }
    }

    public boolean e() {
        this.d = true;
        b bVar = new b(this.f1208a, this.aDN);
        Handler handler = this.i;
        if (handler == null) {
            return false;
        }
        handler.obtainMessage(6, bVar).sendToTarget();
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void c(String[] strArr) throws Throwable {
        ArrayList<com.bytedance.embedapplog.d.a> arrayList;
        synchronized (this.f) {
            arrayList = (ArrayList) this.f.clone();
            this.f.clear();
        }
        int i = 0;
        if (strArr != null) {
            arrayList.ensureCapacity(arrayList.size() + strArr.length);
            for (String str : strArr) {
                arrayList.add(com.bytedance.embedapplog.d.a.aU(str));
            }
        }
        boolean zD = this.aDL.d(arrayList);
        if (arrayList.size() > 0) {
            if (this.aDL.u()) {
                if (zD || arrayList.size() > 100) {
                    Collections.sort(arrayList, this);
                    ArrayList<com.bytedance.embedapplog.d.a> arrayList2 = new ArrayList<>(arrayList.size());
                    boolean zB = false;
                    for (com.bytedance.embedapplog.d.a aVar : arrayList) {
                        if (this.aDO.a(aVar, arrayList2)) {
                            g();
                        }
                        if (aVar instanceof com.bytedance.embedapplog.d.h) {
                            zB = k.b(aVar);
                            i = 1;
                        }
                    }
                    if (i != 0) {
                        if (zB) {
                            this.aDP.removeMessages(7);
                        } else {
                            this.aDP.sendEmptyMessageDelayed(7, this.aDL.uE());
                        }
                    }
                    this.aDM.a(arrayList2);
                    if (this.d || !this.aDO.b() || this.i == null || !AppLog.getAutoActiveState()) {
                        return;
                    }
                    e();
                    return;
                }
                synchronized (this.f) {
                    this.f.addAll(arrayList);
                }
                return;
            }
            Intent intent = new Intent(this.f1208a, (Class<?>) Collector.class);
            int size = arrayList.size();
            String[] strArr2 = new String[size];
            int length = 0;
            while (i < size) {
                strArr2[i] = arrayList.get(i).uM().toString();
                length += strArr2[i].length();
                i++;
            }
            if (length >= 307200) {
                com.bytedance.embedapplog.util.h.a(null);
            }
            intent.putExtra("EMBED_K_DATA", strArr2);
            try {
                this.f1208a.sendBroadcast(intent);
            } catch (Exception e) {
                com.bytedance.embedapplog.util.h.a(e);
            }
        }
    }

    private void g() {
        if (com.bytedance.embedapplog.util.h.f1236b) {
            com.bytedance.embedapplog.util.h.a("packAndSend once, " + this.aDO.f1211a + ", hadUI:" + this.aDO.b(), null);
        }
        Handler handler = this.i;
        if (handler != null) {
            handler.sendMessage(this.aDP.obtainMessage(6, new f(this.f1208a, this.aDN, this.aDM)));
            this.i.sendMessage(this.aDP.obtainMessage(6, new g(this.f1208a, this.aDM, this.aDL, this.aDN)));
        }
    }

    public static void a(com.bytedance.embedapplog.d.a aVar) {
        int size;
        Handler handler;
        e eVar = aDJ;
        if (eVar == null) {
            com.bytedance.embedapplog.util.h.b("Init comes First!", null);
            com.bytedance.embedapplog.b.b.a(aVar);
            return;
        }
        if (aVar.f1223a == 0) {
            com.bytedance.embedapplog.util.h.a(null);
        }
        if (aVar instanceof com.bytedance.embedapplog.d.i) {
            ((com.bytedance.embedapplog.d.i) aVar).i = eVar.aDL.l();
        }
        synchronized (eVar.f) {
            size = eVar.f.size();
            eVar.f.add(aVar);
        }
        if (size % 10 != 0 || (handler = eVar.aDP) == null) {
            return;
        }
        handler.removeMessages(4);
        eVar.aDP.sendEmptyMessageDelayed(4, size == 0 ? 500L : 250L);
    }

    public static void a(String[] strArr) {
        e eVar = aDJ;
        if (eVar == null) {
            com.bytedance.embedapplog.util.h.a(new RuntimeException("Init comes First!"));
        } else {
            eVar.aDP.removeMessages(4);
            eVar.aDP.obtainMessage(5, strArr).sendToTarget();
        }
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(com.bytedance.embedapplog.d.a aVar, com.bytedance.embedapplog.d.a aVar2) {
        long j = aVar.f1223a - aVar2.f1223a;
        if (j < 0) {
            return -1;
        }
        return j > 0 ? 1 : 0;
    }
}
