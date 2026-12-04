package android.support.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FragmentTransitionSupport extends android.support.v4.app.r {
    @Override // android.support.v4.app.r
    public boolean r(Object obj) {
        return obj instanceof Transition;
    }

    @Override // android.support.v4.app.r
    public Object s(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // android.support.v4.app.r
    public Object t(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.h((Transition) obj);
        return transitionSet;
    }

    @Override // android.support.v4.app.r
    public void a(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            a(targets, arrayList.get(i));
        }
        targets.add(view);
        arrayList.add(view);
        a(transitionSet, arrayList);
    }

    @Override // android.support.v4.app.r
    public void a(Object obj, View view) {
        if (view != null) {
            final Rect rect = new Rect();
            e(view, rect);
            ((Transition) obj).a(new Transition.b() { // from class: android.support.transition.FragmentTransitionSupport.1
                @Override // android.support.transition.Transition.b
                public Rect e(Transition transition) {
                    return rect;
                }
            });
        }
    }

    @Override // android.support.v4.app.r
    public void a(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                a(transitionSet.aU(i), arrayList);
                i++;
            }
            return;
        }
        if (d(transition) || !h(transition.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            transition.O(arrayList.get(i));
            i++;
        }
    }

    private static boolean d(Transition transition) {
        return (h(transition.getTargetIds()) && h(transition.getTargetNames()) && h(transition.getTargetTypes())) ? false : true;
    }

    @Override // android.support.v4.app.r
    public Object a(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.h((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.h((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.h((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // android.support.v4.app.r
    public void b(Object obj, final View view, final ArrayList<View> arrayList) {
        ((Transition) obj).a(new Transition.c() { // from class: android.support.transition.FragmentTransitionSupport.2
            @Override // android.support.transition.Transition.c
            public void b(Transition transition) {
            }

            @Override // android.support.transition.Transition.c
            public void c(Transition transition) {
            }

            @Override // android.support.transition.Transition.c
            public void f(Transition transition) {
            }

            @Override // android.support.transition.Transition.c
            public void a(Transition transition) {
                transition.b(this);
                view.setVisibility(8);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((View) arrayList.get(i)).setVisibility(0);
                }
            }
        });
    }

    @Override // android.support.v4.app.r
    public Object b(Object obj, Object obj2, Object obj3) {
        Transition transitionAT = (Transition) obj;
        Transition transition = (Transition) obj2;
        Transition transition2 = (Transition) obj3;
        if (transitionAT != null && transition != null) {
            transitionAT = new TransitionSet().h(transitionAT).h(transition).aT(1);
        } else if (transitionAT == null) {
            transitionAT = transition != null ? transition : null;
        }
        if (transition2 == null) {
            return transitionAT;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (transitionAT != null) {
            transitionSet.h(transitionAT);
        }
        transitionSet.h(transition2);
        return transitionSet;
    }

    @Override // android.support.v4.app.r
    public void a(ViewGroup viewGroup, Object obj) {
        ae.c(viewGroup, (Transition) obj);
    }

    @Override // android.support.v4.app.r
    public void a(Object obj, final Object obj2, final ArrayList<View> arrayList, final Object obj3, final ArrayList<View> arrayList2, final Object obj4, final ArrayList<View> arrayList3) {
        ((Transition) obj).a(new Transition.c() { // from class: android.support.transition.FragmentTransitionSupport.3
            @Override // android.support.transition.Transition.c
            public void a(Transition transition) {
            }

            @Override // android.support.transition.Transition.c
            public void b(Transition transition) {
            }

            @Override // android.support.transition.Transition.c
            public void c(Transition transition) {
            }

            @Override // android.support.transition.Transition.c
            public void f(Transition transition) {
                Object obj5 = obj2;
                if (obj5 != null) {
                    FragmentTransitionSupport.this.b(obj5, arrayList, (ArrayList<View>) null);
                }
                Object obj6 = obj3;
                if (obj6 != null) {
                    FragmentTransitionSupport.this.b(obj6, arrayList2, (ArrayList<View>) null);
                }
                Object obj7 = obj4;
                if (obj7 != null) {
                    FragmentTransitionSupport.this.b(obj7, arrayList3, (ArrayList<View>) null);
                }
            }
        });
    }

    @Override // android.support.v4.app.r
    public void a(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            b((Object) transitionSet, arrayList, arrayList2);
        }
    }

    @Override // android.support.v4.app.r
    public void b(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                b((Object) transitionSet.aU(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (d(transition)) {
            return;
        }
        List<View> targets = transition.getTargets();
        if (targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                transition.O(arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                transition.P(arrayList.get(size2));
            }
        }
    }

    @Override // android.support.v4.app.r
    public void b(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).O(view);
        }
    }

    @Override // android.support.v4.app.r
    public void c(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).P(view);
        }
    }

    @Override // android.support.v4.app.r
    public void a(Object obj, final Rect rect) {
        if (obj != null) {
            ((Transition) obj).a(new Transition.b() { // from class: android.support.transition.FragmentTransitionSupport.4
                @Override // android.support.transition.Transition.b
                public Rect e(Transition transition) {
                    Rect rect2 = rect;
                    if (rect2 == null || rect2.isEmpty()) {
                        return null;
                    }
                    return rect;
                }
            });
        }
    }
}
