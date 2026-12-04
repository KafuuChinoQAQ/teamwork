package com.ximalaya.ting.android.framework.fragment;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.o;
import android.text.TextUtils;
import android.view.View;
import com.ximalaya.ting.android.framework.activity.BaseFragmentActivity;
import com.ximalaya.ting.android.framework.g.l;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ManageFragment extends BaseFragment {
    private ArrayList<c> bsE;
    private a bsF;
    private boolean bsG = false;
    private boolean bsH = false;
    public List<b> bsD = new ArrayList();

    public interface a {
        void Jj();
    }

    public interface c {
        void G(Fragment fragment);

        void H(Fragment fragment);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "managerFragment";
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected View IR() {
        return null;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected View IS() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected View wI() {
        return null;
    }

    public static class b extends SoftReference<Fragment> {
        private final String bsI;

        public b(Fragment fragment, String str) {
            super(fragment);
            this.bsI = str;
        }

        public String Jk() {
            return this.bsI;
        }
    }

    public void Jc() {
        if (this.bsD.size() > 0) {
            o oVarFK = fa().fK();
            Iterator<b> it = this.bsD.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().get();
                if (fragment != null) {
                    oVarFK.a(fragment);
                    ((BaseFragment) fragment).cQ(false);
                }
            }
            oVarFK.commitAllowingStateLoss();
            this.bsD.clear();
        }
    }

    public void a(c cVar) {
        if (cVar == null) {
            return;
        }
        if (this.bsE == null) {
            this.bsE = new ArrayList<>();
        }
        this.bsE.add(cVar);
    }

    public void b(c cVar) {
        ArrayList<c> arrayList;
        if (cVar == null || (arrayList = this.bsE) == null) {
            return;
        }
        arrayList.remove(cVar);
    }

    public void Jd() {
        int size = this.bsD.size();
        if (size > 1) {
            Iterator<b> it = this.bsD.iterator();
            int i = 0;
            while (it.hasNext() && i != size - 1) {
                Fragment fragment = it.next().get();
                if (fragment == null) {
                    it.remove();
                } else if (!(fragment instanceof BaseFragment) || !((BaseFragment) fragment).IN()) {
                    it.remove();
                    m(fragment, false);
                    i++;
                }
            }
        }
    }

    public Fragment Je() {
        List<b> list = this.bsD;
        if (list == null || list.size() <= 0) {
            return null;
        }
        List<b> list2 = this.bsD;
        return list2.get(list2.size() - 1).get();
    }

    public int Jf() {
        List<b> list = this.bsD;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public boolean Jg() {
        return this.bsG;
    }

    public void cR(boolean z) {
        this.bsH = z;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public boolean jE() {
        if (this.bsD.size() <= 0) {
            return false;
        }
        BaseActivityLikeFragment baseActivityLikeFragment = (BaseActivityLikeFragment) Je();
        cR(true);
        if (!baseActivityLikeFragment.jE()) {
            j(baseActivityLikeFragment.IT(), false);
            Jh();
            this.bsG = false;
        } else {
            this.bsG = true;
        }
        return true;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    public Fragment eS(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int size = this.bsD.size() - 1;
        int i = size;
        while (true) {
            if (i < 0) {
                i = -1;
                break;
            }
            if (str.equals(this.bsD.get(i).Jk())) {
                break;
            }
            i--;
        }
        if (i < 0) {
            return null;
        }
        while (size > i) {
            Fragment fragment = this.bsD.remove(size).get();
            m(fragment, false);
            D(fragment);
            size--;
        }
        Fragment fragmentJe = Je();
        if (fragmentJe != null) {
            l.o(fragmentJe, false);
        } else {
            FragmentActivity fragmentActivityEY = eY();
            if (fragmentActivityEY != null && !fragmentActivityEY.isFinishing() && (fragmentActivityEY instanceof BaseFragmentActivity)) {
                ((BaseFragmentActivity) fragmentActivityEY).Iz();
            }
        }
        return fragmentJe;
    }

    private void c(Fragment fragment, int i, int i2) {
        a(fragment, (String) null, i, i2);
    }

    private void a(Fragment fragment, String str, int i, int i2) {
        FragmentActivity fragmentActivityEY;
        n(fragment, true);
        if (this.bsD.size() <= 0 && (fragmentActivityEY = eY()) != null && !fragmentActivityEY.isFinishing() && (fragmentActivityEY instanceof BaseFragmentActivity)) {
            ((BaseFragmentActivity) fragmentActivityEY).IA();
        }
        if (fragment != null) {
            if (fragment instanceof BaseFragment) {
                BaseFragment baseFragment = (BaseFragment) fragment;
                if (baseFragment.IZ()) {
                    return;
                } else {
                    baseFragment.cQ(true);
                }
            }
            this.bsD.add(new b(fragment, str));
            o oVarFK = fa().fK();
            if (i == 0 || i2 == 0) {
                oVarFK.g(com.ximalaya.ting.android.framework.c.a.framework_slide_in_right, com.ximalaya.ting.android.framework.c.a.framework_slide_out_right, com.ximalaya.ting.android.framework.c.a.framework_slide_in_right, com.ximalaya.ting.android.framework.c.a.framework_slide_out_right);
            } else if (i != -1 && i2 != -1) {
                oVarFK.g(i, i2, i, i2);
                Bundle arguments = fragment.getArguments();
                if (arguments == null) {
                    arguments = new Bundle();
                }
                arguments.putInt("in_anim", i);
                arguments.putInt("out_anim", i2);
                fragment.setArguments(arguments);
            } else {
                Bundle arguments2 = fragment.getArguments();
                if (arguments2 == null) {
                    arguments2 = new Bundle();
                }
                arguments2.putInt("in_anim", i);
                arguments2.putInt("out_anim", i2);
                fragment.setArguments(arguments2);
            }
            oVarFK.a(com.ximalaya.ting.android.framework.c.g.base_manage_layout, fragment);
            oVarFK.commitAllowingStateLoss();
            E(fragment);
        }
    }

    private void D(Fragment fragment) {
        ArrayList<c> arrayList = this.bsE;
        if (arrayList != null) {
            Iterator<c> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().H(fragment);
            }
        }
    }

    private void E(Fragment fragment) {
        ArrayList<c> arrayList = this.bsE;
        if (arrayList != null) {
            Iterator<c> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().G(fragment);
            }
        }
    }

    private void m(Fragment fragment, boolean z) {
        int i;
        int i2;
        if (fragment != null) {
            o oVarFK = fa().fK();
            if (z) {
                Bundle arguments = fragment.getArguments();
                if (arguments != null) {
                    i2 = arguments.getInt("in_anim");
                    i = arguments.getInt("out_anim");
                } else {
                    i = 0;
                    i2 = 0;
                }
                if (i2 == 0 || i == 0) {
                    oVarFK.g(com.ximalaya.ting.android.framework.c.a.framework_slide_in_right, com.ximalaya.ting.android.framework.c.a.framework_slide_out_right, com.ximalaya.ting.android.framework.c.a.framework_slide_in_right, com.ximalaya.ting.android.framework.c.a.framework_slide_out_right);
                } else if (i2 != -1 && i != -1) {
                    oVarFK.g(i2, i, i2, i);
                }
            }
            oVarFK.a(fragment);
            ((BaseFragment) fragment).cQ(false);
            oVarFK.commitAllowingStateLoss();
        }
    }

    public void n(Fragment fragment, boolean z) {
        if (fragment != null && this.bsD.size() > 0) {
            if (fragment == Je()) {
                jE();
                return;
            }
            Iterator<b> it = this.bsD.iterator();
            while (it.hasNext()) {
                Fragment fragment2 = it.next().get();
                if (fragment2 == null) {
                    it.remove();
                } else if (z) {
                    if (fragment2.getClass().equals(fragment.getClass()) && BaseActivityLikeFragment.class.isInstance(fragment) && !((BaseActivityLikeFragment) fragment).IE()) {
                        it.remove();
                        m(fragment2, false);
                        D(fragment);
                        return;
                    }
                } else if (fragment2 == fragment) {
                    it.remove();
                    m(fragment2, !it.hasNext());
                    D(fragment);
                    return;
                }
            }
        }
    }

    public void Jh() {
        FragmentActivity fragmentActivityEY;
        Fragment fragmentJe = Je();
        if (fragmentJe != null) {
            List<b> list = this.bsD;
            list.remove(list.size() - 1);
            m(fragmentJe, true);
            D(fragmentJe);
            if (Je() == null && (fragmentActivityEY = eY()) != null && !fragmentActivityEY.isFinishing() && (fragmentActivityEY instanceof BaseFragmentActivity)) {
                ((BaseFragmentActivity) fragmentActivityEY).Iz();
            }
        }
    }

    public void a(Fragment fragment, View view, int i, int i2) {
        if (fragment == null) {
            return;
        }
        c(fragment, i, i2);
    }

    public Fragment a(Fragment fragment, Bundle bundle, View view) {
        if (fragment == null) {
            return null;
        }
        a(fragment, bundle, view, 0, 0);
        return fragment;
    }

    public Fragment a(Fragment fragment, Bundle bundle, View view, int i, int i2) {
        if (fragment == null) {
            return null;
        }
        fragment.setArguments(bundle);
        d(fragment, i, i2);
        return fragment;
    }

    public Fragment a(Fragment fragment, Bundle bundle) {
        if (fragment == null) {
            return null;
        }
        if (bundle != null) {
            fragment.setArguments(bundle);
        }
        F(fragment);
        return fragment;
    }

    public void F(Fragment fragment) {
        c(fragment, 0, 0);
    }

    public void d(Fragment fragment, int i, int i2) {
        c(fragment, i, i2);
    }

    public void b(Fragment fragment, String str, int i, int i2) {
        a(fragment, str, i, i2);
    }

    public void j(boolean z, boolean z2) {
        if (Je() == null) {
            if (z) {
                FragmentActivity fragmentActivityEY = eY();
                if (fragmentActivityEY != null && !fragmentActivityEY.isFinishing() && (fragmentActivityEY instanceof BaseFragmentActivity)) {
                    ((BaseFragmentActivity) fragmentActivityEY).cJ(z2);
                    return;
                } else {
                    if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                        com.ximalaya.ting.android.framework.g.g.eQ("此处可能出现导致白屏111");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (this.bsD.size() >= 1) {
            List<b> list = this.bsD;
            b bVar = list.get(list.size() - 1);
            if (bVar.get() != null) {
                if (z) {
                    if (z2) {
                        View view = bVar.get().getView();
                        if (view != null) {
                            view.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    l.o(bVar.get(), false);
                    return;
                }
                if (this.bsD.size() >= 2) {
                    List<b> list2 = this.bsD;
                    b bVar2 = list2.get(list2.size() - 2);
                    if (bVar2.get() != null) {
                        if (z2) {
                            View view2 = bVar2.get().getView();
                            if (view2 != null) {
                                view2.setVisibility(0);
                                return;
                            }
                            return;
                        }
                        l.o(bVar2.get(), false);
                        return;
                    }
                    return;
                }
                if (this.bsD.size() == 1) {
                    FragmentActivity fragmentActivityEY2 = eY();
                    if (fragmentActivityEY2 != null && !fragmentActivityEY2.isFinishing() && (fragmentActivityEY2 instanceof BaseFragmentActivity)) {
                        ((BaseFragmentActivity) fragmentActivityEY2).cJ(z2);
                    } else if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                        com.ximalaya.ting.android.framework.g.g.eQ("此处可能出现导致白屏222");
                    }
                }
            }
        }
    }

    public void k(boolean z, boolean z2) {
        FragmentActivity fragmentActivityEY;
        FragmentActivity fragmentActivityEY2;
        if (Je() != null) {
            if (this.bsD.size() >= 1) {
                List<b> list = this.bsD;
                b bVar = list.get(list.size() - 1);
                if (bVar.get() != null) {
                    if (z) {
                        if (z2) {
                            View view = bVar.get().getView();
                            if (view != null) {
                                view.setVisibility(8);
                                return;
                            }
                            return;
                        }
                        l.o(bVar.get(), true);
                        return;
                    }
                    if (this.bsD.size() >= 2) {
                        List<b> list2 = this.bsD;
                        b bVar2 = list2.get(list2.size() - 2);
                        if (bVar2.get() != null) {
                            if (z2) {
                                View view2 = bVar2.get().getView();
                                if (view2 != null) {
                                    view2.setVisibility(8);
                                    return;
                                }
                                return;
                            }
                            l.o(bVar2.get(), true);
                            return;
                        }
                        return;
                    }
                    if (this.bsD.size() != 1 || (fragmentActivityEY2 = eY()) == null || fragmentActivityEY2.isFinishing() || !(fragmentActivityEY2 instanceof BaseFragmentActivity)) {
                        return;
                    }
                    ((BaseFragmentActivity) fragmentActivityEY2).cK(z2);
                    return;
                }
                return;
            }
            return;
        }
        if (!z || (fragmentActivityEY = eY()) == null || fragmentActivityEY.isFinishing() || !(fragmentActivityEY instanceof BaseFragmentActivity)) {
            return;
        }
        ((BaseFragmentActivity) fragmentActivityEY).cK(z2);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        a aVar = this.bsF;
        if (aVar != null) {
            aVar.Jj();
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.framework.c.i.framework_fra_manage;
    }

    public int Ji() {
        return this.bsD.size();
    }
}
