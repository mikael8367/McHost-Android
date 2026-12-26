package s1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.n implements kg.c {
    public static final e C;
    public static final e D;
    public static final e E;
    public static final e F;
    public static final e G;
    public static final e H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f31806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f31807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f31808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f31809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f31810f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31811a;

    static {
        int i4 = 1;
        f31806b = new e(i4, 0);
        f31807c = new e(i4, 1);
        f31808d = new e(i4, 2);
        f31809e = new e(i4, 3);
        f31810f = new e(i4, 4);
        C = new e(i4, 5);
        D = new e(i4, 6);
        E = new e(i4, 7);
        F = new e(i4, 8);
        G = new e(i4, 9);
        H = new e(i4, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i4, int i10) {
        super(i4);
        this.f31811a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f31811a) {
            case 0:
                ((c) obj).B0();
                break;
            case 1:
                a1 a1Var = ((w0) obj).W;
                if (a1Var != null) {
                    a1Var.invalidate();
                }
                break;
            case 2:
                w0 w0Var = (w0) obj;
                if (w0Var.p()) {
                    w wVar = w0Var.S;
                    if (wVar == null) {
                        w0Var.X0(true);
                    } else {
                        w wVar2 = w0.Y;
                        wVar2.getClass();
                        wVar2.f31923a = wVar.f31923a;
                        wVar2.f31924b = wVar.f31924b;
                        wVar2.f31925c = wVar.f31925c;
                        wVar2.f31926d = wVar.f31926d;
                        w0Var.X0(true);
                        if (wVar2.f31923a != wVar.f31923a || wVar2.f31924b != wVar.f31924b || wVar2.f31925c != wVar.f31925c || wVar2.f31926d != wVar.f31926d) {
                            androidx.compose.ui.node.a aVar = w0Var.E;
                            m0 m0Var = aVar.T;
                            if (m0Var.f31871n > 0) {
                                if (m0Var.f31870m || m0Var.f31869l) {
                                    aVar.O(false);
                                }
                                m0Var.f31872o.n0();
                            }
                            b1 b1Var = aVar.E;
                            if (b1Var != null) {
                                t1.s sVar = (t1.s) b1Var;
                                ((n0.f) ((v) sVar.f32683d0.f31897e).f31915b).b(aVar);
                                aVar.f1211a0 = true;
                                sVar.w(null);
                            }
                        }
                    }
                }
                break;
            case 3:
                y0 y0Var = (y0) obj;
                if (y0Var.p()) {
                    y0Var.f31929a.b0();
                }
                break;
            case 4:
                androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) obj;
                if (aVar2.C()) {
                    aVar2.O(false);
                }
                break;
            case 5:
                androidx.compose.ui.node.a aVar3 = (androidx.compose.ui.node.a) obj;
                if (aVar3.C()) {
                    aVar3.O(false);
                }
                break;
            case 6:
                androidx.compose.ui.node.a aVar4 = (androidx.compose.ui.node.a) obj;
                if (aVar4.C()) {
                    aVar4.M(false);
                }
                break;
            case 7:
                androidx.compose.ui.node.a aVar5 = (androidx.compose.ui.node.a) obj;
                if (aVar5.C()) {
                    aVar5.M(false);
                }
                break;
            case 8:
                androidx.compose.ui.node.a aVar6 = (androidx.compose.ui.node.a) obj;
                if (aVar6.C()) {
                    androidx.compose.ui.node.a.N(aVar6, false, 3);
                }
                break;
            case 9:
                androidx.compose.ui.node.a aVar7 = (androidx.compose.ui.node.a) obj;
                if (aVar7.C()) {
                    androidx.compose.ui.node.a.P(aVar7, false, 3);
                }
                break;
            default:
                androidx.compose.ui.node.a aVar8 = (androidx.compose.ui.node.a) obj;
                if (aVar8.C()) {
                    aVar8.A();
                }
                break;
        }
        return vf.r.f34459a;
    }
}
