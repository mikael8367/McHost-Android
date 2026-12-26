package androidx.room;

import cf.n5;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l implements xg.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1675c;

    public /* synthetic */ l(int i4, Object obj, Object obj2) {
        this.f1673a = i4;
        this.f1674b = obj;
        this.f1675c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(int i4, ag.c cVar) {
        xg.c1 c1Var;
        if (cVar instanceof xg.c1) {
            c1Var = (xg.c1) cVar;
            int i10 = c1Var.f36060c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1Var.f36060c = i10 - Integer.MIN_VALUE;
            } else {
                c1Var = new xg.c1(this, cVar);
            }
        } else {
            c1Var = new xg.c1(this, cVar);
        }
        Object obj = c1Var.f36058a;
        bg.a aVar = bg.a.f2840a;
        int i11 = c1Var.f36060c;
        vf.r rVar = vf.r.f34459a;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return rVar;
        }
        n5.y(obj);
        if (i4 > 0) {
            kotlin.jvm.internal.x xVar = (kotlin.jvm.internal.x) this.f1675c;
            if (!xVar.f26132a) {
                xVar.f26132a = true;
                xg.h hVar = (xg.h) this.f1674b;
                xg.y0 y0Var = xg.y0.f36214a;
                c1Var.f36060c = 1;
                if (hVar.emit(y0Var, c1Var) == aVar) {
                    return aVar;
                }
            }
        }
        return rVar;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:41:0x0119  */
    /* JADX WARN: Code duplicated, block: B:43:0x0128  */
    /* JADX WARN: Code duplicated, block: B:48:0x0137  */
    /* JADX WARN: Code duplicated, block: B:50:0x013b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0180  */
    /* JADX WARN: Code duplicated, block: B:53:0x0183  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:117:0x037b -> B:123:0x039a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:119:0x0395 -> B:123:0x039a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x03bf -> B:114:0x035c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object c(java.util.List r53, ag.c r54) {
        /*
            Method dump skipped, instruction units count: 988
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.l.c(java.util.List, ag.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:352:0x0616  */
    /* JADX WARN: Code duplicated, block: B:370:0x0675  */
    /* JADX WARN: Code duplicated, block: B:372:0x0684  */
    /* JADX WARN: Code duplicated, block: B:383:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:399:0x0716  */
    /* JADX WARN: Code duplicated, block: B:443:0x0822  */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object, kg.e] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:289:0x04d4 -> B:471:0x04db). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:298:0x04f1 -> B:291:0x04dd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:303:0x0507 -> B:304:0x050c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:383:0x06c3 -> B:384:0x06cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:393:0x06e9 -> B:385:0x06cd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:399:0x0716 -> B:400:0x071b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // xg.h
    public final java.lang.Object emit(java.lang.Object r45, ag.c r46) {
        /*
            Method dump skipped, instruction units count: 2226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.l.emit(java.lang.Object, ag.c):java.lang.Object");
    }

    public /* synthetic */ l(Serializable serializable, xg.h hVar, int i4) {
        this.f1673a = i4;
        this.f1675c = serializable;
        this.f1674b = hVar;
    }
}
