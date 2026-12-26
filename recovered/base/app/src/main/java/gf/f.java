package gf;

import cf.n5;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f22403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ File f22404c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(i iVar, File file, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22402a = i4;
        this.f22403b = iVar;
        this.f22404c = file;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22402a) {
            case 0:
                return new f(this.f22403b, this.f22404c, cVar, 0);
            default:
                return new f(this.f22403b, this.f22404c, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f22402a) {
            case 0:
                f fVar = (f) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                fVar.invokeSuspend(rVar);
                return rVar;
            default:
                return ((f) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        boolean zA;
        int i4 = this.f22402a;
        File file = this.f22404c;
        i iVar = this.f22403b;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                if (iVar.b(file)) {
                    File file2 = (File) iVar.f22467k.getValue();
                    if (file2 == null) {
                        zA = false;
                    } else {
                        try {
                            zA = kotlin.jvm.internal.m.a(file.getCanonicalFile(), file2.getCanonicalFile());
                        } catch (Exception unused) {
                            zA = kotlin.jvm.internal.m.a(file.getAbsolutePath(), file2.getAbsolutePath());
                        }
                    }
                    if (!zA) {
                        iVar.f22459b.getClass();
                        if (hg.l.u(file)) {
                            iVar.d(true);
                        }
                    }
                    break;
                }
                return vf.r.f34459a;
            default:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                if (!iVar.b(file)) {
                    return "";
                }
                iVar.f22459b.getClass();
                return hg.l.A(file);
        }
    }
}
