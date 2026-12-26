package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f7 extends cg.i implements kg.e {
    public Object C;
    public Object D;
    public Object E;
    public Object F;
    public Object G;
    public Object H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3675a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3680f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(h7 h7Var, ag.c cVar) {
        super(2, cVar);
        this.D = h7Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f3675a) {
            case 0:
                f7 f7Var = new f7((h7) this.D, cVar);
                f7Var.f3676b = obj;
                return f7Var;
            default:
                f7 f7Var2 = new f7((gf.l2) this.G, (String) this.H, cVar);
                f7Var2.F = obj;
                return f7Var2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f3675a) {
            case 0:
                break;
        }
        return ((f7) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:132:0x033b A[PHI: r8
      0x033b: PHI (r8v3 bg.a) = (r8v1 bg.a), (r8v11 bg.a) binds: [B:131:0x0339, B:155:0x041b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:142:0x036d  */
    /* JADX WARN: Code duplicated, block: B:144:0x037e  */
    /* JADX WARN: Code duplicated, block: B:146:0x0390  */
    /* JADX WARN: Code duplicated, block: B:148:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:153:0x0418  */
    /* JADX WARN: Code duplicated, block: B:154:0x0419 A[Catch: CancellationException -> 0x031a, Exception -> 0x04fc, TRY_LEAVE, TryCatch #5 {CancellationException -> 0x031a, blocks: (B:149:0x03f2, B:151:0x040d, B:154:0x0419, B:124:0x0304), top: B:230:0x0304 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x041f  */
    /* JADX WARN: Code duplicated, block: B:160:0x042c  */
    /* JADX WARN: Code duplicated, block: B:169:0x0440  */
    /* JADX WARN: Code duplicated, block: B:172:0x0445  */
    /* JADX WARN: Code duplicated, block: B:174:0x044a  */
    /* JADX WARN: Code duplicated, block: B:176:0x044f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0455  */
    /* JADX WARN: Code duplicated, block: B:181:0x0477  */
    /* JADX WARN: Code duplicated, block: B:183:0x0480  */
    /* JADX WARN: Code duplicated, block: B:184:0x0483  */
    /* JADX WARN: Code duplicated, block: B:188:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:198:0x0574  */
    /* JADX WARN: Code duplicated, block: B:224:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:226:0x05f7  */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0074: MOVE (r4 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:117), block:B:28:0x0074 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:200:0x059d -> B:118:0x02ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:226:0x05f7 -> B:227:0x05fa). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r58) {
        /*
            Method dump skipped, instruction units count: 1566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.f7.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(gf.l2 l2Var, String str, ag.c cVar) {
        super(2, cVar);
        this.G = l2Var;
        this.H = str;
    }
}
