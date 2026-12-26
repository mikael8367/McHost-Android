package q1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f30169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30170b;

    public c0(d0 d0Var, Object obj) {
        this.f30169a = d0Var;
        this.f30170b = obj;
    }

    @Override // q1.w0
    public final void a() {
        d0 d0Var = this.f30169a;
        androidx.compose.ui.node.a aVar = d0Var.f30171a;
        d0Var.d();
        androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) d0Var.F.remove(this.f30170b);
        if (aVar2 != null) {
            if (d0Var.K <= 0) {
                throw new IllegalStateException("No pre-composed items to dispose");
            }
            int i4 = ((n0.c) aVar.o()).f28275a.i(aVar2);
            int i10 = ((n0.c) aVar.o()).f28275a.f28283c;
            int i11 = d0Var.K;
            if (i4 < i10 - i11) {
                throw new IllegalStateException("Item is not in pre-composed item range");
            }
            d0Var.J++;
            d0Var.K = i11 - 1;
            int i12 = (((n0.c) aVar.o()).f28275a.f28283c - d0Var.K) - d0Var.J;
            aVar.H = true;
            aVar.G(i4, i12, 1);
            aVar.H = false;
            d0Var.a(i12);
        }
    }

    @Override // q1.w0
    public final int b() {
        androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) this.f30169a.F.get(this.f30170b);
        if (aVar != null) {
            return ((n0.c) aVar.m()).f28275a.f28283c;
        }
        return 0;
    }

    @Override // q1.w0
    public final void c(int i4, long j) {
        d0 d0Var = this.f30169a;
        androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) d0Var.F.get(this.f30170b);
        if (aVar == null || !aVar.C()) {
            return;
        }
        int i10 = ((n0.c) aVar.m()).f28275a.f28283c;
        if (i4 < 0 || i4 >= i10) {
            throw new IndexOutOfBoundsException("Index (" + i4 + ") is out of bound of [0, " + i10 + ')');
        }
        if (aVar.D()) {
            throw new IllegalArgumentException("Pre-measure called on node that is not placed");
        }
        androidx.compose.ui.node.a aVar2 = d0Var.f30171a;
        aVar2.H = true;
        ((t1.s) s1.f.B(aVar)).p((androidx.compose.ui.node.a) ((n0.c) aVar.m()).get(i4), j);
        aVar2.H = false;
    }
}
