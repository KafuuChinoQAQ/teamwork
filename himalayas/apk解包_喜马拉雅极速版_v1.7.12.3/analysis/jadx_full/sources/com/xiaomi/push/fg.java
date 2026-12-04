package com.xiaomi.push;

import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes.dex */
class fg {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fk f378a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private InputStream f379a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile boolean f382a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f383a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ByteBuffer f380a = ByteBuffer.allocate(2048);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f4659b = ByteBuffer.allocate(4);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Adler32 f381a = new Adler32();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private fi f4658a = new fi();

    fg(InputStream inputStream, fk fkVar) {
        this.f379a = new BufferedInputStream(inputStream);
        this.f378a = fkVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b5  */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x00b5, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private ByteBuffer a() throws IOException {
        int i;
        int i2;
        byte[] bArr;
        this.f380a.clear();
        a(this.f380a, 8);
        short s = this.f380a.getShort(0);
        short s2 = this.f380a.getShort(2);
        if (s != -15618 || s2 != 5) {
            throw new IOException("Malformed Input");
        }
        int i3 = this.f380a.getInt(4);
        int iPosition = this.f380a.position();
        if (i3 > 32768) {
            throw new IOException("Blob size too large");
        }
        if (i3 + 4 <= this.f380a.remaining()) {
            if (this.f380a.capacity() > 4096) {
                i = 2048;
                if (i3 < 2048) {
                }
            }
            a(this.f380a, i3);
            this.f4659b.clear();
            a(this.f4659b, 4);
            this.f4659b.position(0);
            i2 = this.f4659b.getInt();
            this.f381a.reset();
            this.f381a.update(this.f380a.array(), 0, this.f380a.position());
            if (i2 == ((int) this.f381a.getValue())) {
                bArr = this.f383a;
                if (bArr != null) {
                    com.xiaomi.push.service.au.a(bArr, this.f380a.array(), true, iPosition, i3);
                }
                return this.f380a;
            }
            com.xiaomi.channel.commonutils.logger.b.m17a("CRC = " + ((int) this.f381a.getValue()) + " and " + i2);
            throw new IOException("Corrupted Blob bad CRC");
        }
        i = i3 + 2048;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        byteBufferAllocate.put(this.f380a.array(), 0, this.f380a.arrayOffset() + this.f380a.position());
        this.f380a = byteBufferAllocate;
        a(this.f380a, i3);
        this.f4659b.clear();
        a(this.f4659b, 4);
        this.f4659b.position(0);
        i2 = this.f4659b.getInt();
        this.f381a.reset();
        this.f381a.update(this.f380a.array(), 0, this.f380a.position());
        if (i2 == ((int) this.f381a.getValue())) {
            bArr = this.f383a;
            if (bArr != null) {
                com.xiaomi.push.service.au.a(bArr, this.f380a.array(), true, iPosition, i3);
            }
            return this.f380a;
        }
        com.xiaomi.channel.commonutils.logger.b.m17a("CRC = " + ((int) this.f381a.getValue()) + " and " + i2);
        throw new IOException("Corrupted Blob bad CRC");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void a(ByteBuffer byteBuffer, int i) throws IOException {
        int iPosition = byteBuffer.position();
        do {
            int i2 = this.f379a.read(byteBuffer.array(), iPosition, i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i -= i2;
            iPosition += i2;
        } while (i > 0);
        byteBuffer.position(iPosition);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void c() throws IOException {
        StringBuilder sb;
        String string;
        boolean z = false;
        this.f382a = false;
        ff ffVarM300a = m300a();
        if ("CONN".equals(ffVarM300a.m292a())) {
            ee.f fVarA = ee.f.a(ffVarM300a.m296a());
            if (fVarA.m255a()) {
                this.f378a.a(fVarA.m254a());
                z = true;
            }
            if (fVarA.c()) {
                ee.b bVarM253a = fVarA.m253a();
                ff ffVar = new ff();
                ffVar.a("SYNC", "CONF");
                ffVar.a(bVarM253a.a(), (String) null);
                this.f378a.a(ffVar);
            }
            com.xiaomi.channel.commonutils.logger.b.m17a("[Slim] CONN: host = " + fVarA.m256b());
        }
        if (!z) {
            com.xiaomi.channel.commonutils.logger.b.m17a("[Slim] Invalid CONN");
            throw new IOException("Invalid Connection");
        }
        this.f383a = this.f378a.m304a();
        while (!this.f382a) {
            ff ffVarM300a2 = m300a();
            this.f378a.c();
            switch (ffVarM300a2.m294a()) {
                case 1:
                    this.f378a.a(ffVarM300a2);
                    break;
                case 2:
                    if ("SECMSG".equals(ffVarM300a2.m292a()) && ((ffVarM300a2.a() == 2 || ffVarM300a2.a() == 3) && TextUtils.isEmpty(ffVarM300a2.m298b()))) {
                        try {
                            this.f378a.b(this.f4658a.a(ffVarM300a2.m297a(com.xiaomi.push.service.al.a().a(Integer.valueOf(ffVarM300a2.a()).toString(), ffVarM300a2.g()).h), this.f378a));
                        } catch (Exception e) {
                            e = e;
                            sb = new StringBuilder();
                            sb.append("[Slim] Parse packet from Blob chid=");
                            sb.append(ffVarM300a2.a());
                            sb.append("; Id=");
                            sb.append(ffVarM300a2.e());
                            sb.append(" failure:");
                            sb.append(e.getMessage());
                            string = sb.toString();
                            com.xiaomi.channel.commonutils.logger.b.m17a(string);
                        }
                    } else {
                        this.f378a.a(ffVarM300a2);
                    }
                    break;
                case 3:
                    try {
                        this.f378a.b(this.f4658a.a(ffVarM300a2.m296a(), this.f378a));
                    } catch (Exception e2) {
                        e = e2;
                        sb = new StringBuilder();
                        sb.append("[Slim] Parse packet from Blob chid=");
                        sb.append(ffVarM300a2.a());
                        sb.append("; Id=");
                        sb.append(ffVarM300a2.e());
                        sb.append(" failure:");
                        sb.append(e.getMessage());
                        string = sb.toString();
                        com.xiaomi.channel.commonutils.logger.b.m17a(string);
                    }
                    break;
                default:
                    string = "[Slim] unknow blob type " + ((int) ffVarM300a2.m294a());
                    com.xiaomi.channel.commonutils.logger.b.m17a(string);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    ff m300a() throws IOException {
        int iPosition;
        try {
            ByteBuffer byteBufferA = a();
            iPosition = byteBufferA.position();
            try {
                byteBufferA.flip();
                byteBufferA.position(8);
                ff fjVar = iPosition == 8 ? new fj() : ff.a(byteBufferA.slice());
                com.xiaomi.channel.commonutils.logger.b.c("[Slim] Read {cmd=" + fjVar.m292a() + ";chid=" + fjVar.a() + ";len=" + iPosition + "}");
                return fjVar;
            } catch (IOException e) {
                e = e;
                if (iPosition == 0) {
                    iPosition = this.f380a.position();
                }
                StringBuilder sb = new StringBuilder();
                sb.append("[Slim] read Blob [");
                byte[] bArrArray = this.f380a.array();
                if (iPosition > 128) {
                    iPosition = TbsListener.ErrorCode.DOWNLOAD_INTERRUPT;
                }
                sb.append(af.a(bArrArray, 0, iPosition));
                sb.append("] Err:");
                sb.append(e.getMessage());
                com.xiaomi.channel.commonutils.logger.b.m17a(sb.toString());
                throw e;
            }
        } catch (IOException e2) {
            e = e2;
            iPosition = 0;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    void m301a() throws IOException {
        try {
            c();
        } catch (IOException e) {
            if (!this.f382a) {
                throw e;
            }
        }
    }

    void b() {
        this.f382a = true;
    }
}
