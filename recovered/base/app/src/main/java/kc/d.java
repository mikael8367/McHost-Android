package kc;

import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import ra.e;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements sf.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final nc.b f25907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final nc.b f25908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final nc.b f25909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final nc.b f25910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final nc.a f25911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final nc.a f25912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final nc.a f25913g;

    public d(nc.b bVar, nc.b bVar2, nc.b bVar3, nc.b bVar4, nc.a aVar, nc.a aVar2, nc.a aVar3) {
        this.f25907a = bVar;
        this.f25908b = bVar2;
        this.f25909c = bVar3;
        this.f25910d = bVar4;
        this.f25911e = aVar;
        this.f25912f = aVar2;
        this.f25913g = aVar3;
    }

    @Override // uf.a
    public final Object get() {
        return new b((e) this.f25907a.get(), (bc.b) this.f25908b.get(), (cc.d) this.f25909c.get(), (bc.b) this.f25910d.get(), (RemoteConfigManager) this.f25911e.get(), (mc.a) this.f25912f.get(), (SessionManager) this.f25913g.get());
    }
}
