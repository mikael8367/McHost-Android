package l0;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l1 extends cg.i implements kg.f {
    public n0.b C;
    public int D;
    public /* synthetic */ p0 E;
    public final /* synthetic */ m1 F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f26325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f26326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f26327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Set f26328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Set f26329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n0.b f26330f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(m1 m1Var, ag.c cVar) {
        super(3, cVar);
        this.F = m1Var;
    }

    public static final void j(List list, List list2, List list3, Set set, Set set2, n0.b bVar, n0.b bVar2) {
        list.clear();
        list2.clear();
        list3.clear();
        set.clear();
        set2.clear();
        bVar.clear();
        bVar2.clear();
    }

    public static final void k(List list, m1 m1Var) {
        list.clear();
        synchronized (m1Var.f26342b) {
            try {
                ArrayList arrayList = m1Var.j;
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    list.add((s0) arrayList.get(i4));
                }
                m1Var.j.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        l1 l1Var = new l1(this.F, (ag.c) obj3);
        l1Var.E = (p0) obj2;
        l1Var.invokeSuspend(vf.r.f34459a);
        return bg.a.f2840a;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0092 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:17:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:21:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ca A[Catch: all -> 0x00e1, TRY_LEAVE, TryCatch #0 {, blocks: (B:19:0x00c2, B:22:0x00ca), top: B:63:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00de  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:43:0x011e  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x011e -> B:44:0x0126). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x01ae -> B:12:0x008d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.l1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
