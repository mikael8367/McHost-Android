package f2;

import java.util.List;
import l0.a1;
import l0.h2;
import l0.o0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f21531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f21532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kg.c f21533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a1 f21534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21535e = true;

    public c(List list, Object obj, b0 b0Var, ze.f fVar, kg.c cVar, d7.j jVar) {
        this.f21531a = list;
        this.f21532b = b0Var;
        this.f21533c = cVar;
        this.f21534d = l0.p.M(obj, o0.f26392e);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a4 A[Catch: all -> 0x0036, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0031, B:37:0x00a4), top: B:44:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00a4 -> B:38:0x00ad). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(cg.c r12) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.c.a(cg.c):java.lang.Object");
    }

    @Override // l0.h2
    public final Object getValue() {
        return this.f21534d.getValue();
    }
}
