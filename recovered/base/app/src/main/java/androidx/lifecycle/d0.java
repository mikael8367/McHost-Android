package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f1437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1439c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f1440d;

    public d0(e0 e0Var, f0 f0Var) {
        this.f1440d = e0Var;
        this.f1437a = f0Var;
    }

    public final void a(boolean z2) {
        if (z2 == this.f1438b) {
            return;
        }
        this.f1438b = z2;
        int i4 = z2 ? 1 : -1;
        e0 e0Var = this.f1440d;
        int i10 = e0Var.f1445c;
        e0Var.f1445c = i4 + i10;
        if (!e0Var.f1446d) {
            e0Var.f1446d = true;
            while (true) {
                try {
                    int i11 = e0Var.f1445c;
                    if (i10 == i11) {
                        break;
                    }
                    boolean z8 = i10 == 0 && i11 > 0;
                    boolean z10 = i10 > 0 && i11 == 0;
                    if (z8) {
                        e0Var.e();
                    } else if (z10) {
                        e0Var.f();
                    }
                    i10 = i11;
                } catch (Throwable th2) {
                    e0Var.f1446d = false;
                    throw th2;
                }
            }
            e0Var.f1446d = false;
        }
        if (this.f1438b) {
            e0Var.c(this);
        }
    }

    public boolean c(v vVar) {
        return false;
    }

    public abstract boolean d();

    public void b() {
    }
}
