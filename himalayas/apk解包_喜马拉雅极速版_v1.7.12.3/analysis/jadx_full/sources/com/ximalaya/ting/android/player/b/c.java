package com.ximalaya.ting.android.player.b;

import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import com.umeng.commonsdk.proguard.e;
import com.ximalaya.ting.android.opensdk.model.xdcs.CdnConfigModel;
import com.ximalaya.ting.android.player.XMediaplayerJNI;
import com.ximalaya.ting.android.player.m;
import com.ximalaya.ting.android.player.n;
import com.ximalaya.ting.android.player.p;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;
import okhttp3.ac;

/* JADX INFO: loaded from: classes2.dex */
public class c extends Thread {
    long bth;
    long bti;
    private XMediaplayerJNI cTJ;
    private volatile LinkedBlockingQueue<com.ximalaya.ting.android.player.d> cTK;
    private String cUr;
    private volatile boolean cUx;
    private boolean cWV;
    private a cXb;
    private boolean cXc;

    public c(XMediaplayerJNI xMediaplayerJNI, String str, LinkedBlockingQueue<com.ximalaya.ting.android.player.d> linkedBlockingQueue) {
        super("FlvLiveReadThreadForPlayer");
        this.cUx = false;
        this.cWV = true;
        this.cXc = false;
        this.cTJ = xMediaplayerJNI;
        this.cUr = str;
        this.cTK = linkedBlockingQueue;
        this.cUx = false;
        setPriority(10);
    }

