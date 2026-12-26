package l0;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 implements n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kg.e f26322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zg.d f26323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ug.b2 f26324c;

    public l0(ag.h hVar, kg.e eVar) {
        this.f26322a = eVar;
        this.f26323b = ug.e0.b(hVar);
    }

    @Override // l0.n1
    public final void a() {
        ug.b2 b2Var = this.f26324c;
        if (b2Var != null) {
            b2Var.o(new n0());
        }
        this.f26324c = null;
    }

    @Override // l0.n1
    public final void e() {
        ug.b2 b2Var = this.f26324c;
        if (b2Var != null) {
            b2Var.o(new n0());
        }
        this.f26324c = null;
    }

    @Override // l0.n1
    public final void g() {
        ug.b2 b2Var = this.f26324c;
        if (b2Var != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            b2Var.cancel(cancellationException);
        }
        this.f26324c = ug.e0.D(this.f26323b, null, null, this.f26322a, 3);
    }
}
