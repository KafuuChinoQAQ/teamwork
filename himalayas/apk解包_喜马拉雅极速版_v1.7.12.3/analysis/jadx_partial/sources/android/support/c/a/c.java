package android.support.c.a;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class c extends h implements android.support.c.a.b {
    private Context mContext;
    private a tT;
    private ArgbEvaluator tU;
    private Animator.AnimatorListener tV;
    private ArrayList<Object> tW;
    final Drawable.Callback tX;

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ ColorFilter getColorFilter() {
        return super.getColorFilter();
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    c() {
        this(null, null, null);
    }

    private c(Context context) {
        this(context, null, null);
    }

    private c(Context context, a aVar, Resources resources) {
        this.tU = null;
        this.tV = null;
        this.tW = null;
        this.tX = new Drawable.Callback() { // from class: android.support.c.a.c.1
            @Override // android.graphics.drawable.Drawable.Callback
            public void invalidateDrawable(Drawable drawable) {
                c.this.invalidateSelf();
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
                c.this.scheduleSelf(runnable, j);
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
                c.this.unscheduleSelf(runnable);
            }
        };
        this.mContext = context;
        if (aVar != null) {
            this.tT = aVar;
        } else {
            this.tT = new a(context, aVar, this.tX, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (this.uj != null) {
            this.uj.mutate();
        }
        return this;
    }

    public static c a(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        c cVar = new c(context);
        cVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return cVar;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.uj == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new b(this.uj.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        if (this.uj != null) {
            return this.uj.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.tT.tZ;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.uj != null) {
            this.uj.draw(canvas);
            return;
        }
        this.tT.ua.draw(canvas);
        if (this.tT.ub.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        if (this.uj != null) {
            this.uj.setBounds(rect);
        } else {
            this.tT.ua.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        if (this.uj != null) {
            return this.uj.setState(iArr);
        }
        return this.tT.ua.setState(iArr);
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        if (this.uj != null) {
            return this.uj.setLevel(i);
        }
        return this.tT.ua.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        if (this.uj != null) {
            return android.support.v4.a.a.a.g(this.uj);
        }
        return this.tT.ua.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.uj != null) {
            this.uj.setAlpha(i);
        } else {
            this.tT.ua.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.uj != null) {
            this.uj.setColorFilter(colorFilter);
        } else {
            this.tT.ua.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.v4.a.a.e
    public void setTint(int i) {
        if (this.uj != null) {
            android.support.v4.a.a.a.a(this.uj, i);
        } else {
            this.tT.ua.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.v4.a.a.e
    public void setTintList(ColorStateList colorStateList) {
        if (this.uj != null) {
            android.support.v4.a.a.a.a(this.uj, colorStateList);
        } else {
            this.tT.ua.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.v4.a.a.e
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.uj != null) {
            android.support.v4.a.a.a.a(this.uj, mode);
        } else {
            this.tT.ua.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (this.uj != null) {
            return this.uj.setVisible(z, z2);
        }
        this.tT.ua.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (this.uj != null) {
            return this.uj.isStateful();
        }
        return this.tT.ua.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.uj != null) {
            return this.uj.getOpacity();
        }
        return this.tT.ua.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.uj != null) {
            return this.uj.getIntrinsicWidth();
        }
        return this.tT.ua.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.uj != null) {
            return this.uj.getIntrinsicHeight();
        }
        return this.tT.ua.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        if (this.uj != null) {
            return android.support.v4.a.a.a.f(this.uj);
        }
        return this.tT.ua.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if (this.uj != null) {
            android.support.v4.a.a.a.a(this.uj, z);
        } else {
            this.tT.ua.setAutoMirrored(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (this.uj != null) {
            android.support.v4.a.a.a.a(this.uj, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayA = android.support.v4.content.a.c.a(resources, theme, attributeSet, android.support.c.a.a.tL);
                    int resourceId = typedArrayA.getResourceId(0, 0);
                    if (resourceId != 0) {
                        i iVarA = i.a(resources, resourceId, theme);
                        iVarA.E(false);
                        iVarA.setCallback(this.tX);
                        if (this.tT.ua != null) {
                            this.tT.ua.setCallback(null);
                        }
                        this.tT.ua = iVarA;
                    }
                    typedArrayA.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, android.support.c.a.a.tM);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.mContext;
                        if (context != null) {
                            a(string, e.loadAnimator(context, resourceId2));
                        } else {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.tT.ea();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // android.support.c.a.h, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        if (this.uj != null) {
            android.support.v4.a.a.a.a(this.uj, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        if (this.uj != null) {
            return android.support.v4.a.a.a.h(this.uj);
        }
        return false;
    }

    private static class b extends Drawable.ConstantState {
        private final Drawable.ConstantState ue;

        public b(Drawable.ConstantState constantState) {
            this.ue = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            c cVar = new c();
            cVar.uj = this.ue.newDrawable();
            cVar.uj.setCallback(cVar.tX);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            c cVar = new c();
            cVar.uj = this.ue.newDrawable(resources);
            cVar.uj.setCallback(cVar.tX);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            c cVar = new c();
            cVar.uj = this.ue.newDrawable(resources, theme);
            cVar.uj.setCallback(cVar.tX);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.ue.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.ue.getChangingConfigurations();
        }
    }

    private static class a extends Drawable.ConstantState {
        int tZ;
        i ua;
        AnimatorSet ub;
        private ArrayList<Animator> uc;
        android.support.v4.f.a<Animator, String> ud;

        public a(Context context, a aVar, Drawable.Callback callback, Resources resources) {
            if (aVar != null) {
                this.tZ = aVar.tZ;
                i iVar = aVar.ua;
                if (iVar != null) {
                    Drawable.ConstantState constantState = iVar.getConstantState();
                    if (resources != null) {
                        this.ua = (i) constantState.newDrawable(resources);
                    } else {
                        this.ua = (i) constantState.newDrawable();
                    }
                    this.ua = (i) this.ua.mutate();
                    this.ua.setCallback(callback);
                    this.ua.setBounds(aVar.ua.getBounds());
                    this.ua.E(false);
                }
                ArrayList<Animator> arrayList = aVar.uc;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.uc = new ArrayList<>(size);
                    this.ud = new android.support.v4.f.a<>(size);
                    for (int i = 0; i < size; i++) {
                        Animator animator = aVar.uc.get(i);
                        Animator animatorClone = animator.clone();
                        String str = aVar.ud.get(animator);
                        animatorClone.setTarget(this.ua.U(str));
                        this.uc.add(animatorClone);
                        this.ud.put(animatorClone, str);
                    }
                    ea();
                }
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.tZ;
        }

        public void ea() {
            if (this.ub == null) {
                this.ub = new AnimatorSet();
            }
            this.ub.playTogether(this.uc);
        }
    }

    private void a(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i = 0; i < childAnimations.size(); i++) {
                a(childAnimations.get(i));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if ("fillColor".equals(propertyName) || "strokeColor".equals(propertyName)) {
                if (this.tU == null) {
                    this.tU = new ArgbEvaluator();
                }
                objectAnimator.setEvaluator(this.tU);
            }
        }
    }

    private void a(String str, Animator animator) {
        animator.setTarget(this.tT.ua.U(str));
        if (Build.VERSION.SDK_INT < 21) {
            a(animator);
        }
        if (this.tT.uc == null) {
            this.tT.uc = new ArrayList();
            this.tT.ud = new android.support.v4.f.a<>();
        }
        this.tT.uc.add(animator);
        this.tT.ud.put(animator, str);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        if (this.uj != null) {
            return ((AnimatedVectorDrawable) this.uj).isRunning();
        }
        return this.tT.ub.isRunning();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.uj != null) {
            ((AnimatedVectorDrawable) this.uj).start();
        } else {
            if (this.tT.ub.isStarted()) {
                return;
            }
            this.tT.ub.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.uj != null) {
            ((AnimatedVectorDrawable) this.uj).stop();
        } else {
            this.tT.ub.end();
        }
    }
}
