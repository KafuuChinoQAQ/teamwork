package okhttp3.internal.b;

import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import okhttp3.ae;
import okhttp3.p;
import okhttp3.t;

/* JADX INFO: loaded from: classes2.dex */
public final class f {
    private final d dKh;
    private final p dLY;
    private final okhttp3.a dMt;
    private int dOf;
    private final okhttp3.e dcx;
    private List<Proxy> dOe = Collections.emptyList();
    private List<InetSocketAddress> dOg = Collections.emptyList();
    private final List<ae> dOh = new ArrayList();

    public f(okhttp3.a aVar, d dVar, okhttp3.e eVar, p pVar) {
        this.dMt = aVar;
        this.dKh = dVar;
        this.dcx = eVar;
        this.dLY = pVar;
        a(aVar.aBA(), aVar.aBH());
    }

    public boolean hasNext() {
        return aEl() || !this.dOh.isEmpty();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a aEk() throws IOException {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (aEl()) {
            Proxy proxyAEm = aEm();
            int size = this.dOg.size();
            for (int i = 0; i < size; i++) {
                ae aeVar = new ae(this.dMt, proxyAEm, this.dOg.get(i));
                if (this.dKh.c(aeVar)) {
                    this.dOh.add(aeVar);
                } else {
                    arrayList.add(aeVar);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(this.dOh);
            this.dOh.clear();
        }
        return new a(arrayList);
    }

    public void a(ae aeVar, IOException iOException) {
        if (aeVar.aBH().type() != Proxy.Type.DIRECT && this.dMt.aBG() != null) {
            this.dMt.aBG().connectFailed(this.dMt.aBA().aCA(), aeVar.aBH().address(), iOException);
        }
        this.dKh.a(aeVar);
    }

    private void a(t tVar, Proxy proxy) {
        List<Proxy> listQ;
        if (proxy != null) {
            this.dOe = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = this.dMt.aBG().select(tVar.aCA());
            if (listSelect != null && !listSelect.isEmpty()) {
                listQ = okhttp3.internal.e.aZ(listSelect);
            } else {
                listQ = okhttp3.internal.e.q(Proxy.NO_PROXY);
            }
            this.dOe = listQ;
        }
        this.dOf = 0;
    }

    private boolean aEl() {
        return this.dOf < this.dOe.size();
    }

    private Proxy aEm() throws IOException {
        if (!aEl()) {
            throw new SocketException("No route to " + this.dMt.aBA().aCE() + "; exhausted proxy configurations: " + this.dOe);
        }
        List<Proxy> list = this.dOe;
        int i = this.dOf;
        this.dOf = i + 1;
        Proxy proxy = list.get(i);
        b(proxy);
        return proxy;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void b(Proxy proxy) throws IOException {
        String strACE;
        int iACF;
        this.dOg = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strACE = this.dMt.aBA().aCE();
            iACF = this.dMt.aBA().aCF();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            strACE = a(inetSocketAddress);
            iACF = inetSocketAddress.getPort();
        }
        if (iACF < 1 || iACF > 65535) {
            throw new SocketException("No route to " + strACE + Constants.COLON_SEPARATOR + iACF + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            this.dOg.add(InetSocketAddress.createUnresolved(strACE, iACF));
            return;
        }
        this.dLY.a(this.dcx, strACE);
        List<InetAddress> listLb = this.dMt.aBB().lb(strACE);
        if (listLb.isEmpty()) {
            throw new UnknownHostException(this.dMt.aBB() + " returned no addresses for " + strACE);
        }
        this.dLY.a(this.dcx, strACE, listLb);
        int size = listLb.size();
        for (int i = 0; i < size; i++) {
            this.dOg.add(new InetSocketAddress(listLb.get(i), iACF));
        }
    }

    static String a(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return address.getHostAddress();
    }

    public static final class a {
        private final List<ae> dOi;
        private int dOj = 0;

        a(List<ae> list) {
            this.dOi = list;
        }

        public boolean hasNext() {
            return this.dOj < this.dOi.size();
        }

        public ae aEn() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            List<ae> list = this.dOi;
            int i = this.dOj;
            this.dOj = i + 1;
            return list.get(i);
        }

        public List<ae> aEo() {
            return new ArrayList(this.dOi);
        }
    }
}
