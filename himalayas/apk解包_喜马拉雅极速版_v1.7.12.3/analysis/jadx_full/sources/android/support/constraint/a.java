package android.support.constraint;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final int[] ec = {0, 4, 8};
    private static SparseIntArray ee = new SparseIntArray();
    private HashMap<Integer, C0004a> ed = new HashMap<>();

    static {
        ee.append(b.C0005b.ConstraintSet_layout_constraintLeft_toLeftOf, 25);
        ee.append(b.C0005b.ConstraintSet_layout_constraintLeft_toRightOf, 26);
        ee.append(b.C0005b.ConstraintSet_layout_constraintRight_toLeftOf, 29);
        ee.append(b.C0005b.ConstraintSet_layout_constraintRight_toRightOf, 30);
        ee.append(b.C0005b.ConstraintSet_layout_constraintTop_toTopOf, 36);
        ee.append(b.C0005b.ConstraintSet_layout_constraintTop_toBottomOf, 35);
        ee.append(b.C0005b.ConstraintSet_layout_constraintBottom_toTopOf, 4);
        ee.append(b.C0005b.ConstraintSet_layout_constraintBottom_toBottomOf, 3);
        ee.append(b.C0005b.ConstraintSet_layout_constraintBaseline_toBaselineOf, 1);
        ee.append(b.C0005b.ConstraintSet_layout_editor_absoluteX, 6);
        ee.append(b.C0005b.ConstraintSet_layout_editor_absoluteY, 7);
        ee.append(b.C0005b.ConstraintSet_layout_constraintGuide_begin, 17);
        ee.append(b.C0005b.ConstraintSet_layout_constraintGuide_end, 18);
        ee.append(b.C0005b.ConstraintSet_layout_constraintGuide_percent, 19);
        ee.append(b.C0005b.ConstraintSet_android_orientation, 27);
        ee.append(b.C0005b.ConstraintSet_layout_constraintStart_toEndOf, 32);
        ee.append(b.C0005b.ConstraintSet_layout_constraintStart_toStartOf, 33);
        ee.append(b.C0005b.ConstraintSet_layout_constraintEnd_toStartOf, 10);
        ee.append(b.C0005b.ConstraintSet_layout_constraintEnd_toEndOf, 9);
        ee.append(b.C0005b.ConstraintSet_layout_goneMarginLeft, 13);
        ee.append(b.C0005b.ConstraintSet_layout_goneMarginTop, 16);
        ee.append(b.C0005b.ConstraintSet_layout_goneMarginRight, 14);
        ee.append(b.C0005b.ConstraintSet_layout_goneMarginBottom, 11);
        ee.append(b.C0005b.ConstraintSet_layout_goneMarginStart, 15);
        ee.append(b.C0005b.ConstraintSet_layout_goneMarginEnd, 12);
        ee.append(b.C0005b.ConstraintSet_layout_constraintVertical_weight, 40);
        ee.append(b.C0005b.ConstraintSet_layout_constraintHorizontal_weight, 39);
        ee.append(b.C0005b.ConstraintSet_layout_constraintHorizontal_chainStyle, 41);
        ee.append(b.C0005b.ConstraintSet_layout_constraintVertical_chainStyle, 42);
        ee.append(b.C0005b.ConstraintSet_layout_constraintHorizontal_bias, 20);
        ee.append(b.C0005b.ConstraintSet_layout_constraintVertical_bias, 37);
        ee.append(b.C0005b.ConstraintSet_layout_constraintDimensionRatio, 5);
        ee.append(b.C0005b.ConstraintSet_layout_constraintLeft_creator, 75);
        ee.append(b.C0005b.ConstraintSet_layout_constraintTop_creator, 75);
        ee.append(b.C0005b.ConstraintSet_layout_constraintRight_creator, 75);
        ee.append(b.C0005b.ConstraintSet_layout_constraintBottom_creator, 75);
        ee.append(b.C0005b.ConstraintSet_layout_constraintBaseline_creator, 75);
        ee.append(b.C0005b.ConstraintSet_android_layout_marginLeft, 24);
        ee.append(b.C0005b.ConstraintSet_android_layout_marginRight, 28);
        ee.append(b.C0005b.ConstraintSet_android_layout_marginStart, 31);
        ee.append(b.C0005b.ConstraintSet_android_layout_marginEnd, 8);
        ee.append(b.C0005b.ConstraintSet_android_layout_marginTop, 34);
        ee.append(b.C0005b.ConstraintSet_android_layout_marginBottom, 2);
        ee.append(b.C0005b.ConstraintSet_android_layout_width, 23);
        ee.append(b.C0005b.ConstraintSet_android_layout_height, 21);
        ee.append(b.C0005b.ConstraintSet_android_visibility, 22);
        ee.append(b.C0005b.ConstraintSet_android_alpha, 43);
        ee.append(b.C0005b.ConstraintSet_android_elevation, 44);
        ee.append(b.C0005b.ConstraintSet_android_rotationX, 45);
        ee.append(b.C0005b.ConstraintSet_android_rotationY, 46);
        ee.append(b.C0005b.ConstraintSet_android_rotation, 60);
        ee.append(b.C0005b.ConstraintSet_android_scaleX, 47);
        ee.append(b.C0005b.ConstraintSet_android_scaleY, 48);
        ee.append(b.C0005b.ConstraintSet_android_transformPivotX, 49);
        ee.append(b.C0005b.ConstraintSet_android_transformPivotY, 50);
        ee.append(b.C0005b.ConstraintSet_android_translationX, 51);
        ee.append(b.C0005b.ConstraintSet_android_translationY, 52);
        ee.append(b.C0005b.ConstraintSet_android_translationZ, 53);
        ee.append(b.C0005b.ConstraintSet_layout_constraintWidth_default, 54);
        ee.append(b.C0005b.ConstraintSet_layout_constraintHeight_default, 55);
        ee.append(b.C0005b.ConstraintSet_layout_constraintWidth_max, 56);
        ee.append(b.C0005b.ConstraintSet_layout_constraintHeight_max, 57);
        ee.append(b.C0005b.ConstraintSet_layout_constraintWidth_min, 58);
        ee.append(b.C0005b.ConstraintSet_layout_constraintHeight_min, 59);
        ee.append(b.C0005b.ConstraintSet_layout_constraintCircle, 61);
        ee.append(b.C0005b.ConstraintSet_layout_constraintCircleRadius, 62);
        ee.append(b.C0005b.ConstraintSet_layout_constraintCircleAngle, 63);
        ee.append(b.C0005b.ConstraintSet_android_id, 38);
        ee.append(b.C0005b.ConstraintSet_layout_constraintWidth_percent, 69);
        ee.append(b.C0005b.ConstraintSet_layout_constraintHeight_percent, 70);
        ee.append(b.C0005b.ConstraintSet_chainUseRtl, 71);
        ee.append(b.C0005b.ConstraintSet_barrierDirection, 72);
        ee.append(b.C0005b.ConstraintSet_constraint_referenced_ids, 73);
        ee.append(b.C0005b.ConstraintSet_barrierAllowsGoneWidgets, 74);
    }

    /* JADX INFO: renamed from: android.support.constraint.a$a, reason: collision with other inner class name */
    private static class C0004a {
        public float alpha;
        public int bottomMargin;
        public int cR;
        public int cS;
        public float cT;
        public int cU;
        public int cV;
        public int cW;
        public int cX;
        public int cY;
        public int cZ;
        public int dF;
        public int dG;
        public boolean dH;
        public boolean dI;
        public int da;
        public int db;
        public int dc;
        public int dd;
        public int de;
        public float df;
        public int dg;
        public int dh;
        public int di;
        public int dj;
        public int dk;
        public int dl;
        public int dm;
        public int dn;

        /* JADX INFO: renamed from: do, reason: not valid java name */
        public int f1do;
        public int dp;
        public float dq;
        public float dr;
        public String ds;
        public int dv;
        public int dw;
        public int eA;
        public float eB;
        public float eC;
        public boolean eD;
        public int eE;
        public int eF;
        public int[] eG;
        public String eH;
        boolean ef;
        int eg;
        public int eh;
        public int ei;
        public boolean ej;
        public float ek;
        public float el;
        public float em;
        public float en;
        public float eo;
        public float ep;
        public float eq;
        public float er;
        public float es;
        public float et;
        public float eu;
        public int ev;
        public int ew;
        public int ex;
        public int ey;
        public int ez;
        public float horizontalWeight;
        public int leftMargin;
        public int mHeight;
        public int mWidth;
        public int orientation;
        public int rightMargin;
        public int topMargin;
        public float verticalWeight;
        public int visibility;

        private C0004a() {
            this.ef = false;
            this.cR = -1;
            this.cS = -1;
            this.cT = -1.0f;
            this.cU = -1;
            this.cV = -1;
            this.cW = -1;
            this.cX = -1;
            this.cY = -1;
            this.cZ = -1;
            this.da = -1;
            this.db = -1;
            this.dc = -1;
            this.dg = -1;
            this.dh = -1;
            this.di = -1;
            this.dj = -1;
            this.dq = 0.5f;
            this.dr = 0.5f;
            this.ds = null;
            this.dd = -1;
            this.de = 0;
            this.df = 0.0f;
            this.dF = -1;
            this.dG = -1;
            this.orientation = -1;
            this.leftMargin = -1;
            this.rightMargin = -1;
            this.topMargin = -1;
            this.bottomMargin = -1;
            this.eh = -1;
            this.ei = -1;
            this.visibility = 0;
            this.dk = -1;
            this.dl = -1;
            this.dm = -1;
            this.dn = -1;
            this.dp = -1;
            this.f1do = -1;
            this.verticalWeight = 0.0f;
            this.horizontalWeight = 0.0f;
            this.dv = 0;
            this.dw = 0;
            this.alpha = 1.0f;
            this.ej = false;
            this.ek = 0.0f;
            this.el = 0.0f;
            this.em = 0.0f;
            this.en = 0.0f;
            this.eo = 1.0f;
            this.ep = 1.0f;
            this.eq = Float.NaN;
            this.er = Float.NaN;
            this.es = 0.0f;
            this.et = 0.0f;
            this.eu = 0.0f;
            this.dH = false;
            this.dI = false;
            this.ev = 0;
            this.ew = 0;
            this.ex = -1;
            this.ey = -1;
            this.ez = -1;
            this.eA = -1;
            this.eB = 1.0f;
            this.eC = 1.0f;
            this.eD = false;
            this.eE = -1;
            this.eF = -1;
        }

        /* JADX INFO: renamed from: ay, reason: merged with bridge method [inline-methods] */
        public C0004a clone() {
            C0004a c0004a = new C0004a();
            c0004a.ef = this.ef;
            c0004a.mWidth = this.mWidth;
            c0004a.mHeight = this.mHeight;
            c0004a.cR = this.cR;
            c0004a.cS = this.cS;
            c0004a.cT = this.cT;
            c0004a.cU = this.cU;
            c0004a.cV = this.cV;
            c0004a.cW = this.cW;
            c0004a.cX = this.cX;
            c0004a.cY = this.cY;
            c0004a.cZ = this.cZ;
            c0004a.da = this.da;
            c0004a.db = this.db;
            c0004a.dc = this.dc;
            c0004a.dg = this.dg;
            c0004a.dh = this.dh;
            c0004a.di = this.di;
            c0004a.dj = this.dj;
            c0004a.dq = this.dq;
            c0004a.dr = this.dr;
            c0004a.ds = this.ds;
            c0004a.dF = this.dF;
            c0004a.dG = this.dG;
            c0004a.dq = this.dq;
            c0004a.dq = this.dq;
            c0004a.dq = this.dq;
            c0004a.dq = this.dq;
            c0004a.dq = this.dq;
            c0004a.orientation = this.orientation;
            c0004a.leftMargin = this.leftMargin;
            c0004a.rightMargin = this.rightMargin;
            c0004a.topMargin = this.topMargin;
            c0004a.bottomMargin = this.bottomMargin;
            c0004a.eh = this.eh;
            c0004a.ei = this.ei;
            c0004a.visibility = this.visibility;
            c0004a.dk = this.dk;
            c0004a.dl = this.dl;
            c0004a.dm = this.dm;
            c0004a.dn = this.dn;
            c0004a.dp = this.dp;
            c0004a.f1do = this.f1do;
            c0004a.verticalWeight = this.verticalWeight;
            c0004a.horizontalWeight = this.horizontalWeight;
            c0004a.dv = this.dv;
            c0004a.dw = this.dw;
            c0004a.alpha = this.alpha;
            c0004a.ej = this.ej;
            c0004a.ek = this.ek;
            c0004a.el = this.el;
            c0004a.em = this.em;
            c0004a.en = this.en;
            c0004a.eo = this.eo;
            c0004a.ep = this.ep;
            c0004a.eq = this.eq;
            c0004a.er = this.er;
            c0004a.es = this.es;
            c0004a.et = this.et;
            c0004a.eu = this.eu;
            c0004a.dH = this.dH;
            c0004a.dI = this.dI;
            c0004a.ev = this.ev;
            c0004a.ew = this.ew;
            c0004a.ex = this.ex;
            c0004a.ey = this.ey;
            c0004a.ez = this.ez;
            c0004a.eA = this.eA;
            c0004a.eB = this.eB;
            c0004a.eC = this.eC;
            c0004a.eE = this.eE;
            c0004a.eF = this.eF;
            int[] iArr = this.eG;
            if (iArr != null) {
                c0004a.eG = Arrays.copyOf(iArr, iArr.length);
            }
            c0004a.dd = this.dd;
            c0004a.de = this.de;
            c0004a.df = this.df;
            c0004a.eD = this.eD;
            return c0004a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(ConstraintHelper constraintHelper, int i, Constraints.LayoutParams layoutParams) {
            a(i, layoutParams);
            if (constraintHelper instanceof Barrier) {
                this.eF = 1;
                Barrier barrier = (Barrier) constraintHelper;
                this.eE = barrier.getType();
                this.eG = barrier.getReferencedIds();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i, Constraints.LayoutParams layoutParams) {
            a(i, (ConstraintLayout.LayoutParams) layoutParams);
            this.alpha = layoutParams.alpha;
            this.el = layoutParams.el;
            this.em = layoutParams.em;
            this.en = layoutParams.en;
            this.eo = layoutParams.eo;
            this.ep = layoutParams.ep;
            this.eq = layoutParams.eq;
            this.er = layoutParams.er;
            this.es = layoutParams.es;
            this.et = layoutParams.et;
            this.eu = layoutParams.eu;
            this.ek = layoutParams.ek;
            this.ej = layoutParams.ej;
        }

        private void a(int i, ConstraintLayout.LayoutParams layoutParams) {
            this.eg = i;
            this.cU = layoutParams.cU;
            this.cV = layoutParams.cV;
            this.cW = layoutParams.cW;
            this.cX = layoutParams.cX;
            this.cY = layoutParams.cY;
            this.cZ = layoutParams.cZ;
            this.da = layoutParams.da;
            this.db = layoutParams.db;
            this.dc = layoutParams.dc;
            this.dg = layoutParams.dg;
            this.dh = layoutParams.dh;
            this.di = layoutParams.di;
            this.dj = layoutParams.dj;
            this.dq = layoutParams.dq;
            this.dr = layoutParams.dr;
            this.ds = layoutParams.ds;
            this.dd = layoutParams.dd;
            this.de = layoutParams.de;
            this.df = layoutParams.df;
            this.dF = layoutParams.dF;
            this.dG = layoutParams.dG;
            this.orientation = layoutParams.orientation;
            this.cT = layoutParams.cT;
            this.cR = layoutParams.cR;
            this.cS = layoutParams.cS;
            this.mWidth = layoutParams.width;
            this.mHeight = layoutParams.height;
            this.leftMargin = layoutParams.leftMargin;
            this.rightMargin = layoutParams.rightMargin;
            this.topMargin = layoutParams.topMargin;
            this.bottomMargin = layoutParams.bottomMargin;
            this.verticalWeight = layoutParams.verticalWeight;
            this.horizontalWeight = layoutParams.horizontalWeight;
            this.dw = layoutParams.dw;
            this.dv = layoutParams.dv;
            this.dH = layoutParams.dH;
            this.dI = layoutParams.dI;
            this.ev = layoutParams.dx;
            this.ew = layoutParams.dy;
            this.dH = layoutParams.dH;
            this.ex = layoutParams.dB;
            this.ey = layoutParams.dC;
            this.ez = layoutParams.dz;
            this.eA = layoutParams.dA;
            this.eB = layoutParams.dD;
            this.eC = layoutParams.dE;
            if (Build.VERSION.SDK_INT >= 17) {
                this.eh = layoutParams.getMarginEnd();
                this.ei = layoutParams.getMarginStart();
            }
        }

        public void a(ConstraintLayout.LayoutParams layoutParams) {
            layoutParams.cU = this.cU;
            layoutParams.cV = this.cV;
            layoutParams.cW = this.cW;
            layoutParams.cX = this.cX;
            layoutParams.cY = this.cY;
            layoutParams.cZ = this.cZ;
            layoutParams.da = this.da;
            layoutParams.db = this.db;
            layoutParams.dc = this.dc;
            layoutParams.dg = this.dg;
            layoutParams.dh = this.dh;
            layoutParams.di = this.di;
            layoutParams.dj = this.dj;
            layoutParams.leftMargin = this.leftMargin;
            layoutParams.rightMargin = this.rightMargin;
            layoutParams.topMargin = this.topMargin;
            layoutParams.bottomMargin = this.bottomMargin;
            layoutParams.f0do = this.f1do;
            layoutParams.dp = this.dp;
            layoutParams.dq = this.dq;
            layoutParams.dr = this.dr;
            layoutParams.dd = this.dd;
            layoutParams.de = this.de;
            layoutParams.df = this.df;
            layoutParams.ds = this.ds;
            layoutParams.dF = this.dF;
            layoutParams.dG = this.dG;
            layoutParams.verticalWeight = this.verticalWeight;
            layoutParams.horizontalWeight = this.horizontalWeight;
            layoutParams.dw = this.dw;
            layoutParams.dv = this.dv;
            layoutParams.dH = this.dH;
            layoutParams.dI = this.dI;
            layoutParams.dx = this.ev;
            layoutParams.dy = this.ew;
            layoutParams.dB = this.ex;
            layoutParams.dC = this.ey;
            layoutParams.dz = this.ez;
            layoutParams.dA = this.eA;
            layoutParams.dD = this.eB;
            layoutParams.dE = this.eC;
            layoutParams.orientation = this.orientation;
            layoutParams.cT = this.cT;
            layoutParams.cR = this.cR;
            layoutParams.cS = this.cS;
            layoutParams.width = this.mWidth;
            layoutParams.height = this.mHeight;
            if (Build.VERSION.SDK_INT >= 17) {
                layoutParams.setMarginStart(this.ei);
                layoutParams.setMarginEnd(this.eh);
            }
            layoutParams.validate();
        }
    }

    public void a(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.ed.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraints.getChildAt(i);
            Constraints.LayoutParams layoutParams = (Constraints.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.ed.containsKey(Integer.valueOf(id))) {
                this.ed.put(Integer.valueOf(id), new C0004a());
            }
            C0004a c0004a = this.ed.get(Integer.valueOf(id));
            if (childAt instanceof ConstraintHelper) {
                c0004a.a((ConstraintHelper) childAt, id, layoutParams);
            }
            c0004a.a(id, layoutParams);
        }
    }

    void d(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.ed.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (this.ed.containsKey(Integer.valueOf(id))) {
                hashSet.remove(Integer.valueOf(id));
                C0004a c0004a = this.ed.get(Integer.valueOf(id));
                if (childAt instanceof Barrier) {
                    c0004a.eF = 1;
                }
                if (c0004a.eF != -1 && c0004a.eF == 1) {
                    Barrier barrier = (Barrier) childAt;
                    barrier.setId(id);
                    barrier.setType(c0004a.eE);
                    barrier.setAllowsGoneWidget(c0004a.eD);
                    if (c0004a.eG != null) {
                        barrier.setReferencedIds(c0004a.eG);
                    } else if (c0004a.eH != null) {
                        c0004a.eG = a(barrier, c0004a.eH);
                        barrier.setReferencedIds(c0004a.eG);
                    }
                }
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                c0004a.a(layoutParams);
                childAt.setLayoutParams(layoutParams);
                childAt.setVisibility(c0004a.visibility);
                if (Build.VERSION.SDK_INT >= 17) {
                    childAt.setAlpha(c0004a.alpha);
                    childAt.setRotation(c0004a.el);
                    childAt.setRotationX(c0004a.em);
                    childAt.setRotationY(c0004a.en);
                    childAt.setScaleX(c0004a.eo);
                    childAt.setScaleY(c0004a.ep);
                    if (!Float.isNaN(c0004a.eq)) {
                        childAt.setPivotX(c0004a.eq);
                    }
                    if (!Float.isNaN(c0004a.er)) {
                        childAt.setPivotY(c0004a.er);
                    }
                    childAt.setTranslationX(c0004a.es);
                    childAt.setTranslationY(c0004a.et);
                    if (Build.VERSION.SDK_INT >= 21) {
                        childAt.setTranslationZ(c0004a.eu);
                        if (c0004a.ej) {
                            childAt.setElevation(c0004a.ek);
                        }
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            C0004a c0004a2 = this.ed.get(num);
            if (c0004a2.eF != -1 && c0004a2.eF == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                if (c0004a2.eG != null) {
                    barrier2.setReferencedIds(c0004a2.eG);
                } else if (c0004a2.eH != null) {
                    c0004a2.eG = a(barrier2, c0004a2.eH);
                    barrier2.setReferencedIds(c0004a2.eG);
                }
                barrier2.setType(c0004a2.eE);
                ConstraintLayout.LayoutParams layoutParamsAx = constraintLayout.generateDefaultLayoutParams();
                barrier2.at();
                c0004a2.a(layoutParamsAx);
                constraintLayout.addView(barrier2, layoutParamsAx);
            }
            if (c0004a2.ef) {
                Guideline guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.LayoutParams layoutParamsAx2 = constraintLayout.generateDefaultLayoutParams();
                c0004a2.a(layoutParamsAx2);
                constraintLayout.addView(guideline, layoutParamsAx2);
            }
        }
    }

    public void i(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else {
                    switch (eventType) {
                        case 2:
                            String name = xml.getName();
                            C0004a c0004aB = b(context, Xml.asAttributeSet(xml));
                            if (name.equalsIgnoreCase("Guideline")) {
                                c0004aB.ef = true;
                            }
                            this.ed.put(Integer.valueOf(c0004aB.eg), c0004aB);
                            break;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    private static int a(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    private C0004a b(Context context, AttributeSet attributeSet) {
        C0004a c0004a = new C0004a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.C0005b.ConstraintSet);
        a(c0004a, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return c0004a;
    }

    private void a(C0004a c0004a, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            int i2 = ee.get(index);
            switch (i2) {
                case 1:
                    c0004a.dc = a(typedArray, index, c0004a.dc);
                    break;
                case 2:
                    c0004a.bottomMargin = typedArray.getDimensionPixelSize(index, c0004a.bottomMargin);
                    break;
                case 3:
                    c0004a.db = a(typedArray, index, c0004a.db);
                    break;
                case 4:
                    c0004a.da = a(typedArray, index, c0004a.da);
                    break;
                case 5:
                    c0004a.ds = typedArray.getString(index);
                    break;
                case 6:
                    c0004a.dF = typedArray.getDimensionPixelOffset(index, c0004a.dF);
                    break;
                case 7:
                    c0004a.dG = typedArray.getDimensionPixelOffset(index, c0004a.dG);
                    break;
                case 8:
                    c0004a.eh = typedArray.getDimensionPixelSize(index, c0004a.eh);
                    break;
                case 9:
                    c0004a.dj = a(typedArray, index, c0004a.dj);
                    break;
                case 10:
                    c0004a.di = a(typedArray, index, c0004a.di);
                    break;
                case 11:
                    c0004a.dn = typedArray.getDimensionPixelSize(index, c0004a.dn);
                    break;
                case 12:
                    c0004a.dp = typedArray.getDimensionPixelSize(index, c0004a.dp);
                    break;
                case 13:
                    c0004a.dk = typedArray.getDimensionPixelSize(index, c0004a.dk);
                    break;
                case 14:
                    c0004a.dm = typedArray.getDimensionPixelSize(index, c0004a.dm);
                    break;
                case 15:
                    c0004a.f1do = typedArray.getDimensionPixelSize(index, c0004a.f1do);
                    break;
                case 16:
                    c0004a.dl = typedArray.getDimensionPixelSize(index, c0004a.dl);
                    break;
                case 17:
                    c0004a.cR = typedArray.getDimensionPixelOffset(index, c0004a.cR);
                    break;
                case 18:
                    c0004a.cS = typedArray.getDimensionPixelOffset(index, c0004a.cS);
                    break;
                case 19:
                    c0004a.cT = typedArray.getFloat(index, c0004a.cT);
                    break;
                case 20:
                    c0004a.dq = typedArray.getFloat(index, c0004a.dq);
                    break;
                case 21:
                    c0004a.mHeight = typedArray.getLayoutDimension(index, c0004a.mHeight);
                    break;
                case 22:
                    c0004a.visibility = typedArray.getInt(index, c0004a.visibility);
                    c0004a.visibility = ec[c0004a.visibility];
                    break;
                case 23:
                    c0004a.mWidth = typedArray.getLayoutDimension(index, c0004a.mWidth);
                    break;
                case 24:
                    c0004a.leftMargin = typedArray.getDimensionPixelSize(index, c0004a.leftMargin);
                    break;
                case 25:
                    c0004a.cU = a(typedArray, index, c0004a.cU);
                    break;
                case 26:
                    c0004a.cV = a(typedArray, index, c0004a.cV);
                    break;
                case 27:
                    c0004a.orientation = typedArray.getInt(index, c0004a.orientation);
                    break;
                case 28:
                    c0004a.rightMargin = typedArray.getDimensionPixelSize(index, c0004a.rightMargin);
                    break;
                case 29:
                    c0004a.cW = a(typedArray, index, c0004a.cW);
                    break;
                case 30:
                    c0004a.cX = a(typedArray, index, c0004a.cX);
                    break;
                case 31:
                    c0004a.ei = typedArray.getDimensionPixelSize(index, c0004a.ei);
                    break;
                case 32:
                    c0004a.dg = a(typedArray, index, c0004a.dg);
                    break;
                case 33:
                    c0004a.dh = a(typedArray, index, c0004a.dh);
                    break;
                case 34:
                    c0004a.topMargin = typedArray.getDimensionPixelSize(index, c0004a.topMargin);
                    break;
                case 35:
                    c0004a.cZ = a(typedArray, index, c0004a.cZ);
                    break;
                case 36:
                    c0004a.cY = a(typedArray, index, c0004a.cY);
                    break;
                case 37:
                    c0004a.dr = typedArray.getFloat(index, c0004a.dr);
                    break;
                case 38:
                    c0004a.eg = typedArray.getResourceId(index, c0004a.eg);
                    break;
                case 39:
                    c0004a.horizontalWeight = typedArray.getFloat(index, c0004a.horizontalWeight);
                    break;
                case 40:
                    c0004a.verticalWeight = typedArray.getFloat(index, c0004a.verticalWeight);
                    break;
                case 41:
                    c0004a.dv = typedArray.getInt(index, c0004a.dv);
                    break;
                case 42:
                    c0004a.dw = typedArray.getInt(index, c0004a.dw);
                    break;
                case 43:
                    c0004a.alpha = typedArray.getFloat(index, c0004a.alpha);
                    break;
                case 44:
                    c0004a.ej = true;
                    c0004a.ek = typedArray.getDimension(index, c0004a.ek);
                    break;
                case 45:
                    c0004a.em = typedArray.getFloat(index, c0004a.em);
                    break;
                case 46:
                    c0004a.en = typedArray.getFloat(index, c0004a.en);
                    break;
                case 47:
                    c0004a.eo = typedArray.getFloat(index, c0004a.eo);
                    break;
                case 48:
                    c0004a.ep = typedArray.getFloat(index, c0004a.ep);
                    break;
                case 49:
                    c0004a.eq = typedArray.getFloat(index, c0004a.eq);
                    break;
                case 50:
                    c0004a.er = typedArray.getFloat(index, c0004a.er);
                    break;
                case 51:
                    c0004a.es = typedArray.getDimension(index, c0004a.es);
                    break;
                case 52:
                    c0004a.et = typedArray.getDimension(index, c0004a.et);
                    break;
                case 53:
                    c0004a.eu = typedArray.getDimension(index, c0004a.eu);
                    break;
                default:
                    switch (i2) {
                        case 60:
                            c0004a.el = typedArray.getFloat(index, c0004a.el);
                            break;
                        case 61:
                            c0004a.dd = a(typedArray, index, c0004a.dd);
                            break;
                        case 62:
                            c0004a.de = typedArray.getDimensionPixelSize(index, c0004a.de);
                            break;
                        case 63:
                            c0004a.df = typedArray.getFloat(index, c0004a.df);
                            break;
                        default:
                            switch (i2) {
                                case 69:
                                    c0004a.eB = typedArray.getFloat(index, 1.0f);
                                    break;
                                case 70:
                                    c0004a.eC = typedArray.getFloat(index, 1.0f);
                                    break;
                                case 71:
                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                    break;
                                case 72:
                                    c0004a.eE = typedArray.getInt(index, c0004a.eE);
                                    break;
                                case 73:
                                    c0004a.eH = typedArray.getString(index);
                                    break;
                                case 74:
                                    c0004a.eD = typedArray.getBoolean(index, c0004a.eD);
                                    break;
                                case 75:
                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + ee.get(index));
                                    break;
                                default:
                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + ee.get(index));
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
    }

    private int[] a(View view, String str) {
        int iIntValue;
        Object objB;
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            try {
                iIntValue = b.a.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objB = ((ConstraintLayout) view.getParent()).b(0, strTrim)) != null && (objB instanceof Integer)) {
                iIntValue = ((Integer) objB).intValue();
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }
}
