package android.support.v7.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.be;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements s.a {
    private LayoutInflater RR;
    private TextView Uf;
    private boolean abA;
    private Drawable abB;
    private int abC;
    private boolean abh;
    private RadioButton abu;
    private CheckBox abv;
    private TextView abw;
    private ImageView abx;
    private Drawable aby;
    private Context abz;
    private l kk;
    private int lc;
    private ImageView sB;

    @Override // android.support.v7.view.menu.s.a
    public boolean bV() {
        return false;
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.support.v7.a.a.C0028a.listMenuViewStyle);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        be beVarA = be.a(getContext(), attributeSet, android.support.v7.a.a.j.MenuView, i, 0);
        this.aby = beVarA.getDrawable(android.support.v7.a.a.j.MenuView_android_itemBackground);
        this.lc = beVarA.getResourceId(android.support.v7.a.a.j.MenuView_android_itemTextAppearance, -1);
        this.abA = beVarA.getBoolean(android.support.v7.a.a.j.MenuView_preserveIconSpacing, false);
        this.abz = context;
        this.abB = beVarA.getDrawable(android.support.v7.a.a.j.MenuView_subMenuArrow);
        beVarA.recycle();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        android.support.v4.view.t.setBackground(this, this.aby);
        this.Uf = (TextView) findViewById(android.support.v7.a.a.f.title);
        int i = this.lc;
        if (i != -1) {
            this.Uf.setTextAppearance(this.abz, i);
        }
        this.abw = (TextView) findViewById(android.support.v7.a.a.f.shortcut);
        this.abx = (ImageView) findViewById(android.support.v7.a.a.f.submenuarrow);
        ImageView imageView = this.abx;
        if (imageView != null) {
            imageView.setImageDrawable(this.abB);
        }
    }

    @Override // android.support.v7.view.menu.s.a
    public void a(l lVar, int i) {
        this.kk = lVar;
        this.abC = i;
        setVisibility(lVar.isVisible() ? 0 : 8);
        setTitle(lVar.a(this));
        setCheckable(lVar.isCheckable());
        setShortcut(lVar.lG(), lVar.lE());
        setIcon(lVar.getIcon());
        setEnabled(lVar.isEnabled());
        setSubMenuArrowVisible(lVar.hasSubMenu());
        setContentDescription(lVar.getContentDescription());
    }

    public void setForceShowIcon(boolean z) {
        this.abh = z;
        this.abA = z;
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.Uf.setText(charSequence);
            if (this.Uf.getVisibility() != 0) {
                this.Uf.setVisibility(0);
                return;
            }
            return;
        }
        if (this.Uf.getVisibility() != 8) {
            this.Uf.setVisibility(8);
        }
    }

    @Override // android.support.v7.view.menu.s.a
    public l getItemData() {
        return this.kk;
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        if (!z && this.abu == null && this.abv == null) {
            return;
        }
        if (this.kk.lH()) {
            if (this.abu == null) {
                lj();
            }
            compoundButton = this.abu;
            compoundButton2 = this.abv;
        } else {
            if (this.abv == null) {
                lk();
            }
            compoundButton = this.abv;
            compoundButton2 = this.abu;
        }
        if (z) {
            compoundButton.setChecked(this.kk.isChecked());
            int i = z ? 0 : 8;
            if (compoundButton.getVisibility() != i) {
                compoundButton.setVisibility(i);
            }
            if (compoundButton2 == null || compoundButton2.getVisibility() == 8) {
                return;
            }
            compoundButton2.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.abv;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.abu;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if (this.kk.lH()) {
            if (this.abu == null) {
                lj();
            }
            compoundButton = this.abu;
        } else {
            if (this.abv == null) {
                lk();
            }
            compoundButton = this.abv;
        }
        compoundButton.setChecked(z);
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.abx;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    public void setShortcut(boolean z, char c) {
        int i = (z && this.kk.lG()) ? 0 : 8;
        if (i == 0) {
            this.abw.setText(this.kk.lF());
        }
        if (this.abw.getVisibility() != i) {
            this.abw.setVisibility(i);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z = this.kk.shouldShowIcon() || this.abh;
        if (z || this.abA) {
            if (this.sB == null && drawable == null && !this.abA) {
                return;
            }
            if (this.sB == null) {
                li();
            }
            if (drawable != null || this.abA) {
                ImageView imageView = this.sB;
                if (!z) {
                    drawable = null;
                }
                imageView.setImageDrawable(drawable);
                if (this.sB.getVisibility() != 0) {
                    this.sB.setVisibility(0);
                    return;
                }
                return;
            }
            this.sB.setVisibility(8);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.sB != null && this.abA) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.sB.getLayoutParams();
            if (layoutParams.height > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = layoutParams.height;
            }
        }
        super.onMeasure(i, i2);
    }

    private void li() {
        this.sB = (ImageView) getInflater().inflate(android.support.v7.a.a.g.abc_list_menu_item_icon, (ViewGroup) this, false);
        addView(this.sB, 0);
    }

    private void lj() {
        this.abu = (RadioButton) getInflater().inflate(android.support.v7.a.a.g.abc_list_menu_item_radio, (ViewGroup) this, false);
        addView(this.abu);
    }

    private void lk() {
        this.abv = (CheckBox) getInflater().inflate(android.support.v7.a.a.g.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        addView(this.abv);
    }

    private LayoutInflater getInflater() {
        if (this.RR == null) {
            this.RR = LayoutInflater.from(getContext());
        }
        return this.RR;
    }
}
