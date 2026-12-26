package cf;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class de extends cg.i implements kg.c {
    public final /* synthetic */ we.d C;
    public final /* synthetic */ List D;
    public final /* synthetic */ String E;
    public final /* synthetic */ String F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public we.d f3533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f3535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f3538f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de(List list, we.d dVar, List list2, String str, String str2, ag.c cVar) {
        super(1, cVar);
        this.f3538f = list;
        this.C = dVar;
        this.D = list2;
        this.E = str;
        this.F = str2;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new de(this.f3538f, this.C, this.D, this.E, this.F, cVar);
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        return ((de) create((ag.c) obj)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0087  */
    /* JADX WARN: Code duplicated, block: B:26:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bf A[PHI: r2
      0x00bf: PHI (r2v15 java.lang.Object) = (r2v14 java.lang.Object), (r2v27 java.lang.Object) binds: [B:28:0x00bc, B:13:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00de  */
    /* JADX WARN: Code duplicated, block: B:39:0x010a  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
    
        if (cf.th.J(r23, (com.mcdroid.data.db.AppDatabase_Impl) r15.f34990b, new af.s2(r14, 3, r5), false, true) == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0123, code lost:
    
        if (cf.th.J(r23, (com.mcdroid.data.db.AppDatabase_Impl) r12.f34990b, new lf.k6(10, r12, r2), false, true) == r1) goto L41;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x007e -> B:22:0x0082). Please report as a decompilation issue!!! */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.de.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
