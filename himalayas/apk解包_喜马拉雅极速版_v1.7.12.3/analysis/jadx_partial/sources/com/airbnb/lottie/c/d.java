package com.airbnb.lottie.c;

import com.airbnb.lottie.c.b.n;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private final double axl;
    private final String axt;
    private final List<n> axu;
    private final char axv;
    private final double axw;
    private final String axx;

    public static int a(char c, String str, String str2) {
        return ((((0 + c) * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public d(List<n> list, char c, double d, double d2, String str, String str2) {
        this.axu = list;
        this.axv = c;
        this.axl = d;
        this.axw = d2;
        this.axt = str;
        this.axx = str2;
    }

    public List<n> sr() {
        return this.axu;
    }

    public double ss() {
        return this.axw;
    }

    public int hashCode() {
        return a(this.axv, this.axx, this.axt);
    }
}
