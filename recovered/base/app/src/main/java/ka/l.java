package ka;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile j f25525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f25526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f25527c;

    @Override // ka.j
    public final Object get() {
        if (!this.f25526b) {
            synchronized (this) {
                try {
                    if (!this.f25526b) {
                        j jVar = this.f25525a;
                        Objects.requireNonNull(jVar);
                        Object obj = jVar.get();
                        this.f25527c = obj;
                        this.f25526b = true;
                        this.f25525a = null;
                        return obj;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f25527c;
    }

    public final String toString() {
        Object objH = this.f25525a;
        if (objH == null) {
            String strValueOf = String.valueOf(this.f25527c);
            objH = a4.a.h("<supplier that returned ", strValueOf, strValueOf.length() + 25, ">");
        }
        String strValueOf2 = String.valueOf(objH);
        return a4.a.h("Suppliers.memoize(", strValueOf2, strValueOf2.length() + 19, ")");
    }
}
