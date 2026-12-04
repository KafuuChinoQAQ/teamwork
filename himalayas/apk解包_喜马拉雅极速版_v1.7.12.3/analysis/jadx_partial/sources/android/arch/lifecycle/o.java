package android.arch.lifecycle;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class o {
    private final HashMap<String, m> ck = new HashMap<>();

    final void a(String str, m mVar) {
        m mVar2 = this.ck.get(str);
        if (mVar2 != null) {
            mVar2.as();
        }
        this.ck.put(str, mVar);
    }

    final m P(String str) {
        return this.ck.get(str);
    }

    public final void clear() {
        Iterator<m> it = this.ck.values().iterator();
        while (it.hasNext()) {
            it.next().as();
        }
        this.ck.clear();
    }
}
