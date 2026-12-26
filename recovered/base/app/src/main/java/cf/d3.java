package cf;

import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d3 extends cg.i implements kg.e {
    public kg.c C;
    public Object D;
    public Collection E;
    public Iterator F;
    public h0 G;
    public File H;
    public Collection I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public /* synthetic */ Object O;
    public final /* synthetic */ g3 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ kg.c R;
    public final /* synthetic */ long S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.g f3470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f3472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f3473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LinkedHashMap f3474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinkedHashMap f3475f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(long j, ag.c cVar, g3 g3Var, String str, kg.c cVar2) {
        super(2, cVar);
        this.P = g3Var;
        this.Q = str;
        this.R = cVar2;
        this.S = j;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x025b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0137  */
    /* JADX WARN: Code duplicated, block: B:56:0x0181 A[PHI: r0 r2 r3 r4 r9 r12 r13
      0x0181: PHI (r0v14 long) = (r0v13 long), (r0v26 long) binds: [B:47:0x0135, B:52:0x0168] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r2v15 cf.h0) = (r2v13 cf.h0), (r2v22 cf.h0) binds: [B:47:0x0135, B:52:0x0168] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r3v6 cf.k0) = (r3v5 cf.k0), (r3v8 cf.k0) binds: [B:47:0x0135, B:52:0x0168] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v3 java.lang.String) binds: [B:47:0x0135, B:52:0x0168] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r9v11 cf.g3) = (r9v10 cf.g3), (r9v13 cf.g3) binds: [B:47:0x0135, B:52:0x0168] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r12v6 java.util.List) = (r12v5 java.util.List), (r12v8 java.util.List) binds: [B:47:0x0135, B:52:0x0168] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r13v5 java.util.LinkedHashMap) = (r13v4 java.util.LinkedHashMap), (r13v6 java.util.LinkedHashMap) binds: [B:47:0x0135, B:52:0x0168] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x0185  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0211  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x015b, code lost:
    
        if (r5 == r8) goto L73;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object j(java.util.LinkedHashMap r18, java.util.List r19, cf.g3 r20, java.lang.String r21, long r22, cg.c r24) throws org.json.JSONException, cf.be {
        /*
            Method dump skipped, instruction units count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.d3.j(java.util.LinkedHashMap, java.util.List, cf.g3, java.lang.String, long, cg.c):java.lang.Object");
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        d3 d3Var = new d3(this.S, cVar, this.P, this.Q, this.R);
        d3Var.O = obj;
        return d3Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((d3) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:107:0x0307  */
    /* JADX WARN: Code duplicated, block: B:110:0x0315 A[LOOP:12: B:106:0x0305->B:110:0x0315, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:123:0x0415 A[Catch: all -> 0x0430, TryCatch #11 {all -> 0x0430, blocks: (B:121:0x0407, B:123:0x0415, B:127:0x043a, B:134:0x044f, B:137:0x0454, B:133:0x044b, B:141:0x045a, B:142:0x045e, B:130:0x0445), top: B:297:0x0407, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:295:0x02b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:0x031a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x02ea A[Catch: all -> 0x046e, TRY_LEAVE, TryCatch #10 {all -> 0x046e, blocks: (B:93:0x02b3, B:95:0x02ea, B:104:0x0301, B:112:0x0322), top: B:295:0x02b3 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x02f0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v72 */
    /* JADX WARN: Type inference failed for: r1v73 */
    /* JADX WARN: Type inference failed for: r1v74 */
    /* JADX WARN: Type inference failed for: r1v75 */
    /* JADX WARN: Type inference failed for: r1v76 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r22v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r22v12 */
    /* JADX WARN: Type inference failed for: r22v9 */
    /* JADX WARN: Type inference failed for: r23v15 */
    /* JADX WARN: Type inference failed for: r23v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v11 */
    /* JADX WARN: Type inference failed for: r26v12 */
    /* JADX WARN: Type inference failed for: r26v13 */
    /* JADX WARN: Type inference failed for: r26v14 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v8 */
    /* JADX WARN: Type inference failed for: r26v9 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x0415 -> B:293:0x02ab). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r40) {
        /*
            Method dump skipped, instruction units count: 1829
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.d3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
