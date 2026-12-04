package android.support.v7.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v7.view.menu.ListMenuItemView;
import android.support.v7.view.menu.MenuAdapter;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class MenuPopupWindow extends ListPopupWindow implements ak {
    private static Method alo;
    private ak alp;

    static {
        try {
            alo = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public MenuPopupWindow(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // android.support.v7.widget.ListPopupWindow
    ae g(Context context, boolean z) {
        MenuDropDownListView menuDropDownListView = new MenuDropDownListView(context, z);
        menuDropDownListView.setHoverListener(this);
        return menuDropDownListView;
    }

    public void aD(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.alm.setEnterTransition((Transition) obj);
        }
    }

    public void aE(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.alm.setExitTransition((Transition) obj);
        }
    }

    public void setHoverListener(ak akVar) {
        this.alp = akVar;
    }

    public void setTouchModal(boolean z) {
        Method method = alo;
        if (method != null) {
            try {
                method.invoke(this.alm, Boolean.valueOf(z));
            } catch (Exception unused) {
                Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
            }
        }
    }

    @Override // android.support.v7.widget.ak
    public void c(android.support.v7.view.menu.j jVar, MenuItem menuItem) {
        ak akVar = this.alp;
        if (akVar != null) {
            akVar.c(jVar, menuItem);
        }
    }

    @Override // android.support.v7.widget.ak
    public void b(android.support.v7.view.menu.j jVar, MenuItem menuItem) {
        ak akVar = this.alp;
        if (akVar != null) {
            akVar.b(jVar, menuItem);
        }
    }

    public static class MenuDropDownListView extends ae {
        private ak alp;
        final int alq;
        final int alr;
        private MenuItem als;

        @Override // android.support.v7.widget.ae
        public /* bridge */ /* synthetic */ int c(int i, int i2, int i3, int i4, int i5) {
            return super.c(i, i2, i3, i4, i5);
        }

        @Override // android.support.v7.widget.ae
        public /* bridge */ /* synthetic */ boolean f(MotionEvent motionEvent, int i) {
            return super.f(motionEvent, i);
        }

        @Override // android.support.v7.widget.ae, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // android.support.v7.widget.ae, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // android.support.v7.widget.ae, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // android.support.v7.widget.ae, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // android.support.v7.widget.ae, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        @Override // android.support.v7.widget.ae, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }

        public MenuDropDownListView(Context context, boolean z) {
            super(context, z);
            Configuration configuration = context.getResources().getConfiguration();
            if (Build.VERSION.SDK_INT >= 17 && 1 == configuration.getLayoutDirection()) {
                this.alq = 21;
                this.alr = 22;
            } else {
                this.alq = 22;
                this.alr = 21;
            }
        }

        public void setHoverListener(ak akVar) {
            this.alp = akVar;
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i == this.alq) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView != null && i == this.alr) {
                setSelection(-1);
                ((MenuAdapter) getAdapter()).lm().ar(false);
                return true;
            }
            return super.onKeyDown(i, keyEvent);
        }

        @Override // android.support.v7.widget.ae, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            int headersCount;
            MenuAdapter menuAdapter;
            int iPointToPosition;
            int i;
            if (this.alp != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    menuAdapter = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
                } else {
                    headersCount = 0;
                    menuAdapter = (MenuAdapter) adapter;
                }
                android.support.v7.view.menu.l item = null;
                if (motionEvent.getAction() != 10 && (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i = iPointToPosition - headersCount) >= 0 && i < menuAdapter.getCount()) {
                    item = menuAdapter.getItem(i);
                }
                MenuItem menuItem = this.als;
                if (menuItem != item) {
                    android.support.v7.view.menu.j jVarLm = menuAdapter.lm();
                    if (menuItem != null) {
                        this.alp.b(jVarLm, menuItem);
                    }
                    this.als = item;
                    if (item != null) {
                        this.alp.c(jVarLm, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }
    }
}
