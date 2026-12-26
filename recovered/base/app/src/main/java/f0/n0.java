package f0;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f21397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f21398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q1.r f21399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f21400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f21401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u0 f21402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f21403g = new LinkedHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f21404h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21405i = -1;
    public int j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f21406k = -1;

    public n0(long j, long j10, q1.r rVar, boolean z2, s sVar, u0 u0Var) {
        this.f21397a = j;
        this.f21398b = j10;
        this.f21399c = rVar;
        this.f21400d = z2;
        this.f21401e = sVar;
        this.f21402f = u0Var;
    }

    public final int a(int i4, int i10, int i11) {
        if (i4 == -1) {
            int iD = t.f.d(y0.x(i10, i11));
            if (iD == 0) {
                return this.f21406k - 1;
            }
            if (iD == 1) {
                return this.f21406k;
            }
            if (iD != 2) {
                throw new bb.m(false);
            }
        }
        return i4;
    }
}
