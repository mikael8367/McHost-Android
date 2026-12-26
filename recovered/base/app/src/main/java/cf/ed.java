package cf;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ed extends cg.i implements kg.e {
    public kotlin.jvm.internal.b0 C;
    public kg.e D;
    public uf E;
    public Closeable F;
    public FileOutputStream G;
    public byte[] H;
    public int I;
    public int J;
    public long K;
    public int L;
    public /* synthetic */ Object M;
    public final /* synthetic */ uf N;
    public final /* synthetic */ List O;
    public final /* synthetic */ File P;
    public final /* synthetic */ od Q;
    public final /* synthetic */ kotlin.jvm.internal.b0 R;
    public final /* synthetic */ Long S;
    public final /* synthetic */ File T;
    public final /* synthetic */ kotlin.jvm.internal.b0 U;
    public final /* synthetic */ a0.j V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ug.i1 f3609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Closeable f3610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public od f3611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlin.jvm.internal.b0 f3612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f3613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public File f3614f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed(uf ufVar, List list, File file, od odVar, kotlin.jvm.internal.b0 b0Var, Long l10, File file2, kotlin.jvm.internal.b0 b0Var2, a0.j jVar, ag.c cVar) {
        super(2, cVar);
        this.N = ufVar;
        this.O = list;
        this.P = file;
        this.Q = odVar;
        this.R = b0Var;
        this.S = l10;
        this.T = file2;
        this.U = b0Var2;
        this.V = jVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        ed edVar = new ed(this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, cVar);
        edVar.M = obj;
        return edVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((ed) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x00bf A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x009e A[Catch: all -> 0x00c3, TryCatch #0 {all -> 0x00c3, blocks: (B:20:0x0098, B:22:0x009e, B:25:0x00b6, B:32:0x00c9, B:36:0x00d7, B:38:0x00db, B:40:0x00ec), top: B:92:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [int] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r13v5, types: [cf.uf] */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v4, types: [cf.uf] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0158 -> B:107:0x0165). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:116:0x01b3
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instruction units count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.ed.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
