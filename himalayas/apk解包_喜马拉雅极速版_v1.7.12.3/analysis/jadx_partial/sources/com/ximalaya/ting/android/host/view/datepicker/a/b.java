package com.ximalaya.ting.android.host.view.datepicker.a;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    protected Context context;
    protected LayoutInflater cuX;
    protected int cuY;
    protected int cuZ;
    protected int cva;
    private int textColor;
    private int textSize;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("AbstractWheelTextAdapter.java", b.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 296);
    }

    protected abstract CharSequence ln(int i);

    protected b(Context context) {
        this(context, -1);
    }

    protected b(Context context, int i) {
        this(context, i, 0);
    }

    protected b(Context context, int i, int i2) {
        this.textColor = -15724528;
        this.textSize = 24;
        this.context = context;
        this.cuY = i;
        this.cuZ = i2;
        this.cuX = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // com.ximalaya.ting.android.host.view.datepicker.a.f
    public View a(int i, View view, ViewGroup viewGroup) {
        if (i < 0 || i >= ahf()) {
            return null;
        }
        if (view == null) {
            view = b(this.cuY, viewGroup);
        }
        TextView textViewN = N(view, this.cuZ);
        if (textViewN != null) {
            CharSequence charSequenceLn = ln(i);
            if (charSequenceLn == null) {
                charSequenceLn = "";
            }
            textViewN.setText(charSequenceLn);
            textViewN.setTextSize(this.textSize);
            textViewN.setTextColor(this.textColor);
            if (this.cuY == -1) {
                e(textViewN);
            }
        }
        return view;
    }

    @Override // com.ximalaya.ting.android.host.view.datepicker.a.a, com.ximalaya.ting.android.host.view.datepicker.a.f
    public View b(View view, ViewGroup viewGroup) {
        if (view == null) {
            view = b(this.cva, viewGroup);
        }
        if (this.cva == -1 && (view instanceof TextView)) {
            e((TextView) view);
        }
        return view;
    }

    protected void e(TextView textView) {
        textView.setTextColor(this.textColor);
        textView.setGravity(17);
        textView.setTextSize(this.textSize);
        textView.setLines(1);
        textView.setTypeface(Typeface.SANS_SERIF, 1);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x000b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:9:0x000d A[Catch: ClassCastException -> 0x0009, TRY_LEAVE, TryCatch #0 {ClassCastException -> 0x0009, blocks: (B:3:0x0002, B:5:0x0006, B:9:0x000d), top: B:16:0x0002 }] */
    private TextView N(View view, int i) {
        TextView textView;
        if (i == 0) {
            try {
                if (view instanceof TextView) {
                    textView = (TextView) view;
                } else if (i != 0) {
                    textView = (TextView) view.findViewById(i);
                } else {
                    textView = null;
                }
            } catch (ClassCastException e) {
                com.ximalaya.ting.android.xmutil.d.e("AbstractWheelAdapter", "You must supply a resource ID for a TextView");
                throw new IllegalStateException("AbstractWheelAdapter requires the resource ID to be a TextView", e);
            }
        } else if (i != 0) {
            textView = (TextView) view.findViewById(i);
        } else {
            textView = null;
        }
        return textView;
    }

    static final View a(b bVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    private View b(int i, ViewGroup viewGroup) {
        switch (i) {
            case -1:
                return new TextView(this.context);
            case 0:
                return null;
            default:
                LayoutInflater layoutInflater = this.cuX;
                return (View) com.ximalaya.a.c.Hm().a(new c(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        }
    }
}
