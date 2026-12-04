package com.google.gson;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class n extends k {
    private final com.google.gson.b.h<String, k> aQD = new com.google.gson.b.h<>();

    public void a(String str, k kVar) {
        if (kVar == null) {
            kVar = m.aQC;
        }
        this.aQD.put(str, kVar);
    }

    public void r(String str, String str2) {
        a(str, aK(str2));
    }

    public void a(String str, Number number) {
        a(str, aK(number));
    }

    public void a(String str, Boolean bool) {
        a(str, aK(bool));
    }

    private k aK(Object obj) {
        return obj == null ? m.aQC : new q(obj);
    }

    public Set<Map.Entry<String, k>> entrySet() {
        return this.aQD.entrySet();
    }

    public boolean has(String str) {
        return this.aQD.containsKey(str);
    }

    public k bU(String str) {
        return this.aQD.get(str);
    }

    public h bV(String str) {
        return (h) this.aQD.get(str);
    }

    public n bW(String str) {
        return (n) this.aQD.get(str);
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof n) && ((n) obj).aQD.equals(this.aQD));
    }

    public int hashCode() {
        return this.aQD.hashCode();
    }
}
