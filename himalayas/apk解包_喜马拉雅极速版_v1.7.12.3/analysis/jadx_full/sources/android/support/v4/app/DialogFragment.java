package android.support.v4.app;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class DialogFragment extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    Dialog BO;
    boolean BP;
    boolean mDismissed;
    boolean mShownByMe;
    int BK = 0;
    int BL = 0;
    boolean mY = true;
    boolean BM = true;
    int BN = -1;

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    public void setStyle(int i, int i2) {
        this.BK = i;
        int i3 = this.BK;
        if (i3 == 2 || i3 == 3) {
            this.BL = R.style.Theme.Panel;
        }
        if (i2 != 0) {
            this.BL = i2;
        }
    }

    public void a(j jVar, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        o oVarFK = jVar.fK();
        oVarFK.a(this, str);
        oVarFK.commit();
    }

    public void dismiss() {
        I(false);
    }

    public void dismissAllowingStateLoss() {
        I(true);
    }

    void I(boolean z) {
        if (this.mDismissed) {
            return;
        }
        this.mDismissed = true;
        this.mShownByMe = false;
        Dialog dialog = this.BO;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.BP = true;
        if (this.BN >= 0) {
            eZ().popBackStack(this.BN, 1);
            this.BN = -1;
            return;
        }
        o oVarFK = eZ().fK();
        oVarFK.a(this);
        if (z) {
            oVarFK.commitAllowingStateLoss();
        } else {
            oVarFK.commit();
        }
    }

    public Dialog getDialog() {
        return this.BO;
    }

    public int getTheme() {
        return this.BL;
    }

    public void setCancelable(boolean z) {
        this.mY = z;
        Dialog dialog = this.BO;
        if (dialog != null) {
            dialog.setCancelable(z);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (this.mShownByMe) {
            return;
        }
        this.mDismissed = false;
    }

    @Override // android.support.v4.app.Fragment
    public void onDetach() {
        super.onDetach();
        if (this.mShownByMe || this.mDismissed) {
            return;
        }
        this.mDismissed = true;
    }

    @Override // android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.BM = this.Cn == 0;
        if (bundle != null) {
            this.BK = bundle.getInt("android:style", 0);
            this.BL = bundle.getInt("android:theme", 0);
            this.mY = bundle.getBoolean("android:cancelable", true);
            this.BM = bundle.getBoolean("android:showsDialog", this.BM);
            this.BN = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // android.support.v4.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        if (!this.BM) {
            return super.onGetLayoutInflater(bundle);
        }
        this.BO = onCreateDialog(bundle);
        Dialog dialog = this.BO;
        if (dialog != null) {
            a(dialog, this.BK);
            return (LayoutInflater) this.BO.getContext().getSystemService("layout_inflater");
        }
        return (LayoutInflater) this.Ci.getContext().getSystemService("layout_inflater");
    }

    public void a(Dialog dialog, int i) {
        switch (i) {
            case 1:
            case 2:
                break;
            case 3:
                dialog.getWindow().addFlags(24);
                break;
            default:
                return;
        }
        dialog.requestWindowFeature(1);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        return new Dialog(eY(), getTheme());
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.BP) {
            return;
        }
        I(true);
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Bundle bundle2;
        super.onActivityCreated(bundle);
        if (this.BM) {
            View view = getView();
            if (view != null) {
                if (view.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                }
                this.BO.setContentView(view);
            }
            FragmentActivity fragmentActivityEY = eY();
            if (fragmentActivityEY != null) {
                this.BO.setOwnerActivity(fragmentActivityEY);
            }
            this.BO.setCancelable(this.mY);
            this.BO.setOnCancelListener(this);
            this.BO.setOnDismissListener(this);
            if (bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
                return;
            }
            this.BO.onRestoreInstanceState(bundle2);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = this.BO;
        if (dialog != null) {
            this.BP = false;
            dialog.show();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        Bundle bundleOnSaveInstanceState;
        super.onSaveInstanceState(bundle);
        Dialog dialog = this.BO;
        if (dialog != null && (bundleOnSaveInstanceState = dialog.onSaveInstanceState()) != null) {
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.BK;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.BL;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.mY;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.BM;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.BN;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
        Dialog dialog = this.BO;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Dialog dialog = this.BO;
        if (dialog != null) {
            this.BP = true;
            dialog.dismiss();
            this.BO = null;
        }
    }
}
