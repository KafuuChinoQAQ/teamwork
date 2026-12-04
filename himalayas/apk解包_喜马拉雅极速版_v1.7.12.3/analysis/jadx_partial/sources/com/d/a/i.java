package com.d.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.xiaomi.account.openauth.XiaomiOAuthConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
class i {
    final b aZO = new b();
    final ExecutorService aZP;
    final j aZQ;
    final Map<String, com.d.a.c> aZR;
    final Map<Object, com.d.a.a> aZS;
    final Map<Object, com.d.a.a> aZT;
    final Set<Object> aZU;
    final Handler aZV;
    final List<com.d.a.c> aZW;
    final c aZX;
    final boolean aZY;
    boolean aZZ;
    final d aZt;
    final ab aZu;
    final Context context;
    final Handler handler;

    i(Context context, ExecutorService executorService, Handler handler, j jVar, d dVar, ab abVar) {
        this.aZO.start();
        ah.a(this.aZO.getLooper());
        this.context = context;
        this.aZP = executorService;
        this.aZR = new LinkedHashMap();
        this.aZS = new WeakHashMap();
        this.aZT = new WeakHashMap();
        this.aZU = new HashSet();
        this.handler = new a(this.aZO.getLooper(), this);
        this.aZQ = jVar;
        this.aZV = handler;
        this.aZt = dVar;
        this.aZu = abVar;
        this.aZW = new ArrayList(4);
        this.aZZ = ah.bj(this.context);
        this.aZY = ah.M(context, "android.permission.ACCESS_NETWORK_STATE");
        this.aZX = new c(this);
        this.aZX.register();
    }

    void shutdown() {
        ExecutorService executorService = this.aZP;
        if (executorService instanceof w) {
            executorService.shutdown();
        }
        this.aZQ.shutdown();
        this.aZO.quit();
        u.baD.post(new Runnable() { // from class: com.d.a.i.1
            @Override // java.lang.Runnable
            public void run() {
                i.this.aZX.unregister();
            }
        });
    }

    void c(com.d.a.a aVar) {
        Handler handler = this.handler;
        handler.sendMessage(handler.obtainMessage(1, aVar));
    }

    void d(com.d.a.a aVar) {
        Handler handler = this.handler;
        handler.sendMessage(handler.obtainMessage(2, aVar));
    }

    void a(com.d.a.c cVar) {
        Handler handler = this.handler;
        handler.sendMessage(handler.obtainMessage(4, cVar));
    }

    void b(com.d.a.c cVar) {
        Handler handler = this.handler;
        handler.sendMessageDelayed(handler.obtainMessage(5, cVar), 500L);
    }

    void c(com.d.a.c cVar) {
        Handler handler = this.handler;
        handler.sendMessage(handler.obtainMessage(6, cVar));
    }

    void c(NetworkInfo networkInfo) {
        Handler handler = this.handler;
        handler.sendMessage(handler.obtainMessage(9, networkInfo));
    }

    void bp(boolean z) {
        Handler handler = this.handler;
        handler.sendMessage(handler.obtainMessage(10, z ? 1 : 0, 0));
    }

    void e(com.d.a.a aVar) {
        a(aVar, true);
    }

    void a(com.d.a.a aVar, boolean z) {
        if (this.aZU.contains(aVar.getTag())) {
            this.aZT.put(aVar.getTarget(), aVar);
            if (aVar.Bp().baO) {
                ah.f("Dispatcher", "paused", aVar.aZd.BE(), "because tag '" + aVar.getTag() + "' is paused");
                return;
            }
            return;
        }
        com.d.a.c cVar = this.aZR.get(aVar.getKey());
        if (cVar != null) {
            cVar.a(aVar);
            return;
        }
        if (this.aZP.isShutdown()) {
            if (aVar.Bp().baO) {
                ah.f("Dispatcher", "ignored", aVar.aZd.BE(), "because shut down");
                return;
            }
            return;
        }
        com.d.a.c cVarA = com.d.a.c.a(aVar.Bp(), this, this.aZt, this.aZu, aVar);
        cVarA.aZz = this.aZP.submit(cVarA);
        this.aZR.put(aVar.getKey(), cVarA);
        if (z) {
            this.aZS.remove(aVar.getTarget());
        }
        if (aVar.Bp().baO) {
            ah.log("Dispatcher", "enqueued", aVar.aZd.BE());
        }
    }

