package com.cmcm.cmgame.misc.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cmcm.cmgame.l;
import com.ximalaya.a.c;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes.dex */
public class RefreshNotifyView extends LinearLayout {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2606b;
    private String c;
    private ImageView d;
    private TextView e;
    private Button f;

    public interface a {
        void a();
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("RefreshNotifyView.java", RefreshNotifyView.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 52);
    }

    public RefreshNotifyView(Context context) {
        this(context, null);
    }

    public RefreshNotifyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RefreshNotifyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2605a = 0;
        a(context, attributeSet);
        a(context);
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.h.CmgameSdkRefreshNotifyView);
        this.f2605a = typedArrayObtainStyledAttributes.getResourceId(l.h.CmgameSdkRefreshNotifyView_cmgame_sdk_refresh_image, this.f2605a);
        this.f2606b = typedArrayObtainStyledAttributes.getString(l.h.CmgameSdkRefreshNotifyView_cmgame_sdk_refresh_text);
        this.c = typedArrayObtainStyledAttributes.getString(l.h.CmgameSdkRefreshNotifyView_cmgame_sdk_refresh_btn_text);
        typedArrayObtainStyledAttributes.recycle();
    }

    static final View a(RefreshNotifyView refreshNotifyView, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    private void a(Context context) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i = l.e.cmgame_sdk_refresh_notify_view;
        View view = (View) c.Hm().a(new b(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), this, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(i), this)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.d = (ImageView) view.findViewById(l.d.refresh_notify_image);
        this.e = (TextView) view.findViewById(l.d.refresh_notify_text);
        this.f = (Button) view.findViewById(l.d.refresh_notify_btn);
        int i2 = this.f2605a;
        if (i2 != 0) {
            this.d.setImageResource(i2);
        }
        if (!TextUtils.isEmpty(this.f2606b)) {
            this.e.setText(this.f2606b);
        }
        if (TextUtils.isEmpty(this.c)) {
            return;
        }
        this.f.setText(this.c);
    }

    public void setRefreshImage(int i) {
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }

    public void setRefreshText(int i) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(i);
        }
    }

    public void setRefreshText(String str) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setRefreshBtnText(int i) {
        Button button = this.f;
        if (button != null) {
            button.setText(i);
        }
    }

    public void setRefreshBtnText(String str) {
        Button button = this.f;
        if (button != null) {
            button.setText(str);
        }
    }

    public void a(boolean z) {
        int i = z ? 0 : 4;
        Button button = this.f;
        if (button != null) {
            button.setVisibility(i);
        }
    }

    /* JADX INFO: renamed from: com.cmcm.cmgame.misc.view.RefreshNotifyView$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ a aOY;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("RefreshNotifyView.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.cmcm.cmgame.misc.view.RefreshNotifyView$1", "android.view.View", "arg0", "", "void"), 113);
        }

        AnonymousClass1(a aVar) {
            this.aOY = aVar;
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            a aVar2 = anonymousClass1.aOY;
            if (aVar2 != null) {
                aVar2.a();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new com.cmcm.cmgame.misc.view.a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public void setOnRefreshClick(a aVar) {
        Button button = this.f;
        if (button != null) {
            button.setOnClickListener(new AnonymousClass1(aVar));
        }
    }
}
