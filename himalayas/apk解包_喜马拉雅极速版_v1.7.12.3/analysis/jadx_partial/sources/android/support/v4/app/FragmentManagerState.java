package android.support.v4.app;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new Parcelable.Creator<FragmentManagerState>() { // from class: android.support.v4.app.FragmentManagerState.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: bh, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState[] newArray(int i) {
            return new FragmentManagerState[i];
        }
    };
    int Df;
    FragmentState[] Eb;
    int[] Ec;
    BackStackState[] Ed;
    int Ee;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FragmentManagerState() {
        this.Ee = -1;
    }

    public FragmentManagerState(Parcel parcel) {
        this.Ee = -1;
        this.Eb = (FragmentState[]) parcel.createTypedArray(FragmentState.CREATOR);
        this.Ec = parcel.createIntArray();
        this.Ed = (BackStackState[]) parcel.createTypedArray(BackStackState.CREATOR);
        this.Ee = parcel.readInt();
        this.Df = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedArray(this.Eb, i);
        parcel.writeIntArray(this.Ec);
        parcel.writeTypedArray(this.Ed, i);
        parcel.writeInt(this.Ee);
        parcel.writeInt(this.Df);
    }
}
