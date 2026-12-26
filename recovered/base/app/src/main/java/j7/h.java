package j7;

import bf.x0;
import d7.s;
import java.util.concurrent.Executor;
import we.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements f7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final uf.a f24897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uf.a f24898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f24899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final uf.a f24900d;

    public h(uf.a aVar, uf.a aVar2, s sVar, uf.a aVar3) {
        this.f24897a = aVar;
        this.f24898b = aVar2;
        this.f24899c = sVar;
        this.f24900d = aVar3;
    }

    @Override // uf.a
    public final Object get() {
        return new m((Executor) this.f24897a.get(), (k7.d) this.f24898b.get(), (x0) this.f24899c.get(), (l7.c) this.f24900d.get());
    }
}
