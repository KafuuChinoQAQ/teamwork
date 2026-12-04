package com.ximalaya.ting.android.opensdk.player.simplePlayer;

import com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class a implements com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.InterfaceC0279a, com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.b, com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.c, com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.d, com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.e, com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.f {
    private List<b> cPN = new CopyOnWriteArrayList();
    private com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a cPO;

    public a(com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a aVar) {
        this.cPO = aVar;
    }

    public void a(b bVar) {
        if (bVar == null || this.cPN.contains(bVar)) {
            return;
        }
        this.cPN.add(bVar);
    }

    public void b(b bVar) {
        if (bVar != null) {
            this.cPN.remove(bVar);
        }
    }

    public void lr(String str) {
        if (aot()) {
            Iterator<b> it = this.cPN.iterator();
            while (it.hasNext()) {
                it.next().lw(str);
            }
        }
    }

    public void ls(String str) {
        if (aot()) {
            Iterator<b> it = this.cPN.iterator();
            while (it.hasNext()) {
                it.next().Kn();
            }
        }
    }

    public void lt(String str) {
        if (aot()) {
            Iterator<b> it = this.cPN.iterator();
            while (it.hasNext()) {
                it.next().ly(str);
            }
        }
    }

    public void lu(String str) {
        if (aot()) {
            Iterator<b> it = this.cPN.iterator();
            while (it.hasNext()) {
                it.next().lz(str);
            }
        }
    }

    public void lv(String str) {
        if (aot()) {
            Iterator<b> it = this.cPN.iterator();
            while (it.hasNext()) {
                it.next().lA(str);
            }
        }
    }

    public void ct(int i, int i2) {
        if (aot()) {
            Iterator<b> it = this.cPN.iterator();
            while (it.hasNext()) {
                it.next().bK(i, i2);
            }
        }
    }

    public void H(int i, String str) {
        if (aot()) {
            Iterator<b> it = this.cPN.iterator();
            while (it.hasNext()) {
                it.next().I(i, str);
            }
        }
    }

    private boolean a(com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar) {
        com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a aVar2 = this.cPO;
        return (aVar2 == null || aVar == null || aVar != aVar2.aoV()) ? false : true;
    }

    private boolean aot() {
        List<b> list = this.cPN;
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.InterfaceC0279a
    public void a(com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar, int i) {
        if (a(aVar)) {
            Iterator<b> it = this.cPN.iterator();
            while (it.hasNext()) {
                it.next().jp(i);
            }
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.b
    public void b(com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar) {
        if (a(aVar)) {
            Iterator<b> it = this.cPN.iterator();
            while (it.hasNext()) {
                it.next().lB(aVar.PW());
            }
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.c
    public boolean a(com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar, int i, int i2) {
        if (!a(aVar)) {
            return true;
        }
        Iterator<b> it = this.cPN.iterator();
        while (it.hasNext()) {
            it.next().I(i, String.valueOf(i2));
        }
        return true;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.d
    public boolean b(com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar, int i, int i2) {
        return this.cPO.b(aVar, i, i2);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.e
    public void c(com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar) {
        if (a(aVar)) {
            Iterator<b> it = this.cPN.iterator();
            while (it.hasNext()) {
                it.next().lx(aVar.PW());
            }
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.f
    public void d(com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar) {
        if (a(aVar)) {
            Iterator<b> it = this.cPN.iterator();
            while (it.hasNext()) {
                it.next().aoS();
            }
        }
    }
}
