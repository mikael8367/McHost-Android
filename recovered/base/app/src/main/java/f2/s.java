package f2;

import cf.th;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s implements Comparable {
    public static final s C;
    public static final s D;
    public static final s E;
    public static final s F;
    public static final List G;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f21561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f21562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f21563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final s f21564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final s f21565f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21566a;

    static {
        s sVar = new s(100);
        s sVar2 = new s(200);
        s sVar3 = new s(300);
        s sVar4 = new s(CommonGatewayClient.CODE_400);
        f21561b = sVar4;
        s sVar5 = new s(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        f21562c = sVar5;
        s sVar6 = new s(600);
        f21563d = sVar6;
        s sVar7 = new s(700);
        s sVar8 = new s(800);
        s sVar9 = new s(900);
        f21564e = sVar4;
        f21565f = sVar5;
        C = sVar6;
        D = sVar7;
        E = sVar8;
        F = sVar9;
        G = th.F(sVar, sVar2, sVar3, sVar4, sVar5, sVar6, sVar7, sVar8, sVar9);
    }

    public s(int i4) {
        this.f21566a = i4;
        if (1 > i4 || i4 >= 1001) {
            throw new IllegalArgumentException(l.c.e(i4, "Font weight can be in range [1, 1000]. Current value: ").toString());
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(s sVar) {
        return kotlin.jvm.internal.m.g(this.f21566a, sVar.f21566a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            return this.f21566a == ((s) obj).f21566a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f21566a;
    }

    public final String toString() {
        return com.google.android.recaptcha.internal.a.n(new StringBuilder("FontWeight(weight="), this.f21566a, ')');
    }
}
