package android.support.v4.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.Transformation;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
final class k extends j implements LayoutInflater.Factory2 {
    static boolean DEBUG = false;
    static final Interpolator DF = new DecelerateInterpolator(2.5f);
    static final Interpolator DG = new DecelerateInterpolator(1.5f);
    static final Interpolator DH = new AccelerateInterpolator(2.5f);
    static final Interpolator DI = new AccelerateInterpolator(1.5f);
    static Field Ds;
    android.support.v4.app.i Ci;
    ArrayList<i> DC;
    l DD;
    ArrayList<g> Dd;
    boolean De;
    SparseArray<Fragment> Dh;
    ArrayList<android.support.v4.app.c> Di;
    ArrayList<Fragment> Dj;
    ArrayList<android.support.v4.app.c> Dk;
    ArrayList<Integer> Dl;
    ArrayList<j.c> Dm;
    android.support.v4.app.g Dp;
    Fragment Dq;
    Fragment Dr;
    boolean Dt;
    boolean Du;
    String Dv;
    boolean Dw;
    ArrayList<android.support.v4.app.c> Dx;
    ArrayList<Boolean> Dy;
    ArrayList<Fragment> Dz;
    boolean mStopped;
    boolean vO;
    int Df = 0;
    final ArrayList<Fragment> Dg = new ArrayList<>();
    private final CopyOnWriteArrayList<android.support.v4.f.j<j.b, Boolean>> Dn = new CopyOnWriteArrayList<>();
    int Do = 0;
    Bundle DA = null;
    SparseArray<Parcelable> DB = null;
    Runnable DE = new Runnable() { // from class: android.support.v4.app.k.1
        @Override // java.lang.Runnable
        public void run() {
            k.this.execPendingActions();
        }
    };

    static class f {
        public static final int[] DU = {R.attr.name, R.attr.id, R.attr.tag};
    }

    interface g {
        boolean a(ArrayList<android.support.v4.app.c> arrayList, ArrayList<Boolean> arrayList2);
    }

    public static int bg(int i2) {
        if (i2 == 4097) {
            return com.umeng.analytics.pro.k.a.o;
        }
        if (i2 != 4099) {
            return i2 != 8194 ? 0 : 4097;
        }
        return 4099;
    }

    public static int m(int i2, boolean z) {
        if (i2 == 4097) {
            return z ? 1 : 2;
        }
        if (i2 == 4099) {
            return z ? 5 : 6;
        }
        if (i2 != 8194) {
            return -1;
        }
        return z ? 3 : 4;
    }

    LayoutInflater.Factory2 fX() {
        return this;
    }

    k() {
    }

    static boolean a(c cVar) {
        if (cVar.DQ instanceof AlphaAnimation) {
            return true;
        }
        if (cVar.DQ instanceof AnimationSet) {
            List<Animation> animations = ((AnimationSet) cVar.DQ).getAnimations();
            for (int i2 = 0; i2 < animations.size(); i2++) {
                if (animations.get(i2) instanceof AlphaAnimation) {
                    return true;
                }
            }
            return false;
        }
        return f(cVar.DR);
    }

    static boolean f(Animator animator) {
        if (animator == null) {
            return false;
        }
        if (animator instanceof ValueAnimator) {
            for (PropertyValuesHolder propertyValuesHolder : ((ValueAnimator) animator).getValues()) {
                if ("alpha".equals(propertyValuesHolder.getPropertyName())) {
                    return true;
                }
            }
        } else if (animator instanceof AnimatorSet) {
            ArrayList<Animator> childAnimations = ((AnimatorSet) animator).getChildAnimations();
            for (int i2 = 0; i2 < childAnimations.size(); i2++) {
                if (f(childAnimations.get(i2))) {
                    return true;
                }
            }
        }
        return false;
    }

    static boolean a(View view, c cVar) {
        return view != null && cVar != null && Build.VERSION.SDK_INT >= 19 && view.getLayerType() == 0 && android.support.v4.view.t.ay(view) && a(cVar);
    }

    private void a(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new android.support.v4.f.e("FragmentManager"));
        android.support.v4.app.i iVar = this.Ci;
        if (iVar != null) {
            try {
                iVar.onDump("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
                throw runtimeException;
            }
        }
        try {
            dump("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e3) {
            Log.e("FragmentManager", "Failed dumping state", e3);
            throw runtimeException;
        }
    }

    @Override // android.support.v4.app.j
    public o fK() {
        return new android.support.v4.app.c(this);
    }

    @Override // android.support.v4.app.j
    public boolean executePendingTransactions() {
        boolean zExecPendingActions = execPendingActions();
        fP();
        return zExecPendingActions;
    }

    @Override // android.support.v4.app.j
    public boolean popBackStackImmediate() {
        fM();
        return b((String) null, -1, 0);
    }

    @Override // android.support.v4.app.j
    public void popBackStack(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException("Bad id: " + i2);
        }
        a((g) new h(null, i2, i3), false);
    }

    private boolean b(String str, int i2, int i3) {
        j jVarFb;
        execPendingActions();
        M(true);
        Fragment fragment = this.Dr;
        if (fragment != null && i2 < 0 && str == null && (jVarFb = fragment.fb()) != null && jVarFb.popBackStackImmediate()) {
            return true;
        }
        boolean zA = a(this.Dx, this.Dy, str, i2, i3);
        if (zA) {
            this.De = true;
            try {
                c(this.Dx, this.Dy);
                fO();
            } catch (Throwable th) {
                fO();
                throw th;
            }
        }
        fR();
        fV();
        return zA;
    }

    @Override // android.support.v4.app.j
    public int getBackStackEntryCount() {
        ArrayList<android.support.v4.app.c> arrayList = this.Di;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // android.support.v4.app.j
    public j.a bc(int i2) {
        return this.Di.get(i2);
    }

    @Override // android.support.v4.app.j
    public void a(Bundle bundle, String str, Fragment fragment) {
        if (fragment.Bq < 0) {
            a(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putInt(str, fragment.Bq);
    }

    @Override // android.support.v4.app.j
    public Fragment d(Bundle bundle, String str) {
        int i2 = bundle.getInt(str, -1);
        if (i2 == -1) {
            return null;
        }
        Fragment fragment = this.Dh.get(i2);
        if (fragment == null) {
            a(new IllegalStateException("Fragment no longer exists for key " + str + ": index " + i2));
        }
        return fragment;
    }

    @Override // android.support.v4.app.j
    public List<Fragment> getFragments() {
        List<Fragment> list;
        if (this.Dg.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.Dg) {
            list = (List) this.Dg.clone();
        }
        return list;
    }

    @Override // android.support.v4.app.j
    public Fragment.SavedState i(Fragment fragment) {
        Bundle bundleX;
        if (fragment.Bq < 0) {
            a(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        if (fragment.mE <= 0 || (bundleX = x(fragment)) == null) {
            return null;
        }
        return new Fragment.SavedState(bundleX);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.Dq;
        if (fragment != null) {
            android.support.v4.f.d.a(fragment, sb);
        } else {
            android.support.v4.f.d.a(this.Ci, sb);
        }
        sb.append("}}");
        return sb.toString();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.support.v4.app.j
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        int size3;
        int size4;
        int size5;
        String str2 = str + "    ";
        SparseArray<Fragment> sparseArray = this.Dh;
        if (sparseArray != null && (size5 = sparseArray.size()) > 0) {
            printWriter.print(str);
            printWriter.print("Active Fragments in ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(Constants.COLON_SEPARATOR);
            for (int i2 = 0; i2 < size5; i2++) {
                Fragment fragmentValueAt = this.Dh.valueAt(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragmentValueAt);
                if (fragmentValueAt != null) {
                    fragmentValueAt.dump(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }
        int size6 = this.Dg.size();
        if (size6 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i3 = 0; i3 < size6; i3++) {
                Fragment fragment = this.Dg.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        ArrayList<Fragment> arrayList = this.Dj;
        if (arrayList != null && (size4 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i4 = 0; i4 < size4; i4++) {
                Fragment fragment2 = this.Dj.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList<android.support.v4.app.c> arrayList2 = this.Di;
        if (arrayList2 != null && (size3 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i5 = 0; i5 < size3; i5++) {
                android.support.v4.app.c cVar = this.Di.get(i5);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i5);
                printWriter.print(": ");
                printWriter.println(cVar.toString());
                cVar.dump(str2, fileDescriptor, printWriter, strArr);
            }
        }
        synchronized (this) {
            if (this.Dk != null && (size2 = this.Dk.size()) > 0) {
                printWriter.print(str);
                printWriter.println("Back Stack Indices:");
                for (int i6 = 0; i6 < size2; i6++) {
                    Object obj = (android.support.v4.app.c) this.Dk.get(i6);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i6);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
            if (this.Dl != null && this.Dl.size() > 0) {
                printWriter.print(str);
                printWriter.print("mAvailBackStackIndices: ");
                printWriter.println(Arrays.toString(this.Dl.toArray()));
            }
        }
        ArrayList<g> arrayList3 = this.Dd;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Pending Actions:");
            for (int i7 = 0; i7 < size; i7++) {
                Object obj2 = (g) this.Dd.get(i7);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i7);
                printWriter.print(": ");
                printWriter.println(obj2);
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.Ci);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.Dp);
        if (this.Dq != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.Dq);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.Do);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.Du);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.vO);
        if (this.Dt) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.Dt);
        }
        if (this.Dv != null) {
            printWriter.print(str);
            printWriter.print("  mNoTransactionsBecause=");
            printWriter.println(this.Dv);
        }
    }

    static c a(Context context, float f2, float f3, float f4, float f5) {
        AnimationSet animationSet = new AnimationSet(false);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f2, f3, f2, f3, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setInterpolator(DF);
        scaleAnimation.setDuration(220L);
        animationSet.addAnimation(scaleAnimation);
        AlphaAnimation alphaAnimation = new AlphaAnimation(f4, f5);
        alphaAnimation.setInterpolator(DG);
        alphaAnimation.setDuration(220L);
        animationSet.addAnimation(alphaAnimation);
        return new c(animationSet);
    }

    static c a(Context context, float f2, float f3) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(f2, f3);
        alphaAnimation.setInterpolator(DG);
        alphaAnimation.setDuration(220L);
        return new c(alphaAnimation);
    }

    c a(Fragment fragment, int i2, boolean z, int i3) {
        int iM;
        int iFw = fragment.fw();
        Animation animationA = fragment.a(i2, z, iFw);
        if (animationA != null) {
            return new c(animationA);
        }
        Animator animatorOnCreateAnimator = fragment.onCreateAnimator(i2, z, iFw);
        if (animatorOnCreateAnimator != null) {
            return new c(animatorOnCreateAnimator);
        }
        if (iFw != 0) {
            boolean zEquals = "anim".equals(this.Ci.getContext().getResources().getResourceTypeName(iFw));
            boolean z2 = false;
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.Ci.getContext(), iFw);
                    if (animationLoadAnimation != null) {
                        return new c(animationLoadAnimation);
                    }
                    z2 = true;
                } catch (Resources.NotFoundException e2) {
                    throw e2;
                } catch (RuntimeException unused) {
                }
            }
            if (!z2) {
                try {
                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(this.Ci.getContext(), iFw);
                    if (animatorLoadAnimator != null) {
                        return new c(animatorLoadAnimator);
                    }
                } catch (RuntimeException e3) {
                    if (zEquals) {
                        throw e3;
                    }
                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.Ci.getContext(), iFw);
                    if (animationLoadAnimation2 != null) {
                        return new c(animationLoadAnimation2);
                    }
                }
            }
        }
        if (i2 == 0 || (iM = m(i2, z)) < 0) {
            return null;
        }
        switch (iM) {
            case 1:
                return a(this.Ci.getContext(), 1.125f, 1.0f, 0.0f, 1.0f);
            case 2:
                return a(this.Ci.getContext(), 1.0f, 0.975f, 1.0f, 0.0f);
            case 3:
                return a(this.Ci.getContext(), 0.975f, 1.0f, 0.0f, 1.0f);
            case 4:
                return a(this.Ci.getContext(), 1.0f, 1.075f, 1.0f, 0.0f);
            case 5:
                return a(this.Ci.getContext(), 0.0f, 1.0f);
            case 6:
                return a(this.Ci.getContext(), 1.0f, 0.0f);
            default:
                if (i3 == 0 && this.Ci.onHasWindowAnimations()) {
                    i3 = this.Ci.onGetWindowAnimations();
                }
                return i3 == 0 ? null : null;
        }
    }

