package com.huawei.hms.update.b;

import com.coloros.mcssdk.mode.Message;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes.dex */
public class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HttpURLConnection f2917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile int f2918b = -1;

    @Override // com.huawei.hms.update.b.d
    public void a() {
        this.f2918b = -1;
        HttpURLConnection httpURLConnection = this.f2917a;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    @Override // com.huawei.hms.update.b.d
    public void b() {
        this.f2918b = 1;
    }

    @Override // com.huawei.hms.update.b.d
    public int a(String str, InputStream inputStream, OutputStream outputStream) throws Throwable {
        OutputStream outputStream2;
        InputStream inputStream2 = null;
        try {
            a(str);
            this.f2917a.setRequestMethod("POST");
            outputStream2 = this.f2917a.getOutputStream();
            try {
                a(inputStream, outputStream2);
                outputStream2.flush();
                int responseCode = this.f2917a.getResponseCode();
                if (responseCode == 200) {
                    inputStream2 = this.f2917a.getInputStream();
                    a(new BufferedInputStream(inputStream2, Message.MESSAGE_BASE), outputStream);
                    outputStream.flush();
                }
                com.huawei.hms.c.c.a(inputStream2);
                com.huawei.hms.c.c.a(outputStream2);
                return responseCode;
            } catch (Throwable th) {
                th = th;
                com.huawei.hms.c.c.a(inputStream2);
                com.huawei.hms.c.c.a(outputStream2);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = null;
        }
    }

    @Override // com.huawei.hms.update.b.d
    public int a(String str, OutputStream outputStream) throws IOException, a {
        return a(str, outputStream, 0, 0);
    }

    @Override // com.huawei.hms.update.b.d
    public int a(String str, OutputStream outputStream, int i, int i2) throws IOException, a {
        InputStream inputStream = null;
        try {
            a(str);
            this.f2917a.setRequestMethod("GET");
            if (i > 0) {
                this.f2917a.addRequestProperty("Range", "bytes=" + i + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i2);
            }
            int responseCode = this.f2917a.getResponseCode();
            if ((i > 0 && responseCode == 206) || (i <= 0 && responseCode == 200)) {
                inputStream = this.f2917a.getInputStream();
                a(new BufferedInputStream(inputStream, Message.MESSAGE_BASE), outputStream);
                outputStream.flush();
            }
            return responseCode;
        } finally {
            com.huawei.hms.c.c.a(inputStream);
        }
    }

    private void a(String str) throws IOException {
        if (this.f2918b == 0) {
            com.huawei.hms.support.log.a.d("HttpRequestHelper", "Not allowed to repeat open http(s) connection.");
        }
        this.f2917a = (HttpURLConnection) new URL(str).openConnection();
        HttpURLConnection httpURLConnection = this.f2917a;
        if (httpURLConnection instanceof HttpsURLConnection) {
            c.a((HttpsURLConnection) httpURLConnection);
        }
        this.f2917a.setConnectTimeout(30000);
        this.f2917a.setReadTimeout(30000);
        this.f2917a.setDoInput(true);
        this.f2917a.setDoOutput(true);
        this.f2917a.setUseCaches(false);
        this.f2918b = 0;
    }

    private void a(InputStream inputStream, OutputStream outputStream) throws IOException, a {
        byte[] bArr = new byte[Message.MESSAGE_BASE];
        do {
            int i = inputStream.read(bArr);
            if (-1 == i) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        } while (this.f2918b != 1);
        throw new a("HTTP(s) request was canceled.");
    }
}
