package gf;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.List;
import qf.r5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h2 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f22454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f22455f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(Context context, String str, r5 r5Var, ag.c cVar) {
        super(2, cVar);
        this.f22450a = 9;
        this.f22452c = context;
        this.f22454e = str;
        this.f22453d = r5Var;
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [xg.p0, yg.b] */
    /* JADX WARN: Type inference failed for: r5v17, types: [xg.p0, yg.b] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22450a) {
            case 0:
                h2 h2Var = new h2((l2) this.f22452c, (xe.g) this.f22453d, cVar, 0);
                h2Var.f22455f = obj;
                return h2Var;
            case 1:
                return new h2((l2) this.f22452c, (xe.g) this.f22453d, (kg.c) this.f22454e, (Activity) this.f22455f, cVar);
            case 2:
                return new h2((File) this.f22455f, (l0.t0) this.f22452c, (l0.t0) this.f22453d, cVar, 2);
            case 3:
                return new h2((xe.i) this.f22454e, (File) this.f22455f, (l0.t0) this.f22452c, (l0.t0) this.f22453d, cVar);
            case 4:
                return new h2((l0.t0) this.f22455f, (l0.t0) this.f22452c, (Context) this.f22453d, cVar, 4);
            case 5:
                return new h2((Context) this.f22454e, (xe.g) this.f22453d, (Uri) this.f22455f, (l0.t0) this.f22452c, cVar);
            case 6:
                h2 h2Var2 = new h2((Context) this.f22452c, (xe.g) this.f22453d, cVar, 6);
                h2Var2.f22455f = obj;
                return h2Var2;
            case 7:
                return new h2((z) this.f22455f, (String) this.f22454e, (Uri) this.f22452c, (kg.c) this.f22453d, cVar, 7);
            case 8:
                return new h2((List) this.f22455f, (Context) this.f22452c, (l0.t0) this.f22453d, cVar, 8);
            case 9:
                h2 h2Var3 = new h2((Context) this.f22452c, (String) this.f22454e, (r5) this.f22453d, cVar);
                h2Var3.f22455f = obj;
                return h2Var3;
            case 10:
                return new h2(this.f22455f, (t.b) this.f22454e, (l0.t0) this.f22452c, (l0.t0) this.f22453d, cVar, 10);
            case 11:
                h2 h2Var4 = new h2((l0.t0) this.f22452c, (t.d0) this.f22453d, cVar, 11);
                h2Var4.f22455f = obj;
                return h2Var4;
            case 12:
                h2 h2Var5 = new h2((xg.g) this.f22454e, (xg.p0) this.f22452c, this.f22453d, cVar);
                h2Var5.f22455f = obj;
                return h2Var5;
            case 13:
                return new h2((xg.a1) this.f22454e, (xg.g) this.f22452c, (xg.p0) this.f22453d, this.f22455f, cVar);
            default:
                return new h2((ze.l) this.f22455f, (ze.u) this.f22452c, (l0.t0) this.f22453d, cVar, 14);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f22450a) {
            case 0:
                return ((h2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((h2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 2:
                return ((h2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 3:
                return ((h2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 4:
                return ((h2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 5:
                return ((h2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 6:
                return ((h2) create((l0.f1) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 7:
                return ((h2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 8:
                return ((h2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 9:
                return ((h2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 10:
                return ((h2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 11:
                ((h2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 12:
                return ((h2) create((xg.y0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 13:
                return ((h2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((h2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x022d  */
    /* JADX WARN: Code duplicated, block: B:194:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:208:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:297:0x0544  */
    /* JADX WARN: Code duplicated, block: B:306:0x0571  */
    /* JADX WARN: Code duplicated, block: B:308:0x057a  */
    /* JADX WARN: Code duplicated, block: B:315:0x058b  */
    /* JADX WARN: Code duplicated, block: B:318:0x0590  */
    /* JADX WARN: Code duplicated, block: B:381:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:383:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:384:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:388:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:390:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:398:0x06da  */
    /* JADX WARN: Code duplicated, block: B:402:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:403:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:407:0x0717  */
    /* JADX WARN: Code duplicated, block: B:439:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v192, types: [xg.h, xg.p0, yg.b] */
    /* JADX WARN: Type inference failed for: r0v197, types: [xg.g] */
    /* JADX WARN: Type inference failed for: r11v4, types: [ag.c] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r2v81, types: [xg.g] */
    /* JADX WARN: Type inference failed for: r4v0, types: [ag.c] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r7v16, types: [xg.h, xg.p0, yg.b] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:119:0x0238 -> B:121:0x023b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x0196 -> B:81:0x0160). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x01b1 -> B:81:0x0160). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1886
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gf.h2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(Context context, xe.g gVar, Uri uri, l0.t0 t0Var, ag.c cVar) {
        super(2, cVar);
        this.f22450a = 5;
        this.f22454e = context;
        this.f22453d = gVar;
        this.f22455f = uri;
        this.f22452c = t0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(l2 l2Var, xe.g gVar, kg.c cVar, Activity activity, ag.c cVar2) {
        super(2, cVar2);
        this.f22450a = 1;
        this.f22452c = l2Var;
        this.f22453d = gVar;
        this.f22454e = cVar;
        this.f22455f = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h2(Object obj, Object obj2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22450a = i4;
        this.f22452c = obj;
        this.f22453d = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h2(Object obj, Object obj2, Object obj3, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22450a = i4;
        this.f22455f = obj;
        this.f22452c = obj2;
        this.f22453d = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h2(Object obj, Object obj2, Object obj3, Object obj4, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22450a = i4;
        this.f22455f = obj;
        this.f22454e = obj2;
        this.f22452c = obj3;
        this.f22453d = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(xe.i iVar, File file, l0.t0 t0Var, l0.t0 t0Var2, ag.c cVar) {
        super(2, cVar);
        this.f22450a = 3;
        this.f22454e = iVar;
        this.f22455f = file;
        this.f22452c = t0Var;
        this.f22453d = t0Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public h2(xg.g gVar, xg.p0 p0Var, Object obj, ag.c cVar) {
        super(2, cVar);
        this.f22450a = 12;
        this.f22454e = gVar;
        this.f22452c = (yg.b) p0Var;
        this.f22453d = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public h2(xg.a1 a1Var, xg.g gVar, xg.p0 p0Var, Object obj, ag.c cVar) {
        super(2, cVar);
        this.f22450a = 13;
        this.f22454e = a1Var;
        this.f22452c = gVar;
        this.f22453d = (yg.b) p0Var;
        this.f22455f = obj;
    }
}
