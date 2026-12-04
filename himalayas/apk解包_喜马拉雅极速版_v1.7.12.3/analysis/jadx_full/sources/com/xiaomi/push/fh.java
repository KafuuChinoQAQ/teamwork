package com.xiaomi.push;

import android.os.Build;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes.dex */
public class fh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4660a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fk f384a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private OutputStream f385a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4661b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    ByteBuffer f386a = ByteBuffer.allocate(2048);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private ByteBuffer f389b = ByteBuffer.allocate(4);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Adler32 f387a = new Adler32();

    fh(OutputStream outputStream, fk fkVar) {
        this.f385a = new BufferedOutputStream(outputStream);
        this.f384a = fkVar;
        TimeZone timeZone = TimeZone.getDefault();
        this.f4660a = timeZone.getRawOffset() / 3600000;
        this.f4661b = timeZone.useDaylightTime() ? 1 : 0;
    }

    public int a(ff ffVar) {
        int iC = ffVar.c();
        if (iC > 32768) {
            com.xiaomi.channel.commonutils.logger.b.m17a("Blob size=" + iC + " should be less than " + WXMediaMessage.THUMB_LENGTH_LIMIT + " Drop blob chid=" + ffVar.a() + " id=" + ffVar.e());
            return 0;
        }
        this.f386a.clear();
        int i = iC + 8 + 4;
        if (i > this.f386a.capacity() || this.f386a.capacity() > 4096) {
            this.f386a = ByteBuffer.allocate(i);
        }
        this.f386a.putShort((short) -15618);
        this.f386a.putShort((short) 5);
        this.f386a.putInt(iC);
        int iPosition = this.f386a.position();
        this.f386a = ffVar.mo293a(this.f386a);
        if (!"CONN".equals(ffVar.m292a())) {
            if (this.f388a == null) {
                this.f388a = this.f384a.m304a();
            }
            com.xiaomi.push.service.au.a(this.f388a, this.f386a.array(), true, iPosition, iC);
        }
        this.f387a.reset();
        this.f387a.update(this.f386a.array(), 0, this.f386a.position());
        this.f389b.putInt(0, (int) this.f387a.getValue());
        this.f385a.write(this.f386a.array(), 0, this.f386a.position());
        this.f385a.write(this.f389b.array(), 0, 4);
        this.f385a.flush();
        int iPosition2 = this.f386a.position() + 4;
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] Wrote {cmd=" + ffVar.m292a() + ";chid=" + ffVar.a() + ";len=" + iPosition2 + "}");
        return iPosition2;
    }

    public void a() {
        ee.e eVar = new ee.e();
        eVar.a(106);
        eVar.a(Build.MODEL);
        eVar.b(t.m589a());
        eVar.c(com.xiaomi.push.service.ba.m553a());
        eVar.b(38);
        eVar.d(this.f384a.b());
        eVar.e(this.f384a.mo319a());
        eVar.f(Locale.getDefault().toString());
        eVar.c(Build.VERSION.SDK_INT);
        byte[] bArrMo316a = this.f384a.mo319a().mo316a();
        if (bArrMo316a != null) {
            eVar.a(ee.b.a(bArrMo316a));
        }
        ff ffVar = new ff();
        ffVar.a(0);
        ffVar.a("CONN", (String) null);
        ffVar.a(0L, "xiaomi.com", null);
        ffVar.a(eVar.a(), (String) null);
        a(ffVar);
        com.xiaomi.channel.commonutils.logger.b.m17a("[slim] open conn: andver=" + Build.VERSION.SDK_INT + " sdk=38 hash=" + com.xiaomi.push.service.ba.m553a() + " tz=" + this.f4660a + Constants.COLON_SEPARATOR + this.f4661b + " Model=" + Build.MODEL + " os=" + Build.VERSION.INCREMENTAL);
    }

    public void b() throws IOException {
        ff ffVar = new ff();
        ffVar.a("CLOSE", (String) null);
        a(ffVar);
        this.f385a.close();
    }
}
