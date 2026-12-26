package df;

import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u2 extends cg.i implements kg.e {
    public long C;
    public long D;
    public int E;
    public int F;
    public /* synthetic */ Object G;
    public final /* synthetic */ ServerService H;
    public final /* synthetic */ ServerProcess I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.g f20209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public cf.t3 f20210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ServerService f20211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f20212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f20213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public File f20214f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(ServerService serverService, ServerProcess serverProcess, ag.c cVar) {
        super(2, cVar);
        this.H = serverService;
        this.I = serverProcess;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        u2 u2Var = new u2(this.H, this.I, cVar);
        u2Var.G = obj;
        return u2Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((u2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0060 A[PHI: r0 r1 r3 r8 r11 r13 r15
      0x0060: PHI (r0v7 ug.c0) = (r0v14 ug.c0), (r0v1 ug.c0) binds: [B:24:0x00a4, B:12:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r1v3 long) = (r1v8 long), (r1v18 long) binds: [B:24:0x00a4, B:12:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r3v3 java.lang.Object) = (r3v10 java.lang.Object), (r3v23 java.lang.Object) binds: [B:24:0x00a4, B:12:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r8v4 xe.g) = (r8v7 xe.g), (r8v0 xe.g) binds: [B:24:0x00a4, B:12:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r11v3 int) = (r11v11 int), (r11v0 int) binds: [B:24:0x00a4, B:12:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r13v3 int) = (r13v7 int), (r13v0 int) binds: [B:24:0x00a4, B:12:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r15v2 ??) = (r15v12 ??), (r15v10 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) binds: [B:24:0x00a4, B:12:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x0075  */
    /* JADX WARN: Code duplicated, block: B:21:0x0092 A[PHI: r0 r1 r8 r11 r13 r15
      0x0092: PHI (r0v14 ug.c0) = (r0v16 ug.c0), (r0v1 ug.c0) binds: [B:19:0x008e, B:14:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r1v8 long) = (r1v9 long), (r1v17 long) binds: [B:19:0x008e, B:14:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r8v7 xe.g) = (r8v8 xe.g), (r8v0 xe.g) binds: [B:19:0x008e, B:14:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r11v11 int) = (r11v12 int), (r11v0 int) binds: [B:19:0x008e, B:14:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r13v7 int) = (r13v8 int), (r13v0 int) binds: [B:19:0x008e, B:14:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r15v5 ??) = (r15v11 ??), (r15v9 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) binds: [B:19:0x008e, B:14:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x00af  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:43:0x0129  */
    /* JADX WARN: Code duplicated, block: B:46:0x0131  */
    /* JADX WARN: Code duplicated, block: B:48:0x0139  */
    /* JADX WARN: Code duplicated, block: B:51:0x0162  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [android.content.Context, com.mcdroid.service.ServerService] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [cf.t3, com.mcdroid.service.ServerService, java.io.File, java.lang.String, xe.g] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r8v10, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00eb -> B:16:0x006f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0131 -> B:47:0x0136). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0162 -> B:52:0x0167). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r37) {
        /*
            Method dump skipped, instruction units count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: df.u2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
