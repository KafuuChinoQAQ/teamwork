package com.cmcm.cmgame.home.a;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.cmcm.cmgame.gamedata.b.i;
import com.cmcm.cmgame.utils.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends RecyclerView.v {
    protected i aOl;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2597b;

    public abstract int a();

    public abstract int b();

    public abstract String c();

    public abstract int d();

    public abstract int e();

    public abstract int f();

    public abstract int g();

    public abstract String h();

    public abstract boolean i();

    public a(View view) {
        super(view);
        this.f2597b = true;
        com.cmcm.cmgame.home.a.ym().a(new com.cmcm.cmgame.home.a.b() { // from class: com.cmcm.cmgame.home.a.a.1
            @Override // com.cmcm.cmgame.home.a.b
            public void a() {
                a.this.j();
            }
        });
    }

    public void j() {
        if (this.aOl != null && this.f2597b && j.a(this.itemView)) {
            new com.cmcm.cmgame.report.i().a(this.aOl.getName(), a(), b(), com.cmcm.cmgame.report.i.a(this.aOl.getTypeTagList()), c(), d(), e(), f(), g());
            if (i()) {
                com.cmcm.cmgame.report.a.yt().a(this.aOl.getGameId(), this.aOl.getTypeTagList(), "hp_list", c(), h(), a(), b());
            }
            this.f2597b = false;
        }
    }
}
