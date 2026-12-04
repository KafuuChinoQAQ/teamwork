package android.support.v4.app;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new Parcelable.Creator<FragmentState>() { // from class: android.support.v4.app.FragmentState.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: bj, reason: merged with bridge method [inline-methods] */
        public FragmentState[] newArray(int i) {
            return new FragmentState[i];
        }
    };
    Bundle BS;
    final Bundle BW;
    final int Bq;
    final boolean Cc;
    final int Cm;
    final int Cn;
    final String Co;
    final boolean Cp;
    final boolean Cq;
    final boolean Cr;
    final String Ei;
    Fragment Ej;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    FragmentState(Fragment fragment) {
        this.Ei = fragment.getClass().getName();
        this.Bq = fragment.Bq;
        this.Cc = fragment.Cc;
        this.Cm = fragment.Cm;
        this.Cn = fragment.Cn;
        this.Co = fragment.Co;
        this.Cr = fragment.Cr;
        this.Cq = fragment.Cq;
        this.BW = fragment.BW;
        this.Cp = fragment.Cp;
    }

    FragmentState(Parcel parcel) {
        this.Ei = parcel.readString();
        this.Bq = parcel.readInt();
        this.Cc = parcel.readInt() != 0;
        this.Cm = parcel.readInt();
        this.Cn = parcel.readInt();
        this.Co = parcel.readString();
        this.Cr = parcel.readInt() != 0;
        this.Cq = parcel.readInt() != 0;
        this.BW = parcel.readBundle();
        this.Cp = parcel.readInt() != 0;
        this.BS = parcel.readBundle();
    }

    public Fragment a(i iVar, g gVar, Fragment fragment, l lVar, android.arch.lifecycle.o oVar) {
        if (this.Ej == null) {
            Context context = iVar.getContext();
            Bundle bundle = this.BW;
            if (bundle != null) {
                bundle.setClassLoader(context.getClassLoader());
            }
            if (gVar != null) {
                this.Ej = gVar.b(context, this.Ei, this.BW);
            } else {
                this.Ej = Fragment.b(context, this.Ei, this.BW);
            }
            Bundle bundle2 = this.BS;
            if (bundle2 != null) {
                bundle2.setClassLoader(context.getClassLoader());
                this.Ej.BS = this.BS;
            }
            this.Ej.c(this.Bq, fragment);
            Fragment fragment2 = this.Ej;
            fragment2.Cc = this.Cc;
            fragment2.Ce = true;
            fragment2.Cm = this.Cm;
            fragment2.Cn = this.Cn;
            fragment2.Co = this.Co;
            fragment2.Cr = this.Cr;
            fragment2.Cq = this.Cq;
            fragment2.Cp = this.Cp;
            fragment2.Ch = iVar.Ch;
            if (k.DEBUG) {
                Log.v("FragmentManager", "Instantiated fragment " + this.Ej);
            }
        }
        Fragment fragment3 = this.Ej;
        fragment3.Ck = lVar;
        fragment3.mViewModelStore = oVar;
        return fragment3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.Ei);
        parcel.writeInt(this.Bq);
        parcel.writeInt(this.Cc ? 1 : 0);
        parcel.writeInt(this.Cm);
        parcel.writeInt(this.Cn);
        parcel.writeString(this.Co);
        parcel.writeInt(this.Cr ? 1 : 0);
        parcel.writeInt(this.Cq ? 1 : 0);
        parcel.writeBundle(this.BW);
        parcel.writeInt(this.Cp ? 1 : 0);
        parcel.writeBundle(this.BS);
    }
}
