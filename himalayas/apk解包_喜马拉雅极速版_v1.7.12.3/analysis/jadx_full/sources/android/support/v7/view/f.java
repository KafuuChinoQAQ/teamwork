package android.support.v7.view;

import android.content.Context;
import android.support.v4.f.m;
import android.support.v7.view.menu.t;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class f extends ActionMode {
    final b Zo;
    final Context mContext;

    public f(Context context, b bVar) {
        this.mContext = context;
        this.Zo = bVar;
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.Zo.getTag();
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.Zo.setTag(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.Zo.setTitle(charSequence);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.Zo.setSubtitle(charSequence);
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.Zo.invalidate();
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.Zo.finish();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return t.a(this.mContext, (android.support.v4.b.a.a) this.Zo.getMenu());
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.Zo.getTitle();
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.Zo.setTitle(i);
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.Zo.getSubtitle();
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.Zo.setSubtitle(i);
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.Zo.getCustomView();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.Zo.setCustomView(view);
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.Zo.getMenuInflater();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.Zo.getTitleOptionalHint();
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.Zo.setTitleOptionalHint(z);
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.Zo.isTitleOptional();
    }

    public static class a implements b.a {
        final ActionMode.Callback Zp;
        final ArrayList<f> Zq = new ArrayList<>();
        final m<Menu, Menu> Zr = new m<>();
        final Context mContext;

        public a(Context context, ActionMode.Callback callback) {
            this.mContext = context;
            this.Zp = callback;
        }

        @Override // android.support.v7.view.b.a
        public boolean a(b bVar, Menu menu) {
            return this.Zp.onCreateActionMode(d(bVar), d(menu));
        }

        @Override // android.support.v7.view.b.a
        public boolean b(b bVar, Menu menu) {
            return this.Zp.onPrepareActionMode(d(bVar), d(menu));
        }

        @Override // android.support.v7.view.b.a
        public boolean a(b bVar, MenuItem menuItem) {
            return this.Zp.onActionItemClicked(d(bVar), t.a(this.mContext, (android.support.v4.b.a.b) menuItem));
        }

        @Override // android.support.v7.view.b.a
        public void c(b bVar) {
            this.Zp.onDestroyActionMode(d(bVar));
        }

        private Menu d(Menu menu) {
            Menu menu2 = this.Zr.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            Menu menuA = t.a(this.mContext, (android.support.v4.b.a.a) menu);
            this.Zr.put(menu, menuA);
            return menuA;
        }

        public ActionMode d(b bVar) {
            int size = this.Zq.size();
            for (int i = 0; i < size; i++) {
                f fVar = this.Zq.get(i);
                if (fVar != null && fVar.Zo == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.mContext, bVar);
            this.Zq.add(fVar2);
            return fVar2;
        }
    }
}
