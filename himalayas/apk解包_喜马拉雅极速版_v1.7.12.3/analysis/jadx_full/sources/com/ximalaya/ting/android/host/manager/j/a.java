package com.ximalaya.ting.android.host.manager.j;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.bugly.Bugly;
import com.ximalaya.ting.android.downloadservice.base.BaseDownloadTask;
import com.ximalaya.ting.android.downloadservice.base.IDownloadProvider;
import com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager;
import com.ximalaya.ting.android.framework.g.k;
import com.ximalaya.ting.android.framework.g.u;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.opensdk.httputil.Config;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.util.m;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements IDownloadProvider {
    public static int caR = 10;
    protected BaseDownloadTask caS;
    protected IDownloadTaskManager caT;
    protected com.ximalaya.ting.android.framework.c.f caV;
    protected RandomAccessFile caW;
    protected long caX;
    protected long caY;
    protected long caZ;
    protected String cbb;
    public Context context;
    protected long endTime;
    protected long startTime;
    protected Track track;
    protected int caU = 8192;
    protected long cba = 0;
    protected long baf = 0;
    protected int responseCode = 0;
    public int count = 0;
    protected List<com.ximalaya.ting.android.opensdk.model.xdcs.d> bPM = new ArrayList();
    private int cbc = 0;

    protected abstract boolean VA();

    protected abstract String VB();

    protected abstract HttpURLConnection a(Config config, String str, boolean z, String str2, Map<String, String> map, String str3) throws Exception;

    protected abstract void b(BufferedInputStream bufferedInputStream) throws Exception;

    protected abstract void t(Track track);

    public a(IDownloadTaskManager iDownloadTaskManager, BaseDownloadTask baseDownloadTask) {
        this.caT = iDownloadTaskManager;
        this.caS = baseDownloadTask;
        this.context = iDownloadTaskManager.getDownloadService().getContext();
        this.track = baseDownloadTask.getTrack();
    }

    protected void Vs() {
        this.cba = 0L;
        this.count = 0;
        this.responseCode = 0;
        this.baf = 0L;
        this.endTime = 0L;
        this.bPM.clear();
        this.caV = new com.ximalaya.ting.android.framework.c.f();
        this.startTime = System.currentTimeMillis();
        this.caX = new Random().nextLong();
        this.caY = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:239:0x0403 A[Catch: all -> 0x0486, TryCatch #28 {all -> 0x0486, blocks: (B:205:0x039d, B:220:0x03cd, B:237:0x03ff, B:239:0x0403, B:241:0x040b, B:243:0x0413, B:244:0x041e, B:265:0x0455), top: B:322:0x0111 }] */
    /* JADX WARN: Code duplicated, block: B:244:0x041e A[Catch: all -> 0x0486, TRY_LEAVE, TryCatch #28 {all -> 0x0486, blocks: (B:205:0x039d, B:220:0x03cd, B:237:0x03ff, B:239:0x0403, B:241:0x040b, B:243:0x0413, B:244:0x041e, B:265:0x0455), top: B:322:0x0111 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x0433  */
    /* JADX WARN: Code duplicated, block: B:255:0x0447 A[Catch: IOException -> 0x0480, TRY_ENTER, TRY_LEAVE, TryCatch #17 {IOException -> 0x0480, blocks: (B:216:0x03c4, B:231:0x03f4, B:255:0x0447, B:276:0x047c, B:163:0x034f), top: B:314:0x0111 }] */
    /* JADX WARN: Code duplicated, block: B:268:0x0468  */
    /* JADX WARN: Code duplicated, block: B:276:0x047c A[Catch: IOException -> 0x0480, TRY_ENTER, TRY_LEAVE, TryCatch #17 {IOException -> 0x0480, blocks: (B:216:0x03c4, B:231:0x03f4, B:255:0x0447, B:276:0x047c, B:163:0x034f), top: B:314:0x0111 }] */
    /* JADX WARN: Code duplicated, block: B:285:0x048f  */
    /* JADX WARN: Code duplicated, block: B:299:0x046f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x043a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:0x04a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x0496 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadProvider
    public void run() throws Throwable {
        HttpURLConnection httpURLConnectionA;
        BufferedInputStream bufferedInputStream;
        Throwable th;
        RandomAccessFile randomAccessFile;
        Throwable th2;
        BufferedInputStream bufferedInputStream2;
        IOException iOException;
        BufferedInputStream bufferedInputStream3;
        Throwable th3;
        BufferedInputStream bufferedInputStream4;
        Throwable th4;
        BufferedInputStream bufferedInputStream5;
        RandomAccessFile randomAccessFile2;
        RandomAccessFile randomAccessFile3;
        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW;
        if (this.caS.getDownloadStatus() != 1 && this.caS.getDownloadStatus() != 0) {
            return;
        }
        Vs();
        this.caS.setDownloadStatus(1);
        IDownloadTaskManager iDownloadTaskManager = this.caT;
        BaseDownloadTask baseDownloadTask = this.caS;
        iDownloadTaskManager.setCurrentExecutingTask(baseDownloadTask);
        if (this.track == null || !Vt()) {
            return;
        }
        t(this.track);
        if (!s(this.track)) {
            return;
        }
        this.caZ = this.caS.getDownloadTotalSize();
        if (com.ximalaya.ting.android.downloadservice.d.c(this.track) < 0) {
            com.ximalaya.ting.android.framework.g.g.fz("保存出错");
            Vv();
            return;
        }
        Object obj = baseDownloadTask;
        if (this.track.isPaid()) {
            Class<d> cls = d.class;
            obj = cls;
            if (getClass() == cls) {
                BaseDownloadTask baseDownloadTask2 = this.caS;
                baseDownloadTask2.setDownloadProvider(new b(this.caT, baseDownloadTask2));
                this.caS.getDownloadProvider().run();
                return;
            }
        }
        Object obj2 = obj;
        if (!this.track.isPaid()) {
            Class<b> cls2 = b.class;
            obj2 = cls2;
            if (getClass() == cls2) {
                obj2 = cls2;
                if (!this.track.isAntiLeech()) {
                    BaseDownloadTask baseDownloadTask3 = this.caS;
                    baseDownloadTask3.setDownloadProvider(new d(this.caT, baseDownloadTask3));
                    this.caS.getDownloadProvider().run();
                    return;
                }
            }
        }
        if (!VA()) {
            return;
        }
        if (!this.caS.isRunning()) {
            Vw();
            return;
        }
        if (!Vu() || !checkDiskSize() || Vy()) {
            return;
        }
        com.ximalaya.ting.android.downloadservice.d.d(this.track);
        if (TextUtils.isEmpty(this.caS.getDownloadedFileSavePath())) {
            this.caV.M("exceptionStr=downloadSaveFilePath is null" + this.track.toString(), "cdn_unknown_exception");
            Vv();
            return;
        }
        if (!this.caS.isRunning()) {
            Vw();
            return;
        }
        try {
            try {
                try {
                    this.caV.btf = System.currentTimeMillis();
                    this.caT.getDownloadService().dispatchDownloadEvent(5, this.caS);
                    com.ximalaya.ting.android.downloadservice.d.d(this.track);
                    Config configWF = ((this.track == null || this.track.getType() != 5) && (aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW()) != null) ? aVarAkW.WF() : null;
                    String strCl = com.sina.util.dnscache.g.cl(this.caS.getDownloadUrl());
                    httpURLConnectionA = a(configWF, strCl);
                    try {
                        if (httpURLConnectionA == null && httpURLConnectionA == null) {
                            Vv();
                            this.caV.M("exceptionStr=httpUrlConnection is null ;track =" + this.track.toString(), "cdn_unknown_exception");
                            this.caT.setCurrentExecutingTask(null);
                            if (httpURLConnectionA != null) {
                                httpURLConnectionA.disconnect();
                            }
                            RandomAccessFile randomAccessFile4 = this.caW;
                            if (randomAccessFile4 != null) {
                                try {
                                    randomAccessFile4.close();
                                    this.caW = null;
                                    return;
                                } catch (IOException e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                            return;
                        }
                        this.responseCode = httpURLConnectionA.getResponseCode();
                        if (this.responseCode == 200) {
                            String headerField = httpURLConnectionA.getHeaderField("Content-Length");
                            if (!TextUtils.isEmpty(headerField)) {
                                this.baf = Long.valueOf(headerField).longValue();
                            }
                        } else if (this.responseCode == 206) {
                            String headerField2 = httpURLConnectionA.getHeaderField("Content-Range");
                            if (!TextUtils.isEmpty(headerField2)) {
                                this.baf = Long.valueOf(headerField2.substring(headerField2.lastIndexOf("/") + 1)).longValue();
                            }
                        } else if (this.cba > 0) {
                            this.caT.setCurrentExecutingTask(null);
                            HttpURLConnection httpURLConnectionA2 = com.ximalaya.ting.android.opensdk.httputil.e.a(this.caS.getDownloadUrl(), Config.a(configWF), "GET", null);
                            String headerField3 = httpURLConnectionA2.getHeaderField("Content-Length");
                            if (!TextUtils.isEmpty(headerField3)) {
                                this.baf = Long.valueOf(headerField3).longValue();
                            }
                            if (this.baf <= 0 || this.cba < this.baf) {
                                Vv();
                            } else {
                                this.caS.setDownloadTotalSize(this.baf);
                                this.caS.setDownloadedSize(this.baf);
                                Vx();
                                httpURLConnectionA2.disconnect();
                                a("success", this.baf, 0L, 0, 0L);
                            }
                            this.caT.setCurrentExecutingTask(null);
                            if (httpURLConnectionA2 != null) {
                                httpURLConnectionA2.disconnect();
                            }
                            RandomAccessFile randomAccessFile5 = this.caW;
                            if (randomAccessFile5 != null) {
                                try {
                                    randomAccessFile5.close();
                                    this.caW = null;
                                    return;
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                    return;
                                }
                            }
                            return;
                        }
                        this.caV.btg = System.currentTimeMillis();
                        this.caV.bte = this.caV.btg - this.caV.btf;
                        c(httpURLConnectionA.getHeaderField("via"), strCl, hJ(httpURLConnectionA.getHeaderField("Content-Range")));
                        if (this.baf <= 0) {
                            Vv();
                            a("failed", 0L, 0L, 0, 0L);
                            this.caT.setCurrentExecutingTask(null);
                            if (httpURLConnectionA != null) {
                                httpURLConnectionA.disconnect();
                            }
                            RandomAccessFile randomAccessFile6 = this.caW;
                            if (randomAccessFile6 != null) {
                                try {
                                    randomAccessFile6.close();
                                    this.caW = null;
                                    return;
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                    return;
                                }
                            }
                            return;
                        }
                        this.caS.setDownloadTotalSize(this.baf);
                        if (this.baf > 0 && this.cba >= this.baf) {
                            Vx();
                            httpURLConnectionA.disconnect();
                            a("success", 0L, 0L, 0, 0L);
                            this.caT.setCurrentExecutingTask(null);
                            if (httpURLConnectionA != null) {
                                httpURLConnectionA.disconnect();
                            }
                            RandomAccessFile randomAccessFile7 = this.caW;
                            if (randomAccessFile7 != null) {
                                try {
                                    randomAccessFile7.close();
                                    this.caW = null;
                                    return;
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                    return;
                                }
                            }
                            return;
                        }
                        com.ximalaya.ting.android.downloadservice.d.d(this.track);
                        if (!this.caS.isRunning()) {
                            Vw();
                            this.caT.setCurrentExecutingTask(null);
                            if (httpURLConnectionA != null) {
                                httpURLConnectionA.disconnect();
                            }
                            RandomAccessFile randomAccessFile8 = this.caW;
                            if (randomAccessFile8 != null) {
                                try {
                                    randomAccessFile8.close();
                                    this.caW = null;
                                    return;
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                    return;
                                }
                            }
                            return;
                        }
                        this.caV.btg = System.currentTimeMillis();
                        BufferedInputStream bufferedInputStream6 = new BufferedInputStream(httpURLConnectionA.getInputStream());
                        try {
                            this.cbc = 0;
                            b(bufferedInputStream6);
                            this.caT.setCurrentExecutingTask(null);
                            if (httpURLConnectionA != null) {
                                httpURLConnectionA.disconnect();
                            }
                            RandomAccessFile randomAccessFile9 = this.caW;
                            if (randomAccessFile9 != null) {
                                try {
                                    randomAccessFile9.close();
                                    this.caW = null;
                                } catch (IOException e6) {
                                    e6.printStackTrace();
                                }
                            }
                            bufferedInputStream6.close();
                        } catch (FileNotFoundException e7) {
                            e = e7;
                            bufferedInputStream5 = bufferedInputStream6;
                            th4 = e;
                            q(th4);
                            this.caV.a(th4, this.caY, this.context);
                            this.caT.setCurrentExecutingTask(null);
                            if (httpURLConnectionA != null) {
                                httpURLConnectionA.disconnect();
                            }
                            randomAccessFile3 = this.caW;
                            if (randomAccessFile3 != null) {
                                try {
                                    randomAccessFile3.close();
                                    this.caW = null;
                                } catch (IOException e8) {
                                    e8.printStackTrace();
                                }
                            }
                            if (bufferedInputStream5 != null) {
                            } else {
                                bufferedInputStream5.close();
                            }
                        } catch (MalformedURLException e9) {
                            e = e9;
                            bufferedInputStream5 = bufferedInputStream6;
                            th4 = e;
                            q(th4);
                            this.caV.a(th4, this.caY, this.context);
                            this.caT.setCurrentExecutingTask(null);
                            if (httpURLConnectionA != null) {
                                httpURLConnectionA.disconnect();
                            }
                            randomAccessFile3 = this.caW;
                            if (randomAccessFile3 != null) {
                                randomAccessFile3.close();
                                this.caW = null;
                            }
                            if (bufferedInputStream5 != null) {
                            } else {
                                bufferedInputStream5.close();
                            }
                        } catch (SocketException e10) {
                            e = e10;
                            bufferedInputStream4 = bufferedInputStream6;
                            th3 = e;
                            if (this.cbc >= 1) {
                                this.cbc = 0;
                                q(th3);
                                this.caV.a(th3, this.caY, this.context);
                            } else {
                                this.cbc = 0;
                                q(th3);
                                this.caV.a(th3, this.caY, this.context);
                            }
                            this.caT.setCurrentExecutingTask(null);
                            if (httpURLConnectionA != null) {
                                httpURLConnectionA.disconnect();
                            }
                            randomAccessFile2 = this.caW;
                            if (randomAccessFile2 != null) {
                                try {
                                    randomAccessFile2.close();
                                    this.caW = null;
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                            }
                            if (bufferedInputStream4 != null) {
                            } else {
                                bufferedInputStream4.close();
                            }
                        } catch (SocketTimeoutException e12) {
                            e = e12;
                            bufferedInputStream4 = bufferedInputStream6;
                            th3 = e;
                            if (this.cbc >= 1) {
                                this.cbc = 0;
                                q(th3);
                                this.caV.a(th3, this.caY, this.context);
                            } else {
                                this.cbc = 0;
                                q(th3);
                                this.caV.a(th3, this.caY, this.context);
                            }
                            this.caT.setCurrentExecutingTask(null);
                            if (httpURLConnectionA != null) {
                                httpURLConnectionA.disconnect();
                            }
                            randomAccessFile2 = this.caW;
                            if (randomAccessFile2 != null) {
                                randomAccessFile2.close();
                                this.caW = null;
                            }
                            if (bufferedInputStream4 != null) {
                            } else {
                                bufferedInputStream4.close();
                            }
                        } catch (UnknownHostException e13) {
                            e = e13;
                            bufferedInputStream5 = bufferedInputStream6;
                            th4 = e;
                            q(th4);
                            this.caV.a(th4, this.caY, this.context);
                            this.caT.setCurrentExecutingTask(null);
                            if (httpURLConnectionA != null) {
                                httpURLConnectionA.disconnect();
                            }
                            randomAccessFile3 = this.caW;
                            if (randomAccessFile3 != null) {
                                randomAccessFile3.close();
                                this.caW = null;
                            }
                            if (bufferedInputStream5 != null) {
                            } else {
                                bufferedInputStream5.close();
                            }
                        } catch (ConnectTimeoutException e14) {
                            e = e14;
                            bufferedInputStream5 = bufferedInputStream6;
                            th4 = e;
                            q(th4);
                            this.caV.a(th4, this.caY, this.context);
                            this.caT.setCurrentExecutingTask(null);
                            if (httpURLConnectionA != null) {
                                httpURLConnectionA.disconnect();
                            }
                            randomAccessFile3 = this.caW;
                            if (randomAccessFile3 != null) {
                                randomAccessFile3.close();
                                this.caW = null;
                            }
                            if (bufferedInputStream5 != null) {
                            } else {
                                bufferedInputStream5.close();
                            }
                        } catch (IOException e15) {
                            bufferedInputStream3 = bufferedInputStream6;
                            iOException = e15;
                            q(iOException);
                            this.caV.a(iOException, this.caY, this.context);
                            this.caT.setCurrentExecutingTask(null);
                            if (httpURLConnectionA != null) {
                                httpURLConnectionA.disconnect();
                            }
                            RandomAccessFile randomAccessFile10 = this.caW;
                            if (randomAccessFile10 != null) {
                                try {
                                    randomAccessFile10.close();
                                    this.caW = null;
                                } catch (IOException e16) {
                                    e16.printStackTrace();
                                }
                            }
                            if (bufferedInputStream3 == null) {
                            } else {
                                bufferedInputStream3.close();
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            obj2 = bufferedInputStream6;
                            th = th;
                            bufferedInputStream = obj2;
                            this.caT.setCurrentExecutingTask(null);
                            if (httpURLConnectionA != null) {
                                httpURLConnectionA.disconnect();
                            }
                            randomAccessFile = this.caW;
                            if (randomAccessFile != null) {
                                try {
                                    randomAccessFile.close();
                                    this.caW = null;
                                } catch (IOException e17) {
                                    e17.printStackTrace();
                                }
                            }
                            if (bufferedInputStream != 0) {
                                throw th;
                            }
                            try {
                                bufferedInputStream.close();
                                throw th;
                            } catch (IOException e18) {
                                e18.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (FileNotFoundException e19) {
                        e = e19;
                        th4 = e;
                        bufferedInputStream5 = null;
                        q(th4);
                        this.caV.a(th4, this.caY, this.context);
                        this.caT.setCurrentExecutingTask(null);
                        if (httpURLConnectionA != null) {
                            httpURLConnectionA.disconnect();
                        }
                        randomAccessFile3 = this.caW;
                        if (randomAccessFile3 != null) {
                            randomAccessFile3.close();
                            this.caW = null;
                        }
                        if (bufferedInputStream5 != null) {
                            bufferedInputStream5.close();
                        }
                    } catch (MalformedURLException e20) {
                        e = e20;
                        th4 = e;
                        bufferedInputStream5 = null;
                        q(th4);
                        this.caV.a(th4, this.caY, this.context);
                        this.caT.setCurrentExecutingTask(null);
                        if (httpURLConnectionA != null) {
                            httpURLConnectionA.disconnect();
                        }
                        randomAccessFile3 = this.caW;
                        if (randomAccessFile3 != null) {
                            randomAccessFile3.close();
                            this.caW = null;
                        }
                        if (bufferedInputStream5 != null) {
                            bufferedInputStream5.close();
                        }
                    } catch (SocketException e21) {
                        e = e21;
                        th3 = e;
                        bufferedInputStream4 = null;
                        if (this.cbc >= 1 && this.caS.getDownloadStatus() == 1 && this.caS.isRunning()) {
                            this.cbc++;
                            this.caS.run();
                        } else {
                            this.cbc = 0;
                            q(th3);
                            this.caV.a(th3, this.caY, this.context);
                        }
                        this.caT.setCurrentExecutingTask(null);
                        if (httpURLConnectionA != null) {
                            httpURLConnectionA.disconnect();
                        }
                        randomAccessFile2 = this.caW;
                        if (randomAccessFile2 != null) {
                            randomAccessFile2.close();
                            this.caW = null;
                        }
                        if (bufferedInputStream4 != null) {
                            bufferedInputStream4.close();
                        }
                    } catch (SocketTimeoutException e22) {
                        e = e22;
                        th3 = e;
                        bufferedInputStream4 = null;
                        if (this.cbc >= 1) {
                            this.cbc = 0;
                            q(th3);
                            this.caV.a(th3, this.caY, this.context);
                        } else {
                            this.cbc = 0;
                            q(th3);
                            this.caV.a(th3, this.caY, this.context);
                        }
                        this.caT.setCurrentExecutingTask(null);
                        if (httpURLConnectionA != null) {
                            httpURLConnectionA.disconnect();
                        }
                        randomAccessFile2 = this.caW;
                        if (randomAccessFile2 != null) {
                            randomAccessFile2.close();
                            this.caW = null;
                        }
                        if (bufferedInputStream4 != null) {
                            bufferedInputStream4.close();
                        }
                    } catch (UnknownHostException e23) {
                        e = e23;
                        th4 = e;
                        bufferedInputStream5 = null;
                        q(th4);
                        this.caV.a(th4, this.caY, this.context);
                        this.caT.setCurrentExecutingTask(null);
                        if (httpURLConnectionA != null) {
                            httpURLConnectionA.disconnect();
                        }
                        randomAccessFile3 = this.caW;
                        if (randomAccessFile3 != null) {
                            randomAccessFile3.close();
                            this.caW = null;
                        }
                        if (bufferedInputStream5 != null) {
                            bufferedInputStream5.close();
                        }
                    } catch (ConnectTimeoutException e24) {
                        e = e24;
                        th4 = e;
                        bufferedInputStream5 = null;
                        q(th4);
                        this.caV.a(th4, this.caY, this.context);
                        this.caT.setCurrentExecutingTask(null);
                        if (httpURLConnectionA != null) {
                            httpURLConnectionA.disconnect();
                        }
                        randomAccessFile3 = this.caW;
                        if (randomAccessFile3 != null) {
                            randomAccessFile3.close();
                            this.caW = null;
                        }
                        if (bufferedInputStream5 != null) {
                            bufferedInputStream5.close();
                        }
                    } catch (IOException e25) {
                        iOException = e25;
                        bufferedInputStream3 = null;
                    } catch (Throwable th6) {
                        th2 = th6;
                        bufferedInputStream2 = null;
                    }
                } catch (IOException e26) {
                    e26.printStackTrace();
                }
            } catch (FileNotFoundException e27) {
                e = e27;
                th4 = e;
                bufferedInputStream5 = null;
                httpURLConnectionA = null;
                q(th4);
                this.caV.a(th4, this.caY, this.context);
                this.caT.setCurrentExecutingTask(null);
                if (httpURLConnectionA != null) {
                    httpURLConnectionA.disconnect();
                }
                randomAccessFile3 = this.caW;
                if (randomAccessFile3 != null) {
                    randomAccessFile3.close();
                    this.caW = null;
                }
                if (bufferedInputStream5 != null) {
                    bufferedInputStream5.close();
                }
            } catch (MalformedURLException e28) {
                e = e28;
                th4 = e;
                bufferedInputStream5 = null;
                httpURLConnectionA = null;
                q(th4);
                this.caV.a(th4, this.caY, this.context);
                this.caT.setCurrentExecutingTask(null);
                if (httpURLConnectionA != null) {
                    httpURLConnectionA.disconnect();
                }
                randomAccessFile3 = this.caW;
                if (randomAccessFile3 != null) {
                    randomAccessFile3.close();
                    this.caW = null;
                }
                if (bufferedInputStream5 != null) {
                    bufferedInputStream5.close();
                }
            } catch (SocketException e29) {
                e = e29;
                th3 = e;
                bufferedInputStream4 = null;
                httpURLConnectionA = null;
                if (this.cbc >= 1) {
                    this.cbc = 0;
                    q(th3);
                    this.caV.a(th3, this.caY, this.context);
                } else {
                    this.cbc = 0;
                    q(th3);
                    this.caV.a(th3, this.caY, this.context);
                }
                this.caT.setCurrentExecutingTask(null);
                if (httpURLConnectionA != null) {
                    httpURLConnectionA.disconnect();
                }
                randomAccessFile2 = this.caW;
                if (randomAccessFile2 != null) {
                    randomAccessFile2.close();
                    this.caW = null;
                }
                if (bufferedInputStream4 != null) {
                    bufferedInputStream4.close();
                }
            } catch (SocketTimeoutException e30) {
                e = e30;
                th3 = e;
                bufferedInputStream4 = null;
                httpURLConnectionA = null;
                if (this.cbc >= 1) {
                    this.cbc = 0;
                    q(th3);
                    this.caV.a(th3, this.caY, this.context);
                } else {
                    this.cbc = 0;
                    q(th3);
                    this.caV.a(th3, this.caY, this.context);
                }
                this.caT.setCurrentExecutingTask(null);
                if (httpURLConnectionA != null) {
                    httpURLConnectionA.disconnect();
                }
                randomAccessFile2 = this.caW;
                if (randomAccessFile2 != null) {
                    randomAccessFile2.close();
                    this.caW = null;
                }
                if (bufferedInputStream4 != null) {
                    bufferedInputStream4.close();
                }
            } catch (UnknownHostException e31) {
                e = e31;
                th4 = e;
                bufferedInputStream5 = null;
                httpURLConnectionA = null;
                q(th4);
                this.caV.a(th4, this.caY, this.context);
                this.caT.setCurrentExecutingTask(null);
                if (httpURLConnectionA != null) {
                    httpURLConnectionA.disconnect();
                }
                randomAccessFile3 = this.caW;
                if (randomAccessFile3 != null) {
                    randomAccessFile3.close();
                    this.caW = null;
                }
                if (bufferedInputStream5 != null) {
                    bufferedInputStream5.close();
                }
            } catch (ConnectTimeoutException e32) {
                e = e32;
                th4 = e;
                bufferedInputStream5 = null;
                httpURLConnectionA = null;
                q(th4);
                this.caV.a(th4, this.caY, this.context);
                this.caT.setCurrentExecutingTask(null);
                if (httpURLConnectionA != null) {
                    httpURLConnectionA.disconnect();
                }
                randomAccessFile3 = this.caW;
                if (randomAccessFile3 != null) {
                    randomAccessFile3.close();
                    this.caW = null;
                }
                if (bufferedInputStream5 != null) {
                    bufferedInputStream5.close();
                }
            } catch (IOException e33) {
                iOException = e33;
                bufferedInputStream3 = null;
                httpURLConnectionA = null;
            } catch (Throwable th7) {
                th = th7;
                bufferedInputStream = 0;
                httpURLConnectionA = null;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    private HttpURLConnection a(Config config, String str) throws Exception {
        String str2 = String.format(Locale.getDefault(), "bytes=%d-", Long.valueOf(this.cba));
        if (!(!com.sina.util.dnscache.a.Ag().Ah())) {
            com.sina.util.dnscache.c.c cVarCg = com.sina.util.dnscache.a.Ag().cg(this.caS.getDownloadUrl());
            HttpURLConnection httpURLConnectionA = (cVarCg == null || cVarCg.aWK.size() <= 0) ? null : a(cVarCg.aWK, config, str2, str, this.caS.getDownloadUrl());
            if (httpURLConnectionA == null) {
                httpURLConnectionA = a(config, str2, false, str, m.fr(this.context).lC("dnsconfig"), this.caS.getDownloadUrl());
            }
            if (this.bPM.size() <= 0 || httpURLConnectionA != null) {
                return httpURLConnectionA;
            }
            com.ximalaya.ting.android.opensdk.httputil.j.ay(this.bPM);
            return httpURLConnectionA;
        }
        return a(config, str2, false, str, m.fr(this.context).lC("dnsconfig"), this.caS.getDownloadUrl());
    }

    protected boolean Vt() {
        if (com.ximalaya.ting.android.xmutil.f.fM(this.context) != com.ximalaya.ting.android.xmutil.f.a.NETWORKTYPE_INVALID) {
            return true;
        }
        this.caT.pauseAllTask(true, true);
        return false;
    }

    protected boolean Vu() {
        this.cbb = p.ZA().JP();
        if (!TextUtils.isEmpty(this.cbb)) {
            return true;
        }
        this.caV.M("exceptionStr=获取保存路径失败trackStr=" + this.track.toString(), "cdn_unknown_exception");
        com.ximalaya.ting.android.framework.g.g.fz("获取保存路径失败");
        this.caT.setCurrentExecutingTask(null);
        Vv();
        return false;
    }

    protected boolean s(Track track) {
        try {
            CommonRequestM.getDownloadTrackInfoSyn(track);
            return true;
        } catch (Exception e) {
            this.caV.M("method:getDownloadInfo:exceptionStr=" + e.toString() + "trackStr=" + this.track.toString(), "cdn_req_downloadinfo");
            Vv();
            return false;
        }
    }

    protected void Vv() {
        this.caS.setDownloadStatus(3);
        this.caT.setCurrentExecutingTask(null);
        com.ximalaya.ting.android.downloadservice.d.d(this.track);
        this.caT.getDownloadService().dispatchDownloadEvent(7, this.caS);
    }

    public void Vw() {
        this.caT.setCurrentExecutingTask(null);
        this.caS.setDownloadStatus(2);
        this.caT.getDownloadService().dispatchDownloadEvent(5, this.caS);
        this.endTime = System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put("startDownloadTime", this.startTime + "");
        map.put("endDownloadTime", this.endTime + "");
        map.put("ispatch", Bugly.SDK_IS_DEV);
        map.put("downloadComplete", Bugly.SDK_IS_DEV);
        map.put("sequenceId", this.caX + "");
        try {
            a(this.track, map);
        } catch (Exception e) {
            e.printStackTrace();
        }
        com.ximalaya.ting.android.downloadservice.d.d(this.track);
    }

    public void Vx() {
        this.caS.setDownloadStatus(4);
        this.caT.setCurrentExecutingTask(null);
        this.track.setDownloadTime(System.currentTimeMillis());
        this.caT.getDownloadService().dispatchDownloadEvent(4, this.caS);
        com.ximalaya.ting.android.downloadservice.d.d(this.track);
        this.endTime = System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put("startDownloadTime", this.startTime + "");
        map.put("endDownloadTime", this.endTime + "");
        map.put("ispatch", Bugly.SDK_IS_DEV);
        map.put("downloadComplete", "true");
        map.put("sequenceId", this.caX + "");
        try {
            a(this.track, map);
        } catch (Exception e) {
            e.printStackTrace();
        }
        com.ximalaya.ting.android.opensdk.player.a.eS(this.context).C(this.track);
    }

    public void q(Throwable th) {
        if (com.ximalaya.ting.android.xmutil.f.fM(this.context) == com.ximalaya.ting.android.xmutil.f.a.NETWORKTYPE_INVALID) {
            com.ximalaya.ting.android.framework.g.g.fz("网络环境不稳定，下载任务将暂停");
            this.caT.pauseAllTask(true, true);
        } else {
            Vv();
        }
    }

    public void a(Track track, Map<String, String> map) throws Exception {
        CommonRequestM.collectDownloadCDN(track, map);
    }

    @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadProvider
    public boolean checkDiskSize() {
        long jZ = k.z(new File(this.cbb));
        if (jZ > 0 && this.caS.getDownloadTotalSize() < jZ) {
            return true;
        }
        Vw();
        this.caV.M("exceptionStr=" + this.cbb + "空间不足trackStr=" + this.track.toString(), "cdn_unknown_exception");
        this.caT.pauseAllTask(true, false);
        com.ximalaya.ting.android.framework.g.g.fz("当前下载位置空间不足,请到(设置-下载和缓存设置-下载位置)中调整下载位置");
        this.caT.setCurrentExecutingTask(null);
        return false;
    }

    protected boolean Vy() {
        if (!TextUtils.isEmpty(this.caS.getDownloadedFileSavePath())) {
            File file = new File(this.caS.getDownloadedFileSavePath());
            if (!file.exists()) {
                this.caS.setDownlodedFileSavePath(VB());
                this.caS.setDownloadedSize(0L);
                this.caT.getDownloadService().dispatchDownloadEvent(5, this.caS);
                return false;
            }
            this.cba = file.length();
            if (this.caS.getDownloadTotalSize() > 0) {
                if (this.cba == this.caS.getDownloadTotalSize()) {
                    this.caS.setDownloadedSize(this.cba);
                    Vx();
                    return true;
                }
                if (this.cba > this.caS.getDownloadTotalSize()) {
                    file.delete();
                    this.cba = 0L;
                }
            }
            this.caS.setDownloadedSize(this.cba);
            return false;
        }
        this.caS.setDownlodedFileSavePath(VB());
        return false;
    }

    protected void a(String str, long j, long j2, int i, long j3) {
        if (this.caV.btm == null) {
            return;
        }
        this.caV.btm.bo(j);
        this.caV.btm.mk(str);
        this.caV.btm.mi(String.valueOf(j2));
        this.caV.btm.mp(String.valueOf(i));
        this.caV.btm.mj(String.valueOf(j3));
    }

    protected void c(String str, String str2, String[] strArr) {
        if (this.caV.btm == null) {
            return;
        }
        this.caV.btm.mn(this.caS.getDownloadUrl());
        this.caV.btm.mo(com.ximalaya.ting.android.player.a.d.co(this.caS.getDownloadUrl()));
        this.caV.btm.setCdnDomain(str2);
        this.caV.btm.ms("" + this.responseCode);
        this.caV.btm.al(com.ximalaya.ting.android.player.a.d.a(((float) this.caV.bte) + 0.0f, false));
        this.caV.btm.mt(str);
        if (strArr != null && strArr.length >= 2) {
            this.caV.btm.ml(strArr[0]);
            this.caV.btm.mm(strArr[1]);
        }
        this.caV.btm.bo(this.baf);
    }

    protected void kr(int i) {
        this.caV.downloadTime = System.currentTimeMillis() - this.caV.btg;
        if (this.caV.downloadTime > 0) {
            com.ximalaya.ting.android.framework.c.f fVar = this.caV;
            fVar.btj = ((i + 0.0f) / 1024.0f) / ((fVar.downloadTime + 0.0f) / 1000.0f);
        }
        if (this.caV.btm != null) {
            this.caV.btm.mp(com.ximalaya.ting.android.player.a.d.a(this.caV.btj, true) + "");
            this.caV.btm.mi(i + "");
            this.caV.btm.mj(this.caV.downloadTime + "");
        }
        this.track.setDownloadTime(this.caV.downloadTime);
        if (this.caS.getDownloadedSize() == this.caS.getDownloadTotalSize() && this.caS.getDownloadTotalSize() > 0) {
            Vx();
            if (this.caV.btm != null) {
                this.caV.btm.mk("success");
            }
        } else {
            this.caV.M("getDownloadedSize " + this.caS.getDownloadedSize() + "!= getDownloadTotalSize " + this.caS.getDownloadTotalSize() + "trackStr=" + this.track.toString(), "cdn_req_downloadinfo");
        }
        if (this.caS.isRunning()) {
            return;
        }
        Vw();
    }

    public int Vz() {
        return (int) (this.caS.getDownloadPercentage() * 100.0f);
    }

    protected String[] hJ(String str) {
        try {
            String[] strArrSplit = str.split("/");
            if (strArrSplit.length >= 2) {
                return strArrSplit;
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.sina.util.dnscache.a] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [long] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public HttpURLConnection a(List<com.sina.util.dnscache.d> list, Config config, final String str, String str2, String str3) {
        int i;
        String str4;
        String str5;
        ?? r12;
        long j;
        String str6;
        String str7;
        ?? r15;
        Object objA;
        String str8;
        if (list == null || list.size() == 0 || (i = this.count) == caR) {
            return null;
        }
        this.count = i + 1;
        ?? r1 = 0;
        try {
            final com.sina.util.dnscache.d dVarRemove = list.remove(0);
            String str9 = dVarRemove.aVE;
            try {
                String str10 = dVarRemove.url;
                try {
                    String str11 = dVarRemove.aVF;
                    if (dVarRemove != null) {
                        try {
                            if (!TextUtils.isEmpty(dVarRemove.aVE) && !TextUtils.isEmpty(dVarRemove.url)) {
                                HttpURLConnection httpURLConnectionA = com.ximalaya.ting.android.opensdk.httputil.e.a(str10, Config.a(config), "GET", new com.ximalaya.ting.android.routeservice.service.b.a.b() { // from class: com.ximalaya.ting.android.host.manager.j.a.1
                                    @Override // com.ximalaya.ting.android.routeservice.service.b.a.b
                                    public void e(HttpURLConnection httpURLConnection) {
                                        httpURLConnection.setRequestProperty("RANGE", str);
                                        httpURLConnection.setRequestProperty("Host", dVarRemove.aVE);
                                    }
                                });
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                try {
                                    int responseCode = httpURLConnectionA.getResponseCode();
                                    try {
                                        if (responseCode == 416) {
                                            this.bPM.add(com.ximalaya.ting.android.opensdk.httputil.j.a(str10, "fail", this.count + "", str2, u.cD(this.context), jCurrentTimeMillis + "", "response code is " + responseCode));
                                            return httpURLConnectionA;
                                        }
                                        if (responseCode >= 200 && responseCode < 300) {
                                            this.bPM.add(com.ximalaya.ting.android.opensdk.httputil.j.a(str10, "success", this.count + "", str2, u.cD(this.context), jCurrentTimeMillis + "", ""));
                                            return httpURLConnectionA;
                                        }
                                        List<com.ximalaya.ting.android.opensdk.model.xdcs.d> list2 = this.bPM;
                                        str8 = "fail";
                                        r15 = str2;
                                        objA = com.ximalaya.ting.android.opensdk.httputil.j.a(str10, "fail", this.count + "", r15, u.cD(this.context), jCurrentTimeMillis + "", "response code is " + responseCode);
                                        list2.add((com.ximalaya.ting.android.opensdk.model.xdcs.d) objA);
                                        try {
                                            if (responseCode == 403 && this.track.isPaid()) {
                                                HashMap map = new HashMap();
                                                map.put("track_id", String.valueOf(this.track.getDataId()));
                                                try {
                                                    String chargeDownloadUrl = CommonRequestM.getChargeDownloadUrl(map, this.track);
                                                    if (TextUtils.isEmpty(chargeDownloadUrl)) {
                                                        f(null);
                                                        return null;
                                                    }
                                                    f(httpURLConnectionA);
                                                    try {
                                                        return a(config, str, false, com.sina.util.dnscache.g.cl(chargeDownloadUrl), null, chargeDownloadUrl);
                                                    } catch (Exception unused) {
                                                        f(null);
                                                        return null;
                                                    }
                                                } catch (Exception unused2) {
                                                }
                                            } else {
                                                com.sina.util.dnscache.a.Ag().f(dVarRemove.aVF, System.currentTimeMillis());
                                                return a(list, config, str, str2, str3);
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        j = jCurrentTimeMillis;
                                        str6 = str11;
                                        str4 = str10;
                                        str5 = str9;
                                        r1 = j;
                                        r12 = str6;
                                        this.bPM.add(com.ximalaya.ting.android.opensdk.httputil.j.a(str4, "fail", this.count + "", str5, u.cD(this.context), r1 + "", e.toString()));
                                        com.sina.util.dnscache.a.Ag().f(r12, System.currentTimeMillis());
                                        return a(list, config, str, str2, str3);
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    r15 = jCurrentTimeMillis;
                                    objA = str11;
                                    str8 = str10;
                                }
                                str5 = str9;
                                str4 = str8;
                                r1 = r15;
                                r12 = objA;
                                this.bPM.add(com.ximalaya.ting.android.opensdk.httputil.j.a(str4, "fail", this.count + "", str5, u.cD(this.context), r1 + "", e.toString()));
                                com.sina.util.dnscache.a.Ag().f(r12, System.currentTimeMillis());
                                return a(list, config, str, str2, str3);
                            }
                        } catch (Exception e4) {
                            e = e4;
                            str7 = str11;
                            str5 = str9;
                            str4 = str10;
                            r12 = str7;
                            this.bPM.add(com.ximalaya.ting.android.opensdk.httputil.j.a(str4, "fail", this.count + "", str5, u.cD(this.context), r1 + "", e.toString()));
                            com.sina.util.dnscache.a.Ag().f(r12, System.currentTimeMillis());
                            return a(list, config, str, str2, str3);
                        }
                    }
                    try {
                        return a(list, config, str, str2, str3);
                    } catch (Exception e5) {
                        e = e5;
                        str7 = str11;
                        str5 = str9;
                        str4 = str10;
                        r12 = str7;
                        this.bPM.add(com.ximalaya.ting.android.opensdk.httputil.j.a(str4, "fail", this.count + "", str5, u.cD(this.context), r1 + "", e.toString()));
                        com.sina.util.dnscache.a.Ag().f(r12, System.currentTimeMillis());
                        return a(list, config, str, str2, str3);
                    }
                } catch (Exception e6) {
                    e = e6;
                    str10 = str10;
                    str7 = null;
                }
            } catch (Exception e7) {
                e = e7;
                j = 0;
                str4 = null;
                str6 = null;
            }
        } catch (Exception e8) {
            e = e8;
            r1 = 0;
            str4 = null;
            str5 = null;
            r12 = 0;
        }
    }

    public void f(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }
}
