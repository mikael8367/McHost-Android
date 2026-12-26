package a0;

import af.n2;
import af.p3;
import af.s;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.room.c1;
import androidx.room.m0;
import androidx.room.m1;
import androidx.room.p;
import b5.w;
import cf.ba;
import cf.bd;
import cf.cd;
import cf.jb;
import cf.kj;
import cf.n5;
import cf.nd;
import cf.od;
import cf.pd;
import cf.wa;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;
import df.l4;
import df.u3;
import f0.k1;
import f0.w0;
import gf.z;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.x;
import l0.h2;
import l0.t0;
import lf.o2;
import n1.a0;
import q1.r;
import ug.e0;
import ug.p0;
import ug.t;
import xg.h1;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f22c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f23d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f24e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j(n nVar, r rVar, kg.a aVar, ag.c cVar) {
        super(2, cVar);
        this.f20a = 0;
        this.f22c = nVar;
        this.f23d = rVar;
        this.f24e = (kotlin.jvm.internal.n) aVar;
    }

    private final Object j(Object obj) throws Throwable {
        Object value;
        Object objP;
        Object value2;
        Uri uri = (Uri) this.f23d;
        gf.l lVar = (gf.l) this.f22c;
        h1 h1Var = lVar.f22540g;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f21b;
        try {
            if (i4 == 0) {
                n5.y(obj);
                bh.e eVar = p0.f33590a;
                bh.d dVar = bh.d.f2868b;
                s sVar = new s(lVar, uri, null, 9);
                this.f21b = 1;
                objP = e0.P(dVar, sVar, this);
                if (objP == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                objP = obj;
            }
            lVar.f22537d = (File) objP;
            String str = (String) this.f24e;
            do {
                value2 = h1Var.getValue();
            } while (!h1Var.i(value2, gf.j.a((gf.j) value2, null, null, null, false, null, false, 0, null, null, null, false, null, str == null ? uri.getLastPathSegment() : str, false, null, 40959)));
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            do {
                value = h1Var.getValue();
            } while (!h1Var.i(value, gf.j.a((gf.j) value, null, null, null, false, e11.getMessage(), false, 0, null, null, null, false, null, null, false, null, 49135)));
        }
        return vf.r.f34459a;
    }

    private final Object k(Object obj) {
        z zVar = (z) this.f23d;
        c0 c0Var = (c0) this.f24e;
        cd cdVar = (cd) this.f22c;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f21b;
        if (i4 == 0) {
            n5.y(obj);
            zVar.D.j(cdVar);
            String str = ((xe.g) c0Var.f26126a).f35978z;
            bd bdVar = cdVar.f3410a;
            if (!kotlin.jvm.internal.m.a(str, bdVar.name())) {
                String str2 = ((xe.g) c0Var.f26126a).f35978z;
                kotlin.jvm.internal.m.c(str2);
                if (!bd.valueOf(str2).a(bdVar)) {
                    throw new IllegalStateException("Check failed.");
                }
                xe.g gVarA = xe.g.a((xe.g) c0Var.f26126a, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, null, null, false, bdVar.name(), null, null, null, null, null, null, null, null, null, null, -33554433, 63);
                c0Var.f26126a = gVarA;
                kj kjVar = zVar.f22865a;
                this.f22c = null;
                this.f21b = 1;
                if (kjVar.e(gVarA, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return vf.r.f34459a;
    }

    private final Object l(Object obj) throws Throwable {
        Object objP;
        od odVar;
        q0 q0Var;
        Object objP2;
        q0 q0Var2;
        z zVar = (z) this.f24e;
        od odVar2 = zVar.f22869e;
        h1 h1Var = zVar.B;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f21b;
        int i10 = 1;
        ag.c cVar = null;
        try {
            if (i4 == 0) {
                n5.y(obj);
                wa waVar = zVar.f22871g;
                this.f22c = h1Var;
                this.f23d = odVar2;
                this.f21b = 1;
                waVar.getClass();
                bh.e eVar = p0.f33590a;
                objP = e0.P(bh.d.f2868b, new ba(waVar, cVar, i10), this);
                if (objP != aVar) {
                    odVar = odVar2;
                    q0Var = h1Var;
                }
                return aVar;
            }
            if (i4 == 1) {
                od odVar3 = (od) this.f23d;
                q0Var = (q0) this.f22c;
                n5.y(obj);
                odVar = odVar3;
                objP = obj;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q0Var2 = (q0) this.f22c;
                n5.y(obj);
                objP2 = obj;
            }
            ((h1) q0Var2).j(objP2);
            z.f(zVar, ((pd) h1Var.getValue()).f4605e);
            return vf.r.f34459a;
            this.f22c = q0Var;
            this.f23d = null;
            this.f21b = 2;
            odVar.getClass();
            bh.e eVar2 = p0.f33590a;
            objP2 = e0.P(bh.d.f2868b, new nd(odVar, (Set) objP, null), this);
            if (objP2 != aVar) {
                q0Var2 = q0Var;
                ((h1) q0Var2).j(objP2);
                z.f(zVar, ((pd) h1Var.getValue()).f4605e);
                return vf.r.f34459a;
            }
            return aVar;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            Log.w("McHostPaper", "Could not fetch versions", e11);
            odVar2.getClass();
            pd pdVar = new pd(null, od.f(e11).getMessage(), null, null, null, 59);
            h1Var.getClass();
            h1Var.k(null, pdVar);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kg.a, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r1v6, types: [cg.i, kg.e] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f20a) {
            case 0:
                return new j((n) this.f22c, (r) this.f23d, (kg.a) this.f24e, cVar);
            case 1:
                return new j((n2) this.f22c, (t0) this.f23d, (t0) this.f24e, cVar, 1);
            case 2:
                return new j((p3) this.f22c, (n2) this.f23d, (t0) this.f24e, cVar, 2);
            case 3:
                return new j((String[]) this.f23d, (p) this.f24e, cVar, 3);
            case 4:
                j jVar = new j((m1) this.f24e, cVar, 4);
                jVar.f23d = obj;
                return jVar;
            case 5:
                return new j((c0) this.f23d, (w) this.f24e, cVar, 5);
            case 6:
                j jVar2 = new j((t) this.f23d, (kg.e) this.f24e, cVar);
                jVar2.f22c = obj;
                return jVar2;
            case 7:
                return new j((wa) this.f23d, (String) this.f24e, cVar, 7);
            case 8:
                return new j((String) this.f22c, (wa) this.f23d, (kg.e) this.f24e, cVar, 8);
            case 9:
                return new j((wa) this.f23d, (List) this.f24e, cVar, 9);
            case 10:
                j jVar3 = new j((List) this.f23d, (wa) this.f24e, cVar, 10);
                jVar3.f22c = obj;
                return jVar3;
            case 11:
                j jVar4 = new j((we.m) this.f23d, (File) this.f24e, cVar, 11);
                jVar4.f22c = obj;
                return jVar4;
            case 12:
                return new j((int[]) this.f22c, (File) this.f23d, (x) this.f24e, cVar, 12);
            case 13:
                return new j((Context) this.f23d, (o2) this.f24e, cVar, 13);
            case 14:
                j jVar5 = new j((t0) this.f23d, (kg.c) this.f24e, cVar, 14);
                jVar5.f22c = obj;
                return jVar5;
            case 15:
                j jVar6 = new j((d0.h1) this.f23d, (k1) this.f24e, cVar, 15);
                jVar6.f22c = obj;
                return jVar6;
            case 16:
                return new j((ServerProcess) this.f22c, (String) this.f23d, (String) this.f24e, cVar, 16);
            case 17:
                return new j((ServerService) this.f22c, (xe.l) this.f23d, (ServerProcess) this.f24e, cVar, 17);
            case 18:
                return new j((l4) this.f22c, (u3) this.f23d, (ug.c0) this.f24e, cVar, 18);
            case 19:
                j jVar7 = new j((l4) this.f23d, (u3) this.f24e, cVar, 19);
                jVar7.f22c = obj;
                return jVar7;
            case 20:
                return new j((ag.h) this.f22c, (m0) this.f23d, (androidx.room.c0) this.f24e, cVar, 20);
            case 21:
                j jVar8 = new j((p6.i) this.f23d, (e6.i) this.f24e, cVar, 21);
                jVar8.f22c = obj;
                return jVar8;
            case 22:
                j jVar9 = new j((f0.m) this.f23d, (d0.h1) this.f24e, cVar, 22);
                jVar9.f22c = obj;
                return jVar9;
            case 23:
                j jVar10 = new j((h2) this.f23d, (t.b) this.f24e, cVar, 23);
                jVar10.f22c = obj;
                return jVar10;
            case 24:
                j jVar11 = new j((w0) this.f23d, (f0.z) this.f24e, cVar, 24);
                jVar11.f22c = obj;
                return jVar11;
            case 25:
                return new j((gf.l) this.f22c, (Uri) this.f23d, (String) this.f24e, cVar, 25);
            case 26:
                return new j((c0) this.f23d, (z) this.f24e, cVar, 26);
            case 27:
                j jVar12 = new j((z) this.f23d, (c0) this.f24e, cVar, 27);
                jVar12.f22c = obj;
                return jVar12;
            case 28:
                return new j((z) this.f24e, cVar, 28);
            default:
                j jVar13 = new j((z) this.f23d, (xe.g) this.f24e, cVar, 29);
                jVar13.f22c = obj;
                return jVar13;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f20a) {
            case 0:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 2:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 3:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 4:
                return ((j) create((c1) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 5:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 6:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 7:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 8:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 9:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 10:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 11:
                return ((j) create((jb) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 12:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 13:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 14:
                return ((j) create((a0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 15:
                return ((j) create((a0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 16:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 17:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 18:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 19:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 20:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 21:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 22:
                return ((j) create((a0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 23:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 24:
                return ((j) create((a0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 25:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 26:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 27:
                return ((j) create((cd) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 28:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((j) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:224:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:226:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:232:0x0518  */
    /* JADX WARN: Code duplicated, block: B:309:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:312:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:379:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:484:0x0980  */
    /* JADX WARN: Code duplicated, block: B:490:0x0993  */
    /* JADX WARN: Code duplicated, block: B:491:0x0996  */
    /* JADX WARN: Code duplicated, block: B:493:0x0999  */
    /* JADX WARN: Code duplicated, block: B:503:0x09e5  */
    /* JADX WARN: Code duplicated, block: B:546:0x0ad1  */
    /* JADX WARN: Code duplicated, block: B:581:0x098e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:635:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v21, types: [cg.i, kg.e] */
    /* JADX WARN: Type inference failed for: r7v2, types: [kg.a, kotlin.jvm.internal.n] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:227:0x0500 -> B:229:0x0503). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r44) {
        /*
            Method dump skipped, instruction units count: 2836
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.j.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(Object obj, ag.c cVar, int i4) {
        super(2, cVar);
        this.f20a = i4;
        this.f24e = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(Object obj, Object obj2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f20a = i4;
        this.f23d = obj;
        this.f24e = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(Object obj, Object obj2, Object obj3, ag.c cVar, int i4) {
        super(2, cVar);
        this.f20a = i4;
        this.f22c = obj;
        this.f23d = obj2;
        this.f24e = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j(t tVar, kg.e eVar, ag.c cVar) {
        super(2, cVar);
        this.f20a = 6;
        this.f23d = tVar;
        this.f24e = (cg.i) eVar;
    }
}
