package of;

import af.x2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f28679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f28680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f28681c;

    public e0(float f10, long j, long j10) {
        this.f28679a = f10;
        this.f28680b = j;
        this.f28681c = j10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return new d1.u(((Number) obj).intValue() < x2.q(this.f28679a * ((float) ((Number) obj2).intValue())) ? this.f28680b : this.f28681c);
    }
}
