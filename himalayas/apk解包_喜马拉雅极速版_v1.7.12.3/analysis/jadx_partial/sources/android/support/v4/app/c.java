package android.support.v4.app;

import android.util.Log;
import com.tencent.smtt.sdk.TbsListener;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class c extends o implements j.a, k.g {
    final k Bf;
    int Bh;
    int Bi;
    int Bj;
    int Bk;
    int Bl;
    int Bm;
    boolean Bn;
    boolean Bp;
    int Br;
    CharSequence Bs;
    int Bt;
    CharSequence Bu;
    ArrayList<String> Bv;
    ArrayList<String> Bw;
    ArrayList<Runnable> By;
    String mName;
    ArrayList<a> Bg = new ArrayList<>();
    boolean Bo = true;
    int Bq = -1;
    boolean Bx = false;

    static final class a {
        Fragment BA;
        int BB;
        int BC;
        int BD;
        int BE;
        int Bz;

        a() {
        }

        a(int i, Fragment fragment) {
            this.Bz = i;
            this.BA = fragment;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.Bq >= 0) {
            sb.append(" #");
            sb.append(this.Bq);
        }
        if (this.mName != null) {
            sb.append(" ");
            sb.append(this.mName);
        }
        sb.append("}");
        return sb.toString();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        a(str, printWriter, true);
    }

    public void a(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.mName);
            printWriter.print(" mIndex=");
            printWriter.print(this.Bq);
            printWriter.print(" mCommitted=");
            printWriter.println(this.Bp);
            if (this.Bl != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.Bl));
                printWriter.print(" mTransitionStyle=#");
                printWriter.println(Integer.toHexString(this.Bm));
            }
            if (this.Bh != 0 || this.Bi != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.Bh));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.Bi));
            }
            if (this.Bj != 0 || this.Bk != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.Bj));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.Bk));
            }
            if (this.Br != 0 || this.Bs != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.Br));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.Bs);
            }
            if (this.Bt != 0 || this.Bu != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.Bt));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.Bu);
            }
        }
        if (this.Bg.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        String str3 = str + "    ";
        int size = this.Bg.size();
        for (int i = 0; i < size; i++) {
            a aVar = this.Bg.get(i);
            switch (aVar.Bz) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                default:
                    str2 = "cmd=" + aVar.Bz;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.BA);
            if (z) {
                if (aVar.BB != 0 || aVar.BC != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.BB));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.BC));
                }
                if (aVar.BD != 0 || aVar.BE != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.BD));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.BE));
                }
            }
        }
    }

    public c(k kVar) {
        this.Bf = kVar;
    }

    @Override // android.support.v4.app.j.a
    public int getId() {
        return this.Bq;
    }

    void a(a aVar) {
        this.Bg.add(aVar);
        aVar.BB = this.Bh;
        aVar.BC = this.Bi;
        aVar.BD = this.Bj;
        aVar.BE = this.Bk;
    }

    @Override // android.support.v4.app.o
    public o a(Fragment fragment, String str) {
        a(0, fragment, str, 1);
        return this;
    }

    @Override // android.support.v4.app.o
    public o a(int i, Fragment fragment) {
        a(i, fragment, null, 1);
        return this;
    }

    @Override // android.support.v4.app.o
    public o a(int i, Fragment fragment, String str) {
        a(i, fragment, str, 1);
        return this;
    }

    private void a(int i, Fragment fragment, String str, int i2) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        fragment.Ch = this.Bf;
        if (str != null) {
            if (fragment.Co != null && !str.equals(fragment.Co)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.Co + " now " + str);
            }
            fragment.Co = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            if (fragment.Cm != 0 && fragment.Cm != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.Cm + " now " + i);
            }
            fragment.Cm = i;
            fragment.Cn = i;
        }
        a(new a(i2, fragment));
    }

    @Override // android.support.v4.app.o
    public o b(int i, Fragment fragment) {
        return b(i, fragment, null);
    }

    @Override // android.support.v4.app.o
    public o b(int i, Fragment fragment, String str) {
        if (i == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        a(i, fragment, str, 2);
        return this;
    }

    @Override // android.support.v4.app.o
    public o a(Fragment fragment) {
        a(new a(3, fragment));
        return this;
    }

    @Override // android.support.v4.app.o
    public o b(Fragment fragment) {
        a(new a(4, fragment));
        return this;
    }

    @Override // android.support.v4.app.o
    public o c(Fragment fragment) {
        a(new a(5, fragment));
        return this;
    }

    @Override // android.support.v4.app.o
    public o d(Fragment fragment) {
        a(new a(6, fragment));
        return this;
    }

    @Override // android.support.v4.app.o
    public o e(Fragment fragment) {
        a(new a(7, fragment));
        return this;
    }

    @Override // android.support.v4.app.o
    public o g(int i, int i2, int i3, int i4) {
        this.Bh = i;
        this.Bi = i2;
        this.Bj = i3;
        this.Bk = i4;
        return this;
    }

    @Override // android.support.v4.app.o
    public o X(String str) {
        if (!this.Bo) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.Bn = true;
        this.mName = str;
        return this;
    }

    public o eS() {
        if (this.Bn) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.Bo = false;
        return this;
    }

    void aV(int i) {
        if (this.Bn) {
            if (k.DEBUG) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.Bg.size();
            for (int i2 = 0; i2 < size; i2++) {
                a aVar = this.Bg.get(i2);
                if (aVar.BA != null) {
                    aVar.BA.Cg += i;
                    if (k.DEBUG) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.BA + " to " + aVar.BA.Cg);
                    }
                }
            }
        }
    }

    public void eT() {
        ArrayList<Runnable> arrayList = this.By;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.By.get(i).run();
            }
            this.By = null;
        }
    }

    @Override // android.support.v4.app.o
    public int commit() {
        return G(false);
    }

    @Override // android.support.v4.app.o
    public int commitAllowingStateLoss() {
        return G(true);
    }

    @Override // android.support.v4.app.o
    public void commitNowAllowingStateLoss() {
        eS();
        this.Bf.b((k.g) this, true);
    }

    int G(boolean z) {
        if (this.Bp) {
            throw new IllegalStateException("commit already called");
        }
        if (k.DEBUG) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new android.support.v4.f.e("FragmentManager"));
            dump("  ", null, printWriter, null);
            printWriter.close();
        }
        this.Bp = true;
        if (this.Bn) {
            this.Bq = this.Bf.a(this);
        } else {
            this.Bq = -1;
        }
        this.Bf.a(this, z);
        return this.Bq;
    }

    @Override // android.support.v4.app.k.g
    public boolean a(ArrayList<c> arrayList, ArrayList<Boolean> arrayList2) {
        if (k.DEBUG) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(false);
        if (!this.Bn) {
            return true;
        }
        this.Bf.b(this);
        return true;
    }

    boolean aW(int i) {
        int size = this.Bg.size();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = this.Bg.get(i2);
            int i3 = aVar.BA != null ? aVar.BA.Cn : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    boolean a(ArrayList<c> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.Bg.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            a aVar = this.Bg.get(i4);
            int i5 = aVar.BA != null ? aVar.BA.Cn : 0;
            if (i5 != 0 && i5 != i3) {
                for (int i6 = i; i6 < i2; i6++) {
                    c cVar = arrayList.get(i6);
                    int size2 = cVar.Bg.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        a aVar2 = cVar.Bg.get(i7);
                        if ((aVar2.BA != null ? aVar2.BA.Cn : 0) == i5) {
                            return true;
                        }
                    }
                }
                i3 = i5;
            }
        }
        return false;
    }

    void eU() {
        int size = this.Bg.size();
        for (int i = 0; i < size; i++) {
            a aVar = this.Bg.get(i);
            Fragment fragment = aVar.BA;
            if (fragment != null) {
                fragment.x(this.Bl, this.Bm);
            }
            int i2 = aVar.Bz;
            if (i2 == 1) {
                fragment.aY(aVar.BB);
                this.Bf.a(fragment, false);
            } else {
                switch (i2) {
                    case 3:
                        fragment.aY(aVar.BC);
                        this.Bf.q(fragment);
                        break;
                    case 4:
                        fragment.aY(aVar.BC);
                        this.Bf.r(fragment);
                        break;
                    case 5:
                        fragment.aY(aVar.BB);
                        this.Bf.s(fragment);
                        break;
                    case 6:
                        fragment.aY(aVar.BC);
                        this.Bf.t(fragment);
                        break;
                    case 7:
                        fragment.aY(aVar.BB);
                        this.Bf.u(fragment);
                        break;
                    case 8:
                        this.Bf.y(fragment);
                        break;
                    case 9:
                        this.Bf.y(null);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown cmd: " + aVar.Bz);
                }
            }
            if (!this.Bx && aVar.Bz != 1 && fragment != null) {
                this.Bf.n(fragment);
            }
        }
        if (this.Bx) {
            return;
        }
        k kVar = this.Bf;
        kVar.l(kVar.Do, true);
    }

    void H(boolean z) {
        for (int size = this.Bg.size() - 1; size >= 0; size--) {
            a aVar = this.Bg.get(size);
            Fragment fragment = aVar.BA;
            if (fragment != null) {
                fragment.x(k.bg(this.Bl), this.Bm);
            }
            int i = aVar.Bz;
            if (i == 1) {
                fragment.aY(aVar.BE);
                this.Bf.q(fragment);
            } else {
                switch (i) {
                    case 3:
                        fragment.aY(aVar.BD);
                        this.Bf.a(fragment, false);
                        break;
                    case 4:
                        fragment.aY(aVar.BD);
                        this.Bf.s(fragment);
                        break;
                    case 5:
                        fragment.aY(aVar.BE);
                        this.Bf.r(fragment);
                        break;
                    case 6:
                        fragment.aY(aVar.BD);
                        this.Bf.u(fragment);
                        break;
                    case 7:
                        fragment.aY(aVar.BE);
                        this.Bf.t(fragment);
                        break;
                    case 8:
                        this.Bf.y(null);
                        break;
                    case 9:
                        this.Bf.y(fragment);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown cmd: " + aVar.Bz);
                }
            }
            if (!this.Bx && aVar.Bz != 3 && fragment != null) {
                this.Bf.n(fragment);
            }
        }
        if (this.Bx || !z) {
            return;
        }
        k kVar = this.Bf;
        kVar.l(kVar.Do, true);
    }

    Fragment a(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i = 0;
        while (i < this.Bg.size()) {
            a aVar = this.Bg.get(i);
            switch (aVar.Bz) {
                case 1:
                case 7:
                    arrayList.add(aVar.BA);
                    break;
                case 2:
                    Fragment fragment3 = aVar.BA;
                    int i2 = fragment3.Cn;
                    Fragment fragment4 = fragment2;
                    int i3 = i;
                    boolean z = false;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Fragment fragment5 = arrayList.get(size);
                        if (fragment5.Cn == i2) {
                            if (fragment5 == fragment3) {
                                z = true;
                            } else {
                                if (fragment5 == fragment4) {
                                    this.Bg.add(i3, new a(9, fragment5));
                                    i3++;
                                    fragment4 = null;
                                }
                                a aVar2 = new a(3, fragment5);
                                aVar2.BB = aVar.BB;
                                aVar2.BD = aVar.BD;
                                aVar2.BC = aVar.BC;
                                aVar2.BE = aVar.BE;
                                this.Bg.add(i3, aVar2);
                                arrayList.remove(fragment5);
                                i3++;
                            }
                        }
                    }
                    if (z) {
                        this.Bg.remove(i3);
                        i = i3 - 1;
                    } else {
                        aVar.Bz = 1;
                        arrayList.add(fragment3);
                        i = i3;
                    }
                    fragment2 = fragment4;
                    break;
                case 3:
                case 6:
                    arrayList.remove(aVar.BA);
                    if (aVar.BA == fragment2) {
                        this.Bg.add(i, new a(9, aVar.BA));
                        i++;
                        fragment2 = null;
                    }
                    break;
                case 8:
                    this.Bg.add(i, new a(9, fragment2));
                    i++;
                    fragment2 = aVar.BA;
                    break;
            }
            i++;
        }
        return fragment2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    Fragment b(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int i = 0; i < this.Bg.size(); i++) {
            a aVar = this.Bg.get(i);
            int i2 = aVar.Bz;
            if (i2 == 1) {
                arrayList.remove(aVar.BA);
            } else if (i2 != 3) {
                switch (i2) {
                    case 6:
                        arrayList.add(aVar.BA);
                        break;
                    case 7:
                        arrayList.remove(aVar.BA);
                        break;
                    case 8:
                        fragment = null;
                        break;
                    case 9:
                        fragment = aVar.BA;
                        break;
                }
            } else {
                arrayList.add(aVar.BA);
            }
        }
        return fragment;
    }

    boolean eV() {
        for (int i = 0; i < this.Bg.size(); i++) {
            if (b(this.Bg.get(i))) {
                return true;
            }
        }
        return false;
    }

    void a(Fragment.c cVar) {
        for (int i = 0; i < this.Bg.size(); i++) {
            a aVar = this.Bg.get(i);
            if (b(aVar)) {
                aVar.BA.b(cVar);
            }
        }
    }

    private static boolean b(a aVar) {
        Fragment fragment = aVar.BA;
        return (fragment == null || !fragment.Ca || fragment.mV == null || fragment.Cq || fragment.Cp || !fragment.eV()) ? false : true;
    }

    public String getName() {
        return this.mName;
    }
}
