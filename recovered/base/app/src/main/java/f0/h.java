package f0;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f21318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a2.a f21319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f21320c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(long j, a2.a aVar, boolean z2) {
        super(1);
        this.f21318a = j;
        this.f21319b = aVar;
        this.f21320c = z2;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        a1.c cVar = (a1.c) obj;
        d1.f fVarQ = y0.q(cVar, c1.f.d(cVar.f40a.f()) / 2.0f);
        int i4 = Build.VERSION.SDK_INT;
        long j = this.f21318a;
        return cVar.a(new g(0, this.f21319b, fVarQ, new d1.m(j, 5, i4 >= 29 ? d1.o.f19336a.a(j, 5) : new PorterDuffColorFilter(d1.h0.u(j), d1.h0.w(5))), this.f21320c));
    }
}
