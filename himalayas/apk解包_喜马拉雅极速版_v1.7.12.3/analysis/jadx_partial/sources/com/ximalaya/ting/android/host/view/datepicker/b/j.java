package com.ximalaya.ting.android.host.view.datepicker.b;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.ximalaya.ting.android.host.view.datepicker.b.a implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private boolean byP;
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
    private int cvO;
    n cvP;
    private b cvQ;
    private boolean[] cvR;
    private int cvS;
    private int cvT;
    private Calendar cvU;
    private Calendar cvV;
    private Calendar cvW;
    private boolean cvX;
    private boolean cvY;
    private boolean cvZ;
    private TextView cvy;
    private Button cvz;
    private int cwa;
    private int cwb;
    private int cwc;
    private float cwd;
    private boolean cwe;
    private String cwf;
    private String cwg;
    private String cwh;
    private String cwi;
    private String cwj;
    private String cwk;
    private int cwl;
    private int cwm;
    private int cwn;
    private int cwo;
    private int cwp;
    private int cwq;
    private TextView cwr;
    private TextView cws;
    private TextView cwt;
    private TextView cwu;
    private TextView cwv;
    private TextView cww;
    private int dividerColor;
    private int endYear;
    private int gravity;
    private int startYear;

    public interface b {
        void a(Date date, View view);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("TimePickerView.java", j.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_FINAL_REASON);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.view.datepicker.widget.TimePickerView", "android.view.View", "v", "", "void"), 572);
    }

    public j(a aVar) {
        super(aVar.context);
        this.gravity = 17;
        this.cwd = 1.6f;
        this.cvQ = aVar.cvQ;
        this.gravity = aVar.gravity;
        this.cvR = aVar.cvR;
        this.cvB = aVar.cvB;
        this.cvC = aVar.cvC;
        this.cvD = aVar.cvD;
        this.cvE = aVar.cvE;
        this.cvF = aVar.cvF;
        this.cvG = aVar.cvG;
        this.cvS = aVar.cvS;
        this.cvT = aVar.cvT;
        this.cvH = aVar.cvH;
        this.cvI = aVar.cvI;
        this.cvJ = aVar.cvJ;
        this.startYear = aVar.startYear;
        this.endYear = aVar.endYear;
        this.cvV = aVar.cvV;
        this.cvW = aVar.cvW;
        this.cvU = aVar.cvU;
        this.cvX = aVar.cvX;
        this.cvY = aVar.cvY;
        this.cvZ = aVar.cvZ;
        this.byP = aVar.byP;
        this.cwf = aVar.cwf;
        this.cwg = aVar.cwg;
        this.cwh = aVar.cwh;
        this.cwi = aVar.cwi;
        this.cwj = aVar.cwj;
        this.cwk = aVar.cwk;
        this.cwl = aVar.cwl;
        this.cwm = aVar.cwm;
        this.cwn = aVar.cwn;
        this.cwo = aVar.cwo;
        this.cwp = aVar.cwp;
        this.cwq = aVar.cwq;
        this.cwb = aVar.cwb;
        this.cwa = aVar.cwa;
        this.dividerColor = aVar.dividerColor;
        this.cvO = aVar.cvO;
        this.cwd = aVar.cwd;
        this.cwe = aVar.cwe;
        this.cwc = aVar.cwc;
        this.Wl = aVar.Wl;
        bP(aVar.context);
    }

    public static class a {
        public ViewGroup Wl;
        private Context context;
        private String cvB;
        private String cvC;
        private String cvD;
        private int cvE;
        private int cvF;
        private int cvG;
        private b cvQ;
        private int cvS;
        private int cvT;
        private Calendar cvU;
        private Calendar cvV;
        private Calendar cvW;
        private int cwa;
        private int cwb;
        private int cwc;
        private boolean cwe;
        private String cwf;
        private String cwg;
        private String cwh;
        private String cwi;
        private String cwj;
        private String cwk;
        private int cwl;
        private int cwm;
        private int cwn;
        private int cwo;
        private int cwp;
        private int cwq;
        private int dividerColor;
        private int endYear;
        private int startYear;
        private int cvO = com.ximalaya.ting.android.host.a.f.host_pickerview_time;
        private boolean[] cvR = {true, true, true, true, true, true};
        private int gravity = 17;
        private int cvH = 17;
        private int cvI = 18;
        private int cvJ = 18;
        private boolean cvX = false;
        private boolean byP = true;
        private boolean cvY = true;
        private boolean cvZ = false;
        private float cwd = 1.6f;

        public a(Context context, b bVar) {
            this.context = context;
            this.cvQ = bVar;
        }

        public a a(boolean[] zArr) {
            this.cvR = zArr;
            return this;
        }

        public a ls(int i) {
            this.cvE = i;
            return this;
        }

        public a lt(int i) {
            this.cvF = i;
            return this;
        }

        public a v(ViewGroup viewGroup) {
            this.Wl = viewGroup;
            return this;
        }

        public a lu(int i) {
            this.cvJ = i;
            return this;
        }

        public a a(Calendar calendar) {
            this.cvU = calendar;
            return this;
        }

        public a lv(int i) {
            this.dividerColor = i;
            return this;
        }

        public a d(String str, String str2, String str3, String str4, String str5, String str6) {
            this.cwf = str;
            this.cwg = str2;
            this.cwh = str3;
            this.cwi = str4;
            this.cwj = str5;
            this.cwk = str6;
            return this;
        }

        public a eC(boolean z) {
            this.cvY = z;
            return this;
        }

        public j ahq() {
            return new j(this);
        }
    }

    private void bP(Context context) {
        int i;
        eB(this.byP);
        lo(this.cwc);
        init();
        ahg();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i2 = com.ximalaya.ting.android.host.a.f.host_pickerview_time;
        ViewGroup viewGroup = this.csD;
        this.cvy = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.tvTitle);
        this.cvz = (Button) findViewById(com.ximalaya.ting.android.host.a.e.btnSubmit);
        this.cvA = (Button) findViewById(com.ximalaya.ting.android.host.a.e.btnCancel);
        this.cwr = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_label_year);
        this.cws = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_label_month);
        this.cwt = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_label_day);
        this.cwv = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_label_min);
        this.cwu = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_label_hour);
        this.cww = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_label_second);
        this.cvz.setTag("submit");
        this.cvA.setTag("cancel");
        this.cvz.setOnClickListener(this);
        this.cvA.setOnClickListener(this);
        this.cvz.setText(TextUtils.isEmpty(this.cvB) ? context.getResources().getString(com.ximalaya.ting.android.host.a.h.host_pickerview_submit) : this.cvB);
        this.cvA.setText(TextUtils.isEmpty(this.cvC) ? context.getResources().getString(com.ximalaya.ting.android.host.a.h.host_pickerview_cancel) : this.cvC);
        this.cvy.setText(TextUtils.isEmpty(this.cvD) ? "" : this.cvD);
        Button button = this.cvz;
        int i3 = this.cvE;
        if (i3 == 0) {
            i3 = this.cvh;
        }
        button.setTextColor(i3);
        Button button2 = this.cvA;
        int i4 = this.cvF;
        if (i4 == 0) {
            i4 = this.cvh;
        }
        button2.setTextColor(i4);
        TextView textView = this.cvy;
        int i5 = this.cvG;
        if (i5 == 0) {
            i5 = this.cvk;
        }
        textView.setTextColor(i5);
        this.cvz.setTextSize(this.cvH);
        this.cvA.setTextSize(this.cvH);
        this.cvy.setTextSize(this.cvI);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(com.ximalaya.ting.android.host.a.e.rv_topbar);
        int i6 = this.cvT;
        if (i6 == 0) {
            i6 = this.cvj;
        }
        relativeLayout.setBackgroundColor(i6);
        LinearLayout linearLayout = (LinearLayout) findViewById(com.ximalaya.ting.android.host.a.e.host_timepicker);
        int i7 = this.cvS;
        if (i7 == 0) {
            i7 = this.cvl;
        }
        linearLayout.setBackgroundColor(i7);
        this.cvP = new n(linearLayout, this.cvR, this.gravity, this.cvJ);
        int i8 = this.startYear;
        if (i8 != 0 && (i = this.endYear) != 0 && i8 <= i) {
            ahn();
        }
        Calendar calendar = this.cvV;
        if (calendar == null || this.cvW == null) {
            if (this.cvV != null && this.cvW == null) {
                aho();
            } else if (this.cvV == null && this.cvW != null) {
                aho();
            }
        } else if (calendar.getTimeInMillis() <= this.cvW.getTimeInMillis()) {
            aho();
        }
        ahp();
        ahm();
        eA(this.byP);
        this.cvP.setCyclic(this.cvX);
    }

    static final View a(j jVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    private void ahm() {
        boolean[] zArr = this.cvR;
        if (zArr != null) {
            if (zArr.length >= 1) {
                this.cwr.setVisibility(zArr[0] ? 0 : 8);
            }
            boolean[] zArr2 = this.cvR;
            if (zArr2.length >= 2) {
                this.cws.setVisibility(zArr2[1] ? 0 : 8);
            }
            boolean[] zArr3 = this.cvR;
            if (zArr3.length >= 3) {
                this.cwt.setVisibility(zArr3[2] ? 0 : 8);
            }
            boolean[] zArr4 = this.cvR;
            if (zArr4.length >= 4) {
                this.cwu.setVisibility(zArr4[3] ? 0 : 8);
            }
            boolean[] zArr5 = this.cvR;
            if (zArr5.length >= 5) {
                this.cwv.setVisibility(zArr5[4] ? 0 : 8);
            }
            boolean[] zArr6 = this.cvR;
            if (zArr6.length >= 6) {
                this.cww.setVisibility(zArr6[5] ? 0 : 8);
            }
        }
    }

    private void ahn() {
        this.cvP.setStartYear(this.startYear);
        this.cvP.lw(this.endYear);
    }

    private void aho() {
        this.cvP.a(this.cvV, this.cvW);
        if (this.cvV != null && this.cvW != null) {
            Calendar calendar = this.cvU;
            if (calendar == null || calendar.getTimeInMillis() < this.cvV.getTimeInMillis() || this.cvU.getTimeInMillis() > this.cvW.getTimeInMillis()) {
                this.cvU = this.cvV;
                return;
            }
            return;
        }
        Calendar calendar2 = this.cvV;
        if (calendar2 != null) {
            this.cvU = calendar2;
            return;
        }
        Calendar calendar3 = this.cvW;
        if (calendar3 != null) {
            this.cvU = calendar3;
        }
    }

    private void ahp() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = this.cvU;
        if (calendar2 == null) {
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i7 = calendar.get(1);
            int i8 = calendar.get(2);
            int i9 = calendar.get(5);
            int i10 = calendar.get(11);
            int i11 = calendar.get(12);
            i = calendar.get(13);
            i2 = i7;
            i3 = i11;
            i4 = i10;
            i5 = i9;
            i6 = i8;
        } else {
            int i12 = calendar2.get(1);
            int i13 = this.cvU.get(2);
            int i14 = this.cvU.get(5);
            int i15 = this.cvU.get(11);
            int i16 = this.cvU.get(12);
            i = this.cvU.get(13);
            i2 = i12;
            i3 = i16;
            i4 = i15;
            i5 = i14;
            i6 = i13;
        }
        this.cvP.b(i2, i6, i5, i4, i3, i);
    }

    static final void a(j jVar, View view, org.a.a.a aVar) {
        String str = (String) view.getTag();
        if ("submit".equals(str)) {
            jVar.ahk();
        } else if ("cancel".equals(str) && jVar.cvn != null) {
            jVar.cvn.onCancel();
        }
        jVar.dismiss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new l(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    public void ahk() {
        if (this.cvQ != null) {
            try {
                this.cvQ.a(n.cwx.parse(this.cvP.getTime()), this.cvs);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.ximalaya.ting.android.host.view.datepicker.b.a
    public boolean ahj() {
        return this.cwe;
    }
}
