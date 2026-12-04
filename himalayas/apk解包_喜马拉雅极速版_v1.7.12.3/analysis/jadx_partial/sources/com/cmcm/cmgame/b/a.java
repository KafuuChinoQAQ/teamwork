package com.cmcm.cmgame.b;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.cmcm.cmgame.c;
import com.cmcm.cmgame.gamedata.b.i;
import com.cmcm.cmgame.l;
import com.cmcm.cmgame.q;
import com.cmcm.cmgame.utils.n;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a extends Dialog implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2557a;
    private TextView aML;
    private InterfaceC0088a aNE;
    private ViewGroup aNF;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f2558b;
    private String d;
    private TextView e;
    private TextView f;
    private ImageView g;

    /* JADX INFO: renamed from: com.cmcm.cmgame.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0088a {
        void a();

        void a(String str);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("QuitGameConfirmDialog.java", a.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.cmcm.cmgame.b.a", "android.view.View", "arg0", "", "void"), TbsListener.ErrorCode.STARTDOWNLOAD_1);
    }

    public a(Context context, int i, List<String> list, String str, InterfaceC0088a interfaceC0088a) {
        this(context, R.style.Theme.Dialog);
        int i2 = this.f2557a;
        if (i2 == 1 || i2 == 2) {
            this.f2557a = i;
        }
        if (list != null && !list.isEmpty()) {
            this.f2558b.addAll(list);
        }
        this.aNE = interfaceC0088a;
        this.d = str;
    }

    private a(Context context, int i) {
        super(context, i);
        this.f2557a = 1;
        this.f2558b = new ArrayList();
        this.aNE = null;
        this.d = "";
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getWindow() != null) {
            getWindow().setBackgroundDrawableResource(R.color.transparent);
        }
        setContentView(l.e.cmgame_sdk_dialog_game_quit);
        a();
        b();
    }

    private void a() {
        this.e = (TextView) findViewById(l.d.tv_cancel_btn);
        this.f = (TextView) findViewById(l.d.tv_quit_btn);
        this.g = (ImageView) findViewById(l.d.iv_close_btn);
        this.aNF = (ViewGroup) findViewById(l.d.game_recommend_layout);
        this.aML = (TextView) findViewById(l.d.tv_recommend_tip);
        c();
        this.aML.setText(Html.fromHtml(getContext().getResources().getString(l.g.cmgame_sdk_label_game_recommend)));
        this.e.setBackgroundDrawable(android.support.v4.content.a.b.b(getContext().getResources(), l.c.cmgame_sdk_bg_quit_cancel_2_selector, null));
        this.f.setBackgroundDrawable(android.support.v4.content.a.b.b(getContext().getResources(), l.c.cmgame_sdk_bg_quit_confirm_2_selector, null));
        this.e.setTextColor(android.support.v4.content.a.m(getContext(), l.a.cmgame_sdk_game_yellow));
        this.f.setTextColor(android.support.v4.content.a.m(getContext(), l.a.cmgame_sdk_game_red));
    }

    private void b() {
        this.e.setOnClickListener(this);
        this.f.setOnClickListener(this);
        this.g.setOnClickListener(this);
    }

    private void c() {
        View view;
        switch (this.f2557a) {
            case 1:
                c cVar = new c(getContext());
                cVar.setShowData(this.f2558b);
                cVar.setGameStartListener(new q() { // from class: com.cmcm.cmgame.b.a.1
                    @Override // com.cmcm.cmgame.q
                    public void a(String str) {
                        i iVarBk = com.cmcm.cmgame.a.a.aMc.bk(str);
                        if (iVarBk != null) {
                            new com.cmcm.cmgame.report.c().a((byte) 2, (byte) a.this.f2557a, iVarBk.getName());
                        }
                        a.this.dismiss();
                        if (a.this.aNE != null) {
                            a.this.aNE.a(str);
                        }
                    }
                });
                view = cVar;
                break;
            case 2:
                com.cmcm.cmgame.b bVar = new com.cmcm.cmgame.b(getContext());
                bVar.setShowData(this.f2558b);
                bVar.setGameStartListener(new q() { // from class: com.cmcm.cmgame.b.a.2
                    @Override // com.cmcm.cmgame.q
                    public void a(String str) {
                        i iVarBk = com.cmcm.cmgame.a.a.aMc.bk(str);
                        if (iVarBk != null) {
                            new com.cmcm.cmgame.report.c().a((byte) 2, (byte) a.this.f2557a, iVarBk.getName());
                        }
                        a.this.dismiss();
                        if (a.this.aNE != null) {
                            a.this.aNE.a(str);
                        }
                    }
                });
                view = bVar;
                break;
            default:
                view = null;
                break;
        }
        if (view != null) {
            this.aNF.addView(view);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        d();
        new com.cmcm.cmgame.report.c().a((byte) 1, (byte) this.f2557a, this.d);
    }

    private void d() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            double dA = n.a(getContext());
            Double.isNaN(dA);
            attributes.width = (int) (dA * 0.83d);
            attributes.height = -2;
            window.setAttributes(attributes);
        }
    }

    static final void a(a aVar, View view, org.a.a.a aVar2) {
        if (view.getId() == l.d.tv_quit_btn) {
            new com.cmcm.cmgame.report.c().a((byte) 3, (byte) aVar.f2557a, aVar.d);
            InterfaceC0088a interfaceC0088a = aVar.aNE;
            if (interfaceC0088a != null) {
                interfaceC0088a.a();
            }
        } else if (view.getId() == l.d.tv_cancel_btn) {
            new com.cmcm.cmgame.report.c().a((byte) 4, (byte) aVar.f2557a, aVar.d);
        }
        aVar.dismiss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }
}
