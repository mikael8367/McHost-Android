package f2;

import af.x1;
import cf.l3;
import com.google.android.gms.internal.p000firebaseauthapi.j7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d7.j f21544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f21545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j7 f21546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f21547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q5.j f21548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b0.d f21549f;

    public j(d7.j jVar, a aVar) {
        j7 j7Var = k.f21550a;
        n nVar = new n(k.f21551b);
        q5.j jVar2 = new q5.j(11);
        this.f21544a = jVar;
        this.f21545b = aVar;
        this.f21546c = j7Var;
        this.f21547d = nVar;
        this.f21548e = jVar2;
        this.f21549f = new b0.d(this, 6);
    }

    public final e0 a(b0 b0Var) {
        j7 j7Var = this.f21546c;
        x1 x1Var = new x1(16, this, b0Var);
        synchronized (((oc.b) j7Var.f16542b)) {
            e0 e0Var = (e0) ((e2.b) j7Var.f16543c).a(b0Var);
            if (e0Var != null) {
                if (e0Var.b()) {
                    return e0Var;
                }
            }
            try {
                e0 e0Var2 = (e0) x1Var.invoke(new x1(17, j7Var, b0Var));
                synchronized (((oc.b) j7Var.f16542b)) {
                    if (((e2.b) j7Var.f16543c).a(b0Var) == null && e0Var2.b()) {
                        ((e2.b) j7Var.f16543c).b(b0Var, e0Var2);
                    }
                }
                return e0Var2;
            } catch (Exception e10) {
                throw new IllegalStateException("Could not load font", e10);
            }
        }
    }

    public final e0 b(i iVar, s sVar, int i4, int i10) {
        a aVar = this.f21545b;
        aVar.getClass();
        int i11 = aVar.f21518a;
        s sVar2 = (i11 == 0 || i11 == Integer.MAX_VALUE) ? sVar : new s(l3.n(sVar.f21566a + i11, 1, 1000));
        this.f21544a.getClass();
        return a(new b0(iVar, sVar2, i4, i10, null));
    }
}
