package df;

import android.util.Log;
import cf.n5;
import com.mcdroid.service.ServerProcess;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f20234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f20235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f20236e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v1(ServerProcess serverProcess, long j, kg.c cVar, ag.c cVar2, int i4) {
        super(2, cVar2);
        this.f20232a = i4;
        this.f20234c = serverProcess;
        this.f20235d = j;
        this.f20236e = cVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [cg.i, kg.c] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f20232a) {
            case 0:
                return new v1((ServerProcess) this.f20234c, this.f20235d, (kg.c) this.f20236e, cVar, 0);
            case 1:
                return new v1((ServerProcess) this.f20234c, this.f20235d, (kg.c) this.f20236e, cVar, 1);
            default:
                return new v1((String) this.f20236e, (cg.i) this.f20234c, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f20232a) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((v1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Type inference failed for: r11v15, types: [cg.i, kg.c] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        long j;
        switch (this.f20232a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f20233b;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                xg.r0 r0Var = ((ServerProcess) this.f20234c).U;
                v.o0 o0Var = new v.o0(this.f20235d, (kg.c) this.f20236e, null);
                this.f20233b = 1;
                Object objP = xg.k.p(r0Var, o0Var, this);
                return objP == aVar ? aVar : objP;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f20233b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                v1 v1Var = new v1((ServerProcess) this.f20234c, this.f20235d, (kg.c) this.f20236e, null, 0);
                this.f20233b = 1;
                Object objQ = ug.e0.Q(15000L, v1Var, this);
                return objQ == aVar2 ? aVar2 : objQ;
            default:
                String str = (String) this.f20236e;
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f20233b;
                try {
                    if (i11 == 0) {
                        n5.y(obj);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ?? r11 = (cg.i) this.f20234c;
                        this.f20235d = jCurrentTimeMillis;
                        this.f20233b = 1;
                        if (r11.invoke(this) == aVar3) {
                            return aVar3;
                        }
                        j = jCurrentTimeMillis;
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j = this.f20235d;
                        n5.y(obj);
                    }
                    Log.i("McHostPrefetch", str + " ready in " + (System.currentTimeMillis() - j) + " ms");
                    break;
                } catch (CancellationException e10) {
                    throw e10;
                } catch (Exception e11) {
                    Log.w("McHostPrefetch", str.concat(" not prepared ahead; the start does it"), e11);
                }
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v1(String str, kg.c cVar, ag.c cVar2) {
        super(2, cVar2);
        this.f20232a = 2;
        this.f20234c = (cg.i) cVar;
        this.f20236e = str;
    }
}
