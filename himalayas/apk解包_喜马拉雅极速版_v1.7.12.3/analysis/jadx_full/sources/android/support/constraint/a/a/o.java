package android.support.constraint.a.a;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class o {
    HashSet<o> jU = new HashSet<>(2);
    int state = 0;

    public void aT() {
    }

    public void a(o oVar) {
        this.jU.add(oVar);
    }

    public void reset() {
        this.state = 0;
        this.jU.clear();
    }

    public void invalidate() {
        this.state = 0;
        Iterator<o> it = this.jU.iterator();
        while (it.hasNext()) {
            it.next().invalidate();
        }
    }

    public void bR() {
        this.state = 1;
        Iterator<o> it = this.jU.iterator();
        while (it.hasNext()) {
            it.next().aT();
        }
    }

    public boolean bS() {
        return this.state == 1;
    }
}
