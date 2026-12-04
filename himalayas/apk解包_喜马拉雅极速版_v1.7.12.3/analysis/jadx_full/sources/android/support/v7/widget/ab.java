package android.support.v7.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ab extends aw {
    private static TimeInterpolator ahK;
    private ArrayList<RecyclerView.v> ahL = new ArrayList<>();
    private ArrayList<RecyclerView.v> ahM = new ArrayList<>();
    private ArrayList<b> ahN = new ArrayList<>();
    private ArrayList<a> ahO = new ArrayList<>();
    ArrayList<ArrayList<RecyclerView.v>> ahP = new ArrayList<>();
    ArrayList<ArrayList<b>> ahQ = new ArrayList<>();
    ArrayList<ArrayList<a>> ahR = new ArrayList<>();
    ArrayList<RecyclerView.v> ahS = new ArrayList<>();
    ArrayList<RecyclerView.v> ahT = new ArrayList<>();
    ArrayList<RecyclerView.v> ahU = new ArrayList<>();
    ArrayList<RecyclerView.v> ahV = new ArrayList<>();

    private static class b {
        public int aik;
        public int ail;
        public int aim;
        public int ain;
        public RecyclerView.v aio;

        b(RecyclerView.v vVar, int i, int i2, int i3, int i4) {
            this.aio = vVar;
            this.aik = i;
            this.ail = i2;
            this.aim = i3;
            this.ain = i4;
        }
    }

    private static class a {
        public RecyclerView.v aii;
        public RecyclerView.v aij;
        public int aik;
        public int ail;
        public int aim;
        public int ain;

        private a(RecyclerView.v vVar, RecyclerView.v vVar2) {
            this.aii = vVar;
            this.aij = vVar2;
        }

        a(RecyclerView.v vVar, RecyclerView.v vVar2, int i, int i2, int i3, int i4) {
            this(vVar, vVar2);
            this.aik = i;
            this.ail = i2;
            this.aim = i3;
            this.ain = i4;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.aii + ", newHolder=" + this.aij + ", fromX=" + this.aik + ", fromY=" + this.ail + ", toX=" + this.aim + ", toY=" + this.ain + '}';
        }
    }

    @Override // android.support.v7.widget.RecyclerView.f
    public void nm() {
        boolean z = !this.ahL.isEmpty();
        boolean z2 = !this.ahN.isEmpty();
        boolean z3 = !this.ahO.isEmpty();
        boolean z4 = !this.ahM.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<RecyclerView.v> it = this.ahL.iterator();
            while (it.hasNext()) {
                b(it.next());
            }
            this.ahL.clear();
            if (z2) {
                final ArrayList<b> arrayList = new ArrayList<>();
                arrayList.addAll(this.ahN);
                this.ahQ.add(arrayList);
                this.ahN.clear();
                Runnable runnable = new Runnable() { // from class: android.support.v7.widget.ab.1
                    @Override // java.lang.Runnable
                    public void run() {
                        for (b bVar : arrayList) {
                            ab.this.b(bVar.aio, bVar.aik, bVar.ail, bVar.aim, bVar.ain);
                        }
                        arrayList.clear();
                        ab.this.ahQ.remove(arrayList);
                    }
                };
                if (z) {
                    android.support.v4.view.t.a(arrayList.get(0).aio.itemView, runnable, pd());
                } else {
                    runnable.run();
                }
            }
            if (z3) {
                final ArrayList<a> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.ahO);
                this.ahR.add(arrayList2);
                this.ahO.clear();
                Runnable runnable2 = new Runnable() { // from class: android.support.v7.widget.ab.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            ab.this.a((a) it2.next());
                        }
                        arrayList2.clear();
                        ab.this.ahR.remove(arrayList2);
                    }
                };
                if (z) {
                    android.support.v4.view.t.a(arrayList2.get(0).aii.itemView, runnable2, pd());
                } else {
                    runnable2.run();
                }
            }
            if (z4) {
                final ArrayList<RecyclerView.v> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.ahM);
                this.ahP.add(arrayList3);
                this.ahM.clear();
                Runnable runnable3 = new Runnable() { // from class: android.support.v7.widget.ab.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            ab.this.d((RecyclerView.v) it2.next());
                        }
                        arrayList3.clear();
                        ab.this.ahP.remove(arrayList3);
                    }
                };
                if (z || z2 || z3) {
                    android.support.v4.view.t.a(arrayList3.get(0).itemView, runnable3, (z ? pd() : 0L) + Math.max(z2 ? pb() : 0L, z3 ? pe() : 0L));
                } else {
                    runnable3.run();
                }
            }
        }
    }

    @Override // android.support.v7.widget.aw
    public boolean a(RecyclerView.v vVar) {
        f(vVar);
        this.ahL.add(vVar);
        return true;
    }

    private void b(final RecyclerView.v vVar) {
        final View view = vVar.itemView;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.ahU.add(vVar);
        viewPropertyAnimatorAnimate.setDuration(pd()).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: android.support.v7.widget.ab.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ab.this.A(vVar);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                view.setAlpha(1.0f);
                ab.this.x(vVar);
                ab.this.ahU.remove(vVar);
                ab.this.nn();
            }
        }).start();
    }

    @Override // android.support.v7.widget.aw
    public boolean c(RecyclerView.v vVar) {
        f(vVar);
        vVar.itemView.setAlpha(0.0f);
        this.ahM.add(vVar);
        return true;
    }

    void d(final RecyclerView.v vVar) {
        final View view = vVar.itemView;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.ahS.add(vVar);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(pc()).setListener(new AnimatorListenerAdapter() { // from class: android.support.v7.widget.ab.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ab.this.C(vVar);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                view.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                ab.this.z(vVar);
                ab.this.ahS.remove(vVar);
                ab.this.nn();
            }
        }).start();
    }

    @Override // android.support.v7.widget.aw
    public boolean a(RecyclerView.v vVar, int i, int i2, int i3, int i4) {
        View view = vVar.itemView;
        int translationX = i + ((int) vVar.itemView.getTranslationX());
        int translationY = i2 + ((int) vVar.itemView.getTranslationY());
        f(vVar);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            y(vVar);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.ahN.add(new b(vVar, translationX, translationY, i3, i4));
        return true;
    }

    void b(final RecyclerView.v vVar, int i, int i2, int i3, int i4) {
        final View view = vVar.itemView;
        final int i5 = i3 - i;
        final int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.ahT.add(vVar);
        viewPropertyAnimatorAnimate.setDuration(pb()).setListener(new AnimatorListenerAdapter() { // from class: android.support.v7.widget.ab.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ab.this.B(vVar);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (i5 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i6 != 0) {
                    view.setTranslationY(0.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                ab.this.y(vVar);
                ab.this.ahT.remove(vVar);
                ab.this.nn();
            }
        }).start();
    }

    @Override // android.support.v7.widget.aw
    public boolean a(RecyclerView.v vVar, RecyclerView.v vVar2, int i, int i2, int i3, int i4) {
        if (vVar == vVar2) {
            return a(vVar, i, i2, i3, i4);
        }
        float translationX = vVar.itemView.getTranslationX();
        float translationY = vVar.itemView.getTranslationY();
        float alpha = vVar.itemView.getAlpha();
        f(vVar);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        vVar.itemView.setTranslationX(translationX);
        vVar.itemView.setTranslationY(translationY);
        vVar.itemView.setAlpha(alpha);
        if (vVar2 != null) {
            f(vVar2);
            vVar2.itemView.setTranslationX(-i5);
            vVar2.itemView.setTranslationY(-i6);
            vVar2.itemView.setAlpha(0.0f);
        }
        this.ahO.add(new a(vVar, vVar2, i, i2, i3, i4));
        return true;
    }

    void a(final a aVar) {
        RecyclerView.v vVar = aVar.aii;
        final View view = vVar == null ? null : vVar.itemView;
        RecyclerView.v vVar2 = aVar.aij;
        final View view2 = vVar2 != null ? vVar2.itemView : null;
        if (view != null) {
            final ViewPropertyAnimator duration = view.animate().setDuration(pe());
            this.ahV.add(aVar.aii);
            duration.translationX(aVar.aim - aVar.aik);
            duration.translationY(aVar.ain - aVar.ail);
            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: android.support.v7.widget.ab.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    ab.this.c(aVar.aii, true);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    duration.setListener(null);
                    view.setAlpha(1.0f);
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    ab.this.b(aVar.aii, true);
                    ab.this.ahV.remove(aVar.aii);
                    ab.this.nn();
                }
            }).start();
        }
        if (view2 != null) {
            final ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.ahV.add(aVar.aij);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(pe()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: android.support.v7.widget.ab.8
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    ab.this.c(aVar.aij, false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    viewPropertyAnimatorAnimate.setListener(null);
                    view2.setAlpha(1.0f);
                    view2.setTranslationX(0.0f);
                    view2.setTranslationY(0.0f);
                    ab.this.b(aVar.aij, false);
                    ab.this.ahV.remove(aVar.aij);
                    ab.this.nn();
                }
            }).start();
        }
    }

    private void a(List<a> list, RecyclerView.v vVar) {
        for (int size = list.size() - 1; size >= 0; size--) {
            a aVar = list.get(size);
            if (a(aVar, vVar) && aVar.aii == null && aVar.aij == null) {
                list.remove(aVar);
            }
        }
    }

    private void b(a aVar) {
        if (aVar.aii != null) {
            a(aVar, aVar.aii);
        }
        if (aVar.aij != null) {
            a(aVar, aVar.aij);
        }
    }

    private boolean a(a aVar, RecyclerView.v vVar) {
        boolean z = false;
        if (aVar.aij == vVar) {
            aVar.aij = null;
        } else {
            if (aVar.aii != vVar) {
                return false;
            }
            aVar.aii = null;
            z = true;
        }
        vVar.itemView.setAlpha(1.0f);
        vVar.itemView.setTranslationX(0.0f);
        vVar.itemView.setTranslationY(0.0f);
        b(vVar, z);
        return true;
    }

    @Override // android.support.v7.widget.RecyclerView.f
    public void e(RecyclerView.v vVar) {
        View view = vVar.itemView;
        view.animate().cancel();
        int size = this.ahN.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.ahN.get(size).aio == vVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                y(vVar);
                this.ahN.remove(size);
            }
        }
        a(this.ahO, vVar);
        if (this.ahL.remove(vVar)) {
            view.setAlpha(1.0f);
            x(vVar);
        }
        if (this.ahM.remove(vVar)) {
            view.setAlpha(1.0f);
            z(vVar);
        }
        for (int size2 = this.ahR.size() - 1; size2 >= 0; size2--) {
            ArrayList<a> arrayList = this.ahR.get(size2);
            a(arrayList, vVar);
            if (arrayList.isEmpty()) {
                this.ahR.remove(size2);
            }
        }
        for (int size3 = this.ahQ.size() - 1; size3 >= 0; size3--) {
            ArrayList<b> arrayList2 = this.ahQ.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (arrayList2.get(size4).aio == vVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    y(vVar);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.ahQ.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.ahP.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.v> arrayList3 = this.ahP.get(size5);
            if (arrayList3.remove(vVar)) {
                view.setAlpha(1.0f);
                z(vVar);
                if (arrayList3.isEmpty()) {
                    this.ahP.remove(size5);
                }
            }
        }
        this.ahU.remove(vVar);
        this.ahS.remove(vVar);
        this.ahV.remove(vVar);
        this.ahT.remove(vVar);
        nn();
    }

    private void f(RecyclerView.v vVar) {
        if (ahK == null) {
            ahK = new ValueAnimator().getInterpolator();
        }
        vVar.itemView.animate().setInterpolator(ahK);
        e(vVar);
    }

    @Override // android.support.v7.widget.RecyclerView.f
    public boolean isRunning() {
        return (this.ahM.isEmpty() && this.ahO.isEmpty() && this.ahN.isEmpty() && this.ahL.isEmpty() && this.ahT.isEmpty() && this.ahU.isEmpty() && this.ahS.isEmpty() && this.ahV.isEmpty() && this.ahQ.isEmpty() && this.ahP.isEmpty() && this.ahR.isEmpty()) ? false : true;
    }

    void nn() {
        if (isRunning()) {
            return;
        }
        pf();
    }

    @Override // android.support.v7.widget.RecyclerView.f
    public void no() {
        int size = this.ahN.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            b bVar = this.ahN.get(size);
            View view = bVar.aio.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            y(bVar.aio);
            this.ahN.remove(size);
        }
        for (int size2 = this.ahL.size() - 1; size2 >= 0; size2--) {
            x(this.ahL.get(size2));
            this.ahL.remove(size2);
        }
        int size3 = this.ahM.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.v vVar = this.ahM.get(size3);
            vVar.itemView.setAlpha(1.0f);
            z(vVar);
            this.ahM.remove(size3);
        }
        for (int size4 = this.ahO.size() - 1; size4 >= 0; size4--) {
            b(this.ahO.get(size4));
        }
        this.ahO.clear();
        if (isRunning()) {
            for (int size5 = this.ahQ.size() - 1; size5 >= 0; size5--) {
                ArrayList<b> arrayList = this.ahQ.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    b bVar2 = arrayList.get(size6);
                    View view2 = bVar2.aio.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    y(bVar2.aio);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.ahQ.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.ahP.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.v> arrayList2 = this.ahP.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.v vVar2 = arrayList2.get(size8);
                    vVar2.itemView.setAlpha(1.0f);
                    z(vVar2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.ahP.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.ahR.size() - 1; size9 >= 0; size9--) {
                ArrayList<a> arrayList3 = this.ahR.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    b(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.ahR.remove(arrayList3);
                    }
                }
            }
            n(this.ahU);
            n(this.ahT);
            n(this.ahS);
            n(this.ahV);
            pf();
        }
    }

    void n(List<RecyclerView.v> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.f
    public boolean a(RecyclerView.v vVar, List<Object> list) {
        return !list.isEmpty() || super.a(vVar, list);
    }
}
