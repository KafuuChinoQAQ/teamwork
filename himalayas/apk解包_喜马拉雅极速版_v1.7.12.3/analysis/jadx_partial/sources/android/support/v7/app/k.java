package android.support.v7.app;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class k extends Dialog implements e {
    private f Vc;

    @Override // android.support.v7.app.e
    public void a(android.support.v7.view.b bVar) {
    }

    @Override // android.support.v7.app.e
    public android.support.v7.view.b b(android.support.v7.view.b.a aVar) {
        return null;
    }

    @Override // android.support.v7.app.e
    public void b(android.support.v7.view.b bVar) {
    }

    public k(Context context, int i) {
        super(context, j(context, i));
        jk().onCreate(null);
        jk().jm();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        jk().jl();
        super.onCreate(bundle);
        jk().onCreate(bundle);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        jk().setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        jk().setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        jk().setContentView(view, layoutParams);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i) {
        return (T) jk().findViewById(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        jk().setTitle(charSequence);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        jk().setTitle(getContext().getString(i));
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        jk().addContentView(view, layoutParams);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        jk().onStop();
    }

    public boolean cR(int i) {
        return jk().requestWindowFeature(i);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        jk().invalidateOptionsMenu();
    }

    public f jk() {
        if (this.Vc == null) {
            this.Vc = f.a(this, this);
        }
        return this.Vc;
    }

    private static int j(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.support.v7.a.a.C0028a.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }
}
