package s6;

import f6.m;
import p6.j;
import p6.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f32060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f32061b;

    public d(m mVar, j jVar) {
        this.f32060a = mVar;
        this.f32061b = jVar;
    }

    @Override // s6.f
    public final void a() {
        j jVar = this.f32061b;
        boolean z2 = jVar instanceof o;
        m mVar = this.f32060a;
        if (z2) {
            mVar.getClass();
        } else if (jVar instanceof p6.e) {
            mVar.getClass();
        }
    }
}
