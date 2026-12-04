package android.support.v7.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class j implements android.support.v4.b.a.a {
    private static final int[] abL = {1, 4, 5, 3, 2, 0};
    private final Resources PF;
    private boolean abM;
    private boolean abN;
    private a abO;
    private ContextMenu.ContextMenuInfo abV;
    CharSequence abW;
    Drawable abX;
    View abY;
    private l acg;
    private boolean ach;
    private final Context mContext;
    private int abU = 0;
    private boolean abZ = false;
    private boolean aca = false;
    private boolean acb = false;
    private boolean acc = false;
    private boolean acd = false;
    private ArrayList<l> ace = new ArrayList<>();
    private CopyOnWriteArrayList<WeakReference<r>> acf = new CopyOnWriteArrayList<>();
    private ArrayList<l> lj = new ArrayList<>();
    private ArrayList<l> abP = new ArrayList<>();
    private boolean abQ = true;
    private ArrayList<l> abR = new ArrayList<>();
    private ArrayList<l> abS = new ArrayList<>();
    private boolean abT = true;

    public interface a {
        boolean a(j jVar, MenuItem menuItem);

        void b(j jVar);
    }

    public interface b {
        boolean b(l lVar);
    }

    public j lA() {
        return this;
    }

    protected String ln() {
        return "android:menu:actionviewstates";
    }

    public j(Context context) {
        this.mContext = context;
        this.PF = context.getResources();
        aq(true);
    }

    public j dh(int i) {
        this.abU = i;
        return this;
    }

    public void a(r rVar) {
        a(rVar, this.mContext);
    }

    public void a(r rVar, Context context) {
        this.acf.add(new WeakReference<>(rVar));
        rVar.a(context, this);
        this.abT = true;
    }

    public void b(r rVar) {
        for (WeakReference<r> weakReference : this.acf) {
            r rVar2 = weakReference.get();
            if (rVar2 == null || rVar2 == rVar) {
                this.acf.remove(weakReference);
            }
        }
    }

    private void ap(boolean z) {
        if (this.acf.isEmpty()) {
            return;
        }
        lr();
        for (WeakReference<r> weakReference : this.acf) {
            r rVar = weakReference.get();
            if (rVar == null) {
                this.acf.remove(weakReference);
            } else {
                rVar.o(z);
            }
        }
        ls();
    }

    private boolean a(x xVar, r rVar) {
        if (this.acf.isEmpty()) {
            return false;
        }
        boolean zA = rVar != null ? rVar.a(xVar) : false;
        for (WeakReference<r> weakReference : this.acf) {
            r rVar2 = weakReference.get();
            if (rVar2 == null) {
                this.acf.remove(weakReference);
            } else if (!zA) {
                zA = rVar2.a(xVar);
            }
        }
        return zA;
    }

    private void dispatchSaveInstanceState(Bundle bundle) {
        Parcelable parcelableOnSaveInstanceState;
        if (this.acf.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference<r> weakReference : this.acf) {
            r rVar = weakReference.get();
            if (rVar == null) {
                this.acf.remove(weakReference);
            } else {
                int id = rVar.getId();
                if (id > 0 && (parcelableOnSaveInstanceState = rVar.onSaveInstanceState()) != null) {
                    sparseArray.put(id, parcelableOnSaveInstanceState);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    private void dispatchRestoreInstanceState(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || this.acf.isEmpty()) {
            return;
        }
        for (WeakReference<r> weakReference : this.acf) {
            r rVar = weakReference.get();
            if (rVar == null) {
                this.acf.remove(weakReference);
            } else {
                int id = rVar.getId();
                if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                    rVar.onRestoreInstanceState(parcelable);
                }
            }
        }
    }

    public void q(Bundle bundle) {
        dispatchSaveInstanceState(bundle);
    }

    public void r(Bundle bundle) {
        dispatchRestoreInstanceState(bundle);
    }

    public void s(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((x) item.getSubMenu()).s(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(ln(), sparseArray);
        }
    }

    public void t(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(ln());
        int size = size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((x) item.getSubMenu()).t(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public void a(a aVar) {
        this.abO = aVar;
    }

    protected MenuItem a(int i, int i2, int i3, CharSequence charSequence) {
        int iDk = dk(i3);
        l lVarA = a(i, i2, i3, iDk, charSequence, this.abU);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.abV;
        if (contextMenuInfo != null) {
            lVarA.a(contextMenuInfo);
        }
        ArrayList<l> arrayList = this.lj;
        arrayList.add(c(arrayList, iDk), lVarA);
        q(true);
        return lVarA;
    }

    private l a(int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        return new l(this, i, i2, i3, i4, charSequence, i5);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return a(0, 0, 0, this.PF.getString(i));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return a(i, i2, i3, this.PF.getString(i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.PF.getString(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        l lVar = (l) a(i, i2, i3, charSequence);
        x xVar = new x(this.mContext, this, lVar);
        lVar.b(xVar);
        return xVar;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.PF.getString(i4));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        PackageManager packageManager = this.mContext.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i5 = 0; i5 < size; i5++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i5);
            Intent intent2 = new Intent(resolveInfo.specificIndex < 0 ? intent : intentArr[resolveInfo.specificIndex]);
            intent2.setComponent(new ComponentName(resolveInfo.activityInfo.applicationInfo.packageName, resolveInfo.activityInfo.name));
            MenuItem intent3 = add(i, i2, i3, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && resolveInfo.specificIndex >= 0) {
                menuItemArr[resolveInfo.specificIndex] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        p(di(i), true);
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int iDj = dj(i);
        if (iDj >= 0) {
            int size = this.lj.size() - iDj;
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (i2 >= size || this.lj.get(iDj).getGroupId() != i) {
                    break;
                }
                p(iDj, false);
                i2 = i3;
            }
            q(true);
        }
    }

    private void p(int i, boolean z) {
        if (i < 0 || i >= this.lj.size()) {
            return;
        }
        this.lj.remove(i);
        if (z) {
            q(true);
        }
    }

    @Override // android.view.Menu
    public void clear() {
        l lVar = this.acg;
        if (lVar != null) {
            f(lVar);
        }
        this.lj.clear();
        q(true);
    }

    void g(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.lj.size();
        lr();
        for (int i = 0; i < size; i++) {
            l lVar = this.lj.get(i);
            if (lVar.getGroupId() == groupId && lVar.lH() && lVar.isCheckable()) {
                lVar.au(lVar == menuItem);
            }
        }
        ls();
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.lj.size();
        for (int i2 = 0; i2 < size; i2++) {
            l lVar = this.lj.get(i2);
            if (lVar.getGroupId() == i) {
                lVar.at(z2);
                lVar.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        int size = this.lj.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            l lVar = this.lj.get(i2);
            if (lVar.getGroupId() == i && lVar.av(z)) {
                z2 = true;
            }
        }
        if (z2) {
            q(true);
        }
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        int size = this.lj.size();
        for (int i2 = 0; i2 < size; i2++) {
            l lVar = this.lj.get(i2);
            if (lVar.getGroupId() == i) {
                lVar.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.ach) {
            return true;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.lj.get(i).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            l lVar = this.lj.get(i2);
            if (lVar.getItemId() == i) {
                return lVar;
            }
            if (lVar.hasSubMenu() && (menuItemFindItem = lVar.getSubMenu().findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public int di(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.lj.get(i2).getItemId() == i) {
                return i2;
            }
        }
        return -1;
    }

    public int dj(int i) {
        return Y(i, 0);
    }

    public int Y(int i, int i2) {
        int size = size();
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < size) {
            if (this.lj.get(i2).getGroupId() == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    @Override // android.view.Menu
    public int size() {
        return this.lj.size();
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return this.lj.get(i);
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return e(i, keyEvent) != null;
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.abM = z;
        q(false);
    }

    private static int dk(int i) {
        int i2 = ((-65536) & i) >> 16;
        if (i2 >= 0) {
            int[] iArr = abL;
            if (i2 < iArr.length) {
                return (i & 65535) | (iArr[i2] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    boolean lo() {
        return this.abM;
    }

    private void aq(boolean z) {
        this.abN = z && this.PF.getConfiguration().keyboard != 1 && this.PF.getBoolean(android.support.v7.a.a.b.abc_config_showMenuShortcutsWhenKeyboardPresent);
    }

    public boolean lp() {
        return this.abN;
    }

    Resources getResources() {
        return this.PF;
    }

    public Context getContext() {
        return this.mContext;
    }

    boolean d(j jVar, MenuItem menuItem) {
        a aVar = this.abO;
        return aVar != null && aVar.a(jVar, menuItem);
    }

    public void lq() {
        a aVar = this.abO;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    private static int c(ArrayList<l> arrayList, int i) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).getOrdering() <= i) {
                return size + 1;
            }
        }
        return 0;
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        l lVarE = e(i, keyEvent);
        boolean zA = lVarE != null ? a(lVarE, i2) : false;
        if ((i2 & 2) != 0) {
            ar(true);
        }
        return zA;
    }

    void a(List<l> list, int i, KeyEvent keyEvent) {
        boolean zLo = lo();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            int size = this.lj.size();
            for (int i2 = 0; i2 < size; i2++) {
                l lVar = this.lj.get(i2);
                if (lVar.hasSubMenu()) {
                    ((j) lVar.getSubMenu()).a(list, i, keyEvent);
                }
                char alphabeticShortcut = zLo ? lVar.getAlphabeticShortcut() : lVar.getNumericShortcut();
                if (((modifiers & 69647) == ((zLo ? lVar.getAlphabeticModifiers() : lVar.getNumericModifiers()) & 69647)) && alphabeticShortcut != 0 && ((alphabeticShortcut == keyData.meta[0] || alphabeticShortcut == keyData.meta[2] || (zLo && alphabeticShortcut == '\b' && i == 67)) && lVar.isEnabled())) {
                    list.add(lVar);
                }
            }
        }
    }

    l e(int i, KeyEvent keyEvent) {
        char numericShortcut;
        ArrayList<l> arrayList = this.ace;
        arrayList.clear();
        a(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zLo = lo();
        for (int i2 = 0; i2 < size; i2++) {
            l lVar = arrayList.get(i2);
            if (zLo) {
                numericShortcut = lVar.getAlphabeticShortcut();
            } else {
                numericShortcut = lVar.getNumericShortcut();
            }
            if ((numericShortcut == keyData.meta[0] && (metaState & 2) == 0) || ((numericShortcut == keyData.meta[2] && (metaState & 2) != 0) || (zLo && numericShortcut == '\b' && i == 67))) {
                return lVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return a(findItem(i), i2);
    }

    public boolean a(MenuItem menuItem, int i) {
        return a(menuItem, (r) null, i);
    }

    public boolean a(MenuItem menuItem, r rVar, int i) {
        l lVar = (l) menuItem;
        if (lVar == null || !lVar.isEnabled()) {
            return false;
        }
        boolean zLD = lVar.lD();
        android.support.v4.view.b bVarGI = lVar.gI();
        boolean z = bVarGI != null && bVarGI.hasSubMenu();
        if (lVar.lN()) {
            zLD |= lVar.expandActionView();
            if (zLD) {
                ar(true);
            }
        } else if (lVar.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                ar(false);
            }
            if (!lVar.hasSubMenu()) {
                lVar.b(new x(getContext(), this, lVar));
            }
            x xVar = (x) lVar.getSubMenu();
            if (z) {
                bVarGI.onPrepareSubMenu(xVar);
            }
            zLD |= a(xVar, rVar);
            if (!zLD) {
                ar(true);
            }
        } else if ((i & 1) == 0) {
            ar(true);
        }
        return zLD;
    }

    public final void ar(boolean z) {
        if (this.acd) {
            return;
        }
        this.acd = true;
        for (WeakReference<r> weakReference : this.acf) {
            r rVar = weakReference.get();
            if (rVar == null) {
                this.acf.remove(weakReference);
            } else {
                rVar.a(this, z);
            }
        }
        this.acd = false;
    }

    @Override // android.view.Menu
    public void close() {
        ar(true);
    }

    public void q(boolean z) {
        if (!this.abZ) {
            if (z) {
                this.abQ = true;
                this.abT = true;
            }
            ap(z);
            return;
        }
        this.aca = true;
        if (z) {
            this.acb = true;
        }
    }

    public void lr() {
        if (this.abZ) {
            return;
        }
        this.abZ = true;
        this.aca = false;
        this.acb = false;
    }

    public void ls() {
        this.abZ = false;
        if (this.aca) {
            this.aca = false;
            q(this.acb);
        }
    }

    void c(l lVar) {
        this.abQ = true;
        q(true);
    }

    void d(l lVar) {
        this.abT = true;
        q(true);
    }

    public ArrayList<l> lt() {
        if (!this.abQ) {
            return this.abP;
        }
        this.abP.clear();
        int size = this.lj.size();
        for (int i = 0; i < size; i++) {
            l lVar = this.lj.get(i);
            if (lVar.isVisible()) {
                this.abP.add(lVar);
            }
        }
        this.abQ = false;
        this.abT = true;
        return this.abP;
    }

    public void lu() {
        ArrayList<l> arrayListLt = lt();
        if (this.abT) {
            boolean zBY = false;
            for (WeakReference<r> weakReference : this.acf) {
                r rVar = weakReference.get();
                if (rVar == null) {
                    this.acf.remove(weakReference);
                } else {
                    zBY |= rVar.bY();
                }
            }
            if (zBY) {
                this.abR.clear();
                this.abS.clear();
                int size = arrayListLt.size();
                for (int i = 0; i < size; i++) {
                    l lVar = arrayListLt.get(i);
                    if (lVar.lJ()) {
                        this.abR.add(lVar);
                    } else {
                        this.abS.add(lVar);
                    }
                }
            } else {
                this.abR.clear();
                this.abS.clear();
                this.abS.addAll(lt());
            }
            this.abT = false;
        }
    }

    public ArrayList<l> lv() {
        lu();
        return this.abR;
    }

    public ArrayList<l> lw() {
        lu();
        return this.abS;
    }

    public void clearHeader() {
        this.abX = null;
        this.abW = null;
        this.abY = null;
        q(false);
    }

    private void a(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources resources = getResources();
        if (view != null) {
            this.abY = view;
            this.abW = null;
            this.abX = null;
        } else {
            if (i > 0) {
                this.abW = resources.getText(i);
            } else if (charSequence != null) {
                this.abW = charSequence;
            }
            if (i2 > 0) {
                this.abX = android.support.v4.content.a.k(getContext(), i2);
            } else if (drawable != null) {
                this.abX = drawable;
            }
            this.abY = null;
        }
        q(false);
    }

    protected j q(CharSequence charSequence) {
        a(0, charSequence, 0, null, null);
        return this;
    }

    protected j dl(int i) {
        a(i, null, 0, null, null);
        return this;
    }

    protected j p(Drawable drawable) {
        a(0, null, 0, drawable, null);
        return this;
    }

    protected j dm(int i) {
        a(0, null, i, null, null);
        return this;
    }

    protected j by(View view) {
        a(0, null, 0, null, view);
        return this;
    }

    public CharSequence lx() {
        return this.abW;
    }

    public Drawable ly() {
        return this.abX;
    }

    public View lz() {
        return this.abY;
    }

    boolean lB() {
        return this.acc;
    }

    public boolean e(l lVar) {
        boolean zA = false;
        if (this.acf.isEmpty()) {
            return false;
        }
        lr();
        for (WeakReference<r> weakReference : this.acf) {
            r rVar = weakReference.get();
            if (rVar == null) {
                this.acf.remove(weakReference);
            } else {
                zA = rVar.a(this, lVar);
                if (zA) {
                    break;
                }
            }
        }
        ls();
        if (zA) {
            this.acg = lVar;
        }
        return zA;
    }

    public boolean f(l lVar) {
        boolean zB = false;
        if (this.acf.isEmpty() || this.acg != lVar) {
            return false;
        }
        lr();
        for (WeakReference<r> weakReference : this.acf) {
            r rVar = weakReference.get();
            if (rVar == null) {
                this.acf.remove(weakReference);
            } else {
                zB = rVar.b(this, lVar);
                if (zB) {
                    break;
                }
            }
        }
        ls();
        if (zB) {
            this.acg = null;
        }
        return zB;
    }

    public l lC() {
        return this.acg;
    }

    public void as(boolean z) {
        this.ach = z;
    }
}
