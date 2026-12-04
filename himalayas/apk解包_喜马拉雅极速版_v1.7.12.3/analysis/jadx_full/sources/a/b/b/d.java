package a.b.b;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class d<R> implements b<R>, Serializable {
    private final int dGA;

    public d(int i) {
        this.dGA = i;
    }

    public String toString() {
        String strA = f.a(this);
        c.h(strA, "Reflection.renderLambdaToString(this)");
        return strA;
    }
}
