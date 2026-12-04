package com.ximalaya.ting.android.host.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.adapter.BaseBottonDialogAdapter;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends com.ximalaya.ting.android.framework.view.dialog.l implements View.OnClickListener, AdapterView.OnItemClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private ListView TK;
    private View brW;
    private TextView bzv;
    private View cqF;
    private List<com.ximalaya.ting.android.host.model.j.a> cqG;
    private BaseAdapter cqH;
    private View cqI;
    private View.OnClickListener cqJ;
    private LayoutInflater layoutInflater;
    private Context mContext;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("BaseBottomDialog.java", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 86);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.view.BaseBottomDialog", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.DOWNLOAD_HAS_LOCAL_TBS_ERROR);
    }

    public void c(ListView listView) {
    }

    public a(Context context, BaseAdapter baseAdapter) {
        super(context, com.ximalaya.ting.android.host.a.i.host_share_dialog);
        this.mContext = context;
        this.layoutInflater = LayoutInflater.from(context);
        this.cqH = baseAdapter;
        eO(context);
    }

    public a(Context context, List<com.ximalaya.ting.android.host.model.j.a> list) {
        super(context, com.ximalaya.ting.android.host.a.i.host_share_dialog);
        this.mContext = context;
        this.layoutInflater = LayoutInflater.from(context);
        this.cqG = list;
        eO(context);
    }

    private void eO(Context context) {
        eK("baseBottomDialog");
        LayoutInflater layoutInflater = this.layoutInflater;
        int i = com.ximalaya.ting.android.host.a.f.view_base_bottom_dialog;
        this.brW = (View) com.ximalaya.a.c.Hm().a(new b(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflater, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.TK = (ListView) this.brW.findViewById(com.ximalaya.ting.android.host.a.e.host_lv_content_base_dialog);
        this.cqF = this.brW.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_edit_dialog);
        this.cqI = this.brW.findViewById(com.ximalaya.ting.android.host.a.e.host_divider_line);
        c(this.TK);
        this.bzv = (TextView) this.brW.findViewById(com.ximalaya.ting.android.host.a.e.title);
        if (this.cqH == null) {
            final Context context2 = this.mContext;
            final List<com.ximalaya.ting.android.host.model.j.a> list = this.cqG;
            this.cqH = new BaseBottonDialogAdapter(context2, list) { // from class: com.ximalaya.ting.android.host.view.BaseBottomDialog$1
                @Override // com.ximalaya.ting.android.host.adapter.BaseBottonDialogAdapter
                public void b(HolderAdapter.a aVar, com.ximalaya.ting.android.host.model.j.a aVar2, int i2) {
                }
            };
        }
        this.TK.setAdapter((ListAdapter) this.cqH);
        this.TK.setOnItemClickListener(this);
        this.cqF.setOnClickListener(this);
        AutoTraceHelper.d(this.cqF, "");
        setContentView(this.brW);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        window.setGravity(80);
        window.setAttributes(attributes);
        window.setWindowAnimations(com.ximalaya.ting.android.host.a.i.host_popup_window_from_bottom_animation);
        setCanceledOnTouchOutside(true);
    }

    static final View a(a aVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar2) {
        return layoutInflater.inflate(i, viewGroup);
    }

    static final void a(a aVar, View view, org.a.a.a aVar2) {
        if (com.ximalaya.ting.android.host.a.e.host_tv_edit_dialog == view.getId()) {
            View.OnClickListener onClickListener = aVar.cqJ;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            aVar.dismiss();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    public void ka(String str) {
        TextView textView;
        if (TextUtils.isEmpty(str) || (textView = this.bzv) == null) {
            return;
        }
        textView.setText(str);
        this.bzv.setContentDescription(str);
        this.bzv.setVisibility(0);
    }

    public void lc(int i) {
        TextView textView = this.bzv;
        if (textView == null) {
            return;
        }
        textView.setTextColor(i);
    }

    public void ld(int i) {
        TextView textView = this.bzv;
        if (textView == null) {
            return;
        }
        textView.setTextSize(2, i);
    }

    public void s(int i, int i2, int i3, int i4) {
        TextView textView = this.bzv;
        if (textView == null) {
            return;
        }
        textView.setPadding(i, i2, i3, i4);
    }

    public void ev(boolean z) {
        View view = this.cqI;
        if (view == null) {
            return;
        }
        if (z) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
        }
    }

    @Override // com.ximalaya.ting.android.firework.dialog.a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (isShowing()) {
            super.dismiss();
        }
    }
}
