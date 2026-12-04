package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ff {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ee.a f374a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f375a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private short f376a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private byte[] f377b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f4657b = go.a(5) + Constants.ACCEPT_TIME_SEPARATOR_SERVER;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f4656a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final byte[] f373a = new byte[0];

    public ff() {
        this.f376a = (short) 2;
        this.f377b = f373a;
        this.f375a = null;
        this.f374a = new ee.a();
    }

    ff(ee.a aVar, short s, byte[] bArr) {
        this.f376a = (short) 2;
        this.f377b = f373a;
        this.f375a = null;
        this.f374a = aVar;
        this.f376a = s;
        this.f377b = bArr;
    }

    @Deprecated
    public static ff a(gd gdVar, String str) {
        int i;
        ff ffVar = new ff();
        try {
            i = Integer.parseInt(gdVar.k());
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m17a("Blob parse chid err " + e.getMessage());
            i = 1;
        }
        ffVar.a(i);
        ffVar.a(gdVar.j());
        ffVar.c(gdVar.m());
        ffVar.b(gdVar.n());
        ffVar.a("XMLMSG", (String) null);
        try {
            ffVar.a(gdVar.mo330a().getBytes("utf8"), str);
            if (TextUtils.isEmpty(str)) {
                ffVar.a((short) 3);
            } else {
                ffVar.a((short) 2);
                ffVar.a("SECMSG", (String) null);
            }
        } catch (UnsupportedEncodingException e2) {
            com.xiaomi.channel.commonutils.logger.b.m17a("Blob setPayload err： " + e2.getMessage());
        }
        return ffVar;
    }

    static ff a(ByteBuffer byteBuffer) throws IOException {
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            short s = byteBufferSlice.getShort(0);
            short s2 = byteBufferSlice.getShort(2);
            int i = byteBufferSlice.getInt(4);
            ee.a aVar = new ee.a();
            aVar.a(byteBufferSlice.array(), byteBufferSlice.arrayOffset() + 8, (int) s2);
            byte[] bArr = new byte[i];
            byteBufferSlice.position(s2 + 8);
            byteBufferSlice.get(bArr, 0, i);
            return new ff(aVar, s, bArr);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m17a("read Blob err :" + e.getMessage());
            throw new IOException("Malformed Input");
        }
    }

    public static synchronized String d() {
        StringBuilder sb;
        sb = new StringBuilder();
        sb.append(f4657b);
        long j = f4656a;
        f4656a = 1 + j;
        sb.append(Long.toString(j));
        return sb.toString();
    }

    public int a() {
        return this.f374a.c();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m292a() {
        return this.f374a.m215c();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    ByteBuffer mo293a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            byteBuffer = ByteBuffer.allocate(c());
        }
        byteBuffer.putShort(this.f376a);
        byteBuffer.putShort((short) this.f374a.a());
        byteBuffer.putInt(this.f377b.length);
        int iPosition = byteBuffer.position();
        this.f374a.a(byteBuffer.array(), byteBuffer.arrayOffset() + iPosition, this.f374a.a());
        byteBuffer.position(iPosition + this.f374a.a());
        byteBuffer.put(this.f377b);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public short m294a() {
        return this.f376a;
    }

    public void a(int i) {
        this.f374a.a(i);
    }

    public void a(long j, String str, String str2) {
        if (j != 0) {
            this.f374a.a(j);
        }
        if (!TextUtils.isEmpty(str)) {
            this.f374a.a(str);
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f374a.b(str2);
    }

    public void a(String str) {
        this.f374a.e(str);
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("command should not be empty");
        }
        this.f374a.c(str);
        this.f374a.m210a();
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f374a.d(str2);
    }

    public void a(short s) {
        this.f376a = s;
    }

    public void a(byte[] bArr, String str) {
        if (TextUtils.isEmpty(str)) {
            this.f374a.c(0);
        } else {
            this.f374a.c(1);
            bArr = com.xiaomi.push.service.au.a(com.xiaomi.push.service.au.a(str, e()), bArr);
        }
        this.f377b = bArr;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m295a() {
        return this.f374a.j();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m296a() {
        return this.f377b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m297a(String str) {
        if (this.f374a.e() == 1) {
            return com.xiaomi.push.service.au.a(com.xiaomi.push.service.au.a(str, e()), this.f377b);
        }
        if (this.f374a.e() == 0) {
            return this.f377b;
        }
        com.xiaomi.channel.commonutils.logger.b.m17a("unknow cipher = " + this.f374a.e());
        return this.f377b;
    }

    public int b() {
        return this.f374a.f();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public String m298b() {
        return this.f374a.m217d();
    }

    public void b(String str) {
        this.f375a = str;
    }

    public int c() {
        return this.f374a.b() + 8 + this.f377b.length;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public String m299c() {
        return this.f374a.m221f();
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iIndexOf = str.indexOf("@");
        try {
            long j = Long.parseLong(str.substring(0, iIndexOf));
            int iIndexOf2 = str.indexOf("/", iIndexOf);
            String strSubstring = str.substring(iIndexOf + 1, iIndexOf2);
            String strSubstring2 = str.substring(iIndexOf2 + 1);
            this.f374a.a(j);
            this.f374a.a(strSubstring);
            this.f374a.b(strSubstring2);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m17a("Blob parse user err " + e.getMessage());
        }
    }

    public String e() {
        String strM219e = this.f374a.m219e();
        if ("ID_NOT_AVAILABLE".equals(strM219e)) {
            return null;
        }
        if (this.f374a.g()) {
            return strM219e;
        }
        String strD = d();
        this.f374a.e(strD);
        return strD;
    }

    public String f() {
        return this.f375a;
    }

    public String g() {
        if (!this.f374a.m214b()) {
            return null;
        }
        return Long.toString(this.f374a.m209a()) + "@" + this.f374a.m211a() + "/" + this.f374a.m213b();
    }

    public String toString() {
        return "Blob [chid=" + a() + "; Id=" + e() + "; cmd=" + m292a() + "; type=" + ((int) m294a()) + "; from=" + g() + " ]";
    }
}
