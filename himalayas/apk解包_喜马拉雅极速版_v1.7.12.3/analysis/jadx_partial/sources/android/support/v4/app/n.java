package android.support.v4.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends android.support.v4.view.o {
    private final j Ef;
    private o Eg = null;
    private ArrayList<Fragment.SavedState> Ek = new ArrayList<>();
    private ArrayList<Fragment> El = new ArrayList<>();
    private Fragment Eh = null;

    public abstract Fragment bi(int i);

    public n(j jVar) {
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
        Fragment.SavedState savedState;
        Fragment fragment;
        if (this.El.size() > i && (fragment = this.El.get(i)) != null) {
            return fragment;
        }
        if (this.Eg == null) {
            this.Eg = this.Ef.fK();
        }
        Fragment fragmentBi = bi(i);
        if (this.Ek.size() > i && (savedState = this.Ek.get(i)) != null) {
            fragmentBi.a(savedState);
        }
        while (this.El.size() <= i) {
            this.El.add(null);
        }
        fragmentBi.setMenuVisibility(false);
        fragmentBi.setUserVisibleHint(false);
        this.El.set(i, fragmentBi);
        this.Eg.a(viewGroup.getId(), fragmentBi);
        return fragmentBi;
    }

    @Override // android.support.v4.view.o
    public void a(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.Eg == null) {
            this.Eg = this.Ef.fK();
        }
        while (this.Ek.size() <= i) {
            this.Ek.add(null);
        }
        this.Ek.set(i, fragment.isAdded() ? this.Ef.i(fragment) : null);
        this.El.set(i, null);
        this.Eg.a(fragment);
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

    @Override // android.support.v4.view.o
    public Parcelable ge() {
        Bundle bundle;
        if (this.Ek.size() > 0) {
            bundle = new Bundle();
            Fragment.SavedState[] savedStateArr = new Fragment.SavedState[this.Ek.size()];
            this.Ek.toArray(savedStateArr);
            bundle.putParcelableArray("states", savedStateArr);
        } else {
            bundle = null;
        }
        for (int i = 0; i < this.El.size(); i++) {
            Fragment fragment = this.El.get(i);
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.Ef.a(bundle, "f" + i, fragment);
            }
        }
        return bundle;
    }

    @Override // android.support.v4.view.o
    public void a(Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.Ek.clear();
            this.El.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.Ek.add((Fragment.SavedState) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int i = Integer.parseInt(str.substring(1));
                    Fragment fragmentD = this.Ef.d(bundle, str);
                    if (fragmentD != null) {
                        while (this.El.size() <= i) {
                            this.El.add(null);
                        }
                        fragmentD.setMenuVisibility(false);
                        this.El.set(i, fragmentD);
                    } else {
                        Log.w("FragmentStatePagerAdapt", "Bad fragment at key " + str);
                    }
                }
            }
        }
    }
}
