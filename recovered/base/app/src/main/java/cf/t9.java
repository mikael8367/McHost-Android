package cf;

import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t9 extends cg.i implements kg.c {
    public Map C;
    public Map D;
    public JSONObject E;
    public Map F;
    public List G;
    public Object H;
    public Object I;
    public Object J;
    public Iterator K;
    public Object L;
    public Object M;
    public File N;
    public ne O;
    public Object P;
    public Collection Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public final /* synthetic */ wa X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.g f4910a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ boolean f4911a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4912b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ kg.c f4913b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f4914c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ String f4915c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f4916d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final /* synthetic */ String f4917d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public za f4918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f4919f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(wa waVar, String str, boolean z2, boolean z8, kg.c cVar, String str2, String str3, ag.c cVar2) {
        super(1, cVar2);
        this.X = waVar;
        this.Y = str;
        this.Z = z2;
        this.f4911a0 = z8;
        this.f4913b0 = cVar;
        this.f4915c0 = str2;
        this.f4917d0 = str3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bf, code lost:
    
        if (r13 == r1) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object j(java.util.List r9, java.lang.String r10, cf.wa r11, cf.zd r12, ag.c r13) throws cf.be {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.t9.j(java.util.List, java.lang.String, cf.wa, cf.zd, ag.c):java.lang.Object");
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new t9(this.X, this.Y, this.Z, this.f4911a0, this.f4913b0, this.f4915c0, this.f4917d0, cVar);
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        return ((t9) create((ag.c) obj)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:236:0x098c A[Catch: all -> 0x0aff, TryCatch #18 {all -> 0x0aff, blocks: (B:234:0x0986, B:236:0x098c, B:238:0x09a6, B:240:0x09f6, B:242:0x0a08, B:244:0x0a0e, B:246:0x0a41), top: B:663:0x0986 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x09a6 A[Catch: all -> 0x0aff, TryCatch #18 {all -> 0x0aff, blocks: (B:234:0x0986, B:236:0x098c, B:238:0x09a6, B:240:0x09f6, B:242:0x0a08, B:244:0x0a0e, B:246:0x0a41), top: B:663:0x0986 }] */
    /* JADX WARN: Code duplicated, block: B:385:0x0eca A[Catch: all -> 0x0afa, TryCatch #14 {all -> 0x0afa, blocks: (B:412:0x1009, B:413:0x1010, B:415:0x1016, B:416:0x1020, B:418:0x1026, B:423:0x104c, B:425:0x1050, B:428:0x105f, B:429:0x1066, B:430:0x1067, B:431:0x106b, B:433:0x1071, B:437:0x1088, B:439:0x108c, B:442:0x109e, B:443:0x10a5, B:444:0x10a6, B:446:0x10ae, B:447:0x10b8, B:448:0x10bf, B:354:0x0db3, B:356:0x0db9, B:358:0x0dd7, B:363:0x0de9, B:367:0x0e46, B:373:0x0e92, B:375:0x0ea1, B:377:0x0eb0, B:379:0x0eb9, B:389:0x0ef4, B:400:0x0f2e, B:392:0x0efc, B:393:0x0f00, B:395:0x0f06, B:398:0x0f17, B:399:0x0f2d, B:382:0x0ec0, B:383:0x0ec4, B:385:0x0eca, B:467:0x112e, B:468:0x1137, B:470:0x113d, B:472:0x1146, B:482:0x1175, B:475:0x114f, B:476:0x1153, B:478:0x1159, B:483:0x1179, B:485:0x118b, B:487:0x11c6, B:489:0x11d8, B:490:0x11e7, B:491:0x11ee, B:492:0x11ef, B:493:0x11fb, B:495:0x1201, B:497:0x120a, B:506:0x1230, B:500:0x1211, B:501:0x1215, B:503:0x121b, B:507:0x1234, B:509:0x1246, B:510:0x125f, B:512:0x126a, B:514:0x127b, B:535:0x12da, B:539:0x12e9, B:540:0x12f0, B:541:0x12f1, B:545:0x12fe, B:546:0x1305, B:518:0x1291, B:520:0x129a, B:524:0x12ae, B:529:0x12c3, B:549:0x1318, B:248:0x0a6b, B:259:0x0b05, B:260:0x0b0c, B:261:0x0b0d, B:262:0x0b16, B:263:0x0b17, B:264:0x0b22, B:265:0x0b23, B:266:0x0b2c, B:267:0x0b2d, B:268:0x0b45, B:270:0x0b4b, B:278:0x0b79, B:279:0x0b81, B:280:0x0b8c, B:282:0x0b92, B:285:0x0ba4, B:286:0x0ba8, B:288:0x0bae, B:290:0x0bc6, B:293:0x0bd3, B:295:0x0be7, B:296:0x0bf5, B:298:0x0bff, B:299:0x0c02, B:301:0x0c0b, B:303:0x0c15, B:305:0x0c25, B:307:0x0c2f, B:309:0x0c37, B:310:0x0c40, B:312:0x0c4e, B:322:0x0c6a, B:325:0x0c71, B:327:0x0c75, B:321:0x0c66, B:329:0x0c7c, B:331:0x0c8c, B:332:0x0caa, B:334:0x0cbe, B:335:0x0ce2, B:336:0x0cf2, B:338:0x0cf8, B:340:0x0d12, B:342:0x0d38, B:343:0x0d5a, B:346:0x0d69, B:347:0x0d70, B:350:0x0d7b, B:352:0x0d89, B:353:0x0d9b), top: B:656:0x1009 }] */
    /* JADX WARN: Code duplicated, block: B:696:0x0ef2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:697:0x0eda A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:? A[LOOP:10: B:383:0x0ec4->B:698:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 38, insn: 0x02f8: MOVE (r2 I:??[OBJECT, ARRAY]) = (r38 I:??[OBJECT, ARRAY]) (LINE:761), block:B:37:0x02f8 */
    /* JADX WARN: Type inference failed for: r0v156 */
    /* JADX WARN: Type inference failed for: r0v157 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v57, types: [cf.wa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32, types: [cf.wa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v34, types: [cf.wa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r1v102, types: [cf.wa] */
    /* JADX WARN: Type inference failed for: r1v103 */
    /* JADX WARN: Type inference failed for: r1v107 */
    /* JADX WARN: Type inference failed for: r1v122, types: [cf.wa] */
    /* JADX WARN: Type inference failed for: r1v123 */
    /* JADX WARN: Type inference failed for: r1v128 */
    /* JADX WARN: Type inference failed for: r1v135 */
    /* JADX WARN: Type inference failed for: r1v148 */
    /* JADX WARN: Type inference failed for: r1v160, types: [cf.wa] */
    /* JADX WARN: Type inference failed for: r1v167 */
    /* JADX WARN: Type inference failed for: r1v170 */
    /* JADX WARN: Type inference failed for: r1v175 */
    /* JADX WARN: Type inference failed for: r1v176 */
    /* JADX WARN: Type inference failed for: r1v177 */
    /* JADX WARN: Type inference failed for: r1v178 */
    /* JADX WARN: Type inference failed for: r1v179 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v96, types: [cf.wa] */
    /* JADX WARN: Type inference failed for: r20v32 */
    /* JADX WARN: Type inference failed for: r20v33 */
    /* JADX WARN: Type inference failed for: r20v34 */
    /* JADX WARN: Type inference failed for: r26v28 */
    /* JADX WARN: Type inference failed for: r26v29 */
    /* JADX WARN: Type inference failed for: r26v30 */
    /* JADX WARN: Type inference failed for: r26v31 */
    /* JADX WARN: Type inference failed for: r26v32 */
    /* JADX WARN: Type inference failed for: r26v33 */
    /* JADX WARN: Type inference failed for: r26v34, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r26v35 */
    /* JADX WARN: Type inference failed for: r29v25 */
    /* JADX WARN: Type inference failed for: r29v29 */
    /* JADX WARN: Type inference failed for: r29v34 */
    /* JADX WARN: Type inference failed for: r2v1, types: [cf.wa] */
    /* JADX WARN: Type inference failed for: r2v108 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v75 */
    /* JADX WARN: Type inference failed for: r2v78 */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Type inference failed for: r43v10 */
    /* JADX WARN: Type inference failed for: r43v12 */
    /* JADX WARN: Type inference failed for: r43v13 */
    /* JADX WARN: Type inference failed for: r43v15 */
    /* JADX WARN: Type inference failed for: r43v22 */
    /* JADX WARN: Type inference failed for: r43v23 */
    /* JADX WARN: Type inference failed for: r43v24 */
    /* JADX WARN: Type inference failed for: r43v25 */
    /* JADX WARN: Type inference failed for: r43v4 */
    /* JADX WARN: Type inference failed for: r43v5 */
    /* JADX WARN: Type inference failed for: r43v6 */
    /* JADX WARN: Type inference failed for: r43v7 */
    /* JADX WARN: Type inference failed for: r5v106 */
    /* JADX WARN: Type inference failed for: r5v110 */
    /* JADX WARN: Type inference failed for: r5v113 */
    /* JADX WARN: Type inference failed for: r5v95, types: [cf.wa] */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:253:0x0aeb -> B:233:0x0984). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:353:0x0d9b -> B:354:0x0db3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:387:0x0eda -> B:354:0x0db3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:411:0x0ff7 -> B:656:0x1009). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:563:0x1446 -> B:564:0x145b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r64) {
        /*
            Method dump skipped, instruction units count: 6004
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.t9.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
