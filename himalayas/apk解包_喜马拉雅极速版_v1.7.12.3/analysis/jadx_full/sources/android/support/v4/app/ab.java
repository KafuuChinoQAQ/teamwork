package android.support.v4.app;

import android.app.RemoteInput;
import android.os.Bundle;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ab {
    private final String Gv;
    private final CharSequence Gw;
    private final CharSequence[] Gx;
    private final boolean Gy;
    private final Set<String> Gz;
    private final Bundle mExtras;

    public String getResultKey() {
        return this.Gv;
    }

    public CharSequence getLabel() {
        return this.Gw;
    }

    public CharSequence[] getChoices() {
        return this.Gx;
    }

    public Set<String> getAllowedDataTypes() {
        return this.Gz;
    }

    public boolean getAllowFreeFormInput() {
        return this.Gy;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    static RemoteInput[] b(ab[] abVarArr) {
        if (abVarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[abVarArr.length];
        for (int i = 0; i < abVarArr.length; i++) {
            remoteInputArr[i] = b(abVarArr[i]);
        }
        return remoteInputArr;
    }

    static RemoteInput b(ab abVar) {
        return new RemoteInput.Builder(abVar.getResultKey()).setLabel(abVar.getLabel()).setChoices(abVar.getChoices()).setAllowFreeFormInput(abVar.getAllowFreeFormInput()).addExtras(abVar.getExtras()).build();
    }
}