    public void j(Fragment fragment) {
        if (fragment.mDeferStart) {
            if (this.De) {
                this.Dw = true;
            } else {
                fragment.mDeferStart = false;
                a(fragment, this.Do, 0, 0, false);
            }
        }
    }

    private static void b(View view, c cVar) {
        if (view == null || cVar == null || !a(view, cVar)) {
            return;
        }
        if (cVar.DR != null) {
            cVar.DR.addListener(new d(view));
            return;
        }
        Animation.AnimationListener animationListenerA = a(cVar.DQ);
        view.setLayerType(2, null);
        cVar.DQ.setAnimationListener(new a(view, animationListenerA));
    }

    private static Animation.AnimationListener a(Animation animation) {
        try {
            if (Ds == null) {
                Ds = Animation.class.getDeclaredField("mListener");
                Ds.setAccessible(true);
            }
            return (Animation.AnimationListener) Ds.get(animation);
        } catch (IllegalAccessException e2) {
            Log.e("FragmentManager", "Cannot access Animation's mListener field", e2);
            return null;
        } catch (NoSuchFieldException e3) {
            Log.e("FragmentManager", "No field with the name mListener is found in Animation class", e3);
            return null;
        }
    }

    boolean bd(int i2) {
        return this.Do >= i2;
    }

