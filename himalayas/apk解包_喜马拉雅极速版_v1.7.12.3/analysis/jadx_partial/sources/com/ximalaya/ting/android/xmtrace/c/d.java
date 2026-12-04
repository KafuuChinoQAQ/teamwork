package com.ximalaya.ting.android.xmtrace.c;

import android.text.TextUtils;
import b.k;
import b.n;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.aa;
import okhttp3.ab;
import okhttp3.ac;
import okhttp3.u;
import okhttp3.v;
import okhttp3.x;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static String a(byte[] bArr, String str, com.ximalaya.ting.android.xmtrace.b bVar) throws IOException {
        x xVarJu;
        Map<String, String> mapIl;
        ac acVar;
        x xVarADl;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (bVar != null) {
                try {
                    try {
                        xVarJu = bVar.ju(str);
                        mapIl = bVar.Il();
                    } catch (IOException e) {
                        e = e;
                        acVar = null;
                        if (acVar == null) {
                        }
                        throw e;
                    }
                } catch (EOFException e2) {
                    f.d("NetUtil", "连接网络失败，正在重试 " + e2.getMessage());
                    return null;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    return null;
                }
            } else {
                mapIl = null;
                xVarJu = null;
            }
            if (xVarJu == null) {
                xVarADl = new x.a().b(30L, TimeUnit.SECONDS).c(30L, TimeUnit.SECONDS).c(new a()).aDl();
            } else {
                xVarADl = xVarJu.aDk().c(new a()).b(30L, TimeUnit.SECONDS).c(30L, TimeUnit.SECONDS).aDl();
            }
            aa.a aVarB = new aa.a().ox(str).bA("Content-Type", "text/json;charset=utf-8").b(ab.a(v.ot("text/json;charset=utf-8"), bArr));
            if (mapIl != null && mapIl.size() > 0) {
                for (Map.Entry<String, String> entry : mapIl.entrySet()) {
                    aVarB.bA(entry.getKey(), entry.getValue());
                }
            }
            ac acVarACb = xVarADl.g(aVarB.aDB()).aCb();
            try {
                if (acVarACb.isSuccessful()) {
                    return acVarACb.aDE().string();
                }
                return (acVarACb.aDD() < 500 || acVarACb.aDD() <= 599) ? null : null;
            } catch (IOException e4) {
                acVar = acVarACb;
                e = e4;
                if (acVar == null && acVar.aDD() >= 500 && acVar.aDD() <= 599) {
                    f.d("NetUtil", "Service Unavailable " + e.getMessage());
                    return null;
                }
                throw e;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void a(String str, String str2, com.ximalaya.ting.android.xmtrace.b bVar) throws IOException {
        x xVarJu;
        x xVarADl;
        try {
            if (bVar != null) {
                try {
                    xVarJu = bVar.ju(str);
                } catch (EOFException | IOException unused) {
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            } else {
                xVarJu = null;
            }
            if (xVarJu == null) {
                xVarADl = new x.a().b(15000L, TimeUnit.MILLISECONDS).c(15000L, TimeUnit.MILLISECONDS).aDl();
            } else {
                xVarADl = xVarJu.aDk().b(15000L, TimeUnit.MILLISECONDS).c(15000L, TimeUnit.MILLISECONDS).aDl();
            }
            xVarADl.g(new aa.a().ox(str).bA("Content-Type", "text/json;charset=utf-8").b(ab.a(v.ot("application/json"), str2)).aDB()).aCb();
        } catch (Throwable th) {
            throw th;
        }
    }

    public static byte[] a(String str, com.ximalaya.ting.android.xmtrace.b bVar) throws Throwable {
        InputStream inputStreamByteStream;
        int i = 0;
        HttpURLConnection httpURLConnection = null;
        byte[] bArrR = null;
        x xVarADl = null;
        Map<String, String> mapIl = null;
        ac acVarACb = null;
        boolean z = false;
        while (i < 2 && !z) {
            if (bVar != null) {
                xVarADl = bVar.ju(str);
                mapIl = bVar.Il();
            }
            if (xVarADl == null) {
                xVarADl = new x.a().b(com.umeng.commonsdk.proguard.c.d, TimeUnit.MILLISECONDS).c(com.umeng.commonsdk.proguard.c.d, TimeUnit.MILLISECONDS).aDl();
            } else {
                xVarADl = xVarADl.aDk().b(com.umeng.commonsdk.proguard.c.d, TimeUnit.MILLISECONDS).c(com.umeng.commonsdk.proguard.c.d, TimeUnit.MILLISECONDS).aDl();
            }
            aa.a aVarADz = new aa.a().ox(str).aDz();
            if (mapIl != null && mapIl.size() > 0) {
                for (Map.Entry<String, String> entry : mapIl.entrySet()) {
                    aVarADz.bA(entry.getKey(), entry.getValue());
                }
            }
            try {
                try {
                    acVarACb = xVarADl.g(aVarADz.aDB()).aCb();
                    if (acVarACb.aDD() == 304) {
                        throw new com.ximalaya.ting.android.xmtrace.b.a("服务器没有更新的配置文件，不需要下载");
                    }
                    if (acVarACb.aDD() == 200 && acVarACb.isSuccessful()) {
                        inputStreamByteStream = acVarACb.aDE().byteStream();
                        try {
                            try {
                                bArrR = r(inputStreamByteStream);
                                inputStreamByteStream.close();
                                z = true;
                            } catch (Throwable th) {
                                th = th;
                                if (inputStreamByteStream != null) {
                                    try {
                                        inputStreamByteStream.close();
                                    } catch (IOException e) {
                                        e.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        } catch (com.ximalaya.ting.android.xmtrace.b.a e2) {
                            throw e2;
                        } catch (EOFException e3) {
                            e = e3;
                            f.d("NetUtil", "连接网络失败，正在重试 " + e.getMessage());
                            i++;
                            if (inputStreamByteStream != null) {
                                try {
                                    inputStreamByteStream.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                        } catch (IOException e5) {
                            e = e5;
                            if (acVarACb != null && acVarACb.aDD() >= 500 && acVarACb.aDD() <= 599) {
                                throw new com.ximalaya.ting.android.xmtrace.b.b("Service Unavailable", httpURLConnection.getHeaderField("Retry-After"));
                            }
                            throw e;
                        }
                    } else {
                        throw new EOFException();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStreamByteStream = null;
                }
            } catch (com.ximalaya.ting.android.xmtrace.b.a e6) {
                throw e6;
            } catch (EOFException e7) {
                e = e7;
                inputStreamByteStream = null;
            } catch (IOException e8) {
                e = e8;
            }
        }
        if (i >= 2) {
            f.v("NetUtil", "连接服务器失败，请求重试次数： " + i);
        }
        return bArrR;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0122 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x011b A[SYNTHETIC] */
    public static String b(String str, String str2, com.ximalaya.ting.android.xmtrace.b bVar) throws Throwable {
        boolean z;
        InputStream inputStream;
        int i = 0;
        InputStream inputStream2 = null;
        x xVarADl = null;
        Map<String, String> mapIl = null;
        ac acVarACb = null;
        for (boolean z2 = false; i < 2 && !z2; z2 = z) {
            if (bVar != null) {
                xVarADl = bVar.ju(str);
                mapIl = bVar.Il();
            }
            if (xVarADl == null) {
                xVarADl = new x.a().b(20L, TimeUnit.SECONDS).c(20L, TimeUnit.SECONDS).aDl();
            } else {
                xVarADl = xVarADl.aDk().b(20L, TimeUnit.SECONDS).c(20L, TimeUnit.SECONDS).aDl();
            }
            aa.a aVarB = new aa.a().ox(str).b(ab.a(v.ot("application/json"), str2));
            if (mapIl != null && mapIl.size() > 0) {
                for (Map.Entry<String, String> entry : mapIl.entrySet()) {
                    aVarB.bA(entry.getKey(), entry.getValue());
                }
            }
            z = true;
            try {
                try {
                    try {
                        acVarACb = xVarADl.g(aVarB.aDB()).aCb();
                        if (acVarACb.aDD() == 200 && acVarACb.isSuccessful()) {
                            InputStream inputStreamByteStream = acVarACb.aDE().byteStream();
                            try {
                                byte[] bArrR = r(inputStreamByteStream);
                                inputStreamByteStream.close();
                                try {
                                    return new String(bArrR, "utf-8");
                                } catch (EOFException e) {
                                    e = e;
                                    inputStream = null;
                                    try {
                                        f.d("NetUtil", "连接网络失败，正在重试 " + e.getMessage());
                                        i++;
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (IOException e2) {
                                                e2.printStackTrace();
                                            }
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        inputStream2 = inputStream;
                                        if (inputStream2 != null) {
                                            try {
                                                inputStream2.close();
                                            } catch (IOException e3) {
                                                e3.printStackTrace();
                                            }
                                        }
                                        throw th;
                                    }
                                }
                            } catch (EOFException e4) {
                                z = z2;
                                inputStream = inputStreamByteStream;
                                e = e4;
                                f.d("NetUtil", "连接网络失败，正在重试 " + e.getMessage());
                                i++;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                            } catch (IOException e5) {
                                e = e5;
                                if (acVarACb != null && acVarACb.aDD() >= 500 && acVarACb.aDD() <= 599) {
                                    throw new com.ximalaya.ting.android.xmtrace.b.b("Service Unavailable", acVarACb.ov("Retry-After"));
                                }
                                throw e;
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream2 = inputStreamByteStream;
                                if (inputStream2 != null) {
                                    inputStream2.close();
                                }
                                throw th;
                            }
                        } else {
                            throw new EOFException();
                        }
                    } catch (EOFException e6) {
                        e = e6;
                        z = z2;
                    }
                } catch (IOException e7) {
                    e = e7;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        if (i >= 2) {
            f.v("NetUtil", "连接服务器失败，请求重试次数： " + i);
        }
        return null;
    }

    private static byte[] r(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr, 0, bArr.length);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    static class a implements u {
        a() {
        }

        @Override // okhttp3.u
        public ac a(u.a aVar) throws IOException {
            aa aaVarACa = aVar.aCa();
            if (aaVarACa.aDv() == null || aaVarACa.ov("Content-Encoding") != null) {
                return aVar.h(aaVarACa);
            }
            return aVar.h(aaVarACa.aDx().bz("Content-Encoding", "gzip").a(aaVarACa.aDt(), a(aaVarACa.aDv())).aDB());
        }

        private ab a(final ab abVar) {
            return new ab() { // from class: com.ximalaya.ting.android.xmtrace.c.d.a.1
                @Override // okhttp3.ab
                public long contentLength() {
                    return -1L;
                }

                @Override // okhttp3.ab
                public v Jy() {
                    return abVar.Jy();
                }

                @Override // okhttp3.ab
                public void a(b.d dVar) throws IOException {
                    b.d dVarB = n.b(new k(dVar));
                    abVar.a(dVarB);
                    dVarB.close();
                }
            };
        }
    }
}
