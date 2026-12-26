package bf;

import cf.dj;
import cf.n5;
import cf.w8;
import cf.z6;
import java.io.File;
import okhttp3.WebSocket;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m3 extends cg.i implements kg.c {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2575a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f2578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2580f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(p3 p3Var, g3 g3Var, long j, String str, ag.c cVar) {
        super(1, cVar);
        this.f2580f = p3Var;
        this.C = g3Var;
        this.f2578d = j;
        this.f2577c = str;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        switch (this.f2575a) {
            case 0:
                return new m3((p3) this.f2580f, (g3) this.C, this.f2578d, this.f2577c, cVar);
            default:
                return new m3((z6) this.f2579e, this.f2577c, (File) this.f2580f, this.f2578d, (kg.f) this.C, cVar);
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        ag.c cVar = (ag.c) obj;
        switch (this.f2575a) {
            case 0:
                break;
        }
        return ((m3) create(cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objC;
        switch (this.f2575a) {
            case 0:
                p3 p3Var = (p3) this.f2580f;
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f2576b;
                if (i4 == 0) {
                    n5.y(obj);
                    q0 q0Var = p3Var.f2648a.f2367b;
                    String strConcat = "console/".concat(((g3) this.C).f2455a);
                    l3 l3Var = new l3(p3Var, this.f2578d, this.f2577c, (g3) this.C);
                    this.f2579e = p3Var;
                    this.f2576b = 1;
                    objC = q0Var.c(strConcat, l3Var, this);
                    if (objC == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p3Var = (p3) this.f2579e;
                    n5.y(obj);
                    objC = obj;
                }
                p3Var.f2661o = (WebSocket) objC;
                return vf.r.f34459a;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f2576b;
                if (i10 == 0) {
                    n5.y(obj);
                    dj djVar = ((z6) this.f2579e).f5414a;
                    File file = (File) this.f2580f;
                    androidx.room.h hVar = new androidx.room.h(1, w8.f5168a, w8.class, "validate", "validate(Ljava/lang/String;)Ljava/lang/String;", 0, 5);
                    kg.f fVar = (kg.f) this.C;
                    this.f2576b = 1;
                    if (djVar.b(this.f2577c, -1L, file, hVar, this.f2578d, fVar, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(z6 z6Var, String str, File file, long j, kg.f fVar, ag.c cVar) {
        super(1, cVar);
        this.f2579e = z6Var;
        this.f2577c = str;
        this.f2580f = file;
        this.f2578d = j;
        this.C = fVar;
    }
}
