package ra;

import bb.u;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.m;
import ug.e0;
import v7.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements bb.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f31535b = new f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f31536c = new f(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f31537d = new f(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f31538e = new f(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31539a;

    public /* synthetic */ f(int i4) {
        this.f31539a = i4;
    }

    @Override // bb.e
    public final Object h(n nVar) {
        switch (this.f31539a) {
            case 0:
                Object objD = nVar.d(new u(xa.a.class, Executor.class));
                m.e(objD, "get(...)");
                return e0.r((Executor) objD);
            case 1:
                Object objD2 = nVar.d(new u(xa.c.class, Executor.class));
                m.e(objD2, "get(...)");
                return e0.r((Executor) objD2);
            case 2:
                Object objD3 = nVar.d(new u(xa.b.class, Executor.class));
                m.e(objD3, "get(...)");
                return e0.r((Executor) objD3);
            default:
                Object objD4 = nVar.d(new u(xa.d.class, Executor.class));
                m.e(objD4, "get(...)");
                return e0.r((Executor) objD4);
        }
    }
}
