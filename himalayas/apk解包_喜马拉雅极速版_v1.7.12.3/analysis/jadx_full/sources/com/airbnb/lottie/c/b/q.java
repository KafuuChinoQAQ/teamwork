package com.airbnb.lottie.c.b;

import com.airbnb.lottie.a.a.r;

/* JADX INFO: loaded from: classes.dex */
public class q implements b {
    private final a awv;
    private final com.airbnb.lottie.c.a.b ayG;
    private final com.airbnb.lottie.c.a.b ayW;
    private final com.airbnb.lottie.c.a.b ayX;
    private final String name;

    public enum a {
        Simultaneously,
        Individually;

        public static a fc(int i) {
            switch (i) {
                case 1:
                    return Simultaneously;
                case 2:
                    return Individually;
                default:
                    throw new IllegalArgumentException("Unknown trim path type " + i);
            }
        }
    }

    public q(String str, a aVar, com.airbnb.lottie.c.a.b bVar, com.airbnb.lottie.c.a.b bVar2, com.airbnb.lottie.c.a.b bVar3) {
        this.name = str;
        this.awv = aVar;
        this.ayW = bVar;
        this.ayX = bVar2;
        this.ayG = bVar3;
    }

    public String getName() {
        return this.name;
    }

    public a rW() {
        return this.awv;
    }

    public com.airbnb.lottie.c.a.b tm() {
        return this.ayX;
    }

    public com.airbnb.lottie.c.a.b tn() {
        return this.ayW;
    }

    public com.airbnb.lottie.c.a.b te() {
        return this.ayG;
    }

    @Override // com.airbnb.lottie.c.b.b
    public com.airbnb.lottie.a.a.b a(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar) {
        return new r(aVar, this);
    }

    public String toString() {
        return "Trim Path: {start: " + this.ayW + ", end: " + this.ayX + ", offset: " + this.ayG + "}";
    }
}
