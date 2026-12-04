package android.support.v4.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends android.support.v4.view.o {
    private final j Ef;
    private o Eg = null;
    private Fragment Eh = null;

    @Override // android.support.v4.view.o
    public void a(Parcelable parcelable, ClassLoader classLoader) {
    }

    public abstract Fragment bi(int i);

    @Override // android.support.v4.view.o
    public Parcelable ge() {
        return null;
    }

    public long getItemId(int i) {
        return i;
    }

    public m(j jVar) {
        this.Ef = jVar;
    }

    @Override // android.support.v4.view.o
    public void k(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    @Override // android.support.v4.view.o
    public Object b(ViewGroup viewGroup, int i) {
        if (this.Eg == null) {
            this.Eg = this.Ef.fK();
        }
        long itemId = getItemId(i);
        Fragment fragmentZ = this.Ef.Z(c(viewGroup.getId(), itemId));
        if (fragmentZ != null) {
            this.Eg.e(fragmentZ);
        } else {
            fragmentZ = bi(i);
            this.Eg.a(viewGroup.getId(), fragmentZ, c(viewGroup.getId(), itemId));
        }
        if (fragmentZ != this.Eh) {
            fragmentZ.setMenuVisibility(false);
            fragmentZ.setUserVisibleHint(false);
        }
        return fragmentZ;
    }

    @Override // android.support.v4.view.o
    public void a(ViewGroup viewGroup, int i, Object obj) {
        if (this.Eg == null) {
            this.Eg = this.Ef.fK();
        }
        this.Eg.d((Fragment) obj);
    }

    @Override // android.support.v4.view.o
    public void b(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.Eh;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                this.Eh.setUserVisibleHint(false);
            }
            if (fragment != null) {
                fragment.setMenuVisibility(true);
                fragment.setUserVisibleHint(true);
            }
            this.Eh = fragment;
        }
    }

    @Override // android.support.v4.view.o
    public void l(ViewGroup viewGroup) {
        o oVar = this.Eg;
        if (oVar != null) {
            oVar.commitNowAllowingStateLoss();
            this.Eg = null;
        }
    }

    @Override // android.support.v4.view.o
    public boolean a(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    private static String c(int i, long j) {
        return "android:switcher:" + i + Constants.COLON_SEPARATOR + j;
    }
}
