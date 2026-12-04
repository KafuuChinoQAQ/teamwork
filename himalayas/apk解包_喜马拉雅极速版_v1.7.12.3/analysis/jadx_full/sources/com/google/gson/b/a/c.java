package com.google.gson.b.a;

import com.google.gson.Gson;
import com.google.gson.t;
import com.google.gson.v;
import com.google.gson.w;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class c extends v<Date> {
    public static final w aRM = new w() { // from class: com.google.gson.b.a.c.1
        @Override // com.google.gson.w
        public <T> v<T> a(Gson gson, com.google.gson.c.a<T> aVar) {
            if (aVar.getRawType() == Date.class) {
                return new c();
            }
            return null;
        }
    };
    private final List<DateFormat> aQm = new ArrayList();

    public c() {
        this.aQm.add(DateFormat.getDateTimeInstance(2, 2, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.aQm.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (com.google.gson.b.e.zr()) {
            this.aQm.add(com.google.gson.b.j.bd(2, 2));
        }
    }

    @Override // com.google.gson.v
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Date b(com.google.gson.d.a aVar) throws IOException {
        if (aVar.zw() == com.google.gson.d.b.NULL) {
            aVar.nextNull();
            return null;
        }
        return bS(aVar.nextString());
    }

    private synchronized Date bS(String str) {
        Iterator<DateFormat> it = this.aQm.iterator();
        while (it.hasNext()) {
            try {
                return it.next().parse(str);
            } catch (ParseException unused) {
            }
        }
        try {
            return com.google.gson.b.a.a.a.parse(str, new ParsePosition(0));
        } catch (ParseException e) {
            throw new t(str, e);
        }
    }

    @Override // com.google.gson.v
    public synchronized void a(com.google.gson.d.c cVar, Date date) throws IOException {
        try {
            if (date == null) {
                cVar.zH();
            } else {
                cVar.cc(this.aQm.get(0).format(date));
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
