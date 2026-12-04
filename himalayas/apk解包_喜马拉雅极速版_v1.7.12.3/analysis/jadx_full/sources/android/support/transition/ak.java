package android.support.transition;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
class ak extends ar implements am {
    ak(Context context, ViewGroup viewGroup, View view) {
        super(context, viewGroup, view);
    }

    static ak i(ViewGroup viewGroup) {
        return (ak) ar.V(viewGroup);
    }

    @Override // android.support.transition.am
    public void add(View view) {
        this.Al.add(view);
    }

    @Override // android.support.transition.am
    public void remove(View view) {
        this.Al.remove(view);
    }
}
