package com.google.gson;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public final class q extends k {
    private static final Class<?>[] aQE = {Integer.TYPE, Long.TYPE, Short.TYPE, Float.TYPE, Double.TYPE, Byte.TYPE, Boolean.TYPE, Character.TYPE, Integer.class, Long.class, Short.class, Float.class, Double.class, Byte.class, Boolean.class, Character.class};
    private Object value;

    public q(Boolean bool) {
        setValue(bool);
    }

    public q(Number number) {
        setValue(number);
    }

    public q(String str) {
        setValue(str);
    }

    q(Object obj) {
        setValue(obj);
    }

    void setValue(Object obj) {
        if (obj instanceof Character) {
            this.value = String.valueOf(((Character) obj).charValue());
        } else {
            com.google.gson.b.a.bh((obj instanceof Number) || aL(obj));
            this.value = obj;
        }
    }

    public boolean isBoolean() {
        return this.value instanceof Boolean;
    }

    @Override // com.google.gson.k
    Boolean zf() {
        return (Boolean) this.value;
    }

    @Override // com.google.gson.k
    public boolean getAsBoolean() {
        if (isBoolean()) {
            return zf().booleanValue();
        }
        return Boolean.parseBoolean(yW());
    }

    public boolean isNumber() {
        return this.value instanceof Number;
    }

    @Override // com.google.gson.k
    public Number yV() {
        Object obj = this.value;
        return obj instanceof String ? new com.google.gson.b.g((String) obj) : (Number) obj;
    }

    public boolean isString() {
        return this.value instanceof String;
    }

    @Override // com.google.gson.k
    public String yW() {
        if (isNumber()) {
            return yV().toString();
        }
        if (isBoolean()) {
            return zf().toString();
        }
        return (String) this.value;
    }

    @Override // com.google.gson.k
    public double getAsDouble() {
        return isNumber() ? yV().doubleValue() : Double.parseDouble(yW());
    }

    @Override // com.google.gson.k
    public BigDecimal yX() {
        Object obj = this.value;
        return obj instanceof BigDecimal ? (BigDecimal) obj : new BigDecimal(obj.toString());
    }

    @Override // com.google.gson.k
    public long getAsLong() {
        return isNumber() ? yV().longValue() : Long.parseLong(yW());
    }

    @Override // com.google.gson.k
    public int getAsInt() {
        return isNumber() ? yV().intValue() : Integer.parseInt(yW());
    }

    private static boolean aL(Object obj) {
        if (obj instanceof String) {
            return true;
        }
        Class<?> cls = obj.getClass();
        for (Class<?> cls2 : aQE) {
            if (cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.value == null) {
            return 31;
        }
        if (a(this)) {
            long jLongValue = yV().longValue();
            return (int) ((jLongValue >>> 32) ^ jLongValue);
        }
        Object obj = this.value;
        if (obj instanceof Number) {
            long jDoubleToLongBits = Double.doubleToLongBits(yV().doubleValue());
            return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
        }
        return obj.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        if (this.value == null) {
            return qVar.value == null;
        }
        if (a(this) && a(qVar)) {
            return yV().longValue() == qVar.yV().longValue();
        }
        if ((this.value instanceof Number) && (qVar.value instanceof Number)) {
            double dDoubleValue = yV().doubleValue();
            double dDoubleValue2 = qVar.yV().doubleValue();
            if (dDoubleValue != dDoubleValue2) {
                return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
            }
            return true;
        }
        return this.value.equals(qVar.value);
    }

    private static boolean a(q qVar) {
        Object obj = qVar.value;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }
}
