package com.e.a.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public class b<T> {
    public T[] dGf;

    public void p(T[] tArr) {
        this.dGf = tArr;
    }

    public T oo(int i) {
        return this.dGf[i];
    }

    public int aBt() {
        return this.dGf.length;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\"events\":");
        sb.append("[");
        T[] tArr = this.dGf;
        if (tArr != null) {
            for (T t : tArr) {
                sb.append(t);
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
