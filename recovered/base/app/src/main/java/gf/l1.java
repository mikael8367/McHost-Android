package gf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l2 f22554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xe.g f22555d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l1(l2 l2Var, xe.g gVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22552a = i4;
        this.f22554c = l2Var;
        this.f22555d = gVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22552a) {
            case 0:
                return new l1(this.f22554c, this.f22555d, cVar, 0);
            case 1:
                return new l1(this.f22554c, this.f22555d, cVar, 1);
            case 2:
                return new l1(this.f22554c, this.f22555d, cVar, 2);
            case 3:
                return new l1(this.f22554c, this.f22555d, cVar, 3);
            default:
                return new l1(this.f22554c, this.f22555d, cVar, 4);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f22552a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((l1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:158:0x031a  */
    /* JADX WARN: Code duplicated, block: B:161:0x032d  */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02e5, code lost:
    
        if (kotlin.jvm.internal.m.a((r0 == null || (r1 = r0.f18785f) == null || (r1 = r1.f18728a) == null) ? null : r1.f35954a, r11) != false) goto L151;
     */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 1022
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gf.l1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
