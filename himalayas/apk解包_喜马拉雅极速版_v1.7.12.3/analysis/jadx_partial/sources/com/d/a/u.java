package com.d.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.widget.ImageView;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class u {
    static final Handler baD = new Handler(Looper.getMainLooper()) { // from class: com.d.a.u.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 3) {
                com.d.a.a aVar = (com.d.a.a) message.obj;
                if (aVar.Bp().baO) {
                    ah.f("Main", "canceled", aVar.aZd.BE(), "target got garbage collected");
                }
                aVar.aZc.aS(aVar.getTarget());
                return;
            }
            int i2 = 0;
            if (i == 8) {
                List list = (List) message.obj;
                int size = list.size();
                while (i2 < size) {
                    com.d.a.c cVar = (com.d.a.c) list.get(i2);
                    cVar.aZc.h(cVar);
                    i2++;
                }
                return;
            }
            if (i == 13) {
                List list2 = (List) message.obj;
                int size2 = list2.size();
                while (i2 < size2) {
                    com.d.a.a aVar2 = (com.d.a.a) list2.get(i2);
                    aVar2.aZc.j(aVar2);
                    i2++;
                }
                return;
            }
            throw new AssertionError("Unknown handler message received: " + message.what);
        }
    };
    static volatile u baE = null;
    final i aZs;
    final com.d.a.d aZt;
    final ab aZu;
    private final c baF;
    private final f baG;
    private final b baH;
    private final List<z> baI;
    final Map<Object, com.d.a.a> baJ;
    final Map<ImageView, h> baK;
    final ReferenceQueue<Object> baL;
    final Bitmap.Config baM;
    boolean baN;
    volatile boolean baO;
    boolean baP;
    final Context context;

    public interface c {
        void a(u uVar, Uri uri, Exception exc);
    }

    public enum e {
        LOW,
        NORMAL,
        HIGH
    }

    public interface f {
        public static final f bbc = new f() { // from class: com.d.a.u.f.1
            @Override // com.d.a.u.f
            public x e(x xVar) {
                return xVar;
            }
        };

        x e(x xVar);
    }

    u(Context context, i iVar, com.d.a.d dVar, c cVar, f fVar, List<z> list, ab abVar, Bitmap.Config config, boolean z, boolean z2) {
        this.context = context;
        this.aZs = iVar;
        this.aZt = dVar;
        this.baF = cVar;
        this.baG = fVar;
        this.baM = config;
        ArrayList arrayList = new ArrayList((list != null ? list.size() : 0) + 7);
        arrayList.add(new aa(context));
        if (list != null) {
            arrayList.addAll(list);
        }
        arrayList.add(new com.d.a.f(context));
        arrayList.add(new o(context));
        arrayList.add(new g(context));
        arrayList.add(new com.d.a.b(context));
        arrayList.add(new k(context));
        arrayList.add(new r(iVar.aZQ, abVar));
        this.baI = Collections.unmodifiableList(arrayList);
        this.aZu = abVar;
        this.baJ = new WeakHashMap();
        this.baK = new WeakHashMap();
        this.baN = z;
        this.baO = z2;
        this.baL = new ReferenceQueue<>();
        this.baH = new b(this.baL, baD);
        this.baH.start();
    }

    public void i(ImageView imageView) {
        if (imageView == null) {
            throw new IllegalArgumentException("view cannot be null.");
        }
        aS(imageView);
    }

    public void a(ad adVar) {
        if (adVar == null) {
            throw new IllegalArgumentException("target cannot be null.");
        }
        aS(adVar);
    }

    public y k(Uri uri) {
        return new y(this, uri, 0);
    }

    public y cV(String str) {
        if (str == null) {
            return new y(this, null, 0);
        }
        if (str.trim().length() == 0) {
            throw new IllegalArgumentException("Path must not be empty.");
        }
        return k(Uri.parse(str));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void shutdown() {
        if (this == baE) {
            throw new UnsupportedOperationException("Default singleton instance cannot be shutdown.");
        }
        if (this.baP) {
            return;
        }
        this.aZt.clear();
        this.baH.shutdown();
        this.aZu.shutdown();
        this.aZs.shutdown();
        Iterator<h> it = this.baK.values().iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        this.baK.clear();
        this.baP = true;
    }

    List<z> BC() {
        return this.baI;
    }

    x e(x xVar) {
        x xVarE = this.baG.e(xVar);
        if (xVarE != null) {
            return xVarE;
        }
        throw new IllegalStateException("Request transformer " + this.baG.getClass().getCanonicalName() + " returned null for " + xVar);
    }

    void a(ImageView imageView, h hVar) {
        if (this.baK.containsKey(imageView)) {
            aS(imageView);
        }
        this.baK.put(imageView, hVar);
    }

    void h(com.d.a.a aVar) {
        Object target = aVar.getTarget();
        if (target != null && this.baJ.get(target) != aVar) {
            aS(target);
            this.baJ.put(target, aVar);
        }
        i(aVar);
    }

    void i(com.d.a.a aVar) {
        this.aZs.c(aVar);
    }

    Bitmap cW(String str) {
        Bitmap bitmapCU = this.aZt.cU(str);
        if (bitmapCU != null) {
            this.aZu.BW();
        } else {
            this.aZu.BX();
        }
        return bitmapCU;
    }

    void h(com.d.a.c cVar) {
        com.d.a.a aVarBw = cVar.Bw();
        List<com.d.a.a> actions = cVar.getActions();
        boolean z = true;
        boolean z2 = (actions == null || actions.isEmpty()) ? false : true;
        if (aVarBw == null && !z2) {
            z = false;
        }
        if (z) {
            Uri uri = cVar.Bv().uri;
            Exception exception = cVar.getException();
            Bitmap bitmapBu = cVar.Bu();
            d dVarBx = cVar.Bx();
            if (aVarBw != null) {
                a(bitmapBu, dVarBx, aVarBw);
            }
            if (z2) {
                int size = actions.size();
                for (int i = 0; i < size; i++) {
                    a(bitmapBu, dVarBx, actions.get(i));
                }
            }
            c cVar2 = this.baF;
            if (cVar2 == null || exception == null) {
                return;
            }
            cVar2.a(this, uri, exception);
        }
    }

    void j(com.d.a.a aVar) {
        Bitmap bitmapCW = p.gj(aVar.aZg) ? cW(aVar.getKey()) : null;
        if (bitmapCW != null) {
            a(bitmapCW, d.MEMORY, aVar);
            if (this.baO) {
                ah.f("Main", "completed", aVar.aZd.BE(), "from " + d.MEMORY);
                return;
            }
            return;
        }
        h(aVar);
        if (this.baO) {
            ah.log("Main", "resumed", aVar.aZd.BE());
        }
    }

    private void a(Bitmap bitmap, d dVar, com.d.a.a aVar) {
        if (aVar.isCancelled()) {
            return;
        }
        if (!aVar.Bm()) {
            this.baJ.remove(aVar.getTarget());
        }
        if (bitmap == null) {
            aVar.error();
            if (this.baO) {
                ah.log("Main", "errored", aVar.aZd.BE());
                return;
            }
            return;
        }
        if (dVar == null) {
            throw new AssertionError("LoadedFrom cannot be null.");
        }
        aVar.a(bitmap, dVar);
        if (this.baO) {
            ah.f("Main", "completed", aVar.aZd.BE(), "from " + dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aS(Object obj) {
        ah.Cc();
        com.d.a.a aVarRemove = this.baJ.remove(obj);
        if (aVarRemove != null) {
            aVarRemove.cancel();
            this.aZs.d(aVarRemove);
        }
        if (obj instanceof ImageView) {
            h hVarRemove = this.baK.remove((ImageView) obj);
            if (hVarRemove != null) {
                hVarRemove.cancel();
            }
        }
    }

    private static class b extends Thread {
        private final ReferenceQueue<Object> baL;
        private final Handler handler;

        b(ReferenceQueue<Object> referenceQueue, Handler handler) {
            this.baL = referenceQueue;
            this.handler = handler;
            setDaemon(true);
            setName("Picasso-refQueue");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    com.d.a.a.C0105a c0105a = (com.d.a.a.C0105a) this.baL.remove(1000L);
                    Message messageObtainMessage = this.handler.obtainMessage();
                    if (c0105a != null) {
                        messageObtainMessage.what = 3;
                        messageObtainMessage.obj = c0105a.aZl;
                        this.handler.sendMessage(messageObtainMessage);
                    } else {
                        messageObtainMessage.recycle();
                    }
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e) {
                    this.handler.post(new Runnable() { // from class: com.d.a.u.b.1
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new RuntimeException(e);
                        }
                    });
                    return;
                }
            }
        }

        void shutdown() {
            interrupt();
        }
    }

    public static class a {
        private ExecutorService aZP;
        private j aZQ;
        private com.d.a.d aZt;
        private c baF;
        private List<z> baI;
        private Bitmap.Config baM;
        private boolean baN;
        private boolean baO;
        private f baQ;
        private final Context context;

        public a(Context context) {
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null.");
            }
            this.context = context.getApplicationContext();
        }

        public a a(j jVar) {
            if (jVar == null) {
                throw new IllegalArgumentException("Downloader must not be null.");
            }
            if (this.aZQ != null) {
                throw new IllegalStateException("Downloader already set.");
            }
            this.aZQ = jVar;
            return this;
        }

        public a a(com.d.a.d dVar) {
            if (dVar == null) {
                throw new IllegalArgumentException("Memory cache must not be null.");
            }
            if (this.aZt != null) {
                throw new IllegalStateException("Memory cache already set.");
            }
            this.aZt = dVar;
            return this;
        }

        public a a(c cVar) {
            if (cVar == null) {
                throw new IllegalArgumentException("Listener must not be null.");
            }
            if (this.baF != null) {
                throw new IllegalStateException("Listener already set.");
            }
            this.baF = cVar;
            return this;
        }

        public u BD() {
            Context context = this.context;
            if (this.aZQ == null) {
                this.aZQ = ah.bg(context);
            }
            if (this.aZt == null) {
                this.aZt = new m(context);
            }
            if (this.aZP == null) {
                this.aZP = new w();
            }
            if (this.baQ == null) {
                this.baQ = f.bbc;
            }
            ab abVar = new ab(this.aZt);
            return new u(context, new i(context, this.aZP, u.baD, this.aZQ, this.aZt, abVar), this.aZt, this.baF, this.baQ, this.baI, abVar, this.baM, this.baN, this.baO);
        }
    }

    public enum d {
        MEMORY(-16711936),
        DISK(-16776961),
        NETWORK(-65536);

        final int baW;

        d(int i) {
            this.baW = i;
        }
    }
}
