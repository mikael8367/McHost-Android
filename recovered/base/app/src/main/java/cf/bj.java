package cf;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class bj extends cg.i implements kg.e {
    public kotlin.jvm.internal.b0 C;
    public List D;
    public Closeable E;
    public uf F;
    public Closeable G;
    public FileOutputStream H;
    public byte[] I;
    public long J;
    public long K;
    public int L;
    public int M;
    public int N;
    public int O;
    public /* synthetic */ Object P;
    public final /* synthetic */ RealCall Q;
    public final /* synthetic */ kotlin.jvm.internal.c0 R;
    public final /* synthetic */ kg.c S;
    public final /* synthetic */ long T;
    public final /* synthetic */ long U;
    public final /* synthetic */ dj V;
    public final /* synthetic */ kg.f W;
    public final /* synthetic */ File X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ug.i1 f3319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kg.f f3321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public File f3322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ResponseBody f3323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public kotlin.jvm.internal.b0 f3324f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj(RealCall realCall, kotlin.jvm.internal.c0 c0Var, kg.c cVar, long j, long j10, dj djVar, kg.f fVar, File file, ag.c cVar2) {
        super(2, cVar2);
        this.Q = realCall;
        this.R = c0Var;
        this.S = cVar;
        this.T = j;
        this.U = j10;
        this.V = djVar;
        this.W = fVar;
        this.X = file;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        bj bjVar = new bj(this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, cVar);
        bjVar.P = obj;
        return bjVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((bj) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0356 A[Catch: all -> 0x0360, TRY_LEAVE, TryCatch #0 {, blocks: (B:116:0x034c, B:117:0x0350, B:119:0x0356), top: B:220:0x034c, outer: #13 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0368 A[Catch: all -> 0x037b, TryCatch #13 {all -> 0x037b, blocks: (B:114:0x0348, B:115:0x034b, B:123:0x0363, B:126:0x0368, B:129:0x036f, B:130:0x037a, B:133:0x037e, B:141:0x0395, B:136:0x0388, B:153:0x03ec, B:154:0x03ed, B:116:0x034c, B:117:0x0350, B:119:0x0356), top: B:243:0x0348, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0387  */
    /* JADX WARN: Code duplicated, block: B:136:0x0388 A[Catch: all -> 0x037b, TryCatch #13 {all -> 0x037b, blocks: (B:114:0x0348, B:115:0x034b, B:123:0x0363, B:126:0x0368, B:129:0x036f, B:130:0x037a, B:133:0x037e, B:141:0x0395, B:136:0x0388, B:153:0x03ec, B:154:0x03ed, B:116:0x034c, B:117:0x0350, B:119:0x0356), top: B:243:0x0348, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0390  */
    /* JADX WARN: Code duplicated, block: B:139:0x0393  */
    /* JADX WARN: Code duplicated, block: B:144:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:182:0x0430 A[Catch: all -> 0x043a, TRY_LEAVE, TryCatch #11 {, blocks: (B:179:0x0426, B:180:0x042a, B:182:0x0430), top: B:239:0x0426, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:220:0x034c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x0426 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x032f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x0216 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:70:0x020d  */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x03e1, code lost:
    
        if (ug.e0.l(r7, r36) == r4) goto L218;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v17 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v22 */
    /* JADX WARN: Type inference failed for: r25v23 */
    /* JADX WARN: Type inference failed for: r25v24 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v33, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v5, types: [okhttp3.Response] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v29, types: [bg.a] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v72 */
    /* JADX WARN: Type inference failed for: r4v73 */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Type inference failed for: r4v75 */
    /* JADX WARN: Type inference failed for: r4v76 */
    /* JADX WARN: Type inference failed for: r4v77 */
    /* JADX WARN: Type inference failed for: r4v78 */
    /* JADX WARN: Type inference failed for: r4v79 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v80 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [ug.i1] */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x02ac -> B:260:0x02be). Please report as a decompilation issue!!! */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.bj.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
