package android.support.design.internal;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v7.view.menu.j;
import android.support.v7.view.menu.l;
import android.support.v7.view.menu.r;
import android.support.v7.view.menu.x;

/* JADX INFO: loaded from: classes.dex */
public class BottomNavigationPresenter implements r {
    private j kB;
    private BottomNavigationMenuView kD;
    private boolean kE = false;
    private int kF;

    @Override // android.support.v7.view.menu.r
    public void a(j jVar, boolean z) {
    }

    @Override // android.support.v7.view.menu.r
    public void a(r.a aVar) {
    }

    @Override // android.support.v7.view.menu.r
    public boolean a(j jVar, l lVar) {
        return false;
    }

    @Override // android.support.v7.view.menu.r
    public boolean a(x xVar) {
        return false;
    }

    @Override // android.support.v7.view.menu.r
    public boolean b(j jVar, l lVar) {
        return false;
    }

    @Override // android.support.v7.view.menu.r
    public boolean bY() {
        return false;
    }

    public void c(BottomNavigationMenuView bottomNavigationMenuView) {
        this.kD = bottomNavigationMenuView;
    }

    @Override // android.support.v7.view.menu.r
    public void a(Context context, j jVar) {
        this.kD.a(this.kB);
        this.kB = jVar;
    }

    @Override // android.support.v7.view.menu.r
    public void o(boolean z) {
        if (this.kE) {
            return;
        }
        if (z) {
            this.kD.bW();
        } else {
            this.kD.bX();
        }
    }

    public void setId(int i) {
        this.kF = i;
    }

    @Override // android.support.v7.view.menu.r
    public int getId() {
        return this.kF;
    }

    @Override // android.support.v7.view.menu.r
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.kG = this.kD.getSelectedItemId();
        return savedState;
    }

    @Override // android.support.v7.view.menu.r
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.kD.U(((SavedState) parcelable).kG);
        }
    }

    public void p(boolean z) {
        this.kE = z;
    }

    static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: android.support.design.internal.BottomNavigationPresenter.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        int kG;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.kG = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.kG);
        }
    }
}
