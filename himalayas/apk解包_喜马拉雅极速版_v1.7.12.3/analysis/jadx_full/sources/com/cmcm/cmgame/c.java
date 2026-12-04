package com.cmcm.cmgame;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c extends LinearLayout implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<String> f2559a;
    private ViewGroup aNH;
    private ViewGroup aNI;
    private q aNJ;
    private ImageView c;
    private TextView d;
    private TextView e;
    private TextView f;
    private ImageView h;
    private TextView i;
    private TextView j;
    private TextView k;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("GameQuitRecommendVList.java", c.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 46);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.cmcm.cmgame.c", "android.view.View", "arg0", "", "void"), 105);
    }

    public c(Context context) {
        this(context, null);
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2559a = new ArrayList();
        this.aNJ = null;
        a();
    }

    static final View a(c cVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    private void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i = l.e.cmgame_sdk_quit_game_list_ver_layout;
        View view = (View) com.ximalaya.a.c.Hm().a(new o(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), this, org.a.b.a.b.gJ(true), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i), this, org.a.b.a.b.gJ(true)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.aNH = (ViewGroup) view.findViewById(l.d.game_item_one_layout);
        this.c = (ImageView) view.findViewById(l.d.iv_quit_game_icon);
        this.d = (TextView) view.findViewById(l.d.tv_quit_game_name);
        this.e = (TextView) view.findViewById(l.d.tv_quit_game_desc);
        this.f = (TextView) view.findViewById(l.d.tv_quit_game_start_btn);
        this.aNI = (ViewGroup) view.findViewById(l.d.game_item_two_layout);
        this.h = (ImageView) view.findViewById(l.d.iv_quit_game_icon2);
        this.i = (TextView) view.findViewById(l.d.tv_quit_game_name2);
        this.j = (TextView) view.findViewById(l.d.tv_quit_game_desc2);
        this.k = (TextView) view.findViewById(l.d.tv_quit_game_start_btn2);
        this.aNH.setOnClickListener(this);
        this.aNI.setOnClickListener(this);
        this.f.setOnClickListener(this);
        this.k.setOnClickListener(this);
    }

    private void b() {
        if (this.f2559a.size() <= 0) {
            return;
        }
        for (int i = 0; i < this.f2559a.size(); i++) {
            com.cmcm.cmgame.gamedata.b.i iVarBk = com.cmcm.cmgame.a.a.aMc.bk(this.f2559a.get(i));
            if (iVarBk != null) {
                if (i >= 2) {
                    return;
                }
                if (i == 0) {
                    this.aNH.setVisibility(0);
                    com.cmcm.cmgame.d.a.a(getContext(), iVarBk.getIconUrlSquare(), this.c);
                    this.d.setText(iVarBk.getName());
                    this.e.setText(iVarBk.getSlogan());
                } else {
                    this.aNI.setVisibility(0);
                    com.cmcm.cmgame.d.a.a(getContext(), iVarBk.getIconUrlSquare(), this.h);
                    this.i.setText(iVarBk.getName());
                    this.j.setText(iVarBk.getSlogan());
                }
            }
        }
    }

    public void setShowData(List<String> list) {
        if (list != null && list.size() > 0) {
            this.f2559a.clear();
            this.f2559a.addAll(list);
        }
        b();
    }

    public void setGameStartListener(q qVar) {
        this.aNJ = qVar;
    }

    static final void a(c cVar, View view, org.a.a.a aVar) {
        q qVar;
        if (view.getId() == l.d.tv_quit_game_start_btn || view.getId() == l.d.game_item_one_layout) {
            q qVar2 = cVar.aNJ;
            if (qVar2 != null) {
                qVar2.a(cVar.f2559a.get(0));
                return;
            }
            return;
        }
        if ((view.getId() == l.d.tv_quit_game_start_btn2 || view.getId() == l.d.game_item_two_layout) && (qVar = cVar.aNJ) != null) {
            qVar.a(cVar.f2559a.get(1));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new p(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }
}
