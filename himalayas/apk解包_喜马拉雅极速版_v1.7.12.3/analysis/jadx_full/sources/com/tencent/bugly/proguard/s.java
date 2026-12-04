package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.vivo.push.util.VivoPushException;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static s f3492b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, String> f3493a = null;
    private Context c;

    private s(Context context) {
        this.c = context;
    }

    public static s a(Context context) {
        if (f3492b == null) {
            f3492b = new s(context);
        }
        return f3492b;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x018c A[Catch: all -> 0x017f, TRY_LEAVE, TryCatch #12 {all -> 0x017f, blocks: (B:23:0x009b, B:25:0x00a3, B:29:0x00b4, B:28:0x00b2, B:49:0x00dd, B:51:0x00e5, B:65:0x0118, B:67:0x0122, B:81:0x0141, B:85:0x0164, B:103:0x0186, B:105:0x018c), top: B:139:0x009b }] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final byte[] a(String str, byte[] bArr, v vVar, Map<String, String> map) {
        int i;
        int i2;
        byte[] bArr2 = null;
        int i3 = 0;
        if (str == null) {
            x.e("Failed for no URL.", new Object[0]);
            return null;
        }
        long length = bArr == null ? 0L : bArr.length;
        int i4 = 1;
        x.c("request: %s, send: %d (pid=%d | tid=%d)", str, Long.valueOf(length), Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        String str2 = str;
        int i5 = 0;
        int i6 = 0;
        boolean z = false;
        while (i5 <= 0 && i6 <= 0) {
            if (z) {
                i = i5;
                z = false;
            } else {
                int i7 = i5 + 1;
                if (i7 > i4) {
                    x.c("try time: " + i7, new Object[i3]);
                    SystemClock.sleep(((long) new Random(System.currentTimeMillis()).nextInt(VivoPushException.REASON_CODE_ACCESS)) + 10000);
                }
                i = i7;
            }
            String strC = com.tencent.bugly.crashreport.common.info.b.c(this.c);
            if (strC == null) {
                x.d("Failed to request for network not avail", new Object[i3]);
                i5 = i;
                i4 = 1;
            } else {
                vVar.a(length);
                HttpURLConnection httpURLConnectionA = a(str2, bArr, strC, map);
                if (httpURLConnectionA != null) {
                    try {
                        try {
                            try {
                                int responseCode = httpURLConnectionA.getResponseCode();
                                if (responseCode == 200) {
                                    this.f3493a = a(httpURLConnectionA);
                                    byte[] bArrB = b(httpURLConnectionA);
                                    vVar.b(bArrB == null ? 0L : bArrB.length);
                                    try {
                                        httpURLConnectionA.disconnect();
                                    } catch (Throwable th) {
                                        if (!x.a(th)) {
                                            th.printStackTrace();
                                        }
                                    }
                                    return bArrB;
                                }
                                if (responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307) {
                                    try {
                                        String headerField = httpURLConnectionA.getHeaderField("Location");
                                        if (headerField == null) {
                                            try {
                                                x.e("Failed to redirect: %d" + responseCode, new Object[0]);
                                                try {
                                                    httpURLConnectionA.disconnect();
                                                    return null;
                                                } catch (Throwable th2) {
                                                    if (x.a(th2)) {
                                                        return null;
                                                    }
                                                    th2.printStackTrace();
                                                    return null;
                                                }
                                            } catch (IOException e) {
                                                e = e;
                                                z = true;
                                            }
                                        } else {
                                            i6++;
                                            try {
                                                Object[] objArr = new Object[2];
                                                objArr[0] = Integer.valueOf(responseCode);
                                                try {
                                                    objArr[1] = headerField;
                                                    x.c("redirect code: %d ,to:%s", objArr);
                                                    str2 = headerField;
                                                    i2 = 0;
                                                    z = true;
                                                } catch (IOException e2) {
                                                    e = e2;
                                                    str2 = headerField;
                                                    i = 0;
                                                    z = true;
                                                }
                                            } catch (IOException e3) {
                                                e = e3;
                                            }
                                        }
                                    } catch (IOException e4) {
                                        e = e4;
                                    }
                                } else {
                                    i2 = i;
                                }
                                try {
                                    x.d("response code " + responseCode, new Object[0]);
                                    length = length;
                                    long contentLength = httpURLConnectionA.getContentLength();
                                    if (contentLength < 0) {
                                        contentLength = 0;
                                    }
                                    try {
                                        vVar.b(contentLength);
                                        try {
                                            httpURLConnectionA.disconnect();
                                        } catch (Throwable th3) {
                                            if (!x.a(th3)) {
                                                th3.printStackTrace();
                                            }
                                        }
                                        i5 = i2;
                                    } catch (IOException e5) {
                                        e = e5;
                                        i = i2;
                                        if (!x.a(e)) {
                                            e.printStackTrace();
                                        }
                                        httpURLConnectionA.disconnect();
                                        i5 = i;
                                    }
                                } catch (IOException e6) {
                                    e = e6;
                                    length = length;
                                }
                                i3 = 0;
                            } catch (IOException e7) {
                                e = e7;
                            }
                            i3 = 0;
                        } catch (Throwable th4) {
                            try {
                                httpURLConnectionA.disconnect();
                                throw th4;
                            } catch (Throwable th5) {
                                if (x.a(th5)) {
                                    throw th4;
                                }
                                th5.printStackTrace();
                                throw th4;
                            }
                        }
                        httpURLConnectionA.disconnect();
                    } catch (Throwable th6) {
                        if (!x.a(th6)) {
                            th6.printStackTrace();
                        }
                    }
                    if (!x.a(e)) {
                        e.printStackTrace();
                    }
                    i5 = i;
                } else {
                    length = length;
                    i3 = 0;
                    x.c("Failed to execute post.", new Object[0]);
                    vVar.b(0L);
                    i5 = i;
                }
                length = length;
                bArr2 = null;
                i4 = 1;
            }
        }
        return bArr2;
    }

    private static Map<String, String> a(HttpURLConnection httpURLConnection) {
        HashMap map = new HashMap();
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        if (headerFields == null || headerFields.size() == 0) {
            return null;
        }
        for (String str : headerFields.keySet()) {
            List<String> list = headerFields.get(str);
            if (list.size() > 0) {
                map.put(str, list.get(0));
            }
        }
        return map;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static byte[] b(HttpURLConnection httpURLConnection) throws Throwable {
        BufferedInputStream bufferedInputStream;
        if (httpURLConnection == null) {
            return null;
        }
        try {
            bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
            try {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
                    while (true) {
                        int i = bufferedInputStream.read(bArr);
                        if (i <= 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                        th = th;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                        throw th;
                    }
                    byteArrayOutputStream.flush();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    return byteArray;
                } catch (Throwable th3) {
                    th = th3;
                    if (!x.a(th)) {
                        th.printStackTrace();
                    }
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            bufferedInputStream = null;
        }
    }

    private HttpURLConnection a(String str, byte[] bArr, String str2, Map<String, String> map) {
        if (str == null) {
            x.e("destUrl is null.", new Object[0]);
            return null;
        }
        HttpURLConnection httpURLConnectionA = a(str2, str);
        if (httpURLConnectionA == null) {
            x.e("Failed to get HttpURLConnection object.", new Object[0]);
            return null;
        }
        try {
            httpURLConnectionA.setRequestProperty("wup_version", "3.0");
            if (map != null && map.size() > 0) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    httpURLConnectionA.setRequestProperty(entry.getKey(), URLEncoder.encode(entry.getValue(), "utf-8"));
                }
            }
            httpURLConnectionA.setRequestProperty("A37", URLEncoder.encode(str2, "utf-8"));
            httpURLConnectionA.setRequestProperty("A38", URLEncoder.encode(str2, "utf-8"));
            OutputStream outputStream = httpURLConnectionA.getOutputStream();
            if (bArr == null) {
                outputStream.write(0);
            } else {
                outputStream.write(bArr);
            }
            return httpURLConnectionA;
        } catch (Throwable th) {
            if (!x.a(th)) {
                th.printStackTrace();
            }
            x.e("Failed to upload, please check your network.", new Object[0]);
            return null;
        }
    }

    private static HttpURLConnection a(String str, String str2) {
        HttpURLConnection httpURLConnection;
        try {
            URL url = new URL(str2);
            if (str != null && str.toLowerCase(Locale.US).contains("wap")) {
                httpURLConnection = (HttpURLConnection) url.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(System.getProperty("http.proxyHost"), Integer.parseInt(System.getProperty("http.proxyPort")))));
            } else {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            }
            httpURLConnection.setConnectTimeout(30000);
            httpURLConnection.setReadTimeout(VivoPushException.REASON_CODE_ACCESS);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(false);
            return httpURLConnection;
        } catch (Throwable th) {
            if (x.a(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }
}
