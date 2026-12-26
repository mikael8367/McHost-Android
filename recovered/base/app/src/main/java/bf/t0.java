package bf;

import cf.th;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t0 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f2736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2737c;

    public /* synthetic */ t0(Object obj, int i4, long j) {
        this.f2735a = i4;
        this.f2737c = obj;
        this.f2736b = j;
    }

    @Override // kg.c
    public final Object invoke(Object obj) throws Exception {
        float f10;
        switch (this.f2735a) {
            case 0:
                long j = this.f2736b;
                String str = (String) this.f2737c;
                g5.c cVarJ0 = ((g5.a) obj).j0("UPDATE remote_executions SET console=NULL WHERE created<? OR id IN (SELECT id FROM remote_executions WHERE serverId=? ORDER BY created DESC LIMIT -1 OFFSET 1000)");
                try {
                    cVarJ0.e(1, j);
                    if (str == null) {
                        cVarJ0.f(2);
                    } else {
                        cVarJ0.x(2, str);
                    }
                    cVarJ0.c0();
                } finally {
                    cVarJ0.close();
                }
                break;
            case 1:
                long j10 = this.f2736b;
                String str2 = (String) this.f2737c;
                g5.c cVarJ1 = ((g5.a) obj).j0("UPDATE plugin_state SET appliedRevision = MAX(appliedRevision, ?) WHERE serverId = ?");
                try {
                    cVarJ1.e(1, j10);
                    if (str2 == null) {
                        cVarJ1.f(2);
                    } else {
                        cVarJ1.x(2, str2);
                    }
                    cVarJ1.c0();
                } finally {
                    cVarJ1.close();
                }
                break;
            case 2:
                long j11 = this.f2736b;
                String str3 = (String) this.f2737c;
                g5.c cVarJ2 = ((g5.a) obj).j0("UPDATE servers SET displayOrder = ? WHERE id = ?");
                try {
                    cVarJ2.e(1, j11);
                    if (str3 == null) {
                        cVarJ2.f(2);
                    } else {
                        cVarJ2.x(2, str3);
                    }
                    cVarJ2.c0();
                } finally {
                    cVarJ2.close();
                }
                break;
            case 3:
                String str4 = (String) this.f2737c;
                long j12 = this.f2736b;
                g5.c cVarJ3 = ((g5.a) obj).j0("SELECT COUNT(*) FROM diagnostic_incidents WHERE fingerprint=? AND created>?");
                try {
                    if (str4 == null) {
                        cVarJ3.f(1);
                    } else {
                        cVarJ3.x(1, str4);
                    }
                    cVarJ3.e(2, j12);
                    Integer numValueOf = null;
                    if (cVarJ3.c0() && !cVarJ3.isNull(0)) {
                        numValueOf = Integer.valueOf((int) cVarJ3.getLong(0));
                        break;
                    }
                    cVarJ3.close();
                    return numValueOf;
                } catch (Throwable th2) {
                    cVarJ3.close();
                    throw th2;
                }
            default:
                l0.h2 h2Var = (l0.h2) this.f2737c;
                f1.d Canvas = (f1.d) obj;
                kotlin.jvm.internal.m.f(Canvas, "$this$Canvas");
                float fC = c1.f.c(Canvas.f()) / 3.0f;
                int iFloatValue = ((int) ((Number) h2Var.getValue()).floatValue()) % 8;
                int i4 = 0;
                for (Object obj2 : of.f0.f28689b) {
                    int i10 = i4 + 1;
                    if (i4 < 0) {
                        th.N();
                        throw null;
                    }
                    vf.g gVar = (vf.g) obj2;
                    int iIntValue = ((Number) gVar.f34445a).intValue();
                    int iIntValue2 = ((Number) gVar.f34446b).intValue();
                    int i11 = ((iFloatValue - i4) + 8) % 8;
                    if (i11 == 0) {
                        f10 = 1.0f;
                    } else if (i11 != 1) {
                        f10 = i11 != 2 ? 0.12f : 0.3f;
                    } else {
                        f10 = 0.6f;
                    }
                    long jC = d1.u.c(f10, this.f2736b);
                    float f11 = iIntValue * fC;
                    float f12 = 0.1f * fC;
                    long jA = d9.a.a(f11 + f12, (iIntValue2 * fC) + f12);
                    float f13 = 0.8f * fC;
                    f1.d.s(Canvas, jC, jA, kb.a2.a(f13, f13), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                    i4 = i10;
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ t0(String str, long j, int i4) {
        this.f2735a = i4;
        this.f2736b = j;
        this.f2737c = str;
    }
}
