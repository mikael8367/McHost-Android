package androidx.room;

import android.database.SQLException;
import cf.n5;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f1627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f1628d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h1(m1 m1Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f1625a = i4;
        this.f1628d = m1Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f1625a) {
            case 0:
                h1 h1Var = new h1(this.f1628d, cVar, 0);
                h1Var.f1627c = obj;
                return h1Var;
            default:
                h1 h1Var2 = new h1(this.f1628d, cVar, 1);
                h1Var2.f1627c = obj;
                return h1Var2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1625a) {
            case 0:
                return ((h1) create((b5.m) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((h1) create((c1) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        c1 c1Var;
        switch (this.f1625a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f1626b;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                b5.m mVar = (b5.m) this.f1627c;
                this.f1626b = 1;
                Object objA = m1.a(this.f1628d, mVar, this);
                return objA == aVar ? aVar : objA;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f1626b;
                try {
                    if (i10 != 0) {
                        if (i10 == 1) {
                            c1Var = (c1) this.f1627c;
                            n5.y(obj);
                        } else {
                            if (i10 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            n5.y(obj);
                        }
                        return (Set) obj;
                    }
                    n5.y(obj);
                    c1Var = (c1) this.f1627c;
                    this.f1627c = c1Var;
                    this.f1626b = 1;
                    obj = c1Var.c(this);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                    if (!((Boolean) obj).booleanValue()) {
                        b1 b1Var = b1.f1574b;
                        h1 h1Var = new h1(this.f1628d, null, 0);
                        this.f1627c = null;
                        this.f1626b = 2;
                        obj = c1Var.a(b1Var, h1Var, this);
                        if (obj == aVar2) {
                            return aVar2;
                        }
                        return (Set) obj;
                    }
                } catch (SQLException unused) {
                }
                return wf.v.f35062a;
        }
    }
}
