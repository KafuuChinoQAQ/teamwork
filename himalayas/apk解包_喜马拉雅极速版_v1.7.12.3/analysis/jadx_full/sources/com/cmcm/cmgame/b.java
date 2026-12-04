package com.cmcm.cmgame;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import com.cmcm.cmgame.home.view.SuperManRecyclerView;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b extends HorizontalScrollView {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private com.cmcm.cmgame.home.a.b aNB;
    private q aNC;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f2556b;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("GameQuitRecommendHList.java", b.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 31);
    }

    public b(Context context) {
        this(context, null);
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.aNB = new com.cmcm.cmgame.home.a.b();
        this.f2556b = new ArrayList();
        this.aNC = null;
        setHorizontalScrollBarEnabled(false);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i = l.e.cmgame_sdk_quit_game_list_hor_layout;
        SuperManRecyclerView superManRecyclerView = (SuperManRecyclerView) ((View) com.ximalaya.a.c.Hm().a(new n(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), this, org.a.b.a.b.gJ(true), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i), this, org.a.b.a.b.gJ(true)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING))).findViewById(l.d.rcv_quit_hor_list);
        this.aNB.a(new com.cmcm.cmgame.home.a.b.InterfaceC0097b() { // from class: com.cmcm.cmgame.b.1
            @Override // com.cmcm.cmgame.home.a.b.InterfaceC0097b
            public void a(String str) {
                if (b.this.aNC != null) {
                    b.this.aNC.a(str);
                }
            }
        });
        superManRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        superManRecyclerView.setAdapter(this.aNB);
    }

    static final View a(b bVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    public void setShowData(List<String> list) {
        if (list != null && list.size() > 0) {
            this.f2556b.clear();
            this.f2556b.addAll(list);
        }
        a();
    }

    private void a() {
        this.aNB.a(this.f2556b);
    }

    public void setGameStartListener(q qVar) {
        this.aNC = qVar;
    }
}
