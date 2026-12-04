package android.support.transition;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class TransitionSet extends Transition {
    private ArrayList<Transition> zE;
    private boolean zF;
    private int zG;
    private boolean zH;

    static /* synthetic */ int b(TransitionSet transitionSet) {
        int i = transitionSet.zG - 1;
        transitionSet.zG = i;
        return i;
    }

    public TransitionSet() {
        this.zE = new ArrayList<>();
        this.zF = true;
        this.zH = false;
    }

    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.zE = new ArrayList<>();
        this.zF = true;
        this.zH = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.yL);
        aT(android.support.v4.content.a.c.a(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "transitionOrdering", 0, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public TransitionSet aT(int i) {
        switch (i) {
            case 0:
                this.zF = true;
                return this;
            case 1:
                this.zF = false;
                return this;
            default:
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
        }
    }

    public TransitionSet h(Transition transition) {
        this.zE.add(transition);
        transition.zf = this;
        if (this.mDuration >= 0) {
            transition.g(this.mDuration);
        }
        return this;
    }

    public int getTransitionCount() {
        return this.zE.size();
    }

    public Transition aU(int i) {
        if (i < 0 || i >= this.zE.size()) {
            return null;
        }
        return this.zE.get(i);
    }

    @Override // android.support.transition.Transition
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public TransitionSet g(long j) {
        super.g(j);
        if (this.mDuration >= 0) {
            int size = this.zE.size();
            for (int i = 0; i < size; i++) {
                this.zE.get(i).g(j);
            }
        }
        return this;
    }

    @Override // android.support.transition.Transition
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public TransitionSet h(long j) {
        return (TransitionSet) super.h(j);
    }

    @Override // android.support.transition.Transition
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TransitionSet a(TimeInterpolator timeInterpolator) {
        return (TransitionSet) super.a(timeInterpolator);
    }

    @Override // android.support.transition.Transition
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public TransitionSet O(View view) {
        for (int i = 0; i < this.zE.size(); i++) {
            this.zE.get(i).O(view);
        }
        return (TransitionSet) super.O(view);
    }

    @Override // android.support.transition.Transition
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public TransitionSet a(Transition.c cVar) {
        return (TransitionSet) super.a(cVar);
    }

    @Override // android.support.transition.Transition
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public TransitionSet P(View view) {
        for (int i = 0; i < this.zE.size(); i++) {
            this.zE.get(i).P(view);
        }
        return (TransitionSet) super.P(view);
    }

    @Override // android.support.transition.Transition
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public TransitionSet b(Transition.c cVar) {
        return (TransitionSet) super.b(cVar);
    }

    private void eH() {
        a aVar = new a(this);
        Iterator<Transition> it = this.zE.iterator();
        while (it.hasNext()) {
            it.next().a(aVar);
        }
        this.zG = this.zE.size();
    }

    static class a extends ad {
        TransitionSet zK;

        a(TransitionSet transitionSet) {
            this.zK = transitionSet;
        }

        @Override // android.support.transition.ad, android.support.transition.Transition.c
        public void f(Transition transition) {
            if (this.zK.zH) {
                return;
            }
            this.zK.start();
            this.zK.zH = true;
        }

        @Override // android.support.transition.ad, android.support.transition.Transition.c
        public void a(Transition transition) {
            TransitionSet.b(this.zK);
            if (this.zK.zG == 0) {
                this.zK.zH = false;
                this.zK.end();
            }
            transition.b(this);
        }
    }

    @Override // android.support.transition.Transition
    protected void a(ViewGroup viewGroup, ai aiVar, ai aiVar2, ArrayList<ah> arrayList, ArrayList<ah> arrayList2) {
        long startDelay = getStartDelay();
        int size = this.zE.size();
        for (int i = 0; i < size; i++) {
            Transition transition = this.zE.get(i);
            if (startDelay > 0 && (this.zF || i == 0)) {
                long startDelay2 = transition.getStartDelay();
                if (startDelay2 > 0) {
                    transition.h(startDelay2 + startDelay);
                } else {
                    transition.h(startDelay);
                }
            }
            transition.a(viewGroup, aiVar, aiVar2, arrayList, arrayList2);
        }
    }

    @Override // android.support.transition.Transition
    protected void eB() {
        if (this.zE.isEmpty()) {
            start();
            end();
            return;
        }
        eH();
        if (!this.zF) {
            for (int i = 1; i < this.zE.size(); i++) {
                Transition transition = this.zE.get(i - 1);
                final Transition transition2 = this.zE.get(i);
                transition.a(new ad() { // from class: android.support.transition.TransitionSet.1
                    @Override // android.support.transition.ad, android.support.transition.Transition.c
                    public void a(Transition transition3) {
                        transition2.eB();
                        transition3.b(this);
                    }
                });
            }
            Transition transition3 = this.zE.get(0);
            if (transition3 != null) {
                transition3.eB();
                return;
            }
            return;
        }
        Iterator<Transition> it = this.zE.iterator();
        while (it.hasNext()) {
            it.next().eB();
        }
    }

    @Override // android.support.transition.Transition
    public void a(ah ahVar) {
        if (N(ahVar.view)) {
            for (Transition transition : this.zE) {
                if (transition.N(ahVar.view)) {
                    transition.a(ahVar);
                    ahVar.zN.add(transition);
                }
            }
        }
    }

    @Override // android.support.transition.Transition
    public void b(ah ahVar) {
        if (N(ahVar.view)) {
            for (Transition transition : this.zE) {
                if (transition.N(ahVar.view)) {
                    transition.b(ahVar);
                    ahVar.zN.add(transition);
                }
            }
        }
    }

    @Override // android.support.transition.Transition
    void d(ah ahVar) {
        super.d(ahVar);
        int size = this.zE.size();
        for (int i = 0; i < size; i++) {
            this.zE.get(i).d(ahVar);
        }
    }

    @Override // android.support.transition.Transition
    public void Q(View view) {
        super.Q(view);
        int size = this.zE.size();
        for (int i = 0; i < size; i++) {
            this.zE.get(i).Q(view);
        }
    }

    @Override // android.support.transition.Transition
    public void R(View view) {
        super.R(view);
        int size = this.zE.size();
        for (int i = 0; i < size; i++) {
            this.zE.get(i).R(view);
        }
    }

    @Override // android.support.transition.Transition
    public void a(af afVar) {
        super.a(afVar);
        int size = this.zE.size();
        for (int i = 0; i < size; i++) {
            this.zE.get(i).a(afVar);
        }
    }

    @Override // android.support.transition.Transition
    public void a(Transition.b bVar) {
        super.a(bVar);
        int size = this.zE.size();
        for (int i = 0; i < size; i++) {
            this.zE.get(i).a(bVar);
        }
    }

    @Override // android.support.transition.Transition
    String toString(String str) {
        String string = super.toString(str);
        for (int i = 0; i < this.zE.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append("\n");
            sb.append(this.zE.get(i).toString(str + "  "));
            string = sb.toString();
        }
        return string;
    }

    @Override // android.support.transition.Transition
    /* JADX INFO: renamed from: eD */
    public Transition clone() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.zE = new ArrayList<>();
        int size = this.zE.size();
        for (int i = 0; i < size; i++) {
            transitionSet.h(this.zE.get(i).clone());
        }
        return transitionSet;
    }
}
