package com.ximalaya.ting.android.hybridview.view;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.hybridview.ab;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultPageTipView extends LinearLayout {
    private static String TAG;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private LinearLayout cJe;
    private View cJf;
    private View cJg;
    private TextView cJh;
    private TextView cJi;
    private TextView cJj;
    private Button cJk;
    private TextView cJl;
    private TextView cJm;
    private StringBuilder cJn;
    private boolean cJo;
    private boolean cJp;
    private int cJq;

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("DefaultPageTipView.java", DefaultPageTipView.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 137);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 198);
    }

    private int getTitleDp() {
        return 16;
    }

    static {
        ajc$preClinit();
        TAG = "srcomp";
    }

    public DefaultPageTipView(Context context) {
        super(context);
        setGravity(17);
        int i = ab.a.component_background;
        if (i > 0) {
            setBackgroundResource(i);
        } else {
            kW("component_background");
        }
        setOrientation(1);
        if (!this.cJo) {
            akH();
        }
        this.cJq = 200;
    }

    public void F(int i, String str) {
        if (!this.cJo) {
            akH();
        }
        this.cJg.setVisibility(0);
        View view = this.cJf;
        if (view != null) {
            view.setVisibility(8);
        }
        LinearLayout linearLayout = this.cJe;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        setVisibility(0);
        this.cJq = 200;
    }

    public void showLoading() {
        F(0, "努力加载中…");
    }

    public void akG() {
        this.cJq = 200;
        if (!this.cJp) {
            akI();
        }
        View view = this.cJg;
        if (view != null) {
            view.setVisibility(0);
        }
        this.cJe.setVisibility(0);
        TextView textView = this.cJh;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.cJi;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        setVisibility(0);
    }

    public void n(int i, long j) {
        akG();
        if (i < 0) {
            i = 0;
        }
        if (i > 100) {
            i = 100;
        }
        this.cJn.append("版本更新中,已更新");
        StringBuilder sb = this.cJn;
        sb.append(i);
        sb.append("%,");
        String string = this.cJn.toString();
        this.cJl.setText(string);
        this.cJn.delete(0, string.length());
        StringBuilder sb2 = this.cJn;
        sb2.append("共");
        sb2.append(j / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS);
        sb2.append("k");
        String string2 = sb2.toString();
        this.cJm.setText(string2);
        this.cJn.delete(0, string2.length());
    }

    public void a(String str, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, int i) {
        View view = this.cJf;
        if (view == null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            int i2 = ab.c.component_tip_error;
            this.cJf = (View) com.ximalaya.a.c.Hm().a(new a(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i2), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(i2), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            View view2 = this.cJf;
            if (view2 == null) {
                return;
            }
            this.cJh = (TextView) view2.findViewById(ab.b.btn_no_net);
            this.cJi = (TextView) this.cJf.findViewById(ab.b.btn_go_back);
            this.cJj = (TextView) this.cJf.findViewById(ab.b.tv_error_msg);
            View view3 = this.cJf;
            if (view3 != null) {
                addView(view3, new LinearLayout.LayoutParams(-2, -2));
            }
        } else {
            view.bringToFront();
        }
        aiV();
        if (this.cJj != null) {
            if (com.ximalaya.ting.android.hybridview.f.isDebug() && !TextUtils.isEmpty(str)) {
                this.cJj.setVisibility(0);
                this.cJj.setText(str);
            } else {
                this.cJj.setVisibility(8);
            }
        }
        LinearLayout linearLayout = this.cJe;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        this.cJf.setVisibility(0);
        TextView textView = this.cJh;
        if (textView != null) {
            if (onClickListener != null) {
                textView.setVisibility(0);
                this.cJh.setOnClickListener(onClickListener);
            } else {
                textView.setVisibility(8);
            }
        }
        TextView textView2 = this.cJi;
        if (textView2 != null && onClickListener2 != null) {
            textView2.setVisibility(0);
            this.cJi.setOnClickListener(onClickListener2);
        }
        setVisibility(0);
        this.cJq = TbsListener.ErrorCode.INFO_CODE_BASE;
    }

    static final View a(DefaultPageTipView defaultPageTipView, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    public void dJ(int i) {
        if (i != this.cJq && i != 300) {
            Log.d("tipViewstate", "tipState: " + i + " currentState:" + this.cJq);
            return;
        }
        setVisibility(8);
    }

    public void akH() {
        this.cJo = true;
        if (this.cJn == null) {
            this.cJn = new StringBuilder();
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i = ab.c.component_tip_loading;
        this.cJg = (View) com.ximalaya.a.c.Hm().a(new b(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_1, this, layoutInflaterFrom, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, aI(18), 0, 0);
        addView(this.cJg, layoutParams);
    }

    static final View b(DefaultPageTipView defaultPageTipView, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    public void akI() {
        if (!this.cJo) {
            akH();
        }
        this.cJp = true;
        if (this.cJe == null) {
            this.cJe = new LinearLayout(getContext());
        }
        this.cJe.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.cJe.setOrientation(1);
        this.cJe.setGravity(1);
        this.cJl = new TextView(getContext());
        this.cJl.setText("版本更新中,已更新0%,");
        this.cJl.setTextColor(Color.argb(255, 136, 136, 136));
        this.cJl.setTextSize(1, getTitleDp());
        this.cJe.addView(this.cJl, new ViewGroup.LayoutParams(-2, -2));
        this.cJm = new TextView(getContext());
        this.cJm.setText("共0k");
        this.cJm.setTextColor(Color.argb(255, 136, 136, 136));
        this.cJm.setTextSize(1, getTitleDp());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, aI(6), 0, 0);
        this.cJe.addView(this.cJm, layoutParams);
        new LinearLayout.LayoutParams(-2, -2).setMargins(0, aI(10), 0, 0);
        if (getChildCount() == 0) {
            return;
        }
        addView(this.cJe, 1);
    }

    public void aiV() {
        this.cJq = 200;
        Button button = this.cJk;
        if (button != null) {
            button.setVisibility(8);
        }
        View view = this.cJg;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.cJf;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        LinearLayout linearLayout = this.cJe;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        if (this.cJn == null) {
            this.cJn = new StringBuilder();
        }
    }

    private int aI(int i) {
        return (int) ((i * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void kW(String str) {
        Log.w(TAG, str + " can not found!!!");
    }

    public TextView getBackBtn() {
        return this.cJi;
    }

    public View getErrorView() {
        return this.cJf;
    }

    public TextView getTipBtn() {
        return this.cJh;
    }
}
