package com.ximalaya.ting.android.framework.view.dialog;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Looper;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.method.ScrollingMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.g.z;
import com.ximalaya.ting.android.framework.view.dialog.a;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public class a<T extends a> extends com.ximalaya.ting.android.firework.dialog.b<T> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private CharSequence byD;
    private String byE;
    private String byF;
    private String byG;
    private int byH;
    private InterfaceC0193a byI;
    private InterfaceC0193a byJ;
    private InterfaceC0193a byK;
    private InterfaceC0193a byL;
    private c byM;
    private boolean byN;
    private DialogInterface.OnKeyListener byO;
    private boolean byP;
    private boolean byQ;
    private boolean byR;
    private boolean byS;
    private boolean byT;
    private boolean byU;
    private AlertDialog byV;
    private View byW;
    private Button byX;
    private Button byY;
    private Button byZ;
    private TextView bza;
    private TextView bzb;
    private DialogInterface.OnDismissListener bzc;
    private Context context;
    private String title;

    /* JADX INFO: renamed from: com.ximalaya.ting.android.framework.view.dialog.a$a, reason: collision with other inner class name */
    public interface InterfaceC0193a {
        void Li();
    }

    public interface c {
        void fP(String str);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("DialogBuilder.java", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 108);
    }

    @SuppressLint({"NewApi"})
    public a(Context context) {
        super(context);
        this.title = "";
        this.byD = "是否确认？";
        this.byE = "确定";
        this.byF = "忽略";
        this.byG = "取消";
        this.byN = true;
        this.byP = true;
        this.byQ = true;
        this.byR = true;
        this.byS = false;
        this.byT = true;
        this.byU = false;
        this.bzc = new DialogInterface.OnDismissListener() { // from class: com.ximalaya.ting.android.framework.view.dialog.a.1
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                z.cV(false);
            }
        };
        if (context == null && (context = BaseApplication.getTopActivity()) == null) {
            return;
        }
        this.context = context;
        this.byV = new AlertDialog.Builder(context).create();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i = com.ximalaya.ting.android.framework.c.i.framework_alert_dialog;
        this.byW = (View) com.ximalaya.a.c.Hm().a(new e(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        View view = this.byW;
        if (view != null) {
            this.bza = (TextView) view.findViewById(com.ximalaya.ting.android.framework.c.g.msg_tv);
            this.bzb = (TextView) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.title_tv);
            this.byX = (Button) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.cancel_btn);
            this.byY = (Button) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.ok_btn);
            this.byZ = (Button) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.neutral_btn);
        }
    }

    static final View a(a aVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar2) {
        return layoutInflater.inflate(i, viewGroup);
    }

    public a fM(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.byS = true;
        }
        this.title = str;
        return this;
    }

    public a cX(boolean z) {
        this.byS = z;
        return this;
    }

    public a Lb() {
        if (this.context != null) {
            this.byU = true;
        }
        return this;
    }

    public a D(CharSequence charSequence) {
        this.byD = charSequence;
        return this;
    }

    public a jz(int i) {
        Context context = this.context;
        if (context != null) {
            this.byD = context.getString(i);
        }
        return this;
    }

    public a fN(String str) {
        this.byE = str;
        return this;
    }

    public a a(String str, InterfaceC0193a interfaceC0193a) {
        this.byE = str;
        this.byI = interfaceC0193a;
        return this;
    }

    public a a(InterfaceC0193a interfaceC0193a) {
        this.byI = interfaceC0193a;
        return this;
    }

    public a a(int i, InterfaceC0193a interfaceC0193a) {
        Context context = this.context;
        if (context != null) {
            this.byE = context.getString(i);
        }
        this.byI = interfaceC0193a;
        return this;
    }

    public a b(String str, InterfaceC0193a interfaceC0193a) {
        this.byF = str;
        this.byK = interfaceC0193a;
        return this;
    }

    public a c(String str, InterfaceC0193a interfaceC0193a) {
        this.byG = str;
        this.byJ = interfaceC0193a;
        return this;
    }

    public a b(int i, InterfaceC0193a interfaceC0193a) {
        Context context = this.context;
        if (context != null) {
            this.byG = context.getString(i);
        }
        this.byJ = interfaceC0193a;
        return this;
    }

    public a b(InterfaceC0193a interfaceC0193a) {
        this.byJ = interfaceC0193a;
        return this;
    }

    public a fO(String str) {
        this.byG = str;
        return this;
    }

    public a jA(int i) {
        TextView textView = this.bza;
        if (textView != null) {
            textView.setGravity(i);
        }
        return this;
    }

    public a cY(boolean z) {
        this.byP = z;
        if (!z) {
            cZ(false);
            da(false);
        }
        return this;
    }

    public a cZ(boolean z) {
        if (!z) {
            this.byR = false;
        }
        this.byQ = z;
        return this;
    }

    public a da(boolean z) {
        this.byR = z;
        return this;
    }

    public a c(InterfaceC0193a interfaceC0193a) {
        this.byL = interfaceC0193a;
        return this;
    }

    public void Lc() {
        eM("dialog_builder_show_warning");
        Lg();
        dc(false);
        dd(false);
        db(true);
        View view = this.byW;
        if (view != null) {
            view.findViewById(com.ximalaya.ting.android.framework.c.g.ok_btn).setBackgroundResource(com.ximalaya.ting.android.framework.c.f.framework_round_bottom_btn_bg_selector);
        }
        jB(0);
    }

    public void Ld() {
        eM("dialog_builder_show_confirm");
        Lg();
        db(true);
        dd(true);
        dc(false);
        jB(1);
    }

    public void Le() {
        eM("dialog_builder_show_multi_button");
        Lg();
        db(true);
        dd(true);
        dc(true);
        jB(2);
    }

    public void Lf() {
        View view = this.byW;
        if (view != null) {
            Button button = (Button) view.findViewById(com.ximalaya.ting.android.framework.c.g.ok_btn);
            if (button != null) {
                button.setOnClickListener(null);
            }
            Button button2 = (Button) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.cancel_btn);
            if (button2 != null) {
                button2.setOnClickListener(null);
            }
            Button button3 = (Button) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.neutral_btn);
            if (button3 != null) {
                button3.setOnClickListener(null);
            }
            this.byO = null;
            ((TextView) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.msg_tv)).setMovementMethod(null);
        }
        AlertDialog alertDialog = this.byV;
        if (alertDialog != null) {
            alertDialog.setOnKeyListener(null);
            if (this.byW.getParent() != null) {
                ((ViewGroup) this.byW.getParent()).removeAllViews();
            }
        }
        this.byI = null;
        this.byJ = null;
        this.byK = null;
        this.byM = null;
        this.byV = null;
        this.byW = null;
        this.byX = null;
        this.byY = null;
        this.byZ = null;
        this.bza = null;
        this.bzb = null;
        z.a(Looper.getMainLooper());
    }

    @SuppressLint({"NewApi"})
    private void Lg() {
        Context context = this.context;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing() || this.byV == null || this.byW == null) {
            return;
        }
        show();
        z.cV(true);
        this.byV.setOnDismissListener(this.bzc);
        if (this.byV.getWindow() != null) {
            this.byV.getWindow().setGravity(17);
            this.byV.getWindow().addFlags(2);
            this.byV.getWindow().setDimAmount(0.5f);
            this.byV.getWindow().setContentView(this.byW);
        }
        this.byV.setCancelable(this.byP);
        this.byV.setCanceledOnTouchOutside(this.byQ);
        if (this.byU) {
            LinearLayout linearLayout = (LinearLayout) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.content_ll);
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            layoutParams.width = -2;
            linearLayout.setLayoutParams(layoutParams);
            this.byU = false;
        }
        DialogInterface.OnKeyListener onKeyListener = this.byO;
        if (onKeyListener != null) {
            this.byV.setOnKeyListener(onKeyListener);
        }
        if (this.byS) {
            ((TextView) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.title_tv)).setText(this.title);
            this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.title_tv).setVisibility(0);
            this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.title_border).setVisibility(0);
        }
        if (this.byM != null) {
            a((TextView) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.msg_tv), this.byD.toString(), this.byM);
        } else {
            ((TextView) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.msg_tv)).setText(this.byD);
        }
        if (this.byN) {
            ((TextView) this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.msg_tv)).setMovementMethod(ScrollingMovementMethod.getInstance());
        }
    }

    @Override // com.ximalaya.ting.android.firework.dialog.b
    public void show() {
        super.show();
    }

    public void setOnDismissListener(final DialogInterface.OnDismissListener onDismissListener) {
        this.bzc = new DialogInterface.OnDismissListener() { // from class: com.ximalaya.ting.android.framework.view.dialog.a.2
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                z.cV(false);
                onDismissListener.onDismiss(dialogInterface);
            }
        };
    }

    private void jB(int i) {
        View view = this.byW;
        if (view == null) {
            return;
        }
        if (i == 0) {
            view.findViewById(com.ximalaya.ting.android.framework.c.g.btn_separator_border_1).setVisibility(8);
            this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.btn_separator_border_2).setVisibility(8);
        } else if (i == 1) {
            view.findViewById(com.ximalaya.ting.android.framework.c.g.btn_separator_border_1).setVisibility(0);
            this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.btn_separator_border_2).setVisibility(8);
        } else if (i == 2) {
            view.findViewById(com.ximalaya.ting.android.framework.c.g.btn_separator_border_1).setVisibility(0);
            this.byW.findViewById(com.ximalaya.ting.android.framework.c.g.btn_separator_border_2).setVisibility(0);
        }
    }

    private void db(boolean z) {
        View view = this.byW;
        if (view == null || this.context == null) {
            return;
        }
        if (z) {
            Button button = (Button) view.findViewById(com.ximalaya.ting.android.framework.c.g.ok_btn);
            button.setText(this.byE);
            int i = this.byH;
            if (i != 0) {
                button.setTextColor(android.support.v4.content.a.m(this.context, i));
            }
            button.setOnClickListener(new AnonymousClass3());
            button.setVisibility(0);
            return;
        }
        view.findViewById(com.ximalaya.ting.android.framework.c.g.ok_btn).setVisibility(8);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.framework.view.dialog.a$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("DialogBuilder.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.framework.view.dialog.DialogBuilder$3", "android.view.View", "v", "", "void"), 617);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            if (a.this.byV != null) {
                a.this.byV.dismiss();
            }
            if (a.this.byI != null) {
                a.this.byI.Li();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new com.ximalaya.ting.android.framework.view.dialog.b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void dc(boolean z) {
        View view = this.byW;
        if (view == null) {
            return;
        }
        if (z) {
            Button button = (Button) view.findViewById(com.ximalaya.ting.android.framework.c.g.neutral_btn);
            button.setText(this.byF);
            button.setOnClickListener(new AnonymousClass4());
            return;
        }
        view.findViewById(com.ximalaya.ting.android.framework.c.g.neutral_btn).setVisibility(8);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.framework.view.dialog.a$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("DialogBuilder.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.framework.view.dialog.DialogBuilder$4", "android.view.View", "v", "", "void"), 645);
        }

        AnonymousClass4() {
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            if (a.this.byV != null) {
                a.this.byV.dismiss();
            }
            if (a.this.byK != null) {
                a.this.byK.Li();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new com.ximalaya.ting.android.framework.view.dialog.c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void dd(boolean z) {
        View view = this.byW;
        if (view == null || this.byV == null) {
            return;
        }
        if (z) {
            Button button = (Button) view.findViewById(com.ximalaya.ting.android.framework.c.g.cancel_btn);
            button.setText(this.byG);
            button.setOnClickListener(new AnonymousClass5());
            button.setVisibility(0);
        } else {
            view.findViewById(com.ximalaya.ting.android.framework.c.g.cancel_btn).setVisibility(8);
        }
        if (this.byQ) {
            if (this.byR && this.byT) {
                this.byV.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.ximalaya.ting.android.framework.view.dialog.a.6
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialogInterface) {
                        if (a.this.byJ != null) {
                            a.this.byJ.Li();
                        }
                    }
                });
            } else {
                this.byV.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.ximalaya.ting.android.framework.view.dialog.a.7
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialogInterface) {
                        if (a.this.byL != null) {
                            a.this.byL.Li();
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.framework.view.dialog.a$5, reason: invalid class name */
    class AnonymousClass5 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("DialogBuilder.java", AnonymousClass5.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.framework.view.dialog.DialogBuilder$5", "android.view.View", "v", "", "void"), 670);
        }

        AnonymousClass5() {
        }

        static final void a(AnonymousClass5 anonymousClass5, View view, org.a.a.a aVar) {
            if (a.this.byV != null) {
                a.this.byV.dismiss();
            }
            if (a.this.byJ != null) {
                a.this.byJ.Li();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public a de(boolean z) {
        this.byT = z;
        return this;
    }

    private static void a(TextView textView, String str, c cVar) {
        textView.setText(Html.fromHtml(str));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        CharSequence text = textView.getText();
        if (text instanceof Spannable) {
            int length = text.length();
            Spannable spannable = (Spannable) textView.getText();
            URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, length, URLSpan.class);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
            spannableStringBuilder.clearSpans();
            for (URLSpan uRLSpan : uRLSpanArr) {
                spannableStringBuilder.setSpan(new b(uRLSpan.getURL(), cVar), spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 34);
            }
            textView.setText(spannableStringBuilder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b extends ClickableSpan {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        private c bzf;
        private String mUrl;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("DialogBuilder.java", b.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.framework.view.dialog.DialogBuilder$MyURLSpan", "android.view.View", "widget", "", "void"), 754);
        }

        b(String str, c cVar) {
            this.mUrl = str;
            this.bzf = cVar;
        }

        static final void a(b bVar, View view, org.a.a.a aVar) {
            c cVar = bVar.bzf;
            if (cVar != null) {
                cVar.fP(bVar.mUrl);
            }
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            boolean z = this instanceof View.OnClickListener;
            if (z) {
                PluginAgent.aspectOf().onClick(aVarA);
            }
            if (z) {
                com.ximalaya.a.f.Hn().b(new f(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }
    }

    public boolean isShowing() {
        AlertDialog alertDialog = this.byV;
        return alertDialog != null && alertDialog.isShowing();
    }

    @Override // com.ximalaya.ting.android.firework.dialog.b
    public void dismiss() {
        super.dismiss();
        AlertDialog alertDialog = this.byV;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    @Override // com.ximalaya.ting.android.firework.dialog.b
    protected Dialog getDialog() {
        return this.byV;
    }

    public void Lh() {
        AlertDialog alertDialog = this.byV;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
    }
}
