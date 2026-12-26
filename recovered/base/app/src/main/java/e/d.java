package e;

import cf.a5;
import kotlin.jvm.internal.n;
import l0.o;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f20351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f20352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f20353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20354d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(int i4, int i10, kg.a aVar, boolean z2) {
        super(2);
        this.f20351a = z2;
        this.f20352b = aVar;
        this.f20353c = i4;
        this.f20354d = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        a5.a(this.f20353c | 1, this.f20354d, this.f20352b, (o) obj, this.f20351a);
        return r.f34459a;
    }
}
