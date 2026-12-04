package com.ximalaya.ting.android.patch.a;

import android.text.TextUtils;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.ximalaya.ting.android.patch.h;
import com.ximalaya.ting.android.patch.j;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements Runnable {
    public int FL;
    public long baf;
    public String bundleName;
    public boolean cTf;
    public boolean cTg;
    public boolean cTh;
    public b cTi;
    public boolean cTk;
    public long caY;
    public long cba = 0;
    public int cTj = WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
    private int FE = 2;

    public abstract String apP();

    public abstract void apQ();

    public abstract String getDownloadUrl();

    public int getPriority() {
        return this.FE;
    }

    public a(String str, b bVar) {
        this.bundleName = str;
        this.cTi = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:162:0x024c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0242 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x0238 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:? A[SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public void run() throws Throwable {
        RandomAccessFile randomAccessFile;
        HttpURLConnection httpURLConnectionA;
        BufferedInputStream bufferedInputStream;
        int i;
        this.cTh = true;
        this.cTf = false;
        this.cTg = false;
        this.FL = 0;
        this.cba = 0L;
        this.caY = 0L;
        BufferedInputStream bufferedInputStream2 = null;
        bufferedInputStream2 = null;
        bufferedInputStream2 = null;
        RandomAccessFile randomAccessFile2 = null;
        try {
            this.cTi.b(this);
            if (!TextUtils.isEmpty(getDownloadUrl()) && !TextUtils.isEmpty(apP())) {
                randomAccessFile = new RandomAccessFile(apP(), "rwd");
                try {
                    randomAccessFile.seek(randomAccessFile.length());
                    this.cba = randomAccessFile.length();
                    httpURLConnectionA = j.apL().apN().a(getDownloadUrl(), "GET", new h.a() { // from class: com.ximalaya.ting.android.patch.a.a.1
                        @Override // com.ximalaya.ting.android.patch.h.a
                        public void g(HttpURLConnection httpURLConnection) {
                            httpURLConnection.setConnectTimeout(5000);
                            httpURLConnection.setRequestProperty("Accept", "*/*");
                            httpURLConnection.setRequestProperty("Range", String.format("bytes=%d-", Long.valueOf(a.this.cba)));
                        }
                    });
                    try {
                        if (!this.cTg && !this.cTf && httpURLConnectionA != null) {
                            int responseCode = httpURLConnectionA.getResponseCode();
                            if (responseCode == 200) {
                                String headerField = httpURLConnectionA.getHeaderField("Content-Length");
                                if (!TextUtils.isEmpty(headerField)) {
                                    this.baf = Long.valueOf(headerField).longValue();
                                }
                            } else if (responseCode == 206) {
                                String headerField2 = httpURLConnectionA.getHeaderField("Content-Range");
                                if (!TextUtils.isEmpty(headerField2)) {
                                    this.baf = Long.valueOf(headerField2.substring(headerField2.lastIndexOf("/") + 1)).longValue();
                                }
                            } else if (this.cba > 0) {
                                String headerField3 = httpURLConnectionA.getHeaderField("Content-Length");
                                if (!TextUtils.isEmpty(headerField3)) {
                                    this.baf = Long.valueOf(headerField3).longValue();
                                }
                                if (this.baf <= 0 || this.cba < this.baf) {
                                    this.cTi.a(this, new Exception("content-length < 0 "));
                                } else {
                                    this.FL = 100;
                                    apQ();
                                    this.cTi.d(this);
                                }
                                this.cTh = false;
                                this.cTh = false;
                                try {
                                    randomAccessFile.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                                if (httpURLConnectionA != null) {
                                    httpURLConnectionA.disconnect();
                                    return;
                                }
                                return;
                            }
                            if (this.baf <= 0) {
                                this.cTi.a(this, new Exception("content-length < 0 "));
                                this.cTh = false;
                                this.cTh = false;
                                try {
                                    randomAccessFile.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                                if (httpURLConnectionA != null) {
                                    httpURLConnectionA.disconnect();
                                    return;
                                }
                                return;
                            }
                            if (this.cba >= this.baf) {
                                this.FL = 100;
                                apQ();
                                this.cTi.d(this);
                            }
                            byte[] bArr = new byte[this.cTj];
                            bufferedInputStream = new BufferedInputStream(httpURLConnectionA.getInputStream());
                            int i2 = 0;
                            while (!this.cTf && !this.cTg && (i = bufferedInputStream.read(bArr, 0, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT)) > 0) {
                                try {
                                    randomAccessFile.write(bArr, 0, i);
                                    i2 += i;
                                    this.caY = this.cba + ((long) i2);
                                    this.FL = (int) ((this.caY * 100) / this.baf);
                                    this.cTi.e(this);
                                } catch (Exception e3) {
                                    e = e3;
                                    randomAccessFile2 = randomAccessFile;
                                    try {
                                        e.printStackTrace();
                                        this.cTi.a(this, e);
                                        this.cTh = false;
                                        if (randomAccessFile2 != null) {
                                            try {
                                                randomAccessFile2.close();
                                            } catch (IOException e4) {
                                                e4.printStackTrace();
                                            }
                                        }
                                        if (bufferedInputStream != null) {
                                            try {
                                                bufferedInputStream.close();
                                            } catch (IOException e5) {
                                                e5.printStackTrace();
                                            }
                                        }
                                        if (httpURLConnectionA == null) {
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        randomAccessFile = randomAccessFile2;
                                        bufferedInputStream2 = bufferedInputStream;
                                        this.cTh = false;
                                        if (randomAccessFile != null) {
                                            try {
                                                randomAccessFile.close();
                                            } catch (IOException e6) {
                                                e6.printStackTrace();
                                            }
                                        }
                                        if (bufferedInputStream2 != null) {
                                            try {
                                                bufferedInputStream2.close();
                                            } catch (IOException e7) {
                                                e7.printStackTrace();
                                            }
                                        }
                                        if (httpURLConnectionA == null) {
                                            throw th;
                                        }
                                        httpURLConnectionA.disconnect();
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedInputStream2 = bufferedInputStream;
                                    this.cTh = false;
                                    if (randomAccessFile != null) {
                                        randomAccessFile.close();
                                    }
                                    if (bufferedInputStream2 != null) {
                                        bufferedInputStream2.close();
                                    }
                                    if (httpURLConnectionA == null) {
                                        throw th;
                                    }
                                    httpURLConnectionA.disconnect();
                                    throw th;
                                }
                            }
                            if (this.caY == this.baf && this.caY > 0) {
                                this.FL = 100;
                                apQ();
                                this.cTi.d(this);
                            }
                            if (this.cTf || this.cTg) {
                                this.cTi.c(this);
                                this.cTh = false;
                                this.cTh = false;
                                try {
                                    randomAccessFile.close();
                                } catch (IOException e8) {
                                    e8.printStackTrace();
                                }
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e9) {
                                    e9.printStackTrace();
                                }
                                if (httpURLConnectionA != null) {
                                    httpURLConnectionA.disconnect();
                                    return;
                                }
                                return;
                            }
                            this.cTh = false;
                            try {
                                randomAccessFile.close();
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                            if (httpURLConnectionA == null) {
                                return;
                            }
                            httpURLConnectionA.disconnect();
                            return;
                        }
                        this.cTi.c(this);
                        this.cTh = false;
                        this.cTh = false;
                        try {
                            randomAccessFile.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                        if (httpURLConnectionA != null) {
                            httpURLConnectionA.disconnect();
                            return;
                        }
                        return;
                    } catch (Exception e13) {
                        e = e13;
                        bufferedInputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        this.cTh = false;
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        if (bufferedInputStream2 != null) {
                            bufferedInputStream2.close();
                        }
                        if (httpURLConnectionA == null) {
                            throw th;
                        }
                        httpURLConnectionA.disconnect();
                        throw th;
                    }
                } catch (Exception e14) {
                    e = e14;
                    httpURLConnectionA = null;
                    bufferedInputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    httpURLConnectionA = null;
                }
            }
            this.cTi.a(this, new Exception("savepath or downloadurl is null"));
            this.cTh = false;
            this.cTh = false;
        } catch (Exception e15) {
            e = e15;
            httpURLConnectionA = null;
            bufferedInputStream = null;
        } catch (Throwable th5) {
            th = th5;
            randomAccessFile = null;
            httpURLConnectionA = null;
        }
    }

    public String toString() {
        return "bundleName: " + this.bundleName;
    }
}
