package com.ximalaya.ting.lite.main.customize.ageselector;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.configurecenter.d;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public class OldAgeSelector extends FrameLayout implements View.OnClickListener, a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private int BK;
    TextView[] dlA;
    private int dlB;
    private a.InterfaceC0306a dlC;
    private ViewGroup dlD;
    String[] dlz;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("OldAgeSelector.java", OldAgeSelector.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 50);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.customize.ageselector.OldAgeSelector", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED);
    }

    public OldAgeSelector(Context context) {
        this(context, null);
    }

    public OldAgeSelector(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OldAgeSelector(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.dlz = new String[]{"60", "70", "80", "??", "90", "95", "00", "10", "其他"};
        this.dlA = new TextView[9];
        this.dlB = 3;
        b(attributeSet);
    }

    private void b(AttributeSet attributeSet) {
        if (attributeSet != null) {
            this.BK = getContext().obtainStyledAttributes(attributeSet, com.ximalaya.ting.android.a.a.k.OldAgeSelector).getInt(com.ximalaya.ting.android.a.a.k.OldAgeSelector_oasStyle, 0);
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i = this.BK == 0 ? com.ximalaya.ting.android.a.a.h.main_customize_persion_age_simple : com.ximalaya.ting.android.a.a.h.main_customize_persion_age;
        View view = (View) com.ximalaya.a.c.Hm().a(new b(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.dlD = (ViewGroup) view.findViewById(com.ximalaya.ting.android.a.a.f.main_v_age);
        this.dlA[0] = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_age_60);
        this.dlA[1] = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_age_70);
        this.dlA[2] = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_age_80);
        this.dlA[4] = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_age_90);
        this.dlA[5] = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_age_95);
        this.dlA[6] = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_age_00);
        this.dlA[7] = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_age_10);
        this.dlA[8] = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_age_other);
        boolean bool = d.Hu().getBool("ximalaya_lite", "portraitAgeNickname", true);
        this.dlA[7].setText(bool ? "05后" : "10后");
        this.dlz[7] = bool ? "05" : "10";
        for (int i2 = 0; i2 < this.dlz.length; i2++) {
            TextView[] textViewArr = this.dlA;
            if (textViewArr[i2] != null) {
                textViewArr[i2].setOnClickListener(this);
                AutoTraceHelper.d(this.dlA[i2], this.dlz[i2]);
            }
        }
        addView(view);
    }

    static final View a(OldAgeSelector oldAgeSelector, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    private void dW(View view) {
        boolean zIsSelected = view != null ? view.isSelected() : false;
        for (int i = 0; i < this.dlz.length; i++) {
            TextView[] textViewArr = this.dlA;
            if (textViewArr[i] != null) {
                textViewArr[i].setSelected(false);
            }
        }
        if (view != null) {
            view.setSelected(zIsSelected ? false : true);
        }
    }

    public String getSelectedAge() {
        int i = this.dlB;
        if (i == 3) {
            return null;
        }
        return this.dlz[i];
    }

    public void setSelectedAge(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        while (true) {
            String[] strArr = this.dlz;
            if (i >= strArr.length) {
                return;
            }
            if (strArr[i].equals(str)) {
                this.dlB = i;
                dW(this.dlA[i]);
                return;
            }
            i++;
        }
    }

    @Override // com.ximalaya.ting.lite.main.customize.ageselector.a
    public void setOnValueChangeListener(a.InterfaceC0306a interfaceC0306a) {
        this.dlC = interfaceC0306a;
    }

    static final void a(OldAgeSelector oldAgeSelector, View view, org.a.a.a aVar) {
        int id = view.getId();
        oldAgeSelector.dW(view);
        if (!view.isSelected()) {
            oldAgeSelector.dlB = 3;
        } else if (id == com.ximalaya.ting.android.a.a.f.main_tv_age_60) {
            oldAgeSelector.dlB = 0;
        } else if (id == com.ximalaya.ting.android.a.a.f.main_tv_age_70) {
            oldAgeSelector.dlB = 1;
        } else if (id == com.ximalaya.ting.android.a.a.f.main_tv_age_80) {
            oldAgeSelector.dlB = 2;
        } else if (id == com.ximalaya.ting.android.a.a.f.main_tv_age_90) {
            oldAgeSelector.dlB = 4;
        } else if (id == com.ximalaya.ting.android.a.a.f.main_tv_age_95) {
            oldAgeSelector.dlB = 5;
        } else if (id == com.ximalaya.ting.android.a.a.f.main_tv_age_00) {
            oldAgeSelector.dlB = 6;
        } else if (id == com.ximalaya.ting.android.a.a.f.main_tv_age_10) {
            oldAgeSelector.dlB = 7;
        } else if (id == com.ximalaya.ting.android.a.a.f.main_tv_age_other) {
            oldAgeSelector.dlB = 8;
        }
        a.InterfaceC0306a interfaceC0306a = oldAgeSelector.dlC;
        if (interfaceC0306a != null) {
            interfaceC0306a.np(oldAgeSelector.dlz[oldAgeSelector.dlB]);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }
}
