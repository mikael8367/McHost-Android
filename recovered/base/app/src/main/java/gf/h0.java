package gf;

import cf.al;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h0 extends cg.i implements kg.e {
    public int C;
    public int D;
    public int E;
    public final /* synthetic */ z F;
    public final /* synthetic */ kotlin.jvm.internal.c0 G;
    public final /* synthetic */ boolean H;
    public final /* synthetic */ String I;
    public final /* synthetic */ Boolean J;
    public final /* synthetic */ boolean K;
    public final /* synthetic */ al L;
    public final /* synthetic */ List M;
    public final /* synthetic */ xe.g N;
    public final /* synthetic */ boolean O;
    public final /* synthetic */ List P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f22440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ug.i1 f22441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ug.i1 f22442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f22443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f22444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f22445f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(z zVar, kotlin.jvm.internal.c0 c0Var, boolean z2, String str, Boolean bool, boolean z8, al alVar, List list, xe.g gVar, boolean z10, List list2, ag.c cVar) {
        super(2, cVar);
        this.F = zVar;
        this.G = c0Var;
        this.H = z2;
        this.I = str;
        this.J = bool;
        this.K = z8;
        this.L = alVar;
        this.M = list;
        this.N = gVar;
        this.O = z10;
        this.P = list2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new h0(this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((h0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0408  */
    /* JADX WARN: Code duplicated, block: B:114:0x0439  */
    /* JADX WARN: Code duplicated, block: B:132:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:138:0x04b7 A[PHI: r18
      0x04b7: PHI (r18v19 vf.r) = (r18v14 vf.r), (r18v14 vf.r), (r18v20 vf.r), (r18v21 vf.r), (r18v22 vf.r) binds: [B:118:0x0447, B:120:0x0451, B:136:0x04b0, B:182:0x04b7, B:128:0x047f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:140:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:151:0x04fe A[PHI: r18
      0x04fe: PHI (r18v16 vf.r) = (r18v17 vf.r), (r18v18 vf.r), (r18v19 vf.r), (r18v19 vf.r) binds: [B:149:0x04f7, B:185:0x04fe, B:139:0x04b9, B:141:0x04c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:153:0x0515  */
    /* JADX WARN: Code duplicated, block: B:158:0x0560  */
    /* JADX WARN: Code duplicated, block: B:173:0x0585  */
    /* JADX WARN: Code duplicated, block: B:178:0x0481 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0537 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x043b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:? A[LOOP:0: B:109:0x0402->B:199:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:55:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x022d  */
    /* JADX WARN: Code duplicated, block: B:63:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:67:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:69:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:72:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:76:0x02de  */
    /* JADX WARN: Code duplicated, block: B:78:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x0347  */
    /* JADX WARN: Code duplicated, block: B:90:0x0388  */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x04ab, code lost:
    
        if (r0 == r9) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x04f3, code lost:
    
        if (r0 == r9) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0535, code lost:
    
        if (ug.e0.P(r0, r1, r56) == r9) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x033d, code lost:
    
        if (ug.e0.P(bh.d.f2868b, new af.t1(r6, r23, r10, r5, r8, (ag.c) null, 3), r56) == r9) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x038a, code lost:
    
        if (r4 == r9) goto L155;
     */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r57) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gf.h0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
