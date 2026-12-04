package okhttp3.internal.b;

import java.util.LinkedHashSet;
import java.util.Set;
import okhttp3.ae;

/* JADX INFO: loaded from: classes2.dex */
public final class d {
    private final Set<ae> dOb = new LinkedHashSet();

    public synchronized void a(ae aeVar) {
        this.dOb.add(aeVar);
    }

    public synchronized void b(ae aeVar) {
        this.dOb.remove(aeVar);
    }

    public synchronized boolean c(ae aeVar) {
        return this.dOb.contains(aeVar);
    }
}
