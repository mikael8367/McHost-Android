package d0;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f19012b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i4, long j) {
        super(1);
        this.f19011a = i4;
        this.f19012b = j;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f19011a) {
            case 0:
                a1.c cVar = (a1.c) obj;
                float fD = c1.f.d(cVar.f40a.f()) / 2.0f;
                d1.f fVarQ = f0.y0.q(cVar, fD);
                int i4 = Build.VERSION.SDK_INT;
                long j = this.f19012b;
                return cVar.a(new d(fD, fVarQ, new d1.m(j, 5, i4 >= 29 ? d1.o.f19336a.a(j, 5) : new PorterDuffColorFilter(d1.h0.u(j), d1.h0.w(5))), 0));
            default:
                ((y1.j) obj).d(f0.l0.f21387c, new f0.k0(r0.f19186a, this.f19012b, 2, true));
                return vf.r.f34459a;
        }
    }
}
