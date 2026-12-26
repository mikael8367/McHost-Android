package i7;

import bf.x0;
import d7.s;
import e7.e;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements f7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final uf.a f23678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uf.a f23679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f23680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final uf.a f23681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final uf.a f23682e;

    public c(uf.a aVar, uf.a aVar2, s sVar, uf.a aVar3, uf.a aVar4) {
        this.f23678a = aVar;
        this.f23679b = aVar2;
        this.f23680c = sVar;
        this.f23681d = aVar3;
        this.f23682e = aVar4;
    }

    @Override // uf.a
    public final Object get() {
        return new b((Executor) this.f23678a.get(), (e) this.f23679b.get(), (x0) this.f23680c.get(), (k7.d) this.f23681d.get(), (l7.c) this.f23682e.get());
    }
}
