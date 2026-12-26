package b5;

import android.database.SQLException;
import cf.sj;
import gf.l2;
import l0.t0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2037c;

    public /* synthetic */ d(int i4, Object obj, boolean z2) {
        this.f2035a = i4;
        this.f2036b = z2;
        this.f2037c = obj;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f2035a) {
            case 0:
                f fVar = (f) this.f2037c;
                String str = this.f2036b ? "reader" : "writer";
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Timed out attempting to acquire a " + str + " connection.");
                sb2.append("\n\nWriter pool:\n");
                fVar.f2050b.d(sb2);
                sb2.append("Reader pool:");
                sb2.append('\n');
                fVar.f2049a.d(sb2);
                try {
                    sj.u(5, sb2.toString());
                    throw null;
                } catch (SQLException e10) {
                    int i4 = fVar.C;
                    if (i4 == 1) {
                        throw e10;
                    }
                    if (i4 == 2) {
                        e10.printStackTrace();
                    }
                    return vf.r.f34459a;
                }
            case 1:
                l2 l2Var = (l2) this.f2037c;
                if (this.f2036b) {
                    l2Var.R();
                }
                return vf.r.f34459a;
            default:
                t0 t0Var = (t0) this.f2037c;
                if (this.f2036b) {
                    t0Var.setValue(Boolean.TRUE);
                }
                return vf.r.f34459a;
        }
    }

    public /* synthetic */ d(f fVar, boolean z2) {
        this.f2035a = 0;
        this.f2037c = fVar;
        this.f2036b = z2;
    }
}
