package ka;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements j, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f25522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile transient boolean f25523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient Object f25524c;

    public k(j jVar) {
        jVar.getClass();
        this.f25522a = jVar;
    }

    @Override // ka.j
    public final Object get() {
        if (!this.f25523b) {
            synchronized (this) {
                try {
                    if (!this.f25523b) {
                        Object obj = this.f25522a.get();
                        this.f25524c = obj;
                        this.f25523b = true;
                        return obj;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f25524c;
    }

    public final String toString() {
        Object objH;
        if (this.f25523b) {
            String strValueOf = String.valueOf(this.f25524c);
            objH = a4.a.h("<supplier that returned ", strValueOf, strValueOf.length() + 25, ">");
        } else {
            objH = this.f25522a;
        }
        String strValueOf2 = String.valueOf(objH);
        return a4.a.h("Suppliers.memoize(", strValueOf2, strValueOf2.length() + 19, ")");
    }
}
