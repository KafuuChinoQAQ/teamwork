package com.ximalaya.ting.android.framework.g.a;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.widget.Toast;
import com.ximalaya.ting.android.framework.g.b.h;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends Toast {
    private final Toast bwW;
    private CharSequence bxa;
    private boolean bxb;
    private Context mContext;

    private c(Context context, Toast toast, CharSequence charSequence) {
        super(context);
        this.bxa = "";
        this.bxb = true;
        this.bxb = true;
        this.bwW = toast;
        this.bxa = charSequence;
        this.mContext = context;
    }

    public static c a(Context context, CharSequence charSequence, int i) {
        Toast toastMakeText = Toast.makeText(context, charSequence, i);
        c(toastMakeText.getView(), new b(context, toastMakeText));
        return new c(context, toastMakeText, charSequence);
    }

    public static Toast makeText(Context context, int i, int i2) throws Resources.NotFoundException {
        return a(context, context.getResources().getText(i), i2);
    }

    @Override // android.widget.Toast
    public void show() {
        if (this.bxb) {
            h.b(this.bxa, getDuration());
        } else {
            this.bwW.show();
        }
    }

    @Override // android.widget.Toast
    public void setDuration(int i) {
        this.bwW.setDuration(i);
    }

    @Override // android.widget.Toast
    public void setGravity(int i, int i2, int i3) {
        this.bxb = false;
        this.bwW.setGravity(i, i2, i3);
    }

    @Override // android.widget.Toast
    public void setMargin(float f, float f2) {
        this.bwW.setMargin(f, f2);
    }

    @Override // android.widget.Toast
    public void setText(int i) {
        this.bwW.setText(i);
    }

    @Override // android.widget.Toast
    public void setText(CharSequence charSequence) {
        this.bwW.setText(charSequence);
    }

    @Override // android.widget.Toast
    public void setView(View view) {
        this.bxb = false;
        this.bwW.setView(view);
        c(view, new b(view.getContext(), this));
    }

    @Override // android.widget.Toast
    public float getHorizontalMargin() {
        return this.bwW.getHorizontalMargin();
    }

    @Override // android.widget.Toast
    public float getVerticalMargin() {
        return this.bwW.getVerticalMargin();
    }

    @Override // android.widget.Toast
    public int getDuration() {
        return this.bwW.getDuration();
    }

    @Override // android.widget.Toast
    public int getGravity() {
        return this.bwW.getGravity();
    }

    @Override // android.widget.Toast
    public int getXOffset() {
        return this.bwW.getXOffset();
    }

    @Override // android.widget.Toast
    public int getYOffset() {
        return this.bwW.getYOffset();
    }

    @Override // android.widget.Toast
    public View getView() {
        return this.bwW.getView();
    }

    private static void c(View view, Context context) {
        if (Build.VERSION.SDK_INT == 25) {
            try {
                Field declaredField = View.class.getDeclaredField("mContext");
                declaredField.setAccessible(true);
                declaredField.set(view, context);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
