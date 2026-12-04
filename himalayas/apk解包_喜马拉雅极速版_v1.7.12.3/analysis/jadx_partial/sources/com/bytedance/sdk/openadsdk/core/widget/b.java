package com.bytedance.sdk.openadsdk.core.widget;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class b extends AlertDialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f1922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f1923b;
    private Button c;
    private Button d;
    private Context e;
    private String f;
    private String g;
    private String h;
    private String i;
    private Drawable j;
    private a k;

    public interface a {
        void a(Dialog dialog);

        void b(Dialog dialog);
    }

    public b(Context context) {
        super(context, ab.g(context, "tt_custom_dialog"));
        this.e = context;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(ab.f(this.e, "tt_install_dialog_layout"));
        setCanceledOnTouchOutside(true);
        a();
    }

    private void a() {
        this.f1922a = (TextView) findViewById(ab.e(this.e, "tt_install_title"));
        this.f1923b = (TextView) findViewById(ab.e(this.e, "tt_install_content"));
        this.c = (Button) findViewById(ab.e(this.e, "tt_install_btn_yes"));
        this.d = (Button) findViewById(ab.e(this.e, "tt_install_btn_no"));
        this.c.setOnClickListener(new AnonymousClass1());
        this.d.setOnClickListener(new AnonymousClass2());
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.b$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.b$1$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass1.onClick_aroundBody0((AnonymousClass1) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("InstallDialog.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.core.widget.b$1", "android.view.View", "arg0", "", "void"), 71);
        }

        AnonymousClass1() {
        }

        static final void onClick_aroundBody0(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            b.this.dismiss();
            if (b.this.k != null) {
                b.this.k.a(b.this);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.b$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.b$2$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass2.onClick_aroundBody0((AnonymousClass2) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("InstallDialog.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.core.widget.b$2", "android.view.View", "arg0", "", "void"), 80);
        }

        AnonymousClass2() {
        }

        static final void onClick_aroundBody0(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            b.this.dismiss();
            if (b.this.k != null) {
                b.this.k.b(b.this);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        b();
    }

    private void b() {
        TextView textView = this.f1922a;
        if (textView != null) {
            textView.setText(this.f);
            Drawable drawable = this.j;
            if (drawable != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = this.j.getIntrinsicHeight();
                int iC = ai.c(this.e, 45.0f);
                if (intrinsicWidth > iC || intrinsicWidth < iC) {
                    intrinsicWidth = iC;
                }
                if (intrinsicHeight > iC || intrinsicHeight < iC) {
                    intrinsicHeight = iC;
                }
                this.j.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                this.f1922a.setCompoundDrawables(this.j, null, null, null);
                this.f1922a.setCompoundDrawablePadding(ai.c(this.e, 10.0f));
            }
        }
        TextView textView2 = this.f1923b;
        if (textView2 != null) {
            textView2.setText(this.g);
        }
        Button button = this.c;
        if (button != null) {
            button.setText(this.h);
        }
        Button button2 = this.d;
        if (button2 != null) {
            button2.setText(this.i);
        }
    }

    public b a(String str) {
        this.f = str;
        return this;
    }

    public b b(String str) {
        this.g = str;
        return this;
    }

    public b c(String str) {
        this.h = str;
        return this;
    }

    public b d(String str) {
        this.i = str;
        return this;
    }

    public b a(Drawable drawable) {
        this.j = drawable;
        return this;
    }

    public b a(a aVar) {
        this.k = aVar;
        return this;
    }

    public b a(DialogInterface.OnCancelListener onCancelListener) {
        setOnCancelListener(onCancelListener);
        return this;
    }
}
