package cf;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k5 extends cg.i implements kg.e {
    public final /* synthetic */ Object C;
    public Object D;
    public final /* synthetic */ Object E;
    public Object F;
    public Object G;
    public final /* synthetic */ Object H;
    public final /* synthetic */ Object I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4120a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f4123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f4125f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(Context context, String str, q3 q3Var, gf.z zVar, xe.g gVar, l0.t0 t0Var, l0.t0 t0Var2, ag.c cVar) {
        super(2, cVar);
        this.D = context;
        this.C = str;
        this.E = q3Var;
        this.F = zVar;
        this.G = gVar;
        this.H = t0Var;
        this.I = t0Var2;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0072 A[Catch: all -> 0x0024, TRY_ENTER, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x001f, B:35:0x0072, B:37:0x007f, B:38:0x008a), top: B:46:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x007f A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x001f, B:35:0x0072, B:37:0x007f, B:38:0x008a), top: B:46:0x0017 }] */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00be, code lost:
    
        if (cf.fd.j(r1, r13, r3, r4, r5, r6, r7, r12) == r10) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object j(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.k5.j(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00de  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x0117  */
    /* JADX WARN: Code duplicated, block: B:44:0x011b  */
    /* JADX WARN: Code duplicated, block: B:52:0x012d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0133  */
    /* JADX WARN: Code duplicated, block: B:57:0x0135  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b7, code lost:
    
        if (r14 == r2) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.File] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object k(java.lang.Object r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.k5.k(java.lang.Object):java.lang.Object");
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f4120a) {
            case 0:
                return new k5((w) this.f4124e, (l5) this.C, (Context) this.E, (kg.c) this.H, (kg.c) this.I, cVar);
            case 1:
                return new k5((m6) this.f4125f, (c0) this.C, (Mutex) this.f4122c, (Set) this.D, (LinkedHashMap) this.E, (LinkedHashMap) this.F, (wg.u) this.G, (dk) this.H, (List) this.I, cVar);
            case 2:
                k5 k5Var = new k5((Context) this.D, (String) this.C, (q3) this.E, (gf.z) this.F, (xe.g) this.G, (l0.t0) this.H, (l0.t0) this.I, cVar);
                k5Var.f4125f = obj;
                return k5Var;
            default:
                return new k5((gf.z) this.f4122c, (String) this.f4123d, (l0.t0) this.f4124e, (l0.t0) this.f4125f, (l0.t0) this.C, (l0.t0) this.D, (l0.x0) this.E, (l0.t0) this.F, (l0.t0) this.G, (l0.t0) this.H, (l0.x0) this.I, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f4120a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((k5) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x04d3 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object, java.util.Map] */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.k5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(w wVar, l5 l5Var, Context context, kg.c cVar, kg.c cVar2, ag.c cVar3) {
        super(2, cVar3);
        this.f4124e = wVar;
        this.C = l5Var;
        this.E = context;
        this.H = cVar;
        this.I = cVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(m6 m6Var, c0 c0Var, Mutex mutex, Set set, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, wg.u uVar, dk dkVar, List list, ag.c cVar) {
        super(2, cVar);
        this.f4125f = m6Var;
        this.C = c0Var;
        this.f4122c = mutex;
        this.D = set;
        this.E = linkedHashMap;
        this.F = linkedHashMap2;
        this.G = uVar;
        this.H = dkVar;
        this.I = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(gf.z zVar, String str, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.x0 x0Var, l0.t0 t0Var5, l0.t0 t0Var6, l0.t0 t0Var7, l0.x0 x0Var2, ag.c cVar) {
        super(2, cVar);
        this.f4122c = zVar;
        this.f4123d = str;
        this.f4124e = t0Var;
        this.f4125f = t0Var2;
        this.C = t0Var3;
        this.D = t0Var4;
        this.E = x0Var;
        this.F = t0Var5;
        this.G = t0Var6;
        this.H = t0Var7;
        this.I = x0Var2;
    }
}
