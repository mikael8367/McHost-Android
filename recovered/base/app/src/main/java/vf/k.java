package vf;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements d, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kg.a f34452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f34453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f34454c;

    public k(kg.a initializer) {
        kotlin.jvm.internal.m.f(initializer, "initializer");
        this.f34452a = initializer;
        this.f34453b = p.f34458a;
        this.f34454c = this;
    }

    public final boolean a() {
        return this.f34453b != p.f34458a;
    }

    @Override // vf.d
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.f34453b;
        p pVar = p.f34458a;
        if (obj != pVar) {
            return obj;
        }
        synchronized (this.f34454c) {
            objInvoke = this.f34453b;
            if (objInvoke == pVar) {
                kg.a aVar = this.f34452a;
                kotlin.jvm.internal.m.c(aVar);
                objInvoke = aVar.invoke();
                this.f34453b = objInvoke;
                this.f34452a = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
