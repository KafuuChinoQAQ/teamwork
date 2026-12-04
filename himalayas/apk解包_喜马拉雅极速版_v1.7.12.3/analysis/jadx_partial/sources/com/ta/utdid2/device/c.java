package com.ta.utdid2.device;

import android.content.Context;
import android.provider.Settings;
import com.ta.utdid2.b.a.g;
import com.ta.utdid2.b.a.i;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.ta.utdid2.c.a.c f23a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private d f24a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.ta.utdid2.c.a.c f3363b;
    private String m;
    private Context mContext;
    private String n;
    private static final Object f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f3362a = null;
    private static final String o = ".UTSystemConfig" + File.separator + "Global";
    private String l = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Pattern f25a = Pattern.compile("[^0-9a-zA-Z=/+]+");

    public c(Context context) {
        this.mContext = null;
        this.f24a = null;
        this.m = "xx_utdid_key";
        this.n = "xx_utdid_domain";
        this.f23a = null;
        this.f3363b = null;
        this.mContext = context;
        this.f3363b = new com.ta.utdid2.c.a.c(context, o, "Alvin2", false, true);
        this.f23a = new com.ta.utdid2.c.a.c(context, ".DataStorage", "ContextData", false, true);
        this.f24a = new d();
        this.m = String.format("K_%d", Integer.valueOf(i.a(this.m)));
        this.n = String.format("D_%d", Integer.valueOf(i.a(this.n)));
    }

    private void d() {
        com.ta.utdid2.c.a.c cVar = this.f3363b;
        if (cVar != null) {
            if (i.m8a(cVar.getString("UTDID2"))) {
                String string = this.f3363b.getString("UTDID");
                if (!i.m8a(string)) {
                    f(string);
                }
            }
            boolean z = false;
            if (!i.m8a(this.f3363b.getString("DID"))) {
                this.f3363b.remove("DID");
                z = true;
            }
            if (!i.m8a(this.f3363b.getString("EI"))) {
                this.f3363b.remove("EI");
                z = true;
            }
            if (!i.m8a(this.f3363b.getString("SI"))) {
                this.f3363b.remove("SI");
                z = true;
            }
            if (z) {
                this.f3363b.commit();
            }
        }
    }

    public static c a(Context context) {
        if (context != null && f3362a == null) {
            synchronized (f) {
                if (f3362a == null) {
                    f3362a = new c(context);
                    f3362a.d();
                }
            }
        }
        return f3362a;
    }

    private void f(String str) {
        com.ta.utdid2.c.a.c cVar;
        if (b(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (str.length() != 24 || (cVar = this.f3363b) == null) {
                return;
            }
            cVar.putString("UTDID2", str);
            this.f3363b.commit();
        }
    }

    private void g(String str) {
        com.ta.utdid2.c.a.c cVar;
        if (str == null || (cVar = this.f23a) == null || str.equals(cVar.getString(this.m))) {
            return;
        }
        this.f23a.putString(this.m, str);
        this.f23a.commit();
    }

    private void h(String str) {
        if (this.mContext.checkCallingOrSelfPermission("android.permission.WRITE_SETTINGS") == 0 && b(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length()) {
                String string = null;
                try {
                    string = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
                } catch (Exception unused) {
                }
                if (b(string)) {
                    return;
                }
                try {
                    Settings.System.putString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk", str);
                } catch (Exception unused2) {
                }
            }
        }
    }

    private void i(String str) {
        String string;
        try {
            string = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
        } catch (Exception unused) {
            string = null;
        }
        if (str.equals(string)) {
            return;
        }
        try {
            Settings.System.putString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp", str);
        } catch (Exception unused2) {
        }
    }

    private void j(String str) {
        if (this.mContext.checkCallingOrSelfPermission("android.permission.WRITE_SETTINGS") != 0 || str == null) {
            return;
        }
        i(str);
    }

    private String g() {
        com.ta.utdid2.c.a.c cVar = this.f3363b;
        if (cVar == null) {
            return null;
        }
        String string = cVar.getString("UTDID2");
        if (i.m8a(string) || this.f24a.a(string) == null) {
            return null;
        }
        return string;
    }

    private boolean b(String str) {
        if (str != null) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length() && !this.f25a.matcher(str).find()) {
                return true;
            }
        }
        return false;
    }

    public synchronized String getValue() {
        if (this.l != null) {
            return this.l;
        }
        return h();
    }

    public synchronized String h() {
        String string;
        String string2 = "";
        try {
            string2 = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
        } catch (Exception unused) {
        }
        if (b(string2)) {
            return string2;
        }
        e eVar = new e();
        boolean z = false;
        try {
            string = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
        } catch (Exception unused2) {
            string = null;
        }
        if (i.m8a(string)) {
            z = true;
        } else {
            String strC = eVar.c(string);
            if (b(strC)) {
                h(strC);
                return strC;
            }
            String strB = eVar.b(string);
            if (b(strB)) {
                String strA = this.f24a.a(strB);
                if (!i.m8a(strA)) {
                    j(strA);
                    try {
                        string = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
                    } catch (Exception unused3) {
                    }
                }
            }
            String strB2 = this.f24a.b(string);
            if (b(strB2)) {
                this.l = strB2;
                f(strB2);
                g(string);
                h(this.l);
                return this.l;
            }
        }
        String strG = g();
        if (b(strG)) {
            String strA2 = this.f24a.a(strG);
            if (z) {
                j(strA2);
            }
            h(strG);
            g(strA2);
            this.l = strG;
            return strG;
        }
        String string3 = this.f23a.getString(this.m);
        if (!i.m8a(string3)) {
            String strB3 = eVar.b(string3);
            if (!b(strB3)) {
                strB3 = this.f24a.b(string3);
            }
            if (b(strB3)) {
                String strA3 = this.f24a.a(strB3);
                if (!i.m8a(strB3)) {
                    this.l = strB3;
                    if (z) {
                        j(strA3);
                    }
                    f(this.l);
                    return this.l;
                }
            }
        }
        try {
            byte[] bArrA = a();
            if (bArrA != null) {
                this.l = com.ta.utdid2.b.a.b.encodeToString(bArrA, 2);
                f(this.l);
                String strC2 = this.f24a.c(bArrA);
                if (strC2 != null) {
                    if (z) {
                        j(strC2);
                    }
                    g(strC2);
                }
                return this.l;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private final byte[] a() throws Exception {
        String string;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNextInt = new Random().nextInt();
        byte[] bytes = com.ta.utdid2.b.a.e.getBytes(iCurrentTimeMillis);
        byte[] bytes2 = com.ta.utdid2.b.a.e.getBytes(iNextInt);
        byteArrayOutputStream.write(bytes, 0, 4);
        byteArrayOutputStream.write(bytes2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            string = g.a(this.mContext);
        } catch (Exception unused) {
            StringBuilder sb = new StringBuilder();
            sb.append(new Random().nextInt());
            string = sb.toString();
        }
        byteArrayOutputStream.write(com.ta.utdid2.b.a.e.getBytes(i.a(string)), 0, 4);
        byteArrayOutputStream.write(com.ta.utdid2.b.a.e.getBytes(i.a(b(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }

    private static String b(byte[] bArr) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec("d6fc3a4a06adbde89223bvefedc24fecde188aaa9161".getBytes(), mac.getAlgorithm()));
        return com.ta.utdid2.b.a.b.encodeToString(mac.doFinal(bArr), 2);
    }
}
