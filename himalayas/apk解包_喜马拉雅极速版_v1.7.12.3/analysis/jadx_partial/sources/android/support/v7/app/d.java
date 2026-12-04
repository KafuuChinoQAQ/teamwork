package android.support.v7.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;

/* JADX INFO: loaded from: classes.dex */
public class d extends k implements DialogInterface {
    final AlertController Va;

    protected d(Context context, int i) {
        super(context, o(context, i));
        this.Va = new AlertController(getContext(), this, getWindow());
    }

    static int o(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.support.v7.a.a.C0028a.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // android.support.v7.app.k, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.Va.setTitle(charSequence);
    }

    @Override // android.support.v7.app.k, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.Va.jd();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.Va.onKeyDown(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (this.Va.onKeyUp(i, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    public static class a {
        private final int BL;
        private final AlertController.a Vb;

        public a(Context context) {
            this(context, d.o(context, 0));
        }

        public a(Context context, int i) {
            this.Vb = new AlertController.a(new ContextThemeWrapper(context, d.o(context, i)));
            this.BL = i;
        }

        public Context getContext() {
            return this.Vb.mContext;
        }

        public a o(CharSequence charSequence) {
            this.Vb.mTitle = charSequence;
            return this;
        }

        public a bu(View view) {
            this.Vb.Ug = view;
            return this;
        }

        public a o(Drawable drawable) {
            this.Vb.rt = drawable;
            return this;
        }

        public a a(DialogInterface.OnKeyListener onKeyListener) {
            this.Vb.UG = onKeyListener;
            return this;
        }

        public a a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.a aVar = this.Vb;
            aVar.EZ = listAdapter;
            aVar.UI = onClickListener;
            return this;
        }

        public d jg() {
            d dVar = new d(this.Vb.mContext, this.BL);
            this.Vb.a(dVar.Va);
            dVar.setCancelable(this.Vb.mY);
            if (this.Vb.mY) {
                dVar.setCanceledOnTouchOutside(true);
            }
            dVar.setOnCancelListener(this.Vb.UE);
            dVar.setOnDismissListener(this.Vb.UF);
            if (this.Vb.UG != null) {
                dVar.setOnKeyListener(this.Vb.UG);
            }
            return dVar;
        }
    }
}
