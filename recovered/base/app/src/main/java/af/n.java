package af;

import cf.cc;
import cf.h9;
import cf.qk;
import com.mcdroid.service.ServerProcess;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends cg.i implements kg.e {
    public Object C;
    public Object D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f696f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(int i4, ag.c cVar, Object obj, String str) {
        super(2, cVar);
        this.f691a = i4;
        this.D = obj;
        this.f695e = str;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f691a) {
            case 0:
                return new n(0, cVar, (x) this.D, (String) this.f695e);
            case 1:
                n nVar = new n(1, cVar, (bf.c2) this.D, (String) this.f695e);
                nVar.C = obj;
                return nVar;
            case 2:
                return new n((h9) this.f692b, (cc) this.f695e, cVar);
            case 3:
                return new n(3, cVar, (qk) this.D, (String) this.f695e);
            case 4:
                return new n((FileOutputStream) this.D, (ServerProcess) this.f692b, (bi.c) this.f695e, this.f694d, cVar);
            default:
                return new n(5, cVar, (ze.u) this.D, (String) this.f695e);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f691a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((n) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0262  */
    /* JADX WARN: Code duplicated, block: B:115:0x0264 A[Catch: all -> 0x027f, Exception -> 0x0283, CancellationException -> 0x0286, TryCatch #16 {CancellationException -> 0x0286, Exception -> 0x0283, all -> 0x027f, blocks: (B:112:0x025a, B:115:0x0264, B:116:0x026d, B:118:0x0273, B:124:0x028a, B:125:0x0297, B:127:0x029d, B:128:0x02a9, B:137:0x02ca, B:131:0x02b5, B:132:0x02b9, B:134:0x02bf), top: B:259:0x025a }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0273 A[Catch: all -> 0x027f, Exception -> 0x0283, CancellationException -> 0x0286, LOOP:0: B:116:0x026d->B:118:0x0273, LOOP_END, TryCatch #16 {CancellationException -> 0x0286, Exception -> 0x0283, all -> 0x027f, blocks: (B:112:0x025a, B:115:0x0264, B:116:0x026d, B:118:0x0273, B:124:0x028a, B:125:0x0297, B:127:0x029d, B:128:0x02a9, B:137:0x02ca, B:131:0x02b5, B:132:0x02b9, B:134:0x02bf), top: B:259:0x025a }] */
    /* JADX WARN: Code duplicated, block: B:127:0x029d A[Catch: all -> 0x027f, Exception -> 0x0283, CancellationException -> 0x0286, LOOP:1: B:125:0x0297->B:127:0x029d, LOOP_END, TryCatch #16 {CancellationException -> 0x0286, Exception -> 0x0283, all -> 0x027f, blocks: (B:112:0x025a, B:115:0x0264, B:116:0x026d, B:118:0x0273, B:124:0x028a, B:125:0x0297, B:127:0x029d, B:128:0x02a9, B:137:0x02ca, B:131:0x02b5, B:132:0x02b9, B:134:0x02bf), top: B:259:0x025a }] */
    /* JADX WARN: Code duplicated, block: B:130:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:131:0x02b5 A[Catch: all -> 0x027f, Exception -> 0x0283, CancellationException -> 0x0286, TryCatch #16 {CancellationException -> 0x0286, Exception -> 0x0283, all -> 0x027f, blocks: (B:112:0x025a, B:115:0x0264, B:116:0x026d, B:118:0x0273, B:124:0x028a, B:125:0x0297, B:127:0x029d, B:128:0x02a9, B:137:0x02ca, B:131:0x02b5, B:132:0x02b9, B:134:0x02bf), top: B:259:0x025a }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02bf A[Catch: all -> 0x027f, Exception -> 0x0283, CancellationException -> 0x0286, TryCatch #16 {CancellationException -> 0x0286, Exception -> 0x0283, all -> 0x027f, blocks: (B:112:0x025a, B:115:0x0264, B:116:0x026d, B:118:0x0273, B:124:0x028a, B:125:0x0297, B:127:0x029d, B:128:0x02a9, B:137:0x02ca, B:131:0x02b5, B:132:0x02b9, B:134:0x02bf), top: B:259:0x025a }] */
    /* JADX WARN: Code duplicated, block: B:263:0x02b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x02c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:? A[LOOP:2: B:132:0x02b9->B:265:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00d1 -> B:41:0x00d5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 1270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(h9 h9Var, cc ccVar, ag.c cVar) {
        super(2, cVar);
        this.f691a = 2;
        this.f692b = h9Var;
        this.f695e = ccVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(FileOutputStream fileOutputStream, ServerProcess serverProcess, bi.c cVar, int i4, ag.c cVar2) {
        super(2, cVar2);
        this.f691a = 4;
        this.D = fileOutputStream;
        this.f692b = serverProcess;
        this.f695e = cVar;
        this.f694d = i4;
    }
}
