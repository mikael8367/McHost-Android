package qf;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.mcdroid.MCDroidApp;
import com.mcdroid.MainActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f30952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f30953d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q0(Object obj, ag.c cVar, int i4) {
        super(2, cVar);
        this.f30950a = i4;
        this.f30953d = obj;
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [cg.i, kg.e] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f30950a) {
            case 0:
                return new q0((ab.d) this.f30952c, (g9.f) this.f30953d, cVar, 0);
            case 1:
                return new q0((rb.b) this.f30952c, (kg.c) this.f30953d, cVar, 1);
            case 2:
                q0 q0Var = new q0((t.y0) this.f30953d, cVar, 2);
                q0Var.f30952c = obj;
                return q0Var;
            case 3:
                return new q0((l0.m1) this.f30952c, (View) this.f30953d, cVar, 3);
            case 4:
                return new q0((xg.f1) this.f30952c, (t1.o1) this.f30953d, cVar, 4);
            case 5:
                q0 q0Var2 = new q0((u.t) this.f30953d, cVar, 5);
                q0Var2.f30952c = obj;
                return q0Var2;
            case 6:
                q0 q0Var3 = new q0((u.d) this.f30953d, cVar, 6);
                q0Var3.f30952c = obj;
                return q0Var3;
            case 7:
                return new q0((w.k) this.f30952c, (w.j) this.f30953d, cVar, 7);
            case 8:
                q0 q0Var4 = new q0((MCDroidApp) this.f30953d, cVar, 8);
                q0Var4.f30952c = obj;
                return q0Var4;
            case 9:
                q0 q0Var5 = new q0((MainActivity) this.f30953d, cVar, 9);
                q0Var5.f30952c = obj;
                return q0Var5;
            case 10:
                return new q0((MainActivity) this.f30952c, (Context) this.f30953d, cVar, 10);
            case 11:
                q0 q0Var6 = new q0((v.k0) this.f30953d, cVar, 11);
                q0Var6.f30952c = obj;
                return q0Var6;
            case 12:
                q0 q0Var7 = new q0((v.l) this.f30953d, cVar, 12);
                q0Var7.f30952c = obj;
                return q0Var7;
            case 13:
                q0 q0Var8 = new q0((v.q0) this.f30953d, cVar, 13);
                q0Var8.f30952c = obj;
                return q0Var8;
            case 14:
                return new q0((v4.a) this.f30952c, (Uri) this.f30953d, cVar, 14);
            case 15:
                q0 q0Var9 = new q0((List) this.f30953d, cVar, 15);
                q0Var9.f30952c = obj;
                return q0Var9;
            case 16:
                return new q0((kg.e) this.f30952c, (w3.d) this.f30953d, cVar);
            case 17:
                q0 q0Var10 = new q0((w3.x) this.f30953d, cVar, 17);
                q0Var10.f30952c = obj;
                return q0Var10;
            case 18:
                return new q0((we.m) this.f30953d, cVar, 18);
            case 19:
                return new q0((w4.a) this.f30952c, (y4.b) this.f30953d, cVar, 19);
            case 20:
                return new q0((w5.d) this.f30952c, (wg.u) this.f30953d, cVar, 20);
            case 21:
                q0 q0Var11 = new q0((x5.b) this.f30953d, cVar, 21);
                q0Var11.f30952c = obj;
                return q0Var11;
            case 22:
                q0 q0Var12 = new q0((yg.x) this.f30953d, cVar, 22);
                q0Var12.f30952c = obj;
                return q0Var12;
            case 23:
                q0 q0Var13 = new q0((yg.e) this.f30953d, cVar, 23);
                q0Var13.f30952c = obj;
                return q0Var13;
            case 24:
                q0 q0Var14 = new q0((yg.f) this.f30953d, cVar, 24);
                q0Var14.f30952c = obj;
                return q0Var14;
            case 25:
                return new q0((xg.g) this.f30952c, (yg.v) this.f30953d, cVar, 25);
            case 26:
                q0 q0Var15 = new q0((xg.h) this.f30953d, cVar, 26);
                q0Var15.f30952c = obj;
                return q0Var15;
            default:
                return new q0((String) this.f30952c, (ze.u) this.f30953d, cVar, 27);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Exception {
        switch (this.f30950a) {
            case 0:
                return ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 2:
                ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 3:
                return ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 4:
                ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 5:
                return ((q0) create((n1.a0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 6:
                return ((q0) create((n1.a0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 7:
                return ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 8:
                return ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 9:
                ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 10:
                ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 11:
                return ((q0) create((n1.a0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 12:
                return ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 13:
                return ((q0) create((n1.a0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 14:
                return ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 15:
                return ((q0) create((w3.k) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 16:
                return ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 17:
                return ((q0) create((w3.j0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 18:
                return ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 19:
                return ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 20:
                return ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 21:
                return ((q0) create((wg.u) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 22:
                ((q0) create((xg.h) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 23:
                return ((q0) create((wg.u) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 24:
                return ((q0) create((xg.h) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 25:
                return ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 26:
                return ((q0) create(obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x037a */
    /* JADX WARN: Code duplicated, block: B:246:0x0452  */
    /* JADX WARN: Code duplicated, block: B:251:0x046c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v103, types: [cg.i, kg.e] */
    /* JADX WARN: Type inference failed for: r2v22, types: [n1.g] */
    /* JADX WARN: Type inference failed for: r5v0, types: [ag.c] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v4 */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x026d -> B:131:0x0270). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:252:0x0477 -> B:246:0x0452). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1814
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.q0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q0(Object obj, Object obj2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f30950a = i4;
        this.f30952c = obj;
        this.f30953d = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public q0(kg.e eVar, w3.d dVar, ag.c cVar) {
        super(2, cVar);
        this.f30950a = 16;
        this.f30952c = (cg.i) eVar;
        this.f30953d = dVar;
    }
}
