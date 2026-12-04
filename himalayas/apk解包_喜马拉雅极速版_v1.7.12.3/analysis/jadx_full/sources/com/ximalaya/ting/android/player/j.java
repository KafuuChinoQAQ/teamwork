package com.ximalaya.ting.android.player;

import android.os.Process;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
public class j extends Thread {
    private XMediaplayerJNI cTJ;
    private volatile LinkedBlockingQueue<d> cTK;
    public volatile boolean cTZ;
    private volatile int cUA;
    public Object cUB;
    public Object cUC;
    private volatile Object cUD;
    private volatile boolean cUE;
    private String cUr;
    private g cUw;
    private boolean cUx;
    private volatile int cUy;
    private int cUz;

    public j(g gVar, XMediaplayerJNI xMediaplayerJNI, String str, LinkedBlockingQueue<d> linkedBlockingQueue) {
        super("HlsReadThreadForPlayer");
        this.cUx = false;
        this.cUB = new Object();
        this.cUC = new Object();
        this.cTZ = false;
        this.cUD = new Object();
        this.cUw = gVar;
        this.cTJ = xMediaplayerJNI;
        this.cUr = str;
        this.cTK = linkedBlockingQueue;
        this.cUE = true;
        setPriority(10);
    }

    public void a(LinkedBlockingQueue<d> linkedBlockingQueue) {
        synchronized (this.cUD) {
            m.f("dl_hls", "resetIndex bq.size()0:" + linkedBlockingQueue.size());
            this.cUE = true;
            this.cUA = this.cUw.getPlayIndex();
            if (this.cTK != null) {
                this.cTK.clear();
            }
            this.cTK = linkedBlockingQueue;
            m.f("dl_hls", "resetIndex bq.size()1:" + linkedBlockingQueue.size());
        }
    }

    public void aqv() {
        if (this.cTZ) {
            synchronized (this.cUC) {
                this.cTZ = false;
                this.cUC.notify();
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        Process.setThreadPriority(-19);
        this.cUA = this.cUw.getPlayIndex();
        this.cUE = true;
        while (!this.cUx && n.ma(this.cTJ.getPlayUrl()).equals(n.ma(this.cUr))) {
            synchronized (this.cUD) {
                if (this.cUE) {
                    m.f("dl_hls", "resetIndex isResetIndex buffItemQueue.size():" + this.cTK.size());
                    this.cUE = false;
                    this.cUy = this.cUA;
                    this.cUz = this.cUA;
                }
            }
            if (this.cUy >= this.cUw.aqt() && !this.cTJ.aqE().equals(XMediaplayerJNI.a.HLS_FILE) && !this.cUE) {
                break;
            }
            if (this.cUz < this.cUy) {
                this.cUz = this.cUy;
            }
            int i = v.cVu - 3;
            while (this.cUz - this.cUy < i && this.cTK.size() >= 3 && !this.cUx && this.cUz < this.cUw.aqt() && !this.cUE) {
                String strMI = this.cUw.mI(this.cUz);
                try {
                    if (new h(strMI, null).aqo() > 0) {
                        m.f("dl_hls", "url:" + strMI + " downloadIndex:" + this.cUz + "下载并且缓存成功1");
                        this.cUz = this.cUz + 1;
                        this.cTJ.mL(this.cUw.aqa());
                    } else {
                        m.f("dl_hls", "url:" + strMI + " downloadIndex:" + this.cUz + "下载失败error1");
                    }
                    m.f("dl_hls", "getCachePercent percent mDownloadIndex:" + this.cUz);
                } catch (i e) {
                    e.printStackTrace();
                    this.cTJ.h(e.getRet(), 0, e.getMsg());
                }
            }
            if (this.cUx) {
                break;
            }
            if (!this.cUE) {
                String strMI2 = this.cUw.mI(this.cUy);
                m.f("dl_hls", "HlsReadThread downUrl0:" + strMI2 + "    cacheIndex:" + this.cUy + "getPlayUrlsLength:" + this.cUw.aqt());
                if (strMI2 == null) {
                    if (!this.cTJ.aqE().equals(XMediaplayerJNI.a.HLS_FILE)) {
                        break;
                    }
                    synchronized (this.cUC) {
                        this.cTZ = true;
                        try {
                            this.cUC.wait();
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                    }
                } else {
                    d dVar = new d();
                    dVar.setIndex(this.cUy);
                    try {
                        if (new h(strMI2, dVar).aqo() > 0) {
                            a(dVar);
                            m.f("dl_hls", "url:" + strMI2 + " curIndex:" + this.cUy + "下载并且缓存成功2");
                            this.cUy = this.cUy + 1;
                            this.cTJ.mL(this.cUw.aqa());
                        } else {
                            m.f("dl_hls", "url:" + strMI2 + " curIndex:" + this.cUy + "下载并且缓存失败2");
                            break;
                        }
                    } catch (i e3) {
                        e3.printStackTrace();
                        this.cTJ.h(e3.getRet(), 0, e3.getMsg());
                    }
                }
            }
        }
        d dVar2 = new d();
        dVar2.setIndex(this.cUy);
        dVar2.cUg = true;
        a(dVar2);
        this.cUx = true;
        m.f(XMediaplayerJNI.ckV, "HlsReadThread isStop:" + this.cUx + "cacheIndex:" + this.cUy);
    }

    private void a(d dVar) throws Throwable {
        if (!this.cUE) {
            m.f("dl_hls", "putItem url:" + this.cUw.mI(dVar.getIndex()) + " item Index:" + dVar.getIndex());
            StringBuilder sb = new StringBuilder();
            sb.append("putItem buffItemQueue.size()0:");
            sb.append(this.cTK.size());
            m.f("dl_hls", sb.toString());
            try {
                this.cTK.put(dVar);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            m.f("dl_hls", "putItem buffItemQueue.size()1:" + this.cTK.size());
            return;
        }
        m.f("dl_hls", "putItem buffItemQueue.size()2:" + this.cTK.size());
    }

    public int aqw() {
        int i = this.cUz;
        return i == 0 ? this.cUw.getPlayIndex() : i;
    }

    public void close() throws Throwable {
        this.cUx = true;
        if (this.cTK != null) {
            this.cTK.clear();
        }
        m.f(XMediaplayerJNI.ckV, "HlsReadThread hls readData close");
    }

    public boolean aqx() {
        return this.cUx;
    }
}
