package com.cmcm.cmgame.gamedata;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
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

/* JADX INFO: loaded from: classes.dex */
public final class d extends RecyclerView.a<a> {
    private static final /* synthetic */ org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<com.cmcm.cmgame.gamedata.b.i> f2584a = new ArrayList();

    static {
        ajc$preClinit();
    }

    private static /* synthetic */ void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("GameAdapter.kt", d.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 27);
    }

    @Override // android.support.v7.widget.RecyclerView.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        a.b.b.c.i(viewGroup, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int i2 = com.cmcm.cmgame.l.e.cmgame_sdk_item_game_grid;
        View view = (View) com.ximalaya.a.c.Hm().a(new f(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        a.b.b.c.h(view, "view");
        return new a(view);
    }

    @Override // android.support.v7.widget.RecyclerView.a
    public int getItemCount() {
        return this.f2584a.size();
    }

    @Override // android.support.v7.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        a.b.b.c.i(aVar, "holder");
        aVar.a(this.f2584a.get(i), i);
    }

    public final void a(List<com.cmcm.cmgame.gamedata.b.i> list) {
        a.b.b.c.i(list, "data");
        this.f2584a.clear();
        this.f2584a.addAll(list);
        notifyDataSetChanged();
    }

    public static final class a extends com.cmcm.cmgame.home.a.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ImageView f2585b;
        private final TextView c;
        private final TextView d;
        private int e;
        private int f;

        @Override // com.cmcm.cmgame.home.a.a
        public String c() {
            return "";
        }

        @Override // com.cmcm.cmgame.home.a.a
        public int d() {
            return 0;
        }

        @Override // com.cmcm.cmgame.home.a.a
        public int e() {
            return 0;
        }

        @Override // com.cmcm.cmgame.home.a.a
        public int f() {
            return 2;
        }

        @Override // com.cmcm.cmgame.home.a.a
        public int g() {
            return 1;
        }

        @Override // com.cmcm.cmgame.home.a.a
        public String h() {
            return "v1";
        }

        @Override // com.cmcm.cmgame.home.a.a
        public boolean i() {
            return true;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            a.b.b.c.i(view, "itemView");
            View viewFindViewById = view.findViewById(com.cmcm.cmgame.l.d.gameIconIv);
            if (viewFindViewById == null) {
                throw new a.c("null cannot be cast to non-null type android.widget.ImageView");
            }
            this.f2585b = (ImageView) viewFindViewById;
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
        }

        public final void a(com.cmcm.cmgame.gamedata.b.i iVar, int i) {
            a.b.b.c.i(iVar, "gameInfo");
            this.aOl = iVar;
            if (iVar.getType() == 0) {
                this.d.setVisibility(8);
                this.f2585b.setImageResource(com.cmcm.cmgame.l.c.cmgame_sdk_stay_tuned);
                this.itemView.setOnClickListener(null);
                return;
            }
            a(i);
            com.cmcm.cmgame.d.a.b(this.f2585b.getContext(), iVar.getIconUrl(), this.f2585b, com.cmcm.cmgame.l.c.cmgame_sdk_default_loading_game);
            this.c.setText(iVar.getName());
            int iA = ai.a(iVar.getGameId(), ae.a(VivoPushException.REASON_CODE_ACCESS, ILoginResultCode.ACCOUNT_FROZE)) + ae.a(50);
            ai.j(iVar.getGameId(), iA);
            TextView textView = this.d;
            a.b.b.h hVar = a.b.b.h.dGF;
            String string = this.d.getResources().getString(com.cmcm.cmgame.l.g.cmgame_sdk_format_online_num);
            a.b.b.c.h(string, "onlineNumTv.resources.ge…me_sdk_format_online_num)");
            Object[] objArr = {Integer.valueOf(iA)};
            String str = String.format(string, Arrays.copyOf(objArr, objArr.length));
            a.b.b.c.h(str, "java.lang.String.format(format, *args)");
            textView.setText(str);
            this.d.setVisibility(0);
            this.itemView.setOnClickListener(new ViewOnClickListenerC0095a(i, iVar));
        }

        /* JADX INFO: renamed from: com.cmcm.cmgame.gamedata.d$a$a, reason: collision with other inner class name */
        static final class ViewOnClickListenerC0095a implements View.OnClickListener {
            private static final /* synthetic */ org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
            final /* synthetic */ com.cmcm.cmgame.gamedata.b.i aOi;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f2586b;

            static {
                ajc$preClinit();
            }

            ViewOnClickListenerC0095a(int i, com.cmcm.cmgame.gamedata.b.i iVar) {
                this.f2586b = i;
                this.aOi = iVar;
            }

            private static /* synthetic */ void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("GameAdapter.kt", ViewOnClickListenerC0095a.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("11", "onClick", "com.cmcm.cmgame.gamedata.c$a$a", "android.view.View", "arg0", "", "void"), 74);
            }

            static final /* synthetic */ void a(ViewOnClickListenerC0095a viewOnClickListenerC0095a, View view, org.a.a.a aVar) {
                int i = viewOnClickListenerC0095a.f2586b;
                new com.cmcm.cmgame.report.i().a(viewOnClickListenerC0095a.aOi.getName(), com.cmcm.cmgame.report.i.a(viewOnClickListenerC0095a.aOi.getTypeTagList()), 2, (short) ((i / 3) + 1), (short) ((i % 3) + 1), 2);
                if (viewOnClickListenerC0095a.aOi.getName() != null && !u.a()) {
                    u.a(viewOnClickListenerC0095a.aOi, new com.cmcm.cmgame.report.a.C0098a("hp_list", a.this.c(), a.this.h(), a.this.a(), a.this.b()));
                }
                com.cmcm.cmgame.report.a.yt().b(viewOnClickListenerC0095a.aOi.getGameId(), viewOnClickListenerC0095a.aOi.getTypeTagList(), "hp_list", a.this.c(), a.this.h(), a.this.a(), a.this.b());
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
                PluginAgent.aspectOf().onClick(aVarA);
                com.ximalaya.a.f.Hn().b(new g(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            }
        }

        private final void a(int i) {
            this.e = 1;
            while (i >= 3) {
                i -= 3;
                this.e++;
            }
            this.f = i + 1;
        }

        @Override // com.cmcm.cmgame.home.a.a
        public int a() {
            return this.e;
        }

        @Override // com.cmcm.cmgame.home.a.a
        public int b() {
            return this.f;
        }
    }
}