    public void fC(boolean z) {
        this.cWV = z;
        a aVar = this.cXb;
        if (aVar != null) {
            aVar.fC(z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x035e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0401 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:168:0x040d A[Catch: all -> 0x04c5, TryCatch #2 {all -> 0x04c5, blocks: (B:166:0x0403, B:168:0x040d, B:170:0x0419, B:171:0x0426, B:172:0x0466, B:174:0x046f, B:180:0x0485, B:182:0x048b, B:184:0x0497, B:186:0x04a3, B:188:0x04b8, B:187:0x04b3), top: B:275:0x0403 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0419 A[Catch: all -> 0x04c5, TryCatch #2 {all -> 0x04c5, blocks: (B:166:0x0403, B:168:0x040d, B:170:0x0419, B:171:0x0426, B:172:0x0466, B:174:0x046f, B:180:0x0485, B:182:0x048b, B:184:0x0497, B:186:0x04a3, B:188:0x04b8, B:187:0x04b3), top: B:275:0x0403 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x046f A[Catch: all -> 0x04c5, TRY_LEAVE, TryCatch #2 {all -> 0x04c5, blocks: (B:166:0x0403, B:168:0x040d, B:170:0x0419, B:171:0x0426, B:172:0x0466, B:174:0x046f, B:180:0x0485, B:182:0x048b, B:184:0x0497, B:186:0x04a3, B:188:0x04b8, B:187:0x04b3), top: B:275:0x0403 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x048b A[Catch: all -> 0x04c5, TryCatch #2 {all -> 0x04c5, blocks: (B:166:0x0403, B:168:0x040d, B:170:0x0419, B:171:0x0426, B:172:0x0466, B:174:0x046f, B:180:0x0485, B:182:0x048b, B:184:0x0497, B:186:0x04a3, B:188:0x04b8, B:187:0x04b3), top: B:275:0x0403 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x04b3 A[Catch: all -> 0x04c5, TryCatch #2 {all -> 0x04c5, blocks: (B:166:0x0403, B:168:0x040d, B:170:0x0419, B:171:0x0426, B:172:0x0466, B:174:0x046f, B:180:0x0485, B:182:0x048b, B:184:0x0497, B:186:0x04a3, B:188:0x04b8, B:187:0x04b3), top: B:275:0x0403 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x04cf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:197:0x04db  */
    /* JADX WARN: Code duplicated, block: B:200:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:203:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:205:0x0507  */
    /* JADX WARN: Code duplicated, block: B:212:0x0519  */
    /* JADX WARN: Code duplicated, block: B:214:0x051e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:224:0x0541 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:254:0x068b  */
    /* JADX WARN: Code duplicated, block: B:261:0x0699  */
    /* JADX WARN: Code duplicated, block: B:263:0x069e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:280:0x050e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x068e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:? A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        com.ximalaya.ting.android.player.a.a aVar;
        boolean z;
        ac acVarA;
        Throwable th;
        boolean z2;
        long jCurrentTimeMillis;
        int i;
        int iADD;
        float f;
        long jCurrentTimeMillis2;
        Process.setThreadPriority(-19);
        if (this.cUx || !n.ma(this.cTJ.getPlayUrl()).equals(n.ma(this.cUr))) {
            return;
        }
        CdnConfigModel cdnConfigModelArh = com.ximalaya.ting.android.player.a.d.arh();
        InputStream inputStreamByteStream = null;
        boolean z3 = false;
        boolean z4 = true;
        if (cdnConfigModelArh == null) {
            aVar = null;
            z = true;
        } else {
            com.ximalaya.ting.android.player.a.a aVar2 = new com.ximalaya.ting.android.player.a.a();
            aVar2.setType("play_flv_live");
            aVar2.mu(UUID.randomUUID().toString());
            aVar = aVar2;
            z = false;
        }
        m.f(XMediaplayerJNI.ckV, "flv start run");
        String host = TextUtils.isEmpty(this.cUr) ? "" : Uri.parse(this.cUr).getHost();
        try {
            acVarA = p.a(new String[]{this.cUr}, null, 3, false, "GET");
        } catch (IOException e) {
            e.printStackTrace();
            acVarA = null;
        }
        long j = 0;
        try {
            if (this.cUx) {
                throw new IOException("Connection timeout flv has stop");
            }
            m.f(XMediaplayerJNI.ckV, "flv getConnectionUseDnsCache return httpUrlConnection");
            if (acVarA == null) {
                throw new IOException("httpUrlConnection is null");
            }
            if (aVar != null) {
                try {
                    jCurrentTimeMillis = System.currentTimeMillis() - 0;
                    try {
                        try {
                            aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                            String string = (acVarA.aCa() == null || acVarA.aCa().aBA() == null) ? null : acVarA.aCa().toString();
                            aVar.mn(string);
                            aVar.setCdnDomain(host);
                            aVar.mo(com.ximalaya.ting.android.player.a.d.co(string));
                            aVar.mt(acVarA.ov("via"));
                        } catch (Throwable th2) {
                            th = th2;
                            z2 = false;
                            f = 0.0f;
                            th = th;
                            inputStreamByteStream = null;
                            if (z) {
                                z4 = z2;
                            } else {
                                z4 = z2;
                            }
                            if (inputStreamByteStream != null) {
                                try {
                                    inputStreamByteStream.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            if (acVarA != null) {
                                acVarA.close();
                            }
                            if (aVar != null) {
                                throw th;
                            }
                            throw th;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        j = jCurrentTimeMillis;
                        i = 0;
                        iADD = 0;
                        f = 0.0f;
                        try {
                            e.printStackTrace();
                            m.f(XMediaplayerJNI.ckV, "flv read BufferItem last exception");
                            com.ximalaya.ting.android.player.d dVar = new com.ximalaya.ting.android.player.d();
                            dVar.cUg = true;
                            dVar.errorCode = iADD;
                            a(dVar);
                            this.cUx = true;
                            if (!z) {
                                try {
                                    if (TextUtils.isEmpty(aVar.arb())) {
                                        jCurrentTimeMillis2 = System.currentTimeMillis() - 0;
                                        if (jCurrentTimeMillis2 != 0) {
                                            f = ((i + 0.0f) / 1024.0f) / ((jCurrentTimeMillis2 + 0.0f) / 1000.0f);
                                        }
                                        aVar.mp(com.ximalaya.ting.android.player.a.d.a(f, true) + "");
                                        aVar.mi(i + "");
                                        aVar.mj(jCurrentTimeMillis2 + "");
                                    }
                                    if (aVar.arg() <= 0.0f) {
                                        jCurrentTimeMillis = System.currentTimeMillis() - 0;
                                        try {
                                            aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                                            j = jCurrentTimeMillis;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            z3 = true;
                                            z2 = true;
                                            if (z || aVar == null) {
                                                z4 = z2;
                                            } else {
                                                if (TextUtils.isEmpty(aVar.arf())) {
                                                    aVar.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar.are())) {
                                                    aVar.ms("");
                                                }
                                                aVar.setTimestamp(System.currentTimeMillis());
                                                if (aVar.aqW() == null || !aVar.aqW().contains("success")) {
                                                    aVar.mk("failed");
                                                }
                                                if (z3) {
                                                    z4 = z2;
                                                } else {
                                                    int netType = cdnConfigModelArh.getNetType();
                                                    if (netType == -1) {
                                                        z4 = z2;
                                                        z = true;
                                                    } else if (netType == 0) {
                                                        this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                        this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                        if (jCurrentTimeMillis > this.bth * 1000) {
                                                            aVar.mr("cdn_connected_too_slow");
                                                            aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false) + "s, connected_time_threshold=" + this.bth + e.ap);
                                                        } else if (this.bti > f) {
                                                            aVar.mr("cdn_download_too_slow");
                                                            aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                        } else {
                                                            z4 = z2;
                                                        }
                                                    } else if (netType == 1) {
                                                        this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                        this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                        this.bth = 0L;
                                                        if (jCurrentTimeMillis > this.bth * 1000) {
                                                            aVar.mr("cdn_connected_too_slow");
                                                            aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false) + "s, connected_time_threshold=" + this.bth + e.ap);
                                                        } else if (this.bti > f) {
                                                            aVar.mr("cdn_download_too_slow");
                                                            aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                        } else {
                                                            z4 = z2;
                                                        }
                                                    } else {
                                                        z4 = z2;
                                                    }
                                                }
                                            }
                                            if (inputStreamByteStream != null) {
                                                inputStreamByteStream.close();
                                            }
                                            if (acVarA != null) {
                                                acVarA.close();
                                            }
                                            if (aVar != null || !z4 || z || TextUtils.isEmpty(aVar.ard()) || TextUtils.isEmpty(aVar.arc())) {
                                                throw th;
                                            }
                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                            throw th;
                                        }
                                    }
                                    if (e.getMessage() == null) {
                                        aVar.mr("cdn_io_exception");
                                    } else {
                                        aVar.mr("cdn_io_exception");
                                    }
                                    aVar.mq(com.ximalaya.ting.android.player.a.d.r(e));
                                    aVar.mk("failed");
                                } catch (Throwable th4) {
                                    th = th4;
                                    jCurrentTimeMillis = j;
                                }
                            }
                            if (!z) {
                                if (TextUtils.isEmpty(aVar.arf())) {
                                    aVar.mt(null);
                                }
                                if (TextUtils.isEmpty(aVar.are())) {
                                    aVar.ms("");
                                }
                                aVar.setTimestamp(System.currentTimeMillis());
                                if (aVar.aqW() != null) {
                                    aVar.mk("failed");
                                } else {
                                    aVar.mk("failed");
                                }
                            }
                            if (inputStreamByteStream != null) {
                                try {
                                    inputStreamByteStream.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            if (acVarA != null) {
                                acVarA.close();
                            }
                            if (aVar != null) {
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            inputStreamByteStream = inputStreamByteStream;
                            jCurrentTimeMillis = j;
                            z3 = false;
                            z2 = false;
                            if (z) {
                                z4 = z2;
                            } else {
                                z4 = z2;
                            }
                            if (inputStreamByteStream != null) {
                                inputStreamByteStream.close();
                            }
                            if (acVarA != null) {
                                acVarA.close();
                            }
                            if (aVar != null) {
                                throw th;
                            }
                            throw th;
                        }
                    }
                } catch (IOException e5) {
                    e = e5;
                } catch (Throwable th6) {
                    th = th6;
                    jCurrentTimeMillis = 0;
                    z2 = false;
                    f = 0.0f;
                    th = th;
                    inputStreamByteStream = null;
                    if (z) {
                        z4 = z2;
                    } else {
                        z4 = z2;
                    }
                    if (inputStreamByteStream != null) {
                        inputStreamByteStream.close();
                    }
                    if (acVarA != null) {
                        acVarA.close();
                    }
                    if (aVar != null) {
                        throw th;
                    }
                    throw th;
                }
            } else {
                jCurrentTimeMillis = 0;
            }
            try {
                try {
                    iADD = acVarA.aDD();
                    if (aVar != null) {
                        try {
                            jCurrentTimeMillis = System.currentTimeMillis() - 0;
                            aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                            aVar.mt(acVarA.ov("via"));
                            aVar.ms(iADD + "");
                        } catch (IOException e6) {
                            e = e6;
                            inputStreamByteStream = null;
                            j = jCurrentTimeMillis;
                            i = 0;
                            f = 0.0f;
                            e.printStackTrace();
                            m.f(XMediaplayerJNI.ckV, "flv read BufferItem last exception");
                            com.ximalaya.ting.android.player.d dVar2 = new com.ximalaya.ting.android.player.d();
                            dVar2.cUg = true;
                            dVar2.errorCode = iADD;
                            a(dVar2);
                            this.cUx = true;
                            if (!z) {
                                if (TextUtils.isEmpty(aVar.arb())) {
                                    jCurrentTimeMillis2 = System.currentTimeMillis() - 0;
                                    if (jCurrentTimeMillis2 != 0) {
                                        f = ((i + 0.0f) / 1024.0f) / ((jCurrentTimeMillis2 + 0.0f) / 1000.0f);
                                    }
                                    aVar.mp(com.ximalaya.ting.android.player.a.d.a(f, true) + "");
                                    aVar.mi(i + "");
                                    aVar.mj(jCurrentTimeMillis2 + "");
                                }
                                if (aVar.arg() <= 0.0f) {
                                    jCurrentTimeMillis = System.currentTimeMillis() - 0;
                                    aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                                    j = jCurrentTimeMillis;
                                }
                                if (e.getMessage() == null) {
                                    aVar.mr("cdn_io_exception");
                                } else {
                                    aVar.mr("cdn_io_exception");
                                }
                                aVar.mq(com.ximalaya.ting.android.player.a.d.r(e));
                                aVar.mk("failed");
                            }
                            if (!z) {
                                if (TextUtils.isEmpty(aVar.arf())) {
                                    aVar.mt(null);
                                }
                                if (TextUtils.isEmpty(aVar.are())) {
                                    aVar.ms("");
                                }
                                aVar.setTimestamp(System.currentTimeMillis());
                                if (aVar.aqW() != null) {
                                    aVar.mk("failed");
                                } else {
                                    aVar.mk("failed");
                                }
                            }
                            if (inputStreamByteStream != null) {
                                inputStreamByteStream.close();
                            }
                            if (acVarA != null) {
                                acVarA.close();
                            }
                            if (aVar != null) {
                            }
                        }
                    }
                    try {
                        m.f(XMediaplayerJNI.ckV, "flv responseCode:" + iADD);
                        if (iADD != 200) {
                            throw new IOException("httpCode" + iADD);
                        }
                        if (acVarA.aDE() != null) {
                            try {
                                inputStreamByteStream = acVarA.aDE().byteStream();
                            } catch (Throwable th7) {
                                th = th7;
                                z3 = false;
                                z2 = false;
                                f = 0.0f;
                                th = th;
                                inputStreamByteStream = null;
                                if (z) {
                                    z4 = z2;
                                } else {
                                    z4 = z2;
                                }
                                if (inputStreamByteStream != null) {
                                    inputStreamByteStream.close();
                                }
                                if (acVarA != null) {
                                    acVarA.close();
                                }
                                if (aVar != null) {
                                    throw th;
                                }
                                throw th;
                            }
                        } else {
                            inputStreamByteStream = null;
                        }
                        try {
                            try {
                                if (inputStreamByteStream == null) {
                                    throw new IOException("response.body().byteStream() is null");
                                }
                                this.cXb = new a(inputStreamByteStream);
                                this.cXb.fC(this.cWV);
                                int i2 = 0;
                                i = 0;
                                while (!this.cUx) {
                                    try {
                                        try {
                                            byte[] bArrMP = this.cXb.mP(i2);
                                            int length = bArrMP.length;
                                            i += length;
                                            com.ximalaya.ting.android.player.d dVar3 = new com.ximalaya.ting.android.player.d();
                                            dVar3.s(bArrMP);
                                            a(dVar3);
                                            m.f(XMediaplayerJNI.ckV, "flv read buf len:" + length);
                                            i2 = length;
                                        } catch (IOException e7) {
                                            e = e7;
                                            j = jCurrentTimeMillis;
                                            i = i;
                                            f = 0.0f;
                                            e.printStackTrace();
                                            m.f(XMediaplayerJNI.ckV, "flv read BufferItem last exception");
                                            com.ximalaya.ting.android.player.d dVar4 = new com.ximalaya.ting.android.player.d();
                                            dVar4.cUg = true;
                                            dVar4.errorCode = iADD;
                                            a(dVar4);
                                            this.cUx = true;
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar.arb())) {
                                                    jCurrentTimeMillis2 = System.currentTimeMillis() - 0;
                                                    if (jCurrentTimeMillis2 != 0) {
                                                        f = ((i + 0.0f) / 1024.0f) / ((jCurrentTimeMillis2 + 0.0f) / 1000.0f);
                                                    }
                                                    aVar.mp(com.ximalaya.ting.android.player.a.d.a(f, true) + "");
                                                    aVar.mi(i + "");
                                                    aVar.mj(jCurrentTimeMillis2 + "");
                                                }
                                                if (aVar.arg() <= 0.0f) {
                                                    jCurrentTimeMillis = System.currentTimeMillis() - 0;
                                                    aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                                                    j = jCurrentTimeMillis;
                                                }
                                                if (e.getMessage() == null) {
                                                    aVar.mr("cdn_io_exception");
                                                } else {
                                                    aVar.mr("cdn_io_exception");
                                                }
                                                aVar.mq(com.ximalaya.ting.android.player.a.d.r(e));
                                                aVar.mk("failed");
                                            }
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar.arf())) {
                                                    aVar.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar.are())) {
                                                    aVar.ms("");
                                                }
                                                aVar.setTimestamp(System.currentTimeMillis());
                                                if (aVar.aqW() != null) {
                                                    aVar.mk("failed");
                                                } else {
                                                    aVar.mk("failed");
                                                }
                                            }
                                            if (inputStreamByteStream != null) {
                                                inputStreamByteStream.close();
                                            }
                                            if (acVarA != null) {
                                                acVarA.close();
                                            }
                                            if (aVar != null) {
                                            }
                                        }
                                    } catch (IOException e8) {
                                        e = e8;
                                        i = i;
                                        j = jCurrentTimeMillis;
                                    }
                                }
                                m.f(XMediaplayerJNI.ckV, "flv read BufferItem last");
                                com.ximalaya.ting.android.player.d dVar5 = new com.ximalaya.ting.android.player.d();
                                dVar5.aqn();
                                a(dVar5);
                                this.cUx = true;
                                if (aVar != null) {
                                    if (i > 0) {
                                        aVar.mk("success");
                                    } else {
                                        aVar.mk("failed");
                                    }
                                    long jCurrentTimeMillis3 = System.currentTimeMillis() - 0;
                                    f = jCurrentTimeMillis3 != 0 ? ((i + 0.0f) / 1024.0f) / ((jCurrentTimeMillis3 + 0.0f) / 1000.0f) : 0.0f;
                                    try {
                                        aVar.mi(i + "");
                                        aVar.mj(jCurrentTimeMillis3 + "");
                                        aVar.mp(com.ximalaya.ting.android.player.a.d.a(f, true) + "");
                                    } catch (IOException e9) {
                                        e = e9;
                                        j = jCurrentTimeMillis;
                                        e.printStackTrace();
                                        m.f(XMediaplayerJNI.ckV, "flv read BufferItem last exception");
                                        com.ximalaya.ting.android.player.d dVar6 = new com.ximalaya.ting.android.player.d();
                                        dVar6.cUg = true;
                                        dVar6.errorCode = iADD;
                                        a(dVar6);
                                        this.cUx = true;
                                        if (!z) {
                                            if (TextUtils.isEmpty(aVar.arb())) {
                                                jCurrentTimeMillis2 = System.currentTimeMillis() - 0;
                                                if (jCurrentTimeMillis2 != 0) {
                                                    f = ((i + 0.0f) / 1024.0f) / ((jCurrentTimeMillis2 + 0.0f) / 1000.0f);
                                                }
                                                aVar.mp(com.ximalaya.ting.android.player.a.d.a(f, true) + "");
                                                aVar.mi(i + "");
                                                aVar.mj(jCurrentTimeMillis2 + "");
                                            }
                                            if (aVar.arg() <= 0.0f) {
                                                jCurrentTimeMillis = System.currentTimeMillis() - 0;
                                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                                                j = jCurrentTimeMillis;
                                            }
                                            if (e.getMessage() == null) {
                                                aVar.mr("cdn_io_exception");
                                            } else {
                                                aVar.mr("cdn_io_exception");
                                            }
                                            aVar.mq(com.ximalaya.ting.android.player.a.d.r(e));
                                            aVar.mk("failed");
                                        }
                                        if (!z) {
                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                aVar.mt(null);
                                            }
                                            if (TextUtils.isEmpty(aVar.are())) {
                                                aVar.ms("");
                                            }
                                            aVar.setTimestamp(System.currentTimeMillis());
                                            if (aVar.aqW() != null) {
                                                aVar.mk("failed");
                                            } else {
                                                aVar.mk("failed");
                                            }
                                        }
                                        if (inputStreamByteStream != null) {
                                            inputStreamByteStream.close();
                                        }
                                        if (acVarA != null) {
                                            acVarA.close();
                                        }
                                        if (aVar != null) {
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        inputStreamByteStream = inputStreamByteStream;
                                        z3 = false;
                                        z2 = false;
                                        if (z) {
                                            z4 = z2;
                                        } else {
                                            z4 = z2;
                                        }
                                        if (inputStreamByteStream != null) {
                                            inputStreamByteStream.close();
                                        }
                                        if (acVarA != null) {
                                            acVarA.close();
                                        }
                                        if (aVar != null) {
                                            throw th;
                                        }
                                        throw th;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                if (z || aVar == null) {
                                    z4 = false;
                                } else {
                                    if (TextUtils.isEmpty(aVar.arf())) {
                                        aVar.mt(null);
                                    }
                                    if (TextUtils.isEmpty(aVar.are())) {
                                        aVar.ms("");
                                    }
                                    aVar.setTimestamp(System.currentTimeMillis());
                                    if (aVar.aqW() == null || !aVar.aqW().contains("success")) {
                                        aVar.mk("failed");
                                    }
                                    int netType2 = cdnConfigModelArh.getNetType();
                                    if (netType2 == -1) {
                                        z4 = false;
                                        z = true;
                                    } else if (netType2 == 0) {
                                        this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                        this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                        if (jCurrentTimeMillis > this.bth * 1000) {
                                            aVar.mr("cdn_connected_too_slow");
                                            aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false) + "s, connected_time_threshold=" + this.bth + e.ap);
                                        } else if (this.bti > f) {
                                            aVar.mr("cdn_download_too_slow");
                                            aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                        } else {
                                            z4 = false;
                                        }
                                    } else if (netType2 == 1) {
                                        this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                        this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                        this.bth = 0L;
                                        if (jCurrentTimeMillis > this.bth * 1000) {
                                            aVar.mr("cdn_connected_too_slow");
                                            aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false) + "s, connected_time_threshold=" + this.bth + e.ap);
                                        } else if (this.bti > f) {
                                            aVar.mr("cdn_download_too_slow");
                                            aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                        } else {
                                            z4 = false;
                                        }
                                    } else {
                                        z4 = false;
                                    }
                                }
                                if (inputStreamByteStream != null) {
                                    try {
                                        inputStreamByteStream.close();
                                    } catch (IOException e10) {
                                        e10.printStackTrace();
                                    }
                                }
                                if (acVarA != null) {
                                    acVarA.close();
                                }
                                if (aVar == null || !z4 || z || TextUtils.isEmpty(aVar.ard()) || TextUtils.isEmpty(aVar.arc())) {
                                    return;
                                }
                                com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                            } catch (IOException e11) {
                                e = e11;
                                j = jCurrentTimeMillis;
                                i = 0;
                                f = 0.0f;
                                e.printStackTrace();
                                m.f(XMediaplayerJNI.ckV, "flv read BufferItem last exception");
                                com.ximalaya.ting.android.player.d dVar7 = new com.ximalaya.ting.android.player.d();
                                dVar7.cUg = true;
                                dVar7.errorCode = iADD;
                                a(dVar7);
                                this.cUx = true;
                                if (!z && aVar != null) {
                                    if (TextUtils.isEmpty(aVar.arb())) {
                                        jCurrentTimeMillis2 = System.currentTimeMillis() - 0;
                                        if (jCurrentTimeMillis2 != 0) {
                                            f = ((i + 0.0f) / 1024.0f) / ((jCurrentTimeMillis2 + 0.0f) / 1000.0f);
                                        }
                                        aVar.mp(com.ximalaya.ting.android.player.a.d.a(f, true) + "");
                                        aVar.mi(i + "");
                                        aVar.mj(jCurrentTimeMillis2 + "");
                                    }
                                    if (aVar.arg() <= 0.0f) {
                                        jCurrentTimeMillis = System.currentTimeMillis() - 0;
                                        aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                                        j = jCurrentTimeMillis;
                                    }
                                    if (e.getMessage() == null && (e.getMessage().contains("ENOSPC") || e.getMessage().contains("EACCES"))) {
                                        aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                        aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                        aVar.mr("system_exception");
                                    } else {
                                        aVar.mr("cdn_io_exception");
                                    }
                                    aVar.mq(com.ximalaya.ting.android.player.a.d.r(e));
                                    aVar.mk("failed");
                                }
                                if (!z && aVar != null) {
                                    if (TextUtils.isEmpty(aVar.arf())) {
                                        aVar.mt(null);
                                    }
                                    if (TextUtils.isEmpty(aVar.are())) {
                                        aVar.ms("");
                                    }
                                    aVar.setTimestamp(System.currentTimeMillis());
                                    if (aVar.aqW() != null || !aVar.aqW().contains("success")) {
                                        aVar.mk("failed");
                                    }
                                }
                                if (inputStreamByteStream != null) {
                                    inputStreamByteStream.close();
                                }
                                if (acVarA != null) {
                                    acVarA.close();
                                }
                                if (aVar != null || z || TextUtils.isEmpty(aVar.ard()) || TextUtils.isEmpty(aVar.arc())) {
                                    return;
                                }
                                com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            inputStreamByteStream = inputStreamByteStream;
                            z3 = false;
                            z2 = false;
                            f = 0.0f;
                            if (z) {
                                z4 = z2;
                            } else {
                                z4 = z2;
                            }
                            if (inputStreamByteStream != null) {
                                inputStreamByteStream.close();
                            }
                            if (acVarA != null) {
                                acVarA.close();
                            }
                            if (aVar != null) {
                                throw th;
                            }
                            throw th;
                        }
                    } catch (IOException e12) {
                        e = e12;
                        j = jCurrentTimeMillis;
                        i = 0;
                        inputStreamByteStream = null;
                    }
                } catch (Throwable th10) {
                    th = th10;
                    inputStreamByteStream = null;
                }
            } catch (IOException e13) {
                e = e13;
                j = jCurrentTimeMillis;
                i = 0;
                inputStreamByteStream = null;
                iADD = 0;
                f = 0.0f;
                e.printStackTrace();
                m.f(XMediaplayerJNI.ckV, "flv read BufferItem last exception");
                com.ximalaya.ting.android.player.d dVar8 = new com.ximalaya.ting.android.player.d();
                dVar8.cUg = true;
                dVar8.errorCode = iADD;
                a(dVar8);
                this.cUx = true;
                if (!z) {
                    if (TextUtils.isEmpty(aVar.arb())) {
                        jCurrentTimeMillis2 = System.currentTimeMillis() - 0;
                        if (jCurrentTimeMillis2 != 0) {
                            f = ((i + 0.0f) / 1024.0f) / ((jCurrentTimeMillis2 + 0.0f) / 1000.0f);
                        }
                        aVar.mp(com.ximalaya.ting.android.player.a.d.a(f, true) + "");
                        aVar.mi(i + "");
                        aVar.mj(jCurrentTimeMillis2 + "");
                    }
                    if (aVar.arg() <= 0.0f) {
                        jCurrentTimeMillis = System.currentTimeMillis() - 0;
                        aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                        j = jCurrentTimeMillis;
                    }
                    if (e.getMessage() == null) {
                        aVar.mr("cdn_io_exception");
                    } else {
                        aVar.mr("cdn_io_exception");
                    }
                    aVar.mq(com.ximalaya.ting.android.player.a.d.r(e));
                    aVar.mk("failed");
                }
                if (!z) {
                    if (TextUtils.isEmpty(aVar.arf())) {
                        aVar.mt(null);
                    }
                    if (TextUtils.isEmpty(aVar.are())) {
                        aVar.ms("");
                    }
                    aVar.setTimestamp(System.currentTimeMillis());
                    if (aVar.aqW() != null) {
                        aVar.mk("failed");
                    } else {
                        aVar.mk("failed");
                    }
                }
                if (inputStreamByteStream != null) {
                    inputStreamByteStream.close();
                }
                if (acVarA != null) {
                    acVarA.close();
                }
                if (aVar != null) {
                }
            }
        } catch (IOException e14) {
            e = e14;
            i = 0;
            inputStreamByteStream = null;
            iADD = 0;
            j = 0;
        } catch (Throwable th11) {
            th = th11;
            inputStreamByteStream = null;
            z3 = false;
            z2 = false;
            jCurrentTimeMillis = 0;
        }
    }

    private void a(com.ximalaya.ting.android.player.d dVar) throws Throwable {
        m.f("dl_hls", "putItem buffItemQueue.size()0:" + this.cTK.size());
        if (this.cTK.remainingCapacity() < 5) {
            this.cXc = true;
        } else {
            this.cXc = false;
        }
        try {
            this.cTK.put(dVar);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        m.f("dl_hls", "putItem buffItemQueue.size()1:" + this.cTK.size());
    }

    public void close() throws Throwable {
        this.cUx = true;
        if (this.cTK != null) {
            this.cTK.clear();
        }
        interrupt();
        m.f(XMediaplayerJNI.ckV, "HlsReadThread hls readData close");
    }

    public boolean aqx() {
        return this.cUx;
    }
}
