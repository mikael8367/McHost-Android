package af;

import cf.wa;
import java.io.File;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l3 extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f676f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(wa waVar, String str, ag.c cVar) {
        super(1, cVar);
        this.f671a = 6;
        this.f675e = waVar;
        this.f676f = str;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [cg.i, kg.e] */
    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        switch (this.f671a) {
            case 0:
                return new l3((kg.e) this.f673c, (c3) this.f674d, (l0.t0) this.f675e, (l0.t0) this.f676f, cVar, 0);
            case 1:
                return new l3((bf.e) this.f674d, (bf.g2) this.f675e, (bf.l0) this.f676f, cVar, 1);
            case 2:
                return new l3((Set) this.f673c, (bf.p3) this.f674d, (String) this.f675e, (Integer) this.f676f, cVar, 2);
            case 3:
                return new l3((bf.p3) this.f673c, (String) this.f674d, (String) this.f675e, (Set) this.f676f, cVar, 3);
            case 4:
                return new l3((cf.w1) this.f673c, (String) this.f674d, (String) this.f675e, (List) this.f676f, cVar, 4);
            case 5:
                return new l3((cf.v2) this.f673c, (cf.w2) this.f674d, (File) this.f675e, (kg.f) this.f676f, cVar, 5);
            case 6:
                return new l3((wa) this.f675e, (String) this.f676f, cVar);
            case 7:
                return new l3((wa) this.f674d, (String) this.f675e, (df.g3) this.f676f, cVar, 7);
            case 8:
                return new l3((qf.r0) this.f674d, (String) this.f675e, (String) this.f676f, cVar, 8);
            case 9:
                return new l3((qf.r0) this.f674d, (String) this.f675e, (String) this.f676f, cVar, 9);
            case 10:
                return new l3((kotlin.jvm.internal.c0) this.f674d, (w3.x) this.f675e, (kotlin.jvm.internal.a0) this.f676f, cVar, 10);
            default:
                return new l3((w3.x) this.f674d, (ag.h) this.f675e, (cg.i) this.f676f, cVar);
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        ag.c cVar = (ag.c) obj;
        switch (this.f671a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
        }
        return ((l3) create(cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0237 A[Catch: all -> 0x0247, TRY_LEAVE, TryCatch #4 {all -> 0x0247, blocks: (B:108:0x021e, B:110:0x0237), top: B:331:0x021e }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0242  */
    /* JADX WARN: Code duplicated, block: B:123:0x0255  */
    /* JADX WARN: Code duplicated, block: B:151:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:152:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:204:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:208:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:217:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:22:0x0070  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Code duplicated, block: B:331:0x021e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x010a, code lost:
    
        if (r0 == r2) goto L61;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v84, types: [com.google.firebase.auth.FirebaseAuth] */
    /* JADX WARN: Type inference failed for: r12v17, types: [cg.i, kg.e] */
    /* JADX WARN: Type inference failed for: r15v8, types: [cf.wa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r17v2, types: [xe.g] */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47, types: [ab.d] */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v53, types: [ab.d] */
    /* JADX WARN: Type inference failed for: r3v87 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r4v18, types: [xe.g] */
    /* JADX WARN: Type inference failed for: r4v32, types: [ab.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v64 */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1752
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.l3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l3(Object obj, Object obj2, Object obj3, ag.c cVar, int i4) {
        super(1, cVar);
        this.f671a = i4;
        this.f674d = obj;
        this.f675e = obj2;
        this.f676f = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l3(Object obj, Object obj2, Object obj3, Object obj4, ag.c cVar, int i4) {
        super(1, cVar);
        this.f671a = i4;
        this.f673c = obj;
        this.f674d = obj2;
        this.f675e = obj3;
        this.f676f = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public l3(w3.x xVar, ag.h hVar, kg.e eVar, ag.c cVar) {
        super(1, cVar);
        this.f671a = 11;
        this.f674d = xVar;
        this.f675e = hVar;
        this.f676f = (cg.i) eVar;
    }
}
