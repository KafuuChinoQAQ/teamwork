package cn.com.chinatelecom.account.api.b;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.SSLCertificateSocketFactory;
import android.os.Build;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.CtAuth;
import cn.com.chinatelecom.account.api.CtSetting;
import cn.com.chinatelecom.account.api.c.j;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1004a = "d";

    /* JADX WARN: Code duplicated, block: B:120:0x02f2 A[Catch: Exception -> 0x02ee, TryCatch #2 {Exception -> 0x02ee, blocks: (B:116:0x02ea, B:120:0x02f2, B:122:0x02f7), top: B:127:0x02ea }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02f7 A[Catch: Exception -> 0x02ee, TRY_LEAVE, TryCatch #2 {Exception -> 0x02ee, blocks: (B:116:0x02ea, B:120:0x02f2, B:122:0x02f7), top: B:127:0x02ea }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.net.Network] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25, types: [java.io.InputStreamReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.io.InputStreamReader] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static f a(Context context, String str, Network network, String str2) throws Throwable {
        ?? r11;
        ?? r12;
        f fVar = new f();
        String str3 = "";
        BufferedReader bufferedReader = null;
        int connTimeout = CtSetting.getConnTimeout(null);
        int readTimeout = CtSetting.getReadTimeout(null);
        try {
            try {
                try {
                    URL url = new URL(str);
                    HttpURLConnection httpURLConnection = (HttpURLConnection) ((network == 0 || Build.VERSION.SDK_INT < 21) ? url.openConnection() : network.openConnection(url));
                    httpURLConnection.setRequestProperty("accept", "*/*");
                    httpURLConnection.setRequestProperty("connection", "Keep-Alive");
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setDoOutput(false);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setConnectTimeout(connTimeout);
                    httpURLConnection.setReadTimeout(readTimeout);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.addRequestProperty("Accept-Charset", "UTF-8");
                    httpURLConnection.connect();
                    if (httpURLConnection.getResponseCode() == 302) {
                        URL url2 = new URL(httpURLConnection.getHeaderField("Location"));
                        httpURLConnection = (HttpURLConnection) ((network == 0 || Build.VERSION.SDK_INT < 21) ? url2.openConnection() : network.openConnection(url2));
                        httpURLConnection.setRequestProperty("accept", "*/*");
                        httpURLConnection.setRequestProperty("connection", "Keep-Alive");
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.setDoOutput(false);
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.setConnectTimeout(connTimeout);
                        httpURLConnection.setReadTimeout(readTimeout);
                        httpURLConnection.setUseCaches(false);
                        httpURLConnection.addRequestProperty("Accept-Charset", "UTF-8");
                        httpURLConnection.connect();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        str = httpURLConnection.getInputStream();
                        try {
                            network = new InputStreamReader(str);
                            try {
                                BufferedReader bufferedReader2 = new BufferedReader(network);
                                while (true) {
                                    try {
                                        String line = bufferedReader2.readLine();
                                        if (line == null) {
                                            break;
                                        }
                                        str3 = str3 + line;
                                    } catch (SocketTimeoutException e) {
                                        e = e;
                                        bufferedReader = bufferedReader2;
                                        CtAuth.warn(f1004a, "SocketTimeoutException : " + e.getMessage(), e);
                                        cn.com.chinatelecom.account.api.c.f.a(str2).g("SocketTimeoutException -- " + e.getMessage()).a(80005).e("Socket超时异常");
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        if (network != 0) {
                                            network.close();
                                        }
                                        if (str != 0) {
                                            str.close();
                                        }
                                    } catch (UnknownHostException e2) {
                                        e = e2;
                                        bufferedReader = bufferedReader2;
                                        CtAuth.warn(f1004a, "UnknownHostException : " + e.getMessage(), e);
                                        cn.com.chinatelecom.account.api.c.f.a(str2).g("UnknownHostException -- " + e.getMessage()).a(80006).e("域名解析异常");
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        if (network != 0) {
                                            network.close();
                                        }
                                        if (str != 0) {
                                            str.close();
                                        }
                                    } catch (IOException e3) {
                                        e = e3;
                                        bufferedReader = bufferedReader2;
                                        CtAuth.warn(f1004a, "IOException : " + e.getMessage(), e);
                                        cn.com.chinatelecom.account.api.c.f.a(str2).g("IOException -- " + e.getMessage()).a(80007).e("IO异常");
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        if (network != 0) {
                                            network.close();
                                        }
                                        if (str != 0) {
                                            str.close();
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        bufferedReader = bufferedReader2;
                                        CtAuth.warn(f1004a, "Throwable : " + th.getMessage(), th);
                                        cn.com.chinatelecom.account.api.c.f.a(str2).g("Throwable -- " + th.getMessage()).a(80001).e("请求网络异常");
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        if (network != 0) {
                                            network.close();
                                        }
                                        if (str != 0) {
                                            str.close();
                                        }
                                    }
                                }
                                fVar.f1011a = 0;
                                fVar.f1012b = str3;
                                cn.com.chinatelecom.account.api.c.f.a(str2).a(0);
                                c cVarA = cn.com.chinatelecom.account.api.c.a.a(context, httpURLConnection, true);
                                if (cVarA != null) {
                                    fVar.c = cVarA.f1003b;
                                    fVar.d = cVarA.f1002a;
                                }
                                bufferedReader = bufferedReader2;
                                r11 = str;
                                r12 = network;
                            } catch (SocketTimeoutException e4) {
                                e = e4;
                            } catch (UnknownHostException e5) {
                                e = e5;
                            } catch (IOException e6) {
                                e = e6;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (SocketTimeoutException e7) {
                            e = e7;
                            network = 0;
                        } catch (UnknownHostException e8) {
                            e = e8;
                            network = 0;
                        } catch (IOException e9) {
                            e = e9;
                            network = 0;
                        } catch (Throwable th3) {
                            th = th3;
                            network = 0;
                        }
                    } else {
                        CtAuth.info(f1004a, "redirect 30002 Http response code : " + responseCode);
                        cn.com.chinatelecom.account.api.c.f.a(str2).g("redirect Http response code ：" + responseCode).a(80002).e("响应码错误-response code : " + responseCode);
                        r11 = 0;
                        r12 = 0;
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (r12 != 0) {
                        r12.close();
                    }
                    if (r11 != 0) {
                        r11.close();
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (SocketTimeoutException e10) {
                e = e10;
                str = 0;
                network = 0;
            } catch (UnknownHostException e11) {
                e = e11;
                str = 0;
                network = 0;
            } catch (IOException e12) {
                e = e12;
                str = 0;
                network = 0;
            } catch (Throwable th5) {
                th = th5;
                str = 0;
                network = 0;
            }
        } catch (Exception e13) {
            e13.printStackTrace();
        }
        return fVar;
    }

    /* JADX WARN: Not initialized variable reg: 16, insn: 0x01fc: MOVE (r11 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY]), block:B:102:0x01fb */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0204: MOVE (r11 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY]), block:B:105:0x0203 */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x020c: MOVE (r11 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY]), block:B:108:0x020b */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0214: MOVE (r11 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY]), block:B:111:0x0213 */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0279: MOVE (r11 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY]), block:B:132:0x0278 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11671. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private static cn.com.chinatelecom.account.api.b.f a(android.content.Context r19, java.lang.String r20, java.lang.String r21, cn.com.chinatelecom.account.api.CtSetting r22, android.net.Network r23, boolean r24, int r25, java.lang.String r26, java.lang.String r27, int r28) {
        /*
            Method dump skipped, instruction units count: 1167
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.chinatelecom.account.api.b.d.a(android.content.Context, java.lang.String, java.lang.String, cn.com.chinatelecom.account.api.CtSetting, android.net.Network, boolean, int, java.lang.String, java.lang.String, int):cn.com.chinatelecom.account.api.b.f");
    }

    private static f a(Context context, String str, String str2, CtSetting ctSetting, Network network, boolean z, int i, String str3, String str4, int i2, boolean z2, boolean z3) {
        return a(str) ? b(context, str, str2, ctSetting, network, z, i, str3, str4, i2, z2, z3) : a(context, str, str2, ctSetting, network, z, i, str3, str4, i2);
    }

    public static f a(Context context, String str, String str2, CtSetting ctSetting, Network network, boolean z, int i, String str3, String str4, boolean z2, boolean z3) {
        return a(context, str, str2, ctSetting, network, z, i, str3, str4, 1, z2, z3);
    }

    public static void a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED) == 0) {
                ((Boolean) Class.forName("android.net.ConnectivityManager").getMethod("requestRouteToHost", Integer.TYPE, Integer.TYPE).invoke(connectivityManager, 5, Integer.valueOf(e.a(e.b(str))))).booleanValue();
            }
        } catch (Throwable th) {
            CtAuth.warn(f1004a, "http doPost > requestUrlToRoute error", th);
        }
    }

    private static void a(HttpsURLConnection httpsURLConnection, final String str) {
        httpsURLConnection.setHostnameVerifier(new HostnameVerifier() { // from class: cn.com.chinatelecom.account.api.b.d.1
            @Override // javax.net.ssl.HostnameVerifier
            public boolean verify(String str2, SSLSession sSLSession) {
                return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
            }
        });
        httpsURLConnection.setSSLSocketFactory(new SSLSocketFactory() { // from class: cn.com.chinatelecom.account.api.b.d.2
            @Override // javax.net.SocketFactory
            public Socket createSocket(String str2, int i) {
                return null;
            }

            @Override // javax.net.SocketFactory
            public Socket createSocket(String str2, int i, InetAddress inetAddress, int i2) {
                return null;
            }

            @Override // javax.net.SocketFactory
            public Socket createSocket(InetAddress inetAddress, int i) {
                return null;
            }

            @Override // javax.net.SocketFactory
            public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) {
                return null;
            }

            @Override // javax.net.ssl.SSLSocketFactory
            @TargetApi(17)
            public Socket createSocket(Socket socket, String str2, int i, boolean z) {
                SSLSocket sSLSocket;
                try {
                    SSLCertificateSocketFactory sSLCertificateSocketFactory = (SSLCertificateSocketFactory) SSLCertificateSocketFactory.getDefault(0);
                    sSLSocket = (SSLSocket) sSLCertificateSocketFactory.createSocket(socket, str, i, z);
                    try {
                        sSLSocket.setEnabledProtocols(sSLSocket.getSupportedProtocols());
                        sSLCertificateSocketFactory.setHostname(sSLSocket, str);
                    } catch (Throwable th) {
                        th = th;
                        th.printStackTrace();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    sSLSocket = null;
                }
                return sSLSocket;
            }

            @Override // javax.net.ssl.SSLSocketFactory
            public String[] getDefaultCipherSuites() {
                return new String[0];
            }

            @Override // javax.net.ssl.SSLSocketFactory
            public String[] getSupportedCipherSuites() {
                return new String[0];
            }
        });
    }

    private static boolean a(String str) {
        return str.startsWith("https");
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0226  */
    /* JADX WARN: Code duplicated, block: B:128:0x022d  */
    /* JADX WARN: Code duplicated, block: B:130:0x0231  */
    /* JADX WARN: Code duplicated, block: B:136:0x0259  */
    /* JADX WARN: Code duplicated, block: B:147:0x0265  */
    /* JADX WARN: Code duplicated, block: B:162:0x02b1 A[Catch: Throwable -> 0x02c7, IOException -> 0x02cf, UnknownHostException -> 0x02d8, SocketTimeoutException -> 0x02e1, all -> 0x0347, TRY_LEAVE, TryCatch #21 {all -> 0x0347, blocks: (B:150:0x0297, B:162:0x02b1, B:173:0x02f2, B:175:0x0301), top: B:291:0x022b }] */
    /* JADX WARN: Code duplicated, block: B:172:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:178:0x0335 A[Catch: IOException -> 0x059f, TRY_ENTER, TryCatch #32 {IOException -> 0x059f, blocks: (B:232:0x0421, B:234:0x0426, B:244:0x049f, B:246:0x04a4, B:256:0x051d, B:258:0x0522, B:268:0x059b, B:272:0x05a4, B:178:0x0335, B:180:0x033a), top: B:288:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x033a A[Catch: IOException -> 0x059f, TRY_LEAVE, TryCatch #32 {IOException -> 0x059f, blocks: (B:232:0x0421, B:234:0x0426, B:244:0x049f, B:246:0x04a4, B:256:0x051d, B:258:0x0522, B:268:0x059b, B:272:0x05a4, B:178:0x0335, B:180:0x033a), top: B:288:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x03bb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:232:0x0421 A[Catch: IOException -> 0x059f, TRY_ENTER, TryCatch #32 {IOException -> 0x059f, blocks: (B:232:0x0421, B:234:0x0426, B:244:0x049f, B:246:0x04a4, B:256:0x051d, B:258:0x0522, B:268:0x059b, B:272:0x05a4, B:178:0x0335, B:180:0x033a), top: B:288:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x0426 A[Catch: IOException -> 0x059f, TRY_LEAVE, TryCatch #32 {IOException -> 0x059f, blocks: (B:232:0x0421, B:234:0x0426, B:244:0x049f, B:246:0x04a4, B:256:0x051d, B:258:0x0522, B:268:0x059b, B:272:0x05a4, B:178:0x0335, B:180:0x033a), top: B:288:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:240:0x0437 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:244:0x049f A[Catch: IOException -> 0x059f, TRY_ENTER, TryCatch #32 {IOException -> 0x059f, blocks: (B:232:0x0421, B:234:0x0426, B:244:0x049f, B:246:0x04a4, B:256:0x051d, B:258:0x0522, B:268:0x059b, B:272:0x05a4, B:178:0x0335, B:180:0x033a), top: B:288:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:246:0x04a4 A[Catch: IOException -> 0x059f, TRY_LEAVE, TryCatch #32 {IOException -> 0x059f, blocks: (B:232:0x0421, B:234:0x0426, B:244:0x049f, B:246:0x04a4, B:256:0x051d, B:258:0x0522, B:268:0x059b, B:272:0x05a4, B:178:0x0335, B:180:0x033a), top: B:288:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:252:0x04b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:256:0x051d A[Catch: IOException -> 0x059f, TRY_ENTER, TryCatch #32 {IOException -> 0x059f, blocks: (B:232:0x0421, B:234:0x0426, B:244:0x049f, B:246:0x04a4, B:256:0x051d, B:258:0x0522, B:268:0x059b, B:272:0x05a4, B:178:0x0335, B:180:0x033a), top: B:288:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:258:0x0522 A[Catch: IOException -> 0x059f, TRY_LEAVE, TryCatch #32 {IOException -> 0x059f, blocks: (B:232:0x0421, B:234:0x0426, B:244:0x049f, B:246:0x04a4, B:256:0x051d, B:258:0x0522, B:268:0x059b, B:272:0x05a4, B:178:0x0335, B:180:0x033a), top: B:288:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:264:0x0533 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:268:0x059b A[Catch: IOException -> 0x059f, TRY_ENTER, TryCatch #32 {IOException -> 0x059f, blocks: (B:232:0x0421, B:234:0x0426, B:244:0x049f, B:246:0x04a4, B:256:0x051d, B:258:0x0522, B:268:0x059b, B:272:0x05a4, B:178:0x0335, B:180:0x033a), top: B:288:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:272:0x05a4 A[Catch: IOException -> 0x059f, TRY_LEAVE, TryCatch #32 {IOException -> 0x059f, blocks: (B:232:0x0421, B:234:0x0426, B:244:0x049f, B:246:0x04a4, B:256:0x051d, B:258:0x0522, B:268:0x059b, B:272:0x05a4, B:178:0x0335, B:180:0x033a), top: B:288:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:283:0x05b9 A[Catch: IOException -> 0x05b4, TRY_LEAVE, TryCatch #40 {IOException -> 0x05b4, blocks: (B:279:0x05b0, B:283:0x05b9), top: B:295:0x05b0 }] */
    /* JADX WARN: Code duplicated, block: B:295:0x05b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x024e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x017b A[EDGE_INSN: B:319:0x017b->B:82:0x017b BREAK  A[LOOP:0: B:311:0x016c->B:81:0x0172], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:40:0x009f A[Catch: all -> 0x005b, Throwable -> 0x00a3, IOException -> 0x00ab, UnknownHostException -> 0x00b1, SocketTimeoutException -> 0x00b7, TRY_LEAVE, TryCatch #34 {all -> 0x005b, blocks: (B:7:0x0025, B:10:0x002b, B:38:0x009b, B:40:0x009f, B:52:0x00c4, B:54:0x00c8, B:59:0x00de, B:61:0x00f0, B:66:0x010c, B:68:0x0110, B:71:0x012e), top: B:293:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00cf A[Catch: Throwable -> 0x035d, IOException -> 0x0369, UnknownHostException -> 0x0373, SocketTimeoutException -> 0x037d, all -> 0x03a5, TRY_ENTER, TryCatch #3 {all -> 0x03a5, blocks: (B:3:0x0011, B:4:0x0015, B:50:0x00bd, B:57:0x00d5, B:64:0x0101, B:69:0x0113, B:74:0x0151, B:73:0x014e, B:63:0x00f6, B:56:0x00cf), top: B:288:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00de A[Catch: all -> 0x005b, Throwable -> 0x00a3, IOException -> 0x00ab, UnknownHostException -> 0x00b1, SocketTimeoutException -> 0x00b7, TRY_ENTER, TryCatch #34 {all -> 0x005b, blocks: (B:7:0x0025, B:10:0x002b, B:38:0x009b, B:40:0x009f, B:52:0x00c4, B:54:0x00c8, B:59:0x00de, B:61:0x00f0, B:66:0x010c, B:68:0x0110, B:71:0x012e), top: B:293:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00f0 A[Catch: all -> 0x005b, Throwable -> 0x00a3, IOException -> 0x00ab, UnknownHostException -> 0x00b1, SocketTimeoutException -> 0x00b7, TRY_LEAVE, TryCatch #34 {all -> 0x005b, blocks: (B:7:0x0025, B:10:0x002b, B:38:0x009b, B:40:0x009f, B:52:0x00c4, B:54:0x00c8, B:59:0x00de, B:61:0x00f0, B:66:0x010c, B:68:0x0110, B:71:0x012e), top: B:293:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6 A[Catch: Throwable -> 0x035d, IOException -> 0x0369, UnknownHostException -> 0x0373, SocketTimeoutException -> 0x037d, all -> 0x03a5, TRY_ENTER, TryCatch #3 {all -> 0x03a5, blocks: (B:3:0x0011, B:4:0x0015, B:50:0x00bd, B:57:0x00d5, B:64:0x0101, B:69:0x0113, B:74:0x0151, B:73:0x014e, B:63:0x00f6, B:56:0x00cf), top: B:288:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x012e A[Catch: all -> 0x005b, Throwable -> 0x00a3, IOException -> 0x00ab, UnknownHostException -> 0x00b1, SocketTimeoutException -> 0x00b7, TRY_ENTER, TRY_LEAVE, TryCatch #34 {all -> 0x005b, blocks: (B:7:0x0025, B:10:0x002b, B:38:0x009b, B:40:0x009f, B:52:0x00c4, B:54:0x00c8, B:59:0x00de, B:61:0x00f0, B:66:0x010c, B:68:0x0110, B:71:0x012e), top: B:293:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x014e A[Catch: Throwable -> 0x035d, IOException -> 0x0369, UnknownHostException -> 0x0373, SocketTimeoutException -> 0x037d, all -> 0x03a5, TRY_ENTER, TryCatch #3 {all -> 0x03a5, blocks: (B:3:0x0011, B:4:0x0015, B:50:0x00bd, B:57:0x00d5, B:64:0x0101, B:69:0x0113, B:74:0x0151, B:73:0x014e, B:63:0x00f6, B:56:0x00cf), top: B:288:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0172 A[Catch: all -> 0x01a6, Throwable -> 0x01ad, IOException -> 0x01b8, UnknownHostException -> 0x01c1, SocketTimeoutException -> 0x01ca, LOOP:0: B:311:0x016c->B:81:0x0172, LOOP_END, TryCatch #25 {SocketTimeoutException -> 0x01ca, UnknownHostException -> 0x01c1, IOException -> 0x01b8, Throwable -> 0x01ad, all -> 0x01a6, blocks: (B:79:0x016c, B:81:0x0172, B:82:0x017b, B:84:0x0191), top: B:311:0x016c }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0191 A[Catch: all -> 0x01a6, Throwable -> 0x01ad, IOException -> 0x01b8, UnknownHostException -> 0x01c1, SocketTimeoutException -> 0x01ca, TRY_LEAVE, TryCatch #25 {SocketTimeoutException -> 0x01ca, UnknownHostException -> 0x01c1, IOException -> 0x01b8, Throwable -> 0x01ad, all -> 0x01a6, blocks: (B:79:0x016c, B:81:0x0172, B:82:0x017b, B:84:0x0191), top: B:311:0x016c }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v52 */
    /* JADX WARN: Type inference failed for: r11v53 */
    /* JADX WARN: Type inference failed for: r11v54 */
    /* JADX WARN: Type inference failed for: r11v74 */
    /* JADX WARN: Type inference failed for: r11v75 */
    /* JADX WARN: Type inference failed for: r11v76 */
    /* JADX WARN: Type inference failed for: r11v77 */
    /* JADX WARN: Type inference failed for: r11v78 */
    /* JADX WARN: Type inference failed for: r11v79 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v80 */
    /* JADX WARN: Type inference failed for: r11v81 */
    /* JADX WARN: Type inference failed for: r11v82 */
    /* JADX WARN: Type inference failed for: r11v83 */
    /* JADX WARN: Type inference failed for: r11v84 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r11v93 */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r19v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r19v11, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r19v12, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r19v13, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v33 */
    /* JADX WARN: Type inference failed for: r19v38 */
    /* JADX WARN: Type inference failed for: r19v39 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v40 */
    /* JADX WARN: Type inference failed for: r19v41 */
    /* JADX WARN: Type inference failed for: r19v42 */
    /* JADX WARN: Type inference failed for: r19v45 */
    /* JADX WARN: Type inference failed for: r19v64 */
    /* JADX WARN: Type inference failed for: r19v65 */
    /* JADX WARN: Type inference failed for: r19v66 */
    /* JADX WARN: Type inference failed for: r19v67 */
    /* JADX WARN: Type inference failed for: r19v68 */
    /* JADX WARN: Type inference failed for: r19v69 */
    /* JADX WARN: Type inference failed for: r19v70 */
    /* JADX WARN: Type inference failed for: r19v71 */
    /* JADX WARN: Type inference failed for: r19v72 */
    /* JADX WARN: Type inference failed for: r19v73 */
    /* JADX WARN: Type inference failed for: r19v74 */
    /* JADX WARN: Type inference failed for: r19v82 */
    /* JADX WARN: Type inference failed for: r4v28, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static f b(Context context, String str, String str2, CtSetting ctSetting, Network network, boolean z, int i, String str3, String str4, int i2, boolean z2, boolean z3) throws Throwable {
        Throwable th;
        ?? r19;
        ?? r11;
        boolean z4;
        boolean z5;
        IOException iOException;
        Object obj;
        boolean z6;
        boolean z7;
        UnknownHostException unknownHostException;
        Object obj2;
        boolean z8;
        boolean z9;
        SocketTimeoutException socketTimeoutException;
        Object obj3;
        int i3;
        ?? r110;
        Throwable th2;
        ?? r12;
        boolean z10;
        Object obj4;
        ?? r111;
        ?? r13;
        ?? r112;
        ?? r14;
        ?? r113;
        ?? r15;
        String strReplace;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        InputStream inputStream;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        URL url;
        HttpsURLConnection httpsURLConnection;
        int responseCode;
        Object obj11;
        InputStream inputStream2;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        Object obj17;
        Object obj18;
        Object obj19;
        StringBuilder sb;
        BufferedReader bufferedReader;
        String line;
        c cVarA;
        InputStream inputStream3;
        ?? r4;
        Object obj20;
        Object obj21;
        InputStream inputStream4;
        c cVarA2;
        int i4;
        String str5 = str3;
        f fVar = new f();
        try {
            try {
                try {
                    try {
                        try {
                            boolean zC = cn.com.chinatelecom.account.api.c.g.c(context);
                            try {
                                int connTimeout = CtSetting.getConnTimeout(ctSetting);
                                int readTimeout = CtSetting.getReadTimeout(ctSetting);
                                String strA = b.a();
                                if (!z2 || strA == null) {
                                    strReplace = str;
                                    z10 = false;
                                    if (i > 0 && !zC) {
                                        try {
                                            if (Build.VERSION.SDK_INT < 21) {
                                                a(context, strReplace);
                                            }
                                        } catch (SocketTimeoutException e) {
                                            socketTimeoutException = e;
                                            z8 = true;
                                            z14 = false;
                                            r113 = 0;
                                            r15 = z14;
                                            if (!z3) {
                                                fVar.e = z8;
                                            }
                                            fVar.f1012b = j.a(80005, "Socket超时异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage());
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append("SocketTimeoutException : ");
                                            sb2.append(socketTimeoutException.getMessage());
                                            cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb2.toString());
                                            CtAuth.warn(f1004a, "SocketTimeoutException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage(), socketTimeoutException);
                                            if (r15 != 0) {
                                                r15.close();
                                            }
                                            if (r113 != 0) {
                                                r113.close();
                                            }
                                            return fVar;
                                        } catch (UnknownHostException e2) {
                                            unknownHostException = e2;
                                            z6 = true;
                                            z13 = false;
                                            r112 = 0;
                                            r14 = z13;
                                            if (!z3) {
                                                fVar.e = z6;
                                            }
                                            fVar.f1012b = j.a(80006, "域名解析异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage());
                                            StringBuilder sb3 = new StringBuilder();
                                            sb3.append("UnknownHostException : ");
                                            sb3.append(unknownHostException.getMessage());
                                            cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb3.toString());
                                            CtAuth.warn(f1004a, "UnknownHostException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage(), unknownHostException);
                                            if (r14 != 0) {
                                                r14.close();
                                            }
                                            if (r112 != 0) {
                                                r112.close();
                                            }
                                            return fVar;
                                        } catch (IOException e3) {
                                            iOException = e3;
                                            z4 = true;
                                            z12 = false;
                                            r111 = 0;
                                            r13 = z12;
                                            if (!z3) {
                                                fVar.e = z4;
                                            }
                                            fVar.f1012b = j.a(80007, "IO异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage());
                                            StringBuilder sb4 = new StringBuilder();
                                            sb4.append("IOException : ");
                                            sb4.append(iOException.getMessage());
                                            cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb4.toString());
                                            CtAuth.warn(f1004a, "IOException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage(), iOException);
                                            if (r13 != 0) {
                                                r13.close();
                                            }
                                            if (r111 != 0) {
                                                r111.close();
                                            }
                                            return fVar;
                                        } catch (Throwable th3) {
                                            th2 = th3;
                                            i3 = 80001;
                                            z11 = false;
                                            r110 = 0;
                                            r12 = z11;
                                            if (!z3) {
                                                fVar.e = true;
                                            }
                                            fVar.f1012b = j.a(i3, "请求网络异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + th2.toString());
                                            StringBuilder sb5 = new StringBuilder();
                                            sb5.append("Throwable : ");
                                            sb5.append(th2.getMessage());
                                            cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb5.toString());
                                            CtAuth.warn(f1004a, "Throwable-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + th2.getMessage(), th2);
                                            if (r12 != 0) {
                                                r12.close();
                                            }
                                            if (r110 != 0) {
                                                r110.close();
                                            }
                                            return fVar;
                                        }
                                    }
                                    try {
                                        url = new URL(strReplace);
                                        if (network != null || Build.VERSION.SDK_INT < 21) {
                                            httpsURLConnection = (HttpsURLConnection) url.openConnection();
                                        } else {
                                            httpsURLConnection = (HttpsURLConnection) network.openConnection(url);
                                        }
                                        httpsURLConnection.setRequestProperty("accept", "*/*");
                                        if (z10) {
                                            httpsURLConnection.addRequestProperty("Host", cn.com.chinatelecom.account.api.c.g.a());
                                            a(httpsURLConnection, cn.com.chinatelecom.account.api.c.g.a());
                                        }
                                        if (i2 == 0) {
                                            httpsURLConnection.setRequestMethod("GET");
                                        } else {
                                            httpsURLConnection.setRequestMethod("POST");
                                            httpsURLConnection.setDoOutput(true);
                                            httpsURLConnection.setDoInput(true);
                                        }
                                        httpsURLConnection.setConnectTimeout(connTimeout);
                                        httpsURLConnection.setReadTimeout(readTimeout);
                                        httpsURLConnection.setUseCaches(false);
                                        if (!zC && Build.VERSION.SDK_INT < 21) {
                                            httpsURLConnection.setInstanceFollowRedirects(false);
                                        }
                                        httpsURLConnection.addRequestProperty("Accept-Charset", "UTF-8");
                                        httpsURLConnection.addRequestProperty("reqId", str4);
                                        httpsURLConnection.addRequestProperty("deviceId", cn.com.chinatelecom.account.api.c.d.a(context));
                                        if (TextUtils.isEmpty(str2)) {
                                            httpsURLConnection.connect();
                                        } else {
                                            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(httpsURLConnection.getOutputStream()));
                                            dataOutputStream.write(str2.getBytes("UTF-8"));
                                            dataOutputStream.flush();
                                            dataOutputStream.close();
                                        }
                                        responseCode = httpsURLConnection.getResponseCode();
                                        if (responseCode == 200) {
                                            try {
                                                inputStream2 = httpsURLConnection.getInputStream();
                                                try {
                                                    sb = new StringBuilder();
                                                    bufferedReader = new BufferedReader(new InputStreamReader(inputStream2));
                                                    while (true) {
                                                        try {
                                                            line = bufferedReader.readLine();
                                                            if (line != null) {
                                                                break;
                                                            }
                                                            sb.append(line);
                                                            sb.append("\n");
                                                        } catch (SocketTimeoutException e4) {
                                                            socketTimeoutException = e4;
                                                            r113 = inputStream2;
                                                            str5 = str5;
                                                            z8 = true;
                                                            r15 = bufferedReader;
                                                            if (!z3) {
                                                                fVar.e = z8;
                                                            }
                                                            fVar.f1012b = j.a(80005, "Socket超时异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage());
                                                            StringBuilder sb6 = new StringBuilder();
                                                            sb6.append("SocketTimeoutException : ");
                                                            sb6.append(socketTimeoutException.getMessage());
                                                            cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb6.toString());
                                                            CtAuth.warn(f1004a, "SocketTimeoutException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage(), socketTimeoutException);
                                                            if (r15 != 0) {
                                                                r15.close();
                                                            }
                                                            if (r113 != 0) {
                                                                r113.close();
                                                            }
                                                        } catch (UnknownHostException e5) {
                                                            unknownHostException = e5;
                                                            r112 = inputStream2;
                                                            str5 = str5;
                                                            z6 = true;
                                                            r14 = bufferedReader;
                                                            if (!z3) {
                                                                fVar.e = z6;
                                                            }
                                                            fVar.f1012b = j.a(80006, "域名解析异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage());
                                                            StringBuilder sb7 = new StringBuilder();
                                                            sb7.append("UnknownHostException : ");
                                                            sb7.append(unknownHostException.getMessage());
                                                            cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb7.toString());
                                                            CtAuth.warn(f1004a, "UnknownHostException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage(), unknownHostException);
                                                            if (r14 != 0) {
                                                                r14.close();
                                                            }
                                                            if (r112 != 0) {
                                                                r112.close();
                                                            }
                                                        } catch (IOException e6) {
                                                            iOException = e6;
                                                            r111 = inputStream2;
                                                            str5 = str5;
                                                            z4 = true;
                                                            r13 = bufferedReader;
                                                            if (!z3) {
                                                                fVar.e = z4;
                                                            }
                                                            fVar.f1012b = j.a(80007, "IO异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage());
                                                            StringBuilder sb8 = new StringBuilder();
                                                            sb8.append("IOException : ");
                                                            sb8.append(iOException.getMessage());
                                                            cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb8.toString());
                                                            CtAuth.warn(f1004a, "IOException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage(), iOException);
                                                            if (r13 != 0) {
                                                                r13.close();
                                                            }
                                                            if (r111 != 0) {
                                                                r111.close();
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            r19 = inputStream2;
                                                            r11 = bufferedReader;
                                                            if (r11 != 0) {
                                                                try {
                                                                    r11.close();
                                                                } catch (IOException e7) {
                                                                    e7.printStackTrace();
                                                                    throw th;
                                                                }
                                                            }
                                                            if (r19 == 0) {
                                                                throw th;
                                                            }
                                                            r19.close();
                                                            throw th;
                                                        }
                                                    }
                                                    fVar.f1011a = 0;
                                                    fVar.f1012b = sb.toString();
                                                    cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, null);
                                                    cVarA = cn.com.chinatelecom.account.api.c.a.a(context, httpsURLConnection, z);
                                                    if (cVarA != null) {
                                                        fVar.c = cVarA.f1003b;
                                                        fVar.d = cVarA.f1002a;
                                                        cn.com.chinatelecom.account.api.c.f.a(str4).f(cVarA.c);
                                                    }
                                                    inputStream3 = inputStream2;
                                                    r4 = bufferedReader;
                                                    if (r4 != 0) {
                                                        r4.close();
                                                    }
                                                    if (inputStream3 != null) {
                                                        inputStream3.close();
                                                    }
                                                } catch (SocketTimeoutException e8) {
                                                    socketTimeoutException = e8;
                                                    obj18 = inputStream2;
                                                    obj19 = null;
                                                    str5 = str5;
                                                    obj7 = obj19;
                                                    obj10 = obj18;
                                                    z8 = true;
                                                    r15 = obj7;
                                                    r113 = obj10;
                                                    if (!z3) {
                                                        fVar.e = z8;
                                                    }
                                                    fVar.f1012b = j.a(80005, "Socket超时异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage());
                                                    StringBuilder sb9 = new StringBuilder();
                                                    sb9.append("SocketTimeoutException : ");
                                                    sb9.append(socketTimeoutException.getMessage());
                                                    cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb9.toString());
                                                    CtAuth.warn(f1004a, "SocketTimeoutException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage(), socketTimeoutException);
                                                    if (r15 != 0) {
                                                        r15.close();
                                                    }
                                                    if (r113 != 0) {
                                                        r113.close();
                                                    }
                                                    return fVar;
                                                } catch (UnknownHostException e9) {
                                                    unknownHostException = e9;
                                                    obj16 = inputStream2;
                                                    obj17 = null;
                                                    str5 = str5;
                                                    obj6 = obj17;
                                                    obj9 = obj16;
                                                    z6 = true;
                                                    r14 = obj6;
                                                    r112 = obj9;
                                                    if (!z3) {
                                                        fVar.e = z6;
                                                    }
                                                    fVar.f1012b = j.a(80006, "域名解析异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage());
                                                    StringBuilder sb10 = new StringBuilder();
                                                    sb10.append("UnknownHostException : ");
                                                    sb10.append(unknownHostException.getMessage());
                                                    cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb10.toString());
                                                    CtAuth.warn(f1004a, "UnknownHostException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage(), unknownHostException);
                                                    if (r14 != 0) {
                                                        r14.close();
                                                    }
                                                    if (r112 != 0) {
                                                        r112.close();
                                                    }
                                                    return fVar;
                                                } catch (IOException e10) {
                                                    iOException = e10;
                                                    obj14 = inputStream2;
                                                    obj15 = null;
                                                    str5 = str5;
                                                    obj5 = obj15;
                                                    obj8 = obj14;
                                                    z4 = true;
                                                    r13 = obj5;
                                                    r111 = obj8;
                                                    if (!z3) {
                                                        fVar.e = z4;
                                                    }
                                                    fVar.f1012b = j.a(80007, "IO异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage());
                                                    StringBuilder sb11 = new StringBuilder();
                                                    sb11.append("IOException : ");
                                                    sb11.append(iOException.getMessage());
                                                    cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb11.toString());
                                                    CtAuth.warn(f1004a, "IOException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage(), iOException);
                                                    if (r13 != 0) {
                                                        r13.close();
                                                    }
                                                    if (r111 != 0) {
                                                        r111.close();
                                                    }
                                                    return fVar;
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    r19 = inputStream2;
                                                    r11 = 0;
                                                }
                                            } catch (SocketTimeoutException e11) {
                                                e = e11;
                                                obj11 = null;
                                                socketTimeoutException = e;
                                                Object obj22 = obj11;
                                                obj18 = obj22;
                                                obj19 = obj22;
                                                str5 = str5;
                                                obj7 = obj19;
                                                obj10 = obj18;
                                                z8 = true;
                                                r15 = obj7;
                                                r113 = obj10;
                                                if (!z3) {
                                                    fVar.e = z8;
                                                }
                                                fVar.f1012b = j.a(80005, "Socket超时异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage());
                                                StringBuilder sb12 = new StringBuilder();
                                                sb12.append("SocketTimeoutException : ");
                                                sb12.append(socketTimeoutException.getMessage());
                                                cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb12.toString());
                                                CtAuth.warn(f1004a, "SocketTimeoutException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage(), socketTimeoutException);
                                                if (r15 != 0) {
                                                    r15.close();
                                                }
                                                if (r113 != 0) {
                                                    r113.close();
                                                }
                                                return fVar;
                                            } catch (UnknownHostException e12) {
                                                e = e12;
                                                obj11 = null;
                                                unknownHostException = e;
                                                Object obj23 = obj11;
                                                obj16 = obj23;
                                                obj17 = obj23;
                                                str5 = str5;
                                                obj6 = obj17;
                                                obj9 = obj16;
                                                z6 = true;
                                                r14 = obj6;
                                                r112 = obj9;
                                                if (!z3) {
                                                    fVar.e = z6;
                                                }
                                                fVar.f1012b = j.a(80006, "域名解析异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage());
                                                StringBuilder sb13 = new StringBuilder();
                                                sb13.append("UnknownHostException : ");
                                                sb13.append(unknownHostException.getMessage());
                                                cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb13.toString());
                                                CtAuth.warn(f1004a, "UnknownHostException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage(), unknownHostException);
                                                if (r14 != 0) {
                                                    r14.close();
                                                }
                                                if (r112 != 0) {
                                                    r112.close();
                                                }
                                                return fVar;
                                            } catch (IOException e13) {
                                                e = e13;
                                                obj11 = null;
                                                iOException = e;
                                                Object obj24 = obj11;
                                                obj14 = obj24;
                                                obj15 = obj24;
                                                str5 = str5;
                                                obj5 = obj15;
                                                obj8 = obj14;
                                                z4 = true;
                                                r13 = obj5;
                                                r111 = obj8;
                                                if (!z3) {
                                                    fVar.e = z4;
                                                }
                                                fVar.f1012b = j.a(80007, "IO异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage());
                                                StringBuilder sb14 = new StringBuilder();
                                                sb14.append("IOException : ");
                                                sb14.append(iOException.getMessage());
                                                cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb14.toString());
                                                CtAuth.warn(f1004a, "IOException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage(), iOException);
                                                if (r13 != 0) {
                                                    r13.close();
                                                }
                                                if (r111 != 0) {
                                                    r111.close();
                                                }
                                                return fVar;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                obj11 = null;
                                                th2 = th;
                                                Object obj25 = obj11;
                                                obj12 = obj25;
                                                obj13 = obj25;
                                                str5 = str5;
                                                obj21 = obj13;
                                                obj20 = obj12;
                                                i3 = 80001;
                                                r12 = obj21;
                                                r110 = obj20;
                                                if (!z3) {
                                                    fVar.e = true;
                                                }
                                                fVar.f1012b = j.a(i3, "请求网络异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + th2.toString());
                                                StringBuilder sb15 = new StringBuilder();
                                                sb15.append("Throwable : ");
                                                sb15.append(th2.getMessage());
                                                cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb15.toString());
                                                CtAuth.warn(f1004a, "Throwable-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + th2.getMessage(), th2);
                                                if (r12 != 0) {
                                                    r12.close();
                                                }
                                                if (r110 != 0) {
                                                    r110.close();
                                                }
                                                return fVar;
                                            }
                                        } else {
                                            obj11 = null;
                                            try {
                                                if (responseCode != 302) {
                                                    try {
                                                        if (i < 10) {
                                                            int i5 = i + 1;
                                                            try {
                                                                String headerField = httpsURLConnection.getHeaderField("Location");
                                                                cVarA2 = cn.com.chinatelecom.account.api.c.a.a(httpsURLConnection);
                                                                cn.com.chinatelecom.account.api.c.f.a(str4).f(cVarA2.c);
                                                                if (!TextUtils.isEmpty(cVarA2.d)) {
                                                                    i4 = 0;
                                                                } else {
                                                                    try {
                                                                        if (cVarA2.d.equals(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT)) {
                                                                            i4 = 0;
                                                                        } else {
                                                                            i4 = 1;
                                                                        }
                                                                    } catch (SocketTimeoutException e14) {
                                                                        e = e14;
                                                                        socketTimeoutException = e;
                                                                        Object obj26 = obj11;
                                                                        obj18 = obj26;
                                                                        obj19 = obj26;
                                                                        str5 = str5;
                                                                        obj7 = obj19;
                                                                        obj10 = obj18;
                                                                        z8 = true;
                                                                        r15 = obj7;
                                                                        r113 = obj10;
                                                                        if (!z3) {
                                                                            fVar.e = z8;
                                                                        }
                                                                        fVar.f1012b = j.a(80005, "Socket超时异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage());
                                                                        StringBuilder sb16 = new StringBuilder();
                                                                        sb16.append("SocketTimeoutException : ");
                                                                        sb16.append(socketTimeoutException.getMessage());
                                                                        cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb16.toString());
                                                                        CtAuth.warn(f1004a, "SocketTimeoutException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage(), socketTimeoutException);
                                                                        if (r15 != 0) {
                                                                            r15.close();
                                                                        }
                                                                        if (r113 != 0) {
                                                                            r113.close();
                                                                        }
                                                                        return fVar;
                                                                    } catch (UnknownHostException e15) {
                                                                        e = e15;
                                                                        unknownHostException = e;
                                                                        Object obj27 = obj11;
                                                                        obj16 = obj27;
                                                                        obj17 = obj27;
                                                                        str5 = str5;
                                                                        obj6 = obj17;
                                                                        obj9 = obj16;
                                                                        z6 = true;
                                                                        r14 = obj6;
                                                                        r112 = obj9;
                                                                        if (!z3) {
                                                                            fVar.e = z6;
                                                                        }
                                                                        fVar.f1012b = j.a(80006, "域名解析异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage());
                                                                        StringBuilder sb17 = new StringBuilder();
                                                                        sb17.append("UnknownHostException : ");
                                                                        sb17.append(unknownHostException.getMessage());
                                                                        cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb17.toString());
                                                                        CtAuth.warn(f1004a, "UnknownHostException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage(), unknownHostException);
                                                                        if (r14 != 0) {
                                                                            r14.close();
                                                                        }
                                                                        if (r112 != 0) {
                                                                            r112.close();
                                                                        }
                                                                        return fVar;
                                                                    } catch (IOException e16) {
                                                                        e = e16;
                                                                        iOException = e;
                                                                        Object obj28 = obj11;
                                                                        obj14 = obj28;
                                                                        obj15 = obj28;
                                                                        str5 = str5;
                                                                        obj5 = obj15;
                                                                        obj8 = obj14;
                                                                        z4 = true;
                                                                        r13 = obj5;
                                                                        r111 = obj8;
                                                                        if (!z3) {
                                                                            fVar.e = z4;
                                                                        }
                                                                        fVar.f1012b = j.a(80007, "IO异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage());
                                                                        StringBuilder sb18 = new StringBuilder();
                                                                        sb18.append("IOException : ");
                                                                        sb18.append(iOException.getMessage());
                                                                        cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb18.toString());
                                                                        CtAuth.warn(f1004a, "IOException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage(), iOException);
                                                                        if (r13 != 0) {
                                                                            r13.close();
                                                                        }
                                                                        if (r111 != 0) {
                                                                            r111.close();
                                                                        }
                                                                        return fVar;
                                                                    } catch (Throwable th7) {
                                                                        th = th7;
                                                                        th = th;
                                                                        Object obj29 = obj11;
                                                                        r19 = obj29;
                                                                        r11 = obj29;
                                                                        if (r11 != 0) {
                                                                            r11.close();
                                                                        }
                                                                        if (r19 == 0) {
                                                                            throw th;
                                                                        }
                                                                        r19.close();
                                                                        throw th;
                                                                    }
                                                                }
                                                                CtAuth.info(f1004a, "method : " + i4);
                                                                return a(context, headerField, null, ctSetting, network, z, i5, "redirect", str4, i4, false, false);
                                                            } catch (SocketTimeoutException e17) {
                                                                e = e17;
                                                                r113 = 0;
                                                                socketTimeoutException = e;
                                                                r15 = 0;
                                                                z8 = true;
                                                                str5 = str3;
                                                                if (!z3) {
                                                                    fVar.e = z8;
                                                                }
                                                                fVar.f1012b = j.a(80005, "Socket超时异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage());
                                                                StringBuilder sb19 = new StringBuilder();
                                                                sb19.append("SocketTimeoutException : ");
                                                                sb19.append(socketTimeoutException.getMessage());
                                                                cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb19.toString());
                                                                CtAuth.warn(f1004a, "SocketTimeoutException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage(), socketTimeoutException);
                                                                if (r15 != 0) {
                                                                    r15.close();
                                                                }
                                                                if (r113 != 0) {
                                                                    r113.close();
                                                                }
                                                                return fVar;
                                                            } catch (UnknownHostException e18) {
                                                                e = e18;
                                                                r112 = 0;
                                                                unknownHostException = e;
                                                                r14 = 0;
                                                                z6 = true;
                                                                str5 = str3;
                                                                if (!z3) {
                                                                    fVar.e = z6;
                                                                }
                                                                fVar.f1012b = j.a(80006, "域名解析异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage());
                                                                StringBuilder sb110 = new StringBuilder();
                                                                sb110.append("UnknownHostException : ");
                                                                sb110.append(unknownHostException.getMessage());
                                                                cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb110.toString());
                                                                CtAuth.warn(f1004a, "UnknownHostException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage(), unknownHostException);
                                                                if (r14 != 0) {
                                                                    r14.close();
                                                                }
                                                                if (r112 != 0) {
                                                                    r112.close();
                                                                }
                                                                return fVar;
                                                            } catch (IOException e19) {
                                                                e = e19;
                                                                r111 = 0;
                                                                iOException = e;
                                                                r13 = 0;
                                                                z4 = true;
                                                                str5 = str3;
                                                                if (!z3) {
                                                                    fVar.e = z4;
                                                                }
                                                                fVar.f1012b = j.a(80007, "IO异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage());
                                                                StringBuilder sb111 = new StringBuilder();
                                                                sb111.append("IOException : ");
                                                                sb111.append(iOException.getMessage());
                                                                cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb111.toString());
                                                                CtAuth.warn(f1004a, "IOException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage(), iOException);
                                                                if (r13 != 0) {
                                                                    r13.close();
                                                                }
                                                                if (r111 != 0) {
                                                                    r111.close();
                                                                }
                                                                return fVar;
                                                            } catch (Throwable th8) {
                                                                th = th8;
                                                                obj4 = null;
                                                                th = th;
                                                                r11 = obj4;
                                                                r19 = obj4;
                                                                if (r11 != 0) {
                                                                    r11.close();
                                                                }
                                                                if (r19 == 0) {
                                                                    throw th;
                                                                }
                                                                r19.close();
                                                                throw th;
                                                            }
                                                        }
                                                        inputStream4 = null;
                                                        fVar.f1012b = j.a(80001, "请求网络异常-Redirect more than 10 times");
                                                        cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, "Redirect more than 10 times");
                                                    } catch (SocketTimeoutException e20) {
                                                        e = e20;
                                                    } catch (UnknownHostException e21) {
                                                        e = e21;
                                                    } catch (IOException e22) {
                                                        e = e22;
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                    }
                                                } else {
                                                    inputStream = null;
                                                    try {
                                                        StringBuilder sb20 = new StringBuilder();
                                                        sb20.append("响应码错误-");
                                                        str5 = str3;
                                                        i3 = 80001;
                                                        try {
                                                            sb20.append(str5);
                                                            sb20.append("-code : ");
                                                            sb20.append(responseCode);
                                                            fVar.f1012b = j.a(80002, sb20.toString());
                                                            String str6 = "response code ：" + responseCode;
                                                            cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, str6);
                                                            CtAuth.info(f1004a, str6);
                                                            inputStream4 = inputStream;
                                                        } catch (SocketTimeoutException e23) {
                                                            e = e23;
                                                            socketTimeoutException = e;
                                                            obj7 = inputStream;
                                                            obj10 = inputStream;
                                                            z8 = true;
                                                            r15 = obj7;
                                                            r113 = obj10;
                                                            if (!z3) {
                                                                fVar.e = z8;
                                                            }
                                                            fVar.f1012b = j.a(80005, "Socket超时异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage());
                                                            StringBuilder sb112 = new StringBuilder();
                                                            sb112.append("SocketTimeoutException : ");
                                                            sb112.append(socketTimeoutException.getMessage());
                                                            cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb112.toString());
                                                            CtAuth.warn(f1004a, "SocketTimeoutException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage(), socketTimeoutException);
                                                            if (r15 != 0) {
                                                                r15.close();
                                                            }
                                                            if (r113 != 0) {
                                                                r113.close();
                                                            }
                                                        } catch (UnknownHostException e24) {
                                                            e = e24;
                                                            unknownHostException = e;
                                                            obj6 = inputStream;
                                                            obj9 = inputStream;
                                                            z6 = true;
                                                            r14 = obj6;
                                                            r112 = obj9;
                                                            if (!z3) {
                                                                fVar.e = z6;
                                                            }
                                                            fVar.f1012b = j.a(80006, "域名解析异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage());
                                                            StringBuilder sb113 = new StringBuilder();
                                                            sb113.append("UnknownHostException : ");
                                                            sb113.append(unknownHostException.getMessage());
                                                            cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb113.toString());
                                                            CtAuth.warn(f1004a, "UnknownHostException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage(), unknownHostException);
                                                            if (r14 != 0) {
                                                                r14.close();
                                                            }
                                                            if (r112 != 0) {
                                                                r112.close();
                                                            }
                                                        } catch (IOException e25) {
                                                            e = e25;
                                                            iOException = e;
                                                            obj5 = inputStream;
                                                            obj8 = inputStream;
                                                            z4 = true;
                                                            r13 = obj5;
                                                            r111 = obj8;
                                                            if (!z3) {
                                                                fVar.e = z4;
                                                            }
                                                            fVar.f1012b = j.a(80007, "IO异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage());
                                                            StringBuilder sb114 = new StringBuilder();
                                                            sb114.append("IOException : ");
                                                            sb114.append(iOException.getMessage());
                                                            cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb114.toString());
                                                            CtAuth.warn(f1004a, "IOException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage(), iOException);
                                                            if (r13 != 0) {
                                                                r13.close();
                                                            }
                                                            if (r111 != 0) {
                                                                r111.close();
                                                            }
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                            th2 = th;
                                                            r12 = inputStream;
                                                            r110 = inputStream;
                                                            if (!z3 && z10) {
                                                                fVar.e = true;
                                                            }
                                                            fVar.f1012b = j.a(i3, "请求网络异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + th2.toString());
                                                            StringBuilder sb115 = new StringBuilder();
                                                            sb115.append("Throwable : ");
                                                            sb115.append(th2.getMessage());
                                                            cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb115.toString());
                                                            CtAuth.warn(f1004a, "Throwable-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + th2.getMessage(), th2);
                                                            if (r12 != 0) {
                                                                r12.close();
                                                            }
                                                            if (r110 != 0) {
                                                                r110.close();
                                                            }
                                                        }
                                                    } catch (SocketTimeoutException e26) {
                                                        e = e26;
                                                        str5 = str3;
                                                    } catch (UnknownHostException e27) {
                                                        e = e27;
                                                        str5 = str3;
                                                    } catch (IOException e28) {
                                                        e = e28;
                                                        str5 = str3;
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        str5 = str3;
                                                        i3 = 80001;
                                                    }
                                                }
                                                r4 = inputStream4;
                                                inputStream3 = inputStream4;
                                                if (r4 != 0) {
                                                    r4.close();
                                                }
                                                if (inputStream3 != null) {
                                                    inputStream3.close();
                                                }
                                            } catch (Throwable th12) {
                                                th = th12;
                                            }
                                        }
                                    } catch (SocketTimeoutException e29) {
                                        e = e29;
                                        str5 = str5;
                                        inputStream = null;
                                    } catch (UnknownHostException e30) {
                                        e = e30;
                                        str5 = str5;
                                        inputStream = null;
                                    } catch (IOException e31) {
                                        e = e31;
                                        str5 = str5;
                                        inputStream = null;
                                    } catch (Throwable th13) {
                                        th = th13;
                                        str5 = str5;
                                        i3 = 80001;
                                        inputStream = null;
                                    }
                                } else {
                                    try {
                                        try {
                                            if (Build.VERSION.SDK_INT >= 17) {
                                                try {
                                                    strReplace = str.replace(cn.com.chinatelecom.account.api.c.g.a(), strA);
                                                    z10 = true;
                                                } catch (SocketTimeoutException e32) {
                                                    socketTimeoutException = e32;
                                                    z8 = true;
                                                    z14 = false;
                                                    z10 = true;
                                                    r113 = 0;
                                                    r15 = z14;
                                                    if (!z3) {
                                                        fVar.e = z8;
                                                    }
                                                    fVar.f1012b = j.a(80005, "Socket超时异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage());
                                                    StringBuilder sb116 = new StringBuilder();
                                                    sb116.append("SocketTimeoutException : ");
                                                    sb116.append(socketTimeoutException.getMessage());
                                                    cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb116.toString());
                                                    CtAuth.warn(f1004a, "SocketTimeoutException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage(), socketTimeoutException);
                                                    if (r15 != 0) {
                                                        r15.close();
                                                    }
                                                    if (r113 != 0) {
                                                        r113.close();
                                                    }
                                                    return fVar;
                                                } catch (UnknownHostException e33) {
                                                    unknownHostException = e33;
                                                    z6 = true;
                                                    z13 = false;
                                                    z10 = true;
                                                    r112 = 0;
                                                    r14 = z13;
                                                    if (!z3) {
                                                        fVar.e = z6;
                                                    }
                                                    fVar.f1012b = j.a(80006, "域名解析异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage());
                                                    StringBuilder sb117 = new StringBuilder();
                                                    sb117.append("UnknownHostException : ");
                                                    sb117.append(unknownHostException.getMessage());
                                                    cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb117.toString());
                                                    CtAuth.warn(f1004a, "UnknownHostException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage(), unknownHostException);
                                                    if (r14 != 0) {
                                                        r14.close();
                                                    }
                                                    if (r112 != 0) {
                                                        r112.close();
                                                    }
                                                    return fVar;
                                                } catch (IOException e34) {
                                                    iOException = e34;
                                                    z4 = true;
                                                    z12 = false;
                                                    z10 = true;
                                                    r111 = 0;
                                                    r13 = z12;
                                                    if (!z3) {
                                                        fVar.e = z4;
                                                    }
                                                    fVar.f1012b = j.a(80007, "IO异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage());
                                                    StringBuilder sb118 = new StringBuilder();
                                                    sb118.append("IOException : ");
                                                    sb118.append(iOException.getMessage());
                                                    cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb118.toString());
                                                    CtAuth.warn(f1004a, "IOException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage(), iOException);
                                                    if (r13 != 0) {
                                                        r13.close();
                                                    }
                                                    if (r111 != 0) {
                                                        r111.close();
                                                    }
                                                    return fVar;
                                                } catch (Throwable th14) {
                                                    th2 = th14;
                                                    i3 = 80001;
                                                    z11 = false;
                                                    z10 = true;
                                                    r110 = 0;
                                                    r12 = z11;
                                                    if (!z3) {
                                                        fVar.e = true;
                                                    }
                                                    fVar.f1012b = j.a(i3, "请求网络异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + th2.toString());
                                                    StringBuilder sb119 = new StringBuilder();
                                                    sb119.append("Throwable : ");
                                                    sb119.append(th2.getMessage());
                                                    cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb119.toString());
                                                    CtAuth.warn(f1004a, "Throwable-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + th2.getMessage(), th2);
                                                    if (r12 != 0) {
                                                        r12.close();
                                                    }
                                                    if (r110 != 0) {
                                                        r110.close();
                                                    }
                                                    return fVar;
                                                }
                                            } else {
                                                strReplace = str;
                                                z10 = false;
                                            }
                                            if (i > 0) {
                                                if (Build.VERSION.SDK_INT < 21) {
                                                    a(context, strReplace);
                                                }
                                            }
                                            url = new URL(strReplace);
                                            if (network != null) {
                                                httpsURLConnection = (HttpsURLConnection) url.openConnection();
                                            } else {
                                                httpsURLConnection = (HttpsURLConnection) url.openConnection();
                                            }
                                            httpsURLConnection.setRequestProperty("accept", "*/*");
                                            if (z10) {
                                                httpsURLConnection.addRequestProperty("Host", cn.com.chinatelecom.account.api.c.g.a());
                                                a(httpsURLConnection, cn.com.chinatelecom.account.api.c.g.a());
                                            }
                                            if (i2 == 0) {
                                                httpsURLConnection.setRequestMethod("GET");
                                            } else {
                                                httpsURLConnection.setRequestMethod("POST");
                                                httpsURLConnection.setDoOutput(true);
                                                httpsURLConnection.setDoInput(true);
                                            }
                                            httpsURLConnection.setConnectTimeout(connTimeout);
                                            httpsURLConnection.setReadTimeout(readTimeout);
                                            httpsURLConnection.setUseCaches(false);
                                            if (!zC) {
                                                httpsURLConnection.setInstanceFollowRedirects(false);
                                            }
                                            httpsURLConnection.addRequestProperty("Accept-Charset", "UTF-8");
                                            httpsURLConnection.addRequestProperty("reqId", str4);
                                            httpsURLConnection.addRequestProperty("deviceId", cn.com.chinatelecom.account.api.c.d.a(context));
                                            if (TextUtils.isEmpty(str2)) {
                                                DataOutputStream dataOutputStream2 = new DataOutputStream(new BufferedOutputStream(httpsURLConnection.getOutputStream()));
                                                dataOutputStream2.write(str2.getBytes("UTF-8"));
                                                dataOutputStream2.flush();
                                                dataOutputStream2.close();
                                            } else {
                                                httpsURLConnection.connect();
                                            }
                                            responseCode = httpsURLConnection.getResponseCode();
                                            if (responseCode == 200) {
                                                inputStream2 = httpsURLConnection.getInputStream();
                                                sb = new StringBuilder();
                                                bufferedReader = new BufferedReader(new InputStreamReader(inputStream2));
                                                while (true) {
                                                    line = bufferedReader.readLine();
                                                    if (line != null) {
                                                        break;
                                                        break;
                                                    }
                                                    sb.append(line);
                                                    sb.append("\n");
                                                }
                                                fVar.f1011a = 0;
                                                fVar.f1012b = sb.toString();
                                                cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, null);
                                                cVarA = cn.com.chinatelecom.account.api.c.a.a(context, httpsURLConnection, z);
                                                if (cVarA != null) {
                                                    fVar.c = cVarA.f1003b;
                                                    fVar.d = cVarA.f1002a;
                                                    cn.com.chinatelecom.account.api.c.f.a(str4).f(cVarA.c);
                                                }
                                                inputStream3 = inputStream2;
                                                r4 = bufferedReader;
                                                if (r4 != 0) {
                                                    r4.close();
                                                }
                                                if (inputStream3 != null) {
                                                    inputStream3.close();
                                                }
                                            } else {
                                                obj11 = null;
                                                if (responseCode != 302) {
                                                    inputStream = null;
                                                    StringBuilder sb21 = new StringBuilder();
                                                    sb21.append("响应码错误-");
                                                    str5 = str3;
                                                    i3 = 80001;
                                                    sb21.append(str5);
                                                    sb21.append("-code : ");
                                                    sb21.append(responseCode);
                                                    fVar.f1012b = j.a(80002, sb21.toString());
                                                    String str7 = "response code ：" + responseCode;
                                                    cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, str7);
                                                    CtAuth.info(f1004a, str7);
                                                    inputStream4 = inputStream;
                                                } else {
                                                    if (i < 10) {
                                                        int i6 = i + 1;
                                                        String headerField2 = httpsURLConnection.getHeaderField("Location");
                                                        cVarA2 = cn.com.chinatelecom.account.api.c.a.a(httpsURLConnection);
                                                        cn.com.chinatelecom.account.api.c.f.a(str4).f(cVarA2.c);
                                                        if (!TextUtils.isEmpty(cVarA2.d)) {
                                                            i4 = 0;
                                                        } else if (cVarA2.d.equals(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT)) {
                                                            i4 = 0;
                                                        } else {
                                                            i4 = 1;
                                                        }
                                                        CtAuth.info(f1004a, "method : " + i4);
                                                        return a(context, headerField2, null, ctSetting, network, z, i6, "redirect", str4, i4, false, false);
                                                    }
                                                    inputStream4 = null;
                                                    fVar.f1012b = j.a(80001, "请求网络异常-Redirect more than 10 times");
                                                    cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, "Redirect more than 10 times");
                                                }
                                                r4 = inputStream4;
                                                inputStream3 = inputStream4;
                                                if (r4 != 0) {
                                                    r4.close();
                                                }
                                                if (inputStream3 != null) {
                                                    inputStream3.close();
                                                }
                                            }
                                        } catch (Throwable th15) {
                                            th = th15;
                                            r11 = 0;
                                            r19 = 0;
                                            if (r11 != 0) {
                                                r11.close();
                                            }
                                            if (r19 == 0) {
                                                throw th;
                                            }
                                            r19.close();
                                            throw th;
                                        }
                                    } catch (SocketTimeoutException e35) {
                                        socketTimeoutException = e35;
                                        z8 = true;
                                        z14 = false;
                                        z10 = false;
                                    } catch (UnknownHostException e36) {
                                        unknownHostException = e36;
                                        z6 = true;
                                        z13 = false;
                                        z10 = false;
                                    } catch (IOException e37) {
                                        iOException = e37;
                                        z4 = true;
                                        z12 = false;
                                        z10 = false;
                                    } catch (Throwable th16) {
                                        th2 = th16;
                                        i3 = 80001;
                                        z11 = false;
                                        z10 = false;
                                    }
                                }
                            } catch (SocketTimeoutException e38) {
                                z9 = false;
                                socketTimeoutException = e38;
                                obj3 = null;
                                z8 = true;
                                z10 = false;
                                r15 = obj3;
                                r113 = z9;
                                if (!z3 && z10) {
                                    fVar.e = z8;
                                }
                                fVar.f1012b = j.a(80005, "Socket超时异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage());
                                StringBuilder sb1110 = new StringBuilder();
                                sb1110.append("SocketTimeoutException : ");
                                sb1110.append(socketTimeoutException.getMessage());
                                cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb1110.toString());
                                CtAuth.warn(f1004a, "SocketTimeoutException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage(), socketTimeoutException);
                                if (r15 != 0) {
                                    r15.close();
                                }
                                if (r113 != 0) {
                                    r113.close();
                                }
                                return fVar;
                            } catch (UnknownHostException e39) {
                                z7 = false;
                                unknownHostException = e39;
                                obj2 = null;
                                z6 = true;
                                z10 = false;
                                r14 = obj2;
                                r112 = z7;
                                if (!z3 && z10) {
                                    fVar.e = z6;
                                }
                                fVar.f1012b = j.a(80006, "域名解析异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage());
                                StringBuilder sb1111 = new StringBuilder();
                                sb1111.append("UnknownHostException : ");
                                sb1111.append(unknownHostException.getMessage());
                                cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb1111.toString());
                                CtAuth.warn(f1004a, "UnknownHostException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage(), unknownHostException);
                                if (r14 != 0) {
                                    r14.close();
                                }
                                if (r112 != 0) {
                                    r112.close();
                                }
                                return fVar;
                            } catch (IOException e40) {
                                z5 = false;
                                iOException = e40;
                                obj = null;
                                z4 = true;
                                z10 = false;
                                r13 = obj;
                                r111 = z5;
                                if (!z3 && z10) {
                                    fVar.e = z4;
                                }
                                fVar.f1012b = j.a(80007, "IO异常-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage());
                                StringBuilder sb1112 = new StringBuilder();
                                sb1112.append("IOException : ");
                                sb1112.append(iOException.getMessage());
                                cn.com.chinatelecom.account.api.c.f.a(str4, fVar.f1012b, sb1112.toString());
                                CtAuth.warn(f1004a, "IOException-" + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage(), iOException);
                                if (r13 != 0) {
                                    r13.close();
                                }
                                if (r111 != 0) {
                                    r111.close();
                                }
                                return fVar;
                            }
                        } catch (Throwable th17) {
                            th = th17;
                            obj4 = null;
                        }
                    } catch (Throwable th18) {
                        str5 = str5;
                        i3 = 80001;
                        r110 = 0;
                        th2 = th18;
                        r12 = 0;
                        z10 = false;
                    }
                } catch (IOException e41) {
                    e41.printStackTrace();
                }
            } catch (SocketTimeoutException e42) {
                z8 = true;
                z9 = false;
                socketTimeoutException = e42;
                obj3 = null;
            } catch (UnknownHostException e43) {
                z6 = true;
                z7 = false;
                unknownHostException = e43;
                obj2 = null;
            } catch (IOException e44) {
                z4 = true;
                z5 = false;
                iOException = e44;
                obj = null;
            }
            return fVar;
        } catch (Throwable th19) {
            th = th19;
        }
    }
}
