package com.cmcm.cmgame.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.cmcm.cmgame.l;
import com.cmcm.cmgame.utils.ac;
import com.cmcm.cmgame.utils.q;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes.dex */
public class GameMoveView extends FrameLayout {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f2631a;
    private FrameLayout aPL;
    private a aPM;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("GameMoveView.java", GameMoveView.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 44);
    }

    public GameMoveView(Context context) {
        super(context);
        c();
    }

    public GameMoveView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c();
    }

    public GameMoveView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c();
    }

    static final View a(GameMoveView gameMoveView, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    private void c() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i = l.e.cmgame_sdk_move_layout;
        this.f2631a = (View) com.ximalaya.a.c.Hm().a(new d(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), this, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(i), this)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.aPL = (FrameLayout) this.f2631a.findViewById(l.d.test_view);
    }

    /* JADX INFO: renamed from: com.cmcm.cmgame.view.GameMoveView$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("GameMoveView.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.cmcm.cmgame.view.GameMoveView$1", "android.view.View", "arg0", "", "void"), 53);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            GameMoveView.this.aPM.onClick(view);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void d() {
        q.a(this.aPL, this.f2631a, this.aPM.yO());
        this.aPL.setOnClickListener(new AnonymousClass1());
    }

    public void setCmGameTopView(a aVar) {
        if (aVar == null) {
            return;
        }
        try {
            ac.a("cmgame_move", "开始设置view");
            this.aPM = aVar;
            if (this.aPM.yR()) {
                d();
            }
            if (aVar.yP() != null) {
                ac.a("cmgame_move", "外部view的LayoutParams不为空，开始设置");
                this.aPL.setLayoutParams(aVar.yP());
            }
            this.aPL.removeAllViews();
            View view = aVar.getView();
            ViewParent parent = view.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(view);
            }
            this.aPL.addView(view);
            ac.a("cmgame_move", "已经添加了View");
            if (this.aPM.yQ()) {
                ac.a("cmgame_move", "外部设置游戏中可见，所以先隐藏");
                this.aPL.setVisibility(4);
            } else {
                ac.a("cmgame_move", "时机成熟开始显示");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a() {
        a aVar = this.aPM;
        if (aVar == null || !aVar.yQ()) {
            return;
        }
        ac.a("cmgame_move", "时机成熟开始显示");
        this.aPL.setVisibility(0);
    }

    public void b() {
        try {
            ac.a("cmgame_move", "start destroy view");
            this.aPL.removeAllViews();
            this.f2631a = null;
            this.aPM = null;
            ac.a("cmgame_move", "finish destroy view");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
