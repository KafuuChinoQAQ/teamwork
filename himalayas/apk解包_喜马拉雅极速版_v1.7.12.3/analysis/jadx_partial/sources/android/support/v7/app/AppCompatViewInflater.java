package android.support.v7.app;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.support.v4.view.t;
import android.support.v7.widget.AppCompatAutoCompleteTextView;
import android.support.v7.widget.AppCompatButton;
import android.support.v7.widget.AppCompatCheckBox;
import android.support.v7.widget.AppCompatCheckedTextView;
import android.support.v7.widget.AppCompatEditText;
import android.support.v7.widget.AppCompatImageButton;
import android.support.v7.widget.AppCompatImageView;
import android.support.v7.widget.AppCompatMultiAutoCompleteTextView;
import android.support.v7.widget.AppCompatRadioButton;
import android.support.v7.widget.AppCompatRatingBar;
import android.support.v7.widget.AppCompatSeekBar;
import android.support.v7.widget.AppCompatSpinner;
import android.support.v7.widget.AppCompatTextView;
import android.support.v7.widget.bb;
import android.util.AttributeSet;
import android.util.Log;
import android.view.InflateException;
import android.view.View;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatViewInflater {
    private final Object[] WB = new Object[2];
    private static final Class<?>[] Wx = {Context.class, AttributeSet.class};
    private static final int[] Wy = {R.attr.onClick};
    private static final String[] Wz = {"android.widget.", "android.view.", "android.webkit."};
    private static final Map<String, Constructor<? extends View>> WA = new android.support.v4.f.a();

    protected View a(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    final View a(View view, String str, Context context, AttributeSet attributeSet, boolean z, boolean z2, boolean z3, boolean z4) {
        View viewD;
        Context context2 = (!z || view == null) ? context : view.getContext();
        if (z2 || z3) {
            context2 = a(context2, attributeSet, z2, z3);
        }
        if (z4) {
            context2 = bb.aa(context2);
        }
        switch (str) {
            case "TextView":
                viewD = d(context2, attributeSet);
                c(viewD, str);
                break;
            case "ImageView":
                viewD = e(context2, attributeSet);
                c(viewD, str);
                break;
            case "Button":
                viewD = f(context2, attributeSet);
                c(viewD, str);
                break;
            case "EditText":
                viewD = g(context2, attributeSet);
                c(viewD, str);
                break;
            case "Spinner":
                viewD = h(context2, attributeSet);
                c(viewD, str);
                break;
            case "ImageButton":
                viewD = i(context2, attributeSet);
                c(viewD, str);
                break;
            case "CheckBox":
                viewD = j(context2, attributeSet);
                c(viewD, str);
                break;
            case "RadioButton":
                viewD = k(context2, attributeSet);
                c(viewD, str);
                break;
            case "CheckedTextView":
                viewD = l(context2, attributeSet);
                c(viewD, str);
                break;
            case "AutoCompleteTextView":
                viewD = m(context2, attributeSet);
                c(viewD, str);
                break;
            case "MultiAutoCompleteTextView":
                viewD = n(context2, attributeSet);
                c(viewD, str);
                break;
            case "RatingBar":
                viewD = o(context2, attributeSet);
                c(viewD, str);
                break;
            case "SeekBar":
                viewD = p(context2, attributeSet);
                c(viewD, str);
                break;
            default:
                viewD = a(context2, str, attributeSet);
                break;
        }
        if (viewD == null && context != context2) {
            viewD = b(context2, str, attributeSet);
        }
        if (viewD != null) {
            a(viewD, attributeSet);
        }
        return viewD;
    }

    protected AppCompatTextView d(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    protected AppCompatImageView e(Context context, AttributeSet attributeSet) {
        return new AppCompatImageView(context, attributeSet);
    }

    protected AppCompatButton f(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    protected AppCompatEditText g(Context context, AttributeSet attributeSet) {
        return new AppCompatEditText(context, attributeSet);
    }

    protected AppCompatSpinner h(Context context, AttributeSet attributeSet) {
        return new AppCompatSpinner(context, attributeSet);
    }

    protected AppCompatImageButton i(Context context, AttributeSet attributeSet) {
        return new AppCompatImageButton(context, attributeSet);
    }

    protected AppCompatCheckBox j(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    protected AppCompatRadioButton k(Context context, AttributeSet attributeSet) {
        return new AppCompatRadioButton(context, attributeSet);
    }

    protected AppCompatCheckedTextView l(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckedTextView(context, attributeSet);
    }

    protected AppCompatAutoCompleteTextView m(Context context, AttributeSet attributeSet) {
        return new AppCompatAutoCompleteTextView(context, attributeSet);
    }

    protected AppCompatMultiAutoCompleteTextView n(Context context, AttributeSet attributeSet) {
        return new AppCompatMultiAutoCompleteTextView(context, attributeSet);
    }

    protected AppCompatRatingBar o(Context context, AttributeSet attributeSet) {
        return new AppCompatRatingBar(context, attributeSet);
    }

    protected AppCompatSeekBar p(Context context, AttributeSet attributeSet) {
        return new AppCompatSeekBar(context, attributeSet);
    }

    private void c(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }

    private View b(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            this.WB[0] = context;
            this.WB[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return d(context, str, null);
            }
            for (int i = 0; i < Wz.length; i++) {
                View viewD = d(context, str, Wz[i]);
                if (viewD != null) {
                    return viewD;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr = this.WB;
            objArr[0] = null;
            objArr[1] = null;
        }
    }

    private void a(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if (context instanceof ContextWrapper) {
            if (Build.VERSION.SDK_INT < 15 || t.aI(view)) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Wy);
                String string = typedArrayObtainStyledAttributes.getString(0);
                if (string != null) {
                    view.setOnClickListener(new a(view, string));
                }
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    private View d(Context context, String str, String str2) throws InflateException, ClassNotFoundException {
        String str3;
        Constructor<? extends View> constructor = WA.get(str);
        if (constructor == null) {
            try {
                ClassLoader classLoader = context.getClassLoader();
                if (str2 != null) {
                    str3 = str2 + str;
                } else {
                    str3 = str;
                }
                constructor = classLoader.loadClass(str3).asSubclass(View.class).getConstructor(Wx);
                WA.put(str, constructor);
            } catch (Exception unused) {
                return null;
            }
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.WB);
    }

    private static Context a(Context context, AttributeSet attributeSet, boolean z, boolean z2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.v7.a.a.j.View, 0, 0);
        int resourceId = z ? typedArrayObtainStyledAttributes.getResourceId(android.support.v7.a.a.j.View_android_theme, 0) : 0;
        if (z2 && resourceId == 0 && (resourceId = typedArrayObtainStyledAttributes.getResourceId(android.support.v7.a.a.j.View_theme, 0)) != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != 0) {
            return ((context instanceof android.support.v7.view.d) && ((android.support.v7.view.d) context).kN() == resourceId) ? context : new android.support.v7.view.d(context, resourceId);
        }
        return context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class a implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        private final View WC;
        private final String WD;
        private Method WE;
        private Context WF;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AppCompatViewInflater.java", a.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "android.support.v7.app.AppCompatViewInflater$DeclaredOnClickListener", "android.view.View", "v", "", "void"), 379);
        }

        public a(View view, String str) {
            this.WC = view;
            this.WD = str;
        }

        static final void a(a aVar, View view, org.a.a.a aVar2) {
            if (aVar.WE == null) {
                aVar.q(aVar.WC.getContext(), aVar.WD);
            }
            try {
                aVar.WE.invoke(aVar.WF, view);
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
            } catch (InvocationTargetException e2) {
                throw new IllegalStateException("Could not execute method for android:onClick", e2);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new l(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        private void q(Context context, String str) {
            String str2;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.WD, View.class)) != null) {
                        this.WE = method;
                        this.WF = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            int id = this.WC.getId();
            if (id == -1) {
                str2 = "";
            } else {
                str2 = " with id '" + this.WC.getContext().getResources().getResourceEntryName(id) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.WD + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.WC.getClass() + str2);
        }
    }
}
