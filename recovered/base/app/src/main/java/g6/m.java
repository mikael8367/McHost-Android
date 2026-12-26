package g6;

import ea.z;
import java.io.Closeable;
import ph.b0;
import ph.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f22086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ph.n f22087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Closeable f22089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b0 f22091f;

    public m(y yVar, ph.n nVar, String str, Closeable closeable) {
        this.f22086a = yVar;
        this.f22087b = nVar;
        this.f22088c = str;
        this.f22089d = closeable;
    }

    @Override // g6.n
    public final synchronized ph.j I() {
        if (this.f22090e) {
            throw new IllegalStateException("closed");
        }
        b0 b0Var = this.f22091f;
        if (b0Var != null) {
            return b0Var;
        }
        b0 b0VarC = ph.b.c(this.f22087b.l(this.f22086a));
        this.f22091f = b0VarC;
        return b0VarC;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            this.f22090e = true;
            b0 b0Var = this.f22091f;
            if (b0Var != null) {
                t6.e.a(b0Var);
            }
            Closeable closeable = this.f22089d;
            if (closeable != null) {
                t6.e.a(closeable);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // g6.n
    public final z k() {
        return null;
    }
}
