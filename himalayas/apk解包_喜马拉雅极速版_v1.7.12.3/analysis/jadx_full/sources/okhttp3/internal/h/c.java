package okhttp3.internal.h;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import okhttp3.y;

/* JADX INFO: loaded from: classes.dex */
final class c extends f {
    final Method dRC;
    final Method dRD;

    c(Method method, Method method2) {
        this.dRC = method;
        this.dRD = method2;
    }

    @Override // okhttp3.internal.h.f
    public void a(SSLSocket sSLSocket, String str, List<y> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            List<String> listBe = be(list);
            this.dRC.invoke(sSLParameters, listBe.toArray(new String[listBe.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw okhttp3.internal.e.c("unable to set ssl parameters", e);
        }
    }

    @Override // okhttp3.internal.h.f
    @Nullable
    public String f(SSLSocket sSLSocket) {
        try {
            String str = (String) this.dRD.invoke(sSLSocket, new Object[0]);
            if (str == null || str.equals("")) {
                return null;
            }
            return str;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw okhttp3.internal.e.c("unable to get selected protocols", e);
        }
    }

    public static c aFw() {
        try {
            return new c(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}
