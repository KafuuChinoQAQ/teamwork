package com.cmcm.cmgame.gamedata;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.cmcm.cmgame.s;
import com.cmcm.cmgame.utils.ae;
import com.cmcm.cmgame.utils.ai;
import com.cmcm.cmgame.utils.u;
import com.vivo.push.util.VivoPushException;
import com.ximalaya.ting.android.loginservice.ILoginResultCode;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class h extends RecyclerView.a<RecyclerView.v> {
    public static final a aOk;
    private static final /* synthetic */ org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final /* synthetic */ org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private p aOj;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2588b = -1;
    private float c = -1.0f;
    private List<com.cmcm.cmgame.gamedata.b.h> e = new ArrayList();

    static {
        ajc$preClinit();
        aOk = new a(null);
    }

    private static /* synthetic */ void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("GameClassifyAdapter.kt", h.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 79);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 82);
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(a.b.b.a aVar) {
            this();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.a
    public void onBindViewHolder(RecyclerView.v vVar, int i) {
        a.b.b.c.i(vVar, "holder");
        com.cmcm.cmgame.gamedata.b.h hVar = this.e.get(i);
        switch (hVar.getType()) {
            case 1:
                if (!(vVar instanceof c)) {
                    vVar = null;
                }
                c cVar = (c) vVar;
                if (cVar != null) {
                    cVar.a(this.e.get(i), this.c, this.f2588b);
                }
                break;
            case 2:
                if (!(vVar instanceof b)) {
                    vVar = null;
                }
                b bVar = (b) vVar;
                if (bVar != null) {
                    bVar.a(this.e.get(i));
                    a(bVar, hVar);
                }
                break;
        }
    }

    private final void a(b bVar, com.cmcm.cmgame.gamedata.b.h hVar) {
        String title = "";
        int i = 0;
        for (com.cmcm.cmgame.gamedata.b.h hVar2 : this.e) {
            if (hVar2.getType() == 1) {
                title = hVar2.getTitle();
            } else if (a.b.b.c.m(hVar2, hVar)) {
                break;
            } else {
                i++;
            }
        }
        bVar.a(i);
        bVar.a(title);
    }

    @Override // android.support.v7.widget.RecyclerView.a
    public RecyclerView.v onCreateViewHolder(ViewGroup viewGroup, int i) {
        a.b.b.c.i(viewGroup, "parent");
        if (i == 2) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            int i2 = com.cmcm.cmgame.l.e.cmgame_sdk_item_game_classify_grid;
            View view = (View) com.ximalaya.a.c.Hm().a(new i(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            a.b.b.c.h(view, "view");
            return new b(view);
        }
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(viewGroup.getContext());
        int i3 = com.cmcm.cmgame.l.e.cmgame_sdk_item_title_game_grid;
        View view2 = (View) com.ximalaya.a.c.Hm().a(new j(new Object[]{this, layoutInflaterFrom2, org.a.b.a.b.pc(i3), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_1, (Object) this, (Object) layoutInflaterFrom2, new Object[]{org.a.b.a.b.pc(i3), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        a.b.b.c.h(view2, "view");
        return new c(view2);
    }

    @Override // android.support.v7.widget.RecyclerView.a
    public int getItemCount() {
        return this.e.size();
    }

    @Override // android.support.v7.widget.RecyclerView.a
    public int getItemViewType(int i) {
        return this.e.get(i).getType();
    }

    @Override // android.support.v7.widget.RecyclerView.a
    public void onBindViewHolder(RecyclerView.v vVar, int i, List<Object> list) {
        a.b.b.c.i(vVar, "holder");
        a.b.b.c.i(list, "payloads");
        if (!list.isEmpty()) {
            com.cmcm.cmgame.gamedata.b.h hVar = this.e.get(i);
            if (hVar.getType() != 2) {
                return;
            }
            if (!(vVar instanceof b)) {
                vVar = null;
            }
            b bVar = (b) vVar;
            Object obj = list.get(0);
            if (obj == null) {
                throw new a.c("null cannot be cast to non-null type android.os.Bundle");
            }
            Bundle bundle = (Bundle) obj;
            Set<String> setKeySet = bundle.keySet();
            a.b.b.c.h(setKeySet, "payload.keySet()");
            for (String str : setKeySet) {
                if (str != null && str.hashCode() == 931070806 && str.equals("key_show_last_play_game")) {
                    Object obj2 = bundle.get("key_show_last_play_game");
                    if (obj2 == null) {
                        throw new a.c("null cannot be cast to non-null type kotlin.Int");
                    }
                    hVar.setLastPlayed(((Integer) obj2).intValue() == 1);
                    if (bVar != null) {
                        bVar.b(hVar);
                    }
                }
            }
            return;
        }
        super.onBindViewHolder(vVar, i, list);
    }

    public final void a(p pVar) {
        p pVar2;
        p pVarYl;
        a.b.b.c.i(pVar, "data");
        this.aOj = pVar;
        this.e = pVar.b();
        try {
            if (pVar.a()) {
                List<com.cmcm.cmgame.c.c> listB = s.aNW.b();
                if ((!listB.isEmpty()) && (pVar2 = this.aOj) != null && (pVarYl = pVar2.yl()) != null) {
                    List<com.cmcm.cmgame.gamedata.b.h> listA = pVarYl.a(listB);
                    List<com.cmcm.cmgame.gamedata.b.h> list = listA;
                    if (!(list == null || list.isEmpty())) {
                        android.support.v7.g.c.a(new n(this.e, listA), true);
                        this.e = listA;
                        this.aOj = pVarYl;
                    }
                }
            }
            notifyDataSetChanged();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static final class c extends RecyclerView.v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f2590a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(View view) {
            super(view);
            a.b.b.c.i(view, "itemView");
            View viewFindViewById = view.findViewById(com.cmcm.cmgame.l.d.tvTitle);
            if (viewFindViewById == null) {
                throw new a.c("null cannot be cast to non-null type android.widget.TextView");
            }
            this.f2590a = (TextView) viewFindViewById;
        }

        public final void a(com.cmcm.cmgame.gamedata.b.h hVar, float f, int i) {
            TextPaint paint;
            a.b.b.c.i(hVar, "gameClassifyNode");
            if (f != -1.0f && (paint = this.f2590a.getPaint()) != null) {
                paint.setTextSize(f);
            }
            if (i != -1) {
                this.f2590a.setTextColor(i);
            }
            this.f2590a.setText(hVar.getTitle());
        }
    }

    public static final class b extends com.cmcm.cmgame.home.a.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ImageView f2589b;
        private final TextView c;
        private final TextView d;
        private final ImageView e;
        private String f;
        private int g;
        private int h;
        private boolean i;

        @Override // com.cmcm.cmgame.home.a.a
        public int d() {
            return 0;
        }

        @Override // com.cmcm.cmgame.home.a.a
        public int f() {
            return 3;
        }

        @Override // com.cmcm.cmgame.home.a.a
        public int g() {
            return 1;
        }

        @Override // com.cmcm.cmgame.home.a.a
        public String h() {
            return "v2";
        }

        @Override // com.cmcm.cmgame.home.a.a
        public boolean i() {
            return true;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            a.b.b.c.i(view, "itemView");
            View viewFindViewById = view.findViewById(com.cmcm.cmgame.l.d.gameIconIv);
            if (viewFindViewById == null) {
                throw new a.c("null cannot be cast to non-null type android.widget.ImageView");
            }
            this.f2589b = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(com.cmcm.cmgame.l.d.gameNameTv);
            if (viewFindViewById2 == null) {
                throw new a.c("null cannot be cast to non-null type android.widget.TextView");
            }
            this.c = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(com.cmcm.cmgame.l.d.onlineNumTv);
            if (viewFindViewById3 == null) {
                throw new a.c("null cannot be cast to non-null type android.widget.TextView");
            }
            this.d = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(com.cmcm.cmgame.l.d.tipsView);
            if (viewFindViewById4 == null) {
                throw new a.c("null cannot be cast to non-null type android.widget.ImageView");
            }
            this.e = (ImageView) viewFindViewById4;
            this.f = "";
        }

        public final void a(com.cmcm.cmgame.gamedata.b.h hVar) {
            a.b.b.c.i(hVar, "gameClassifyNode");
            this.aOl = hVar.getGameInfo();
            this.i = hVar.isLastPlayed();
            this.e.setVisibility(8);
            if (hVar.getType() == 0) {
                this.d.setVisibility(8);
                this.f2589b.setImageResource(com.cmcm.cmgame.l.c.cmgame_sdk_stay_tuned);
                this.itemView.setOnClickListener(null);
                return;
            }
            com.cmcm.cmgame.gamedata.b.i gameInfo = hVar.getGameInfo();
            if (gameInfo != null) {
                com.cmcm.cmgame.d.a.b(this.f2589b.getContext(), gameInfo.getIconUrl(), this.f2589b, com.cmcm.cmgame.l.c.cmgame_sdk_default_loading_game);
                this.c.setText(gameInfo.getName());
                int iA = ai.a(gameInfo.getGameId(), ae.a(VivoPushException.REASON_CODE_ACCESS, ILoginResultCode.ACCOUNT_FROZE)) + ae.a(50);
                ai.j(gameInfo.getGameId(), iA);
                TextView textView = this.d;
                a.b.b.h hVar2 = a.b.b.h.dGF;
                String string = this.d.getResources().getString(com.cmcm.cmgame.l.g.cmgame_sdk_format_online_num);
                a.b.b.c.h(string, "onlineNumTv.resources.ge…me_sdk_format_online_num)");
                Object[] objArr = {Integer.valueOf(iA)};
                String str = String.format(string, Arrays.copyOf(objArr, objArr.length));
                a.b.b.c.h(str, "java.lang.String.format(format, *args)");
                textView.setText(str);
                this.d.setVisibility(0);
                this.itemView.setOnClickListener(new a(gameInfo, this, hVar));
                if (hVar.isLastPlayed()) {
                    this.e.setImageResource(com.cmcm.cmgame.l.c.cmgame_sdk_game_last_play_tip);
                    this.e.setVisibility(0);
                }
            }
            j();
        }

        static final class a implements View.OnClickListener {
            private static final /* synthetic */ org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
            final /* synthetic */ com.cmcm.cmgame.gamedata.b.i aOl;
            final /* synthetic */ b aOm;
            final /* synthetic */ com.cmcm.cmgame.gamedata.b.h aOn;

            static {
                ajc$preClinit();
            }

            a(com.cmcm.cmgame.gamedata.b.i iVar, b bVar, com.cmcm.cmgame.gamedata.b.h hVar) {
                this.aOl = iVar;
                this.aOm = bVar;
                this.aOn = hVar;
            }

            private static /* synthetic */ void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("GameClassifyAdapter.kt", a.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("11", "onClick", "com.cmcm.cmgame.gamedata.d$b$a", "android.view.View", "arg0", "", "void"), 186);
            }

            static final /* synthetic */ void a(a aVar, View view, org.a.a.a aVar2) {
                if (aVar.aOl.getName() != null && !u.a()) {
                    u.a(aVar.aOl, new com.cmcm.cmgame.report.a.C0098a("hp_list", aVar.aOm.f, aVar.aOm.h(), aVar.aOm.a(), aVar.aOm.b()));
                }
                aVar.aOm.k();
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
                PluginAgent.aspectOf().onClick(aVarA);
                com.ximalaya.a.f.Hn().b(new k(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            }
        }

        public final void b(com.cmcm.cmgame.gamedata.b.h hVar) {
            a.b.b.c.i(hVar, "gameClassifyNode");
            this.e.setVisibility(8);
            if (hVar.getGameInfo() == null || !hVar.isLastPlayed()) {
                return;
            }
            this.e.setImageResource(com.cmcm.cmgame.l.c.cmgame_sdk_game_last_play_tip);
            this.e.setVisibility(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void k() {
            if (this.i) {
                new com.cmcm.cmgame.report.i().a(3, this.aOl.getName(), a(), b(), com.cmcm.cmgame.report.i.a(this.aOl.getTypeTagList()));
            } else {
                new com.cmcm.cmgame.report.i().a(3, this.aOl.getName(), a(), b(), com.cmcm.cmgame.report.i.a(this.aOl.getTypeTagList()), c(), d(), 1);
            }
            com.cmcm.cmgame.report.a.yt().b(this.aOl.getGameId(), this.aOl.getTypeTagList(), "hp_list", c(), h(), a(), b());
        }

        public final void a(int i) {
            this.g = 1;
            while (i >= 3) {
                i -= 3;
                this.g++;
            }
            this.h = i + 1;
        }

        public final void a(String str) {
            a.b.b.c.i(str, "theme");
            this.f = str;
        }

        @Override // com.cmcm.cmgame.home.a.a
        public int a() {
            return this.g;
        }

        @Override // com.cmcm.cmgame.home.a.a
        public int b() {
            return this.h;
        }

        @Override // com.cmcm.cmgame.home.a.a
        public String c() {
            return this.f;
        }

        @Override // com.cmcm.cmgame.home.a.a
        public int e() {
            return this.i ? 1 : 2;
        }
    }

    static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            h.this.b();
        }
    }

    public final void a() {
        new Handler(Looper.getMainLooper()).postDelayed(new d(), 400L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        p pVar;
        p pVarYl;
        List<com.cmcm.cmgame.c.c> listB = s.aNW.b();
        if (!(!listB.isEmpty()) || (pVar = this.aOj) == null || (pVarYl = pVar.yl()) == null) {
            return;
        }
        List<com.cmcm.cmgame.gamedata.b.h> listA = pVarYl.a(listB);
        List<com.cmcm.cmgame.gamedata.b.h> list = listA;
        if (list == null || list.isEmpty()) {
            return;
        }
        android.support.v7.g.c.b bVarA = android.support.v7.g.c.a(new n(this.e, listA), true);
        a.b.b.c.h(bVarA, "DiffUtil.calculateDiff(G…st, awaitSortList), true)");
        this.e = listA;
        this.aOj = pVarYl;
        bVarA.a(this);
    }

    public final void a(int i) {
        this.f2588b = i;
    }

    public final void a(float f) {
        this.c = f;
    }
}
