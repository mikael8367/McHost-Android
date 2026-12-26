package s5;

import cf.n5;
import java.util.concurrent.CancellationException;
import ug.c0;
import ug.e0;
import ug.k1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0 f32051c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(a0 a0Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f32049a = i4;
        this.f32051c = a0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f32049a) {
            case 0:
                return new y(this.f32051c, cVar, 0);
            default:
                return new y(this.f32051c, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f32049a) {
            case 0:
                break;
        }
        return ((y) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object uVar;
        switch (this.f32049a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f32050b;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                this.f32050b = 1;
                Object objA = a0.a(this.f32051c, this);
                return objA == aVar ? aVar : objA;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f32050b;
                a0 a0Var = this.f32051c;
                try {
                    if (i10 == 0) {
                        n5.y(obj);
                        k1 k1Var = a0Var.f31973n;
                        y yVar = new y(a0Var, null, 0);
                        this.f32050b = 1;
                        obj = e0.P(k1Var, yVar, this);
                        if (obj == aVar2) {
                            return aVar2;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    uVar = (x) obj;
                    break;
                } catch (s e10) {
                    uVar = new w(e10.f32043a);
                } catch (CancellationException unused) {
                    uVar = new u();
                } catch (Throwable th2) {
                    r5.v.e().d(b0.f31984a, "Unexpected error in WorkerWrapper", th2);
                    uVar = new u();
                }
                Object objRunInTransaction = a0Var.f31969i.runInTransaction(new com.unity3d.ads.core.data.repository.c(2, uVar, a0Var));
                kotlin.jvm.internal.m.e(objRunInTransaction, "workDatabase.runInTransa…          }\n            )");
                return objRunInTransaction;
        }
    }
}
