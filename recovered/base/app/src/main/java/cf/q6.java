package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q6 extends cg.i implements kg.c {
    public final /* synthetic */ kg.c C;
    public final /* synthetic */ kg.f D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f4667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f4668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ File f4669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z6 f4670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f4671f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(long j, a aVar, File file, z6 z6Var, String str, kg.c cVar, kg.f fVar, ag.c cVar2) {
        super(1, cVar2);
        this.f4667b = j;
        this.f4668c = aVar;
        this.f4669d = file;
        this.f4670e = z6Var;
        this.f4671f = str;
        this.C = cVar;
        this.D = fVar;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new q6(this.f4667b, this.f4668c, this.f4669d, this.f4670e, this.f4671f, this.C, this.D, cVar);
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        return ((q6) create((ag.c) obj)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a6 A[RETURN] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        dj djVar = this.f4670e.f5414a;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f4666a;
        vf.r rVar = vf.r.f34459a;
        if (i4 == 0) {
            n5.y(obj);
            long j = this.f4667b;
            File file = this.f4669d;
            if (j <= 0 || !s5.r.o(this.f4668c)) {
                this.f4666a = 2;
                Object objB = djVar.b(this.f4671f, this.f4667b, file, this.C, 2147483648L, this.D, this);
                if (objB != aVar) {
                    objB = rVar;
                }
                if (objB == aVar) {
                    return aVar;
                }
            } else {
                File parentFile = file.getParentFile();
                kotlin.jvm.internal.m.c(parentFile);
                if (parentFile.getUsableSpace() < 67108864 + j) {
                    throw new sc("INSUFFICIENT_STORAGE", "Not enough storage to download the server pack.", wf.u.f35061a);
                }
                if (1 > j || j > 2147483648L) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                long jMin = Math.min(2147483648L, j + 65536);
                this.f4666a = 1;
                if (djVar.b(this.f4671f, -1L, file, this.C, jMin, this.D, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i4 != 1 && i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return rVar;
    }
}
