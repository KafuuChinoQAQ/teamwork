package android.support.v4.app;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TabHost;
import android.widget.TabWidget;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {
    private int Cn;
    private j Ef;
    private FrameLayout Em;
    private TabHost.OnTabChangeListener En;
    private a Eo;
    private boolean Ep;
    private Context mContext;
    private final ArrayList<a> rw;

    static final class a {
        Fragment BA;
        final Class<?> Er;
        final Bundle Es;
        final String tag;
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: android.support.v4.app.FragmentTabHost.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: bk, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        String Eq;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.Eq = parcel.readString();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.Eq);
        }

        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.Eq + "}";
        }
    }

    public FragmentTabHost(Context context) {
        super(context, null);
        this.rw = new ArrayList<>();
        c(context, null);
    }

    public FragmentTabHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.rw = new ArrayList<>();
        c(context, attributeSet);
    }

    private void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.inflatedId}, 0, 0);
        this.Cn = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    private void J(Context context) {
        if (findViewById(R.id.tabs) == null) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
            TabWidget tabWidget = new TabWidget(context);
            tabWidget.setId(R.id.tabs);
            tabWidget.setOrientation(0);
            linearLayout.addView(tabWidget, new LinearLayout.LayoutParams(-1, -2, 0.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setId(R.id.tabcontent);
            linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(0, 0, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.Em = frameLayout2;
            this.Em.setId(this.Cn);
            linearLayout.addView(frameLayout2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }

    public void setup(Context context, j jVar) {
        J(context);
        super.setup();
        this.mContext = context;
        this.Ef = jVar;
        gf();
    }

    public void setup(Context context, j jVar, int i) {
        J(context);
        super.setup();
        this.mContext = context;
        this.Ef = jVar;
        this.Cn = i;
        gf();
        this.Em.setId(i);
        if (getId() == -1) {
            setId(R.id.tabhost);
        }
    }

    private void gf() {
        if (this.Em == null) {
            this.Em = (FrameLayout) findViewById(this.Cn);
            if (this.Em != null) {
                return;
            }
            throw new IllegalStateException("No tab content FrameLayout found for id " + this.Cn);
        }
    }

    @Override // android.widget.TabHost
    public void setOnTabChangedListener(TabHost.OnTabChangeListener onTabChangeListener) {
        this.En = onTabChangeListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        int size = this.rw.size();
        o oVarFK = null;
        for (int i = 0; i < size; i++) {
            a aVar = this.rw.get(i);
            aVar.BA = this.Ef.Z(aVar.tag);
            if (aVar.BA != null && !aVar.BA.isDetached()) {
                if (aVar.tag.equals(currentTabTag)) {
                    this.Eo = aVar;
                } else {
                    if (oVarFK == null) {
                        oVarFK = this.Ef.fK();
                    }
                    oVarFK.d(aVar.BA);
                }
            }
        }
        this.Ep = true;
        o oVarA = a(currentTabTag, oVarFK);
        if (oVarA != null) {
            oVarA.commit();
            this.Ef.executePendingTransactions();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Ep = false;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.Eq = getCurrentTabTag();
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCurrentTabByTag(savedState.Eq);
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    public void onTabChanged(String str) {
        o oVarA;
        if (this.Ep && (oVarA = a(str, null)) != null) {
            oVarA.commit();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.En;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    private o a(String str, o oVar) {
        a aVarAa = aa(str);
        if (this.Eo != aVarAa) {
            if (oVar == null) {
                oVar = this.Ef.fK();
            }
            a aVar = this.Eo;
            if (aVar != null && aVar.BA != null) {
                oVar.d(this.Eo.BA);
            }
            if (aVarAa != null) {
                if (aVarAa.BA == null) {
                    aVarAa.BA = Fragment.b(this.mContext, aVarAa.Er.getName(), aVarAa.Es);
                    oVar.a(this.Cn, aVarAa.BA, aVarAa.tag);
                } else {
                    oVar.e(aVarAa.BA);
                }
            }
            this.Eo = aVarAa;
        }
        return oVar;
    }

    private a aa(String str) {
        int size = this.rw.size();
        for (int i = 0; i < size; i++) {
            a aVar = this.rw.get(i);
            if (aVar.tag.equals(str)) {
                return aVar;
            }
        }
        return null;
    }
}
