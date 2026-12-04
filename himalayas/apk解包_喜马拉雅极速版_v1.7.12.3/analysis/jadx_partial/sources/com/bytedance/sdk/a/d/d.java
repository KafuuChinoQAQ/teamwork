package com.bytedance.sdk.a.d;

import android.os.SystemClock;
import com.coloros.mcssdk.mode.Message;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public class d implements com.bytedance.sdk.a.g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final boolean f1268a = r.f1295a;
    protected final com.bytedance.sdk.a.g.a aFu;
    protected final e aFv;

    public d(com.bytedance.sdk.a.g.a aVar) {
        this(aVar, new e(Message.MESSAGE_BASE));
    }

    public d(com.bytedance.sdk.a.g.a aVar, e eVar) {
        this.aFu = aVar;
        this.aFv = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01b4 A[Catch: Throwable -> 0x01bb, TRY_LEAVE, TryCatch #0 {Throwable -> 0x01bb, blocks: (B:102:0x01ae, B:104:0x01b4), top: B:113:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [com.bytedance.sdk.a.d.d] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bytedance.sdk.a.g.c
    public m c(c<?> cVar) throws Throwable {
        ?? r17;
        byte[] bArr;
        Throwable th;
        ?? r1;
        while (true) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            List<a> listEmptyList = Collections.emptyList();
            b bVar = null;
            try {
                b bVarPerformRequest = this.aFu.performRequest(cVar, a(cVar.getCacheEntry()));
                try {
                    try {
                        int statusCode = bVarPerformRequest.getStatusCode();
                        List<a> listUZ = bVarPerformRequest.uZ();
                        if (statusCode == 304) {
                            try {
                                com.bytedance.sdk.a.g.b.a cacheEntry = cVar.getCacheEntry();
                                if (cacheEntry == null) {
                                    m mVar = new m(TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, (byte[]) null, true, SystemClock.elapsedRealtime() - jElapsedRealtime, listUZ);
                                    if (bVarPerformRequest != null) {
                                        try {
                                            if (bVarPerformRequest.getContent() != null) {
                                                bVarPerformRequest.getContent().close();
                                            }
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    return mVar;
                                }
                                m mVar2 = new m(TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, cacheEntry.f1310b, true, SystemClock.elapsedRealtime() - jElapsedRealtime, a(listUZ, cacheEntry));
                                if (bVarPerformRequest != null) {
                                    try {
                                        if (bVarPerformRequest.getContent() != null) {
                                            bVarPerformRequest.getContent().close();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                                return mVar2;
                            } catch (IOException e) {
                                e = e;
                                bArr = null;
                                bVar = bVarPerformRequest;
                                r17 = listUZ;
                            }
                        } else {
                            try {
                                byte[] bArrA = a(cVar, bVarPerformRequest);
                                try {
                                    r1 = this;
                                    r1.a(SystemClock.elapsedRealtime() - jElapsedRealtime, cVar, bArrA, statusCode);
                                    try {
                                        if (statusCode < 200 || statusCode > 299) {
                                            break;
                                        }
                                        m mVar3 = new m(statusCode, bArrA, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listUZ);
                                        if (bVarPerformRequest != null) {
                                            try {
                                                if (bVarPerformRequest.getContent() != null) {
                                                    bVarPerformRequest.getContent().close();
                                                }
                                            } catch (Throwable unused3) {
                                            }
                                        }
                                        return mVar3;
                                    } catch (IOException e2) {
                                        e = e2;
                                    }
                                } catch (IOException e3) {
                                    e = e3;
                                    r1 = listUZ;
                                }
                                r17 = r1;
                                bVar = bVarPerformRequest;
                                bArr = bArrA;
                            } catch (IOException e4) {
                                e = e4;
                                listEmptyList = listUZ;
                                r17 = listEmptyList;
                                bArr = null;
                                bVar = bVarPerformRequest;
                            }
                        }
                    } catch (IOException e5) {
                        e = e5;
                    }
                } catch (MalformedURLException e6) {
                    e = e6;
                    throw new RuntimeException("Bad URL " + cVar.getUrl(), e);
                } catch (SocketTimeoutException unused4) {
                    bVar = bVarPerformRequest;
                    a("socket", cVar, new com.bytedance.sdk.a.f.h());
                    if (bVar != null && bVar.getContent() != null) {
                        bVar.getContent().close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bVar = bVarPerformRequest;
                    if (bVar != null) {
                        try {
                            if (bVar.getContent() != null) {
                                bVar.getContent().close();
                            }
                        } catch (Throwable unused5) {
                        }
                    }
                    throw th;
                }
            } catch (MalformedURLException e7) {
                e = e7;
            } catch (SocketTimeoutException unused6) {
            } catch (IOException e8) {
                e = e8;
                r17 = listEmptyList;
                bArr = null;
            }
            if (bVar == null) {
                throw new com.bytedance.sdk.a.f.e(e);
            }
            try {
                int statusCode2 = bVar.getStatusCode();
                r.h("Unexpected response code %d for %s", Integer.valueOf(statusCode2), cVar.getUrl());
                if (bArr != null) {
                    m mVar4 = new m(statusCode2, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, (List<a>) r17);
                    if (statusCode2 == 401 || statusCode2 == 403) {
                        a("auth", cVar, new com.bytedance.sdk.a.f.b(mVar4));
                    } else {
                        if (statusCode2 >= 400 && statusCode2 <= 499) {
                            throw new com.bytedance.sdk.a.f.c(mVar4);
                        }
                        if (statusCode2 < 500 || statusCode2 > 599) {
                            throw new com.bytedance.sdk.a.f.g(mVar4);
                        }
                        if (!cVar.shouldRetryServerErrors()) {
                            throw new com.bytedance.sdk.a.f.g(mVar4);
                        }
                        a("server", cVar, new com.bytedance.sdk.a.f.g(mVar4));
                    }
                } else {
                    a("network", cVar, new com.bytedance.sdk.a.f.d());
                }
                if (bVar != null) {
                    try {
                        if (bVar.getContent() != null) {
                            bVar.getContent().close();
                        }
                    } catch (Throwable unused7) {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (bVar != null) {
                    if (bVar.getContent() != null) {
                        bVar.getContent().close();
                    }
                }
                throw th;
            }
        }
        throw new IOException();
    }

    private void a(long j, c<?> cVar, byte[] bArr, int i) {
        if (f1268a || j > 3000) {
            Object[] objArr = new Object[5];
            objArr[0] = cVar;
            objArr[1] = Long.valueOf(j);
            objArr[2] = bArr != null ? Integer.valueOf(bArr.length) : "null";
            objArr[3] = Integer.valueOf(i);
            objArr[4] = Integer.valueOf(cVar.getRetryPolicy().b());
            r.g("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
        }
    }

    private static void a(String str, c<?> cVar, com.bytedance.sdk.a.f.a aVar) throws com.bytedance.sdk.a.f.a {
        com.bytedance.sdk.a.g.e retryPolicy = cVar.getRetryPolicy();
        int timeoutMs = cVar.getTimeoutMs();
        try {
            retryPolicy.b(aVar);
            cVar.addMarker(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(timeoutMs)));
        } catch (com.bytedance.sdk.a.f.a e) {
            cVar.addMarker(String.format("%s-timeout-giveup [timeout=%s]", str, Integer.valueOf(timeoutMs)));
            throw e;
        }
    }

    private Map<String, String> a(com.bytedance.sdk.a.g.b.a aVar) {
        if (aVar == null) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        if (aVar.c != null) {
            map.put("If-None-Match", aVar.c);
        }
        if (aVar.e > 0) {
            map.put("If-Modified-Since", com.bytedance.sdk.a.e.c.a(aVar.e));
        }
        return map;
    }

    protected byte[] a(c<?> cVar, b bVar) throws com.bytedance.sdk.a.f.g, IOException {
        if (cVar instanceof com.bytedance.sdk.a.b.c) {
            return ((com.bytedance.sdk.a.b.c) cVar).a(bVar);
        }
        InputStream content = bVar.getContent();
        if (content != null) {
            return a(content, bVar.getContentLength());
        }
        return new byte[0];
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private byte[] a(InputStream inputStream, int i) throws com.bytedance.sdk.a.f.g, IOException {
        f fVar = new f(this.aFv, i);
        try {
            if (inputStream == null) {
                throw new com.bytedance.sdk.a.f.g();
            }
            byte[] bArrA = this.aFv.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            while (true) {
                int i2 = inputStream.read(bArrA);
                if (i2 == -1) {
                    break;
                }
                fVar.write(bArrA, 0, i2);
            }
            byte[] byteArray = fVar.toByteArray();
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                    r.f("Error occurred when closing InputStream", new Object[0]);
                }
            }
            this.aFv.a(bArrA);
            fVar.close();
            return byteArray;
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                    r.f("Error occurred when closing InputStream", new Object[0]);
                }
            }
            this.aFv.a((byte[]) null);
            fVar.close();
            throw th;
        }
    }

    private static List<a> a(List<a> list, com.bytedance.sdk.a.g.b.a aVar) {
        ArrayList arrayList = new ArrayList();
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (list != null && !list.isEmpty()) {
            for (a aVar2 : list) {
                treeSet.add(aVar2.getName());
                arrayList.add(aVar2);
            }
        }
        if (aVar != null) {
            if (aVar.i != null) {
                if (!aVar.i.isEmpty()) {
                    for (a aVar3 : aVar.i) {
                        if (!treeSet.contains(aVar3.getName())) {
                            arrayList.add(aVar3);
                        }
                    }
                }
            } else if (!aVar.h.isEmpty()) {
                for (Map.Entry<String, String> entry : aVar.h.entrySet()) {
                    if (!treeSet.contains(entry.getKey())) {
                        arrayList.add(new a(entry.getKey(), entry.getValue()));
                    }
                }
            }
        }
        return arrayList;
    }
}
