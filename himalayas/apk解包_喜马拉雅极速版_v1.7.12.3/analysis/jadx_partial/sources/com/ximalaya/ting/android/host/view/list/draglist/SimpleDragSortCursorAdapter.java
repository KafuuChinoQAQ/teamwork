package com.ximalaya.ting.android.host.view.list.draglist;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class SimpleDragSortCursorAdapter extends ResourceDragSortCursorAdapter {
    protected int[] RS;
    protected int[] RT;
    private int RU;
    String[] RX;
    private a cAC;
    private b cAD;

    public interface a {
        CharSequence convertToString(Cursor cursor);
    }

    public interface b {
        boolean setViewValue(View view, Cursor cursor, int i);
    }

    @Override // android.support.v4.widget.CursorAdapter
    public void bindView(View view, Context context, Cursor cursor) {
        b bVar = this.cAD;
        int[] iArr = this.RT;
        int length = iArr.length;
        int[] iArr2 = this.RS;
        for (int i = 0; i < length; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                if (bVar != null ? bVar.setViewValue(viewFindViewById, cursor, iArr2[i]) : false) {
                    continue;
                } else {
                    String string = cursor.getString(iArr2[i]);
                    if (string == null) {
                        string = "";
                    }
                    if (viewFindViewById instanceof TextView) {
                        setViewText((TextView) viewFindViewById, string);
                    } else if (viewFindViewById instanceof ImageView) {
                        setViewImage((ImageView) viewFindViewById, string);
                    } else {
                        throw new IllegalStateException(viewFindViewById.getClass().getName() + " is not a  view that can be bounds by this SimpleCursorAdapter");
                    }
                }
            }
        }
    }

    public void setViewImage(ImageView imageView, String str) {
        try {
            imageView.setImageResource(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            imageView.setImageURI(Uri.parse(str));
        }
    }

    public void setViewText(TextView textView, String str) {
        textView.setText(str);
    }

    @Override // android.support.v4.widget.CursorAdapter, android.support.v4.widget.f.a
    public CharSequence convertToString(Cursor cursor) {
        a aVar = this.cAC;
        if (aVar != null) {
            return aVar.convertToString(cursor);
        }
        int i = this.RU;
        if (i > -1) {
            return cursor.getString(i);
        }
        return super.convertToString(cursor);
    }

    private void a(Cursor cursor, String[] strArr) {
        if (cursor != null) {
            int length = strArr.length;
            int[] iArr = this.RS;
            if (iArr == null || iArr.length != length) {
                this.RS = new int[length];
            }
            for (int i = 0; i < length; i++) {
                this.RS[i] = cursor.getColumnIndexOrThrow(strArr[i]);
            }
            return;
        }
        this.RS = null;
    }

    @Override // com.ximalaya.ting.android.host.view.list.draglist.DragSortCursorAdapter, android.support.v4.widget.CursorAdapter
    public Cursor swapCursor(Cursor cursor) {
        a(cursor, this.RX);
        return super.swapCursor(cursor);
    }
}
