package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class JsValue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JsContext f3592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IX5JsValue f3593b;

    private static class a implements IX5JsValue.JsValueFactory {
        private a() {
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue.JsValueFactory
        public String getJsValueClassName() {
            return JsValue.class.getName();
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue.JsValueFactory
        public IX5JsValue unwrap(Object obj) {
            if (obj == null || !(obj instanceof JsValue)) {
                return null;
            }
            return ((JsValue) obj).f3593b;
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue.JsValueFactory
        public Object wrap(IX5JsValue iX5JsValue) {
            JsContext jsContextCurrent;
            if (iX5JsValue == null || (jsContextCurrent = JsContext.current()) == null) {
                return null;
            }
            return new JsValue(jsContextCurrent, iX5JsValue);
        }
    }

    protected JsValue(JsContext jsContext, IX5JsValue iX5JsValue) {
        this.f3592a = jsContext;
        this.f3593b = iX5JsValue;
    }

    protected static IX5JsValue.JsValueFactory a() {
        return new a();
    }

    private JsValue a(IX5JsValue iX5JsValue) {
        if (iX5JsValue == null) {
            return null;
        }
        return new JsValue(this.f3592a, iX5JsValue);
    }

    public JsValue call(Object... objArr) {
        return a(this.f3593b.call(objArr));
    }

    public JsValue construct(Object... objArr) {
        return a(this.f3593b.construct(objArr));
    }

    public JsContext context() {
        return this.f3592a;
    }

    public boolean isArray() {
        return this.f3593b.isArray();
    }

    public boolean isArrayBufferOrArrayBufferView() {
        return this.f3593b.isArrayBufferOrArrayBufferView();
    }

    public boolean isBoolean() {
        return this.f3593b.isBoolean();
    }

    public boolean isFunction() {
        return this.f3593b.isFunction();
    }

    public boolean isInteger() {
        return this.f3593b.isInteger();
    }

    public boolean isJavascriptInterface() {
        return this.f3593b.isJavascriptInterface();
    }

    public boolean isNull() {
        return this.f3593b.isNull();
    }

    public boolean isNumber() {
        return this.f3593b.isNumber();
    }

    public boolean isObject() {
        return this.f3593b.isObject();
    }

    public boolean isPromise() {
        return this.f3593b.isPromise();
    }

    public boolean isString() {
        return this.f3593b.isString();
    }

    public boolean isUndefined() {
        return this.f3593b.isUndefined();
    }

    public void reject(Object obj) {
        this.f3593b.resolveOrReject(obj, false);
    }

    public void resolve(Object obj) {
        this.f3593b.resolveOrReject(obj, true);
    }

    public boolean toBoolean() {
        return this.f3593b.toBoolean();
    }

    public ByteBuffer toByteBuffer() {
        return this.f3593b.toByteBuffer();
    }

    public int toInteger() {
        return this.f3593b.toInteger();
    }

    public Object toJavascriptInterface() {
        return this.f3593b.toJavascriptInterface();
    }

    public Number toNumber() {
        return this.f3593b.toNumber();
    }

    public <T> T toObject(Class<T> cls) {
        return (T) this.f3593b.toObject(cls);
    }

    public String toString() {
        return this.f3593b.toString();
    }
}
