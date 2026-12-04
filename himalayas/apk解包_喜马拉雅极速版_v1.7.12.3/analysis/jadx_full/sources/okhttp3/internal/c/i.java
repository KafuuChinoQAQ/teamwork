package okhttp3.internal.c;

import java.net.Proxy;
import okhttp3.aa;
import okhttp3.t;

/* JADX INFO: loaded from: classes2.dex */
public final class i {
    public static String a(aa aaVar, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(aaVar.aDt());
        sb.append(' ');
        if (b(aaVar, type)) {
            sb.append(aaVar.aBA());
        } else {
            sb.append(e(aaVar.aBA()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    private static boolean b(aa aaVar, Proxy.Type type) {
        return !aaVar.aBN() && type == Proxy.Type.HTTP;
    }

    public static String e(t tVar) {
        String strACG = tVar.aCG();
        String strACI = tVar.aCI();
        if (strACI == null) {
            return strACG;
        }
        return strACG + '?' + strACI;
    }
}
