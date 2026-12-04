package com.airbnb.lottie.c.c;

import com.airbnb.lottie.c.a.j;
import com.airbnb.lottie.c.a.k;
import com.airbnb.lottie.c.a.l;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private final com.airbnb.lottie.e atL;
    private final float atZ;
    private final List<com.airbnb.lottie.c.b.g> awG;
    private final List<com.airbnb.lottie.c.b.b> axu;
    private final l ayH;
    private final String azB;
    private final long azC;
    private final a azD;
    private final long azE;
    private final String azF;
    private final int azG;
    private final int azH;
    private final int azI;
    private final float azJ;
    private final int azK;
    private final int azL;
    private final j azM;
    private final k azN;
    private final com.airbnb.lottie.c.a.b azO;
    private final List<com.airbnb.lottie.g.a<Float>> azP;
    private final b azQ;

    public enum a {
        PreComp,
        Solid,
        Image,
        Null,
        Shape,
        Text,
        Unknown
    }

    public enum b {
        None,
        Add,
        Invert,
        Unknown
    }

    public d(List<com.airbnb.lottie.c.b.b> list, com.airbnb.lottie.e eVar, String str, long j, a aVar, long j2, String str2, List<com.airbnb.lottie.c.b.g> list2, l lVar, int i, int i2, int i3, float f, float f2, int i4, int i5, j jVar, k kVar, List<com.airbnb.lottie.g.a<Float>> list3, b bVar, com.airbnb.lottie.c.a.b bVar2) {
        this.axu = list;
        this.atL = eVar;
        this.azB = str;
        this.azC = j;
        this.azD = aVar;
        this.azE = j2;
        this.azF = str2;
        this.awG = list2;
        this.ayH = lVar;
        this.azG = i;
        this.azH = i2;
        this.azI = i3;
        this.azJ = f;
        this.atZ = f2;
        this.azK = i4;
        this.azL = i5;
        this.azM = jVar;
        this.azN = kVar;
        this.azP = list3;
        this.azQ = bVar;
        this.azO = bVar2;
    }

    com.airbnb.lottie.e getComposition() {
        return this.atL;
    }

    float tt() {
        return this.azJ;
    }

    float tu() {
        return this.atZ / this.atL.ry();
    }

    List<com.airbnb.lottie.g.a<Float>> tv() {
        return this.azP;
    }

    public long getId() {
        return this.azC;
    }

    String getName() {
        return this.azB;
    }

    String tw() {
        return this.azF;
    }

    int tx() {
        return this.azK;
    }

    int ty() {
        return this.azL;
    }

    List<com.airbnb.lottie.c.b.g> sg() {
        return this.awG;
    }

    public a tz() {
        return this.azD;
    }

    b tA() {
        return this.azQ;
    }

    long tB() {
        return this.azE;
    }

    List<com.airbnb.lottie.c.b.b> sr() {
        return this.axu;
    }

    l tf() {
        return this.ayH;
    }

    int getSolidColor() {
        return this.azI;
    }

    int tC() {
        return this.azH;
    }

    int tD() {
        return this.azG;
    }

    j tE() {
        return this.azM;
    }

    k tF() {
        return this.azN;
    }

    com.airbnb.lottie.c.a.b tG() {
        return this.azO;
    }

    public String toString() {
        return toString("");
    }

    public String toString(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(getName());
        sb.append("\n");
        d dVarT = this.atL.t(tB());
        if (dVarT != null) {
            sb.append("\t\tParents: ");
            sb.append(dVarT.getName());
            d dVarT2 = this.atL.t(dVarT.tB());
            while (dVarT2 != null) {
                sb.append("->");
                sb.append(dVarT2.getName());
                dVarT2 = this.atL.t(dVarT2.tB());
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!sg().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(sg().size());
            sb.append("\n");
        }
        if (tD() != 0 && tC() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(tD()), Integer.valueOf(tC()), Integer.valueOf(getSolidColor())));
        }
        if (!this.axu.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (com.airbnb.lottie.c.b.b bVar : this.axu) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(bVar);
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
