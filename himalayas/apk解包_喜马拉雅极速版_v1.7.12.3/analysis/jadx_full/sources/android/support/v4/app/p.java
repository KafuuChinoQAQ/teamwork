package android.support.v4.app;

import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class p {
    private static final int[] Et = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8};
    private static final r Eu;
    private static final r Ev;

    static {
        Eu = Build.VERSION.SDK_INT >= 21 ? new q() : null;
        Ev = gg();
    }

    private static r gg() {
        try {
            return (r) Class.forName("android.support.transition.FragmentTransitionSupport").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    static void a(k kVar, ArrayList<c> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, boolean z) {
        if (kVar.Do < 1) {
            return;
        }
        SparseArray sparseArray = new SparseArray();
        for (int i3 = i; i3 < i2; i3++) {
            c cVar = arrayList.get(i3);
            if (arrayList2.get(i3).booleanValue()) {
                b(cVar, (SparseArray<a>) sparseArray, z);
            } else {
                a(cVar, (SparseArray<a>) sparseArray, z);
            }
        }
        if (sparseArray.size() != 0) {
            View view = new View(kVar.Ci.getContext());
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                int iKeyAt = sparseArray.keyAt(i4);
                android.support.v4.f.a<String, String> aVarA = a(iKeyAt, arrayList, arrayList2, i, i2);
                a aVar = (a) sparseArray.valueAt(i4);
                if (z) {
                    a(kVar, iKeyAt, aVar, view, aVarA);
                } else {
                    b(kVar, iKeyAt, aVar, view, aVarA);
                }
            }
        }
    }

    private static android.support.v4.f.a<String, String> a(int i, ArrayList<c> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        android.support.v4.f.a<String, String> aVar = new android.support.v4.f.a<>();
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            c cVar = arrayList.get(i4);
            if (cVar.aW(i)) {
                boolean zBooleanValue = arrayList2.get(i4).booleanValue();
                if (cVar.Bv != null) {
                    int size = cVar.Bv.size();
                    if (zBooleanValue) {
                        arrayList3 = cVar.Bv;
                        arrayList4 = cVar.Bw;
                    } else {
                        ArrayList<String> arrayList5 = cVar.Bv;
                        arrayList3 = cVar.Bw;
                        arrayList4 = arrayList5;
                    }
                    for (int i5 = 0; i5 < size; i5++) {
                        String str = arrayList4.get(i5);
                        String str2 = arrayList3.get(i5);
                        String strRemove = aVar.remove(str2);
                        if (strRemove != null) {
                            aVar.put(str, strRemove);
                        } else {
                            aVar.put(str, str2);
                        }
                    }
                }
            }
        }
        return aVar;
    }

    private static void a(k kVar, int i, a aVar, View view, android.support.v4.f.a<String, String> aVar2) {
        Fragment fragment;
        Fragment fragment2;
        r rVarA;
        Object obj;
        ViewGroup viewGroup = kVar.Dp.onHasView() ? (ViewGroup) kVar.Dp.onFindViewById(i) : null;
        if (viewGroup == null || (rVarA = a((fragment2 = aVar.EL), (fragment = aVar.EI))) == null) {
            return;
        }
        boolean z = aVar.EJ;
        boolean z2 = aVar.EM;
        ArrayList<View> arrayList = new ArrayList<>();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object objA = a(rVarA, fragment, z);
        Object objB = b(rVarA, fragment2, z2);
        ViewGroup viewGroup2 = viewGroup;
        Object objA2 = a(rVarA, viewGroup, view, aVar2, aVar, arrayList2, arrayList, objA, objB);
        if (objA == null && objA2 == null) {
            obj = objB;
            if (obj == null) {
                return;
            }
        } else {
            obj = objB;
        }
        ArrayList<View> arrayListA = a(rVarA, obj, fragment2, arrayList2, view);
        ArrayList<View> arrayListA2 = a(rVarA, objA, fragment, arrayList, view);
        a(arrayListA2, 4);
        Object objA3 = a(rVarA, objA, obj, objA2, fragment, z);
        if (objA3 != null) {
            a(rVarA, obj, fragment2, arrayListA);
            ArrayList<String> arrayListB = rVarA.b(arrayList);
            rVarA.a(objA3, objA, arrayListA2, obj, arrayListA, objA2, arrayList);
            rVarA.a(viewGroup2, objA3);
            rVarA.a(viewGroup2, arrayList2, arrayList, arrayListB, aVar2);
            a(arrayListA2, 0);
            rVarA.a(objA2, arrayList2, arrayList);
        }
    }

    private static void a(r rVar, Object obj, Fragment fragment, final ArrayList<View> arrayList) {
        if (fragment != null && obj != null && fragment.Ca && fragment.Cp && fragment.CA) {
            fragment.L(true);
            rVar.b(obj, fragment.getView(), arrayList);
            aa.a(fragment.Cv, new Runnable() { // from class: android.support.v4.app.p.1
                @Override // java.lang.Runnable
                public void run() {
                    p.a((ArrayList<View>) arrayList, 4);
                }
            });
        }
    }

    private static void b(k kVar, int i, a aVar, View view, android.support.v4.f.a<String, String> aVar2) {
        Fragment fragment;
        Fragment fragment2;
        r rVarA;
        Object obj;
        ViewGroup viewGroup = kVar.Dp.onHasView() ? (ViewGroup) kVar.Dp.onFindViewById(i) : null;
        if (viewGroup == null || (rVarA = a((fragment2 = aVar.EL), (fragment = aVar.EI))) == null) {
            return;
        }
        boolean z = aVar.EJ;
        boolean z2 = aVar.EM;
        Object objA = a(rVarA, fragment, z);
        Object objB = b(rVarA, fragment2, z2);
        ArrayList arrayList = new ArrayList();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object objB2 = b(rVarA, viewGroup, view, aVar2, aVar, arrayList, arrayList2, objA, objB);
        if (objA == null && objB2 == null) {
            obj = objB;
            if (obj == null) {
                return;
            }
        } else {
            obj = objB;
        }
        ArrayList<View> arrayListA = a(rVarA, obj, fragment2, (ArrayList<View>) arrayList, view);
        Object obj2 = (arrayListA == null || arrayListA.isEmpty()) ? null : obj;
        rVarA.b(objA, view);
        Object objA2 = a(rVarA, objA, obj2, objB2, fragment, aVar.EJ);
        if (objA2 != null) {
            ArrayList<View> arrayList3 = new ArrayList<>();
            rVarA.a(objA2, objA, arrayList3, obj2, arrayListA, objB2, arrayList2);
            a(rVarA, viewGroup, fragment, view, arrayList2, objA, arrayList3, obj2, arrayListA);
            rVarA.a((View) viewGroup, arrayList2, (Map<String, String>) aVar2);
            rVarA.a(viewGroup, objA2);
            rVarA.a(viewGroup, arrayList2, (Map<String, String>) aVar2);
        }
    }

    private static void a(final r rVar, ViewGroup viewGroup, final Fragment fragment, final View view, final ArrayList<View> arrayList, final Object obj, final ArrayList<View> arrayList2, final Object obj2, final ArrayList<View> arrayList3) {
        aa.a(viewGroup, new Runnable() { // from class: android.support.v4.app.p.2
            @Override // java.lang.Runnable
            public void run() {
                Object obj3 = obj;
                if (obj3 != null) {
                    rVar.c(obj3, view);
                    arrayList2.addAll(p.a(rVar, obj, fragment, (ArrayList<View>) arrayList, view));
                }
                if (arrayList3 != null) {
                    if (obj2 != null) {
                        ArrayList<View> arrayList4 = new ArrayList<>();
                        arrayList4.add(view);
                        rVar.b(obj2, arrayList3, arrayList4);
                    }
                    arrayList3.clear();
                    arrayList3.add(view);
                }
            }
        });
    }

    private static r a(Fragment fragment, Fragment fragment2) {
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            Object objFg = fragment.fg();
            if (objFg != null) {
                arrayList.add(objFg);
            }
            Object objFf = fragment.ff();
            if (objFf != null) {
                arrayList.add(objFf);
            }
            Object objFj = fragment.fj();
            if (objFj != null) {
                arrayList.add(objFj);
            }
        }
        if (fragment2 != null) {
            Object objFe = fragment2.fe();
            if (objFe != null) {
                arrayList.add(objFe);
            }
            Object objFh = fragment2.fh();
            if (objFh != null) {
                arrayList.add(objFh);
            }
            Object objFi = fragment2.fi();
            if (objFi != null) {
                arrayList.add(objFi);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        r rVar = Eu;
        if (rVar != null && a(rVar, arrayList)) {
            return Eu;
        }
        r rVar2 = Ev;
        if (rVar2 != null && a(rVar2, arrayList)) {
            return Ev;
        }
        if (Eu == null && Ev == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    private static boolean a(r rVar, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!rVar.r(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    private static Object a(r rVar, Fragment fragment, Fragment fragment2, boolean z) {
        Object objFi;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        if (z) {
            objFi = fragment2.fj();
        } else {
            objFi = fragment.fi();
        }
        return rVar.t(rVar.s(objFi));
    }

    private static Object a(r rVar, Fragment fragment, boolean z) {
        Object objFe;
        if (fragment == null) {
            return null;
        }
        if (z) {
            objFe = fragment.fh();
        } else {
            objFe = fragment.fe();
        }
        return rVar.s(objFe);
    }

    private static Object b(r rVar, Fragment fragment, boolean z) {
        Object objFg;
        if (fragment == null) {
            return null;
        }
        if (z) {
            objFg = fragment.ff();
        } else {
            objFg = fragment.fg();
        }
        return rVar.s(objFg);
    }

    private static Object a(final r rVar, ViewGroup viewGroup, View view, android.support.v4.f.a<String, String> aVar, a aVar2, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        final View view2;
        final Rect rect;
        final Fragment fragment = aVar2.EI;
        final Fragment fragment2 = aVar2.EL;
        if (fragment != null) {
            fragment.getView().setVisibility(0);
        }
        if (fragment == null || fragment2 == null) {
            return null;
        }
        final boolean z = aVar2.EJ;
        Object objA = aVar.isEmpty() ? null : a(rVar, fragment, fragment2, z);
        android.support.v4.f.a<String, View> aVarA = a(rVar, aVar, objA, aVar2);
        final android.support.v4.f.a<String, View> aVarB = b(rVar, aVar, objA, aVar2);
        if (aVar.isEmpty()) {
            if (aVarA != null) {
                aVarA.clear();
            }
            if (aVarB != null) {
                aVarB.clear();
            }
            obj3 = null;
        } else {
            a(arrayList, aVarA, aVar.keySet());
            a(arrayList2, aVarB, aVar.values());
            obj3 = objA;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        a(fragment, fragment2, z, aVarA, true);
        if (obj3 != null) {
            arrayList2.add(view);
            rVar.a(obj3, view, arrayList);
            a(rVar, obj3, obj2, aVarA, aVar2.EM, aVar2.EN);
            Rect rect2 = new Rect();
            View viewA = a(aVarB, aVar2, obj, z);
            if (viewA != null) {
                rVar.a(obj, rect2);
            }
            rect = rect2;
            view2 = viewA;
        } else {
            view2 = null;
            rect = null;
        }
        aa.a(viewGroup, new Runnable() { // from class: android.support.v4.app.p.3
            @Override // java.lang.Runnable
            public void run() {
                p.a(fragment, fragment2, z, (android.support.v4.f.a<String, View>) aVarB, false);
                View view3 = view2;
                if (view3 != null) {
                    rVar.e(view3, rect);
                }
            }
        });
        return obj3;
    }

    private static void a(ArrayList<View> arrayList, android.support.v4.f.a<String, View> aVar, Collection<String> collection) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View viewValueAt = aVar.valueAt(size);
            if (collection.contains(android.support.v4.view.t.au(viewValueAt))) {
                arrayList.add(viewValueAt);
            }
        }
    }

    private static Object b(final r rVar, ViewGroup viewGroup, final View view, final android.support.v4.f.a<String, String> aVar, final a aVar2, final ArrayList<View> arrayList, final ArrayList<View> arrayList2, final Object obj, Object obj2) {
        Object obj3;
        Rect rect;
        final Fragment fragment = aVar2.EI;
        final Fragment fragment2 = aVar2.EL;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        final boolean z = aVar2.EJ;
        Object objA = aVar.isEmpty() ? null : a(rVar, fragment, fragment2, z);
        android.support.v4.f.a<String, View> aVarA = a(rVar, aVar, objA, aVar2);
        if (aVar.isEmpty()) {
            obj3 = null;
        } else {
            arrayList.addAll(aVarA.values());
            obj3 = objA;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        a(fragment, fragment2, z, aVarA, true);
        if (obj3 != null) {
            rect = new Rect();
            rVar.a(obj3, view, arrayList);
            a(rVar, obj3, obj2, aVarA, aVar2.EM, aVar2.EN);
            if (obj != null) {
                rVar.a(obj, rect);
            }
        } else {
            rect = null;
        }
        final Object obj4 = obj3;
        final Rect rect2 = rect;
        aa.a(viewGroup, new Runnable() { // from class: android.support.v4.app.p.4
            @Override // java.lang.Runnable
            public void run() {
                android.support.v4.f.a aVarB = p.b(rVar, (android.support.v4.f.a<String, String>) aVar, obj4, aVar2);
                if (aVarB != null) {
                    arrayList2.addAll(aVarB.values());
                    arrayList2.add(view);
                }
                p.a(fragment, fragment2, z, (android.support.v4.f.a<String, View>) aVarB, false);
                Object obj5 = obj4;
                if (obj5 != null) {
                    rVar.a(obj5, arrayList, arrayList2);
                    View viewA = p.a((android.support.v4.f.a<String, View>) aVarB, aVar2, obj, z);
                    if (viewA != null) {
                        rVar.e(viewA, rect2);
                    }
                }
            }
        });
        return obj3;
    }

    private static android.support.v4.f.a<String, View> a(r rVar, android.support.v4.f.a<String, String> aVar, Object obj, a aVar2) {
        ac acVarFA;
        ArrayList<String> arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        Fragment fragment = aVar2.EL;
        android.support.v4.f.a<String, View> aVar3 = new android.support.v4.f.a<>();
        rVar.a((Map<String, View>) aVar3, fragment.getView());
        c cVar = aVar2.EN;
        if (aVar2.EM) {
            acVarFA = fragment.fz();
            arrayList = cVar.Bw;
        } else {
            acVarFA = fragment.fA();
            arrayList = cVar.Bv;
        }
        aVar3.retainAll(arrayList);
        if (acVarFA != null) {
            acVarFA.onMapSharedElements(arrayList, aVar3);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = arrayList.get(size);
                View view = aVar3.get(str);
                if (view == null) {
                    aVar.remove(str);
                } else if (!str.equals(android.support.v4.view.t.au(view))) {
                    aVar.put(android.support.v4.view.t.au(view), aVar.remove(str));
                }
            }
        } else {
            aVar.retainAll(aVar3.keySet());
        }
        return aVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static android.support.v4.f.a<String, View> b(r rVar, android.support.v4.f.a<String, String> aVar, Object obj, a aVar2) {
        ac acVarFz;
        ArrayList<String> arrayList;
        String strA;
        Fragment fragment = aVar2.EI;
        View view = fragment.getView();
        if (aVar.isEmpty() || obj == null || view == null) {
            aVar.clear();
            return null;
        }
        android.support.v4.f.a<String, View> aVar3 = new android.support.v4.f.a<>();
        rVar.a((Map<String, View>) aVar3, view);
        c cVar = aVar2.EK;
        if (aVar2.EJ) {
            acVarFz = fragment.fA();
            arrayList = cVar.Bv;
        } else {
            acVarFz = fragment.fz();
            arrayList = cVar.Bw;
        }
        if (arrayList != null) {
            aVar3.retainAll(arrayList);
            aVar3.retainAll(aVar.values());
        }
        if (acVarFz != null) {
            acVarFz.onMapSharedElements(arrayList, aVar3);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = arrayList.get(size);
                View view2 = aVar3.get(str);
                if (view2 == null) {
                    String strA2 = a(aVar, str);
                    if (strA2 != null) {
                        aVar.remove(strA2);
                    }
                } else if (!str.equals(android.support.v4.view.t.au(view2)) && (strA = a(aVar, str)) != null) {
                    aVar.put(strA, android.support.v4.view.t.au(view2));
                }
            }
        } else {
            c(aVar, aVar3);
        }
        return aVar3;
    }

    private static String a(android.support.v4.f.a<String, String> aVar, String str) {
        int size = aVar.size();
        for (int i = 0; i < size; i++) {
            if (str.equals(aVar.valueAt(i))) {
                return aVar.keyAt(i);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static View a(android.support.v4.f.a<String, View> aVar, a aVar2, Object obj, boolean z) {
        String str;
        c cVar = aVar2.EK;
        if (obj == null || aVar == null || cVar.Bv == null || cVar.Bv.isEmpty()) {
            return null;
        }
        if (z) {
            str = cVar.Bv.get(0);
        } else {
            str = cVar.Bw.get(0);
        }
        return aVar.get(str);
    }

    private static void a(r rVar, Object obj, Object obj2, android.support.v4.f.a<String, View> aVar, boolean z, c cVar) {
        String str;
        if (cVar.Bv == null || cVar.Bv.isEmpty()) {
            return;
        }
        if (z) {
            str = cVar.Bw.get(0);
        } else {
            str = cVar.Bv.get(0);
        }
        View view = aVar.get(str);
        rVar.a(obj, view);
        if (obj2 != null) {
            rVar.a(obj2, view);
        }
    }

    private static void c(android.support.v4.f.a<String, String> aVar, android.support.v4.f.a<String, View> aVar2) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            if (!aVar2.containsKey(aVar.valueAt(size))) {
                aVar.removeAt(size);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(Fragment fragment, Fragment fragment2, boolean z, android.support.v4.f.a<String, View> aVar, boolean z2) {
        ac acVarFz;
        if (z) {
            acVarFz = fragment2.fz();
        } else {
            acVarFz = fragment.fz();
        }
        if (acVarFz != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = aVar == null ? 0 : aVar.size();
            for (int i = 0; i < size; i++) {
                arrayList2.add(aVar.keyAt(i));
                arrayList.add(aVar.valueAt(i));
            }
            if (z2) {
                acVarFz.onSharedElementStart(arrayList2, arrayList, null);
            } else {
                acVarFz.onSharedElementEnd(arrayList2, arrayList, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ArrayList<View> a(r rVar, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View view2 = fragment.getView();
        if (view2 != null) {
            rVar.a(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        rVar.a(obj, arrayList2);
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(ArrayList<View> arrayList, int i) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i);
        }
    }

    private static Object a(r rVar, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z) {
        boolean allowEnterTransitionOverlap;
        if (obj == null || obj2 == null || fragment == null) {
            allowEnterTransitionOverlap = true;
        } else if (z) {
            allowEnterTransitionOverlap = fragment.getAllowReturnTransitionOverlap();
        } else {
            allowEnterTransitionOverlap = fragment.getAllowEnterTransitionOverlap();
        }
        if (allowEnterTransitionOverlap) {
            return rVar.a(obj2, obj, obj3);
        }
        return rVar.b(obj2, obj, obj3);
    }

    public static void a(c cVar, SparseArray<a> sparseArray, boolean z) {
        int size = cVar.Bg.size();
        for (int i = 0; i < size; i++) {
            a(cVar, cVar.Bg.get(i), sparseArray, false, z);
        }
    }

    public static void b(c cVar, SparseArray<a> sparseArray, boolean z) {
        if (cVar.Bf.Dp.onHasView()) {
            for (int size = cVar.Bg.size() - 1; size >= 0; size--) {
                a(cVar, cVar.Bg.get(size), sparseArray, true, z);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0092  */
    /* JADX WARN: Code duplicated, block: B:62:0x0095  */
    /* JADX WARN: Code duplicated, block: B:67:0x009f  */
    private static void a(c cVar, c.a aVar, SparseArray<a> sparseArray, boolean z, boolean z2) {
        int i;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        a aVarA;
        boolean z7;
        boolean z8;
        boolean z9;
        Fragment fragment = aVar.BA;
        if (fragment == null || (i = fragment.Cn) == 0) {
            return;
        }
        int i2 = z ? Et[aVar.Bz] : aVar.Bz;
        boolean z10 = false;
        if (i2 != 1) {
            switch (i2) {
                case 3:
                case 6:
                    if (z2) {
                        z7 = !fragment.Ca && fragment.mV != null && fragment.mV.getVisibility() == 0 && fragment.CB >= 0.0f;
                    } else {
                        z7 = fragment.Ca && !fragment.Cp;
                    }
                    z6 = z7;
                    z4 = false;
                    z5 = true;
                    break;
                case 4:
                    if (z2) {
                        z8 = fragment.CA && fragment.Ca && fragment.Cp;
                    } else {
                        z8 = fragment.Ca && !fragment.Cp;
                    }
                    z6 = z8;
                    z4 = false;
                    z5 = true;
                    break;
                case 5:
                    if (z2) {
                        z9 = fragment.CA && !fragment.Cp && fragment.Ca;
                    } else {
                        z9 = fragment.Cp;
                    }
                    z10 = z9;
                    z4 = true;
                    z5 = false;
                    z6 = false;
                    break;
                case 7:
                    if (z2) {
                        z3 = fragment.Cz;
                    } else if (!fragment.Ca || fragment.Cp) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    z10 = z3;
                    z4 = true;
                    z5 = false;
                    z6 = false;
                    break;
                default:
                    z4 = false;
                    z5 = false;
                    z6 = false;
                    break;
            }
        } else {
            if (z2) {
                z3 = fragment.Cz;
            } else if (fragment.Ca) {
                z3 = false;
            } else {
                z3 = false;
            }
            z10 = z3;
            z4 = true;
            z5 = false;
            z6 = false;
        }
        a aVar2 = sparseArray.get(i);
        if (z10) {
            a aVarA2 = a(aVar2, sparseArray, i);
            aVarA2.EI = fragment;
            aVarA2.EJ = z;
            aVarA2.EK = cVar;
            aVarA = aVarA2;
        } else {
            aVarA = aVar2;
        }
        if (!z2 && z4) {
            if (aVarA != null && aVarA.EL == fragment) {
                aVarA.EL = null;
            }
            k kVar = cVar.Bf;
            if (fragment.mE < 1 && kVar.Do >= 1 && !cVar.Bx) {
                kVar.o(fragment);
                kVar.a(fragment, 1, 0, 0, false);
            }
        }
        if (z6 && (aVarA == null || aVarA.EL == null)) {
            aVarA = a(aVarA, sparseArray, i);
            aVarA.EL = fragment;
            aVarA.EM = z;
            aVarA.EN = cVar;
        }
        if (z2 || !z5 || aVarA == null || aVarA.EI != fragment) {
            return;
        }
        aVarA.EI = null;
    }

    private static a a(a aVar, SparseArray<a> sparseArray, int i) {
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        sparseArray.put(i, aVar2);
        return aVar2;
    }

    static class a {
        public Fragment EI;
        public boolean EJ;
        public c EK;
        public Fragment EL;
        public boolean EM;
        public c EN;

        a() {
        }
    }
}
