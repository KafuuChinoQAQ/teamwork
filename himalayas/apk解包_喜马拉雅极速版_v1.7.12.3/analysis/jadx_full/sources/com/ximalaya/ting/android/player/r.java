package com.ximalaya.ting.android.player;

import android.os.Process;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
public class r extends Thread {
    private XMediaplayerJNI cTJ;
    private volatile LinkedBlockingQueue<d> cTK;
    private String cTL;
    private volatile int cUA;
    private volatile Object cUD;
    private volatile boolean cUE;
    private e cUP;
    private int cUQ;
    private a cUR;
    private a cUh;
    private volatile boolean cUi;
    private volatile int cUy;
    private int cUz;

    public r(a aVar, int i, LinkedBlockingQueue<d> linkedBlockingQueue, XMediaplayerJNI xMediaplayerJNI) {
        super("ReadThreadForPlayer");
        this.cUy = 0;
        this.cUD = new Object();
        this.cUQ = 0;
        this.cTL = null;
        setPriority(10);
        this.cUh = aVar;
        this.cUA = i;
        this.cTK = linkedBlockingQueue;
        this.cUi = false;
        this.cUE = true;
        this.cTJ = xMediaplayerJNI;
    }

    public void lZ(String str) {
        this.cTL = str;
    }

    public r(a aVar, int i, LinkedBlockingQueue<d> linkedBlockingQueue, XMediaplayerJNI xMediaplayerJNI, String str) {
        super("ReadThreadForPlayer");
        this.cUy = 0;
        this.cUD = new Object();
        this.cUQ = 0;
        this.cTL = null;
        setPriority(10);
        this.cUh = aVar;
        this.cUA = i;
        this.cTK = linkedBlockingQueue;
        this.cUi = false;
        this.cUE = true;
        this.cTJ = xMediaplayerJNI;
        this.cTL = str;
    }

    public a aqD() {
        return this.cUh;
    }

