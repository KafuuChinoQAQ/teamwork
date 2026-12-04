package android.support.v4.app;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class l {
    private final List<Fragment> DY;
    private final List<l> DZ;
    private final List<android.arch.lifecycle.o> Ea;

    l(List<Fragment> list, List<l> list2, List<android.arch.lifecycle.o> list3) {
        this.DY = list;
        this.DZ = list2;
        this.Ea = list3;
    }

    List<Fragment> getFragments() {
        return this.DY;
    }

    List<l> gb() {
        return this.DZ;
    }

    List<android.arch.lifecycle.o> gd() {
        return this.Ea;
    }
}
