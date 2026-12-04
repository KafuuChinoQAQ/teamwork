package com.cm.base.infoc.d;

import android.text.TextUtils;
import com.cm.base.infoc.e.f;
import com.cm.base.infoc.e.h;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Socket;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static b aLk;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ThreadPoolExecutor f2516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2517b;
    private final Object e = new Object();
    private String c = com.cm.base.infoc.a.b();

    public static b xg() {
        if (aLk == null) {
            synchronized (b.class) {
                if (aLk == null) {
                    aLk = new b();
                }
            }
        }
        return aLk;
    }

    private b() {
        if (TextUtils.isEmpty(this.c)) {
            h.b("请设置服务器地址");
        } else {
            this.f2517b = com.cm.base.infoc.a.b().split("://")[1];
            this.f2516a = new ThreadPoolExecutor(2, 6, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        }
    }

    public final void a(final byte[] bArr, final com.cm.base.infoc.b.a aVar) {
        this.f2516a.execute(new Runnable() { // from class: com.cm.base.infoc.d.b.1
            /* JADX WARN: Code duplicated, block: B:52:0x00b1 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:53:0x00b3 A[Catch: Exception -> 0x00af, TryCatch #0 {Exception -> 0x00af, blocks: (B:49:0x00ab, B:53:0x00b3, B:55:0x00b8), top: B:59:0x00ab }] */
            /* JADX WARN: Code duplicated, block: B:55:0x00b8 A[Catch: Exception -> 0x00af, TRY_LEAVE, TryCatch #0 {Exception -> 0x00af, blocks: (B:49:0x00ab, B:53:0x00b3, B:55:0x00b8), top: B:59:0x00ab }] */
            /* JADX WARN: Code duplicated, block: B:59:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                Socket socket;
                OutputStream outputStream;
                InputStream inputStream;
                Socket socket2;
                boolean z = false;
                InputStream inputStream2 = null;
                inputStream2 = null;
                inputStream2 = null;
                outputStream = null;
                inputStream2 = null;
                OutputStream outputStream2 = null;
                try {
                    try {
                        socket = new Socket(b.this.f2517b, 6508);
                        try {
                            socket.setSoTimeout(60000);
                            outputStream = socket.getOutputStream();
                            try {
                                outputStream.write(bArr);
                                outputStream.flush();
                                inputStream2 = socket.getInputStream();
                                byte[] bArr2 = new byte[1];
                                inputStream2.read(bArr2);
                                byte[] bArr3 = new byte[bArr2[0] & 255];
                                inputStream2.read(bArr3);
                                String str = new String(bArr3, Charset.forName("UTF-8"));
                                h.a("result： ".concat(String.valueOf(str)));
                                a aVarBe = a.be(str);
                                if (aVarBe != null && aVarBe.f2515b == 1) {
                                    z = true;
                                }
                                if (outputStream != null) {
                                    outputStream.close();
                                }
                                if (inputStream2 != null) {
                                    inputStream2.close();
                                }
                                socket.close();
                            } catch (Exception e) {
                                e = e;
                                inputStream = inputStream2;
                                outputStream2 = outputStream;
                                socket2 = socket;
                                try {
                                    h.a(e);
                                    if (outputStream2 != null) {
                                        outputStream2.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (socket2 != null) {
                                        socket2.close();
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    Socket socket3 = socket2;
                                    outputStream = outputStream2;
                                    inputStream2 = inputStream;
                                    socket = socket3;
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                            if (inputStream2 != null) {
                                                inputStream2.close();
                                            }
                                            if (socket != null) {
                                                socket.close();
                                            }
                                        } catch (Exception e2) {
                                            h.a(e2);
                                            throw th;
                                        }
                                    } else {
                                        if (inputStream2 != null) {
                                            inputStream2.close();
                                        }
                                        if (socket != null) {
                                            socket.close();
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (outputStream != null) {
                                    outputStream.close();
                                    if (inputStream2 != null) {
                                        inputStream2.close();
                                    }
                                    if (socket != null) {
                                        socket.close();
                                    }
                                } else {
                                    if (inputStream2 != null) {
                                        inputStream2.close();
                                    }
                                    if (socket != null) {
                                        socket.close();
                                    }
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            socket2 = socket;
                            inputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            outputStream = null;
                        }
                    } catch (Exception e4) {
                        h.a(e4);
                    }
                } catch (Exception e5) {
                    e = e5;
                    inputStream = null;
                    socket2 = null;
                } catch (Throwable th4) {
                    th = th4;
                    socket = null;
                    outputStream = null;
                }
                com.cm.base.infoc.b.a aVar2 = aVar;
                if (aVar2 != null) {
                    if (z) {
                        aVar2.a();
                    } else {
                        aVar2.a(bArr);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean a(String str, byte[] bArr, com.cm.base.infoc.b.a aVar) {
        HttpURLConnection httpURLConnection;
        boolean z = false;
        if (bArr == null) {
            return false;
        }
        try {
            if (str.startsWith("https:")) {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, new TrustManager[]{new d()}, new SecureRandom());
                HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
                HttpsURLConnection.setDefaultHostnameVerifier(new c());
                httpURLConnection = (HttpsURLConnection) new URL(str).openConnection();
            } else {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            }
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            httpURLConnection.connect();
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.flush();
            outputStream.close();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
            String str2 = "";
            int i = 0;
            do {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                str2 = (str2 + line) + "\r\n";
                i++;
            } while (i <= 4);
            bufferedReader.close();
            httpURLConnection.disconnect();
            a aVarBe = a.be(str2);
            if (aVarBe != null && aVarBe.f2515b == 1) {
                try {
                    h.a("result： ".concat(String.valueOf(str2)));
                    z = true;
                } catch (Exception e) {
                    e = e;
                    z = true;
                    h.a(e);
                }
            } else {
                h.c("result： ".concat(String.valueOf(str2)));
            }
        } catch (Exception e2) {
            e = e2;
        }
        if (aVar != null) {
            if (z) {
                aVar.a();
            } else {
                aVar.a(bArr);
            }
        }
        return z;
    }

    public final void a(final File file, final com.cm.base.infoc.b.b bVar) {
        this.f2516a.execute(new Runnable() { // from class: com.cm.base.infoc.d.b.3
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // java.lang.Runnable
            public final void run() {
                long j;
                boolean zA;
                byte[] bArrA;
                h.a("等待批量上报：" + file.getAbsolutePath());
                synchronized (b.this.e) {
                    h.a("正在进行批量上报：" + file.getAbsolutePath());
                    File[] fileArrListFiles = file.listFiles();
                    if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                        boolean zContains = file.getAbsolutePath().contains("encrypt");
                        int iD = com.cm.base.infoc.a.d();
                        int iE = com.cm.base.infoc.a.e();
                        ArrayList<File> arrayList = new ArrayList();
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(65536);
                        int length = 65536;
                        int length2 = 0;
                        for (final File file2 : fileArrListFiles) {
                            if (length <= 0) {
                                h.a("数据已经达到32K，不再追加");
                                break;
                            }
                            if (!file2.isFile()) {
                                h.a("!ich.isFile()");
                            } else if (f.a(file2, iD, iE)) {
                                h.a(" 文件已过期: " + file2.getName() + "   ,delete :" + file2.delete());
                            } else {
                                try {
                                    bArrA = f.a(file2);
                                } catch (IOException e) {
                                    h.a(e);
                                    bArrA = null;
                                }
                                if (bArrA == null || bArrA.length == 0) {
                                    h.a(file2.getName() + "文件数据为空");
                                } else if (zContains) {
                                    b.this.a(bArrA, new com.cm.base.infoc.b.a() { // from class: com.cm.base.infoc.d.b.3.1
                                        @Override // com.cm.base.infoc.b.a
                                        public final void a() {
                                            h.a("上报缓存加密数据：" + file2.getName() + "成功，删除：" + file2.delete());
                                        }

                                        @Override // com.cm.base.infoc.b.a
                                        public final void a(byte[] bArr) {
                                            f.b(file2);
                                            h.a("上报缓存加密数据：" + file2.getName() + "失败");
                                        }
                                    });
                                    b.a(1000L);
                                } else {
                                    if (bArrA.length > length) {
                                        h.a("数据已经达到32K，不再追加");
                                        break;
                                    }
                                    length -= bArrA.length;
                                    byteBufferAllocate.put(bArrA);
                                    length2 += bArrA.length;
                                    arrayList.add(file2);
                                }
                            }
                        }
                        byteBufferAllocate.rewind();
                        if (zContains) {
                            b.a(2000L);
                            if (bVar != null) {
                                bVar.a();
                            }
                            return;
                        }
                        if (length2 == 0) {
                            h.a("批量上报数据为空，无需上报");
                            if (bVar != null) {
                                bVar.a();
                            }
                            return;
                        }
                        byte[] bArr = new byte[length2];
                        byteBufferAllocate.get(bArr);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                            gZIPOutputStream.write(bArr);
                            gZIPOutputStream.close();
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            if (byteArray == null) {
                                h.a("获取数据为null");
                                zA = false;
                            } else {
                                h.a("批量上报数据条数：" + arrayList.size() + "  原始数据大小：" + length2 + "  压缩后数据大小：" + byteArray.length);
                                StringBuilder sb = new StringBuilder();
                                sb.append(b.this.c);
                                sb.append("/bulk/v2/");
                                zA = b.a(sb.toString(), byteArray, null);
                            }
                            if (zA) {
                                h.a("批量上报成功");
                                for (File file3 : arrayList) {
                                    if (!file3.delete()) {
                                        h.a("删除数据失败" + file3.getName());
                                    }
                                }
                            } else {
                                h.a("批量上报失败");
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    f.b((File) it.next());
                                }
                            }
                            byteArrayOutputStream.close();
                            j = 1000;
                        } catch (IOException e2) {
                            h.a(e2);
                            j = 1000;
                        }
                        b.a(j);
                        if (bVar != null) {
                            bVar.a();
                        }
                        return;
                    }
                    h.a("数据为空，无需上报");
                    if (bVar != null) {
                        bVar.a();
                    }
                }
            }
        });
    }

    static /* synthetic */ void a(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException e) {
            h.a(e);
        }
    }
}
