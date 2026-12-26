package z;

import v.y0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends cg.i implements kg.e {
    public int C;
    public int D;
    public /* synthetic */ Object E;
    public final /* synthetic */ int F;
    public final /* synthetic */ m2.b G;
    public final /* synthetic */ oj.a H;
    public final /* synthetic */ int I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.x f36832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f36833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlin.jvm.internal.a0 f36834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f36835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f36836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f36837f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(int i4, m2.b bVar, oj.a aVar, int i10, ag.c cVar) {
        super(2, cVar);
        this.F = i4;
        this.G = bVar;
        this.H = aVar;
        this.I = i10;
    }

    public static final boolean j(boolean z2, oj.a aVar, int i4, int i10) {
        if (z2) {
            if (((y.v) aVar.f28842b).h() > i4) {
                return true;
            }
            y.v vVar = (y.v) aVar.f28842b;
            return vVar.h() == i4 && vVar.i() > i10;
        }
        if (((y.v) aVar.f28842b).h() < i4) {
            return true;
        }
        y.v vVar2 = (y.v) aVar.f28842b;
        return vVar2.h() == i4 && vVar2.i() < i10;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        i iVar = new i(this.F, this.G, this.H, this.I, cVar);
        iVar.E = obj;
        return iVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((i) create((y0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ac A[Catch: g -> 0x00d1, TryCatch #3 {g -> 0x00d1, blocks: (B:24:0x00a8, B:26:0x00ac, B:28:0x00b8, B:30:0x00c4, B:40:0x00dd), top: B:89:0x00a8 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00c4 A[Catch: g -> 0x00d1, TryCatch #3 {g -> 0x00d1, blocks: (B:24:0x00a8, B:26:0x00ac, B:28:0x00b8, B:30:0x00c4, B:40:0x00dd), top: B:89:0x00a8 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00da  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    /* JADX WARN: Code duplicated, block: B:45:0x010d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0117  */
    /* JADX WARN: Code duplicated, block: B:50:0x011c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0164  */
    /* JADX WARN: Code duplicated, block: B:58:0x0166  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2, types: [v.y0] */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3, types: [v.y0] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0166 -> B:84:0x016d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instruction units count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
