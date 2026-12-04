package com.bytedance.sdk.openadsdk.h;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class b extends com.bytedance.sdk.openadsdk.h.a {
    final Object m;
    final Object n;
    private final int o;
    private final InterfaceC0071b p;
    private volatile h.a q;
    private volatile com.bytedance.sdk.openadsdk.h.c.b r;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.h.b$b, reason: collision with other inner class name */
    public interface InterfaceC0071b {
        void a(b bVar);
    }

    b(a aVar) {
        super(aVar.d, aVar.e);
        this.o = aVar.g;
        this.p = aVar.i;
        this.m = this;
        this.g = aVar.f2122a;
        this.h = aVar.f2123b;
        this.f = aVar.f;
        this.j = aVar.c;
        this.i = aVar.h;
        this.n = aVar.j;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f2104a.a(this.h);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            j();
        } catch (com.bytedance.sdk.a.f.b e) {
            e.printStackTrace();
        } catch (com.bytedance.sdk.a.f.a e2) {
            e2.printStackTrace();
        } catch (com.bytedance.sdk.openadsdk.h.c.a e3) {
            if (e.c) {
                Log.w("TAG_PROXY_DownloadTask", Log.getStackTraceString(e3));
            }
        } catch (Throwable th) {
            if (e.c) {
                Log.e("TAG_PROXY_DownloadTask", Log.getStackTraceString(th));
            }
        }
        this.d.set(SystemClock.elapsedRealtime() - jElapsedRealtime);
        this.f2104a.b(this.h);
        InterfaceC0071b interfaceC0071b = this.p;
        if (interfaceC0071b != null) {
            interfaceC0071b.a(this);
        }
    }

    h.a h() {
        return this.q;
    }

    com.bytedance.sdk.openadsdk.h.c.b i() {
        return this.r;
    }

    private boolean j() throws com.bytedance.sdk.openadsdk.h.c.a, com.bytedance.sdk.a.f.a {
        while (this.j.a()) {
            e();
            l.a aVarB = this.j.b();
            try {
                a(aVarB);
                return true;
            } catch (com.bytedance.sdk.openadsdk.h.c.b e) {
                this.r = e;
                if (e.c) {
                    Log.e("TAG_PROXY_DownloadTask", Log.getStackTraceString(e));
                }
                return false;
            } catch (com.bytedance.sdk.openadsdk.h.c.c e2) {
                aVarB.a();
                a(Boolean.valueOf(g()), this.g, e2);
            } catch (h.a e3) {
                this.q = e3;
                a(Boolean.valueOf(g()), this.g, e3);
                return false;
            } catch (IOException e4) {
                if (e4 instanceof SocketTimeoutException) {
                    aVarB.b();
                }
                if (b()) {
                    if (e.c) {
                        if ("Canceled".equalsIgnoreCase(e4.getMessage())) {
                            Log.w("TAG_PROXY_DownloadTask", "okhttp call canceled");
                        } else {
                            Log.e("TAG_PROXY_DownloadTask", Log.getStackTraceString(e4));
                        }
                    }
                } else {
                    a(Boolean.valueOf(g()), this.g, e4);
                }
            } catch (Throwable th) {
                if (e.c) {
                    Log.e("TAG_PROXY_DownloadTask", Log.getStackTraceString(th));
                }
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:94:0x0218  */
    /* JADX WARN: Code duplicated, block: B:96:0x021d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0224  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void a(l.a aVar) throws Throwable {
        File fileC = this.f2104a.c(this.h);
        long length = fileC.length();
        int i = this.o;
        if (i > 0 && length >= i) {
            if (e.c) {
                Log.i("TAG_PROXY_DownloadTask", "no necessary to download for " + this.h + ", cache file size: " + length + ", max: " + this.o);
                return;
            }
            return;
        }
        int iF = f();
        com.bytedance.sdk.openadsdk.h.b.a aVarA = this.f2105b.a(this.h, iF);
        if (aVarA != null && length >= aVarA.c) {
            if (e.c) {
                Log.i("TAG_PROXY_DownloadTask", "file download complete, key: " + this.h);
                return;
            }
            return;
        }
        e();
        int i2 = (int) length;
        com.bytedance.sdk.openadsdk.h.e.a aVarA2 = a(aVar, i2, this.o, "GET");
        if (aVarA2 == null) {
            return;
        }
        h hVar = null;
        boolean z = true;
        try {
            e();
            String strA = com.bytedance.sdk.openadsdk.h.g.d.a(aVarA2, this.i == null && e.e, true);
            if (strA != null) {
                throw new com.bytedance.sdk.openadsdk.h.c.c(strA + ", rawKey: " + this.g + ", url: " + aVar);
            }
            int iA = com.bytedance.sdk.openadsdk.h.g.d.a(aVarA2);
            if (aVarA != null && aVarA.c != iA) {
                if (e.c) {
                    Log.e("TAG_PROXY_DownloadTask", "Content-Length not match, old: " + aVarA.c + ", " + iA + ", key: " + this.h);
                }
                throw new com.bytedance.sdk.openadsdk.h.c.b("Content-Length not match, old length: " + aVarA.c + ", new length: " + iA + ", rawKey: " + this.g + ", currentUrl: " + aVar + ", previousInfo: " + aVarA.e);
            }
            com.bytedance.sdk.openadsdk.h.g.d.a(aVarA2, this.f2105b, this.h, iF);
            com.bytedance.sdk.openadsdk.h.b.a aVarA3 = this.f2105b.a(this.h, iF);
            int i3 = aVarA3 == null ? 0 : aVarA3.c;
            InputStream inputStreamD = aVarA2.d();
            h hVar2 = new h(fileC, e.d ? "rwd" : "rw");
            try {
                hVar2.a(length);
                if (e.c) {
                    Log.i("TAG_PROXY_DownloadTask", "preload start from: " + length);
                }
                byte[] bArr = new byte[8192];
                while (true) {
                    int i4 = inputStreamD.read(bArr);
                    if (i4 >= 0) {
                        e();
                        if (i4 > 0) {
                            hVar2.a(bArr, 0, i4);
                            i2 += i4;
                            if (this.i != null) {
                                synchronized (this.m) {
                                    this.m.notifyAll();
                                }
                            }
                            this.c.addAndGet(i4);
                            a(i3, i2);
                        }
                        if (this.o > 0 && i2 >= this.o) {
                            if (e.c) {
                                Log.w("TAG_PROXY_DownloadTask", "download, more data received, currentCacheFileSize: " + i2 + ", max: " + this.o);
                            }
                            com.bytedance.sdk.openadsdk.h.g.d.a(aVarA2.d());
                            hVar2.a();
                            a();
                            if (e.c) {
                                Log.w("TAG_PROXY_DownloadTask", "cancel call");
                                return;
                            }
                            return;
                        }
                        e();
                    } else {
                        try {
                            c();
                            if (e.c) {
                                Log.i("TAG_PROXY_DownloadTask", "download succeed, no need to cancel call");
                            }
                            com.bytedance.sdk.openadsdk.h.g.d.a(aVarA2.d());
                            hVar2.a();
                            return;
                        } catch (Throwable th) {
                            th = th;
                            hVar = hVar2;
                            z = false;
                            com.bytedance.sdk.openadsdk.h.g.d.a(aVarA2.d());
                            if (hVar != null) {
                                hVar.a();
                            }
                            if (z) {
                                a();
                                if (e.c) {
                                    Log.w("TAG_PROXY_DownloadTask", "cancel call");
                                }
                            }
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                hVar = hVar2;
                com.bytedance.sdk.openadsdk.h.g.d.a(aVarA2.d());
                if (hVar != null) {
                    hVar.a();
                }
                if (z) {
                    a();
                    if (e.c) {
                        Log.w("TAG_PROXY_DownloadTask", "cancel call");
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f2122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f2123b;
        l c;
        com.bytedance.sdk.openadsdk.h.a.a d;
        com.bytedance.sdk.openadsdk.h.b.c e;
        List<i.b> f;
        int g;
        i h;
        InterfaceC0071b i;
        Object j;

        a() {
        }

        a a(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("rawKey == null");
            }
            this.f2122a = str;
            return this;
        }

        a b(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("key == null");
            }
            this.f2123b = str;
            return this;
        }

        a a(l lVar) {
            if (lVar == null) {
                throw new IllegalArgumentException("urls is empty");
            }
            this.c = lVar;
            return this;
        }

        a a(com.bytedance.sdk.openadsdk.h.a.a aVar) {
            if (aVar == null) {
                throw new IllegalArgumentException("cache == null");
            }
            this.d = aVar;
            return this;
        }

        a a(com.bytedance.sdk.openadsdk.h.b.c cVar) {
            if (cVar == null) {
                throw new IllegalArgumentException("db == null");
            }
            this.e = cVar;
            return this;
        }

        a a(List<i.b> list) {
            this.f = list;
            return this;
        }

        a a(int i) {
            this.g = i;
            return this;
        }

        a a(InterfaceC0071b interfaceC0071b) {
            this.i = interfaceC0071b;
            return this;
        }

        a a(i iVar) {
            this.h = iVar;
            return this;
        }

        a a(Object obj) {
            this.j = obj;
            return this;
        }

        b a() {
            if (this.d == null || this.e == null || TextUtils.isEmpty(this.f2122a) || TextUtils.isEmpty(this.f2123b) || this.c == null) {
                throw new IllegalArgumentException();
            }
            return new b(this);
        }
    }
}
