package android.support.v4.app;

import android.animation.Animator;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class Fragment implements android.arch.lifecycle.e, ComponentCallbacks, View.OnCreateContextMenuListener {
    private static final android.support.v4.f.m<String, Class<?>> BQ = new android.support.v4.f.m<>();
    static final Object BR = new Object();
    Bundle BS;
    SparseArray<Parcelable> BT;
    Boolean BU;
    String BV;
    Bundle BW;
    Fragment BX;
    int BZ;
    boolean CA;
    float CB;
    boolean CC;
    boolean Ca;
    boolean Cb;
    boolean Cc;
    boolean Cd;
    boolean Ce;
    boolean Cf;
    int Cg;
    k Ch;
    i Ci;
    k Cj;
    l Ck;
    Fragment Cl;
    int Cm;
    int Cn;
    String Co;
    boolean Cp;
    boolean Cq;
    boolean Cr;
    boolean Cs;
    boolean Cu;
    ViewGroup Cv;
    View Cw;
    LoaderManagerImpl Cx;
    a Cy;
    boolean Cz;
    LayoutInflater lb;
    boolean mDeferStart;
    boolean mRetaining;
    View mV;
    android.arch.lifecycle.o mViewModelStore;
    int mE = 0;
    int Bq = -1;
    int BY = -1;
    boolean Ct = true;
    boolean mUserVisibleHint = true;
    android.arch.lifecycle.f mLifecycleRegistry = new android.arch.lifecycle.f(this);

    interface c {
        void fF();

        void startListening();
    }

    public Animation a(int i, boolean z, int i2) {
        return null;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public void onAttachFragment(Fragment fragment) {
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public Animator onCreateAnimator(int i, boolean z, int i2) {
        return null;
    }

    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    public void onDestroyOptionsMenu() {
    }

    public void onHiddenChanged(boolean z) {
    }

    public void onMultiWindowModeChanged(boolean z) {
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPictureInPictureModeChanged(boolean z) {
    }

    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    @Override // android.arch.lifecycle.e
    public android.arch.lifecycle.c getLifecycle() {
        return this.mLifecycleRegistry;
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: android.support.v4.app.Fragment.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ba, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        final Bundle CX;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        SavedState(Bundle bundle) {
            this.CX = bundle;
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            Bundle bundle;
            this.CX = parcel.readBundle();
            if (classLoader == null || (bundle = this.CX) == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeBundle(this.CX);
        }
    }

    public static class b extends RuntimeException {
        public b(String str, Exception exc) {
            super(str, exc);
        }
    }

    public static Fragment b(Context context, String str, Bundle bundle) {
        try {
            Class<?> clsLoadClass = BQ.get(str);
            if (clsLoadClass == null) {
                clsLoadClass = context.getClassLoader().loadClass(str);
                BQ.put(str, clsLoadClass);
            }
            Fragment fragment = (Fragment) clsLoadClass.getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle != null) {
                bundle.setClassLoader(fragment.getClass().getClassLoader());
                fragment.setArguments(bundle);
            }
            return fragment;
        } catch (ClassNotFoundException e) {
            throw new b("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e);
        } catch (IllegalAccessException e2) {
            throw new b("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (InstantiationException e3) {
            throw new b("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e3);
        } catch (NoSuchMethodException e4) {
            throw new b("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e4);
        } catch (InvocationTargetException e5) {
            throw new b("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e5);
        }
    }

    static boolean m(Context context, String str) {
        try {
            Class<?> clsLoadClass = BQ.get(str);
            if (clsLoadClass == null) {
                clsLoadClass = context.getClassLoader().loadClass(str);
                BQ.put(str, clsLoadClass);
            }
            return Fragment.class.isAssignableFrom(clsLoadClass);
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    final void e(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.BT;
        if (sparseArray != null) {
            this.Cw.restoreHierarchyState(sparseArray);
            this.BT = null;
        }
        this.Cu = false;
        onViewStateRestored(bundle);
        if (this.Cu) {
            return;
        }
        throw new ad("Fragment " + this + " did not call through to super.onViewStateRestored()");
    }

    final void c(int i, Fragment fragment) {
        this.Bq = i;
        if (fragment != null) {
            this.BV = fragment.BV + Constants.COLON_SEPARATOR + this.Bq;
            return;
        }
        this.BV = "android:fragment:" + this.Bq;
    }

    final boolean eW() {
        return this.Cg > 0;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
        android.support.v4.f.d.a(this, sb);
        if (this.Bq >= 0) {
            sb.append(" #");
            sb.append(this.Bq);
        }
        if (this.Cm != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.Cm));
        }
        if (this.Co != null) {
            sb.append(" ");
            sb.append(this.Co);
        }
        sb.append('}');
        return sb.toString();
    }

    public void setArguments(Bundle bundle) {
        if (this.Bq >= 0 && isStateSaved()) {
            throw new IllegalStateException("Fragment already active and state has been saved");
        }
        this.BW = bundle;
    }

    public final Bundle getArguments() {
        return this.BW;
    }

    public final boolean isStateSaved() {
        k kVar = this.Ch;
        if (kVar == null) {
            return false;
        }
        return kVar.isStateSaved();
    }

    public void a(SavedState savedState) {
        if (this.Bq >= 0) {
            throw new IllegalStateException("Fragment already active");
        }
        this.BS = (savedState == null || savedState.CX == null) ? null : savedState.CX;
    }

    public Context getContext() {
        i iVar = this.Ci;
        if (iVar == null) {
            return null;
        }
        return iVar.getContext();
    }

    public final Context eX() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public final FragmentActivity eY() {
        i iVar = this.Ci;
        if (iVar == null) {
            return null;
        }
        return (FragmentActivity) iVar.getActivity();
    }

    public final Resources getResources() {
        return eX().getResources();
    }

    public final String getString(int i) {
        return getResources().getString(i);
    }

    public final String getString(int i, Object... objArr) {
        return getResources().getString(i, objArr);
    }

    public final j eZ() {
        return this.Ch;
    }

    public final j fa() {
        if (this.Cj == null) {
            fl();
            int i = this.mE;
            if (i >= 5) {
                this.Cj.dispatchResume();
            } else if (i >= 4) {
                this.Cj.dispatchStart();
            } else if (i >= 2) {
                this.Cj.dispatchActivityCreated();
            } else if (i >= 1) {
                this.Cj.dispatchCreate();
            }
        }
        return this.Cj;
    }

    j fb() {
        return this.Cj;
    }

    public final Fragment fc() {
        return this.Cl;
    }

    public final boolean isAdded() {
        return this.Ci != null && this.Ca;
    }

    public final boolean isDetached() {
        return this.Cq;
    }

    public final boolean isRemoving() {
        return this.Cb;
    }

    public final boolean isResumed() {
        return this.mE >= 5;
    }

    public final boolean isVisible() {
        View view;
        return (!isAdded() || isHidden() || (view = this.mV) == null || view.getWindowToken() == null || this.mV.getVisibility() != 0) ? false : true;
    }

    public final boolean isHidden() {
        return this.Cp;
    }

    public void setRetainInstance(boolean z) {
        this.Cr = z;
    }

    public void setMenuVisibility(boolean z) {
        if (this.Ct != z) {
            this.Ct = z;
            if (this.Cs && isAdded() && !isHidden()) {
                this.Ci.fG();
            }
        }
    }

    public void setUserVisibleHint(boolean z) {
        if (!this.mUserVisibleHint && z && this.mE < 4 && this.Ch != null && isAdded()) {
            this.Ch.j(this);
        }
        this.mUserVisibleHint = z;
        this.mDeferStart = this.mE < 4 && !z;
        if (this.BS != null) {
            this.BU = Boolean.valueOf(this.mUserVisibleHint);
        }
    }

    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public void startActivity(Intent intent) {
        startActivity(intent, null);
    }

    public void startActivity(Intent intent, Bundle bundle) {
        i iVar = this.Ci;
        if (iVar == null) {
            throw new IllegalStateException("Fragment " + this + " not attached to Activity");
        }
        iVar.a(this, intent, -1, bundle);
    }

    public void startActivityForResult(Intent intent, int i) {
        startActivityForResult(intent, i, null);
    }

    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        i iVar = this.Ci;
        if (iVar == null) {
            throw new IllegalStateException("Fragment " + this + " not attached to Activity");
        }
        iVar.a(this, intent, i, bundle);
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return g(bundle);
    }

    LayoutInflater f(Bundle bundle) {
        this.lb = onGetLayoutInflater(bundle);
        return this.lb;
    }

    @Deprecated
    public LayoutInflater g(Bundle bundle) {
        i iVar = this.Ci;
        if (iVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterOnGetLayoutInflater = iVar.onGetLayoutInflater();
        fa();
        android.support.v4.view.d.b(layoutInflaterOnGetLayoutInflater, this.Cj.fX());
        return layoutInflaterOnGetLayoutInflater;
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.Cu = true;
        i iVar = this.Ci;
        Activity activity = iVar == null ? null : iVar.getActivity();
        if (activity != null) {
            this.Cu = false;
            onInflate(activity, attributeSet, bundle);
        }
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.Cu = true;
    }

    public void onAttach(Context context) {
        this.Cu = true;
        i iVar = this.Ci;
        Activity activity = iVar == null ? null : iVar.getActivity();
        if (activity != null) {
            this.Cu = false;
            onAttach(activity);
        }
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.Cu = true;
    }

    public void onCreate(Bundle bundle) {
        this.Cu = true;
        h(bundle);
        k kVar = this.Cj;
        if (kVar == null || kVar.bd(1)) {
            return;
        }
        this.Cj.dispatchCreate();
    }

    void h(Bundle bundle) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        if (this.Cj == null) {
            fl();
        }
        this.Cj.a(parcelable, this.Ck);
        this.Ck = null;
        this.Cj.dispatchCreate();
    }

    public View getView() {
        return this.mV;
    }

    public void onActivityCreated(Bundle bundle) {
        this.Cu = true;
    }

    public void onViewStateRestored(Bundle bundle) {
        this.Cu = true;
    }

    public void onStart() {
        this.Cu = true;
    }

    public void onResume() {
        this.Cu = true;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.Cu = true;
    }

    public void onPause() {
        this.Cu = true;
    }

    public void onStop() {
        this.Cu = true;
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.Cu = true;
    }

    public void onDestroyView() {
        this.Cu = true;
    }

    public void onDestroy() {
        this.Cu = true;
        if (this.mViewModelStore == null || this.Ci.Ch.Du) {
            return;
        }
        this.mViewModelStore.clear();
    }

    void fd() {
        this.Bq = -1;
        this.BV = null;
        this.Ca = false;
        this.Cb = false;
        this.Cc = false;
        this.Cd = false;
        this.Ce = false;
        this.Cg = 0;
        this.Ch = null;
        this.Cj = null;
        this.Ci = null;
        this.Cm = 0;
        this.Cn = 0;
        this.Co = null;
        this.Cp = false;
        this.Cq = false;
        this.mRetaining = false;
    }

    public void onDetach() {
        this.Cu = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        eY().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public Object fe() {
        a aVar = this.Cy;
        if (aVar == null) {
            return null;
        }
        return aVar.CK;
    }

    public Object ff() {
        a aVar = this.Cy;
        if (aVar == null) {
            return null;
        }
        return aVar.CL == BR ? fe() : this.Cy.CL;
    }

    public Object fg() {
        a aVar = this.Cy;
        if (aVar == null) {
            return null;
        }
        return aVar.CM;
    }

    public Object fh() {
        a aVar = this.Cy;
        if (aVar == null) {
            return null;
        }
        return aVar.CN == BR ? fg() : this.Cy.CN;
    }

    public Object fi() {
        a aVar = this.Cy;
        if (aVar == null) {
            return null;
        }
        return aVar.CO;
    }

    public Object fj() {
        a aVar = this.Cy;
        if (aVar == null) {
            return null;
        }
        if (aVar.CP == BR) {
            return fi();
        }
        return this.Cy.CP;
    }

    public boolean getAllowEnterTransitionOverlap() {
        a aVar = this.Cy;
        if (aVar == null || aVar.CR == null) {
            return true;
        }
        return this.Cy.CR.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        a aVar = this.Cy;
        if (aVar == null || aVar.CQ == null) {
            return true;
        }
        return this.Cy.CQ.booleanValue();
    }

    public void startPostponedEnterTransition() {
        k kVar = this.Ch;
        if (kVar == null || kVar.Ci == null) {
            fv().CU = false;
        } else if (Looper.myLooper() != this.Ch.Ci.getHandler().getLooper()) {
            this.Ch.Ci.getHandler().postAtFrontOfQueue(new Runnable() { // from class: android.support.v4.app.Fragment.1
                @Override // java.lang.Runnable
                public void run() {
                    Fragment.this.fk();
                }
            });
        } else {
            fk();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fk() {
        c cVar;
        a aVar = this.Cy;
        if (aVar == null) {
            cVar = null;
        } else {
            aVar.CU = false;
            cVar = aVar.CV;
            this.Cy.CV = null;
        }
        if (cVar != null) {
            cVar.fF();
        }
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.Cm));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.Cn));
        printWriter.print(" mTag=");
        printWriter.println(this.Co);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mE);
        printWriter.print(" mIndex=");
        printWriter.print(this.Bq);
        printWriter.print(" mWho=");
        printWriter.print(this.BV);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.Cg);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.Ca);
        printWriter.print(" mRemoving=");
        printWriter.print(this.Cb);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.Cc);
        printWriter.print(" mInLayout=");
        printWriter.println(this.Cd);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.Cp);
        printWriter.print(" mDetached=");
        printWriter.print(this.Cq);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.Ct);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.Cs);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.Cr);
        printWriter.print(" mRetaining=");
        printWriter.print(this.mRetaining);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.Ch != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.Ch);
        }
        if (this.Ci != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.Ci);
        }
        if (this.Cl != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.Cl);
        }
        if (this.BW != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.BW);
        }
        if (this.BS != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.BS);
        }
        if (this.BT != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.BT);
        }
        if (this.BX != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(this.BX);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.BZ);
        }
        if (fw() != 0) {
            printWriter.print(str);
            printWriter.print("mNextAnim=");
            printWriter.println(fw());
        }
        if (this.Cv != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.Cv);
        }
        if (this.mV != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mV);
        }
        if (this.Cw != null) {
            printWriter.print(str);
            printWriter.print("mInnerView=");
            printWriter.println(this.mV);
        }
        if (fB() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(fB());
            printWriter.print(str);
            printWriter.print("mStateAfterAnimating=");
            printWriter.println(fD());
        }
        if (this.Cx != null) {
            printWriter.print(str);
            printWriter.println("Loader Manager:");
            this.Cx.dump(str + "  ", fileDescriptor, printWriter, strArr);
        }
        if (this.Cj != null) {
            printWriter.print(str);
            printWriter.println("Child " + this.Cj + Constants.COLON_SEPARATOR);
            this.Cj.dump(str + "  ", fileDescriptor, printWriter, strArr);
        }
    }

    Fragment Y(String str) {
        if (str.equals(this.BV)) {
            return this;
        }
        k kVar = this.Cj;
        if (kVar != null) {
            return kVar.Y(str);
        }
        return null;
    }

    void fl() {
        if (this.Ci == null) {
            throw new IllegalStateException("Fragment has not been attached yet.");
        }
        this.Cj = new k();
        this.Cj.a(this.Ci, new g() { // from class: android.support.v4.app.Fragment.2
            @Override // android.support.v4.app.g
            public View onFindViewById(int i) {
                if (Fragment.this.mV == null) {
                    throw new IllegalStateException("Fragment does not have a view");
                }
                return Fragment.this.mV.findViewById(i);
            }

            @Override // android.support.v4.app.g
            public boolean onHasView() {
                return Fragment.this.mV != null;
            }

            @Override // android.support.v4.app.g
            public Fragment b(Context context, String str, Bundle bundle) {
                return Fragment.this.Ci.b(context, str, bundle);
            }
        }, this);
    }

    void i(Bundle bundle) {
        k kVar = this.Cj;
        if (kVar != null) {
            kVar.noteStateNotSaved();
        }
        this.mE = 1;
        this.Cu = false;
        onCreate(bundle);
        this.CC = true;
        if (!this.Cu) {
            throw new ad("Fragment " + this + " did not call through to super.onCreate()");
        }
        this.mLifecycleRegistry.a(android.arch.lifecycle.c.a.ON_CREATE);
    }

    View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k kVar = this.Cj;
        if (kVar != null) {
            kVar.noteStateNotSaved();
        }
        this.Cf = true;
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    void j(Bundle bundle) {
        k kVar = this.Cj;
        if (kVar != null) {
            kVar.noteStateNotSaved();
        }
        this.mE = 2;
        this.Cu = false;
        onActivityCreated(bundle);
        if (!this.Cu) {
            throw new ad("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
        k kVar2 = this.Cj;
        if (kVar2 != null) {
            kVar2.dispatchActivityCreated();
        }
    }

    void fm() {
        k kVar = this.Cj;
        if (kVar != null) {
            kVar.noteStateNotSaved();
            this.Cj.execPendingActions();
        }
        this.mE = 4;
        this.Cu = false;
        onStart();
        if (!this.Cu) {
            throw new ad("Fragment " + this + " did not call through to super.onStart()");
        }
        k kVar2 = this.Cj;
        if (kVar2 != null) {
            kVar2.dispatchStart();
        }
        this.mLifecycleRegistry.a(android.arch.lifecycle.c.a.ON_START);
    }

    void fn() {
        k kVar = this.Cj;
        if (kVar != null) {
            kVar.noteStateNotSaved();
            this.Cj.execPendingActions();
        }
        this.mE = 5;
        this.Cu = false;
        onResume();
        if (!this.Cu) {
            throw new ad("Fragment " + this + " did not call through to super.onResume()");
        }
        k kVar2 = this.Cj;
        if (kVar2 != null) {
            kVar2.dispatchResume();
            this.Cj.execPendingActions();
        }
        this.mLifecycleRegistry.a(android.arch.lifecycle.c.a.ON_RESUME);
    }

    void noteStateNotSaved() {
        k kVar = this.Cj;
        if (kVar != null) {
            kVar.noteStateNotSaved();
        }
    }

    void J(boolean z) {
        onMultiWindowModeChanged(z);
        k kVar = this.Cj;
        if (kVar != null) {
            kVar.dispatchMultiWindowModeChanged(z);
        }
    }

    void K(boolean z) {
        onPictureInPictureModeChanged(z);
        k kVar = this.Cj;
        if (kVar != null) {
            kVar.dispatchPictureInPictureModeChanged(z);
        }
    }

    void a(Configuration configuration) {
        onConfigurationChanged(configuration);
        k kVar = this.Cj;
        if (kVar != null) {
            kVar.dispatchConfigurationChanged(configuration);
        }
    }

    void fo() {
        onLowMemory();
        k kVar = this.Cj;
        if (kVar != null) {
            kVar.dispatchLowMemory();
        }
    }

    boolean a(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (this.Cp) {
            return false;
        }
        if (this.Cs && this.Ct) {
            onCreateOptionsMenu(menu, menuInflater);
            z = true;
        }
        k kVar = this.Cj;
        return kVar != null ? z | kVar.dispatchCreateOptionsMenu(menu, menuInflater) : z;
    }

    boolean a(Menu menu) {
        boolean z = false;
        if (this.Cp) {
            return false;
        }
        if (this.Cs && this.Ct) {
            onPrepareOptionsMenu(menu);
            z = true;
        }
        k kVar = this.Cj;
        return kVar != null ? z | kVar.dispatchPrepareOptionsMenu(menu) : z;
    }

    boolean c(MenuItem menuItem) {
        if (this.Cp) {
            return false;
        }
        if (this.Cs && this.Ct && onOptionsItemSelected(menuItem)) {
            return true;
        }
        k kVar = this.Cj;
        return kVar != null && kVar.dispatchOptionsItemSelected(menuItem);
    }

    boolean d(MenuItem menuItem) {
        if (this.Cp) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        k kVar = this.Cj;
        return kVar != null && kVar.dispatchContextItemSelected(menuItem);
    }

    void b(Menu menu) {
        if (this.Cp) {
            return;
        }
        if (this.Cs && this.Ct) {
            onOptionsMenuClosed(menu);
        }
        k kVar = this.Cj;
        if (kVar != null) {
            kVar.dispatchOptionsMenuClosed(menu);
        }
    }

    void k(Bundle bundle) {
        Parcelable parcelableSaveAllState;
        onSaveInstanceState(bundle);
        k kVar = this.Cj;
        if (kVar == null || (parcelableSaveAllState = kVar.saveAllState()) == null) {
            return;
        }
        bundle.putParcelable("android:support:fragments", parcelableSaveAllState);
    }

    void fp() {
        this.mLifecycleRegistry.a(android.arch.lifecycle.c.a.ON_PAUSE);
        k kVar = this.Cj;
        if (kVar != null) {
            kVar.dispatchPause();
        }
        this.mE = 4;
        this.Cu = false;
        onPause();
        if (this.Cu) {
            return;
        }
        throw new ad("Fragment " + this + " did not call through to super.onPause()");
    }

    void fq() {
        this.mLifecycleRegistry.a(android.arch.lifecycle.c.a.ON_STOP);
        k kVar = this.Cj;
        if (kVar != null) {
            kVar.dispatchStop();
        }
        this.mE = 3;
        this.Cu = false;
        onStop();
        if (this.Cu) {
            return;
        }
        throw new ad("Fragment " + this + " did not call through to super.onStop()");
    }

    void fr() {
        k kVar = this.Cj;
        if (kVar != null) {
            kVar.fI();
        }
        this.mE = 2;
    }

    void fs() {
        k kVar = this.Cj;
        if (kVar != null) {
            kVar.dispatchDestroyView();
        }
        this.mE = 1;
        this.Cu = false;
        onDestroyView();
        if (!this.Cu) {
            throw new ad("Fragment " + this + " did not call through to super.onDestroyView()");
        }
        LoaderManagerImpl loaderManagerImpl = this.Cx;
        if (loaderManagerImpl != null) {
            loaderManagerImpl.gi();
        }
        this.Cf = false;
    }

    void ft() {
        this.mLifecycleRegistry.a(android.arch.lifecycle.c.a.ON_DESTROY);
        k kVar = this.Cj;
        if (kVar != null) {
            kVar.dispatchDestroy();
        }
        this.mE = 0;
        this.Cu = false;
        this.CC = false;
        onDestroy();
        if (!this.Cu) {
            throw new ad("Fragment " + this + " did not call through to super.onDestroy()");
        }
        this.Cj = null;
    }

    void fu() {
        this.Cu = false;
        onDetach();
        this.lb = null;
        if (!this.Cu) {
            throw new ad("Fragment " + this + " did not call through to super.onDetach()");
        }
        k kVar = this.Cj;
        if (kVar != null) {
            if (!this.mRetaining) {
                throw new IllegalStateException("Child FragmentManager of " + this + " was not  destroyed and this fragment is not retaining instance");
            }
            kVar.dispatchDestroy();
            this.Cj = null;
        }
    }

    void b(c cVar) {
        fv();
        if (cVar == this.Cy.CV) {
            return;
        }
        if (cVar != null && this.Cy.CV != null) {
            throw new IllegalStateException("Trying to set a replacement startPostponedEnterTransition on " + this);
        }
        if (this.Cy.CU) {
            this.Cy.CV = cVar;
        }
        if (cVar != null) {
            cVar.startListening();
        }
    }

    private a fv() {
        if (this.Cy == null) {
            this.Cy = new a();
        }
        return this.Cy;
    }

    int fw() {
        a aVar = this.Cy;
        if (aVar == null) {
            return 0;
        }
        return aVar.CH;
    }

    void aY(int i) {
        if (this.Cy == null && i == 0) {
            return;
        }
        fv().CH = i;
    }

    int fx() {
        a aVar = this.Cy;
        if (aVar == null) {
            return 0;
        }
        return aVar.CI;
    }

    void x(int i, int i2) {
        if (this.Cy == null && i == 0 && i2 == 0) {
            return;
        }
        fv();
        a aVar = this.Cy;
        aVar.CI = i;
        aVar.CJ = i2;
    }

    int fy() {
        a aVar = this.Cy;
        if (aVar == null) {
            return 0;
        }
        return aVar.CJ;
    }

    ac fz() {
        a aVar = this.Cy;
        if (aVar == null) {
            return null;
        }
        return aVar.CS;
    }

    ac fA() {
        a aVar = this.Cy;
        if (aVar == null) {
            return null;
        }
        return aVar.CT;
    }

    View fB() {
        a aVar = this.Cy;
        if (aVar == null) {
            return null;
        }
        return aVar.CE;
    }

    void ad(View view) {
        fv().CE = view;
    }

    void e(Animator animator) {
        fv().CF = animator;
    }

    Animator fC() {
        a aVar = this.Cy;
        if (aVar == null) {
            return null;
        }
        return aVar.CF;
    }

    int fD() {
        a aVar = this.Cy;
        if (aVar == null) {
            return 0;
        }
        return aVar.CG;
    }

    void aZ(int i) {
        fv().CG = i;
    }

    boolean eV() {
        a aVar = this.Cy;
        if (aVar == null) {
            return false;
        }
        return aVar.CU;
    }

    boolean fE() {
        a aVar = this.Cy;
        if (aVar == null) {
            return false;
        }
        return aVar.CW;
    }

    void L(boolean z) {
        fv().CW = z;
    }

    static class a {
        View CE;
        Animator CF;
        int CG;
        int CH;
        int CI;
        int CJ;
        private Boolean CQ;
        private Boolean CR;
        boolean CU;
        c CV;
        boolean CW;
        private Object CK = null;
        private Object CL = Fragment.BR;
        private Object CM = null;
        private Object CN = Fragment.BR;
        private Object CO = null;
        private Object CP = Fragment.BR;
        ac CS = null;
        ac CT = null;

        a() {
        }
    }
}
