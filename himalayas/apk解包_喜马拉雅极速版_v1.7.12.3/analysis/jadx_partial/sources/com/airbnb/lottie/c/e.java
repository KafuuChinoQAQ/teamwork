package com.airbnb.lottie.c;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private final List<String> axy;
    private f axz;

    public e(String... strArr) {
        this.axy = Arrays.asList(strArr);
    }

    private e(e eVar) {
        this.axy = new ArrayList(eVar.axy);
        this.axz = eVar.axz;
    }

    public e aB(String str) {
        e eVar = new e(this);
        eVar.axy.add(str);
        return eVar;
    }

    public e a(f fVar) {
        e eVar = new e(this);
        eVar.axz = fVar;
        return eVar;
    }

    public f st() {
        return this.axz;
    }

    public boolean e(String str, int i) {
        if (aC(str)) {
            return true;
        }
        if (i >= this.axy.size()) {
            return false;
        }
        return this.axy.get(i).equals(str) || this.axy.get(i).equals("**") || this.axy.get(i).equals("*");
    }

    public int f(String str, int i) {
        if (aC(str)) {
            return 0;
        }
        if (this.axy.get(i).equals("**")) {
            return (i != this.axy.size() - 1 && this.axy.get(i + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public boolean g(String str, int i) {
        if (i >= this.axy.size()) {
            return false;
        }
        boolean z = i == this.axy.size() - 1;
        String str2 = this.axy.get(i);
        if (!str2.equals("**")) {
            return (z || (i == this.axy.size() + (-2) && su())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z && this.axy.get(i + 1).equals(str)) {
            return i == this.axy.size() + (-2) || (i == this.axy.size() + (-3) && su());
        }
        if (z) {
            return true;
        }
        int i2 = i + 1;
        if (i2 < this.axy.size() - 1) {
            return false;
        }
        return this.axy.get(i2).equals(str);
    }

    public boolean h(String str, int i) {
        return str.equals("__container") || i < this.axy.size() - 1 || this.axy.get(i).equals("**");
    }

    private boolean aC(String str) {
        return str.equals("__container");
    }

    private boolean su() {
        List<String> list = this.axy;
        return list.get(list.size() - 1).equals("**");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPath{keys=");
        sb.append(this.axy);
        sb.append(",resolved=");
        sb.append(this.axz != null);
        sb.append('}');
        return sb.toString();
    }
}
