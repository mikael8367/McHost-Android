package af;

import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v extends cg.i implements kg.e {
    public Iterator C;
    public u3 D;
    public long E;
    public long F;
    public int G;
    public int H;
    public int I;
    public boolean J;
    public int K;
    public /* synthetic */ Object L;
    public final /* synthetic */ x M;
    public final /* synthetic */ xe.g N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p3 f876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONObject f877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f879f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, xe.g gVar, ag.c cVar) {
        super(2, cVar);
        this.M = xVar;
        this.N = gVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        v vVar = new v(this.M, this.N, cVar);
        vVar.L = obj;
        return vVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((v) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:149:0x04fe A[Catch: CancellationException -> 0x009a, Exception -> 0x0603, m -> 0x061d, TRY_LEAVE, TryCatch #37 {CancellationException -> 0x009a, blocks: (B:41:0x021f, B:42:0x0221, B:46:0x0249, B:48:0x024f, B:54:0x0268, B:56:0x026c, B:58:0x0274, B:60:0x027b, B:62:0x0286, B:63:0x0291, B:65:0x02a6, B:66:0x02af, B:68:0x02e6, B:70:0x02ea, B:72:0x02ee, B:74:0x02f4, B:76:0x02fb, B:83:0x032d, B:85:0x0335, B:87:0x0341, B:91:0x034b, B:99:0x03a2, B:100:0x03a5, B:101:0x03b2, B:103:0x03ba, B:105:0x03c9, B:106:0x03cc, B:108:0x03d6, B:110:0x03e6, B:112:0x0405, B:114:0x040d, B:116:0x042b, B:145:0x04e6, B:147:0x04f8, B:149:0x04fe, B:165:0x056e, B:182:0x05ce, B:183:0x05f1, B:193:0x0672, B:195:0x0678, B:200:0x06a1, B:202:0x06ab, B:224:0x0728, B:232:0x0747, B:236:0x0754, B:238:0x0783, B:240:0x07b4, B:242:0x07cb, B:229:0x0741, B:231:0x0744, B:209:0x06d5, B:211:0x06d9, B:213:0x06e6, B:215:0x070c, B:217:0x0711, B:221:0x071c, B:283:0x08fb, B:284:0x0902, B:8:0x005e, B:24:0x011d, B:29:0x0173, B:34:0x01ce), top: B:398:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0561  */
    /* JADX WARN: Code duplicated, block: B:394:0x021f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x023b  */
    /* JADX WARN: Code duplicated, block: B:459:0x0341 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x023e  */
    /* JADX WARN: Code duplicated, block: B:516:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x025d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0263  */
    /* JADX WARN: Code duplicated, block: B:81:0x031e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0321  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v10 */
    /* JADX WARN: Type inference failed for: r26v115 */
    /* JADX WARN: Type inference failed for: r26v116 */
    /* JADX WARN: Type inference failed for: r26v12 */
    /* JADX WARN: Type inference failed for: r26v132 */
    /* JADX WARN: Type inference failed for: r26v133 */
    /* JADX WARN: Type inference failed for: r26v134 */
    /* JADX WARN: Type inference failed for: r26v135 */
    /* JADX WARN: Type inference failed for: r26v136 */
    /* JADX WARN: Type inference failed for: r26v137 */
    /* JADX WARN: Type inference failed for: r26v151 */
    /* JADX WARN: Type inference failed for: r26v152 */
    /* JADX WARN: Type inference failed for: r26v156 */
    /* JADX WARN: Type inference failed for: r26v157 */
    /* JADX WARN: Type inference failed for: r26v178 */
    /* JADX WARN: Type inference failed for: r26v30 */
    /* JADX WARN: Type inference failed for: r26v33 */
    /* JADX WARN: Type inference failed for: r26v35 */
    /* JADX WARN: Type inference failed for: r26v37 */
    /* JADX WARN: Type inference failed for: r26v41 */
    /* JADX WARN: Type inference failed for: r26v67 */
    /* JADX WARN: Type inference failed for: r26v7 */
    /* JADX WARN: Type inference failed for: r26v85 */
    /* JADX WARN: Type inference failed for: r26v87 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v109 */
    /* JADX WARN: Type inference failed for: r2v110 */
    /* JADX WARN: Type inference failed for: r2v111 */
    /* JADX WARN: Type inference failed for: r2v112 */
    /* JADX WARN: Type inference failed for: r2v113 */
    /* JADX WARN: Type inference failed for: r2v114 */
    /* JADX WARN: Type inference failed for: r2v115 */
    /* JADX WARN: Type inference failed for: r2v116 */
    /* JADX WARN: Type inference failed for: r2v117 */
    /* JADX WARN: Type inference failed for: r2v118 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48, types: [int] */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r2v82 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r3v105 */
    /* JADX WARN: Type inference failed for: r3v106 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:166:0x0574 -> B:463:0x04f8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:373:0x0baa -> B:374:0x0bae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x034e -> B:39:0x0219). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r47) {
        /*
            Method dump skipped, instruction units count: 3022
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
