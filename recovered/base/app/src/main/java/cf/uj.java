package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class uj extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f5038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5039c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj() {
        super(2, null);
        this.f5037a = 2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f5037a) {
            case 0:
                return new uj((List) this.f5038b, cVar);
            case 1:
                uj ujVar = new uj(this.f5039c, cVar);
                ujVar.f5038b = obj;
                return ujVar;
            case 2:
                uj ujVar2 = new uj(2, cVar, 2);
                ujVar2.f5038b = obj;
                return ujVar2;
            default:
                uj ujVar3 = new uj(2, cVar, 3);
                ujVar3.f5038b = obj;
                return ujVar3;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f5037a) {
            case 0:
                return ((uj) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                uj ujVar = (uj) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar = vf.r.f34459a;
                ujVar.invokeSuspend(rVar);
                return rVar;
            case 2:
                ((uj) create((l0.f1) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            default:
                ((uj) create((xg.h) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006c A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0043 -> B:13:0x0025). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x006a -> B:29:0x006d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x0046
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.uj.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj(int i4, ag.c cVar) {
        super(2, cVar);
        this.f5037a = 1;
        this.f5039c = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uj(int i4, ag.c cVar, int i10) {
        super(i4, cVar);
        this.f5037a = i10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj(List list, ag.c cVar) {
        super(2, cVar);
        this.f5037a = 0;
        this.f5038b = list;
    }
}
