package com.bytedance.tea.crash.upload;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.embedapplog.util.TTEncryptUtils;
import com.bytedance.tea.crash.g.j;
import com.bytedance.tea.crash.h;
import com.tencent.smtt.sdk.TbsListener;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.LinkedList;
import java.util.Map;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f2406a = false;
    private static c aHg;

    public static boolean a() {
        return true;
    }

    public static boolean b() {
        return true;
    }

    public static f a(long j, String str, byte[] bArr, a aVar, String str2, boolean z) throws IOException {
        byte[] bArrA;
        String str3;
        String str4;
        String str5;
        byte[] bArr2;
        if (str == null) {
            return new f(TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM);
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        int length = bArr.length;
        if (a.GZIP == aVar && length > 128) {
            bArrA = b(bArr);
            str3 = "gzip";
        } else if (a.DEFLATER != aVar || length <= 128) {
            bArrA = bArr;
            str3 = null;
        } else {
            bArrA = a(bArr);
            str3 = "deflate";
        }
        if (bArrA == null) {
            return new f(TbsListener.ErrorCode.APK_PATH_ERROR);
        }
        if (z) {
            byte[] bArrA2 = TTEncryptUtils.a(bArrA, bArrA.length);
            if (bArrA2 != null) {
                if (TextUtils.isEmpty(new URL(str).getQuery())) {
                    if (!str.endsWith("?")) {
                        str = str + "?";
                    }
                } else if (!str.endsWith("&")) {
                    str = str + "&";
                }
                bArr2 = bArrA2;
                str4 = str + "tt_data=a";
                str5 = "application/octet-stream;tt-data=a";
            } else {
                str4 = str;
                str5 = str2;
                bArr2 = bArrA;
            }
            return a(str4, bArr2, str5, str3, "POST", true, true);
        }
        return a(str, bArrA, str2, str3, "POST", true, false);
    }

    private static byte[] a(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        byte[] bArr2 = new byte[8192];
        while (!deflater.finished()) {
            byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
        }
        deflater.end();
        return byteArrayOutputStream.toByteArray();
    }

    private static byte[] b(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            j.h(th);
            return null;
        } finally {
            gZIPOutputStream.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x011f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x012c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static f a(String str, byte[] bArr, String str2, String str3, String str4, boolean z, boolean z2) throws Throwable {
        Throwable th;
        InputStream inputStream;
        Throwable th2;
        HttpURLConnection httpURLConnection;
        byte[] bArrC;
        DataOutputStream dataOutputStream;
        HttpURLConnection httpURLConnection2 = null;
        GZIPInputStream gZIPInputStream = null;
        inputStream = null;
        InputStream inputStream2 = null;
        try {
            if (aHg != null) {
                str = aHg.a(str, bArr);
            }
            LinkedList<Pair> linkedList = new LinkedList();
            httpURLConnection = (HttpURLConnection) (z2 ? new URL(com.bytedance.tea.a.a.a.a.b(str, linkedList)) : new URL(str)).openConnection();
            if (z2) {
                try {
                    if (!linkedList.isEmpty()) {
                        for (Pair pair : linkedList) {
                            if (pair != null) {
                                httpURLConnection.setRequestProperty((String) pair.first, (String) pair.second);
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection2 = httpURLConnection;
                    inputStream = null;
                    try {
                        j.h(th);
                        f fVar = new f(TbsListener.ErrorCode.UNZIP_OTHER_ERROR, th);
                        if (httpURLConnection2 != null) {
                            try {
                                httpURLConnection2.disconnect();
                            } catch (Exception unused) {
                            }
                        }
                        com.bytedance.tea.crash.g.f.a(inputStream);
                        return fVar;
                    } catch (Throwable th4) {
                        th2 = th4;
                        HttpURLConnection httpURLConnection3 = httpURLConnection2;
                        inputStream2 = inputStream;
                        httpURLConnection = httpURLConnection3;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        com.bytedance.tea.crash.g.f.a(inputStream2);
                        throw th2;
                    }
                }
            }
            if (z) {
                httpURLConnection.setDoOutput(true);
            } else {
                httpURLConnection.setDoOutput(false);
            }
            if (str2 != null) {
                httpURLConnection.setRequestProperty("Content-Type", str2);
            }
            if (str3 != null) {
                httpURLConnection.setRequestProperty("Content-Encoding", str3);
            }
            httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
            if (str4 == null) {
                throw new IllegalArgumentException("request method is not null");
            }
            httpURLConnection.setRequestMethod(str4);
            if (bArr != null && bArr.length > 0) {
                try {
                    dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                    try {
                        dataOutputStream.write(bArr);
                        dataOutputStream.flush();
                        com.bytedance.tea.crash.g.f.a(dataOutputStream);
                    } catch (Throwable th5) {
                        th = th5;
                        com.bytedance.tea.crash.g.f.a(dataOutputStream);
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    dataOutputStream = null;
                }
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode != 200) {
                f fVar2 = new f(TbsListener.ErrorCode.UNZIP_IO_ERROR, "http response code " + responseCode);
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Exception unused2) {
                    }
                }
                com.bytedance.tea.crash.g.f.a(null);
                return fVar2;
            }
            InputStream inputStream3 = httpURLConnection.getInputStream();
            try {
                if ("gzip".equalsIgnoreCase(httpURLConnection.getContentEncoding())) {
                    try {
                        GZIPInputStream gZIPInputStream2 = new GZIPInputStream(inputStream3);
                        try {
                            bArrC = c(gZIPInputStream2);
                            com.bytedance.tea.crash.g.f.a(gZIPInputStream2);
                        } catch (Throwable th7) {
                            th = th7;
                            gZIPInputStream = gZIPInputStream2;
                            com.bytedance.tea.crash.g.f.a(gZIPInputStream);
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } else {
                    bArrC = c(inputStream3);
                }
                f fVarE = e(bArrC);
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Exception unused3) {
                    }
                }
                com.bytedance.tea.crash.g.f.a(inputStream3);
                return fVarE;
            } catch (Throwable th9) {
                inputStream2 = inputStream3;
                th2 = th9;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                com.bytedance.tea.crash.g.f.a(inputStream2);
                throw th2;
            }
        } catch (Throwable th10) {
            th = th10;
            inputStream = null;
        }
    }

    private static f e(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return new f(TbsListener.ErrorCode.APK_VERSION_ERROR);
        }
        String str = new String(bArr, Charset.forName("utf-8"));
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.length() > 0) {
                return new f(0, jSONObject);
            }
            return new f(TbsListener.ErrorCode.APK_INVALID, str);
        } catch (JSONException unused) {
            return new f(TbsListener.ErrorCode.APK_INVALID, str);
        }
    }

    public static f l(String str, String str2) {
        return f(str, str2, b());
    }

    public static f m(String str, String str2) {
        return f(str, str2, a());
    }

    public static f d(String str, String str2, String str3) {
        try {
            e eVar = new e(str, "UTF-8", true);
            eVar.a("json", str2);
            eVar.a("file", new File(str3));
            String strA = eVar.a();
            try {
                JSONObject jSONObject = new JSONObject(strA);
                if ("succ".equals(jSONObject.optString("succ_kind"))) {
                    return new f(0, jSONObject);
                }
                return new f(TbsListener.ErrorCode.APK_INVALID, strA);
            } catch (JSONException e) {
                return new f(TbsListener.ErrorCode.UNZIP_DIR_ERROR, e);
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            return new f(TbsListener.ErrorCode.UNZIP_OTHER_ERROR);
        }
    }

    public static String a(Map map) {
        return h.vy().a();
    }

    public static f f(String str, String str2, boolean z) {
        try {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                return a(2097152L, str, str2.getBytes(), a.GZIP, "application/json; charset=utf-8", z);
            }
            return new f(TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM);
        } catch (Throwable th) {
            j.h(th);
            return new f(TbsListener.ErrorCode.UNZIP_OTHER_ERROR, th);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static byte[] c(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 != i) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                inputStream.close();
                try {
                    return byteArrayOutputStream.toByteArray();
                } finally {
                    com.bytedance.tea.crash.g.f.a(byteArrayOutputStream);
                }
            }
        }
    }

    public enum a {
        NONE(0),
        GZIP(1),
        DEFLATER(2);

        final int d;

        a(int i) {
            this.d = i;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.tea.crash.upload.b$b, reason: collision with other inner class name */
    public enum EnumC0080b {
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5);

        final int g;

        EnumC0080b(int i) {
            this.g = i;
        }
    }
}
