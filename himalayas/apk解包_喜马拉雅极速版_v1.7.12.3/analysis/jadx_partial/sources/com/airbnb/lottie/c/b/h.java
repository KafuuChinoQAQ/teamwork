package com.airbnb.lottie.c.b;

/* JADX INFO: loaded from: classes.dex */
public class h implements b {
    private final a ayp;
    private final String name;

    public enum a {
        Merge,
        Add,
        Subtract,
        Intersect,
        ExcludeIntersections;

        public static a fa(int i) {
            switch (i) {
                case 1:
                    return Merge;
                case 2:
                    return Add;
                case 3:
                    return Subtract;
                case 4:
                    return Intersect;
                case 5:
                    return ExcludeIntersections;
                default:
                    return Merge;
            }
        }
    }

    public h(String str, a aVar) {
        this.name = str;
        this.ayp = aVar;
    }

    public String getName() {
        return this.name;
    }

    public a sV() {
        return this.ayp;
    }

    @Override // com.airbnb.lottie.c.b.b
    public com.airbnb.lottie.a.a.b a(com.airbnb.lottie.g gVar, com.airbnb.lottie.c.c.a aVar) {
        if (!gVar.rB()) {
            com.airbnb.lottie.d.ar("Animation contains merge paths but they are disabled.");
            return null;
        }
        return new com.airbnb.lottie.a.a.k(this);
    }

    public String toString() {
        return "MergePaths{mode=" + this.ayp + '}';
    }
}
