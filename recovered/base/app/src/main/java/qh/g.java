package qh;

import java.io.IOException;
import kotlin.jvm.internal.b0;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.x;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f31205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f31206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0 f31207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ph.b0 f31208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f31209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b0 f31210f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(x xVar, long j, b0 b0Var, ph.b0 b0Var2, b0 b0Var3, b0 b0Var4) {
        super(2);
        this.f31205a = xVar;
        this.f31206b = j;
        this.f31207c = b0Var;
        this.f31208d = b0Var2;
        this.f31209e = b0Var3;
        this.f31210f = b0Var4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws IOException {
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        if (iIntValue == 1) {
            x xVar = this.f31205a;
            if (xVar.f26132a) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            xVar.f26132a = true;
            if (jLongValue < this.f31206b) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            b0 b0Var = this.f31207c;
            long jX = b0Var.f26124a;
            ph.b0 b0Var2 = this.f31208d;
            if (jX == 4294967295L) {
                jX = b0Var2.X();
            }
            b0Var.f26124a = jX;
            b0 b0Var3 = this.f31209e;
            b0Var3.f26124a = b0Var3.f26124a == 4294967295L ? b0Var2.X() : 0L;
            b0 b0Var4 = this.f31210f;
            b0Var4.f26124a = b0Var4.f26124a == 4294967295L ? b0Var2.X() : 0L;
        }
        return r.f34459a;
    }
}
