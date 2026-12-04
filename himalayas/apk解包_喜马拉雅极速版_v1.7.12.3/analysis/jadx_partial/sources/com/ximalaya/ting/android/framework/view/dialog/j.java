package com.ximalaya.ting.android.framework.view.dialog;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public class j extends ProgressDialog {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private Runnable Gu;
    private View byW;
    private boolean bzg;
    private boolean bzh;
    private boolean bzw;
    private DialogInterface.OnCancelListener bzx;
    private Handler mHandler;
    private String message;
    private String title;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("MyProgressDialog.java", j.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 82);
    }

    public j(Context context) {
        super(context);
        this.bzg = false;
        this.bzh = false;
        this.bzw = true;
        this.bzx = new DialogInterface.OnCancelListener() { // from class: com.ximalaya.ting.android.framework.view.dialog.j.1
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                j.this.bzh = true;
            }
        };
    }

    public j(Context context, int i) {
        super(context, i);
        this.bzg = false;
        this.bzh = false;
        this.bzw = true;
        this.bzx = new DialogInterface.OnCancelListener() { // from class: com.ximalaya.ting.android.framework.view.dialog.j.1
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                j.this.bzh = true;
            }
        };
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog
    public void setMessage(CharSequence charSequence) {
        this.message = charSequence == null ? "" : charSequence.toString();
        View view = this.byW;
        if (view != null) {
            ((TextView) view.findViewById(com.ximalaya.ting.android.framework.c.g.msg_tv)).setText(this.message);
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            this.bzw = false;
        }
        this.title = charSequence == null ? "" : charSequence.toString();
        View view = this.byW;
        if (view != null) {
            ((TextView) view.findViewById(com.ximalaya.ting.android.framework.c.g.title_tv)).setText(this.message);
        }
    }

    @Override // android.app.Dialog
    @SuppressLint({"NewApi"})
    public void show() {
        try {
            setOnCancelListener(this.bzx);
            super.show();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            int i = com.ximalaya.ting.android.framework.c.i.framework_progress_dialog;
            this.byW = (View) com.ximalaya.a.c.Hm().a(new k(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            getWindow().setContentView(this.byW);
            getWindow().setGravity(17);
            if (TextUtils.isEmpty(this.title) && TextUtils.isEmpty(this.message)) {
                this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.title_tv).setVisibility(0);
                this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.title_border).setVisibility(0);
                ((TextView) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.title_tv)).setText(TextUtils.isEmpty(this.title) ? "" : this.title);
                ((TextView) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.msg_tv)).setText("加载中...");
            } else {
                this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.title_tv).setVisibility(0);
                this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.title_border).setVisibility(0);
                ((TextView) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.title_tv)).setText(TextUtils.isEmpty(this.title) ? "" : this.title);
                ((TextView) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.msg_tv)).setText(this.message);
            }
            ((ProgressBar) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.host_progress_bar)).setIndeterminate(this.bzg);
            if (Build.VERSION.SDK_INT >= 14) {
                getWindow().addFlags(2);
                getWindow().setDimAmount(0.5f);
            }
            if (this.bzw) {
                this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.title_tv).setVisibility(8);
                this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.title_border).setVisibility(8);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static final View a(j jVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    public void Lk() {
        synchronized (j.class) {
            Ll();
            this.bzh = false;
            this.Gu = new Runnable() { // from class: com.ximalaya.ting.android.framework.view.dialog.j.2
                private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

                static {
                    ajc$preClinit();
                }

                private static void ajc$preClinit() {
                    org.a.b.b.b bVar = new org.a.b.b.b("MyProgressDialog.java", AnonymousClass2.class);
                    ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.framework.view.dialog.MyProgressDialog", "", "", "", "void"), 133);
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (j.this.bzh) {
                        return;
                    }
                    j jVar = j.this;
                    org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, jVar);
                    try {
                        jVar.show();
                    } finally {
                        PluginAgent.aspectOf().afterDialogShow(aVarA);
                    }
                }
            };
            if (Looper.myLooper() != Looper.getMainLooper()) {
                this.mHandler = new Handler(Looper.getMainLooper());
            } else {
                this.mHandler = new Handler();
            }
            this.mHandler.postDelayed(this.Gu, 500L);
        }
    }

    private void Ll() {
        Runnable runnable;
        Handler handler = this.mHandler;
        if (handler == null || (runnable = this.Gu) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
        this.mHandler = null;
        this.Gu = null;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        synchronized (j.class) {
            this.bzh = true;
            try {
                super.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
