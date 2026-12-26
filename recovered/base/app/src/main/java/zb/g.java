package zb;

import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f37146b;

    public /* synthetic */ g(int i4, long j) {
        this.f37145a = i4;
        this.f37146b = j;
    }

    @Override // kg.c
    public final Object invoke(Object obj) throws Exception {
        switch (this.f37145a) {
            case 0:
                ((a4.c) obj).e(h.f37147b, Long.valueOf(this.f37146b));
                return null;
            case 1:
                long j = this.f37146b;
                g5.c cVarJ0 = ((g5.a) obj).j0("SELECT COUNT(*) FROM diagnostic_incidents WHERE created>? AND state != 'LOCAL' AND category NOT IN ('SERVER_START_ATTEMPT','SERVER_START_OBSERVED','SERVER_RUNNING_60S','PLUGIN_ENABLE_OBSERVED','START_CANCELLED')");
                try {
                    cVarJ0.e(1, j);
                    Integer numValueOf = null;
                    if (cVarJ0.c0() && !cVarJ0.isNull(0)) {
                        numValueOf = Integer.valueOf((int) cVarJ0.getLong(0));
                        break;
                    }
                    return numValueOf;
                } finally {
                    cVarJ0.close();
                }
            case 2:
                long j10 = this.f37146b;
                g5.c cVarJ1 = ((g5.a) obj).j0("DELETE FROM diagnostic_incidents WHERE created<? OR id NOT IN (SELECT id FROM diagnostic_incidents ORDER BY created DESC LIMIT 128)");
                try {
                    cVarJ1.e(1, j10);
                    cVarJ1.c0();
                    return r.f34459a;
                } finally {
                    cVarJ1.close();
                }
            default:
                long j11 = this.f37146b;
                g5.c cVarJ2 = ((g5.a) obj).j0("SELECT COUNT(*) FROM diagnostic_incidents WHERE created>? AND category IN ('SERVER_START_ATTEMPT','SERVER_START_OBSERVED','SERVER_RUNNING_60S','PLUGIN_ENABLE_OBSERVED','START_CANCELLED')");
                try {
                    cVarJ2.e(1, j11);
                    Integer numValueOf2 = null;
                    if (cVarJ2.c0() && !cVarJ2.isNull(0)) {
                        numValueOf2 = Integer.valueOf((int) cVarJ2.getLong(0));
                        break;
                    }
                    return numValueOf2;
                } finally {
                    cVarJ2.close();
                }
        }
    }
}
