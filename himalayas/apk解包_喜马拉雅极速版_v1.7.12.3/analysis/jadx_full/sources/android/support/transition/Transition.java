package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public abstract class Transition implements Cloneable {
    private static final int[] yO = {2, 1, 3, 4};
    private static final PathMotion yP = new PathMotion() { // from class: android.support.transition.Transition.1
        @Override // android.support.transition.PathMotion
        public Path getPath(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    };
    private static ThreadLocal<android.support.v4.f.a<Animator, a>> zj = new ThreadLocal<>();
    private ArrayList<ah> zh;
    private ArrayList<ah> zi;
    af zq;
    private b zr;
    private android.support.v4.f.a<String, String> zs;
    private String mName = getClass().getName();
    private long yQ = -1;
    long mDuration = -1;
    private TimeInterpolator yR = null;
    ArrayList<Integer> yS = new ArrayList<>();
    ArrayList<View> yT = new ArrayList<>();
    private ArrayList<String> yU = null;
    private ArrayList<Class> yV = null;
    private ArrayList<Integer> yW = null;
    private ArrayList<View> yX = null;
    private ArrayList<Class> yY = null;
    private ArrayList<String> yZ = null;
    private ArrayList<Integer> za = null;
    private ArrayList<View> zb = null;
    private ArrayList<Class> zc = null;
    private ai zd = new ai();
    private ai ze = new ai();
    TransitionSet zf = null;
    private int[] zg = yO;
    private ViewGroup ys = null;
    boolean zk = false;
    private ArrayList<Animator> zl = new ArrayList<>();
    private int zm = 0;
    private boolean zn = false;
    private boolean zo = false;
    private ArrayList<c> zp = null;
    private ArrayList<Animator> uc = new ArrayList<>();
    private PathMotion zt = yP;

    public static abstract class b {
        public abstract Rect e(Transition transition);
    }

    public interface c {
        void a(Transition transition);

        void b(Transition transition);

        void c(Transition transition);

        void f(Transition transition);
    }

    private static boolean aS(int i) {
        return i >= 1 && i <= 4;
    }

    public Animator a(ViewGroup viewGroup, ah ahVar, ah ahVar2) {
        return null;
    }

    public abstract void a(ah ahVar);

    public abstract void b(ah ahVar);

    public String[] getTransitionProperties() {
        return null;
    }

    public Transition() {
    }

    public Transition(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.yF);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long jA = android.support.v4.content.a.c.a(typedArrayObtainStyledAttributes, (XmlPullParser) xmlResourceParser, "duration", 1, -1);
        if (jA >= 0) {
            g(jA);
        }
        long jA2 = android.support.v4.content.a.c.a(typedArrayObtainStyledAttributes, (XmlPullParser) xmlResourceParser, "startDelay", 2, -1);
        if (jA2 > 0) {
            h(jA2);
        }
        int iC = android.support.v4.content.a.c.c(typedArrayObtainStyledAttributes, xmlResourceParser, "interpolator", 0, 0);
        if (iC > 0) {
            a(AnimationUtils.loadInterpolator(context, iC));
        }
        String strA = android.support.v4.content.a.c.a(typedArrayObtainStyledAttributes, xmlResourceParser, "matchOrder", 3);
        if (strA != null) {
            setMatchOrder(W(strA));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private static int[] W(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, Constants.ACCEPT_TIME_SEPARATOR_SP);
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String strTrim = stringTokenizer.nextToken().trim();
            if ("id".equalsIgnoreCase(strTrim)) {
                iArr[i] = 3;
            } else if ("instance".equalsIgnoreCase(strTrim)) {
                iArr[i] = 1;
            } else if ("name".equalsIgnoreCase(strTrim)) {
                iArr[i] = 2;
            } else if (com.ximalaya.ting.android.host.xdcs.a.b.ITEM_ID.equalsIgnoreCase(strTrim)) {
                iArr[i] = 4;
            } else if (strTrim.isEmpty()) {
                int[] iArr2 = new int[iArr.length - 1];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                i--;
                iArr = iArr2;
            } else {
                throw new InflateException("Unknown match type in matchOrder: '" + strTrim + "'");
            }
            i++;
        }
        return iArr;
    }

    public Transition g(long j) {
        this.mDuration = j;
        return this;
    }

    public long getDuration() {
        return this.mDuration;
    }

    public Transition h(long j) {
        this.yQ = j;
        return this;
    }

    public long getStartDelay() {
        return this.yQ;
    }

    public Transition a(TimeInterpolator timeInterpolator) {
        this.yR = timeInterpolator;
        return this;
    }

    public TimeInterpolator getInterpolator() {
        return this.yR;
    }

    public void setMatchOrder(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.zg = yO;
            return;
        }
        for (int i = 0; i < iArr.length; i++) {
            if (!aS(iArr[i])) {
                throw new IllegalArgumentException("matches contains invalid value");
            }
            if (c(iArr, i)) {
                throw new IllegalArgumentException("matches contains a duplicate value");
            }
        }
        this.zg = (int[]) iArr.clone();
    }

    private static boolean c(int[] iArr, int i) {
        int i2 = iArr[i];
        for (int i3 = 0; i3 < i; i3++) {
            if (iArr[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    private void a(android.support.v4.f.a<View, ah> aVar, android.support.v4.f.a<View, ah> aVar2) {
        ah ahVarRemove;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View viewKeyAt = aVar.keyAt(size);
            if (viewKeyAt != null && N(viewKeyAt) && (ahVarRemove = aVar2.remove(viewKeyAt)) != null && ahVarRemove.view != null && N(ahVarRemove.view)) {
                this.zh.add(aVar.removeAt(size));
                this.zi.add(ahVarRemove);
            }
        }
    }

    private void a(android.support.v4.f.a<View, ah> aVar, android.support.v4.f.a<View, ah> aVar2, android.support.v4.f.f<View> fVar, android.support.v4.f.f<View> fVar2) {
        View view;
        int size = fVar.size();
        for (int i = 0; i < size; i++) {
            View viewValueAt = fVar.valueAt(i);
            if (viewValueAt != null && N(viewValueAt) && (view = fVar2.get(fVar.keyAt(i))) != null && N(view)) {
                ah ahVar = aVar.get(viewValueAt);
                ah ahVar2 = aVar2.get(view);
                if (ahVar != null && ahVar2 != null) {
                    this.zh.add(ahVar);
                    this.zi.add(ahVar2);
                    aVar.remove(viewValueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void a(android.support.v4.f.a<View, ah> aVar, android.support.v4.f.a<View, ah> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View viewValueAt = sparseArray.valueAt(i);
            if (viewValueAt != null && N(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && N(view)) {
                ah ahVar = aVar.get(viewValueAt);
                ah ahVar2 = aVar2.get(view);
                if (ahVar != null && ahVar2 != null) {
                    this.zh.add(ahVar);
                    this.zi.add(ahVar2);
                    aVar.remove(viewValueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void a(android.support.v4.f.a<View, ah> aVar, android.support.v4.f.a<View, ah> aVar2, android.support.v4.f.a<String, View> aVar3, android.support.v4.f.a<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i = 0; i < size; i++) {
            View viewValueAt = aVar3.valueAt(i);
            if (viewValueAt != null && N(viewValueAt) && (view = aVar4.get(aVar3.keyAt(i))) != null && N(view)) {
                ah ahVar = aVar.get(viewValueAt);
                ah ahVar2 = aVar2.get(view);
                if (ahVar != null && ahVar2 != null) {
                    this.zh.add(ahVar);
                    this.zi.add(ahVar2);
                    aVar.remove(viewValueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void b(android.support.v4.f.a<View, ah> aVar, android.support.v4.f.a<View, ah> aVar2) {
        for (int i = 0; i < aVar.size(); i++) {
            ah ahVarValueAt = aVar.valueAt(i);
            if (N(ahVarValueAt.view)) {
                this.zh.add(ahVarValueAt);
                this.zi.add(null);
            }
        }
        for (int i2 = 0; i2 < aVar2.size(); i2++) {
            ah ahVarValueAt2 = aVar2.valueAt(i2);
            if (N(ahVarValueAt2.view)) {
                this.zi.add(ahVarValueAt2);
                this.zh.add(null);
            }
        }
    }

    private void a(ai aiVar, ai aiVar2) {
        android.support.v4.f.a<View, ah> aVar = new android.support.v4.f.a<>(aiVar.zO);
        android.support.v4.f.a<View, ah> aVar2 = new android.support.v4.f.a<>(aiVar2.zO);
        int i = 0;
        while (true) {
            int[] iArr = this.zg;
            if (i < iArr.length) {
                switch (iArr[i]) {
                    case 1:
                        a(aVar, aVar2);
                        break;
                    case 2:
                        a(aVar, aVar2, aiVar.zR, aiVar2.zR);
                        break;
                    case 3:
                        a(aVar, aVar2, aiVar.zP, aiVar2.zP);
                        break;
                    case 4:
                        a(aVar, aVar2, aiVar.zQ, aiVar2.zQ);
                        break;
                }
                i++;
            } else {
                b(aVar, aVar2);
                return;
            }
        }
    }

    protected void a(ViewGroup viewGroup, ai aiVar, ai aiVar2, ArrayList<ah> arrayList, ArrayList<ah> arrayList2) {
        int i;
        int i2;
        View view;
        Animator animator;
        ah ahVar;
        long jMin;
        Animator animator2;
        ah ahVar2;
        android.support.v4.f.a<Animator, a> aVarEA = eA();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        long j = Long.MAX_VALUE;
        int i3 = 0;
        while (i3 < size) {
            ah ahVar3 = arrayList.get(i3);
            ah ahVar4 = arrayList2.get(i3);
            if (ahVar3 != null && !ahVar3.zN.contains(this)) {
                ahVar3 = null;
            }
            if (ahVar4 != null && !ahVar4.zN.contains(this)) {
                ahVar4 = null;
            }
            if (ahVar3 == null && ahVar4 == null) {
                i = size;
                i2 = i3;
            } else if (ahVar3 == null || ahVar4 == null || b(ahVar3, ahVar4)) {
                Animator animatorA = a(viewGroup, ahVar3, ahVar4);
                if (animatorA != null) {
                    if (ahVar4 != null) {
                        view = ahVar4.view;
                        String[] transitionProperties = getTransitionProperties();
                        if (view == null || transitionProperties == null || transitionProperties.length <= 0) {
                            i = size;
                            i2 = i3;
                            animator2 = animatorA;
                            ahVar2 = null;
                        } else {
                            ahVar2 = new ah();
                            ahVar2.view = view;
                            i = size;
                            ah ahVar5 = aiVar2.zO.get(view);
                            if (ahVar5 != null) {
                                int i4 = 0;
                                while (i4 < transitionProperties.length) {
                                    ahVar2.values.put(transitionProperties[i4], ahVar5.values.get(transitionProperties[i4]));
                                    i4++;
                                    i3 = i3;
                                    ahVar5 = ahVar5;
                                }
                                i2 = i3;
                            } else {
                                i2 = i3;
                            }
                            int size2 = aVarEA.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= size2) {
                                    animator2 = animatorA;
                                    break;
                                }
                                a aVar = aVarEA.get(aVarEA.keyAt(i5));
                                if (aVar.zw != null && aVar.mV == view && aVar.mName.equals(getName()) && aVar.zw.equals(ahVar2)) {
                                    animator2 = null;
                                    break;
                                }
                                i5++;
                            }
                        }
                        animator = animator2;
                        ahVar = ahVar2;
                    } else {
                        i = size;
                        i2 = i3;
                        view = ahVar3.view;
                        animator = animatorA;
                        ahVar = null;
                    }
                    if (animator != null) {
                        af afVar = this.zq;
                        if (afVar != null) {
                            long jA = afVar.a(viewGroup, this, ahVar3, ahVar4);
                            sparseIntArray.put(this.uc.size(), (int) jA);
                            jMin = Math.min(jA, j);
                        } else {
                            jMin = j;
                        }
                        aVarEA.put(animator, new a(view, getName(), this, au.X(viewGroup), ahVar));
                        this.uc.add(animator);
                        j = jMin;
                    }
                } else {
                    i = size;
                    i2 = i3;
                }
            } else {
                i = size;
                i2 = i3;
            }
            i3 = i2 + 1;
            size = i;
        }
        if (j != 0) {
            for (int i6 = 0; i6 < sparseIntArray.size(); i6++) {
                Animator animator3 = this.uc.get(sparseIntArray.keyAt(i6));
                animator3.setStartDelay((((long) sparseIntArray.valueAt(i6)) - j) + animator3.getStartDelay());
            }
        }
    }

    boolean N(View view) {
        ArrayList<Class> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.yW;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.yX;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class> arrayList5 = this.yY;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.yY.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.yZ != null && android.support.v4.view.t.au(view) != null && this.yZ.contains(android.support.v4.view.t.au(view))) {
            return false;
        }
        if ((this.yS.size() == 0 && this.yT.size() == 0 && (((arrayList = this.yV) == null || arrayList.isEmpty()) && ((arrayList2 = this.yU) == null || arrayList2.isEmpty()))) || this.yS.contains(Integer.valueOf(id)) || this.yT.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.yU;
        if (arrayList6 != null && arrayList6.contains(android.support.v4.view.t.au(view))) {
            return true;
        }
        if (this.yV != null) {
            for (int i2 = 0; i2 < this.yV.size(); i2++) {
                if (this.yV.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static android.support.v4.f.a<Animator, a> eA() {
        android.support.v4.f.a<Animator, a> aVar = zj.get();
        if (aVar != null) {
            return aVar;
        }
        android.support.v4.f.a<Animator, a> aVar2 = new android.support.v4.f.a<>();
        zj.set(aVar2);
        return aVar2;
    }

    protected void eB() {
        start();
        android.support.v4.f.a<Animator, a> aVarEA = eA();
        for (Animator animator : this.uc) {
            if (aVarEA.containsKey(animator)) {
                start();
                a(animator, aVarEA);
            }
        }
        this.uc.clear();
        end();
    }

    private void a(Animator animator, final android.support.v4.f.a<Animator, a> aVar) {
        if (animator != null) {
            animator.addListener(new AnimatorListenerAdapter() { // from class: android.support.transition.Transition.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator2) {
                    Transition.this.zl.add(animator2);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    aVar.remove(animator2);
                    Transition.this.zl.remove(animator2);
                }
            });
            d(animator);
        }
    }

    public Transition O(View view) {
        this.yT.add(view);
        return this;
    }

    public Transition P(View view) {
        this.yT.remove(view);
        return this;
    }

    public List<Integer> getTargetIds() {
        return this.yS;
    }

    public List<View> getTargets() {
        return this.yT;
    }

    public List<String> getTargetNames() {
        return this.yU;
    }

    public List<Class> getTargetTypes() {
        return this.yV;
    }

    void b(ViewGroup viewGroup, boolean z) {
        ArrayList<String> arrayList;
        ArrayList<Class> arrayList2;
        android.support.v4.f.a<String, String> aVar;
        F(z);
        if ((this.yS.size() > 0 || this.yT.size() > 0) && (((arrayList = this.yU) == null || arrayList.isEmpty()) && ((arrayList2 = this.yV) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.yS.size(); i++) {
                View viewFindViewById = viewGroup.findViewById(this.yS.get(i).intValue());
                if (viewFindViewById != null) {
                    ah ahVar = new ah();
                    ahVar.view = viewFindViewById;
                    if (z) {
                        a(ahVar);
                    } else {
                        b(ahVar);
                    }
                    ahVar.zN.add(this);
                    d(ahVar);
                    if (z) {
                        a(this.zd, viewFindViewById, ahVar);
                    } else {
                        a(this.ze, viewFindViewById, ahVar);
                    }
                }
            }
            for (int i2 = 0; i2 < this.yT.size(); i2++) {
                View view = this.yT.get(i2);
                ah ahVar2 = new ah();
                ahVar2.view = view;
                if (z) {
                    a(ahVar2);
                } else {
                    b(ahVar2);
                }
                ahVar2.zN.add(this);
                d(ahVar2);
                if (z) {
                    a(this.zd, view, ahVar2);
                } else {
                    a(this.ze, view, ahVar2);
                }
            }
        } else {
            b((View) viewGroup, z);
        }
        if (z || (aVar = this.zs) == null) {
            return;
        }
        int size = aVar.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList3.add(this.zd.zR.remove(this.zs.keyAt(i3)));
        }
        for (int i4 = 0; i4 < size; i4++) {
            View view2 = (View) arrayList3.get(i4);
            if (view2 != null) {
                this.zd.zR.put(this.zs.valueAt(i4), view2);
            }
        }
    }

    private static void a(ai aiVar, View view, ah ahVar) {
        aiVar.zO.put(view, ahVar);
        int id = view.getId();
        if (id >= 0) {
            if (aiVar.zP.indexOfKey(id) >= 0) {
                aiVar.zP.put(id, null);
            } else {
                aiVar.zP.put(id, view);
            }
        }
        String strAu = android.support.v4.view.t.au(view);
        if (strAu != null) {
            if (aiVar.zR.containsKey(strAu)) {
                aiVar.zR.put(strAu, null);
            } else {
                aiVar.zR.put(strAu, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (aiVar.zQ.indexOfKey(itemIdAtPosition) >= 0) {
                    View view2 = aiVar.zQ.get(itemIdAtPosition);
                    if (view2 != null) {
                        android.support.v4.view.t.e(view2, false);
                        aiVar.zQ.put(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                android.support.v4.view.t.e(view, true);
                aiVar.zQ.put(itemIdAtPosition, view);
            }
        }
    }

    void F(boolean z) {
        if (z) {
            this.zd.zO.clear();
            this.zd.zP.clear();
            this.zd.zQ.clear();
        } else {
            this.ze.zO.clear();
            this.ze.zP.clear();
            this.ze.zQ.clear();
        }
    }

    private void b(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.yW;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList2 = this.yX;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class> arrayList3 = this.yY;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i = 0; i < size; i++) {
                        if (this.yY.get(i).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    ah ahVar = new ah();
                    ahVar.view = view;
                    if (z) {
                        a(ahVar);
                    } else {
                        b(ahVar);
                    }
                    ahVar.zN.add(this);
                    d(ahVar);
                    if (z) {
                        a(this.zd, view, ahVar);
                    } else {
                        a(this.ze, view, ahVar);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.za;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList<View> arrayList5 = this.zb;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class> arrayList6 = this.zc;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    if (this.zc.get(i2).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                b(viewGroup.getChildAt(i3), z);
                            }
                        }
                    }
                }
            }
        }
    }

    public ah c(View view, boolean z) {
        TransitionSet transitionSet = this.zf;
        if (transitionSet != null) {
            return transitionSet.c(view, z);
        }
        return (z ? this.zd : this.ze).zO.get(view);
    }

    ah d(View view, boolean z) {
        TransitionSet transitionSet = this.zf;
        if (transitionSet != null) {
            return transitionSet.d(view, z);
        }
        ArrayList<ah> arrayList = z ? this.zh : this.zi;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            ah ahVar = arrayList.get(i2);
            if (ahVar == null) {
                return null;
            }
            if (ahVar.view == view) {
                i = i2;
                break;
            }
        }
        if (i >= 0) {
            return (z ? this.zi : this.zh).get(i);
        }
        return null;
    }

    public void Q(View view) {
        if (this.zo) {
            return;
        }
        android.support.v4.f.a<Animator, a> aVarEA = eA();
        int size = aVarEA.size();
        be beVarX = au.X(view);
        for (int i = size - 1; i >= 0; i--) {
            a aVarValueAt = aVarEA.valueAt(i);
            if (aVarValueAt.mV != null && beVarX.equals(aVarValueAt.zx)) {
                android.support.transition.a.b(aVarEA.keyAt(i));
            }
        }
        ArrayList<c> arrayList = this.zp;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.zp.clone();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((c) arrayList2.get(i2)).b(this);
            }
        }
        this.zn = true;
    }

    public void R(View view) {
        if (this.zn) {
            if (!this.zo) {
                android.support.v4.f.a<Animator, a> aVarEA = eA();
                int size = aVarEA.size();
                be beVarX = au.X(view);
                for (int i = size - 1; i >= 0; i--) {
                    a aVarValueAt = aVarEA.valueAt(i);
                    if (aVarValueAt.mV != null && beVarX.equals(aVarValueAt.zx)) {
                        android.support.transition.a.c(aVarEA.keyAt(i));
                    }
                }
                ArrayList<c> arrayList = this.zp;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.zp.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((c) arrayList2.get(i2)).c(this);
                    }
                }
            }
            this.zn = false;
        }
    }

    void h(ViewGroup viewGroup) {
        a aVar;
        this.zh = new ArrayList<>();
        this.zi = new ArrayList<>();
        a(this.zd, this.ze);
        android.support.v4.f.a<Animator, a> aVarEA = eA();
        int size = aVarEA.size();
        be beVarX = au.X(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator animatorKeyAt = aVarEA.keyAt(i);
            if (animatorKeyAt != null && (aVar = aVarEA.get(animatorKeyAt)) != null && aVar.mV != null && beVarX.equals(aVar.zx)) {
                ah ahVar = aVar.zw;
                View view = aVar.mV;
                ah ahVarC = c(view, true);
                ah ahVarD = d(view, true);
                if (!(ahVarC == null && ahVarD == null) && aVar.zy.b(ahVar, ahVarD)) {
                    if (animatorKeyAt.isRunning() || animatorKeyAt.isStarted()) {
                        animatorKeyAt.cancel();
                    } else {
                        aVarEA.remove(animatorKeyAt);
                    }
                }
            }
        }
        a(viewGroup, this.zd, this.ze, this.zh, this.zi);
        eB();
    }

    public boolean b(ah ahVar, ah ahVar2) {
        if (ahVar == null || ahVar2 == null) {
            return false;
        }
        String[] transitionProperties = getTransitionProperties();
        if (transitionProperties != null) {
            for (String str : transitionProperties) {
                if (a(ahVar, ahVar2, str)) {
                    return true;
                }
            }
            return false;
        }
        Iterator<String> it = ahVar.values.keySet().iterator();
        while (it.hasNext()) {
            if (a(ahVar, ahVar2, it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean a(ah ahVar, ah ahVar2, String str) {
        Object obj = ahVar.values.get(str);
        Object obj2 = ahVar2.values.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    protected void d(Animator animator) {
        if (animator == null) {
            end();
            return;
        }
        if (getDuration() >= 0) {
            animator.setDuration(getDuration());
        }
        if (getStartDelay() >= 0) {
            animator.setStartDelay(getStartDelay());
        }
        if (getInterpolator() != null) {
            animator.setInterpolator(getInterpolator());
        }
        animator.addListener(new AnimatorListenerAdapter() { // from class: android.support.transition.Transition.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                Transition.this.end();
                animator2.removeListener(this);
            }
        });
        animator.start();
    }

    protected void start() {
        if (this.zm == 0) {
            ArrayList<c> arrayList = this.zp;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.zp.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((c) arrayList2.get(i)).f(this);
                }
            }
            this.zo = false;
        }
        this.zm++;
    }

    protected void end() {
        this.zm--;
        if (this.zm == 0) {
            ArrayList<c> arrayList = this.zp;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.zp.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((c) arrayList2.get(i)).a(this);
                }
            }
            for (int i2 = 0; i2 < this.zd.zQ.size(); i2++) {
                View viewValueAt = this.zd.zQ.valueAt(i2);
                if (viewValueAt != null) {
                    android.support.v4.view.t.e(viewValueAt, false);
                }
            }
            for (int i3 = 0; i3 < this.ze.zQ.size(); i3++) {
                View viewValueAt2 = this.ze.zQ.valueAt(i3);
                if (viewValueAt2 != null) {
                    android.support.v4.view.t.e(viewValueAt2, false);
                }
            }
            this.zo = true;
        }
    }

    public Transition a(c cVar) {
        if (this.zp == null) {
            this.zp = new ArrayList<>();
        }
        this.zp.add(cVar);
        return this;
    }

    public Transition b(c cVar) {
        ArrayList<c> arrayList = this.zp;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(cVar);
        if (this.zp.size() == 0) {
            this.zp = null;
        }
        return this;
    }

    public PathMotion eC() {
        return this.zt;
    }

    public void a(b bVar) {
        this.zr = bVar;
    }

    public Rect getEpicenter() {
        b bVar = this.zr;
        if (bVar == null) {
            return null;
        }
        return bVar.e(this);
    }

    public void a(af afVar) {
        this.zq = afVar;
    }

    void d(ah ahVar) {
        String[] propagationProperties;
        if (this.zq == null || ahVar.values.isEmpty() || (propagationProperties = this.zq.getPropagationProperties()) == null) {
            return;
        }
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= propagationProperties.length) {
                z = true;
                break;
            } else if (!ahVar.values.containsKey(propagationProperties[i])) {
                break;
            } else {
                i++;
            }
        }
        if (z) {
            return;
        }
        this.zq.c(ahVar);
    }

    public String toString() {
        return toString("");
    }

    @Override // 
    /* JADX INFO: renamed from: eD, reason: merged with bridge method [inline-methods] */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.uc = new ArrayList<>();
            transition.zd = new ai();
            transition.ze = new ai();
            transition.zh = null;
            transition.zi = null;
            return transition;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public String getName() {
        return this.mName;
    }

    String toString(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.mDuration != -1) {
            str2 = str2 + "dur(" + this.mDuration + ") ";
        }
        if (this.yQ != -1) {
            str2 = str2 + "dly(" + this.yQ + ") ";
        }
        if (this.yR != null) {
            str2 = str2 + "interp(" + this.yR + ") ";
        }
        if (this.yS.size() <= 0 && this.yT.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.yS.size() > 0) {
            String str4 = str3;
            for (int i = 0; i < this.yS.size(); i++) {
                if (i > 0) {
                    str4 = str4 + ", ";
                }
                str4 = str4 + this.yS.get(i);
            }
            str3 = str4;
        }
        if (this.yT.size() > 0) {
            for (int i2 = 0; i2 < this.yT.size(); i2++) {
                if (i2 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.yT.get(i2);
            }
        }
        return str3 + ")";
    }

    private static class a {
        String mName;
        View mV;
        ah zw;
        be zx;
        Transition zy;

        a(View view, String str, Transition transition, be beVar, ah ahVar) {
            this.mV = view;
            this.mName = str;
            this.zw = ahVar;
            this.zx = beVar;
            this.zy = transition;
        }
    }
}
