package okhttp3.internal.h;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.y;

/* JADX INFO: loaded from: classes.dex */
class d extends f {
    private final Method dRE;
    private final Method dRF;
    private final Class<?> dRG;
    private final Class<?> dRH;
    private final Method dRz;

    d(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.dRE = method;
        this.dRz = method2;
        this.dRF = method3;
        this.dRG = cls;
        this.dRH = cls2;
    }

    @Override // okhttp3.internal.h.f
    public void a(SSLSocket sSLSocket, String str, List<y> list) {
        try {
            this.dRE.invoke(null, sSLSocket, Proxy.newProxyInstance(f.class.getClassLoader(), new Class[]{this.dRG, this.dRH}, new a(be(list))));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw okhttp3.internal.e.c("unable to set alpn", e);
        }
    }

    @Override // okhttp3.internal.h.f
    public void g(SSLSocket sSLSocket) {
        try {
            this.dRF.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw okhttp3.internal.e.c("unable to remove alpn", e);
        }
    }

    @Override // okhttp3.internal.h.f
    @Nullable
    public String f(SSLSocket sSLSocket) {
        try {
            a aVar = (a) Proxy.getInvocationHandler(this.dRz.invoke(null, sSLSocket));
            if (!aVar.dRI && aVar.dRJ == null) {
                f.aFx().b(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            }
            if (aVar.dRI) {
                return null;
            }
            return aVar.dRJ;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw okhttp3.internal.e.c("unable to get selected protocol", e);
        }
    }

    public static f aFs() {
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN");
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
            return new d(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class a implements InvocationHandler {
        private final List<String> dGK;
        boolean dRI;
        String dRJ;

        a(List<String> list) {
            this.dGK = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = okhttp3.internal.e.dME;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return true;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.dRI = true;
                return null;
            }
            if (name.equals("protocols") && objArr.length == 0) {
                return this.dGK;
            }
            if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1 && (objArr[0] instanceof List)) {
                List list = (List) objArr[0];
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (this.dGK.contains(list.get(i))) {
                        String str = (String) list.get(i);
                        this.dRJ = str;
                        return str;
                    }
                }
                String str2 = this.dGK.get(0);
                this.dRJ = str2;
                return str2;
            }
            if ((name.equals("protocolSelected") || name.equals("selected")) && objArr.length == 1) {
                this.dRJ = (String) objArr[0];
                return null;
            }
            return method.invoke(this, objArr);
        }
    }
}
