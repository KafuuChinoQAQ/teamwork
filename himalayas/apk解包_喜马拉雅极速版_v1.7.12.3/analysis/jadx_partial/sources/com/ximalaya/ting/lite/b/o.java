package com.ximalaya.ting.lite.b;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.host.model.search.SearchHotWord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class o {
    private static List<SearchHotWord> dFs;
    private static volatile o dFt;
    private a dFu;

    public interface a {
        void auW();
    }

    public static o aBo() {
        if (dFt == null) {
            synchronized (o.class) {
                if (dFt == null) {
                    dFt = new o();
                }
            }
        }
        return dFt;
    }

    private o() {
    }

    public void fX(Context context) {
        if (com.ximalaya.ting.android.host.util.a.l.c(dFs)) {
            String string = com.ximalaya.ting.android.opensdk.util.m.fr(context).getString("search_history_word");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            try {
                dFs = (List) new Gson().fromJson(string, new com.google.gson.c.a<List<SearchHotWord>>() { // from class: com.ximalaya.ting.lite.b.o.1
                }.getType());
            } catch (Exception e) {
                com.ximalaya.ting.android.xmutil.d.e(e);
            }
        }
    }

    public void fY(final Context context) {
        if (com.ximalaya.ting.android.host.util.a.l.c(dFs)) {
            return;
        }
        new com.ximalaya.ting.android.opensdk.util.a().a(dFs, new com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a<String>() { // from class: com.ximalaya.ting.lite.b.o.2
            @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
            /* JADX INFO: renamed from: fm, reason: merged with bridge method [inline-methods] */
            public void bg(String str) {
                com.ximalaya.ting.android.opensdk.util.m.fr(context).av("search_history_word", str);
            }

            @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
            public void j(Exception exc) {
                com.ximalaya.ting.android.xmutil.d.e(exc);
            }
        });
    }

    public void nS(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (dFs == null) {
            dFs = new ArrayList();
        }
        if (!dFs.isEmpty()) {
            Iterator<SearchHotWord> it = dFs.iterator();
            while (it.hasNext()) {
                SearchHotWord next = it.next();
                if (next != null && TextUtils.equals(next.getSearchWord(), str)) {
                    it.remove();
                    break;
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            SearchHotWord searchHotWord = new SearchHotWord();
            searchHotWord.setSearchWord(str);
            dFs.add(0, searchHotWord);
        }
        a aVar = this.dFu;
        if (aVar != null) {
            aVar.auW();
        }
    }

    public void fZ(Context context) {
        if (!com.ximalaya.ting.android.host.util.a.l.c(dFs)) {
            dFs.clear();
        }
        com.ximalaya.ting.android.opensdk.util.m.fr(context).av("search_history_word", "");
    }

    public List<SearchHotWord> aBp() {
        if (dFs == null) {
            dFs = new ArrayList();
        }
        return dFs;
    }

    public void a(a aVar) {
        this.dFu = aVar;
    }
}
