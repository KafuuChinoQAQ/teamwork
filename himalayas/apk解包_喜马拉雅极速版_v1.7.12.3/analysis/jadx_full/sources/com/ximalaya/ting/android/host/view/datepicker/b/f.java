package com.ximalaya.ting.android.host.view.datepicker.b;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.host.view.datepicker.WheelView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class f extends com.ximalaya.ting.android.host.view.datepicker.b.a implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private Button cvA;
    private String cvB;
    private String cvC;
    private String cvD;
    private int cvE;
    private int cvF;
    private int cvG;
    private int cvH;
    private int cvI;
    private int cvJ;
    private List<String> cvK;
    private WheelView cvL;
    private b cvM;
    private final int cvx;
    private TextView cvy;
    private Button cvz;

    public interface b {
        void kb(int i);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("OptionPickView.java", f.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), TbsListener.ErrorCode.NEEDDOWNLOAD_8);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.view.datepicker.widget.OptionPickView", "android.view.View", "v", "", "void"), 193);
    }

    @Override // com.ximalaya.ting.android.host.view.datepicker.b.a
    public boolean ahj() {
        return false;
    }

    public static class a {
        private Context context;
        private String cvB;
        private String cvC;
        private String cvD;
        private int cvE;
        private int cvF;
        private int cvG;
        private int cvH = 17;
        private int cvI = 18;
        private int cvJ = 18;
        private b cvM;
        private List<String> cvN;
        private int cvx;

        public a(Context context) {
            this.context = context;
        }

        public a lp(int i) {
            this.cvE = i;
            return this;
        }

        public a lq(int i) {
            this.cvF = i;
            return this;
        }

        public a aq(List<String> list) {
            this.cvN = list;
            return this;
        }

        public a a(b bVar) {
            this.cvM = bVar;
            return this;
        }

        public a lr(int i) {
            this.cvx = i;
            return this;
        }

        public f ahl() {
            return new f(this);
        }
    }

    public f(a aVar) {
        super(aVar.context);
        this.cvB = aVar.cvB;
        this.cvC = aVar.cvC;
        this.cvD = aVar.cvD;
        this.cvE = aVar.cvE;
        this.cvF = aVar.cvF;
        this.cvG = aVar.cvG;
        this.cvH = aVar.cvH;
        this.cvI = aVar.cvI;
        this.cvJ = aVar.cvJ;
        this.cvK = aVar.cvN;
        this.cvM = aVar.cvM;
        this.cvx = aVar.cvx;
        bP(aVar.context);
    }

    private void bP(Context context) {
        eB(true);
        lo(0);
        init();
        ahg();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i = com.ximalaya.ting.android.host.a.f.host_option_wheel_view;
        ViewGroup viewGroup = this.csD;
        this.cvy = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.tvTitle);
        this.cvz = (Button) findViewById(com.ximalaya.ting.android.host.a.e.btnSubmit);
        this.cvA = (Button) findViewById(com.ximalaya.ting.android.host.a.e.btnCancel);
        this.cvz.setTag("submit");
        this.cvA.setTag("cancel");
        this.cvz.setOnClickListener(this);
        this.cvA.setOnClickListener(this);
        this.cvz.setText(TextUtils.isEmpty(this.cvB) ? context.getResources().getString(com.ximalaya.ting.android.host.a.h.host_pickerview_submit) : this.cvB);
        this.cvA.setText(TextUtils.isEmpty(this.cvC) ? context.getResources().getString(com.ximalaya.ting.android.host.a.h.host_pickerview_cancel) : this.cvC);
        this.cvy.setText(TextUtils.isEmpty(this.cvD) ? "" : this.cvD);
        Button button = this.cvz;
        int i2 = this.cvE;
        if (i2 == 0) {
            i2 = this.cvh;
        }
        button.setTextColor(i2);
        Button button2 = this.cvA;
        int i3 = this.cvF;
        if (i3 == 0) {
            i3 = this.cvh;
        }
        button2.setTextColor(i3);
        TextView textView = this.cvy;
        int i4 = this.cvG;
        if (i4 == 0) {
            i4 = this.cvk;
        }
        textView.setTextColor(i4);
        this.cvz.setTextSize(this.cvH);
        this.cvA.setTextSize(this.cvH);
        this.cvy.setTextSize(this.cvI);
        this.cvL = (WheelView) findViewById(com.ximalaya.ting.android.host.a.e.host_wheel_option_view);
        eA(true);
        this.cvL.setViewAdapter(new com.ximalaya.ting.android.host.view.datepicker.a.d(context, this.cvK));
        this.cvL.setCurrentItem(this.cvx);
    }

    static final View a(f fVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    static final void a(f fVar, View view, org.a.a.a aVar) {
        String str = (String) view.getTag();
        if ("submit".equals(str)) {
            fVar.ahk();
        } else if ("cancel".equals(str) && fVar.cvn != null) {
            fVar.cvn.onCancel();
        }
        fVar.dismiss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new h(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    public void ahk() {
        if (this.cvM == null || this.cvL.getCurrentItem() < 0 || this.cvL.getCurrentItem() > this.cvK.size() - 1) {
            return;
        }
        this.cvM.kb(this.cvL.getCurrentItem());
    }
}