    /* JADX WARN: Code duplicated, block: B:220:0x045b A[FALL_THROUGH] */
    void a(Fragment fragment, int i2, int i3, int i4, boolean z) {
        int i5;
        ViewGroup viewGroup;
        String resourceName;
        k kVarFJ;
        int i6 = 1;
        if (!fragment.Ca || fragment.Cq) {
            i5 = i2;
            if (i5 > 1) {
                i5 = 1;
            }
        } else {
            i5 = i2;
        }
        if (fragment.Cb && i5 > fragment.mE) {
            i5 = (fragment.mE == 0 && fragment.eW()) ? 1 : fragment.mE;
        }
        int i7 = (!fragment.mDeferStart || fragment.mE >= 4 || i5 <= 3) ? i5 : 3;
        if (fragment.mE <= i7) {
            if (fragment.Cc && !fragment.Cd) {
                return;
            }
            if (fragment.fB() != null || fragment.fC() != null) {
                fragment.ad(null);
                fragment.e((Animator) null);
                a(fragment, fragment.fD(), 0, 0, true);
            }
            switch (fragment.mE) {
                case 0:
                    if (i7 > 0) {
                        if (DEBUG) {
                            Log.v("FragmentManager", "moveto CREATED: " + fragment);
                        }
                        if (fragment.BS != null) {
                            fragment.BS.setClassLoader(this.Ci.getContext().getClassLoader());
                            fragment.BT = fragment.BS.getSparseParcelableArray("android:view_state");
                            fragment.BX = d(fragment.BS, "android:target_state");
                            if (fragment.BX != null) {
                                fragment.BZ = fragment.BS.getInt("android:target_req_state", 0);
                            }
                            if (fragment.BU != null) {
                                fragment.mUserVisibleHint = fragment.BU.booleanValue();
                                fragment.BU = null;
                            } else {
                                fragment.mUserVisibleHint = fragment.BS.getBoolean("android:user_visible_hint", true);
                            }
                            if (!fragment.mUserVisibleHint) {
                                fragment.mDeferStart = true;
                                if (i7 > 3) {
                                    i7 = 3;
                                }
                            }
                        }
                        android.support.v4.app.i iVar = this.Ci;
                        fragment.Ci = iVar;
                        Fragment fragment2 = this.Dq;
                        fragment.Cl = fragment2;
                        if (fragment2 != null) {
                            kVarFJ = fragment2.Cj;
                        } else {
                            kVarFJ = iVar.fJ();
                        }
                        fragment.Ch = kVarFJ;
                        if (fragment.BX != null) {
                            if (this.Dh.get(fragment.BX.Bq) != fragment.BX) {
                                throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.BX + " that does not belong to this FragmentManager!");
                            }
                            if (fragment.BX.mE < 1) {
                                a(fragment.BX, 1, 0, 0, true);
                            }
                        }
                        a(fragment, this.Ci.getContext(), false);
                        fragment.Cu = false;
                        fragment.onAttach(this.Ci.getContext());
                        if (!fragment.Cu) {
                            throw new ad("Fragment " + fragment + " did not call through to super.onAttach()");
                        }
                        if (fragment.Cl == null) {
                            this.Ci.onAttachFragment(fragment);
                        } else {
                            fragment.Cl.onAttachFragment(fragment);
                        }
                        b(fragment, this.Ci.getContext(), false);
                        if (!fragment.CC) {
                            a(fragment, fragment.BS, false);
                            fragment.i(fragment.BS);
                            b(fragment, fragment.BS, false);
                        } else {
                            fragment.h(fragment.BS);
                            fragment.mE = 1;
                        }
                        fragment.mRetaining = false;
                        break;
                    }
                case 1:
                    l(fragment);
                    if (i7 > 1) {
                        if (DEBUG) {
                            Log.v("FragmentManager", "moveto ACTIVITY_CREATED: " + fragment);
                        }
                        if (!fragment.Cc) {
                            if (fragment.Cn != 0) {
                                if (fragment.Cn == -1) {
                                    a(new IllegalArgumentException("Cannot create fragment " + fragment + " for a container view with no id"));
                                }
                                viewGroup = (ViewGroup) this.Dp.onFindViewById(fragment.Cn);
                                if (viewGroup == null && !fragment.Ce) {
                                    try {
                                        resourceName = fragment.getResources().getResourceName(fragment.Cn);
                                    } catch (Resources.NotFoundException unused) {
                                        resourceName = "unknown";
                                    }
                                    a(new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.Cn) + " (" + resourceName + ") for fragment " + fragment));
                                }
                            } else {
                                viewGroup = null;
                            }
                            fragment.Cv = viewGroup;
                            fragment.mV = fragment.a(fragment.f(fragment.BS), viewGroup, fragment.BS);
                            if (fragment.mV != null) {
                                fragment.Cw = fragment.mV;
                                fragment.mV.setSaveFromParentEnabled(false);
                                if (viewGroup != null) {
                                    viewGroup.addView(fragment.mV);
                                }
                                if (fragment.Cp) {
                                    fragment.mV.setVisibility(8);
                                }
                                fragment.onViewCreated(fragment.mV, fragment.BS);
                                a(fragment, fragment.mV, fragment.BS, false);
                                fragment.Cz = fragment.mV.getVisibility() == 0 && fragment.Cv != null;
                            } else {
                                fragment.Cw = null;
                            }
                        }
                        fragment.j(fragment.BS);
                        c(fragment, fragment.BS, false);
                        if (fragment.mV != null) {
                            fragment.e(fragment.BS);
                        }
                        fragment.BS = null;
                        break;
                    }
                case 2:
                    if (i7 > 2) {
                        fragment.mE = 3;
                        break;
                    }
                case 3:
                    if (i7 > 3) {
                        if (DEBUG) {
                            Log.v("FragmentManager", "moveto STARTED: " + fragment);
                        }
                        fragment.fm();
                        b(fragment, false);
                        break;
                    }
                case 4:
                    if (i7 > 4) {
                        if (DEBUG) {
                            Log.v("FragmentManager", "moveto RESUMED: " + fragment);
                        }
                        fragment.fn();
                        c(fragment, false);
                        fragment.BS = null;
                        fragment.BT = null;
                    }
                    i6 = i7;
                    break;
                default:
                    i6 = i7;
                    break;
            }
        } else if (fragment.mE > i7) {
            switch (fragment.mE) {
                case 5:
                    if (i7 < 5) {
                        if (DEBUG) {
                            Log.v("FragmentManager", "movefrom RESUMED: " + fragment);
                        }
                        fragment.fp();
                        d(fragment, false);
                        break;
                    }
                case 4:
                    if (i7 < 4) {
                        if (DEBUG) {
                            Log.v("FragmentManager", "movefrom STARTED: " + fragment);
                        }
                        fragment.fq();
                        e(fragment, false);
                        break;
                    }
                case 3:
                    if (i7 < 3) {
                        if (DEBUG) {
                            Log.v("FragmentManager", "movefrom STOPPED: " + fragment);
                        }
                        fragment.fr();
                        break;
                    }
                case 2:
                    if (i7 < 2) {
                        if (DEBUG) {
                            Log.v("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                        }
                        if (fragment.mV != null && this.Ci.g(fragment) && fragment.BT == null) {
                            w(fragment);
                        }
                        fragment.fs();
                        f(fragment, false);
                        if (fragment.mV != null && fragment.Cv != null) {
                            fragment.Cv.endViewTransition(fragment.mV);
                            fragment.mV.clearAnimation();
                            c cVarA = (this.Do <= 0 || this.vO || fragment.mV.getVisibility() != 0 || fragment.CB < 0.0f) ? null : a(fragment, i3, false, i4);
                            fragment.CB = 0.0f;
                            if (cVarA != null) {
                                a(fragment, cVarA, i7);
                            }
                            fragment.Cv.removeView(fragment.mV);
                        }
                        fragment.Cv = null;
                        fragment.mV = null;
                        fragment.Cw = null;
                        fragment.Cd = false;
                        break;
                    }
                case 1:
                    if (i7 < 1) {
                        if (this.vO) {
                            if (fragment.fB() != null) {
                                View viewFB = fragment.fB();
                                fragment.ad(null);
                                viewFB.clearAnimation();
                            } else if (fragment.fC() != null) {
                                Animator animatorFC = fragment.fC();
                                fragment.e((Animator) null);
                                animatorFC.cancel();
                            }
                        }
                        if (fragment.fB() != null || fragment.fC() != null) {
                            fragment.aZ(i7);
                        } else {
                            if (DEBUG) {
                                Log.v("FragmentManager", "movefrom CREATED: " + fragment);
                            }
                            if (!fragment.mRetaining) {
                                fragment.ft();
                                g(fragment, false);
                            } else {
                                fragment.mE = 0;
                            }
                            fragment.fu();
                            h(fragment, false);
                            if (!z) {
                                if (!fragment.mRetaining) {
                                    p(fragment);
                                } else {
                                    fragment.Ci = null;
                                    fragment.Cl = null;
                                    fragment.Ch = null;
                                }
                            }
                        }
                        break;
                    }
                default:
                    i6 = i7;
                    break;
            }
        } else {
            i6 = i7;
        }
        if (fragment.mE != i6) {
            Log.w("FragmentManager", "moveToState: Fragment state for " + fragment + " not updated inline; expected state " + i6 + " found " + fragment.mE);
            fragment.mE = i6;
        }
    }

    private void a(final Fragment fragment, c cVar, int i2) {
        final View view = fragment.mV;
        final ViewGroup viewGroup = fragment.Cv;
        viewGroup.startViewTransition(view);
        fragment.aZ(i2);
        if (cVar.DQ != null) {
            e eVar = new e(cVar.DQ, viewGroup, view);
            fragment.ad(fragment.mV);
            eVar.setAnimationListener(new b(a(eVar)) { // from class: android.support.v4.app.k.2
                @Override // android.support.v4.app.k.b, android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    super.onAnimationEnd(animation);
                    viewGroup.post(new Runnable() { // from class: android.support.v4.app.k.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (fragment.fB() != null) {
                                fragment.ad(null);
                                k.this.a(fragment, fragment.fD(), 0, 0, false);
                            }
                        }
                    });
                }
            });
            b(view, cVar);
            fragment.mV.startAnimation(eVar);
            return;
        }
        Animator animator = cVar.DR;
        fragment.e(cVar.DR);
        animator.addListener(new AnimatorListenerAdapter() { // from class: android.support.v4.app.k.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                viewGroup.endViewTransition(view);
                Animator animatorFC = fragment.fC();
                fragment.e((Animator) null);
                if (animatorFC == null || viewGroup.indexOfChild(view) >= 0) {
                    return;
                }
                k kVar = k.this;
                Fragment fragment2 = fragment;
                kVar.a(fragment2, fragment2.fD(), 0, 0, false);
            }
        });
        animator.setTarget(fragment.mV);
        b(fragment.mV, cVar);
        animator.start();
    }

    void k(Fragment fragment) {
        a(fragment, this.Do, 0, 0, false);
    }

    void l(Fragment fragment) {
        if (!fragment.Cc || fragment.Cf) {
            return;
        }
        fragment.mV = fragment.a(fragment.f(fragment.BS), (ViewGroup) null, fragment.BS);
        if (fragment.mV != null) {
            fragment.Cw = fragment.mV;
            fragment.mV.setSaveFromParentEnabled(false);
            if (fragment.Cp) {
                fragment.mV.setVisibility(8);
            }
            fragment.onViewCreated(fragment.mV, fragment.BS);
            a(fragment, fragment.mV, fragment.BS, false);
            return;
        }
        fragment.Cw = null;
    }

    void m(final Fragment fragment) {
        if (fragment.mV != null) {
            c cVarA = a(fragment, fragment.fx(), !fragment.Cp, fragment.fy());
            if (cVarA != null && cVarA.DR != null) {
                cVarA.DR.setTarget(fragment.mV);
                if (fragment.Cp) {
                    if (fragment.fE()) {
                        fragment.L(false);
                    } else {
                        final ViewGroup viewGroup = fragment.Cv;
                        final View view = fragment.mV;
                        viewGroup.startViewTransition(view);
                        cVarA.DR.addListener(new AnimatorListenerAdapter() { // from class: android.support.v4.app.k.4
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animator) {
                                viewGroup.endViewTransition(view);
                                animator.removeListener(this);
                                if (fragment.mV != null) {
                                    fragment.mV.setVisibility(8);
                                }
                            }
                        });
                    }
                } else {
                    fragment.mV.setVisibility(0);
                }
                b(fragment.mV, cVarA);
                cVarA.DR.start();
            } else {
                if (cVarA != null) {
                    b(fragment.mV, cVarA);
                    fragment.mV.startAnimation(cVarA.DQ);
                    cVarA.DQ.start();
                }
                fragment.mV.setVisibility((!fragment.Cp || fragment.fE()) ? 0 : 8);
                if (fragment.fE()) {
                    fragment.L(false);
                }
            }
        }
        if (fragment.Ca && fragment.Cs && fragment.Ct) {
            this.Dt = true;
        }
        fragment.CA = false;
        fragment.onHiddenChanged(fragment.Cp);
    }

    void n(Fragment fragment) {
        int iMin;
        if (fragment == null) {
            return;
        }
        int i2 = this.Do;
        if (!fragment.Cb) {
            iMin = i2;
        } else if (fragment.eW()) {
            iMin = Math.min(i2, 1);
        } else {
            iMin = Math.min(i2, 0);
        }
        a(fragment, iMin, fragment.fx(), fragment.fy(), false);
        if (fragment.mV != null) {
            Fragment fragmentV = v(fragment);
            if (fragmentV != null) {
                View view = fragmentV.mV;
                ViewGroup viewGroup = fragment.Cv;
                int iIndexOfChild = viewGroup.indexOfChild(view);
                int iIndexOfChild2 = viewGroup.indexOfChild(fragment.mV);
                if (iIndexOfChild2 < iIndexOfChild) {
                    viewGroup.removeViewAt(iIndexOfChild2);
                    viewGroup.addView(fragment.mV, iIndexOfChild);
                }
            }
            if (fragment.Cz && fragment.Cv != null) {
                if (fragment.CB > 0.0f) {
                    fragment.mV.setAlpha(fragment.CB);
                }
                fragment.CB = 0.0f;
                fragment.Cz = false;
                c cVarA = a(fragment, fragment.fx(), true, fragment.fy());
                if (cVarA != null) {
                    b(fragment.mV, cVarA);
                    if (cVarA.DQ != null) {
                        fragment.mV.startAnimation(cVarA.DQ);
                    } else {
                        cVarA.DR.setTarget(fragment.mV);
                        cVarA.DR.start();
                    }
                }
            }
        }
        if (fragment.CA) {
            m(fragment);
        }
    }

    void l(int i2, boolean z) {
        android.support.v4.app.i iVar;
        if (this.Ci == null && i2 != 0) {
            throw new IllegalStateException("No activity");
        }
        if (z || i2 != this.Do) {
            this.Do = i2;
            if (this.Dh != null) {
                int size = this.Dg.size();
                for (int i3 = 0; i3 < size; i3++) {
                    n(this.Dg.get(i3));
                }
                int size2 = this.Dh.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    Fragment fragmentValueAt = this.Dh.valueAt(i4);
                    if (fragmentValueAt != null && ((fragmentValueAt.Cb || fragmentValueAt.Cq) && !fragmentValueAt.Cz)) {
                        n(fragmentValueAt);
                    }
                }
                fL();
                if (this.Dt && (iVar = this.Ci) != null && this.Do == 5) {
                    iVar.fG();
                    this.Dt = false;
                }
            }
        }
    }

    void fL() {
        if (this.Dh == null) {
            return;
        }
        for (int i2 = 0; i2 < this.Dh.size(); i2++) {
            Fragment fragmentValueAt = this.Dh.valueAt(i2);
            if (fragmentValueAt != null) {
                j(fragmentValueAt);
            }
        }
    }

    void o(Fragment fragment) {
        if (fragment.Bq >= 0) {
            return;
        }
        int i2 = this.Df;
        this.Df = i2 + 1;
        fragment.c(i2, this.Dq);
        if (this.Dh == null) {
            this.Dh = new SparseArray<>();
        }
        this.Dh.put(fragment.Bq, fragment);
        if (DEBUG) {
            Log.v("FragmentManager", "Allocated fragment index " + fragment);
        }
    }

    void p(Fragment fragment) {
        if (fragment.Bq < 0) {
            return;
        }
        if (DEBUG) {
            Log.v("FragmentManager", "Freeing fragment index " + fragment);
        }
        this.Dh.put(fragment.Bq, null);
        fragment.fd();
    }

    public void a(Fragment fragment, boolean z) {
        if (DEBUG) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        o(fragment);
        if (fragment.Cq) {
            return;
        }
        if (this.Dg.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.Dg) {
            this.Dg.add(fragment);
        }
        fragment.Ca = true;
        fragment.Cb = false;
        if (fragment.mV == null) {
            fragment.CA = false;
        }
        if (fragment.Cs && fragment.Ct) {
            this.Dt = true;
        }
        if (z) {
            k(fragment);
        }
    }

    public void q(Fragment fragment) {
        if (DEBUG) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.Cg);
        }
        boolean z = !fragment.eW();
        if (!fragment.Cq || z) {
            synchronized (this.Dg) {
                this.Dg.remove(fragment);
            }
            if (fragment.Cs && fragment.Ct) {
                this.Dt = true;
            }
            fragment.Ca = false;
            fragment.Cb = true;
        }
    }

    public void r(Fragment fragment) {
        if (DEBUG) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.Cp) {
            return;
        }
        fragment.Cp = true;
        fragment.CA = true ^ fragment.CA;
    }

    public void s(Fragment fragment) {
        if (DEBUG) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.Cp) {
            fragment.Cp = false;
            fragment.CA = !fragment.CA;
        }
    }

    public void t(Fragment fragment) {
        if (DEBUG) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.Cq) {
            return;
        }
        fragment.Cq = true;
        if (fragment.Ca) {
            if (DEBUG) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            synchronized (this.Dg) {
                this.Dg.remove(fragment);
            }
            if (fragment.Cs && fragment.Ct) {
                this.Dt = true;
            }
            fragment.Ca = false;
        }
    }

    public void u(Fragment fragment) {
        if (DEBUG) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.Cq) {
            fragment.Cq = false;
            if (fragment.Ca) {
                return;
            }
            if (this.Dg.contains(fragment)) {
                throw new IllegalStateException("Fragment already added: " + fragment);
            }
            if (DEBUG) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            synchronized (this.Dg) {
                this.Dg.add(fragment);
            }
            fragment.Ca = true;
            if (fragment.Cs && fragment.Ct) {
                this.Dt = true;
            }
        }
    }

    @Override // android.support.v4.app.j
    public Fragment bb(int i2) {
        for (int size = this.Dg.size() - 1; size >= 0; size--) {
            Fragment fragment = this.Dg.get(size);
            if (fragment != null && fragment.Cm == i2) {
                return fragment;
            }
        }
        SparseArray<Fragment> sparseArray = this.Dh;
        if (sparseArray == null) {
            return null;
        }
        for (int size2 = sparseArray.size() - 1; size2 >= 0; size2--) {
            Fragment fragmentValueAt = this.Dh.valueAt(size2);
            if (fragmentValueAt != null && fragmentValueAt.Cm == i2) {
                return fragmentValueAt;
            }
        }
        return null;
    }

    @Override // android.support.v4.app.j
    public Fragment Z(String str) {
        if (str != null) {
            for (int size = this.Dg.size() - 1; size >= 0; size--) {
                Fragment fragment = this.Dg.get(size);
                if (fragment != null && str.equals(fragment.Co)) {
                    return fragment;
                }
            }
        }
        SparseArray<Fragment> sparseArray = this.Dh;
        if (sparseArray == null || str == null) {
            return null;
        }
        for (int size2 = sparseArray.size() - 1; size2 >= 0; size2--) {
            Fragment fragmentValueAt = this.Dh.valueAt(size2);
            if (fragmentValueAt != null && str.equals(fragmentValueAt.Co)) {
                return fragmentValueAt;
            }
        }
        return null;
    }

    public Fragment Y(String str) {
        Fragment fragmentY;
        SparseArray<Fragment> sparseArray = this.Dh;
        if (sparseArray == null || str == null) {
            return null;
        }
        for (int size = sparseArray.size() - 1; size >= 0; size--) {
            Fragment fragmentValueAt = this.Dh.valueAt(size);
            if (fragmentValueAt != null && (fragmentY = fragmentValueAt.Y(str)) != null) {
                return fragmentY;
            }
        }
        return null;
    }

    private void fM() {
        if (isStateSaved()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.Dv == null) {
            return;
        }
        throw new IllegalStateException("Can not perform this action inside of " + this.Dv);
    }

    @Override // android.support.v4.app.j
    public boolean isStateSaved() {
        return this.Du || this.mStopped;
    }

    public void a(g gVar, boolean z) {
        if (!z) {
            fM();
        }
        synchronized (this) {
            if (!this.vO && this.Ci != null) {
                if (this.Dd == null) {
                    this.Dd = new ArrayList<>();
                }
                this.Dd.add(gVar);
                fN();
                return;
            }
            if (!z) {
                throw new IllegalStateException("Activity has been destroyed");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fN() {
        synchronized (this) {
            boolean z = false;
            boolean z2 = (this.DC == null || this.DC.isEmpty()) ? false : true;
            if (this.Dd != null && this.Dd.size() == 1) {
                z = true;
            }
            if (z2 || z) {
                this.Ci.getHandler().removeCallbacks(this.DE);
                this.Ci.getHandler().post(this.DE);
            }
        }
    }

    public int a(android.support.v4.app.c cVar) {
        synchronized (this) {
            if (this.Dl != null && this.Dl.size() > 0) {
                int iIntValue = this.Dl.remove(this.Dl.size() - 1).intValue();
                if (DEBUG) {
                    Log.v("FragmentManager", "Adding back stack index " + iIntValue + " with " + cVar);
                }
                this.Dk.set(iIntValue, cVar);
                return iIntValue;
            }
            if (this.Dk == null) {
                this.Dk = new ArrayList<>();
            }
            int size = this.Dk.size();
            if (DEBUG) {
                Log.v("FragmentManager", "Setting back stack index " + size + " to " + cVar);
            }
            this.Dk.add(cVar);
            return size;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void a(int i2, android.support.v4.app.c cVar) {
        synchronized (this) {
            if (this.Dk == null) {
                this.Dk = new ArrayList<>();
            }
            int size = this.Dk.size();
            if (i2 < size) {
                if (DEBUG) {
                    Log.v("FragmentManager", "Setting back stack index " + i2 + " to " + cVar);
                }
                this.Dk.set(i2, cVar);
            } else {
                while (size < i2) {
                    this.Dk.add(null);
                    if (this.Dl == null) {
                        this.Dl = new ArrayList<>();
                    }
                    if (DEBUG) {
                        Log.v("FragmentManager", "Adding available back stack index " + size);
                    }
                    this.Dl.add(Integer.valueOf(size));
                    size++;
                }
                if (DEBUG) {
                    Log.v("FragmentManager", "Adding back stack index " + i2 + " with " + cVar);
                }
                this.Dk.add(cVar);
            }
        }
    }

    public void be(int i2) {
        synchronized (this) {
            this.Dk.set(i2, null);
            if (this.Dl == null) {
                this.Dl = new ArrayList<>();
            }
            if (DEBUG) {
                Log.v("FragmentManager", "Freeing back stack index " + i2);
            }
            this.Dl.add(Integer.valueOf(i2));
        }
    }

    private void M(boolean z) {
        if (this.De) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.Ci == null) {
            throw new IllegalStateException("Fragment host has been destroyed");
        }
        if (Looper.myLooper() != this.Ci.getHandler().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z) {
            fM();
        }
        if (this.Dx == null) {
            this.Dx = new ArrayList<>();
            this.Dy = new ArrayList<>();
        }
        this.De = true;
        try {
            b((ArrayList<android.support.v4.app.c>) null, (ArrayList<Boolean>) null);
        } finally {
            this.De = false;
        }
    }

    public void b(g gVar, boolean z) {
        if (z && (this.Ci == null || this.vO)) {
            return;
        }
        M(z);
        if (gVar.a(this.Dx, this.Dy)) {
            this.De = true;
            try {
                c(this.Dx, this.Dy);
                fO();
            } catch (Throwable th) {
                fO();
                throw th;
            }
        }
        fR();
        fV();
    }

    private void fO() {
        this.De = false;
        this.Dy.clear();
        this.Dx.clear();
    }

    public boolean execPendingActions() {
        M(true);
        boolean z = false;
        while (d(this.Dx, this.Dy)) {
            this.De = true;
            try {
                c(this.Dx, this.Dy);
                fO();
                z = true;
            } catch (Throwable th) {
                fO();
                throw th;
            }
        }
        fR();
        fV();
        return z;
    }

    private void b(ArrayList<android.support.v4.app.c> arrayList, ArrayList<Boolean> arrayList2) {
        int iIndexOf;
        int iIndexOf2;
        ArrayList<i> arrayList3 = this.DC;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            i iVar = this.DC.get(i2);
            if (arrayList != null && !iVar.DV && (iIndexOf2 = arrayList.indexOf(iVar.DW)) != -1 && arrayList2.get(iIndexOf2).booleanValue()) {
                iVar.ga();
            } else if (iVar.fY() || (arrayList != null && iVar.DW.a(arrayList, 0, arrayList.size()))) {
                this.DC.remove(i2);
                i2--;
                size--;
                if (arrayList != null && !iVar.DV && (iIndexOf = arrayList.indexOf(iVar.DW)) != -1 && arrayList2.get(iIndexOf).booleanValue()) {
                    iVar.ga();
                } else {
                    iVar.fZ();
                }
            }
            i2++;
        }
    }

    private void c(ArrayList<android.support.v4.app.c> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (arrayList2 == null || arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        b(arrayList, arrayList2);
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            if (!arrayList.get(i2).Bx) {
                if (i3 != i2) {
                    a(arrayList, arrayList2, i3, i2);
                }
                i3 = i2 + 1;
                if (arrayList2.get(i2).booleanValue()) {
                    while (i3 < size && arrayList2.get(i3).booleanValue() && !arrayList.get(i3).Bx) {
                        i3++;
                    }
                }
                a(arrayList, arrayList2, i2, i3);
                i2 = i3 - 1;
            }
            i2++;
        }
        if (i3 != size) {
            a(arrayList, arrayList2, i3, size);
        }
    }

    private void a(ArrayList<android.support.v4.app.c> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        int i4;
        int i5 = i2;
        boolean z = arrayList.get(i5).Bx;
        ArrayList<Fragment> arrayList3 = this.Dz;
        if (arrayList3 == null) {
            this.Dz = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.Dz.addAll(this.Dg);
        Fragment fragmentFW = fW();
        boolean z2 = false;
        for (int i6 = i5; i6 < i3; i6++) {
            android.support.v4.app.c cVar = arrayList.get(i6);
            if (!arrayList2.get(i6).booleanValue()) {
                fragmentFW = cVar.a(this.Dz, fragmentFW);
            } else {
                fragmentFW = cVar.b(this.Dz, fragmentFW);
            }
            z2 = z2 || cVar.Bn;
        }
        this.Dz.clear();
        if (!z) {
            p.a(this, arrayList, arrayList2, i2, i3, false);
        }
        b(arrayList, arrayList2, i2, i3);
        if (z) {
            android.support.v4.f.b<Fragment> bVar = new android.support.v4.f.b<>();
            b(bVar);
            int iA = a(arrayList, arrayList2, i2, i3, bVar);
            a(bVar);
            i4 = iA;
        } else {
            i4 = i3;
        }
        if (i4 != i5 && z) {
            p.a(this, arrayList, arrayList2, i2, i4, true);
            l(this.Do, true);
        }
        while (i5 < i3) {
            android.support.v4.app.c cVar2 = arrayList.get(i5);
            if (arrayList2.get(i5).booleanValue() && cVar2.Bq >= 0) {
                be(cVar2.Bq);
                cVar2.Bq = -1;
            }
            cVar2.eT();
            i5++;
        }
        if (z2) {
            fS();
        }
    }

    private void a(android.support.v4.f.b<Fragment> bVar) {
        int size = bVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragmentValueAt = bVar.valueAt(i2);
            if (!fragmentValueAt.Ca) {
                View view = fragmentValueAt.getView();
                fragmentValueAt.CB = view.getAlpha();
                view.setAlpha(0.0f);
            }
        }
    }

    private int a(ArrayList<android.support.v4.app.c> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3, android.support.v4.f.b<Fragment> bVar) {
        int i4 = i3;
        for (int i5 = i3 - 1; i5 >= i2; i5--) {
            android.support.v4.app.c cVar = arrayList.get(i5);
            boolean zBooleanValue = arrayList2.get(i5).booleanValue();
            if (cVar.eV() && !cVar.a(arrayList, i5 + 1, i3)) {
                if (this.DC == null) {
                    this.DC = new ArrayList<>();
                }
                i iVar = new i(cVar, zBooleanValue);
                this.DC.add(iVar);
                cVar.a(iVar);
                if (zBooleanValue) {
                    cVar.eU();
                } else {
                    cVar.H(false);
                }
                i4--;
                if (i5 != i4) {
                    arrayList.remove(i5);
                    arrayList.add(i4, cVar);
                }
                b(bVar);
            }
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(android.support.v4.app.c cVar, boolean z, boolean z2, boolean z3) {
        if (z) {
            cVar.H(z3);
        } else {
            cVar.eU();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(cVar);
        arrayList2.add(Boolean.valueOf(z));
        if (z2) {
            p.a(this, (ArrayList<android.support.v4.app.c>) arrayList, (ArrayList<Boolean>) arrayList2, 0, 1, true);
        }
        if (z3) {
            l(this.Do, true);
        }
        SparseArray<Fragment> sparseArray = this.Dh;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fragmentValueAt = this.Dh.valueAt(i2);
                if (fragmentValueAt != null && fragmentValueAt.mV != null && fragmentValueAt.Cz && cVar.aW(fragmentValueAt.Cn)) {
                    if (fragmentValueAt.CB > 0.0f) {
                        fragmentValueAt.mV.setAlpha(fragmentValueAt.CB);
                    }
                    if (z3) {
                        fragmentValueAt.CB = 0.0f;
                    } else {
                        fragmentValueAt.CB = -1.0f;
                        fragmentValueAt.Cz = false;
                    }
                }
            }
        }
    }

    private Fragment v(Fragment fragment) {
        ViewGroup viewGroup = fragment.Cv;
        View view = fragment.mV;
        if (viewGroup == null || view == null) {
            return null;
        }
        for (int iIndexOf = this.Dg.indexOf(fragment) - 1; iIndexOf >= 0; iIndexOf--) {
            Fragment fragment2 = this.Dg.get(iIndexOf);
            if (fragment2.Cv == viewGroup && fragment2.mV != null) {
                return fragment2;
            }
        }
        return null;
    }

    private static void b(ArrayList<android.support.v4.app.c> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        while (i2 < i3) {
            android.support.v4.app.c cVar = arrayList.get(i2);
            if (arrayList2.get(i2).booleanValue()) {
                cVar.aV(-1);
                cVar.H(i2 == i3 + (-1));
            } else {
                cVar.aV(1);
                cVar.eU();
            }
            i2++;
        }
    }

    private void b(android.support.v4.f.b<Fragment> bVar) {
        int i2 = this.Do;
        if (i2 < 1) {
            return;
        }
        int iMin = Math.min(i2, 4);
        int size = this.Dg.size();
        for (int i3 = 0; i3 < size; i3++) {
            Fragment fragment = this.Dg.get(i3);
            if (fragment.mE < iMin) {
                a(fragment, iMin, fragment.fw(), fragment.fx(), false);
                if (fragment.mV != null && !fragment.Cp && fragment.Cz) {
                    bVar.add(fragment);
                }
            }
        }
    }

    private void fP() {
        if (this.DC != null) {
            while (!this.DC.isEmpty()) {
                this.DC.remove(0).fZ();
            }
        }
    }

    private void fQ() {
        SparseArray<Fragment> sparseArray = this.Dh;
        int size = sparseArray == null ? 0 : sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragmentValueAt = this.Dh.valueAt(i2);
            if (fragmentValueAt != null) {
                if (fragmentValueAt.fB() != null) {
                    int iFD = fragmentValueAt.fD();
                    View viewFB = fragmentValueAt.fB();
                    Animation animation = viewFB.getAnimation();
                    if (animation != null) {
                        animation.cancel();
                        viewFB.clearAnimation();
                    }
                    fragmentValueAt.ad(null);
                    a(fragmentValueAt, iFD, 0, 0, false);
                } else if (fragmentValueAt.fC() != null) {
                    fragmentValueAt.fC().end();
                }
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private boolean d(ArrayList<android.support.v4.app.c> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this) {
            if (this.Dd != null && this.Dd.size() != 0) {
                int size = this.Dd.size();
                boolean zA = false;
                for (int i2 = 0; i2 < size; i2++) {
                    zA |= this.Dd.get(i2).a(arrayList, arrayList2);
                }
                this.Dd.clear();
                this.Ci.getHandler().removeCallbacks(this.DE);
                return zA;
            }
            return false;
        }
    }

    void fR() {
        if (this.Dw) {
            this.Dw = false;
            fL();
        }
    }

    void fS() {
        if (this.Dm != null) {
            for (int i2 = 0; i2 < this.Dm.size(); i2++) {
                this.Dm.get(i2).onBackStackChanged();
            }
        }
    }

    void b(android.support.v4.app.c cVar) {
        if (this.Di == null) {
            this.Di = new ArrayList<>();
        }
        this.Di.add(cVar);
    }

    boolean a(ArrayList<android.support.v4.app.c> arrayList, ArrayList<Boolean> arrayList2, String str, int i2, int i3) {
        int size;
        ArrayList<android.support.v4.app.c> arrayList3 = this.Di;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i2 < 0 && (i3 & 1) == 0) {
            int size2 = arrayList3.size() - 1;
            if (size2 < 0) {
                return false;
            }
            arrayList.add(this.Di.remove(size2));
            arrayList2.add(true);
        } else {
            if (str != null || i2 >= 0) {
                size = this.Di.size() - 1;
                while (size >= 0) {
                    android.support.v4.app.c cVar = this.Di.get(size);
                    if ((str != null && str.equals(cVar.getName())) || (i2 >= 0 && i2 == cVar.Bq)) {
                        break;
                    }
                    size--;
                }
                if (size < 0) {
                    return false;
                }
                if ((i3 & 1) != 0) {
                    size--;
                    while (size >= 0) {
                        android.support.v4.app.c cVar2 = this.Di.get(size);
                        if ((str == null || !str.equals(cVar2.getName())) && (i2 < 0 || i2 != cVar2.Bq)) {
                            break;
                        }
                        size--;
                    }
                }
            } else {
                size = -1;
            }
            if (size == this.Di.size() - 1) {
                return false;
            }
            for (int size3 = this.Di.size() - 1; size3 > size; size3--) {
                arrayList.add(this.Di.remove(size3));
                arrayList2.add(true);
            }
        }
        return true;
    }

    l fT() {
        a(this.DD);
        return this.DD;
    }

    private static void a(l lVar) {
        if (lVar == null) {
            return;
        }
        List<Fragment> fragments = lVar.getFragments();
        if (fragments != null) {
            Iterator<Fragment> it = fragments.iterator();
            while (it.hasNext()) {
                it.next().mRetaining = true;
            }
        }
        List<l> listGb = lVar.gb();
        if (listGb != null) {
            Iterator<l> it2 = listGb.iterator();
            while (it2.hasNext()) {
                a(it2.next());
            }
        }
    }

    void fU() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        l lVar;
        if (this.Dh != null) {
            arrayList = null;
            arrayList2 = null;
            arrayList3 = null;
            for (int i2 = 0; i2 < this.Dh.size(); i2++) {
                Fragment fragmentValueAt = this.Dh.valueAt(i2);
                if (fragmentValueAt != null) {
                    if (fragmentValueAt.Cr) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(fragmentValueAt);
                        fragmentValueAt.BY = fragmentValueAt.BX != null ? fragmentValueAt.BX.Bq : -1;
                        if (DEBUG) {
                            Log.v("FragmentManager", "retainNonConfig: keeping retained " + fragmentValueAt);
                        }
                    }
                    if (fragmentValueAt.Cj != null) {
                        fragmentValueAt.Cj.fU();
                        lVar = fragmentValueAt.Cj.DD;
                    } else {
                        lVar = fragmentValueAt.Ck;
                    }
                    if (arrayList2 == null && lVar != null) {
                        arrayList2 = new ArrayList(this.Dh.size());
                        for (int i3 = 0; i3 < i2; i3++) {
                            arrayList2.add(null);
                        }
                    }
                    if (arrayList2 != null) {
                        arrayList2.add(lVar);
                    }
                    if (arrayList3 == null && fragmentValueAt.mViewModelStore != null) {
                        arrayList3 = new ArrayList(this.Dh.size());
                        for (int i4 = 0; i4 < i2; i4++) {
                            arrayList3.add(null);
                        }
                    }
                    if (arrayList3 != null) {
                        arrayList3.add(fragmentValueAt.mViewModelStore);
                    }
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
            arrayList3 = null;
        }
        if (arrayList == null && arrayList2 == null && arrayList3 == null) {
            this.DD = null;
        } else {
            this.DD = new l(arrayList, arrayList2, arrayList3);
        }
    }

    void w(Fragment fragment) {
        if (fragment.Cw == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = this.DB;
        if (sparseArray == null) {
            this.DB = new SparseArray<>();
        } else {
            sparseArray.clear();
        }
        fragment.Cw.saveHierarchyState(this.DB);
        if (this.DB.size() > 0) {
            fragment.BT = this.DB;
            this.DB = null;
        }
    }

    Bundle x(Fragment fragment) {
        Bundle bundle;
        if (this.DA == null) {
            this.DA = new Bundle();
        }
        fragment.k(this.DA);
        d(fragment, this.DA, false);
        if (this.DA.isEmpty()) {
            bundle = null;
        } else {
            bundle = this.DA;
            this.DA = null;
        }
        if (fragment.mV != null) {
            w(fragment);
        }
        if (fragment.BT != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", fragment.BT);
        }
        if (!fragment.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", fragment.mUserVisibleHint);
        }
        return bundle;
    }

    Parcelable saveAllState() {
        int[] iArr;
        int size;
        fP();
        fQ();
        execPendingActions();
        this.Du = true;
        BackStackState[] backStackStateArr = null;
        this.DD = null;
        SparseArray<Fragment> sparseArray = this.Dh;
        if (sparseArray == null || sparseArray.size() <= 0) {
            return null;
        }
        int size2 = this.Dh.size();
        FragmentState[] fragmentStateArr = new FragmentState[size2];
        boolean z = false;
        for (int i2 = 0; i2 < size2; i2++) {
            Fragment fragmentValueAt = this.Dh.valueAt(i2);
            if (fragmentValueAt != null) {
                if (fragmentValueAt.Bq < 0) {
                    a(new IllegalStateException("Failure saving state: active " + fragmentValueAt + " has cleared index: " + fragmentValueAt.Bq));
                }
                FragmentState fragmentState = new FragmentState(fragmentValueAt);
                fragmentStateArr[i2] = fragmentState;
                if (fragmentValueAt.mE > 0 && fragmentState.BS == null) {
                    fragmentState.BS = x(fragmentValueAt);
                    if (fragmentValueAt.BX != null) {
                        if (fragmentValueAt.BX.Bq < 0) {
                            a(new IllegalStateException("Failure saving state: " + fragmentValueAt + " has target not in fragment manager: " + fragmentValueAt.BX));
                        }
                        if (fragmentState.BS == null) {
                            fragmentState.BS = new Bundle();
                        }
                        a(fragmentState.BS, "android:target_state", fragmentValueAt.BX);
                        if (fragmentValueAt.BZ != 0) {
                            fragmentState.BS.putInt("android:target_req_state", fragmentValueAt.BZ);
                        }
                    }
                } else {
                    fragmentState.BS = fragmentValueAt.BS;
                }
                if (DEBUG) {
                    Log.v("FragmentManager", "Saved state of " + fragmentValueAt + ": " + fragmentState.BS);
                }
                z = true;
            }
        }
        if (!z) {
            if (DEBUG) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        int size3 = this.Dg.size();
        if (size3 > 0) {
            iArr = new int[size3];
            for (int i3 = 0; i3 < size3; i3++) {
                iArr[i3] = this.Dg.get(i3).Bq;
                if (iArr[i3] < 0) {
                    a(new IllegalStateException("Failure saving state: active " + this.Dg.get(i3) + " has cleared index: " + iArr[i3]));
                }
                if (DEBUG) {
                    Log.v("FragmentManager", "saveAllState: adding fragment #" + i3 + ": " + this.Dg.get(i3));
                }
            }
        } else {
            iArr = null;
        }
        ArrayList<android.support.v4.app.c> arrayList = this.Di;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            backStackStateArr = new BackStackState[size];
            for (int i4 = 0; i4 < size; i4++) {
                backStackStateArr[i4] = new BackStackState(this.Di.get(i4));
                if (DEBUG) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i4 + ": " + this.Di.get(i4));
                }
            }
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.Eb = fragmentStateArr;
        fragmentManagerState.Ec = iArr;
        fragmentManagerState.Ed = backStackStateArr;
        Fragment fragment = this.Dr;
        if (fragment != null) {
            fragmentManagerState.Ee = fragment.Bq;
        }
        fragmentManagerState.Df = this.Df;
        fU();
        return fragmentManagerState;
    }

    void a(Parcelable parcelable, l lVar) {
        List<l> listGb;
        List<android.arch.lifecycle.o> listGd;
        if (parcelable == null) {
            return;
        }
        FragmentManagerState fragmentManagerState = (FragmentManagerState) parcelable;
        if (fragmentManagerState.Eb == null) {
            return;
        }
        if (lVar != null) {
            List<Fragment> fragments = lVar.getFragments();
            listGb = lVar.gb();
            listGd = lVar.gd();
            int size = fragments != null ? fragments.size() : 0;
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fragment = fragments.get(i2);
                if (DEBUG) {
                    Log.v("FragmentManager", "restoreAllState: re-attaching retained " + fragment);
                }
                int i3 = 0;
                while (i3 < fragmentManagerState.Eb.length && fragmentManagerState.Eb[i3].Bq != fragment.Bq) {
                    i3++;
                }
                if (i3 == fragmentManagerState.Eb.length) {
                    a(new IllegalStateException("Could not find active fragment with index " + fragment.Bq));
                }
                FragmentState fragmentState = fragmentManagerState.Eb[i3];
                fragmentState.Ej = fragment;
                fragment.BT = null;
                fragment.Cg = 0;
                fragment.Cd = false;
                fragment.Ca = false;
                fragment.BX = null;
                if (fragmentState.BS != null) {
                    fragmentState.BS.setClassLoader(this.Ci.getContext().getClassLoader());
                    fragment.BT = fragmentState.BS.getSparseParcelableArray("android:view_state");
                    fragment.BS = fragmentState.BS;
                }
            }
        } else {
            listGb = null;
            listGd = null;
        }
        this.Dh = new SparseArray<>(fragmentManagerState.Eb.length);
        int i4 = 0;
        while (i4 < fragmentManagerState.Eb.length) {
            FragmentState fragmentState2 = fragmentManagerState.Eb[i4];
            if (fragmentState2 != null) {
                Fragment fragmentA = fragmentState2.a(this.Ci, this.Dp, this.Dq, (listGb == null || i4 >= listGb.size()) ? null : listGb.get(i4), (listGd == null || i4 >= listGd.size()) ? null : listGd.get(i4));
                if (DEBUG) {
                    Log.v("FragmentManager", "restoreAllState: active #" + i4 + ": " + fragmentA);
                }
                this.Dh.put(fragmentA.Bq, fragmentA);
                fragmentState2.Ej = null;
            }
            i4++;
        }
        if (lVar != null) {
            List<Fragment> fragments2 = lVar.getFragments();
            int size2 = fragments2 != null ? fragments2.size() : 0;
            for (int i5 = 0; i5 < size2; i5++) {
                Fragment fragment2 = fragments2.get(i5);
                if (fragment2.BY >= 0) {
                    fragment2.BX = this.Dh.get(fragment2.BY);
                    if (fragment2.BX == null) {
                        Log.w("FragmentManager", "Re-attaching retained fragment " + fragment2 + " target no longer exists: " + fragment2.BY);
                    }
                }
            }
        }
        this.Dg.clear();
        if (fragmentManagerState.Ec != null) {
            for (int i6 = 0; i6 < fragmentManagerState.Ec.length; i6++) {
                Fragment fragment3 = this.Dh.get(fragmentManagerState.Ec[i6]);
                if (fragment3 == null) {
                    a(new IllegalStateException("No instantiated fragment for index #" + fragmentManagerState.Ec[i6]));
                }
                fragment3.Ca = true;
                if (DEBUG) {
                    Log.v("FragmentManager", "restoreAllState: added #" + i6 + ": " + fragment3);
                }
                if (this.Dg.contains(fragment3)) {
                    throw new IllegalStateException("Already added!");
                }
                synchronized (this.Dg) {
                    this.Dg.add(fragment3);
                }
            }
        }
        if (fragmentManagerState.Ed != null) {
            this.Di = new ArrayList<>(fragmentManagerState.Ed.length);
            for (int i7 = 0; i7 < fragmentManagerState.Ed.length; i7++) {
                android.support.v4.app.c cVarA = fragmentManagerState.Ed[i7].a(this);
                if (DEBUG) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i7 + " (index " + cVarA.Bq + "): " + cVarA);
                    PrintWriter printWriter = new PrintWriter(new android.support.v4.f.e("FragmentManager"));
                    cVarA.a("  ", printWriter, false);
                    printWriter.close();
                }
                this.Di.add(cVarA);
                if (cVarA.Bq >= 0) {
                    a(cVarA.Bq, cVarA);
                }
            }
        } else {
            this.Di = null;
        }
        if (fragmentManagerState.Ee >= 0) {
            this.Dr = this.Dh.get(fragmentManagerState.Ee);
        }
        this.Df = fragmentManagerState.Df;
    }

    private void fV() {
        SparseArray<Fragment> sparseArray = this.Dh;
        if (sparseArray != null) {
            for (int size = sparseArray.size() - 1; size >= 0; size--) {
                if (this.Dh.valueAt(size) == null) {
                    SparseArray<Fragment> sparseArray2 = this.Dh;
                    sparseArray2.delete(sparseArray2.keyAt(size));
                }
            }
        }
    }

    public void a(android.support.v4.app.i iVar, android.support.v4.app.g gVar, Fragment fragment) {
        if (this.Ci != null) {
            throw new IllegalStateException("Already attached");
        }
        this.Ci = iVar;
        this.Dp = gVar;
        this.Dq = fragment;
    }

    public void noteStateNotSaved() {
        this.DD = null;
        this.Du = false;
        this.mStopped = false;
        int size = this.Dg.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.Dg.get(i2);
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    public void dispatchCreate() {
        this.Du = false;
        this.mStopped = false;
        bf(1);
    }

    public void dispatchActivityCreated() {
        this.Du = false;
        this.mStopped = false;
        bf(2);
    }

    public void dispatchStart() {
        this.Du = false;
        this.mStopped = false;
        bf(4);
    }

    public void dispatchResume() {
        this.Du = false;
        this.mStopped = false;
        bf(5);
    }

    public void dispatchPause() {
        bf(4);
    }

    public void dispatchStop() {
        this.mStopped = true;
        bf(3);
    }

    public void fI() {
        bf(2);
    }

    public void dispatchDestroyView() {
        bf(1);
    }

    public void dispatchDestroy() {
        this.vO = true;
        execPendingActions();
        bf(0);
        this.Ci = null;
        this.Dp = null;
        this.Dq = null;
    }

    private void bf(int i2) {
        try {
            this.De = true;
            l(i2, false);
            this.De = false;
            execPendingActions();
        } catch (Throwable th) {
            this.De = false;
            throw th;
        }
    }

    public void dispatchMultiWindowModeChanged(boolean z) {
        for (int size = this.Dg.size() - 1; size >= 0; size--) {
            Fragment fragment = this.Dg.get(size);
            if (fragment != null) {
                fragment.J(z);
            }
        }
    }

    public void dispatchPictureInPictureModeChanged(boolean z) {
        for (int size = this.Dg.size() - 1; size >= 0; size--) {
            Fragment fragment = this.Dg.get(size);
            if (fragment != null) {
                fragment.K(z);
            }
        }
    }

    public void dispatchConfigurationChanged(Configuration configuration) {
        for (int i2 = 0; i2 < this.Dg.size(); i2++) {
            Fragment fragment = this.Dg.get(i2);
            if (fragment != null) {
                fragment.a(configuration);
            }
        }
    }

    public void dispatchLowMemory() {
        for (int i2 = 0; i2 < this.Dg.size(); i2++) {
            Fragment fragment = this.Dg.get(i2);
            if (fragment != null) {
                fragment.fo();
            }
        }
    }

    public boolean dispatchCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        if (this.Do < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (int i2 = 0; i2 < this.Dg.size(); i2++) {
            Fragment fragment = this.Dg.get(i2);
            if (fragment != null && fragment.a(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.Dj != null) {
            for (int i3 = 0; i3 < this.Dj.size(); i3++) {
                Fragment fragment2 = this.Dj.get(i3);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.Dj = arrayList;
        return z;
    }

    public boolean dispatchPrepareOptionsMenu(Menu menu) {
        if (this.Do < 1) {
            return false;
        }
        boolean z = false;
        for (int i2 = 0; i2 < this.Dg.size(); i2++) {
            Fragment fragment = this.Dg.get(i2);
            if (fragment != null && fragment.a(menu)) {
                z = true;
            }
        }
        return z;
    }

    public boolean dispatchOptionsItemSelected(MenuItem menuItem) {
        if (this.Do < 1) {
            return false;
        }
        for (int i2 = 0; i2 < this.Dg.size(); i2++) {
            Fragment fragment = this.Dg.get(i2);
            if (fragment != null && fragment.c(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public boolean dispatchContextItemSelected(MenuItem menuItem) {
        if (this.Do < 1) {
            return false;
        }
        for (int i2 = 0; i2 < this.Dg.size(); i2++) {
            Fragment fragment = this.Dg.get(i2);
            if (fragment != null && fragment.d(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void dispatchOptionsMenuClosed(Menu menu) {
        if (this.Do < 1) {
            return;
        }
        for (int i2 = 0; i2 < this.Dg.size(); i2++) {
            Fragment fragment = this.Dg.get(i2);
            if (fragment != null) {
                fragment.b(menu);
            }
        }
    }

    public void y(Fragment fragment) {
        if (fragment != null && (this.Dh.get(fragment.Bq) != fragment || (fragment.Ci != null && fragment.eZ() != this))) {
            throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
        }
        this.Dr = fragment;
    }

    public Fragment fW() {
        return this.Dr;
    }

    @Override // android.support.v4.app.j
    public void a(j.b bVar, boolean z) {
        this.Dn.add(new android.support.v4.f.j<>(bVar, Boolean.valueOf(z)));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.support.v4.app.j
    public void a(j.b bVar) {
        synchronized (this.Dn) {
            int size = this.Dn.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (this.Dn.get(i2).first == bVar) {
                    this.Dn.remove(i2);
                    break;
                }
            }
        }
    }

    void a(Fragment fragment, Context context, boolean z) {
        Fragment fragment2 = this.Dq;
        if (fragment2 != null) {
            j jVarEZ = fragment2.eZ();
            if (jVarEZ instanceof k) {
                ((k) jVarEZ).a(fragment, context, true);
            }
        }
        for (android.support.v4.f.j<j.b, Boolean> jVar : this.Dn) {
            if (!z || jVar.second.booleanValue()) {
                jVar.first.onFragmentPreAttached(this, fragment, context);
            }
        }
    }

    void b(Fragment fragment, Context context, boolean z) {
        Fragment fragment2 = this.Dq;
        if (fragment2 != null) {
            j jVarEZ = fragment2.eZ();
            if (jVarEZ instanceof k) {
                ((k) jVarEZ).b(fragment, context, true);
            }
        }
        for (android.support.v4.f.j<j.b, Boolean> jVar : this.Dn) {
            if (!z || jVar.second.booleanValue()) {
                jVar.first.onFragmentAttached(this, fragment, context);
            }
        }
    }

    void a(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragment2 = this.Dq;
        if (fragment2 != null) {
            j jVarEZ = fragment2.eZ();
            if (jVarEZ instanceof k) {
                ((k) jVarEZ).a(fragment, bundle, true);
            }
        }
        for (android.support.v4.f.j<j.b, Boolean> jVar : this.Dn) {
            if (!z || jVar.second.booleanValue()) {
                jVar.first.onFragmentPreCreated(this, fragment, bundle);
            }
        }
    }

    void b(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragment2 = this.Dq;
        if (fragment2 != null) {
            j jVarEZ = fragment2.eZ();
            if (jVarEZ instanceof k) {
                ((k) jVarEZ).b(fragment, bundle, true);
            }
        }
        for (android.support.v4.f.j<j.b, Boolean> jVar : this.Dn) {
            if (!z || jVar.second.booleanValue()) {
                jVar.first.onFragmentCreated(this, fragment, bundle);
            }
        }
    }

    void c(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragment2 = this.Dq;
        if (fragment2 != null) {
            j jVarEZ = fragment2.eZ();
            if (jVarEZ instanceof k) {
                ((k) jVarEZ).c(fragment, bundle, true);
            }
        }
        for (android.support.v4.f.j<j.b, Boolean> jVar : this.Dn) {
            if (!z || jVar.second.booleanValue()) {
                jVar.first.onFragmentActivityCreated(this, fragment, bundle);
            }
        }
    }

    void a(Fragment fragment, View view, Bundle bundle, boolean z) {
        Fragment fragment2 = this.Dq;
        if (fragment2 != null) {
            j jVarEZ = fragment2.eZ();
            if (jVarEZ instanceof k) {
                ((k) jVarEZ).a(fragment, view, bundle, true);
            }
        }
        for (android.support.v4.f.j<j.b, Boolean> jVar : this.Dn) {
            if (!z || jVar.second.booleanValue()) {
                jVar.first.onFragmentViewCreated(this, fragment, view, bundle);
            }
        }
    }

    void b(Fragment fragment, boolean z) {
        Fragment fragment2 = this.Dq;
        if (fragment2 != null) {
            j jVarEZ = fragment2.eZ();
            if (jVarEZ instanceof k) {
                ((k) jVarEZ).b(fragment, true);
            }
        }
        for (android.support.v4.f.j<j.b, Boolean> jVar : this.Dn) {
            if (!z || jVar.second.booleanValue()) {
                jVar.first.onFragmentStarted(this, fragment);
            }
        }
    }

    void c(Fragment fragment, boolean z) {
        Fragment fragment2 = this.Dq;
        if (fragment2 != null) {
            j jVarEZ = fragment2.eZ();
            if (jVarEZ instanceof k) {
                ((k) jVarEZ).c(fragment, true);
            }
        }
        for (android.support.v4.f.j<j.b, Boolean> jVar : this.Dn) {
            if (!z || jVar.second.booleanValue()) {
                jVar.first.onFragmentResumed(this, fragment);
            }
        }
    }

    void d(Fragment fragment, boolean z) {
        Fragment fragment2 = this.Dq;
        if (fragment2 != null) {
            j jVarEZ = fragment2.eZ();
            if (jVarEZ instanceof k) {
                ((k) jVarEZ).d(fragment, true);
            }
        }
        for (android.support.v4.f.j<j.b, Boolean> jVar : this.Dn) {
            if (!z || jVar.second.booleanValue()) {
                jVar.first.onFragmentPaused(this, fragment);
            }
        }
    }

    void e(Fragment fragment, boolean z) {
        Fragment fragment2 = this.Dq;
        if (fragment2 != null) {
            j jVarEZ = fragment2.eZ();
            if (jVarEZ instanceof k) {
                ((k) jVarEZ).e(fragment, true);
            }
        }
        for (android.support.v4.f.j<j.b, Boolean> jVar : this.Dn) {
            if (!z || jVar.second.booleanValue()) {
                jVar.first.onFragmentStopped(this, fragment);
            }
        }
    }

    void d(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragment2 = this.Dq;
        if (fragment2 != null) {
            j jVarEZ = fragment2.eZ();
            if (jVarEZ instanceof k) {
                ((k) jVarEZ).d(fragment, bundle, true);
            }
        }
        for (android.support.v4.f.j<j.b, Boolean> jVar : this.Dn) {
            if (!z || jVar.second.booleanValue()) {
                jVar.first.onFragmentSaveInstanceState(this, fragment, bundle);
            }
        }
    }

    void f(Fragment fragment, boolean z) {
        Fragment fragment2 = this.Dq;
        if (fragment2 != null) {
            j jVarEZ = fragment2.eZ();
            if (jVarEZ instanceof k) {
                ((k) jVarEZ).f(fragment, true);
            }
        }
        for (android.support.v4.f.j<j.b, Boolean> jVar : this.Dn) {
            if (!z || jVar.second.booleanValue()) {
                jVar.first.onFragmentViewDestroyed(this, fragment);
            }
        }
    }

    void g(Fragment fragment, boolean z) {
        Fragment fragment2 = this.Dq;
        if (fragment2 != null) {
            j jVarEZ = fragment2.eZ();
            if (jVarEZ instanceof k) {
                ((k) jVarEZ).g(fragment, true);
            }
        }
        for (android.support.v4.f.j<j.b, Boolean> jVar : this.Dn) {
            if (!z || jVar.second.booleanValue()) {
                jVar.first.onFragmentDestroyed(this, fragment);
            }
        }
    }

    void h(Fragment fragment, boolean z) {
        Fragment fragment2 = this.Dq;
        if (fragment2 != null) {
            j jVarEZ = fragment2.eZ();
            if (jVarEZ instanceof k) {
                ((k) jVarEZ).h(fragment, true);
            }
        }
        for (android.support.v4.f.j<j.b, Boolean> jVar : this.Dn) {
            if (!z || jVar.second.booleanValue()) {
                jVar.first.onFragmentDetached(this, fragment);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        Fragment fragment;
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.DU);
        String string = attributeValue == null ? typedArrayObtainStyledAttributes.getString(0) : attributeValue;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        String string2 = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        if (!Fragment.m(this.Ci.getContext(), string)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string2 == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + string);
        }
        Fragment fragmentBb = resourceId != -1 ? bb(resourceId) : null;
        if (fragmentBb == null && string2 != null) {
            fragmentBb = Z(string2);
        }
        if (fragmentBb == null && id != -1) {
            fragmentBb = bb(id);
        }
        if (DEBUG) {
            Log.v("FragmentManager", "onCreateView: id=0x" + Integer.toHexString(resourceId) + " fname=" + string + " existing=" + fragmentBb);
        }
        if (fragmentBb == null) {
            Fragment fragmentB = this.Dp.b(context, string, null);
            fragmentB.Cc = true;
            fragmentB.Cm = resourceId != 0 ? resourceId : id;
            fragmentB.Cn = id;
            fragmentB.Co = string2;
            fragmentB.Cd = true;
            fragmentB.Ch = this;
            android.support.v4.app.i iVar = this.Ci;
            fragmentB.Ci = iVar;
            fragmentB.onInflate(iVar.getContext(), attributeSet, fragmentB.BS);
            a(fragmentB, true);
            fragment = fragmentB;
        } else {
            if (fragmentBb.Cd) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string2 + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + string);
            }
            fragmentBb.Cd = true;
            fragmentBb.Ci = this.Ci;
            if (!fragmentBb.mRetaining) {
                fragmentBb.onInflate(this.Ci.getContext(), attributeSet, fragmentBb.BS);
            }
            fragment = fragmentBb;
        }
        if (this.Do < 1 && fragment.Cc) {
            a(fragment, 1, 0, 0, false);
        } else {
            k(fragment);
        }
        if (fragment.mV == null) {
            throw new IllegalStateException("Fragment " + string + " did not create a view.");
        }
        if (resourceId != 0) {
            fragment.mV.setId(resourceId);
        }
        if (fragment.mV.getTag() == null) {
            fragment.mV.setTag(string2);
        }
        return fragment.mV;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private class h implements g {
        final int kF;
        final int mFlags;
        final String mName;

        h(String str, int i, int i2) {
            this.mName = str;
            this.kF = i;
            this.mFlags = i2;
        }

        @Override // android.support.v4.app.k.g
        public boolean a(ArrayList<android.support.v4.app.c> arrayList, ArrayList<Boolean> arrayList2) {
            j jVarFb;
            if (k.this.Dr == null || this.kF >= 0 || this.mName != null || (jVarFb = k.this.Dr.fb()) == null || !jVarFb.popBackStackImmediate()) {
                return k.this.a(arrayList, arrayList2, this.mName, this.kF, this.mFlags);
            }
            return false;
        }
    }

    static class i implements Fragment.c {
        private final boolean DV;
        private final android.support.v4.app.c DW;
        private int DX;

        i(android.support.v4.app.c cVar, boolean z) {
            this.DV = z;
            this.DW = cVar;
        }

        @Override // android.support.v4.app.Fragment.c
        public void fF() {
            this.DX--;
            if (this.DX != 0) {
                return;
            }
            this.DW.Bf.fN();
        }

        @Override // android.support.v4.app.Fragment.c
        public void startListening() {
            this.DX++;
        }

        public boolean fY() {
            return this.DX == 0;
        }

        public void fZ() {
            boolean z = this.DX > 0;
            k kVar = this.DW.Bf;
            int size = kVar.Dg.size();
            for (int i = 0; i < size; i++) {
                Fragment fragment = kVar.Dg.get(i);
                fragment.b((Fragment.c) null);
                if (z && fragment.eV()) {
                    fragment.startPostponedEnterTransition();
                }
            }
            this.DW.Bf.a(this.DW, this.DV, !z, true);
        }

        public void ga() {
            this.DW.Bf.a(this.DW, this.DV, false, false);
        }
    }

    private static class c {
        public final Animation DQ;
        public final Animator DR;

        private c(Animation animation) {
            this.DQ = animation;
            this.DR = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        private c(Animator animator) {
            this.DQ = null;
            this.DR = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    private static class b implements Animation.AnimationListener {
        private final Animation.AnimationListener DP;

        private b(Animation.AnimationListener animationListener) {
            this.DP = animationListener;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            Animation.AnimationListener animationListener = this.DP;
            if (animationListener != null) {
                animationListener.onAnimationStart(animation);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            Animation.AnimationListener animationListener = this.DP;
            if (animationListener != null) {
                animationListener.onAnimationEnd(animation);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            Animation.AnimationListener animationListener = this.DP;
            if (animationListener != null) {
                animationListener.onAnimationRepeat(animation);
            }
        }
    }

    private static class a extends b {
        View mV;

        a(View view, Animation.AnimationListener animationListener) {
            super(animationListener);
            this.mV = view;
        }

        @Override // android.support.v4.app.k.b, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (android.support.v4.view.t.aH(this.mV) || Build.VERSION.SDK_INT >= 24) {
                this.mV.post(new Runnable() { // from class: android.support.v4.app.k.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.mV.setLayerType(0, null);
                    }
                });
            } else {
                this.mV.setLayerType(0, null);
            }
            super.onAnimationEnd(animation);
        }
    }

    private static class d extends AnimatorListenerAdapter {
        View mV;

        d(View view) {
            this.mV = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.mV.setLayerType(2, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.mV.setLayerType(0, null);
            animator.removeListener(this);
        }
    }

    private static class e extends AnimationSet implements Runnable {
        private final ViewGroup AO;
        private final View DS;
        private boolean DT;
        private boolean zo;

        e(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.AO = viewGroup;
            this.DS = view;
            addAnimation(animation);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation) {
            if (this.zo) {
                return !this.DT;
            }
            if (!super.getTransformation(j, transformation)) {
                this.zo = true;
                aa.a(this.AO, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation, float f) {
            if (this.zo) {
                return !this.DT;
            }
            if (!super.getTransformation(j, transformation, f)) {
                this.zo = true;
                aa.a(this.AO, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.AO.endViewTransition(this.DS);
            this.DT = true;
        }
    }
}
