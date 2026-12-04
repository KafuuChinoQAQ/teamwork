package com.tencent.smtt.utils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
final class i extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f3848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ d.a f3849b;

    i(String str, d.a aVar) {
        this.f3848a = str;
        this.f3849b = aVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStream = null;
        fileOutputStreamD = null;
        FileOutputStream fileOutputStreamD = null;
        inputStream = null;
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("http://soft.tbs.imtt.qq.com/17421/tbs_res_imtt_tbs_DebugPlugin_DebugPlugin.tbs").openConnection();
                int contentLength = httpURLConnection.getContentLength();
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.connect();
                InputStream inputStream2 = httpURLConnection.getInputStream();
                try {
                    fileOutputStreamD = k.d(new File(this.f3848a));
                    byte[] bArr = new byte[8192];
                    int i = 0;
                    while (true) {
                        int i2 = inputStream2.read(bArr);
                        if (i2 <= 0) {
                            break;
                        }
                        i += i2;
                        fileOutputStreamD.write(bArr, 0, i2);
                        this.f3849b.a((i * 100) / contentLength);
                    }
                    this.f3849b.a();
                    try {
                        inputStream2.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    fileOutputStreamD.close();
                } catch (Exception e2) {
                    e = e2;
                    fileOutputStream = fileOutputStreamD;
                    inputStream = inputStream2;
                    try {
                        e.printStackTrace();
                        this.f3849b.a(e);
                        try {
                            inputStream.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                        fileOutputStream.close();
                    } catch (Throwable th) {
                        th = th;
                        try {
                            inputStream.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (Exception e5) {
                            e5.printStackTrace();
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStreamD;
                    inputStream = inputStream2;
                    inputStream.close();
                    fileOutputStream.close();
                    throw th;
                }
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        } catch (Exception e7) {
            e = e7;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }
}
