package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b7 extends cg.i implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3284a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f3286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f3289f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7(tc tcVar, boolean z2, Exception exc, kotlin.jvm.internal.c0 c0Var, h7 h7Var, xe.g gVar, ag.c cVar) {
        super(2, cVar);
        this.f3287d = tcVar;
        this.f3286c = z2;
        this.f3288e = exc;
        this.f3289f = c0Var;
        this.C = h7Var;
        this.D = gVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f3284a) {
            case 0:
                return new b7((tc) this.f3287d, this.f3286c, (Exception) this.f3288e, (kotlin.jvm.internal.c0) this.f3289f, (h7) this.C, (xe.g) this.D, cVar);
            case 1:
                return new b7(this.f3286c, (l0.t0) this.C, (l0.y0) this.D, cVar);
            case 2:
                return new b7((lf.j) this.C, (String) this.D, this.f3286c, cVar);
            default:
                b7 b7Var = new b7((kotlin.jvm.internal.a0) this.f3289f, (w3.x) this.C, this.D, this.f3286c, cVar);
                b7Var.f3288e = obj;
                return b7Var;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3284a) {
            case 0:
                return ((b7) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                ((b7) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 2:
                return ((b7) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((b7) create((w3.g0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:123:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:126:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:127:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:128:0x02ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:130:0x02f4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:132:0x030d -> B:83:0x01ad). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 898
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.b7.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7(kotlin.jvm.internal.a0 a0Var, w3.x xVar, Object obj, boolean z2, ag.c cVar) {
        super(2, cVar);
        this.f3289f = a0Var;
        this.C = xVar;
        this.D = obj;
        this.f3286c = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7(lf.j jVar, String str, boolean z2, ag.c cVar) {
        super(2, cVar);
        this.C = jVar;
        this.D = str;
        this.f3286c = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7(boolean z2, l0.t0 t0Var, l0.y0 y0Var, ag.c cVar) {
        super(2, cVar);
        this.f3286c = z2;
        this.C = t0Var;
        this.D = y0Var;
    }
}
