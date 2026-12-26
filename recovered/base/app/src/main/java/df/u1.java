package df;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.system.Os;
import android.system.OsConstants;
import cf.l5;
import cf.n5;
import cf.th;
import cf.uj;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.util.NativeProcess;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u1 extends cg.i implements kg.e {
    public int C;
    public final /* synthetic */ ServerProcess D;
    public Serializable E;
    public /* synthetic */ Object F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20203a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public File f20204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f20205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f20208f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(ServerProcess serverProcess, ag.c cVar) {
        super(2, cVar);
        this.D = serverProcess;
    }

    /* JADX WARN: Code duplicated, block: B:161:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:165:0x0323  */
    /* JADX WARN: Code duplicated, block: B:166:0x0325 A[Catch: f2 -> 0x0371, all -> 0x0374, Exception -> 0x0377, CancellationException -> 0x037a, PHI: r2 r5 r10 r12 r15
      0x0325: PHI (r2v71 int) = (r2v68 int), (r2v77 int) binds: [B:164:0x0321, B:52:0x00c5] A[DONT_GENERATE, DONT_INLINE]
      0x0325: PHI (r5v12 long) = (r5v10 long), (r5v13 long) binds: [B:164:0x0321, B:52:0x00c5] A[DONT_GENERATE, DONT_INLINE]
      0x0325: PHI (r10v11 int) = (r10v9 int), (r10v12 int) binds: [B:164:0x0321, B:52:0x00c5] A[DONT_GENERATE, DONT_INLINE]
      0x0325: PHI (r12v9 ??) = (r12v16 ??), (r12v11 ??) binds: [B:164:0x0321, B:52:0x00c5] A[DONT_GENERATE, DONT_INLINE]
      0x0325: PHI (r15v30 ??) = (r15v57 ??), (r15v31 ??) binds: [B:164:0x0321, B:52:0x00c5] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #48 {all -> 0x0374, blocks: (B:250:0x0464, B:252:0x0474, B:254:0x047e, B:256:0x0486, B:258:0x048e, B:260:0x0496, B:262:0x04a0, B:265:0x04d7, B:267:0x04f0, B:266:0x04e4, B:296:0x055c, B:307:0x05a3, B:309:0x05a7, B:232:0x0400, B:234:0x040c, B:236:0x0412, B:238:0x041c, B:241:0x0424, B:243:0x0436, B:245:0x044c, B:244:0x0448, B:276:0x0533, B:277:0x0538, B:278:0x0539, B:279:0x053e, B:227:0x03e5, B:166:0x0325, B:163:0x02fc), top: B:331:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0342  */
    /* JADX WARN: Code duplicated, block: B:173:0x0360  */
    /* JADX WARN: Code duplicated, block: B:225:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:227:0x03e5 A[Catch: f2 -> 0x0371, all -> 0x0374, Exception -> 0x0377, CancellationException -> 0x037a, TRY_ENTER, TryCatch #48 {all -> 0x0374, blocks: (B:250:0x0464, B:252:0x0474, B:254:0x047e, B:256:0x0486, B:258:0x048e, B:260:0x0496, B:262:0x04a0, B:265:0x04d7, B:267:0x04f0, B:266:0x04e4, B:296:0x055c, B:307:0x05a3, B:309:0x05a7, B:232:0x0400, B:234:0x040c, B:236:0x0412, B:238:0x041c, B:241:0x0424, B:243:0x0436, B:245:0x044c, B:244:0x0448, B:276:0x0533, B:277:0x0538, B:278:0x0539, B:279:0x053e, B:227:0x03e5, B:166:0x0325, B:163:0x02fc), top: B:331:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:229:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:230:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:232:0x0400 A[Catch: f2 -> 0x0371, all -> 0x0374, Exception -> 0x0377, CancellationException -> 0x037a, PHI: r2 r5 r15
      0x0400: PHI (r2v98 int) = (r2v96 int), (r2v99 int) binds: [B:226:0x03e3, B:231:0x03ff] A[DONT_GENERATE, DONT_INLINE]
      0x0400: PHI (r5v24 ??) = (r5v22 ??), (r5v26 ??) binds: [B:226:0x03e3, B:231:0x03ff] A[DONT_GENERATE, DONT_INLINE]
      0x0400: PHI (r15v40 ??) = (r15v38 ??), (r15v41 ??) binds: [B:226:0x03e3, B:231:0x03ff] A[DONT_GENERATE, DONT_INLINE], TryCatch #48 {all -> 0x0374, blocks: (B:250:0x0464, B:252:0x0474, B:254:0x047e, B:256:0x0486, B:258:0x048e, B:260:0x0496, B:262:0x04a0, B:265:0x04d7, B:267:0x04f0, B:266:0x04e4, B:296:0x055c, B:307:0x05a3, B:309:0x05a7, B:232:0x0400, B:234:0x040c, B:236:0x0412, B:238:0x041c, B:241:0x0424, B:243:0x0436, B:245:0x044c, B:244:0x0448, B:276:0x0533, B:277:0x0538, B:278:0x0539, B:279:0x053e, B:227:0x03e5, B:166:0x0325, B:163:0x02fc), top: B:331:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x040c A[Catch: f2 -> 0x0371, all -> 0x0374, Exception -> 0x0377, CancellationException -> 0x037a, TryCatch #48 {all -> 0x0374, blocks: (B:250:0x0464, B:252:0x0474, B:254:0x047e, B:256:0x0486, B:258:0x048e, B:260:0x0496, B:262:0x04a0, B:265:0x04d7, B:267:0x04f0, B:266:0x04e4, B:296:0x055c, B:307:0x05a3, B:309:0x05a7, B:232:0x0400, B:234:0x040c, B:236:0x0412, B:238:0x041c, B:241:0x0424, B:243:0x0436, B:245:0x044c, B:244:0x0448, B:276:0x0533, B:277:0x0538, B:278:0x0539, B:279:0x053e, B:227:0x03e5, B:166:0x0325, B:163:0x02fc), top: B:331:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:252:0x0474 A[Catch: f2 -> 0x0371, all -> 0x0374, Exception -> 0x0377, CancellationException -> 0x037a, TryCatch #48 {all -> 0x0374, blocks: (B:250:0x0464, B:252:0x0474, B:254:0x047e, B:256:0x0486, B:258:0x048e, B:260:0x0496, B:262:0x04a0, B:265:0x04d7, B:267:0x04f0, B:266:0x04e4, B:296:0x055c, B:307:0x05a3, B:309:0x05a7, B:232:0x0400, B:234:0x040c, B:236:0x0412, B:238:0x041c, B:241:0x0424, B:243:0x0436, B:245:0x044c, B:244:0x0448, B:276:0x0533, B:277:0x0538, B:278:0x0539, B:279:0x053e, B:227:0x03e5, B:166:0x0325, B:163:0x02fc), top: B:331:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:265:0x04d7 A[Catch: f2 -> 0x0371, all -> 0x0374, Exception -> 0x0377, CancellationException -> 0x037a, TryCatch #48 {all -> 0x0374, blocks: (B:250:0x0464, B:252:0x0474, B:254:0x047e, B:256:0x0486, B:258:0x048e, B:260:0x0496, B:262:0x04a0, B:265:0x04d7, B:267:0x04f0, B:266:0x04e4, B:296:0x055c, B:307:0x05a3, B:309:0x05a7, B:232:0x0400, B:234:0x040c, B:236:0x0412, B:238:0x041c, B:241:0x0424, B:243:0x0436, B:245:0x044c, B:244:0x0448, B:276:0x0533, B:277:0x0538, B:278:0x0539, B:279:0x053e, B:227:0x03e5, B:166:0x0325, B:163:0x02fc), top: B:331:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:266:0x04e4 A[Catch: f2 -> 0x0371, all -> 0x0374, Exception -> 0x0377, CancellationException -> 0x037a, TryCatch #48 {all -> 0x0374, blocks: (B:250:0x0464, B:252:0x0474, B:254:0x047e, B:256:0x0486, B:258:0x048e, B:260:0x0496, B:262:0x04a0, B:265:0x04d7, B:267:0x04f0, B:266:0x04e4, B:296:0x055c, B:307:0x05a3, B:309:0x05a7, B:232:0x0400, B:234:0x040c, B:236:0x0412, B:238:0x041c, B:241:0x0424, B:243:0x0436, B:245:0x044c, B:244:0x0448, B:276:0x0533, B:277:0x0538, B:278:0x0539, B:279:0x053e, B:227:0x03e5, B:166:0x0325, B:163:0x02fc), top: B:331:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:269:0x050a  */
    /* JADX WARN: Code duplicated, block: B:298:0x0578  */
    /* JADX WARN: Code duplicated, block: B:303:0x059c  */
    /* JADX WARN: Code duplicated, block: B:311:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:317:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:318:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:322:0x05df  */
    /* JADX WARN: Code duplicated, block: B:372:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0150  */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x052a, code lost:
    
        if (ug.e0.P(r0, r3, r28) == r8) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0599, code lost:
    
        if (ug.e0.P(r0, r3, r28) == r8) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x05d0, code lost:
    
        if (ug.e0.P(r0, r3, r28) == r8) goto L326;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0069: MOVE (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:106), block:B:27:0x0069 */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x006c: MOVE (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:109), block:B:29:0x006c */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x006f: MOVE (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:112), block:B:31:0x006f */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0071: MOVE (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:114), block:B:32:0x0071 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00f2: MOVE (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:243), block:B:64:0x00f2 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00f6: MOVE (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:247), block:B:66:0x00f6 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00fa: MOVE (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:251), block:B:68:0x00fa */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00fd: MOVE (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:254), block:B:69:0x00fd */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [ag.c, java.io.File, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v28, types: [java.io.File, java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v29 */
    /* JADX WARN: Type inference failed for: r15v3, types: [ag.c, java.io.File, java.io.Serializable, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v30, types: [java.io.File, java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r15v32, types: [java.io.File, java.io.Serializable, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v33 */
    /* JADX WARN: Type inference failed for: r15v34 */
    /* JADX WARN: Type inference failed for: r15v35, types: [java.io.File, java.io.Serializable, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v36 */
    /* JADX WARN: Type inference failed for: r15v37 */
    /* JADX WARN: Type inference failed for: r15v38, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v39 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v40, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v41 */
    /* JADX WARN: Type inference failed for: r15v42 */
    /* JADX WARN: Type inference failed for: r15v43, types: [ag.c, java.io.File, java.io.Serializable, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v44 */
    /* JADX WARN: Type inference failed for: r15v45 */
    /* JADX WARN: Type inference failed for: r15v46 */
    /* JADX WARN: Type inference failed for: r15v47 */
    /* JADX WARN: Type inference failed for: r15v48 */
    /* JADX WARN: Type inference failed for: r15v49 */
    /* JADX WARN: Type inference failed for: r15v50 */
    /* JADX WARN: Type inference failed for: r15v51 */
    /* JADX WARN: Type inference failed for: r15v52 */
    /* JADX WARN: Type inference failed for: r15v53 */
    /* JADX WARN: Type inference failed for: r15v54 */
    /* JADX WARN: Type inference failed for: r15v55 */
    /* JADX WARN: Type inference failed for: r15v56 */
    /* JADX WARN: Type inference failed for: r15v57 */
    /* JADX WARN: Type inference failed for: r15v58 */
    /* JADX WARN: Type inference failed for: r15v6, types: [ag.c, java.io.File, java.io.Serializable, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.mcdroid.service.ServerProcess, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v118 */
    /* JADX WARN: Type inference failed for: r2v39, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v40, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v47, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v60, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v78, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v89, types: [int] */
    /* JADX WARN: Type inference failed for: r2v95 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v40, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v41, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v43, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20, types: [cf.vk] */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v22, types: [int] */
    /* JADX WARN: Type inference failed for: r5v24, types: [int] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26, types: [int] */
    /* JADX WARN: Type inference failed for: r9v63 */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object j(java.lang.Object r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: df.u1.j(java.lang.Object):java.lang.Object");
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f20203a) {
            case 0:
                return new u1(this.D, (File) this.F, cVar);
            default:
                u1 u1Var = new u1(this.D, cVar);
                u1Var.F = obj;
                return u1Var;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f20203a) {
            case 0:
                break;
        }
        return ((u1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0248 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x01d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x026f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0266 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x01c9 A[Catch: all -> 0x01f4, TRY_LEAVE, TryCatch #1 {all -> 0x01f4, blocks: (B:54:0x01c1, B:56:0x01c9), top: B:107:0x01c1 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01ec A[LOOP:0: B:107:0x01c1->B:61:0x01ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x020a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0222 A[LOOP:2: B:79:0x021c->B:81:0x0222, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x022f  */
    /* JADX WARN: Code duplicated, block: B:86:0x023f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0258  */
    /* JADX WARN: Code duplicated, block: B:97:0x0260 A[LOOP:1: B:94:0x0256->B:97:0x0260, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x0266  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        File file;
        String str;
        cf.w wVarG;
        boolean z2;
        String str2;
        int i4;
        int i10;
        int i11;
        int i12;
        long jElapsedRealtime;
        int i13;
        Throwable th2;
        int i14;
        List list;
        int i15;
        Iterator it;
        boolean z8;
        int iNativeWaitpid;
        switch (this.f20203a) {
            case 0:
                return j(obj);
            default:
                ServerProcess serverProcess = this.D;
                Context context = serverProcess.f18732c;
                xe.g gVar = serverProcess.f18728a;
                File file2 = serverProcess.f18730b;
                ug.c0 c0Var = (ug.c0) this.F;
                bg.a aVar = bg.a.f2840a;
                int i16 = this.C;
                if (i16 == 0) {
                    n5.y(obj);
                    if (gVar.f35958e != xe.k.f35995a || gVar.E != null) {
                        return Boolean.FALSE;
                    }
                    String str3 = gVar.f35972t;
                    if (str3 == null) {
                        str3 = "server.jar";
                    }
                    file = new File(file2, str3);
                    sg.i iVar = cf.f.f3643a;
                    vf.l lVarG = cf.f.g(file);
                    if (lVarG == null || (str = (String) lVarG.f34457c) == null) {
                        return Boolean.FALSE;
                    }
                    if (!new File(new File(file2, "cache"), str).isFile() || new File(file2, "versions").isDirectory()) {
                        return Boolean.FALSE;
                    }
                    String name = file.getName();
                    kotlin.jvm.internal.m.e(name, "getName(...)");
                    wVarG = ServerProcess.G(serverProcess, name);
                    this.F = c0Var;
                    this.f20204b = file;
                    this.E = wVarG;
                    this.C = 1;
                    if (ServerProcess.B(serverProcess, wVarG, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i16 != 1) {
                        if (i16 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        jElapsedRealtime = this.f20208f;
                        int i17 = this.f20207e;
                        int i18 = this.f20206d;
                        List list2 = this.f20205c;
                        try {
                            n5.y(obj);
                            i13 = i17;
                            str2 = "versions";
                            i11 = 2;
                            z2 = true;
                            i12 = i18;
                            i4 = Integer.MIN_VALUE;
                            i10 = 0;
                            list = list2;
                            while (SystemClock.elapsedRealtime() < jElapsedRealtime) {
                                try {
                                    iNativeWaitpid = NativeProcess.f18789a.nativeWaitpid(i12);
                                    if (iNativeWaitpid == i4) {
                                        i13 = iNativeWaitpid;
                                        if (i13 == i4) {
                                            try {
                                                Os.kill(i12, OsConstants.SIGKILL);
                                            } catch (Throwable th3) {
                                                n5.i(th3);
                                            }
                                            for (i15 = i10; i15 < 50 && NativeProcess.f18789a.nativeWaitpid(i12) == i4; i15++) {
                                                Thread.sleep(100L);
                                            }
                                            break;
                                        }
                                        it = list.iterator();
                                        while (it.hasNext()) {
                                            ((ug.i1) it.next()).cancel(null);
                                        }
                                        if (i13 == 0 || !new File(file2, str2).isDirectory()) {
                                            z8 = i10;
                                        } else {
                                            z8 = z2;
                                        }
                                        return Boolean.valueOf(z8);
                                    }
                                    try {
                                        this.F = c0Var;
                                        this.f20204b = null;
                                        this.E = null;
                                        this.f20205c = list;
                                        this.f20206d = i12;
                                        this.f20207e = iNativeWaitpid;
                                        this.f20208f = jElapsedRealtime;
                                        this.C = i11;
                                        if (ug.e0.n(250L, this) == aVar) {
                                            return aVar;
                                        }
                                        i13 = iNativeWaitpid;
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                        i17 = iNativeWaitpid;
                                        if (i17 == i4) {
                                            throw th2;
                                        }
                                        try {
                                            Os.kill(i12, OsConstants.SIGKILL);
                                            break;
                                        } catch (Throwable th5) {
                                            n5.i(th5);
                                        }
                                        for (i14 = i10; i14 < 50; i14++) {
                                            if (NativeProcess.f18789a.nativeWaitpid(i12) == i4) {
                                                throw th2;
                                            }
                                            Thread.sleep(100L);
                                        }
                                        throw th2;
                                    }
                                } catch (Throwable th6) {
                                    th2 = th6;
                                    i17 = i13;
                                }
                            }
                            if (i13 == i4) {
                                Os.kill(i12, OsConstants.SIGKILL);
                                while (i15 < 50) {
                                    Thread.sleep(100L);
                                }
                            }
                            it = list.iterator();
                            while (it.hasNext()) {
                                ((ug.i1) it.next()).cancel(null);
                            }
                            if (i13 == 0) {
                                z8 = i10;
                            } else {
                                z8 = i10;
                            }
                            return Boolean.valueOf(z8);
                        } catch (Throwable th7) {
                            th2 = th7;
                            i12 = i18;
                            i4 = Integer.MIN_VALUE;
                            i10 = 0;
                            if (i17 == i4) {
                                throw th2;
                            }
                            Os.kill(i12, OsConstants.SIGKILL);
                            while (i14 < 50) {
                                if (NativeProcess.f18789a.nativeWaitpid(i12) == i4) {
                                    throw th2;
                                }
                                Thread.sleep(100L);
                            }
                            throw th2;
                        }
                    }
                    wVarG = (cf.w) this.E;
                    file = this.f20204b;
                    n5.y(obj);
                }
                cf.w wVar = wVarG;
                String str4 = context.getApplicationInfo().nativeLibraryDir;
                File file3 = file;
                File fileI0 = serverProcess.i0(wVar);
                List list3 = m1.f20039a;
                String[] strArrH = ServerProcess.h(serverProcess, m1.a((File) serverProcess.f18750m0.getValue(), 2, 1, 1), wVar);
                File fileA = ServerProcess.A(serverProcess);
                kotlin.jvm.internal.m.c(str4);
                String strF = ServerProcess.f(serverProcess, fileA, str4, fileI0, wVar);
                z2 = true;
                str2 = "versions";
                i4 = Integer.MIN_VALUE;
                i10 = 0;
                i11 = 2;
                String[] strArrD = ServerProcess.d(serverProcess, str4, fileI0, wVar, (File) serverProcess.f18750m0.getValue(), 512, 256, strArrH, new p1(th.F("-Dpaperclip.patchonly=true", "-jar", file3.getAbsolutePath()), "Paperclip patch only", false, null));
                String[] strArrE = ServerProcess.e(serverProcess, str4, fileI0, (File) serverProcess.f18750m0.getValue(), strF, wVar);
                File fileE = l5.e(context, wVar);
                if (fileE == null) {
                    return Boolean.FALSE;
                }
                NativeProcess nativeProcess = NativeProcess.f18789a;
                String absolutePath = fileE.getAbsolutePath();
                kotlin.jvm.internal.m.e(absolutePath, "getAbsolutePath(...)");
                String absolutePath2 = file2.getAbsolutePath();
                kotlin.jvm.internal.m.e(absolutePath2, "getAbsolutePath(...)");
                int[] iArrNativeForkExec = nativeProcess.nativeForkExec(absolutePath, strArrD, strArrE, absolutePath2, false);
                if (iArrNativeForkExec == null) {
                    return Boolean.FALSE;
                }
                int i19 = iArrNativeForkExec[0];
                try {
                    ParcelFileDescriptor.adoptFd(iArrNativeForkExec[1]).close();
                    break;
                } catch (Throwable th8) {
                    n5.i(th8);
                }
                List listF = th.F(new Integer(iArrNativeForkExec[2]), new Integer(iArrNativeForkExec[3]));
                ArrayList arrayList = new ArrayList(wf.n.T(listF, 10));
                Iterator it2 = listF.iterator();
                while (it2.hasNext()) {
                    arrayList.add(ug.e0.D(c0Var, null, null, new uj(((Number) it2.next()).intValue(), (ag.c) null), 3));
                }
                i12 = i19;
                jElapsedRealtime = SystemClock.elapsedRealtime() + 180000;
                i13 = Integer.MIN_VALUE;
                list = arrayList;
                while (SystemClock.elapsedRealtime() < jElapsedRealtime) {
                    iNativeWaitpid = NativeProcess.f18789a.nativeWaitpid(i12);
                    if (iNativeWaitpid == i4) {
                        i13 = iNativeWaitpid;
                        if (i13 == i4) {
                            Os.kill(i12, OsConstants.SIGKILL);
                            while (i15 < 50) {
                                Thread.sleep(100L);
                            }
                        }
                        it = list.iterator();
                        while (it.hasNext()) {
                            ((ug.i1) it.next()).cancel(null);
                        }
                        if (i13 == 0) {
                            z8 = i10;
                        } else {
                            z8 = i10;
                        }
                        return Boolean.valueOf(z8);
                    }
                    this.F = c0Var;
                    this.f20204b = null;
                    this.E = null;
                    this.f20205c = list;
                    this.f20206d = i12;
                    this.f20207e = iNativeWaitpid;
                    this.f20208f = jElapsedRealtime;
                    this.C = i11;
                    if (ug.e0.n(250L, this) == aVar) {
                        return aVar;
                    }
                    i13 = iNativeWaitpid;
                }
                if (i13 == i4) {
                    Os.kill(i12, OsConstants.SIGKILL);
                    while (i15 < 50) {
                        Thread.sleep(100L);
                    }
                }
                it = list.iterator();
                while (it.hasNext()) {
                    ((ug.i1) it.next()).cancel(null);
                }
                if (i13 == 0) {
                    z8 = i10;
                } else {
                    z8 = i10;
                }
                return Boolean.valueOf(z8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(ServerProcess serverProcess, File file, ag.c cVar) {
        super(2, cVar);
        this.D = serverProcess;
        this.F = file;
    }
}
