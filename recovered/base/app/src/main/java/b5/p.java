package b5;

import cf.n5;
import cf.t5;
import cf.wa;
import java.io.File;
import java.nio.file.Files;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2089a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2092d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(ag.c cVar, wa waVar, String str, String str2) {
        super(1, cVar);
        this.f2090b = str;
        this.f2091c = waVar;
        this.f2092d = str2;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        switch (this.f2089a) {
            case 0:
                return new p((r) this.f2091c, this.f2090b, (kg.c) this.f2092d, cVar);
            default:
                return new p(cVar, (wa) this.f2091c, this.f2090b, (String) this.f2092d);
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        ag.c cVar = (ag.c) obj;
        switch (this.f2089a) {
            case 0:
                return ((p) create(cVar)).invokeSuspend(vf.r.f34459a);
            default:
                p pVar = (p) create(cVar);
                vf.r rVar = vf.r.f34459a;
                pVar.invokeSuspend(rVar);
                return rVar;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f2089a;
        String input = this.f2090b;
        Object obj2 = this.f2091c;
        Object obj3 = this.f2092d;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                g5.c cVarJ0 = ((r) obj2).f2099b.j0(input);
                try {
                    Object objInvoke = ((kg.c) obj3).invoke(cVarJ0);
                    t5.e(cVarJ0, null);
                    return objInvoke;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        t5.e(cVarJ0, th2);
                        throw th3;
                    }
                }
            default:
                String str = (String) obj3;
                wa waVar = (wa) obj2;
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                Pattern patternCompile = Pattern.compile("[0-9]+-[a-f0-9-]{36}");
                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                kotlin.jvm.internal.m.f(input, "input");
                if (!patternCompile.matcher(input).matches()) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                File file = new File(waVar.o(str), input);
                if (Files.isSymbolicLink(file.toPath()) || !kotlin.jvm.internal.m.a(file.getCanonicalFile().getParentFile(), waVar.o(str).getCanonicalFile())) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (hg.l.u(file)) {
                    return vf.r.f34459a;
                }
                throw new IllegalStateException("Could not remove checkpoint");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, String str, kg.c cVar, ag.c cVar2) {
        super(1, cVar2);
        this.f2091c = rVar;
        this.f2090b = str;
        this.f2092d = cVar;
    }
}
