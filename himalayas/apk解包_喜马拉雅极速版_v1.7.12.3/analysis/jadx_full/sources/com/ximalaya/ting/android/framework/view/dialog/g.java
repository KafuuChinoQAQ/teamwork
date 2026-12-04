package com.ximalaya.ting.android.framework.view.dialog;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public class g extends ProgressDialog {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private View byW;
    private boolean bzg;
    private boolean bzh;
    private ProgressBar bzi;
    private TextView bzj;
    private RelativeLayout bzk;
    private String message;
    private String title;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HorizontalProgressDialog.java", g.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 63);
    }

    public g(Context context) {
        super(context);
        this.bzg = false;
        this.bzh = false;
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
            super.show();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            int i = com.ximalaya.ting.android.framework.c.i.framework_horizontal_progress_dialog;
            this.byW = (View) com.ximalaya.a.c.Hm().a(new h(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            getWindow().setContentView(this.byW);
            getWindow().setGravity(17);
            if (TextUtils.isEmpty(this.title) && TextUtils.isEmpty(this.message)) {
                this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.title_tv).setVisibility(0);
                ((TextView) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.title_tv)).setText(TextUtils.isEmpty(this.title) ? "" : this.title);
                ((TextView) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.msg_tv)).setText("加载中...");
            } else {
                this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.title_tv).setVisibility(0);
                ((TextView) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.title_tv)).setText(TextUtils.isEmpty(this.title) ? "" : this.title);
                ((TextView) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.msg_tv)).setText(this.message);
            }
            this.bzi = (ProgressBar) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.host_progress_bar);
            this.bzi.setIndeterminate(this.bzg);
            this.bzj = (TextView) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.tag_progress);
            this.bzk = (RelativeLayout) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.wrap_progress);
            if (Build.VERSION.SDK_INT >= 14) {
                getWindow().addFlags(2);
                getWindow().setDimAmount(0.5f);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static final View a(g gVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    @Override // android.app.ProgressDialog
    public void setProgress(int i) {
        ProgressBar progressBar = this.bzi;
        if (progressBar != null) {
            progressBar.setProgress(i);
            this.bzk.removeView(this.bzj);
            this.bzj.setText(i + "%");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.bzj.getLayoutParams();
            marginLayoutParams.width = -2;
            double d = (double) i;
            Double.isNaN(d);
            double width = this.bzk.getWidth() - com.ximalaya.ting.android.framework.g.b.d(getContext(), 20.0f);
            Double.isNaN(width);
            int i2 = ((int) ((d / 100.0d) * width)) - 50;
            if (i2 < 20) {
                i2 = 20;
            }
            if (i == 100) {
                this.bzj.setTextSize(10.0f);
            } else {
                this.bzj.setTextSize(14.0f);
            }
            marginLayoutParams.leftMargin = i2;
            this.bzj.setLayoutParams(marginLayoutParams);
            this.bzk.addView(this.bzj);
            this.bzj.invalidate();
            this.bzk.invalidate();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        synchronized (g.class) {
            this.bzh = true;
            if (isShowing()) {
                super.dismiss();
            }
        }
    }
}
