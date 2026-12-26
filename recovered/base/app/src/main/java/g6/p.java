package g6;

import ea.z;
import ph.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f22093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f22094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ph.j f22095c;

    public p(ph.j jVar, z zVar) {
        this.f22093a = zVar;
        this.f22095c = jVar;
    }

    @Override // g6.n
    public final synchronized ph.j I() {
        ph.j jVar;
        try {
            if (this.f22094b) {
                throw new IllegalStateException("closed");
            }
            jVar = this.f22095c;
            if (jVar == null) {
                u uVar = ph.n.f30022a;
                kotlin.jvm.internal.m.c(null);
                uVar.l(null);
                throw null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return jVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f22094b = true;
        ph.j jVar = this.f22095c;
        if (jVar != null) {
            t6.e.a(jVar);
        }
    }

    @Override // g6.n
    public final z k() {
        return this.f22093a;
    }
}
