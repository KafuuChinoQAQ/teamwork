package com.google.gson;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h extends k implements Iterable<k> {
    private final List<k> aQB = new ArrayList();

    public void a(Number number) {
        this.aQB.add(number == null ? m.aQC : new q(number));
    }

    public void a(k kVar) {
        if (kVar == null) {
            kVar = m.aQC;
        }
        this.aQB.add(kVar);
    }

    public int size() {
        return this.aQB.size();
    }

    @Override // java.lang.Iterable
    public Iterator<k> iterator() {
        return this.aQB.iterator();
    }

    public k fU(int i) {
        return this.aQB.get(i);
    }

    @Override // com.google.gson.k
    public Number yV() {
        if (this.aQB.size() == 1) {
            return this.aQB.get(0).yV();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.k
    public String yW() {
        if (this.aQB.size() == 1) {
            return this.aQB.get(0).yW();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.k
    public double getAsDouble() {
        if (this.aQB.size() == 1) {
            return this.aQB.get(0).getAsDouble();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.k
    public BigDecimal yX() {
        if (this.aQB.size() == 1) {
            return this.aQB.get(0).yX();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.k
    public long getAsLong() {
        if (this.aQB.size() == 1) {
            return this.aQB.get(0).getAsLong();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.k
    public int getAsInt() {
        if (this.aQB.size() == 1) {
            return this.aQB.get(0).getAsInt();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.k
    public boolean getAsBoolean() {
        if (this.aQB.size() == 1) {
            return this.aQB.get(0).getAsBoolean();
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof h) && ((h) obj).aQB.equals(this.aQB));
    }

    public int hashCode() {
        return this.aQB.hashCode();
    }
}
