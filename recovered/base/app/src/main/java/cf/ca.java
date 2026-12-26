package cf;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ca extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f3388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wa f3389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f3390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ File f3391d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca(wa waVar, String str, File file, ag.c cVar) {
        super(2, cVar);
        this.f3389b = waVar;
        this.f3390c = str;
        this.f3391d = file;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        ca caVar = new ca(this.f3389b, this.f3390c, this.f3391d, cVar);
        caVar.f3388a = obj;
        return caVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((ca) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws IOException {
        ug.c0 c0Var = (ug.c0) this.f3388a;
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        ug.i1 i1Var = (ug.i1) c0Var.getCoroutineContext().get(ug.h1.f33558a);
        List list = uf.E;
        OkHttpClient okHttpClient = this.f3389b.f5187m;
        HttpUrl.f28952k.getClass();
        uf ufVar = new uf(null, rf.b(okHttpClient, HttpUrl.Companion.c(this.f3390c), (8 & 4) != 0 ? null : "McHost/1.2.110 (contact: mchostappsupport@gmail.com)", new of(0)), new h(i1Var, 1), new bf.c(5), 8);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(this.f3391d);
            try {
                long jG = s5.r.g(ufVar, fileOutputStream, 65536);
                fileOutputStream.close();
                Long l10 = new Long(jG);
                ufVar.close();
                return l10;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(ufVar, th4);
                throw th5;
            }
        }
    }
}
