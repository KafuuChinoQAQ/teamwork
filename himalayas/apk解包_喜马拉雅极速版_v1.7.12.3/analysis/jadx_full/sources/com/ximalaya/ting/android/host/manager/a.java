package com.ximalaya.ting.android.host.manager;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private Map<String, b> bVA;
    private final ScheduledExecutorService bVy;
    private Map<String, CopyOnWriteArrayList<C0224a>> bVz;
    private Handler mHandler;

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.a$a, reason: collision with other inner class name */
    public static class C0224a {
        public Runnable aVv;
        public List<b> bVD = new ArrayList();
        public List<String> bVE = new ArrayList();
        public List<String> bVF = new ArrayList();
        public Runnable bVG;
        public long bVH;
        public String name;
    }

    private static class c {
        static a bVJ = new a();
    }

    public static class b {
        public boolean bVI;
        public String name;
        public boolean sticky;

        public b(String str) {
            this.name = str;
        }

        public b(String str, boolean z, boolean z2) {
            this.name = str;
            this.bVI = z;
            this.sticky = z2;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            if (obj == this) {
                return true;
            }
            return (obj instanceof b) && (str = ((b) obj).name) != null && (str2 = this.name) != null && str.equals(str2);
        }
    }

    public static a Sg() {
        return c.bVJ;
    }

    private a() {
        this.mHandler = new Handler(Looper.getMainLooper());
        this.bVz = new ConcurrentHashMap();
        this.bVA = new ConcurrentHashMap();
        this.bVy = Executors.newScheduledThreadPool(16);
    }

    public void a(b bVar) {
        if (this.bVz.containsKey(bVar.name)) {
            CopyOnWriteArrayList<C0224a> copyOnWriteArrayList = this.bVz.get(bVar.name);
            for (C0224a c0224a : copyOnWriteArrayList) {
                if (c0224a.bVD.contains(bVar)) {
                    c0224a.bVD.remove(bVar);
                }
                a(c0224a);
                if (bVar.bVI) {
                    log("消耗事件，不传递给下一个动作");
                    break;
                }
            }
            if (copyOnWriteArrayList.isEmpty()) {
                this.bVz.remove(bVar.name);
            }
        }
    }

    private void a(final C0224a c0224a) {
        boolean z;
        if (!c0224a.bVD.isEmpty()) {
            Iterator<b> it = c0224a.bVD.iterator();
            while (it.hasNext()) {
                String str = it.next().name + "_done";
                if (this.bVA.containsKey(str)) {
                    log("发现Sticky事件: " + str);
                    it.remove();
                }
            }
        }
        if (c0224a.bVD.isEmpty()) {
            log("动作" + c0224a.name + "的依赖事件全部达成");
            boolean z2 = false;
            if (c0224a.bVE != null && !c0224a.bVE.isEmpty()) {
                log("检查动作" + c0224a.name + "的依赖状态");
                Iterator<String> it2 = c0224a.bVE.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = true;
                        break;
                    }
                    if (this.bVA.get(it2.next()) == null) {
                        log("存在依赖状态");
                        z = false;
                        break;
                    }
                }
            } else {
                z = true;
                break;
            }
            if (c0224a.bVF != null && !c0224a.bVF.isEmpty()) {
                log("检查动作" + c0224a.name + "的禁止状态");
                Iterator<String> it3 = c0224a.bVF.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z2 = true;
                        break;
                    }
                    if (this.bVA.get(it3.next()) != null) {
                        log("动作" + c0224a.name + "被禁止了");
                        break;
                    }
                }
            } else {
                z2 = true;
                break;
            }
            if (z && z2) {
                log("依赖状态全部OK并且没有禁止状态");
                if (c0224a.aVv != null) {
                    this.bVy.schedule(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            a.this.b(c0224a);
                        }
                    }, c0224a.bVH, TimeUnit.MILLISECONDS);
                } else if (c0224a.bVG != null) {
                    this.mHandler.postDelayed(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.a.2
                        @Override // java.lang.Runnable
                        public void run() {
                            a.this.b(c0224a);
                        }
                    }, c0224a.bVH);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(C0224a c0224a) {
        boolean z;
        boolean z2 = false;
        if (c0224a.bVE != null && !c0224a.bVE.isEmpty()) {
            log("检查动作" + c0224a.name + "的依赖状态");
            Iterator<String> it = c0224a.bVE.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                if (this.bVA.get(it.next()) == null) {
                    z = false;
                    break;
                }
            }
        } else {
            z = true;
            break;
        }
        if (c0224a.bVF != null && !c0224a.bVF.isEmpty()) {
            log("检查动作" + c0224a.name + "的禁止状态");
            Iterator<String> it2 = c0224a.bVF.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = true;
                    break;
                }
                if (this.bVA.get(it2.next()) != null) {
                    log("动作" + c0224a.name + "被禁止了");
                    break;
                }
            }
        } else {
            z2 = true;
            break;
        }
        if (z && z2) {
            if (c0224a.bVG != null) {
                c0224a.bVG.run();
            } else if (c0224a.aVv != null) {
                c0224a.aVv.run();
            }
            log("动作" + c0224a.name + "运行并移除");
            c0224a.aVv = null;
            c0224a.bVG = null;
        }
    }

    public void b(b bVar) {
        log("发生事件：" + bVar.name);
        if (bVar.sticky) {
            this.bVA.put(bVar.name + "_done", new b(bVar.name, bVar.bVI, true));
        }
        this.bVA.put(bVar.name, bVar);
        a(bVar);
    }

    public void hq(String str) {
        Iterator<Map.Entry<String, CopyOnWriteArrayList<C0224a>>> it = this.bVz.entrySet().iterator();
        while (it.hasNext()) {
            CopyOnWriteArrayList<C0224a> value = it.next().getValue();
            for (C0224a c0224a : value) {
                if (c0224a.name.equals(str)) {
                    value.remove(c0224a);
                }
            }
        }
    }

    private void log(String str) {
        com.ximalaya.ting.android.xmutil.d.i("EventManager", str);
    }
}
