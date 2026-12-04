package android.support.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ae {
    private static Transition zz = new AutoTransition();
    private static ThreadLocal<WeakReference<android.support.v4.f.a<ViewGroup, ArrayList<Transition>>>> zA = new ThreadLocal<>();
    private static ArrayList<ViewGroup> zB = new ArrayList<>();

    static android.support.v4.f.a<ViewGroup, ArrayList<Transition>> eE() {
        WeakReference<android.support.v4.f.a<ViewGroup, ArrayList<Transition>>> weakReference = zA.get();
        if (weakReference == null || weakReference.get() == null) {
            WeakReference<android.support.v4.f.a<ViewGroup, ArrayList<Transition>>> weakReference2 = new WeakReference<>(new android.support.v4.f.a());
            zA.set(weakReference2);
            weakReference = weakReference2;
        }
        return weakReference.get();
    }

    private static void a(ViewGroup viewGroup, Transition transition) {
        if (transition == null || viewGroup == null) {
            return;
        }
        a aVar = new a(transition, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static class a implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {
        ViewGroup ys;
        Transition zy;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        a(Transition transition, ViewGroup viewGroup) {
            this.zy = transition;
            this.ys = viewGroup;
        }

        private void eG() {
            this.ys.getViewTreeObserver().removeOnPreDrawListener(this);
            this.ys.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            eG();
            ae.zB.remove(this.ys);
            ArrayList<Transition> arrayList = ae.eE().get(this.ys);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<Transition> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().R(this.ys);
                }
            }
            this.zy.F(true);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            eG();
            if (!ae.zB.remove(this.ys)) {
                return true;
            }
            final android.support.v4.f.a<ViewGroup, ArrayList<Transition>> aVarEE = ae.eE();
            ArrayList<Transition> arrayList = aVarEE.get(this.ys);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                aVarEE.put(this.ys, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.zy);
            this.zy.a(new ad() { // from class: android.support.transition.ae.a.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.support.transition.ad, android.support.transition.Transition.c
                public void a(Transition transition) {
                    ((ArrayList) aVarEE.get(a.this.ys)).remove(transition);
                }
            });
            this.zy.b(this.ys, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).R(this.ys);
                }
            }
            this.zy.h(this.ys);
            return true;
        }
    }

    private static void b(ViewGroup viewGroup, Transition transition) {
        ArrayList<Transition> arrayList = eE().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<Transition> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().Q(viewGroup);
            }
        }
        if (transition != null) {
            transition.b(viewGroup, true);
        }
        aa aaVarM = aa.M(viewGroup);
        if (aaVarM != null) {
            aaVarM.exit();
        }
    }

    public static void c(ViewGroup viewGroup, Transition transition) {
        if (zB.contains(viewGroup) || !android.support.v4.view.t.aE(viewGroup)) {
            return;
        }
        zB.add(viewGroup);
        if (transition == null) {
            transition = zz;
        }
        Transition transitionClone = transition.clone();
        b(viewGroup, transitionClone);
        aa.a(viewGroup, null);
        a(viewGroup, transitionClone);
    }
}
