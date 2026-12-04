package pl.droidsonroids.gif;

import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public class GifImageButton extends ImageButton {
    private boolean dUn;

    public GifImageButton(Context context) {
        super(context);
    }

    public GifImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(f.a(this, attributeSet, 0, 0));
    }

    public GifImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(f.a(this, attributeSet, i, 0));
    }

    private void a(f.a aVar) {
        this.dUn = aVar.dUn;
        if (aVar.dUD > 0) {
            super.setImageResource(aVar.dUD);
        }
        if (aVar.afH > 0) {
            super.setBackgroundResource(aVar.afH);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        if (f.a(this, uri)) {
            return;
        }
        super.setImageURI(uri);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        if (f.a((ImageView) this, true, i)) {
            return;
        }
        super.setImageResource(i);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        if (f.a((ImageView) this, false, i)) {
            return;
        }
        super.setBackgroundResource(i);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new GifViewSavedState(super.onSaveInstanceState(), this.dUn ? getDrawable() : null, this.dUn ? getBackground() : null);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof GifViewSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        GifViewSavedState gifViewSavedState = (GifViewSavedState) parcelable;
        super.onRestoreInstanceState(gifViewSavedState.getSuperState());
        gifViewSavedState.d(getDrawable(), 0);
        gifViewSavedState.d(getBackground(), 1);
    }

    public void setFreezesAnimation(boolean z) {
        this.dUn = z;
    }
}
