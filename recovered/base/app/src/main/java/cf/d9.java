package cf;

import java.io.File;
import java.io.IOException;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d9 implements v8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n6 f3493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n6 f3494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h9 f3495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dc f3496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f3497e;

    public d9(n6 n6Var, h9 h9Var, dc dcVar, boolean z2) {
        this.f3494b = n6Var;
        this.f3495c = h9Var;
        this.f3496d = dcVar;
        this.f3497e = z2;
        this.f3493a = n6Var;
    }

    @Override // cf.v8
    public final n6 i() {
        return this.f3493a;
    }

    @Override // cf.v8
    public final Object s(File file, kg.h hVar, ag.c cVar) {
        we.m mVar = this.f3495c.f3866b;
        bh.e eVar = ug.p0.f33590a;
        return ug.e0.P(bh.d.f2868b, new nb(hVar, file, mVar, this.f3494b, this.f3497e, null), cVar);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // cf.v8
    public final Object v(File file, kg.f fVar, ag.c cVar) throws IOException {
        c9 c9Var;
        File file2;
        if (cVar instanceof c9) {
            c9Var = (c9) cVar;
            int i4 = c9Var.f3387d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c9Var.f3387d = i4 - Integer.MIN_VALUE;
            } else {
                c9Var = new c9(this, cVar);
            }
        } else {
            c9Var = new c9(this, cVar);
        }
        c9 c9Var2 = c9Var;
        Object obj = c9Var2.f3385b;
        bg.a aVar = bg.a.f2840a;
        int i10 = c9Var2.f3387d;
        if (i10 == 0) {
            n5.y(obj);
            z6 z6Var = this.f3495c.f3865a;
            z zVar = this.f3496d.j;
            String str = zVar.f5395a;
            long j = zVar.f5397c;
            a aVar2 = this.f3494b.f4400e;
            c9Var2.f3384a = file;
            c9Var2.f3387d = 1;
            if (z6Var.a(j, aVar2, c9Var2, file, str, fVar) == aVar) {
                return aVar;
            }
            file2 = file;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file2 = c9Var2.f3384a;
            n5.y(obj);
        }
        ZipFile zipFile = new ZipFile(file2);
        try {
            if (zipFile.getEntry("modrinth.index.json") == null) {
                throw new sc("INVALID_MANIFEST", "No root modrinth.index.json found.", wf.u.f35061a);
            }
            zipFile.close();
            return vf.r.f34459a;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(zipFile, th2);
                throw th3;
            }
        }
    }
}
