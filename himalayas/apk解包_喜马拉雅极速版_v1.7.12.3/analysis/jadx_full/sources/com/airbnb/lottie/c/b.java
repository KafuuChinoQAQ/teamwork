package com.airbnb.lottie.c;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public final String axk;
    public final double axl;
    final int axm;
    public final int axn;
    final double axo;
    public final double axp;
    public final double axq;
    public final boolean axr;
    public final int color;
    public final int strokeColor;
    public final String text;

    public b(String str, String str2, double d, int i, int i2, double d2, double d3, int i3, int i4, double d4, boolean z) {
        this.text = str;
        this.axk = str2;
        this.axl = d;
        this.axm = i;
        this.axn = i2;
        this.axo = d2;
        this.axp = d3;
        this.color = i3;
        this.strokeColor = i4;
        this.axq = d4;
        this.axr = z;
    }

    public int hashCode() {
        double dHashCode = ((this.text.hashCode() * 31) + this.axk.hashCode()) * 31;
        double d = this.axl;
        Double.isNaN(dHashCode);
        int i = (((((int) (dHashCode + d)) * 31) + this.axm) * 31) + this.axn;
        long jDoubleToLongBits = Double.doubleToLongBits(this.axo);
        return (((i * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + this.color;
    }
}
