package p2;

import cf.hj;
import java.io.IOException;
import kotlin.jvm.internal.c0;
import l0.p;
import ph.b0;
import vf.r;
import x0.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f29609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f29610e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(b0 b0Var, c0 c0Var, c0 c0Var2, c0 c0Var3) {
        super(2);
        this.f29606a = 1;
        this.f29607b = b0Var;
        this.f29608c = c0Var;
        this.f29609d = c0Var2;
        this.f29610e = c0Var3;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws IOException {
        switch (this.f29606a) {
            case 0:
                ((Number) obj2).intValue();
                j.a((kg.c) this.f29607b, (o) this.f29610e, (kg.c) this.f29608c, (kg.c) this.f29609d, (l0.o) obj, p.X(7));
                return r.f34459a;
            case 1:
                int iIntValue = ((Number) obj).intValue();
                long jLongValue = ((Number) obj2).longValue();
                b0 b0Var = (b0) this.f29607b;
                if (iIntValue == 21589) {
                    if (jLongValue < 1) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    byte b10 = b0Var.readByte();
                    boolean z2 = (b10 & 1) == 1;
                    boolean z8 = (b10 & 2) == 2;
                    boolean z10 = (b10 & 4) == 4;
                    long j = z2 ? 5L : 1L;
                    if (z8) {
                        j += 4;
                    }
                    if (z10) {
                        j += 4;
                    }
                    if (jLongValue < j) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    if (z2) {
                        ((c0) this.f29608c).f26126a = Long.valueOf(((long) b0Var.Q()) * 1000);
                    }
                    if (z8) {
                        ((c0) this.f29609d).f26126a = Long.valueOf(((long) b0Var.Q()) * 1000);
                    }
                    if (z10) {
                        ((c0) this.f29610e).f26126a = Long.valueOf(((long) b0Var.Q()) * 1000);
                    }
                }
                return r.f34459a;
            default:
                ((Number) obj2).intValue();
                hj.a((kg.a) this.f29607b, (o) this.f29610e, (oj.a) this.f29608c, (kg.e) this.f29609d, (l0.o) obj, p.X(1));
                return r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(vf.a aVar, o oVar, Object obj, vf.a aVar2, int i4, int i10) {
        super(2);
        this.f29606a = i10;
        this.f29607b = aVar;
        this.f29610e = oVar;
        this.f29608c = obj;
        this.f29609d = aVar2;
    }
}
