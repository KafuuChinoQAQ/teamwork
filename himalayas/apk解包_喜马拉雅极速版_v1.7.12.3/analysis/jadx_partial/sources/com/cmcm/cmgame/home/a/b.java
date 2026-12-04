package com.cmcm.cmgame.home.a;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.cmcm.cmgame.gamedata.b.i;
import com.cmcm.cmgame.l;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b extends RecyclerView.a<RecyclerView.v> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<String> f2598a = new ArrayList();
    private InterfaceC0097b aOv = null;

    /* JADX INFO: renamed from: com.cmcm.cmgame.home.a.b$b, reason: collision with other inner class name */
    public interface InterfaceC0097b {
        void a(String str);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("QuitGameItemHorAdapter.java", b.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 35);
    }

    @Override // android.support.v7.widget.RecyclerView.a
    public RecyclerView.v onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int i2 = l.e.cmgame_sdk_view_quit_game_for_horizontal;
        return new a((View) com.ximalaya.a.c.Hm().a(new c(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING)));
    }

    static final View a(b bVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // android.support.v7.widget.RecyclerView.a
    public void onBindViewHolder(RecyclerView.v vVar, int i) {
        ((a) vVar).a(this.f2598a.get(i), this.aOv);
    }

    @Override // android.support.v7.widget.RecyclerView.a
    public int getItemCount() {
        return this.f2598a.size();
    }

    public void a(List<String> list) {
        this.f2598a.clear();
        this.f2598a.addAll(list);
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class a extends RecyclerView.v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ImageView f2599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f2600b;

        a(View view) {
            super(view);
            this.f2599a = (ImageView) view.findViewById(l.d.icon_iv);
            this.f2600b = (TextView) view.findViewById(l.d.name_tv);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str, InterfaceC0097b interfaceC0097b) {
            i iVarBk = com.cmcm.cmgame.a.a.aMc.bk(str);
            if (iVarBk == null) {
                return;
            }
            com.cmcm.cmgame.d.a.a(this.f2599a.getContext(), iVarBk.getIconUrlSquare(), this.f2599a);
            this.f2600b.setText(iVarBk.getName());
            b(str, interfaceC0097b);
        }

        /* JADX INFO: renamed from: com.cmcm.cmgame.home.a.b$a$1, reason: invalid class name */
        class AnonymousClass1 implements View.OnClickListener {
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
            final /* synthetic */ InterfaceC0097b aOw;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f2601b;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("QuitGameItemHorAdapter.java", AnonymousClass1.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.cmcm.cmgame.home.a.b$a$1", "android.view.View", "arg0", "", "void"), 82);
            }

            AnonymousClass1(InterfaceC0097b interfaceC0097b, String str) {
                this.aOw = interfaceC0097b;
                this.f2601b = str;
            }

            static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
                InterfaceC0097b interfaceC0097b = anonymousClass1.aOw;
                if (interfaceC0097b != null) {
                    interfaceC0097b.a(anonymousClass1.f2601b);
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
                PluginAgent.aspectOf().onClick(aVarA);
                f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            }
        }

        private void b(String str, InterfaceC0097b interfaceC0097b) {
            this.itemView.setOnClickListener(new AnonymousClass1(interfaceC0097b, str));
        }
    }

    public void a(InterfaceC0097b interfaceC0097b) {
        this.aOv = interfaceC0097b;
    }
}
