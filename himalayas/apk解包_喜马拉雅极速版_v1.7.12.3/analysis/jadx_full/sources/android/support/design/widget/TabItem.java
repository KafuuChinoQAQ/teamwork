package android.support.design.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.be;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class TabItem extends View {
    final CharSequence nO;
    final Drawable rt;
    final int ru;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        be beVarA = be.a(context, attributeSet, android.support.design.a.k.TabItem);
        this.nO = beVarA.getText(android.support.design.a.k.TabItem_android_text);
        this.rt = beVarA.getDrawable(android.support.design.a.k.TabItem_android_icon);
        this.ru = beVarA.getResourceId(android.support.design.a.k.TabItem_android_layout, 0);
        beVarA.recycle();
    }
}
