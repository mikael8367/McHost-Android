package x;

import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends kotlin.jvm.internal.n implements kg.f {
    public static final d0 C;
    public static final d0 D;
    public static final d0 E;
    public static final d0 F;
    public static final d0 G;
    public static final d0 H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f35137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d0 f35138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d0 f35139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d0 f35140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d0 f35141f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35142a;

    static {
        int i4 = 3;
        f35137b = new d0(i4, 0);
        f35138c = new d0(i4, 1);
        f35139d = new d0(i4, 2);
        f35140e = new d0(i4, 3);
        f35141f = new d0(i4, 4);
        C = new d0(i4, 5);
        D = new d0(i4, 6);
        E = new d0(i4, 7);
        F = new d0(i4, 8);
        G = new d0(i4, 9);
        H = new d0(i4, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d0(int i4, int i10) {
        super(i4);
        this.f35142a = i10;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        int i4 = this.f35142a;
        l0.o0 o0Var = l0.k.f26310a;
        switch (i4) {
            case 0:
                ((Number) obj2).intValue();
                return Integer.valueOf(((q1.g0) obj).r(((Number) obj3).intValue()));
            case 1:
                ((Number) obj2).intValue();
                return Integer.valueOf(((q1.g0) obj).S(((Number) obj3).intValue()));
            case 2:
                ((Number) obj2).intValue();
                return Integer.valueOf(((q1.g0) obj).m(((Number) obj3).intValue()));
            case 3:
                return Integer.valueOf(androidx.datastore.preferences.protobuf.l1.b((List) obj, h.f35163c, h.f35164d, ((Number) obj2).intValue(), ((Number) obj3).intValue(), 1, 2));
            case 4:
                return Integer.valueOf(androidx.datastore.preferences.protobuf.l1.b((List) obj, h.f35165e, h.f35166f, ((Number) obj2).intValue(), ((Number) obj3).intValue(), 1, 1));
            case 5:
                return Integer.valueOf(androidx.datastore.preferences.protobuf.l1.b((List) obj, h.C, h.D, ((Number) obj2).intValue(), ((Number) obj3).intValue(), 1, 2));
            case 6:
                return Integer.valueOf(androidx.datastore.preferences.protobuf.l1.b((List) obj, h.E, h.F, ((Number) obj2).intValue(), ((Number) obj3).intValue(), 1, 1));
            case 7:
                return Integer.valueOf(androidx.datastore.preferences.protobuf.l1.b((List) obj, h.G, h.H, ((Number) obj2).intValue(), ((Number) obj3).intValue(), 2, 2));
            case 8:
                return Integer.valueOf(androidx.datastore.preferences.protobuf.l1.b((List) obj, h.I, h.J, ((Number) obj2).intValue(), ((Number) obj3).intValue(), 2, 1));
            case 9:
                return Integer.valueOf(androidx.datastore.preferences.protobuf.l1.b((List) obj, h.K, h.L, ((Number) obj2).intValue(), ((Number) obj3).intValue(), 2, 2));
            case 10:
                return Integer.valueOf(androidx.datastore.preferences.protobuf.l1.b((List) obj, h.M, h.N, ((Number) obj2).intValue(), ((Number) obj3).intValue(), 2, 1));
            case 11:
                l0.o oVar = (l0.o) obj2;
                ((Number) obj3).intValue();
                oVar.W(359872873);
                WeakHashMap weakHashMap = i1.f35183v;
                i1 i1VarE = b.e(oVar);
                oVar.W(1157296644);
                boolean zG = oVar.g(i1VarE);
                Object objM = oVar.M();
                if (zG || objM == o0Var) {
                    objM = new i0(i1VarE.f35186c);
                    oVar.i0(objM);
                }
                oVar.s(false);
                i0 i0Var = (i0) objM;
                oVar.s(false);
                return i0Var;
            case 12:
                l0.o oVar2 = (l0.o) obj2;
                ((Number) obj3).intValue();
                oVar2.W(359872873);
                WeakHashMap weakHashMap2 = i1.f35183v;
                i1 i1VarE2 = b.e(oVar2);
                oVar2.W(1157296644);
                boolean zG2 = oVar2.g(i1VarE2);
                Object objM2 = oVar2.M();
                if (zG2 || objM2 == o0Var) {
                    objM2 = new i0(i1VarE2.f35188e);
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                i0 i0Var2 = (i0) objM2;
                oVar2.s(false);
                return i0Var2;
            case 13:
                l0.o oVar3 = (l0.o) obj2;
                ((Number) obj3).intValue();
                oVar3.W(359872873);
                WeakHashMap weakHashMap3 = i1.f35183v;
                i1 i1VarE3 = b.e(oVar3);
                oVar3.W(1157296644);
                boolean zG3 = oVar3.g(i1VarE3);
                Object objM3 = oVar3.M();
                if (zG3 || objM3 == o0Var) {
                    objM3 = new i0(i1VarE3.f35193k);
                    oVar3.i0(objM3);
                }
                oVar3.s(false);
                i0 i0Var3 = (i0) objM3;
                oVar3.s(false);
                return i0Var3;
            default:
                l0.o oVar4 = (l0.o) obj2;
                ((Number) obj3).intValue();
                oVar4.W(359872873);
                WeakHashMap weakHashMap4 = i1.f35183v;
                i1 i1VarE4 = b.e(oVar4);
                oVar4.W(1157296644);
                boolean zG4 = oVar4.g(i1VarE4);
                Object objM4 = oVar4.M();
                if (zG4 || objM4 == o0Var) {
                    objM4 = new i0(i1VarE4.f35189f);
                    oVar4.i0(objM4);
                }
                oVar4.s(false);
                i0 i0Var4 = (i0) objM4;
                oVar4.s(false);
                return i0Var4;
        }
    }
}
