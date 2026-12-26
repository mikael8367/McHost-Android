package s9;

import java.io.Serializable;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Serializable, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient f f32078a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f32079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile transient boolean f32080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient Object f32081d;

    public d(c cVar) {
        this.f32079b = cVar;
    }

    public final String toString() {
        return f0.o("Suppliers.memoize(", (this.f32080c ? f0.o("<supplier that returned ", String.valueOf(this.f32081d), ">") : this.f32079b).toString(), ")");
    }

    @Override // s9.c
    public final Object zza() {
        if (!this.f32080c) {
            synchronized (this.f32078a) {
                try {
                    if (!this.f32080c) {
                        Object objZza = this.f32079b.zza();
                        this.f32081d = objZza;
                        this.f32080c = true;
                        return objZza;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f32081d;
    }
}
