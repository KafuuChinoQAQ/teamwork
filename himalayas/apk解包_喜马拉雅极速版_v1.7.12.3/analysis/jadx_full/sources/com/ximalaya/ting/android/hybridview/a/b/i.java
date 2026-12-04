package com.ximalaya.ting.android.hybridview.a.b;

import android.os.SystemClock;
import android.util.Log;
import com.coloros.mcssdk.mode.Message;
import com.ximalaya.ting.android.hybridview.component.Component;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    private static final String cGC = com.ximalaya.ting.android.hybridview.f.aiX().getFileStreamPath("tmp").getAbsolutePath();
    private File cGD;

    public interface a {
        void e(int i, long j, long j2);
    }

    public i() {
        com.ximalaya.ting.android.hybridview.h.f.akD();
        this.cGD = new File(cGC);
    }

    /* JADX WARN: Code duplicated, block: B:107:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0193  */
    /* JADX WARN: Code duplicated, block: B:81:0x0198  */
    /* JADX WARN: Code duplicated, block: B:88:0x0188 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x017d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public File a(Component component, a aVar) throws Exception {
        Throwable th;
        HttpURLConnection httpURLConnection;
        FileOutputStream fileOutputStream;
        int i;
        String hexString = Integer.toHexString(new Random(System.currentTimeMillis()).nextInt(61440) + Message.MESSAGE_BASE);
        File file = new File(this.cGD, component.getVersion() + "." + hexString);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        InputStream inputStream = null;
        try {
            String host = new URL(component.getUrl()).getHost();
            httpURLConnection = (HttpURLConnection) new URL(component.getUrl()).openConnection();
            try {
                httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                httpURLConnection.setRequestProperty("Host", host);
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.setReadTimeout(15000);
                try {
                    httpURLConnection.getRequestProperties();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                httpURLConnection.connect();
                InputStream inputStream2 = httpURLConnection.getInputStream();
                try {
                    int contentLength = httpURLConnection.getContentLength();
                    if (contentLength == -1) {
                        contentLength = 1048576;
                    }
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[Message.MESSAGE_BASE];
                        float f = 0.0f;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        while (!Thread.currentThread().isInterrupted() && (i = inputStream2.read(bArr, 0, bArr.length)) != -1) {
                            fileOutputStream.write(bArr, 0, i);
                            float f2 = f + i;
                            if (aVar != null) {
                                aVar.e((int) ((f2 / contentLength) * 100.0f), ((long) (f2 / (SystemClock.elapsedRealtime() - jElapsedRealtime))) * 1000, contentLength);
                            }
                            f = f2;
                        }
                        if (Thread.currentThread().isInterrupted()) {
                            throw new InterruptedIOException();
                        }
                        if (aVar != null) {
                            aVar.e(100, 0L, contentLength);
                        }
                        Log.d("comp_downloader", "[down] download success: " + component.getID() + " from " + component.getUrl());
                        try {
                            fileOutputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return file;
                    } catch (Exception e3) {
                        e = e3;
                        inputStream = inputStream2;
                        try {
                            Log.w("comp_downloader", "[down] fail to download: " + component.getID() + " from " + component.getUrl(), e);
                            throw e;
                        } catch (Throwable th3) {
                            th = th3;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                }
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            if (0 == 0) {
                                com.ximalaya.ting.android.hybridview.h.b.x(file);
                                throw th;
                            }
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        inputStream = inputStream2;
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        if (0 == 0) {
                            com.ximalaya.ting.android.hybridview.h.b.x(file);
                            throw th;
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    fileOutputStream = null;
                } catch (Throwable th5) {
                    th = th5;
                    fileOutputStream = null;
                }
            } catch (Exception e7) {
                e = e7;
                fileOutputStream = null;
                Log.w("comp_downloader", "[down] fail to download: " + component.getID() + " from " + component.getUrl(), e);
                throw e;
            } catch (Throwable th6) {
                th = th6;
                fileOutputStream = null;
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                if (0 == 0) {
                    com.ximalaya.ting.android.hybridview.h.b.x(file);
                    throw th;
                }
                throw th;
            }
        } catch (Exception e8) {
            e = e8;
            httpURLConnection = null;
            fileOutputStream = null;
        } catch (Throwable th7) {
            th = th7;
            httpURLConnection = null;
            fileOutputStream = null;
        }
    }
}
