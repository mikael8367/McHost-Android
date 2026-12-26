package we;

import vf.r;
import x9.b0;
import ze.i0;
import ze.l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f35028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f35030d;

    public /* synthetic */ l(String str, int i4, String str2, boolean z2) {
        this.f35027a = i4;
        this.f35028b = z2;
        this.f35029c = str;
        this.f35030d = str2;
    }

    @Override // kg.c
    public final Object invoke(Object obj) throws Exception {
        switch (this.f35027a) {
            case 0:
                boolean z2 = this.f35028b;
                String str = (String) this.f35029c;
                String str2 = (String) this.f35030d;
                g5.c cVarJ0 = ((g5.a) obj).j0("UPDATE servers SET whitelistEnabled = ?, whitelistJson = ? WHERE id = ?");
                try {
                    cVarJ0.e(1, z2 ? 1L : 0L);
                    if (str == null) {
                        cVarJ0.f(2);
                    } else {
                        cVarJ0.x(2, str);
                    }
                    if (str2 == null) {
                        cVarJ0.f(3);
                    } else {
                        cVarJ0.x(3, str2);
                    }
                    cVarJ0.c0();
                } finally {
                    cVarJ0.close();
                }
                break;
            case 1:
                boolean z8 = this.f35028b;
                String str3 = (String) this.f35029c;
                String str4 = (String) this.f35030d;
                g5.c cVarJ1 = ((g5.a) obj).j0("UPDATE servers SET onlineMode = ?, whitelistJson = ? WHERE id = ?");
                try {
                    cVarJ1.e(1, z8 ? 1L : 0L);
                    if (str3 == null) {
                        cVarJ1.f(2);
                    } else {
                        cVarJ1.x(2, str3);
                    }
                    if (str4 == null) {
                        cVarJ1.f(3);
                    } else {
                        cVarJ1.x(3, str4);
                    }
                    cVarJ1.c0();
                } finally {
                    cVarJ1.close();
                }
                break;
            default:
                i0 i0Var = (i0) this.f35029c;
                Boolean bool = (Boolean) this.f35030d;
                l0 it = (l0) obj;
                kotlin.jvm.internal.m.f(it, "it");
                if (it.f37365k != null) {
                    return it;
                }
                b0 b0Var = i0.f37325a;
                boolean z10 = it.j > 0;
                b0Var.getClass();
                if ((i0Var == i0.f37326b || i0Var == i0.f37327c) && this.f35028b && !z10) {
                    i0Var = i0.G;
                }
                return l0.a(it, 0L, 0, false, 0L, i0Var, bool, 3071);
        }
        return r.f34459a;
    }

    public /* synthetic */ l(i0 i0Var, boolean z2, Boolean bool) {
        this.f35027a = 2;
        this.f35029c = i0Var;
        this.f35028b = z2;
        this.f35030d = bool;
    }
}
