package android.support.v4.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new Parcelable.Creator<BackStackState>() { // from class: android.support.v4.app.BackStackState.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public BackStackState createFromParcel(Parcel parcel) {
            return new BackStackState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aX, reason: merged with bridge method [inline-methods] */
        public BackStackState[] newArray(int i) {
            return new BackStackState[i];
        }
    };
    final int[] BF;
    final int Bl;
    final int Bm;
    final int Bq;
    final int Br;
    final CharSequence Bs;
    final int Bt;
    final CharSequence Bu;
    final ArrayList<String> Bv;
    final ArrayList<String> Bw;
    final boolean Bx;
    final String mName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public BackStackState(c cVar) {
        int size = cVar.Bg.size();
        this.BF = new int[size * 6];
        if (!cVar.Bn) {
            throw new IllegalStateException("Not on back stack");
        }
        int i = 0;
        int i2 = 0;
        while (i < size) {
            c.a aVar = cVar.Bg.get(i);
            int i3 = i2 + 1;
            this.BF[i2] = aVar.Bz;
            int i4 = i3 + 1;
            this.BF[i3] = aVar.BA != null ? aVar.BA.Bq : -1;
            int i5 = i4 + 1;
            this.BF[i4] = aVar.BB;
            int i6 = i5 + 1;
            this.BF[i5] = aVar.BC;
            int i7 = i6 + 1;
            this.BF[i6] = aVar.BD;
            this.BF[i7] = aVar.BE;
            i++;
            i2 = i7 + 1;
        }
        this.Bl = cVar.Bl;
        this.Bm = cVar.Bm;
        this.mName = cVar.mName;
        this.Bq = cVar.Bq;
        this.Br = cVar.Br;
        this.Bs = cVar.Bs;
        this.Bt = cVar.Bt;
        this.Bu = cVar.Bu;
        this.Bv = cVar.Bv;
        this.Bw = cVar.Bw;
        this.Bx = cVar.Bx;
    }

    public BackStackState(Parcel parcel) {
        this.BF = parcel.createIntArray();
        this.Bl = parcel.readInt();
        this.Bm = parcel.readInt();
        this.mName = parcel.readString();
        this.Bq = parcel.readInt();
        this.Br = parcel.readInt();
        this.Bs = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.Bt = parcel.readInt();
        this.Bu = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.Bv = parcel.createStringArrayList();
        this.Bw = parcel.createStringArrayList();
        this.Bx = parcel.readInt() != 0;
    }

    public c a(k kVar) {
        c cVar = new c(kVar);
        int i = 0;
        int i2 = 0;
        while (i < this.BF.length) {
            c.a aVar = new c.a();
            int i3 = i + 1;
            aVar.Bz = this.BF[i];
            if (k.DEBUG) {
                Log.v("FragmentManager", "Instantiate " + cVar + " op #" + i2 + " base fragment #" + this.BF[i3]);
            }
            int i4 = i3 + 1;
            int i5 = this.BF[i3];
            if (i5 >= 0) {
                aVar.BA = kVar.Dh.get(i5);
            } else {
                aVar.BA = null;
            }
            int[] iArr = this.BF;
            int i6 = i4 + 1;
            aVar.BB = iArr[i4];
            int i7 = i6 + 1;
            aVar.BC = iArr[i6];
            int i8 = i7 + 1;
            aVar.BD = iArr[i7];
            aVar.BE = iArr[i8];
            cVar.Bh = aVar.BB;
            cVar.Bi = aVar.BC;
            cVar.Bj = aVar.BD;
            cVar.Bk = aVar.BE;
            cVar.a(aVar);
            i2++;
            i = i8 + 1;
        }
        cVar.Bl = this.Bl;
        cVar.Bm = this.Bm;
        cVar.mName = this.mName;
        cVar.Bq = this.Bq;
        cVar.Bn = true;
        cVar.Br = this.Br;
        cVar.Bs = this.Bs;
        cVar.Bt = this.Bt;
        cVar.Bu = this.Bu;
        cVar.Bv = this.Bv;
        cVar.Bw = this.Bw;
        cVar.Bx = this.Bx;
        cVar.aV(1);
        return cVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.BF);
        parcel.writeInt(this.Bl);
        parcel.writeInt(this.Bm);
        parcel.writeString(this.mName);
        parcel.writeInt(this.Bq);
        parcel.writeInt(this.Br);
        TextUtils.writeToParcel(this.Bs, parcel, 0);
        parcel.writeInt(this.Bt);
        TextUtils.writeToParcel(this.Bu, parcel, 0);
        parcel.writeStringList(this.Bv);
        parcel.writeStringList(this.Bw);
        parcel.writeInt(this.Bx ? 1 : 0);
    }
}
