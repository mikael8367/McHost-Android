package cf;

import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class gf extends cg.i implements kg.e {
    public Object C;
    public Map D;
    public Iterator E;
    public Map F;
    public String G;
    public d H;
    public String I;
    public long J;
    public int K;
    public int L;
    public int M;
    public int N;
    public final /* synthetic */ String O;
    public final /* synthetic */ String P;
    public final /* synthetic */ hf Q;
    public final /* synthetic */ File R;
    public final /* synthetic */ cg.i S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f3809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONArray f3810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f3811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map f3813f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public gf(String str, String str2, hf hfVar, File file, kg.f fVar, ag.c cVar) {
        super(2, cVar);
        this.O = str;
        this.P = str2;
        this.Q = hfVar;
        this.R = file;
        this.S = (cg.i) fVar;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [cg.i, kg.f] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new gf(this.O, this.P, this.Q, this.R, this.S, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((gf) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:148:0x02d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x0640 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x023f  */
    /* JADX WARN: Code duplicated, block: B:29:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:33:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:36:0x035d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0372  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [cf.z6] */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v5 */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r2v36, types: [cf.z6] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r3v68 */
    /* JADX WARN: Type inference failed for: r3v69 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r7v20, types: [kg.f] */
    /* JADX WARN: Type inference failed for: r7v21, types: [cg.i] */
    /* JADX WARN: Type inference failed for: r7v7, types: [kg.f] */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x035d -> B:37:0x0365). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0372 -> B:38:0x036d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:24:0x0237
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r61) {
        /*
            Method dump skipped, instruction units count: 1964
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.gf.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
