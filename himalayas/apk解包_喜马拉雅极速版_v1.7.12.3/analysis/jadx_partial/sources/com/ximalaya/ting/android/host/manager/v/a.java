package com.ximalaya.ting.android.host.manager.v;

import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends b {
    protected long cfD;
    protected long cfE;

    /* JADX WARN: Code duplicated, block: B:163:0x028d A[Catch: all -> 0x02b1, TRY_LEAVE, TryCatch #8 {all -> 0x02b1, blocks: (B:161:0x0282, B:163:0x028d), top: B:207:0x0282 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:177:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:219:0x0292 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x029d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public void run() throws Throwable {
        Throwable th;
        d dVarXU;
        Object obj;
        RandomAccessFile randomAccessFile;
        HttpURLConnection httpURLConnection;
        ?? r9;
        ?? r6;
        RandomAccessFile randomAccessFile2;
        HttpURLConnection httpURLConnectionA;
        int i;
        Thread.currentThread().setName("BaseDownloadTask-" + getLocalName());
        this.mE = 2;
        this.cfG = false;
        d dVar = null;
        inputStream = null;
        InputStream inputStream = null;
        try {
            dVarXU = c.XT().XU();
            try {
                try {
                    dVarXU.f(this);
                    dVarXU.h(this);
                    XJ();
                    File file = new File(XH());
                    if (file.isFile()) {
                        try {
                            file.delete();
                        } catch (Throwable th2) {
                            th = th2;
                            obj = dVar;
                            r9 = obj;
                            r6 = obj;
                        }
                    }
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    randomAccessFile2 = new RandomAccessFile(XH() + File.separator + getLocalName(), "rwd");
                    try {
                        try {
                            com.ximalaya.ting.android.xmutil.d.log("BaseDownloadTask 待保存文件" + randomAccessFile2);
                            if (XI()) {
                                try {
                                    randomAccessFile2.setLength(0L);
                                } catch (Throwable th3) {
                                    th = th3;
                                    r9 = dVar;
                                    r6 = randomAccessFile2;
                                }
                            }
                            this.cfD = randomAccessFile2.length();
                            com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
                            httpURLConnectionA = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.a(aVarAkW != null ? aVarAkW.WF() : null, getDownloadUrl(), "GET", new com.ximalaya.ting.android.routeservice.service.b.a.b() { // from class: com.ximalaya.ting.android.host.manager.v.a.1
                                @Override // com.ximalaya.ting.android.routeservice.service.b.a.b
                                public void e(HttpURLConnection httpURLConnection2) {
                                    httpURLConnection2.setRequestProperty("Accept", "*/*");
                                    httpURLConnection2.setRequestProperty("Range", String.format("bytes=%d-", Long.valueOf(a.this.cfD)));
                                }
                            });
                            try {
                                try {
                                    if (!this.cfG && httpURLConnectionA != null) {
                                        httpURLConnectionA.connect();
                                        if (httpURLConnectionA.getResponseCode() == 416) {
                                            try {
                                                if (this.cfD > 0) {
                                                    this.FL = 100;
                                                    this.mE = 3;
                                                    XL();
                                                    dVarXU.k(this);
                                                    try {
                                                        randomAccessFile2.close();
                                                    } catch (IOException e) {
                                                        e.printStackTrace();
                                                    }
                                                    if (httpURLConnectionA != null) {
                                                        httpURLConnectionA.disconnect();
                                                    }
                                                    if (dVarXU != null) {
                                                        dVarXU.g(this);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                inputStream = null;
                                                r6 = randomAccessFile2;
                                                r9 = httpURLConnectionA;
                                            }
                                        }
                                        String headerField = httpURLConnectionA.getHeaderField("Content-Length");
                                        if (TextUtils.isEmpty(headerField)) {
                                            this.mE = 4;
                                            a(null, 0, 0);
                                            dVarXU.j(this);
                                            try {
                                                randomAccessFile2.close();
                                            } catch (IOException e2) {
                                                e2.printStackTrace();
                                            }
                                            if (httpURLConnectionA != null) {
                                                httpURLConnectionA.disconnect();
                                            }
                                            if (dVarXU != null) {
                                                dVarXU.g(this);
                                                return;
                                            }
                                            return;
                                        }
                                        long j = Long.parseLong(headerField);
                                        if (j <= 0 && randomAccessFile2.length() > 0) {
                                            this.FL = 100;
                                            this.mE = 3;
                                            XL();
                                            dVarXU.k(this);
                                            try {
                                                randomAccessFile2.close();
                                            } catch (IOException e3) {
                                                e3.printStackTrace();
                                            }
                                            if (httpURLConnectionA != null) {
                                                httpURLConnectionA.disconnect();
                                            }
                                            if (dVarXU != null) {
                                                dVarXU.g(this);
                                                return;
                                            }
                                            return;
                                        }
                                        if (j <= 0 && randomAccessFile2.length() == 0) {
                                            this.mE = 4;
                                            a(null, 0, 0);
                                            dVarXU.j(this);
                                            try {
                                                randomAccessFile2.close();
                                            } catch (IOException e4) {
                                                e4.printStackTrace();
                                            }
                                            if (httpURLConnectionA != null) {
                                                httpURLConnectionA.disconnect();
                                            }
                                            if (dVarXU != null) {
                                                dVarXU.g(this);
                                                return;
                                            }
                                            return;
                                        }
                                        this.cfE = j + this.cfD;
                                        byte[] bArr = new byte[8192];
                                        InputStream inputStream2 = httpURLConnectionA.getInputStream();
                                        try {
                                            long j2 = (long) (this.cfE * 0.02f);
                                            long j3 = 0;
                                            while (!this.cfG && (i = inputStream2.read(bArr)) > 0) {
                                                randomAccessFile2.seek(this.cfD);
                                                randomAccessFile2.write(bArr, 0, i);
                                                this.cfD += (long) i;
                                                this.FL = (int) ((this.cfD * 100) / this.cfE);
                                                h(this.cfD, this.cfE);
                                                if (this.cfD - j3 >= j2) {
                                                    long j4 = this.cfD;
                                                    dVarXU.l(this);
                                                    j3 = j4;
                                                }
                                            }
                                            if (this.cfG && this.cfD != this.cfE) {
                                                this.mE = 5;
                                                XK();
                                                dVarXU.i(this);
                                            } else if (this.cfD == this.cfE) {
                                                this.FL = 100;
                                                this.mE = 3;
                                                XL();
                                                dVarXU.k(this);
                                            } else {
                                                this.mE = 4;
                                                a(null, 1, 0);
                                                dVarXU.j(this);
                                            }
                                            try {
                                                randomAccessFile2.close();
                                            } catch (IOException e5) {
                                                e5.printStackTrace();
                                            }
                                            if (inputStream2 != null) {
                                                try {
                                                    inputStream2.close();
                                                } catch (IOException e6) {
                                                    e6.printStackTrace();
                                                }
                                            }
                                            if (httpURLConnectionA != null) {
                                                httpURLConnectionA.disconnect();
                                            }
                                            if (dVarXU != null) {
                                                dVarXU.g(this);
                                                return;
                                            }
                                            return;
                                        } catch (Exception e7) {
                                            e = e7;
                                            dVar = dVarXU;
                                            inputStream = inputStream2;
                                            randomAccessFile = randomAccessFile2;
                                            httpURLConnection = httpURLConnectionA;
                                            try {
                                                e.printStackTrace();
                                                this.mE = 4;
                                                a(e, 0, 0);
                                                if (dVar != null) {
                                                    dVar.j(this);
                                                }
                                                if (randomAccessFile != null) {
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (IOException e8) {
                                                        e8.printStackTrace();
                                                    }
                                                }
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (IOException e9) {
                                                        e9.printStackTrace();
                                                    }
                                                }
                                                if (httpURLConnection != null) {
                                                    httpURLConnection.disconnect();
                                                }
                                                if (dVar != null) {
                                                    dVar.g(this);
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                dVarXU = dVar;
                                                r6 = randomAccessFile;
                                                r9 = httpURLConnection;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            inputStream = inputStream2;
                                            r6 = randomAccessFile2;
                                            r9 = httpURLConnectionA;
                                        }
                                        th = th;
                                        r6 = randomAccessFile2;
                                        r9 = httpURLConnectionA;
                                        if (r6 != 0) {
                                            try {
                                                r6.close();
                                            } catch (IOException e10) {
                                                e10.printStackTrace();
                                            }
                                        }
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (IOException e11) {
                                                e11.printStackTrace();
                                            }
                                        }
                                        if (r9 != 0) {
                                            r9.disconnect();
                                        }
                                        if (dVarXU == null) {
                                            throw th;
                                        }
                                        dVarXU.g(this);
                                        throw th;
                                    }
                                    inputStream = null;
                                    try {
                                        this.mE = 5;
                                        XK();
                                        dVarXU.i(this);
                                        try {
                                            randomAccessFile2.close();
                                        } catch (IOException e12) {
                                            e12.printStackTrace();
                                        }
                                        if (httpURLConnectionA != null) {
                                            httpURLConnectionA.disconnect();
                                        }
                                        if (dVarXU != null) {
                                            dVarXU.g(this);
                                        }
                                    } catch (Exception e13) {
                                        e = e13;
                                        dVar = dVarXU;
                                        randomAccessFile = randomAccessFile2;
                                        httpURLConnection = httpURLConnectionA;
                                        e.printStackTrace();
                                        this.mE = 4;
                                        a(e, 0, 0);
                                        if (dVar != null) {
                                            dVar.j(this);
                                        }
                                        if (randomAccessFile != null) {
                                            randomAccessFile.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                        if (dVar != null) {
                                            dVar.g(this);
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                    }
                                } catch (Exception e14) {
                                    e = e14;
                                    inputStream = null;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                inputStream = null;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                        }
                    } catch (Exception e15) {
                        e = e15;
                        inputStream = null;
                        httpURLConnectionA = null;
                    }
                } catch (Throwable th10) {
                    th = th10;
                }
            } catch (Exception e16) {
                e = e16;
                inputStream = null;
                randomAccessFile2 = null;
                httpURLConnectionA = null;
            }
        } catch (Exception e17) {
            e = e17;
            inputStream = null;
            randomAccessFile = null;
            httpURLConnection = null;
        } catch (Throwable th11) {
            inputStream = null;
            th = th11;
            dVarXU = null;
            obj = null;
        }
    }
}
