package com.bytedance.sdk.a.b;

import android.text.TextUtils;
import com.bytedance.sdk.a.d.m;
import com.bytedance.sdk.a.d.p;
import com.bytedance.sdk.a.d.r;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes.dex */
public class c extends com.bytedance.sdk.a.d.c<File> {
    private p.a<File> aEN;
    private File c;
    private File d;
    private final Object e;

    public interface a extends p.a<File> {
        void a(long j, long j2);
    }

    public c(String str, String str2, p.a<File> aVar) {
        super(str2, aVar);
        this.e = new Object();
        this.aEN = aVar;
        this.c = new File(str);
        this.d = new File(str + ".tmp");
        try {
            if (this.c != null && this.c.getParentFile() != null && !this.c.getParentFile().exists()) {
                this.c.getParentFile().mkdirs();
            }
        } catch (Throwable unused) {
        }
        setRetryPolicy(new com.bytedance.sdk.a.d.h(25000, 1, 1.0f));
        setShouldCache(false);
    }

    public File uQ() {
        return this.c;
    }

    public File uR() {
        return this.d;
    }

    @Override // com.bytedance.sdk.a.d.c
    public void cancel() {
        super.cancel();
        synchronized (this.e) {
            this.aEN = null;
        }
    }

    @Override // com.bytedance.sdk.a.d.c
    public Map<String, String> getHeaders() throws com.bytedance.sdk.a.f.b {
        HashMap map = new HashMap();
        map.put("Range", "bytes=" + this.d.length() + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        map.put("Accept-Encoding", "identity");
        return map;
    }

    @Override // com.bytedance.sdk.a.d.c
    protected p<File> a(m mVar) {
        if (!isCanceled()) {
            if (this.d.canRead() && this.d.length() > 0) {
                if (this.d.renameTo(this.c)) {
                    return p.a((Object) null, com.bytedance.sdk.a.e.c.c(mVar));
                }
                h();
                return p.c(new com.bytedance.sdk.a.f.a("Can't rename the download temporary file!"));
            }
            h();
            return p.c(new com.bytedance.sdk.a.f.a("Download temporary file was invalid!"));
        }
        h();
        return p.c(new com.bytedance.sdk.a.f.a("Request was Canceled!"));
    }

    private void h() {
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
        try {
            this.c.delete();
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0157 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0164 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public byte[] a(com.bytedance.sdk.a.d.b bVar) throws Throwable {
        RandomAccessFile randomAccessFile;
        InputStream gZIPInputStream;
        Throwable th;
        long contentLength = bVar.getContentLength();
        if (contentLength <= 0) {
            r.g("Response doesn't present Content-Length!", new Object[0]);
        }
        long length = uR().length();
        boolean zC = c(bVar);
        if (zC) {
            contentLength += length;
            String strA = a(bVar, "Content-Range");
            if (!TextUtils.isEmpty(strA)) {
                String str = "bytes " + length + Constants.ACCEPT_TIME_SEPARATOR_SERVER + (contentLength - 1);
                if (TextUtils.indexOf(strA, str) == -1) {
                    throw new IllegalStateException("The Content-Range Header is invalid Assume[" + str + "] vs Real[" + strA + "], please remove the temporary file [" + uR() + "].");
                }
            }
        }
        if (contentLength > 0 && uQ().length() == contentLength) {
            uQ().renameTo(uR());
            a(contentLength, contentLength);
            return null;
        }
        if (uQ() != null && uQ().exists()) {
            uQ().delete();
        }
        try {
            randomAccessFile = new RandomAccessFile(uR(), "rw");
            try {
                if (zC) {
                    randomAccessFile.seek(length);
                } else {
                    randomAccessFile.setLength(0L);
                    length = 0;
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            randomAccessFile = null;
        }
        try {
            InputStream content = bVar.getContent();
            try {
                gZIPInputStream = (!b(bVar) || (content instanceof GZIPInputStream)) ? content : new GZIPInputStream(content);
                try {
                    try {
                        byte[] bArr = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
                        a(length, contentLength);
                        do {
                            int i = gZIPInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            randomAccessFile.write(bArr, 0, i);
                            length += (long) i;
                            a(length, contentLength);
                        } while (!isCanceled());
                        if (gZIPInputStream != null) {
                            try {
                                gZIPInputStream.close();
                            } catch (Throwable unused3) {
                                r.f("Error occured when calling InputStream.close", new Object[0]);
                            }
                        }
                        if (gZIPInputStream != null) {
                            try {
                                gZIPInputStream.close();
                            } catch (Throwable unused4) {
                                r.f("Error occured when calling consumingContent", new Object[0]);
                            }
                        }
                    } catch (Throwable unused5) {
                        r.f("Error occured when FileRequest.parseHttpResponse", new Object[0]);
                        if (gZIPInputStream != null) {
                            try {
                                gZIPInputStream.close();
                            } catch (Throwable unused6) {
                                r.f("Error occured when calling InputStream.close", new Object[0]);
                            }
                        }
                        if (gZIPInputStream != null) {
                            try {
                                gZIPInputStream.close();
                            } catch (Throwable unused7) {
                                r.f("Error occured when calling consumingContent", new Object[0]);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (Throwable unused8) {
                            r.f("Error occured when calling InputStream.close", new Object[0]);
                        }
                    }
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (Throwable unused9) {
                            r.f("Error occured when calling consumingContent", new Object[0]);
                        }
                    }
                    try {
                        randomAccessFile.close();
                        throw th;
                    } catch (Throwable unused10) {
                        r.f("Error occured when calling tmpFile.close", new Object[0]);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                gZIPInputStream = content;
                if (gZIPInputStream != null) {
                    gZIPInputStream.close();
                }
                if (gZIPInputStream != null) {
                    gZIPInputStream.close();
                }
                randomAccessFile.close();
                throw th;
            }
        } catch (Throwable unused11) {
            gZIPInputStream = null;
        }
        try {
            randomAccessFile.close();
        } catch (Throwable unused12) {
            r.f("Error occured when calling tmpFile.close", new Object[0]);
        }
        return null;
    }

    private boolean b(com.bytedance.sdk.a.d.b bVar) {
        return TextUtils.equals(a(bVar, "Content-Encoding"), "gzip");
    }

    private boolean c(com.bytedance.sdk.a.d.b bVar) {
        if (TextUtils.equals(a(bVar, "Accept-Ranges"), "bytes")) {
            return true;
        }
        String strA = a(bVar, "Content-Range");
        return strA != null && strA.startsWith("bytes");
    }

    private String a(com.bytedance.sdk.a.d.b bVar, String str) {
        if (bVar == null || bVar.uZ() == null || bVar.uZ().isEmpty()) {
            return null;
        }
        for (com.bytedance.sdk.a.d.a aVar : bVar.uZ()) {
            if (aVar != null && TextUtils.equals(aVar.getName(), str)) {
                return aVar.getValue();
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.a.d.c
    protected void a(p<File> pVar) {
        p.a<File> aVar;
        synchronized (this.e) {
            aVar = this.aEN;
        }
        if (aVar != null) {
            aVar.a(p.a(this.c, pVar.aFQ));
        }
    }

    @Override // com.bytedance.sdk.a.d.c
    protected void a(long j, long j2) {
        p.a<File> aVar;
        synchronized (this.e) {
            aVar = this.aEN;
        }
        if (aVar instanceof a) {
            ((a) aVar).a(j, j2);
        }
    }

    @Override // com.bytedance.sdk.a.d.c
    public com.bytedance.sdk.a.d.c.b getPriority() {
        return com.bytedance.sdk.a.d.c.b.LOW;
    }
}
