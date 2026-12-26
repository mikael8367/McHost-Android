package e7;

import android.content.Context;
import bf.x0;
import k7.i;
import k7.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements f7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uf.a f20759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final uf.a f20760c;

    public /* synthetic */ f(uf.a aVar, uf.a aVar2, int i4) {
        this.f20758a = i4;
        this.f20759b = aVar;
        this.f20760c = aVar2;
    }

    @Override // uf.a
    public final Object get() {
        switch (this.f20758a) {
            case 0:
                return new e((Context) ((d) this.f20759b).f20754b, (x0) ((d) this.f20760c).get());
            default:
                return new i(new kj.d(6), new kj.e(5), k7.a.f25474f, (k) this.f20759b.get(), this.f20760c);
        }
    }
}
