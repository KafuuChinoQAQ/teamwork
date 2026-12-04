package com.bytedance.sdk.openadsdk.core.widget.webview.a;

import android.webkit.WebResourceResponse;
import com.bytedance.sdk.openadsdk.core.e.o;
import com.bytedance.sdk.openadsdk.core.e.p;
import com.bytedance.sdk.openadsdk.core.i.m;
import com.bytedance.sdk.openadsdk.utils.j;
import com.bytedance.sdk.openadsdk.utils.k;
import com.bytedance.sdk.openadsdk.utils.t;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ExecutorService f1942a = Executors.newCachedThreadPool();

    public static void a() {
        b.a();
        d.a();
    }

    public static void b() {
        try {
            f.d();
            File fileE = b.e();
            if (fileE != null && fileE.exists()) {
                if (fileE.getParentFile() != null) {
                    k.c(fileE.getParentFile());
                } else {
                    k.c(fileE);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void c() {
        d.a().b();
    }

    public static void a(com.bytedance.sdk.openadsdk.core.e.k kVar) {
        d.a().a(kVar);
    }

    public static void a(m mVar) {
        d.a().a(mVar, "");
    }

    public static String d() {
        return c.c();
    }

    public static void a(Set<String> set) {
        d.a().a(set);
    }

    public static p a(String str) {
        return d.a().a(str);
    }

    public static p b(com.bytedance.sdk.openadsdk.core.e.k kVar) {
        if (kVar == null || kVar.u() == null) {
            return null;
        }
        return d.a().a(kVar.u().b());
    }

    public static o e() {
        return b.a().c();
    }

    public static boolean f() {
        return b.a().b();
    }

    public static WebResourceResponse a(String str, e.a aVar) throws Throwable {
        final File file;
        if (!f()) {
            file = null;
            break;
        }
        Iterator<o.a> it = e().d().iterator();
        while (true) {
            if (!it.hasNext()) {
                file = null;
                break;
            }
            o.a next = it.next();
            if (next.a() != null && next.a().equals(str)) {
                file = new File(b.e(), j.a(next.a()));
                String strA = j.a(file);
                if (next.b() != null && next.b().equals(strA)) {
                    break;
                }
                file = null;
                break;
            }
        }
        if (file != null) {
            try {
                final PipedOutputStream pipedOutputStream = new PipedOutputStream();
                PipedInputStream pipedInputStream = new PipedInputStream(pipedOutputStream);
                f1942a.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.widget.webview.a.a.1
                    /* JADX WARN: Code duplicated, block: B:44:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:54:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:61:? A[SYNTHETIC] */
                    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                    @Override // java.lang.Runnable
                    public void run() throws Throwable {
                        Throwable th;
                        FileInputStream fileInputStream;
                        Throwable th2;
                        PipedOutputStream pipedOutputStream2;
                        PipedOutputStream pipedOutputStream3;
                        FileInputStream fileInputStream2 = null;
                        try {
                            try {
                                fileInputStream = new FileInputStream(file);
                                try {
                                    byte[] bArr = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
                                    while (true) {
                                        int i = fileInputStream.read(bArr);
                                        if (i != -1) {
                                            pipedOutputStream.write(bArr, 0, i);
                                        } else {
                                            try {
                                                break;
                                            } catch (IOException unused) {
                                            }
                                        }
                                    }
                                    fileInputStream.close();
                                    pipedOutputStream3 = pipedOutputStream;
                                    if (pipedOutputStream3 == null) {
                                        return;
                                    }
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    t.c("TTDynamic", "get html error", th2);
                                    if (fileInputStream != null) {
                                        try {
                                            fileInputStream.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    pipedOutputStream3 = pipedOutputStream;
                                    if (pipedOutputStream3 == null) {
                                        return;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                if (0 != 0) {
                                    try {
                                        fileInputStream2.close();
                                    } catch (IOException unused3) {
                                    }
                                }
                                pipedOutputStream2 = pipedOutputStream;
                                if (pipedOutputStream2 != null) {
                                    try {
                                        pipedOutputStream2.close();
                                        throw th;
                                    } catch (IOException unused4) {
                                        throw th;
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            if (0 != 0) {
                                fileInputStream2.close();
                            }
                            pipedOutputStream2 = pipedOutputStream;
                            if (pipedOutputStream2 != null) {
                                pipedOutputStream2.close();
                                throw th;
                            }
                            throw th;
                        }
                        try {
                            pipedOutputStream3.close();
                        } catch (IOException unused5) {
                        }
                    }
                });
                return new WebResourceResponse(aVar.a(), "utf-8", pipedInputStream);
            } catch (Throwable th) {
                t.c("TTDynamic", "get html WebResourceResponse error", th);
            }
        }
        return null;
    }
}
