package com.google.gson.b.a;

import com.google.gson.Gson;
import com.google.gson.t;
import com.google.gson.v;
import com.google.gson.w;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
public final class j extends v<Date> {
    public static final w aRM = new w() { // from class: com.google.gson.b.a.j.1
        @Override // com.google.gson.w
        public <T> v<T> a(Gson gson, com.google.gson.c.a<T> aVar) {
            if (aVar.getRawType() == Date.class) {
                return new j();
            }
            return null;
        }
    };
    private final DateFormat aSr = new SimpleDateFormat("MMM d, yyyy");

    @Override // com.google.gson.v
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public synchronized Date b(com.google.gson.d.a aVar) throws IOException {
        if (aVar.zw() == com.google.gson.d.b.NULL) {
            aVar.nextNull();
            return null;
        }
        try {
            return new Date(this.aSr.parse(aVar.nextString()).getTime());
        } catch (ParseException e) {
            throw new t(e);
        }
    }

    @Override // com.google.gson.v
    public synchronized void a(com.google.gson.d.c cVar, Date date) throws IOException {
        cVar.cc(date == null ? null : this.aSr.format((java.util.Date) date));
    }
}
