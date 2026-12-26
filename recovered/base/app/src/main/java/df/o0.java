package df;

import android.content.Context;
import cf.ea;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 extends cg.i implements kg.e {
    public final /* synthetic */ af.l3 C;
    public final /* synthetic */ File D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n0 f20074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f20076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f20077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f20078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f20079f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(long j, Context context, String str, af.l3 l3Var, File file, ag.c cVar) {
        super(2, cVar);
        ea eaVar = ea.f3599a;
        this.f20077d = j;
        this.f20078e = context;
        this.f20079f = str;
        this.C = l3Var;
        this.D = file;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        ea eaVar = ea.f3599a;
        o0 o0Var = new o0(this.f20077d, this.f20078e, this.f20079f, this.C, this.D, cVar);
        o0Var.f20076c = obj;
        return o0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((o0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:83:0x012a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0135  */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00cf, code lost:
    
        if (r0 == r4) goto L74;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x0090, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [df.n0] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8, types: [df.n0] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v6, types: [df.n0] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: df.o0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
