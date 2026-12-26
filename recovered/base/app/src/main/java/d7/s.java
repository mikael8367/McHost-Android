package d7;

import android.content.Context;
import bf.x0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s implements f7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uf.a f19479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final uf.a f19480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f7.b f19481d;

    public /* synthetic */ s(uf.a aVar, uf.a aVar2, f7.b bVar, int i4) {
        this.f19478a = i4;
        this.f19479b = aVar;
        this.f19480c = aVar2;
        this.f19481d = bVar;
    }

    @Override // uf.a
    public final Object get() {
        switch (this.f19478a) {
            case 0:
                return new r(new kj.d(6), new kj.e(5), (i7.d) ((i7.c) this.f19479b).get(), (com.google.android.gms.internal.consent_sdk.d) ((j7.g) this.f19480c).get(), (we.m) ((j7.h) this.f19481d).get());
            default:
                return new x0(10, (Context) this.f19479b.get(), (k7.d) this.f19480c.get(), (j7.a) ((o) this.f19481d).get());
        }
    }
}