    void f(com.d.a.a aVar) {
        String key = aVar.getKey();
        com.d.a.c cVar = this.aZR.get(key);
        if (cVar != null) {
            cVar.b(aVar);
            if (cVar.cancel()) {
                this.aZR.remove(key);
                if (aVar.Bp().baO) {
                    ah.log("Dispatcher", "canceled", aVar.Bl().BE());
                }
            }
        }
        if (this.aZU.contains(aVar.getTag())) {
            this.aZT.remove(aVar.getTarget());
            if (aVar.Bp().baO) {
                ah.f("Dispatcher", "canceled", aVar.Bl().BE(), "because paused request got canceled");
            }
        }
        com.d.a.a aVarRemove = this.aZS.remove(aVar.getTarget());
        if (aVarRemove == null || !aVarRemove.Bp().baO) {
            return;
        }
        ah.f("Dispatcher", "canceled", aVarRemove.Bl().BE(), "from replaying");
    }

    void aQ(Object obj) {
        if (this.aZU.add(obj)) {
            Iterator<com.d.a.c> it = this.aZR.values().iterator();
            while (it.hasNext()) {
                com.d.a.c next = it.next();
                boolean z = next.Bp().baO;
                com.d.a.a aVarBw = next.Bw();
                List<com.d.a.a> actions = next.getActions();
                boolean z2 = (actions == null || actions.isEmpty()) ? false : true;
                if (aVarBw != null || z2) {
                    if (aVarBw != null && aVarBw.getTag().equals(obj)) {
                        next.b(aVarBw);
                        this.aZT.put(aVarBw.getTarget(), aVarBw);
                        if (z) {
                            ah.f("Dispatcher", "paused", aVarBw.aZd.BE(), "because tag '" + obj + "' was paused");
                        }
                    }
                    if (z2) {
                        for (int size = actions.size() - 1; size >= 0; size--) {
                            com.d.a.a aVar = actions.get(size);
                            if (aVar.getTag().equals(obj)) {
                                next.b(aVar);
                                this.aZT.put(aVar.getTarget(), aVar);
                                if (z) {
                                    ah.f("Dispatcher", "paused", aVar.aZd.BE(), "because tag '" + obj + "' was paused");
                                }
                            }
                        }
                    }
                    if (next.cancel()) {
                        it.remove();
                        if (z) {
                            ah.f("Dispatcher", "canceled", ah.i(next), "all actions paused");
                        }
                    }
                }
            }
        }
    }

    void aR(Object obj) {
        if (this.aZU.remove(obj)) {
            ArrayList arrayList = null;
            Iterator<com.d.a.a> it = this.aZT.values().iterator();
            while (it.hasNext()) {
                com.d.a.a next = it.next();
                if (next.getTag().equals(obj)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(next);
                    it.remove();
                }
            }
            if (arrayList != null) {
                Handler handler = this.aZV;
                handler.sendMessage(handler.obtainMessage(13, arrayList));
            }
        }
    }

    void d(com.d.a.c cVar) {
        if (cVar.isCancelled()) {
            return;
        }
        boolean z = false;
        if (this.aZP.isShutdown()) {
            a(cVar, false);
            return;
        }
        if (cVar.a(this.aZZ, this.aZY ? ((ConnectivityManager) ah.L(this.context, "connectivity")).getActiveNetworkInfo() : null)) {
            if (cVar.Bp().baO) {
                ah.log("Dispatcher", "retrying", ah.i(cVar));
            }
            if (cVar.getException() instanceof r.a) {
                cVar.aZh |= q.NO_CACHE.index;
            }
            cVar.aZz = this.aZP.submit(cVar);
            return;
        }
        if (this.aZY && cVar.Bt()) {
            z = true;
        }
        a(cVar, z);
        if (z) {
            f(cVar);
        }
    }

    void e(com.d.a.c cVar) {
        if (p.gk(cVar.Bn())) {
            this.aZt.d(cVar.getKey(), cVar.Bu());
        }
        this.aZR.remove(cVar.getKey());
        g(cVar);
        if (cVar.Bp().baO) {
            ah.f("Dispatcher", "batched", ah.i(cVar), "for completion");
        }
    }

    void Bz() {
        ArrayList arrayList = new ArrayList(this.aZW);
        this.aZW.clear();
        Handler handler = this.aZV;
        handler.sendMessage(handler.obtainMessage(8, arrayList));
        x(arrayList);
    }

