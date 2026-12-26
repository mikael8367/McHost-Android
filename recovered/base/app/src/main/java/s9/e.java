package s9;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f32082a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile c f32083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f32084c;

    public e(c cVar) {
        this.f32083b = cVar;
    }

    public final String toString() {
        Object objO = this.f32083b;
        if (objO == null) {
            objO = f0.o("<supplier that returned ", String.valueOf(this.f32084c), ">");
        }
        return f0.o("Suppliers.memoize(", objO.toString(), ")");
    }

    @Override // s9.c
    public final Object zza() {
        if (this.f32083b != null) {
            synchronized (this.f32082a) {
                try {
                    if (this.f32083b != null) {
                        Object objZza = this.f32083b.zza();
                        this.f32084c = objZza;
                        this.f32083b = null;
                        return objZza;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f32084c;
    }
}
