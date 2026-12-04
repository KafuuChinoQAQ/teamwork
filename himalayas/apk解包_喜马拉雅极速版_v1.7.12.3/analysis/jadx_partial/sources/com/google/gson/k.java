package com.google.gson;

import java.io.IOException;
import java.io.StringWriter;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public boolean yY() {
        return this instanceof h;
    }

    public boolean yZ() {
        return this instanceof n;
    }

    public boolean za() {
        return this instanceof q;
    }

    public boolean zb() {
        return this instanceof m;
    }

    public n zc() {
        if (yZ()) {
            return (n) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    public h zd() {
        if (yY()) {
            return (h) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    public q ze() {
        if (za()) {
            return (q) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    public boolean getAsBoolean() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    Boolean zf() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public Number yV() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String yW() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public double getAsDouble() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public long getAsLong() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public int getAsInt() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public BigDecimal yX() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            com.google.gson.d.c cVar = new com.google.gson.d.c(stringWriter);
            cVar.setLenient(true);
            com.google.gson.b.l.a(this, cVar);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
