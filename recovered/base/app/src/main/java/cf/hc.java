package cf;

import android.os.ParcelFileDescriptor;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class hc extends cg.i implements kg.e {
    public Object C;
    public Object D;
    public /* synthetic */ Object E;
    public Object F;
    public Object G;
    public Object H;
    public final /* synthetic */ Object I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3886a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f3891f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc(k6.f fVar, k6.a aVar, p6.m mVar, List list, e6.c cVar, p6.i iVar, ag.c cVar2) {
        super(2, cVar2);
        this.D = fVar;
        this.E = aVar;
        this.F = mVar;
        this.G = list;
        this.H = cVar;
        this.I = iVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f3886a) {
            case 0:
                hc hcVar = new hc((kotlin.jvm.internal.x) this.D, (int[]) this.F, (ParcelFileDescriptor.AutoCloseInputStream) this.G, (ParcelFileDescriptor.AutoCloseInputStream) this.H, (List) this.f3887b, (File) this.I, cVar);
                hcVar.E = obj;
                return hcVar;
            case 1:
                hc hcVar2 = new hc((k6.f) this.D, (k6.a) this.E, (p6.m) this.F, (List) this.G, (e6.c) this.H, (p6.i) this.I, cVar);
                hcVar2.f3891f = obj;
                return hcVar2;
            default:
                hc hcVar3 = new hc((ze.u) this.I, cVar);
                hcVar3.E = obj;
                return hcVar3;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f3886a) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((hc) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:183:0x040a  */
    /* JADX WARN: Code duplicated, block: B:185:0x040e  */
    /* JADX WARN: Code duplicated, block: B:187:0x041a  */
    /* JADX WARN: Code duplicated, block: B:188:0x041c  */
    /* JADX WARN: Code duplicated, block: B:191:0x0421  */
    /* JADX WARN: Code duplicated, block: B:257:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x02e0: INVOKE (r2 I:kotlinx.coroutines.sync.Mutex), (r14 I:java.lang.Object) INTERFACE call: kotlinx.coroutines.sync.Mutex.Q(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:737), block:B:132:0x02e0 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:127:0x02d9 -> B:115:0x026d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:184:0x040c -> B:173:0x03eb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:190:0x041f -> B:173:0x03eb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:192:0x0434 -> B:194:0x0438). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 1228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.hc.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc(kotlin.jvm.internal.x xVar, int[] iArr, ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream, ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream2, List list, File file, ag.c cVar) {
        super(2, cVar);
        this.D = xVar;
        this.F = iArr;
        this.G = autoCloseInputStream;
        this.H = autoCloseInputStream2;
        this.f3887b = list;
        this.I = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc(ze.u uVar, ag.c cVar) {
        super(2, cVar);
        this.I = uVar;
    }
}
