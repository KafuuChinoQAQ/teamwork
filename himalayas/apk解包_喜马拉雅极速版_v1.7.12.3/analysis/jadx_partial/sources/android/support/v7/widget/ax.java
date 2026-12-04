package android.support.v7.widget;

import android.R;
import android.app.SearchManager;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.widget.ResourceCursorAdapter;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
class ax extends ResourceCursorAdapter implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private final SearchableInfo apD;
    private final WeakHashMap<String, Drawable.ConstantState> apI;
    private final SearchView apS;
    private final SearchManager aqL;
    private final Context aqM;
    private final int aqN;
    private int aqO;
    private ColorStateList aqP;
    private int aqQ;
    private int aqR;
    private int aqS;
    private int aqT;
    private int aqU;
    private int aqV;
    private boolean mClosed;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("SuggestionsAdapter.java", ax.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "android.support.v7.widget.SuggestionsAdapter", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT);
    }

    @Override // android.support.v4.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    public ax(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.mClosed = false;
        this.aqO = 1;
        this.aqQ = -1;
        this.aqR = -1;
        this.aqS = -1;
        this.aqT = -1;
        this.aqU = -1;
        this.aqV = -1;
        this.aqL = (SearchManager) this.mContext.getSystemService("search");
        this.apS = searchView;
        this.apD = searchableInfo;
        this.aqN = searchView.getSuggestionCommitIconResId();
        this.aqM = context;
        this.apI = weakHashMap;
    }

    public void eR(int i) {
        this.aqO = i;
    }

    @Override // android.support.v4.widget.CursorAdapter, android.support.v4.widget.f.a
    public Cursor runQueryOnBackgroundThread(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        if (this.apS.getVisibility() != 0 || this.apS.getWindowVisibility() != 0) {
            return null;
        }
        try {
            Cursor cursorA = a(this.apD, string, 50);
            if (cursorA != null) {
                cursorA.getCount();
                return cursorA;
            }
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e);
        }
        return null;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        c(getCursor());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        c(getCursor());
    }

    private void c(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras == null || extras.getBoolean("in_progress")) {
        }
    }

    @Override // android.support.v4.widget.CursorAdapter, android.support.v4.widget.f.a
    public void changeCursor(Cursor cursor) {
        if (this.mClosed) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.changeCursor(cursor);
            if (cursor != null) {
                this.aqQ = cursor.getColumnIndex("suggest_text_1");
                this.aqR = cursor.getColumnIndex("suggest_text_2");
                this.aqS = cursor.getColumnIndex("suggest_text_2_url");
                this.aqT = cursor.getColumnIndex("suggest_icon_1");
                this.aqU = cursor.getColumnIndex("suggest_icon_2");
                this.aqV = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e);
        }
    }

    @Override // android.support.v4.widget.ResourceCursorAdapter, android.support.v4.widget.CursorAdapter
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewNewView = super.newView(context, cursor, viewGroup);
        viewNewView.setTag(new a(viewNewView));
        ((ImageView) viewNewView.findViewById(android.support.v7.a.a.f.edit_query)).setImageResource(this.aqN);
        return viewNewView;
    }

    private static final class a {
        public final TextView aqW;
        public final TextView aqX;
        public final ImageView aqY;
        public final ImageView aqZ;
        public final ImageView ara;

        public a(View view) {
            this.aqW = (TextView) view.findViewById(R.id.text1);
            this.aqX = (TextView) view.findViewById(R.id.text2);
            this.aqY = (ImageView) view.findViewById(R.id.icon1);
            this.aqZ = (ImageView) view.findViewById(R.id.icon2);
            this.ara = (ImageView) view.findViewById(android.support.v7.a.a.f.edit_query);
        }
    }

    @Override // android.support.v4.widget.CursorAdapter
    public void bindView(View view, Context context, Cursor cursor) {
        CharSequence charSequenceA;
        a aVar = (a) view.getTag();
        int i = this.aqV;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        if (aVar.aqW != null) {
            b(aVar.aqW, a(cursor, this.aqQ));
        }
        if (aVar.aqX != null) {
            String strA = a(cursor, this.aqS);
            if (strA != null) {
                charSequenceA = v(strA);
            } else {
                charSequenceA = a(cursor, this.aqR);
            }
            if (TextUtils.isEmpty(charSequenceA)) {
                if (aVar.aqW != null) {
                    aVar.aqW.setSingleLine(false);
                    aVar.aqW.setMaxLines(2);
                }
            } else if (aVar.aqW != null) {
                aVar.aqW.setSingleLine(true);
                aVar.aqW.setMaxLines(1);
            }
            b(aVar.aqX, charSequenceA);
        }
        if (aVar.aqY != null) {
            a(aVar.aqY, d(cursor), 4);
        }
        if (aVar.aqZ != null) {
            a(aVar.aqZ, e(cursor), 8);
        }
        int i3 = this.aqO;
        if (i3 == 2 || (i3 == 1 && (i2 & 1) != 0)) {
            aVar.ara.setVisibility(0);
            aVar.ara.setTag(aVar.aqW.getText());
            aVar.ara.setOnClickListener(this);
            return;
        }
        aVar.ara.setVisibility(8);
    }

    static final void a(ax axVar, View view, org.a.a.a aVar) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            axVar.apS.s((CharSequence) tag);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new ay(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private CharSequence v(CharSequence charSequence) {
        if (this.aqP == null) {
            TypedValue typedValue = new TypedValue();
            this.mContext.getTheme().resolveAttribute(android.support.v7.a.a.C0028a.textColorSearchUrl, typedValue, true);
            this.aqP = this.mContext.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.aqP, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    private void b(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    private Drawable d(Cursor cursor) {
        int i = this.aqT;
        if (i == -1) {
            return null;
        }
        Drawable drawableAm = am(cursor.getString(i));
        return drawableAm != null ? drawableAm : f(cursor);
    }

    private Drawable e(Cursor cursor) {
        int i = this.aqU;
        if (i == -1) {
            return null;
        }
        return am(cursor.getString(i));
    }

    private void a(ImageView imageView, Drawable drawable, int i) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    @Override // android.support.v4.widget.CursorAdapter, android.support.v4.widget.f.a
    public CharSequence convertToString(Cursor cursor) {
        String strA;
        String strA2;
        if (cursor == null) {
            return null;
        }
        String strA3 = a(cursor, "suggest_intent_query");
        if (strA3 != null) {
            return strA3;
        }
        if (this.apD.shouldRewriteQueryFromData() && (strA2 = a(cursor, "suggest_intent_data")) != null) {
            return strA2;
        }
        if (!this.apD.shouldRewriteQueryFromText() || (strA = a(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return strA;
    }

    @Override // android.support.v4.widget.CursorAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View viewNewView = newView(this.mContext, this.Ql, viewGroup);
            if (viewNewView != null) {
                ((a) viewNewView.getTag()).aqW.setText(e.toString());
            }
            return viewNewView;
        }
    }

    @Override // android.support.v4.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View viewNewDropDownView = newDropDownView(this.mContext, this.Ql, viewGroup);
            if (viewNewDropDownView != null) {
                ((a) viewNewDropDownView.getTag()).aqW.setText(e.toString());
            }
            return viewNewDropDownView;
        }
    }

    private Drawable am(String str) {
        if (str == null || str.isEmpty() || com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(str)) {
            return null;
        }
        try {
            int i = Integer.parseInt(str);
            String str2 = "android.resource://" + this.aqM.getPackageName() + "/" + i;
            Drawable drawableAn = an(str2);
            if (drawableAn != null) {
                return drawableAn;
            }
            Drawable drawableK = android.support.v4.content.a.k(this.aqM, i);
            a(str2, drawableK);
            return drawableK;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableAn2 = an(str);
            if (drawableAn2 != null) {
                return drawableAn2;
            }
            Drawable drawableH = h(Uri.parse(str));
            a(str, drawableH);
            return drawableH;
        }
    }

    private Drawable h(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return i(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.aqM.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e);
                }
                return drawableCreateFromStream;
            } catch (Throwable th) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e2) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e2);
                }
                throw th;
            }
        } catch (FileNotFoundException e3) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e3.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e3.getMessage());
        return null;
    }

    private Drawable an(String str) {
        Drawable.ConstantState constantState = this.apI.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    private void a(String str, Drawable drawable) {
        if (drawable != null) {
            this.apI.put(str, drawable.getConstantState());
        }
    }

    private Drawable f(Cursor cursor) {
        Drawable drawableB = b(this.apD.getSearchActivity());
        return drawableB != null ? drawableB : this.mContext.getPackageManager().getDefaultActivityIcon();
    }

    private Drawable b(ComponentName componentName) {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (this.apI.containsKey(strFlattenToShortString)) {
            Drawable.ConstantState constantState = this.apI.get(strFlattenToShortString);
            if (constantState == null) {
                return null;
            }
            return constantState.newDrawable(this.aqM.getResources());
        }
        Drawable activityIcon = getActivityIcon(componentName);
        this.apI.put(strFlattenToShortString, activityIcon != null ? activityIcon.getConstantState() : null);
        return activityIcon;
    }

    private Drawable getActivityIcon(ComponentName componentName) {
        PackageManager packageManager = this.mContext.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("SuggestionsAdapter", e.toString());
            return null;
        }
    }

    public static String a(Cursor cursor, String str) {
        return a(cursor, cursor.getColumnIndex(str));
    }

    private static String a(Cursor cursor, int i) {
        if (i == -1) {
            return null;
        }
        try {
            return cursor.getString(i);
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e);
            return null;
        }
    }

    Drawable i(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.mContext.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else if (size == 2) {
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            } else {
                throw new FileNotFoundException("More than two path segments: " + uri);
            }
            if (identifier == 0) {
                throw new FileNotFoundException("No resource found for: " + uri);
            }
            return resourcesForApplication.getDrawable(identifier);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    Cursor a(SearchableInfo searchableInfo, String str, int i) {
        String suggestAuthority;
        String[] strArr;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
            strArr = null;
        }
        if (i > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i));
        }
        return this.mContext.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr, null);
    }
}
