package of;

import l0.h2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f28673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f28674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h2 f28675c;

    public d0(long j, long j10, h2 h2Var) {
        this.f28673a = j;
        this.f28674b = j10;
        this.f28675c = h2Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        float fFloatValue = ((Number) this.f28675c.getValue()).floatValue() * (((Number) obj2).intValue() + 6);
        float f10 = iIntValue;
        return new d1.u((f10 <= fFloatValue - ((float) 6) || f10 > fFloatValue) ? this.f28674b : this.f28673a);
    }
}
