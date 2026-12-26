package vf;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements d, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kg.a f34460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f34461b;

    @Override // vf.d
    public final Object getValue() {
        if (this.f34461b == p.f34458a) {
            kg.a aVar = this.f34460a;
            kotlin.jvm.internal.m.c(aVar);
            this.f34461b = aVar.invoke();
            this.f34460a = null;
        }
        return this.f34461b;
    }

    public final String toString() {
        return this.f34461b != p.f34458a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