    void a(com.d.a.c cVar, boolean z) {
        if (cVar.Bp().baO) {
            String strI = ah.i(cVar);
            StringBuilder sb = new StringBuilder();
            sb.append("for error");
            sb.append(z ? " (will replay)" : "");
            ah.f("Dispatcher", "batched", strI, sb.toString());
        }
        this.aZR.remove(cVar.getKey());
        g(cVar);
    }

    void bq(boolean z) {
        this.aZZ = z;
    }

    void d(NetworkInfo networkInfo) {
        ExecutorService executorService = this.aZP;
        if (executorService instanceof w) {
            ((w) executorService).e(networkInfo);
        }
        if (networkInfo == null || !networkInfo.isConnected()) {
            return;
        }
        BA();
    }

    private void BA() {
        if (this.aZS.isEmpty()) {
            return;
        }
        Iterator<com.d.a.a> it = this.aZS.values().iterator();
        while (it.hasNext()) {
            com.d.a.a next = it.next();
            it.remove();
            if (next.Bp().baO) {
                ah.log("Dispatcher", "replaying", next.Bl().BE());
            }
            a(next, false);
        }
    }

    private void f(com.d.a.c cVar) {
        com.d.a.a aVarBw = cVar.Bw();
        if (aVarBw != null) {
            g(aVarBw);
        }
        List<com.d.a.a> actions = cVar.getActions();
        if (actions != null) {
            int size = actions.size();
            for (int i = 0; i < size; i++) {
                g(actions.get(i));
            }
        }
    }

    private void g(com.d.a.a aVar) {
        Object target = aVar.getTarget();
        if (target != null) {
            aVar.aZk = true;
            this.aZS.put(target, aVar);
        }
    }

    private void g(com.d.a.c cVar) {
        if (cVar.isCancelled()) {
            return;
        }
        this.aZW.add(cVar);
        if (this.handler.hasMessages(7)) {
            return;
        }
        this.handler.sendEmptyMessageDelayed(7, 200L);
    }

    private void x(List<com.d.a.c> list) {
        if (list == null || list.isEmpty() || !list.get(0).Bp().baO) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (com.d.a.c cVar : list) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ah.i(cVar));
        }
        ah.log("Dispatcher", "delivered", sb.toString());
    }

    private static class a extends Handler {
        private final i aZs;

        public a(Looper looper, i iVar) {
            super(looper);
            this.aZs = iVar;
        }

        @Override // android.os.Handler
        public void handleMessage(final Message message) {
            switch (message.what) {
                case 1:
                    this.aZs.e((com.d.a.a) message.obj);
                    break;
                case 2:
                    this.aZs.f((com.d.a.a) message.obj);
                    break;
                case 3:
                case 8:
                default:
                    u.baD.post(new Runnable() { // from class: com.d.a.i.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new AssertionError("Unknown handler message received: " + message.what);
                        }
                    });
                    break;
                case 4:
                    this.aZs.e((com.d.a.c) message.obj);
                    break;
                case 5:
                    this.aZs.d((com.d.a.c) message.obj);
                    break;
                case 6:
                    this.aZs.a((com.d.a.c) message.obj, false);
                    break;
                case 7:
                    this.aZs.Bz();
                    break;
                case 9:
                    this.aZs.d((NetworkInfo) message.obj);
                    break;
                case 10:
                    this.aZs.bq(message.arg1 == 1);
                    break;
                case 11:
                    this.aZs.aQ(message.obj);
                    break;
                case 12:
                    this.aZs.aR(message.obj);
                    break;
            }
        }
    }

    static class b extends HandlerThread {
        b() {
            super("Picasso-Dispatcher", 10);
        }
    }

    static class c extends BroadcastReceiver {
        private final i aZs;

        c(i iVar) {
            this.aZs = iVar;
        }

        void register() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
            if (this.aZs.aZY) {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
            this.aZs.context.registerReceiver(this, intentFilter);
        }

        void unregister() {
            this.aZs.context.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if ("android.intent.action.AIRPLANE_MODE".equals(action)) {
                if (intent.hasExtra(XiaomiOAuthConstants.EXTRA_STATE_2)) {
                    this.aZs.bp(intent.getBooleanExtra(XiaomiOAuthConstants.EXTRA_STATE_2, false));
                }
            } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                this.aZs.c(((ConnectivityManager) ah.L(context, "connectivity")).getActiveNetworkInfo());
            }
        }
    }
}
