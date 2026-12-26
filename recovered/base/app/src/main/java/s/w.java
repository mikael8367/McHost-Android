package s;

import com.unity3d.services.UnityAdsConstants;
import t.u0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f31775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f31776c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(c0 c0Var, d0 d0Var, int i4) {
        super(1);
        this.f31774a = i4;
        this.f31775b = c0Var;
        this.f31776c = d0Var;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    @Override // kg.c
    public final Object invoke(Object obj) {
        t.w wVar;
        t.w wVar2;
        switch (this.f31774a) {
            case 0:
                u0 u0Var = (u0) obj;
                u uVar = u.f31764a;
                u uVar2 = u.f31765b;
                if (u0Var.b(uVar, uVar2)) {
                    e0 e0Var = this.f31775b.f31696a.f31744a;
                    return (e0Var == null || (wVar2 = e0Var.f31708a) == null) ? x.f31778b : wVar2;
                }
                if (!u0Var.b(uVar2, u.f31766c)) {
                    return x.f31778b;
                }
                e0 e0Var2 = this.f31776c.f31705a.f31744a;
                return (e0Var2 == null || (wVar = e0Var2.f31708a) == null) ? x.f31778b : wVar;
            case 1:
                int iOrdinal = ((u) obj).ordinal();
                float f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        f10 = 1.0f;
                    } else {
                        if (iOrdinal != 2) {
                            throw new bb.m(false);
                        }
                        if (this.f31776c.f31705a.f31744a == null) {
                            f10 = 1.0f;
                        }
                    }
                } else if (this.f31775b.f31696a.f31744a == null) {
                    f10 = 1.0f;
                }
                return Float.valueOf(f10);
            case 2:
                u0 u0Var2 = (u0) obj;
                u uVar3 = u.f31764a;
                u uVar4 = u.f31765b;
                if (u0Var2.b(uVar3, uVar4)) {
                    return x.f31778b;
                }
                if (!u0Var2.b(uVar4, u.f31766c)) {
                    return x.f31778b;
                }
                n0 n0Var = this.f31776c.f31705a;
                return x.f31778b;
            default:
                int iOrdinal2 = ((u) obj).ordinal();
                if (iOrdinal2 != 0 && iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        throw new bb.m(false);
                    }
                    n0 n0Var2 = this.f31776c.f31705a;
                }
                return Float.valueOf(1.0f);
        }
    }
}