    public int aqa() throws Throwable {
        int iAqT = this.cTJ.aqT() / 65536;
        if (iAqT == 0) {
            iAqT = this.cUh.apX().aqq();
        }
        int i = (int) (((this.cUz - 1) / iAqT) * 100.0f);
        m.f("dl_mp3", "getCachePercent percent:" + i + " mDownloadIndex:" + this.cUz + "getComChunkNum:" + this.cUh.apX().aqq());
        if (i < 0) {
            return 0;
        }
        return i;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        Process.setThreadPriority(-19);
        m.f("dl_mp3", "======================ReadThread run() start");
        while (!this.cUi && n.ma(this.cTJ.getPlayUrl()).equals(n.ma(this.cUh.apX().getUrl()))) {
            try {
                m.f("dl_mp3", "======================ReadThread start while(" + this.cUy + Constants.COLON_SEPARATOR + this.cUh.apX().aqq() + ") stopFlag:" + this.cUi + " curIndex:" + this.cUy);
                f fVarApX = this.cUh.apX();
                if (!fVarApX.isValid()) {
                    throw new Exception("fileDes is InValid");
                }
                synchronized (this.cUD) {
                    m.f("dl_mp3", "resetIndex count6:" + this.cTK.size() + " stopFlag:" + this.cUi + " curIndex:" + this.cUy);
                    if (this.cUE) {
                        this.cUE = false;
                        this.cUy = this.cUA;
                        this.cUz = this.cUA;
                    }
                    m.f("dl_mp3", "resetIndex count7:" + this.cTK.size() + " stopFlag:" + this.cUi + " curIndex:" + this.cUy);
                    StringBuilder sb = new StringBuilder();
                    sb.append("before put last item isResetIndex:");
                    sb.append(this.cUE);
                    m.f("dl_mp3", sb.toString());
                    if (this.cUy >= fVarApX.aqq()) {
                        d dVar = new d();
                        dVar.i(ByteBuffer.allocate(65536));
                        dVar.setIndex(this.cUy);
                        dVar.aqn();
                        m.f("dl_mp3", "putLastChunk stopFlag:" + this.cUi + " curIndex:" + this.cUy + " getComChunkNum" + fVarApX.aqq());
                        try {
                            a(dVar);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        this.cUi = true;
                        m.f("dl_mp3", "put LastChunk and close read thread");
                        break;
                    }
                    if (this.cUz < this.cUy) {
                        this.cUz = this.cUy;
                    }
                    int i = v.cVu - 3;
                    while (this.cUz - this.cUy < i && this.cTK.size() >= 3 && !this.cUi && this.cUz < fVarApX.aqq() && !this.cUE) {
                        if (this.cTL != null && !this.cTL.equals(this.cUh.getUrl())) {
                            if (this.cUR == null) {
                                try {
                                    this.cUR = a.aX(v.cVx, this.cTL);
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                    this.cUR.apX().cUl = false;
                                }
                            }
                            if (this.cUR.apX().isValid() && this.cUQ < 30 && this.cUQ < this.cUR.apX().aqq() && !this.cUi && !this.cUE) {
                                if (!this.cUR.apX().mH(this.cUQ)) {
                                    new e(this.cUR, this.cUQ).aqo();
                                    if (this.cUR.apY() != null) {
                                        this.cUR.b(this.cUQ, this.cUR.apY().array(), 0, this.cUR.apY().array().length);
                                        this.cUR.h(null);
                                        m.f("dl_mp3", "预缓冲 url_0:" + this.cUR.getUrl() + " preLoadIndex:" + this.cUQ + "下载并且缓存成功");
                                    } else {
                                        m.f("dl_mp3", "预缓冲 url_0:" + this.cUR.getUrl() + " preLoadIndex:" + this.cUQ + "失败");
                                    }
                                }
                                if (this.cUQ == 0) {
                                    int iAqq = this.cUR.apX().aqq() - 1;
                                    if (!this.cUR.apX().mH(iAqq)) {
                                        new e(this.cUR, iAqq).aqo();
                                        if (this.cUR.apY() != null) {
                                            this.cUR.b(iAqq, this.cUR.apY().array(), 0, this.cUR.apY().array().length);
                                            this.cUR.h(null);
                                            m.f("dl_mp3", "预缓冲 url_0:" + this.cUR.getUrl() + " lastIndex:" + iAqq + "下载并且缓存成功");
                                        } else {
                                            m.f("dl_mp3", "预缓冲 url_0:" + this.cUR.getUrl() + " lastIndex:" + iAqq + "失败");
                                        }
                                    }
                                }
                                this.cUQ++;
                            }
                        }
                        boolean zMH = this.cUh.apX().mH(this.cUz);
                        this.cTJ.mL(aqa());
                        if (!zMH) {
                            if (new e(this.cUh, this.cUz).aqo() == 200) {
                                throw new IOException();
                            }
                            if (this.cUh.apY() != null) {
                                this.cUh.b(this.cUz, this.cUh.apY().array(), 0, this.cUh.apY().array().length);
                                this.cUh.h(null);
                                m.f("dl_mp3", "url:" + this.cUh.getUrl() + " downloadIndex:" + this.cUz + "下载并且缓存成功");
                                this.cUz = this.cUz + 1;
                            } else {
                                m.f("dl_mp3", "url:" + this.cUh.getUrl() + " downloadIndex:" + this.cUz + "下载失败error");
                                break;
                            }
                        } else {
                            this.cUz++;
                        }
                        m.f("dl_mp3", "getCachePercent percent mDownloadIndex0:" + this.cUz);
                    }
                    if (this.cUi) {
                        m.f("dl_mp3", "fileDesc not Valid stopFlag:" + this.cUi + " curIndex:" + this.cUy);
                        break;
                    }
                    if (this.cUE) {
                        m.f("dl_mp3", "fileDesc not Valid stopFlag:" + this.cUi + " curIndex:" + this.cUy + " isResetIndex:" + this.cUE);
                    } else {
                        this.cTJ.mL(aqa());
                        m.f("dl_mp3", "开始获取分段数据：url:" + this.cUh.getUrl() + " curIndex:" + this.cUy);
                        if (!this.cUh.apX().mH(this.cUy)) {
                            m.f("dl_mp3", "url:" + this.cUh.getUrl() + " curIndex:" + this.cUy + "缓存命中失败");
                            e eVar = new e(this.cUh, this.cUy);
                            this.cUP = eVar;
                            if (eVar.aqo() == 200) {
                                throw new IOException();
                            }
                            if (this.cUh.apY() != null) {
                                d dVar2 = new d();
                                dVar2.i(this.cUh.apY());
                                dVar2.setIndex(this.cUy);
                                a(dVar2);
                                this.cUh.b(this.cUy, this.cUh.apY().array(), 0, this.cUh.apY().array().length);
                                this.cUh.h(null);
                                m.f("dl_mp3", "url:" + this.cUh.getUrl() + " curIndex:" + this.cUy + "下载并且缓存成功");
                                this.cUy = this.cUy + 1;
                            } else {
                                String str = "url:" + this.cUh.getUrl() + " curIndex:" + this.cUy + "下载失败error";
                                m.f("dl_mp3", str);
                                throw new IOException(str);
                            }
                        } else {
                            m.f("dl_mp3", "url:" + this.cUh.getUrl() + " curIndex:" + this.cUy + "缓存命中成功");
                            d dVarMJ = mJ(this.cUy);
                            if (dVarMJ != null) {
                                m.f("dl_mp3", "url:" + this.cUh.getUrl() + " curIndex:" + this.cUy + "缓存获取成功");
                                a(dVarMJ);
                                this.cUy = this.cUy + 1;
                            } else {
                                String str2 = "url:" + this.cUh.getUrl() + " curIndex:" + this.cUy + "缓存获取失败error";
                                m.f("dl_mp3", str2);
                                e eVar2 = new e(this.cUh, this.cUy);
                                this.cUP = eVar2;
                                eVar2.aqo();
                                if (this.cUh.apY() != null) {
                                    d dVar3 = new d();
                                    dVar3.i(this.cUh.apY());
                                    dVar3.setIndex(this.cUy);
                                    a(dVar3);
                                    this.cUh.h(null);
                                    this.cUy++;
                                } else {
                                    throw new IOException(str2 + " and Download fail");
                                }
                            }
                        }
                        m.f("dl_mp3", "结束获取分段数据：url:" + this.cUh.getUrl() + " curIndex:" + this.cUy);
                        m.f("dl_mp3", "======================ReadThread end while(" + this.cUy + Constants.COLON_SEPARATOR + this.cUh.apX().aqq() + ") stopFlag:" + this.cUi + " curIndex:" + this.cUy);
                    }
                }
            } catch (Exception e3) {
                m.f("dl_mp3", "ReadThread Exception:" + e3.getMessage());
            }
        }
        d dVar4 = new d();
        dVar4.cUg = true;
        m.f("dl_mp3", "exception0 buffItemQueue.size:" + this.cTK.size());
        try {
            this.cTK.put(dVar4);
        } catch (InterruptedException e4) {
            e4.printStackTrace();
        }
        m.f("dl_mp3", "exception1 buffItemQueue.size:" + this.cTK.size());
        m.f("dl_mp3", "exception2 stopFlag:" + this.cUi + " curIndex:" + this.cUy);
        this.cUi = true;
        m.f("dl_mp3", "======================ReadThread run() end");
    }

    private void a(d dVar) throws Throwable {
        if (!this.cUE) {
            m.f("dl_mp3", "putItem url:" + this.cUh.getUrl() + " item Index:" + dVar.getIndex());
            StringBuilder sb = new StringBuilder();
            sb.append("resetIndex count3 putItem:");
            sb.append(this.cTK.size());
            m.f("dl_mp3", sb.toString());
            this.cTK.put(dVar);
            m.f("dl_mp3", "resetIndex count4 putItem:" + this.cTK.size());
            return;
        }
        m.f("dl_mp3", "resetIndex count5:" + this.cTK.size());
    }

    private d mJ(int i) throws Throwable {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(65536);
        try {
            if (this.cUh.a(i, 65536, byteBufferAllocate.array(), 0) != 65536) {
                return null;
            }
            d dVar = new d();
            dVar.i(byteBufferAllocate);
            dVar.setIndex(i);
            return dVar;
        } catch (IOException unused) {
            return null;
        }
    }

    public void close() throws Throwable {
        m.f(XMediaplayerJNI.ckV, "mReadThread close" + toString());
        this.cUi = true;
        this.cTK.clear();
        e eVar = this.cUP;
        if (eVar != null) {
            eVar.close();
        }
        this.cTJ = null;
    }

    public boolean isClosed() {
        return this.cUi;
    }
}
