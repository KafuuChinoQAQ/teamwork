package android.support.v7.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.support.v7.widget.MenuPopupWindow;
import android.support.v7.widget.ak;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class f extends o implements r, View.OnKeyListener, PopupWindow.OnDismissListener {
    private boolean Uo;
    private final int aaP;
    private final int aaQ;
    private final int aaR;
    private final boolean aaS;
    final Handler aaT;
    View abb;
    private boolean abd;
    private boolean abe;
    private int abf;
    private int abg;
    private r.a abi;
    private ViewTreeObserver abj;
    private PopupWindow.OnDismissListener abk;
    boolean abl;
    private final Context mContext;
    private View ps;
    private final List<j> aaU = new ArrayList();
    final List<a> aaV = new ArrayList();
    private final ViewTreeObserver.OnGlobalLayoutListener aaW = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: android.support.v7.view.menu.f.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!f.this.isShowing() || f.this.aaV.size() <= 0 || f.this.aaV.get(0).abr.isModal()) {
                return;
            }
            View view = f.this.abb;
            if (view == null || !view.isShown()) {
                f.this.dismiss();
                return;
            }
            Iterator<a> it = f.this.aaV.iterator();
            while (it.hasNext()) {
                it.next().abr.show();
            }
        }
    };
    private final View.OnAttachStateChangeListener aaX = new View.OnAttachStateChangeListener() { // from class: android.support.v7.view.menu.f.2
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (f.this.abj != null) {
                if (!f.this.abj.isAlive()) {
                    f.this.abj = view.getViewTreeObserver();
                }
                f.this.abj.removeGlobalOnLayoutListener(f.this.aaW);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };
    private final ak aaY = new ak() { // from class: android.support.v7.view.menu.f.3
        @Override // android.support.v7.widget.ak
        public void b(j jVar, MenuItem menuItem) {
            f.this.aaT.removeCallbacksAndMessages(jVar);
        }

        @Override // android.support.v7.widget.ak
        public void c(final j jVar, final MenuItem menuItem) {
            f.this.aaT.removeCallbacksAndMessages(null);
            int size = f.this.aaV.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (jVar == f.this.aaV.get(i).Wo) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            final a aVar = i2 < f.this.aaV.size() ? f.this.aaV.get(i2) : null;
            f.this.aaT.postAtTime(new Runnable() { // from class: android.support.v7.view.menu.f.3.1
                @Override // java.lang.Runnable
                public void run() {
                    if (aVar != null) {
                        f.this.abl = true;
                        aVar.Wo.ar(false);
                        f.this.abl = false;
                    }
                    if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                        jVar.a(menuItem, 4);
                    }
                }
            }, jVar, SystemClock.uptimeMillis() + 200);
        }
    };
    private int aaZ = 0;
    private int aba = 0;
    private boolean abh = false;
    private int abc = lg();

    @Override // android.support.v7.view.menu.r
    public boolean bY() {
        return false;
    }

    @Override // android.support.v7.view.menu.o
    protected boolean lh() {
        return false;
    }

    @Override // android.support.v7.view.menu.r
    public void onRestoreInstanceState(Parcelable parcelable) {
    }

    @Override // android.support.v7.view.menu.r
    public Parcelable onSaveInstanceState() {
        return null;
    }

    public f(Context context, View view, int i, int i2, boolean z) {
        this.mContext = context;
        this.ps = view;
        this.aaQ = i;
        this.aaR = i2;
        this.aaS = z;
        Resources resources = context.getResources();
        this.aaP = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(android.support.v7.a.a.d.abc_config_prefDialogWidth));
        this.aaT = new Handler();
    }

    @Override // android.support.v7.view.menu.o
    public void setForceShowIcon(boolean z) {
        this.abh = z;
    }

    private MenuPopupWindow lf() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.mContext, null, this.aaQ, this.aaR);
        menuPopupWindow.setHoverListener(this.aaY);
        menuPopupWindow.setOnItemClickListener(this);
        menuPopupWindow.setOnDismissListener(this);
        menuPopupWindow.setAnchorView(this.ps);
        menuPopupWindow.setDropDownGravity(this.aba);
        menuPopupWindow.setModal(true);
        menuPopupWindow.setInputMethodMode(2);
        return menuPopupWindow;
    }

    @Override // android.support.v7.view.menu.v
    public void show() {
        if (isShowing()) {
            return;
        }
        Iterator<j> it = this.aaU.iterator();
        while (it.hasNext()) {
            g(it.next());
        }
        this.aaU.clear();
        this.abb = this.ps;
        if (this.abb != null) {
            boolean z = this.abj == null;
            this.abj = this.abb.getViewTreeObserver();
            if (z) {
                this.abj.addOnGlobalLayoutListener(this.aaW);
            }
            this.abb.addOnAttachStateChangeListener(this.aaX);
        }
    }

    @Override // android.support.v7.view.menu.v
    public void dismiss() {
        int size = this.aaV.size();
        if (size > 0) {
            a[] aVarArr = (a[]) this.aaV.toArray(new a[size]);
            for (int i = size - 1; i >= 0; i--) {
                a aVar = aVarArr[i];
                if (aVar.abr.isShowing()) {
                    aVar.abr.dismiss();
                }
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    private int lg() {
        return android.support.v4.view.t.al(this.ps) == 1 ? 0 : 1;
    }

    private int df(int i) {
        List<a> list = this.aaV;
        ListView listView = list.get(list.size() - 1).getListView();
        int[] iArr = new int[2];
        listView.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.abb.getWindowVisibleDisplayFrame(rect);
        if (this.abc == 1) {
            return (iArr[0] + listView.getWidth()) + i > rect.right ? 0 : 1;
        }
        return iArr[0] - i < 0 ? 1 : 0;
    }

    @Override // android.support.v7.view.menu.o
    public void f(j jVar) {
        jVar.a(this, this.mContext);
        if (isShowing()) {
            g(jVar);
        } else {
            this.aaU.add(jVar);
        }
    }

    private void g(j jVar) {
        a aVar;
        View viewA;
        int i;
        int i2;
        int width;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        MenuAdapter menuAdapter = new MenuAdapter(jVar, layoutInflaterFrom, this.aaS);
        if (!isShowing() && this.abh) {
            menuAdapter.setForceShowIcon(true);
        } else if (isShowing()) {
            menuAdapter.setForceShowIcon(o.i(jVar));
        }
        int iA = a(menuAdapter, null, this.mContext, this.aaP);
        MenuPopupWindow menuPopupWindowLf = lf();
        menuPopupWindowLf.setAdapter(menuAdapter);
        menuPopupWindowLf.setContentWidth(iA);
        menuPopupWindowLf.setDropDownGravity(this.aba);
        if (this.aaV.size() > 0) {
            List<a> list = this.aaV;
            aVar = list.get(list.size() - 1);
            viewA = a(aVar, jVar);
        } else {
            aVar = null;
            viewA = null;
        }
        if (viewA != null) {
            menuPopupWindowLf.setTouchModal(false);
            menuPopupWindowLf.aD(null);
            int iDf = df(iA);
            boolean z = iDf == 1;
            this.abc = iDf;
            if (Build.VERSION.SDK_INT >= 26) {
                menuPopupWindowLf.setAnchorView(viewA);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.ps.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewA.getLocationOnScreen(iArr2);
                if ((this.aba & 7) == 5) {
                    iArr[0] = iArr[0] + this.ps.getWidth();
                    iArr2[0] = iArr2[0] + viewA.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.aba & 5) == 5) {
                width = z ? i + iA : i - viewA.getWidth();
            } else {
                width = z ? i + viewA.getWidth() : i - iA;
            }
            menuPopupWindowLf.setHorizontalOffset(width);
            menuPopupWindowLf.setOverlapAnchor(true);
            menuPopupWindowLf.setVerticalOffset(i2);
        } else {
            if (this.abd) {
                menuPopupWindowLf.setHorizontalOffset(this.abf);
            }
            if (this.abe) {
                menuPopupWindowLf.setVerticalOffset(this.abg);
            }
            menuPopupWindowLf.setEpicenterBounds(getEpicenterBounds());
        }
        this.aaV.add(new a(menuPopupWindowLf, jVar, this.abc));
        menuPopupWindowLf.show();
        ListView listView = menuPopupWindowLf.getListView();
        listView.setOnKeyListener(this);
        if (aVar == null && this.Uo && jVar.lx() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(android.support.v7.a.a.g.abc_popup_menu_header_item_layout, (ViewGroup) listView, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(jVar.lx());
            listView.addHeaderView(frameLayout, null, false);
            menuPopupWindowLf.show();
        }
    }

    private MenuItem a(j jVar, j jVar2) {
        int size = jVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = jVar.getItem(i);
            if (item.hasSubMenu() && jVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View a(a aVar, j jVar) {
        MenuAdapter menuAdapter;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemA = a(aVar.Wo, jVar);
        if (menuItemA == null) {
            return null;
        }
        ListView listView = aVar.getListView();
        ListAdapter adapter = listView.getAdapter();
        int i = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            menuAdapter = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
        } else {
            menuAdapter = (MenuAdapter) adapter;
            headersCount = 0;
        }
        int count = menuAdapter.getCount();
        while (true) {
            if (i >= count) {
                i = -1;
                break;
            }
            if (menuItemA == menuAdapter.getItem(i)) {
                break;
            }
            i++;
        }
        if (i != -1 && (firstVisiblePosition = (i + headersCount) - listView.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listView.getChildCount()) {
            return listView.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    @Override // android.support.v7.view.menu.v
    public boolean isShowing() {
        return this.aaV.size() > 0 && this.aaV.get(0).abr.isShowing();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        a aVar;
        int size = this.aaV.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                aVar = null;
                break;
            }
            aVar = this.aaV.get(i);
            if (!aVar.abr.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (aVar != null) {
            aVar.Wo.ar(false);
        }
    }

    @Override // android.support.v7.view.menu.r
    public void o(boolean z) {
        Iterator<a> it = this.aaV.iterator();
        while (it.hasNext()) {
            a(it.next().getListView().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // android.support.v7.view.menu.r
    public void a(r.a aVar) {
        this.abi = aVar;
    }

    @Override // android.support.v7.view.menu.r
    public boolean a(x xVar) {
        for (a aVar : this.aaV) {
            if (xVar == aVar.Wo) {
                aVar.getListView().requestFocus();
                return true;
            }
        }
        if (!xVar.hasVisibleItems()) {
            return false;
        }
        f(xVar);
        r.a aVar2 = this.abi;
        if (aVar2 != null) {
            aVar2.d(xVar);
        }
        return true;
    }

    private int h(j jVar) {
        int size = this.aaV.size();
        for (int i = 0; i < size; i++) {
            if (jVar == this.aaV.get(i).Wo) {
                return i;
            }
        }
        return -1;
    }

    @Override // android.support.v7.view.menu.r
    public void a(j jVar, boolean z) {
        int iH = h(jVar);
        if (iH < 0) {
            return;
        }
        int i = iH + 1;
        if (i < this.aaV.size()) {
            this.aaV.get(i).Wo.ar(false);
        }
        a aVarRemove = this.aaV.remove(iH);
        aVarRemove.Wo.b(this);
        if (this.abl) {
            aVarRemove.abr.aE((Object) null);
            aVarRemove.abr.setAnimationStyle(0);
        }
        aVarRemove.abr.dismiss();
        int size = this.aaV.size();
        if (size > 0) {
            this.abc = this.aaV.get(size - 1).position;
        } else {
            this.abc = lg();
        }
        if (size != 0) {
            if (z) {
                this.aaV.get(0).Wo.ar(false);
                return;
            }
            return;
        }
        dismiss();
        r.a aVar = this.abi;
        if (aVar != null) {
            aVar.a(jVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.abj;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.abj.removeGlobalOnLayoutListener(this.aaW);
            }
            this.abj = null;
        }
        this.abb.removeOnAttachStateChangeListener(this.aaX);
        this.abk.onDismiss();
    }

    @Override // android.support.v7.view.menu.o
    public void setGravity(int i) {
        if (this.aaZ != i) {
            this.aaZ = i;
            this.aba = android.support.v4.view.c.getAbsoluteGravity(i, android.support.v4.view.t.al(this.ps));
        }
    }

    @Override // android.support.v7.view.menu.o
    public void setAnchorView(View view) {
        if (this.ps != view) {
            this.ps = view;
            this.aba = android.support.v4.view.c.getAbsoluteGravity(this.aaZ, android.support.v4.view.t.al(this.ps));
        }
    }

    @Override // android.support.v7.view.menu.o
    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.abk = onDismissListener;
    }

    @Override // android.support.v7.view.menu.v
    public ListView getListView() {
        if (this.aaV.isEmpty()) {
            return null;
        }
        List<a> list = this.aaV;
        return list.get(list.size() - 1).getListView();
    }

    @Override // android.support.v7.view.menu.o
    public void setHorizontalOffset(int i) {
        this.abd = true;
        this.abf = i;
    }

    @Override // android.support.v7.view.menu.o
    public void setVerticalOffset(int i) {
        this.abe = true;
        this.abg = i;
    }

    @Override // android.support.v7.view.menu.o
    public void ao(boolean z) {
        this.Uo = z;
    }

    private static class a {
        public final j Wo;
        public final MenuPopupWindow abr;
        public final int position;

        public a(MenuPopupWindow menuPopupWindow, j jVar, int i) {
            this.abr = menuPopupWindow;
            this.Wo = jVar;
            this.position = i;
        }

        public ListView getListView() {
            return this.abr.getListView();
        }
    }
}
