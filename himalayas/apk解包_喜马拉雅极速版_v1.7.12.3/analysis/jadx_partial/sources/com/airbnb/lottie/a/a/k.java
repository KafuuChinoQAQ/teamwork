package com.airbnb.lottie.a.a;

import android.annotation.TargetApi;
import android.graphics.Path;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(19)
public class k implements i, l {
    private final com.airbnb.lottie.c.b.h awe;
    private final String name;
    private final Path awc = new Path();
    private final Path awd = new Path();
    private final Path avy = new Path();
    private final List<l> avN = new ArrayList();

    public k(com.airbnb.lottie.c.b.h hVar) {
        if (Build.VERSION.SDK_INT < 19) {
            throw new IllegalStateException("Merge paths are not supported pre-KitKat.");
        }
        this.name = hVar.getName();
        this.awe = hVar;
    }

    @Override // com.airbnb.lottie.a.a.i
    public void a(ListIterator<b> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            b bVarPrevious = listIterator.previous();
            if (bVarPrevious instanceof l) {
                this.avN.add((l) bVarPrevious);
                listIterator.remove();
            }
        }
    }

    @Override // com.airbnb.lottie.a.a.b
    public void c(List<b> list, List<b> list2) {
        for (int i = 0; i < this.avN.size(); i++) {
            this.avN.get(i).c(list, list2);
        }
    }

    @Override // com.airbnb.lottie.a.a.l
    public Path getPath() {
        this.avy.reset();
        switch (this.awe.sV()) {
            case Merge:
                rT();
                break;
            case Add:
                a(Path.Op.UNION);
                break;
            case Subtract:
                a(Path.Op.REVERSE_DIFFERENCE);
                break;
            case Intersect:
                a(Path.Op.INTERSECT);
                break;
            case ExcludeIntersections:
                a(Path.Op.XOR);
                break;
        }
        return this.avy;
    }

    @Override // com.airbnb.lottie.a.a.b
    public String getName() {
        return this.name;
    }

    private void rT() {
        for (int i = 0; i < this.avN.size(); i++) {
            this.avy.addPath(this.avN.get(i).getPath());
        }
    }

    @TargetApi(19)
    private void a(Path.Op op) {
        this.awd.reset();
        this.awc.reset();
        for (int size = this.avN.size() - 1; size >= 1; size--) {
            l lVar = this.avN.get(size);
            if (lVar instanceof c) {
                c cVar = (c) lVar;
                List<l> listRO = cVar.rO();
                for (int size2 = listRO.size() - 1; size2 >= 0; size2--) {
                    Path path = listRO.get(size2).getPath();
                    path.transform(cVar.rP());
                    this.awd.addPath(path);
                }
            } else {
                this.awd.addPath(lVar.getPath());
            }
        }
        l lVar2 = this.avN.get(0);
        if (lVar2 instanceof c) {
            c cVar2 = (c) lVar2;
            List<l> listRO2 = cVar2.rO();
            for (int i = 0; i < listRO2.size(); i++) {
                Path path2 = listRO2.get(i).getPath();
                path2.transform(cVar2.rP());
                this.awc.addPath(path2);
            }
        } else {
            this.awc.set(lVar2.getPath());
        }
        this.avy.op(this.awc, this.awd, op);
    }
}
