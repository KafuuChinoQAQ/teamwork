package android.support.v4.widget;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.FilterQueryProvider;
import android.widget.Filterable;

/* JADX INFO: loaded from: classes.dex */
public abstract class CursorAdapter extends BaseAdapter implements f.a, Filterable {
    protected boolean Qj;
    protected boolean Qk;
    protected Cursor Ql;
    protected int Qm;
    protected a Qn;
    protected DataSetObserver Qo;
    protected f Qp;
    protected FilterQueryProvider Qq;
    protected Context mContext;

    public abstract void bindView(View view, Context context, Cursor cursor);

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    public abstract View newView(Context context, Cursor cursor, ViewGroup viewGroup);

    public CursorAdapter(Context context, Cursor cursor, boolean z) {
        a(context, cursor, z ? 1 : 2);
    }

    void a(Context context, Cursor cursor, int i) {
        if ((i & 1) == 1) {
            i |= 2;
            this.Qk = true;
        } else {
            this.Qk = false;
        }
        boolean z = cursor != null;
        this.Ql = cursor;
        this.Qj = z;
        this.mContext = context;
        this.Qm = z ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i & 2) == 2) {
            this.Qn = new a();
            this.Qo = new b();
        } else {
            this.Qn = null;
            this.Qo = null;
        }
        if (z) {
            a aVar = this.Qn;
            if (aVar != null) {
                cursor.registerContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.Qo;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    @Override // android.support.v4.widget.f.a
    public Cursor getCursor() {
        return this.Ql;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.Qj || (cursor = this.Ql) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.Qj || (cursor = this.Ql) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.Ql;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (this.Qj && (cursor = this.Ql) != null && cursor.moveToPosition(i)) {
            return this.Ql.getLong(this.Qm);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.Qj) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.Ql.moveToPosition(i)) {
            throw new IllegalStateException("couldn't move cursor to position " + i);
        }
        if (view == null) {
            view = newView(this.mContext, this.Ql, viewGroup);
        }
        bindView(view, this.mContext, this.Ql);
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.Qj) {
            return null;
        }
        this.Ql.moveToPosition(i);
        if (view == null) {
            view = newDropDownView(this.mContext, this.Ql, viewGroup);
        }
        bindView(view, this.mContext, this.Ql);
        return view;
    }

    public View newDropDownView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return newView(context, cursor, viewGroup);
    }

    @Override // android.support.v4.widget.f.a
    public void changeCursor(Cursor cursor) {
        Cursor cursorSwapCursor = swapCursor(cursor);
        if (cursorSwapCursor != null) {
            cursorSwapCursor.close();
        }
    }

    public Cursor swapCursor(Cursor cursor) {
        Cursor cursor2 = this.Ql;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            a aVar = this.Qn;
            if (aVar != null) {
                cursor2.unregisterContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.Qo;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.Ql = cursor;
        if (cursor != null) {
            a aVar2 = this.Qn;
            if (aVar2 != null) {
                cursor.registerContentObserver(aVar2);
            }
            DataSetObserver dataSetObserver2 = this.Qo;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.Qm = cursor.getColumnIndexOrThrow("_id");
            this.Qj = true;
            notifyDataSetChanged();
        } else {
            this.Qm = -1;
            this.Qj = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }

    @Override // android.support.v4.widget.f.a
    public CharSequence convertToString(Cursor cursor) {
        return cursor == null ? "" : cursor.toString();
    }

    @Override // android.support.v4.widget.f.a
    public Cursor runQueryOnBackgroundThread(CharSequence charSequence) {
        FilterQueryProvider filterQueryProvider = this.Qq;
        if (filterQueryProvider != null) {
            return filterQueryProvider.runQuery(charSequence);
        }
        return this.Ql;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.Qp == null) {
            this.Qp = new f(this);
        }
        return this.Qp;
    }

    protected void onContentChanged() {
        Cursor cursor;
        if (!this.Qk || (cursor = this.Ql) == null || cursor.isClosed()) {
            return;
        }
        this.Qj = this.Ql.requery();
    }

    private class a extends ContentObserver {
        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            CursorAdapter.this.onContentChanged();
        }
    }

    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CursorAdapter cursorAdapter = CursorAdapter.this;
            cursorAdapter.Qj = true;
            cursorAdapter.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            CursorAdapter cursorAdapter = CursorAdapter.this;
            cursorAdapter.Qj = false;
            cursorAdapter.notifyDataSetInvalidated();
        }
    }
}
