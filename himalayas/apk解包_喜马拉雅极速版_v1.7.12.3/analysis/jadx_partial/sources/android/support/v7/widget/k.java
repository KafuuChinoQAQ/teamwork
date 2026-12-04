package android.support.v7.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    private static k afT;
    private WeakHashMap<Context, android.support.v4.f.n<ColorStateList>> agb;
    private android.support.v4.f.a<String, c> agc;
    private android.support.v4.f.n<String> agd;
    private final Object age = new Object();
    private final WeakHashMap<Context, android.support.v4.f.f<WeakReference<Drawable.ConstantState>>> agf = new WeakHashMap<>(0);
    private TypedValue agg;
    private boolean agh;
    private static final PorterDuff.Mode afS = PorterDuff.Mode.SRC_IN;
    private static final b afU = new b(6);
    private static final int[] afV = {android.support.v7.a.a.e.abc_textfield_search_default_mtrl_alpha, android.support.v7.a.a.e.abc_textfield_default_mtrl_alpha, android.support.v7.a.a.e.abc_ab_share_pack_mtrl_alpha};
    private static final int[] afW = {android.support.v7.a.a.e.abc_ic_commit_search_api_mtrl_alpha, android.support.v7.a.a.e.abc_seekbar_tick_mark_material, android.support.v7.a.a.e.abc_ic_menu_share_mtrl_alpha, android.support.v7.a.a.e.abc_ic_menu_copy_mtrl_am_alpha, android.support.v7.a.a.e.abc_ic_menu_cut_mtrl_alpha, android.support.v7.a.a.e.abc_ic_menu_selectall_mtrl_alpha, android.support.v7.a.a.e.abc_ic_menu_paste_mtrl_am_alpha};
    private static final int[] afX = {android.support.v7.a.a.e.abc_textfield_activated_mtrl_alpha, android.support.v7.a.a.e.abc_textfield_search_activated_mtrl_alpha, android.support.v7.a.a.e.abc_cab_background_top_mtrl_alpha, android.support.v7.a.a.e.abc_text_cursor_material, android.support.v7.a.a.e.abc_text_select_handle_left_mtrl_dark, android.support.v7.a.a.e.abc_text_select_handle_middle_mtrl_dark, android.support.v7.a.a.e.abc_text_select_handle_right_mtrl_dark, android.support.v7.a.a.e.abc_text_select_handle_left_mtrl_light, android.support.v7.a.a.e.abc_text_select_handle_middle_mtrl_light, android.support.v7.a.a.e.abc_text_select_handle_right_mtrl_light};
    private static final int[] afY = {android.support.v7.a.a.e.abc_popup_background_mtrl_mult, android.support.v7.a.a.e.abc_cab_background_internal_bg, android.support.v7.a.a.e.abc_menu_hardkey_panel_mtrl_mult};
    private static final int[] afZ = {android.support.v7.a.a.e.abc_tab_indicator_material, android.support.v7.a.a.e.abc_textfield_search_material};
    private static final int[] aga = {android.support.v7.a.a.e.abc_btn_check_material, android.support.v7.a.a.e.abc_btn_radio_material};

    private interface c {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    public static k mP() {
        if (afT == null) {
            afT = new k();
            a(afT);
        }
        return afT;
    }

    private static void a(k kVar) {
        if (Build.VERSION.SDK_INT < 24) {
            kVar.a("vector", new d());
            kVar.a("animated-vector", new a());
        }
    }

    public Drawable k(Context context, int i) {
        return b(context, i, false);
    }

    Drawable b(Context context, int i, boolean z) {
        Y(context);
        Drawable drawableT = t(context, i);
        if (drawableT == null) {
            drawableT = s(context, i);
        }
        if (drawableT == null) {
            drawableT = android.support.v4.content.a.k(context, i);
        }
        if (drawableT != null) {
            drawableT = a(context, i, z, drawableT);
        }
        if (drawableT != null) {
            ad.x(drawableT);
        }
        return drawableT;
    }

    public void T(Context context) {
        synchronized (this.age) {
            android.support.v4.f.f<WeakReference<Drawable.ConstantState>> fVar = this.agf.get(context);
            if (fVar != null) {
                fVar.clear();
            }
        }
    }

    private static long a(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    private Drawable s(Context context, int i) {
        if (this.agg == null) {
            this.agg = new TypedValue();
        }
        TypedValue typedValue = this.agg;
        context.getResources().getValue(i, typedValue, true);
        long jA = a(typedValue);
        Drawable drawableD = d(context, jA);
        if (drawableD != null) {
            return drawableD;
        }
        if (i == android.support.v7.a.a.e.abc_cab_background_top_material) {
            drawableD = new LayerDrawable(new Drawable[]{k(context, android.support.v7.a.a.e.abc_cab_background_internal_bg), k(context, android.support.v7.a.a.e.abc_cab_background_top_mtrl_alpha)});
        }
        if (drawableD != null) {
            drawableD.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, jA, drawableD);
        }
        return drawableD;
    }

    private Drawable a(Context context, int i, boolean z, Drawable drawable) {
        ColorStateList colorStateListU = u(context, i);
        if (colorStateListU != null) {
            if (ad.y(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable drawableK = android.support.v4.a.a.a.k(drawable);
            android.support.v4.a.a.a.a(drawableK, colorStateListU);
            PorterDuff.Mode modeDC = dC(i);
            if (modeDC == null) {
                return drawableK;
            }
            android.support.v4.a.a.a.a(drawableK, modeDC);
            return drawableK;
        }
        if (i == android.support.v7.a.a.e.abc_seekbar_track_material) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            a(layerDrawable.findDrawableByLayerId(R.id.background), az.y(context, android.support.v7.a.a.C0028a.colorControlNormal), afS);
            a(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), az.y(context, android.support.v7.a.a.C0028a.colorControlNormal), afS);
            a(layerDrawable.findDrawableByLayerId(R.id.progress), az.y(context, android.support.v7.a.a.C0028a.colorControlActivated), afS);
            return drawable;
        }
        if (i == android.support.v7.a.a.e.abc_ratingbar_material || i == android.support.v7.a.a.e.abc_ratingbar_indicator_material || i == android.support.v7.a.a.e.abc_ratingbar_small_material) {
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            a(layerDrawable2.findDrawableByLayerId(R.id.background), az.A(context, android.support.v7.a.a.C0028a.colorControlNormal), afS);
            a(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), az.y(context, android.support.v7.a.a.C0028a.colorControlActivated), afS);
            a(layerDrawable2.findDrawableByLayerId(R.id.progress), az.y(context, android.support.v7.a.a.C0028a.colorControlActivated), afS);
            return drawable;
        }
        if (a(context, i, drawable) || !z) {
            return drawable;
        }
        return null;
    }

    private Drawable t(Context context, int i) {
        int next;
        android.support.v4.f.a<String, c> aVar = this.agc;
        if (aVar == null || aVar.isEmpty()) {
            return null;
        }
        android.support.v4.f.n<String> nVar = this.agd;
        if (nVar != null) {
            String str = nVar.get(i);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.agc.get(str) == null)) {
                return null;
            }
        } else {
            this.agd = new android.support.v4.f.n<>();
        }
        if (this.agg == null) {
            this.agg = new TypedValue();
        }
        TypedValue typedValue = this.agg;
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        long jA = a(typedValue);
        Drawable drawableD = d(context, jA);
        if (drawableD != null) {
            return drawableD;
        }
        if (typedValue.string != null && typedValue.string.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.agd.append(i, name);
                c cVar = this.agc.get(name);
                if (cVar != null) {
                    drawableD = cVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableD != null) {
                    drawableD.setChangingConfigurations(typedValue.changingConfigurations);
                    a(context, jA, drawableD);
                }
            } catch (Exception e) {
                Log.e("AppCompatDrawableManag", "Exception while inflating drawable", e);
            }
        }
        if (drawableD == null) {
            this.agd.append(i, "appcompat_skip_skip");
        }
        return drawableD;
    }

    private Drawable d(Context context, long j) {
        synchronized (this.age) {
            android.support.v4.f.f<WeakReference<Drawable.ConstantState>> fVar = this.agf.get(context);
            if (fVar == null) {
                return null;
            }
            WeakReference<Drawable.ConstantState> weakReference = fVar.get(j);
            if (weakReference != null) {
                Drawable.ConstantState constantState = weakReference.get();
                if (constantState != null) {
                    return constantState.newDrawable(context.getResources());
                }
                fVar.delete(j);
            }
            return null;
        }
    }

    private boolean a(Context context, long j, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return false;
        }
        synchronized (this.age) {
            android.support.v4.f.f<WeakReference<Drawable.ConstantState>> fVar = this.agf.get(context);
            if (fVar == null) {
                fVar = new android.support.v4.f.f<>();
                this.agf.put(context, fVar);
            }
            fVar.put(j, new WeakReference<>(constantState));
        }
        return true;
    }

    Drawable a(Context context, bl blVar, int i) {
        Drawable drawableT = t(context, i);
        if (drawableT == null) {
            drawableT = blVar.eX(i);
        }
        if (drawableT != null) {
            return a(context, i, false, drawableT);
        }
        return null;
    }

    static boolean a(Context context, int i, Drawable drawable) {
        boolean z;
        int iRound;
        PorterDuff.Mode mode = afS;
        boolean zB = b(afV, i);
        int i2 = R.attr.colorBackground;
        if (zB) {
            i2 = android.support.v7.a.a.C0028a.colorControlNormal;
            z = true;
            iRound = -1;
        } else if (b(afX, i)) {
            i2 = android.support.v7.a.a.C0028a.colorControlActivated;
            z = true;
            iRound = -1;
        } else if (b(afY, i)) {
            mode = PorterDuff.Mode.MULTIPLY;
            z = true;
            iRound = -1;
        } else if (i == android.support.v7.a.a.e.abc_list_divider_mtrl_alpha) {
            i2 = R.attr.colorForeground;
            iRound = Math.round(40.8f);
            z = true;
        } else if (i == android.support.v7.a.a.e.abc_dialog_material_background) {
            z = true;
            iRound = -1;
        } else {
            z = false;
            iRound = -1;
            i2 = 0;
        }
        if (!z) {
            return false;
        }
        if (ad.y(drawable)) {
            drawable = drawable.mutate();
        }
        drawable.setColorFilter(c(az.y(context, i2), mode));
        if (iRound != -1) {
            drawable.setAlpha(iRound);
        }
        return true;
    }

    private void a(String str, c cVar) {
        if (this.agc == null) {
            this.agc = new android.support.v4.f.a<>();
        }
        this.agc.put(str, cVar);
    }

    private static boolean b(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    static PorterDuff.Mode dC(int i) {
        if (i == android.support.v7.a.a.e.abc_switch_thumb_material) {
            return PorterDuff.Mode.MULTIPLY;
        }
        return null;
    }

    ColorStateList u(Context context, int i) {
        ColorStateList colorStateListV = v(context, i);
        if (colorStateListV == null) {
            if (i == android.support.v7.a.a.e.abc_edit_text_material) {
                colorStateListV = android.support.v7.c.a.b.l(context, android.support.v7.a.a.c.abc_tint_edittext);
            } else if (i == android.support.v7.a.a.e.abc_switch_track_mtrl_alpha) {
                colorStateListV = android.support.v7.c.a.b.l(context, android.support.v7.a.a.c.abc_tint_switch_track);
            } else if (i == android.support.v7.a.a.e.abc_switch_thumb_material) {
                colorStateListV = X(context);
            } else if (i == android.support.v7.a.a.e.abc_btn_default_mtrl_shape) {
                colorStateListV = U(context);
            } else if (i == android.support.v7.a.a.e.abc_btn_borderless_material) {
                colorStateListV = V(context);
            } else if (i == android.support.v7.a.a.e.abc_btn_colored_material) {
                colorStateListV = W(context);
            } else if (i == android.support.v7.a.a.e.abc_spinner_mtrl_am_alpha || i == android.support.v7.a.a.e.abc_spinner_textfield_background_material) {
                colorStateListV = android.support.v7.c.a.b.l(context, android.support.v7.a.a.c.abc_tint_spinner);
            } else if (b(afW, i)) {
                colorStateListV = az.z(context, android.support.v7.a.a.C0028a.colorControlNormal);
            } else if (b(afZ, i)) {
                colorStateListV = android.support.v7.c.a.b.l(context, android.support.v7.a.a.c.abc_tint_default);
            } else if (b(aga, i)) {
                colorStateListV = android.support.v7.c.a.b.l(context, android.support.v7.a.a.c.abc_tint_btn_checkable);
            } else if (i == android.support.v7.a.a.e.abc_seekbar_thumb_material) {
                colorStateListV = android.support.v7.c.a.b.l(context, android.support.v7.a.a.c.abc_tint_seek_thumb);
            }
            if (colorStateListV != null) {
                b(context, i, colorStateListV);
            }
        }
        return colorStateListV;
    }

    private ColorStateList v(Context context, int i) {
        android.support.v4.f.n<ColorStateList> nVar;
        WeakHashMap<Context, android.support.v4.f.n<ColorStateList>> weakHashMap = this.agb;
        if (weakHashMap == null || (nVar = weakHashMap.get(context)) == null) {
            return null;
        }
        return nVar.get(i);
    }

    private void b(Context context, int i, ColorStateList colorStateList) {
        if (this.agb == null) {
            this.agb = new WeakHashMap<>();
        }
        android.support.v4.f.n<ColorStateList> nVar = this.agb.get(context);
        if (nVar == null) {
            nVar = new android.support.v4.f.n<>();
            this.agb.put(context, nVar);
        }
        nVar.append(i, colorStateList);
    }

    private ColorStateList U(Context context) {
        return w(context, az.y(context, android.support.v7.a.a.C0028a.colorButtonNormal));
    }

    private ColorStateList V(Context context) {
        return w(context, 0);
    }

    private ColorStateList W(Context context) {
        return w(context, az.y(context, android.support.v7.a.a.C0028a.colorAccent));
    }

    private ColorStateList w(Context context, int i) {
        int iY = az.y(context, android.support.v7.a.a.C0028a.colorControlHighlight);
        return new ColorStateList(new int[][]{az.mq, az.PRESSED_STATE_SET, az.FOCUSED_STATE_SET, az.EMPTY_STATE_SET}, new int[]{az.A(context, android.support.v7.a.a.C0028a.colorButtonNormal), android.support.v4.a.a.z(iY, i), android.support.v4.a.a.z(iY, i), i});
    }

    private ColorStateList X(Context context) {
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListZ = az.z(context, android.support.v7.a.a.C0028a.colorSwitchThumbNormal);
        if (colorStateListZ != null && colorStateListZ.isStateful()) {
            iArr[0] = az.mq;
            iArr2[0] = colorStateListZ.getColorForState(iArr[0], 0);
            iArr[1] = az.ka;
            iArr2[1] = az.y(context, android.support.v7.a.a.C0028a.colorControlActivated);
            iArr[2] = az.EMPTY_STATE_SET;
            iArr2[2] = colorStateListZ.getDefaultColor();
        } else {
            iArr[0] = az.mq;
            iArr2[0] = az.A(context, android.support.v7.a.a.C0028a.colorSwitchThumbNormal);
            iArr[1] = az.ka;
            iArr2[1] = az.y(context, android.support.v7.a.a.C0028a.colorControlActivated);
            iArr[2] = az.EMPTY_STATE_SET;
            iArr2[2] = az.y(context, android.support.v7.a.a.C0028a.colorSwitchThumbNormal);
        }
        return new ColorStateList(iArr, iArr2);
    }

    private static class b extends android.support.v4.f.g<Integer, PorterDuffColorFilter> {
        public b(int i) {
            super(i);
        }

        PorterDuffColorFilter d(int i, PorterDuff.Mode mode) {
            return get(Integer.valueOf(e(i, mode)));
        }

        PorterDuffColorFilter a(int i, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return put(Integer.valueOf(e(i, mode)), porterDuffColorFilter);
        }

        private static int e(int i, PorterDuff.Mode mode) {
            return ((i + 31) * 31) + mode.hashCode();
        }
    }

    static void a(Drawable drawable, bc bcVar, int[] iArr) {
        if (ad.y(drawable) && drawable.mutate() != drawable) {
            Log.d("AppCompatDrawableManag", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if (bcVar.arQ || bcVar.arP) {
            drawable.setColorFilter(a(bcVar.arQ ? bcVar.arO : null, bcVar.arP ? bcVar.vl : afS, iArr));
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    private static PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return c(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static PorterDuffColorFilter c(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterD = afU.d(i, mode);
        if (porterDuffColorFilterD != null) {
            return porterDuffColorFilterD;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        afU.a(i, mode, porterDuffColorFilter);
        return porterDuffColorFilter;
    }

    private static void a(Drawable drawable, int i, PorterDuff.Mode mode) {
        if (ad.y(drawable)) {
            drawable = drawable.mutate();
        }
        if (mode == null) {
            mode = afS;
        }
        drawable.setColorFilter(c(i, mode));
    }

    private void Y(Context context) {
        if (this.agh) {
            return;
        }
        this.agh = true;
        Drawable drawableK = k(context, android.support.v7.a.a.e.abc_vector_test);
        if (drawableK == null || !t(drawableK)) {
            this.agh = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static boolean t(Drawable drawable) {
        return (drawable instanceof android.support.c.a.i) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private static class d implements c {
        d() {
        }

        @Override // android.support.v7.widget.k.c
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return android.support.c.a.i.a(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e);
                return null;
            }
        }
    }

    private static class a implements c {
        a() {
        }

        @Override // android.support.v7.widget.k.c
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return android.support.c.a.c.a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e);
                return null;
            }
        }
    }
}
