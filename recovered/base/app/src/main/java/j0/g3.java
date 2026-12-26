package j0;

import android.graphics.Matrix;
import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g3 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f24151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f24152d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(int i4, int i10, q1.q0 q0Var) {
        super(1);
        this.f24149a = 0;
        this.f24151c = i4;
        this.f24150b = q0Var;
        this.f24152d = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f24149a) {
            case 0:
                q1.q0 q0Var = (q1.q0) this.f24150b;
                q1.p0.d((q1.p0) obj, q0Var, af.x2.q((this.f24151c - q0Var.f30208a) / 2.0f), af.x2.q((this.f24152d - q0Var.f30209b) / 2.0f));
                return vf.r.f34459a;
            case 1:
                q1.p0.d((q1.p0) obj, (q1.q0) this.f24150b, this.f24151c, this.f24152d);
                return vf.r.f34459a;
            default:
                a2.n nVar = (a2.n) obj;
                d1.i iVar = (d1.i) this.f24150b;
                a2.b bVar = nVar.f100a;
                int iA = nVar.a(this.f24151c);
                int iA2 = nVar.a(this.f24152d);
                CharSequence charSequence = bVar.f57e;
                if (iA < 0 || iA > iA2 || iA2 > charSequence.length()) {
                    throw new IllegalArgumentException(("start(" + iA + ") or end(" + iA2 + ") is out of range [0.." + charSequence.length() + "], or start > end!").toString());
                }
                Path path = new Path();
                b2.x xVar = bVar.f56d;
                xVar.f1898c.getSelectionPath(iA, iA2, path);
                int i4 = xVar.f1900e;
                if (i4 != 0 && !path.isEmpty()) {
                    path.offset(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i4);
                }
                long jA = d9.a.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, nVar.f105f);
                Matrix matrix = new Matrix();
                matrix.setTranslate(c1.c.d(jA), c1.c.e(jA));
                path.transform(matrix);
                long j = c1.c.f2936b;
                iVar.f19316a.addPath(path, c1.c.d(j), c1.c.e(j));
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g3(Object obj, int i4, int i10, int i11) {
        super(1);
        this.f24149a = i11;
        this.f24150b = obj;
        this.f24151c = i4;
        this.f24152d = i10;
    }
}
