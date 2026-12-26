package cf;

import java.io.File;
import java.util.Properties;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ta extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.g f4920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ wa f4922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f4923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kg.c f4925f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta(wa waVar, String str, boolean z2, kg.c cVar, ag.c cVar2) {
        super(1, cVar2);
        this.f4922c = waVar;
        this.f4923d = str;
        this.f4924e = z2;
        this.f4925f = cVar;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new ta(this.f4922c, this.f4923d, this.f4924e, this.f4925f, cVar);
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        return ((ta) create((ag.c) obj)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fd  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        xe.g gVar;
        Object objI;
        xe.g gVar2;
        File file;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f4921b;
        vf.r rVar = vf.r.f34459a;
        boolean z2 = this.f4924e;
        String str = this.f4923d;
        wa waVar = this.f4922c;
        if (i4 == 0) {
            n5.y(obj);
            this.f4921b = 1;
            obj = waVar.O(str, false, this);
            if (obj != aVar) {
            }
            return aVar;
        }
        if (i4 == 1) {
            n5.y(obj);
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gVar2 = this.f4920a;
            n5.y(obj);
        }
        gVar = gVar2;
        file = new File(waVar.r(gVar), ".mchost-bedrock-off");
        if (z2) {
            return Boolean.valueOf(file.delete());
        }
        hg.l.H(file, "off\n");
        return rVar;
        gVar = (xe.g) obj;
        waVar.getClass();
        wa.G(str);
        wa.s(str);
        if (z2) {
            q qVar = q.f4643a;
            OkHttpClient okHttpClient = waVar.f5186l;
            File fileR = waVar.r(gVar);
            this.f4920a = gVar;
            this.f4921b = 2;
            bh.e eVar = ug.p0.f33590a;
            Object objP = ug.e0.P(bh.d.f2868b, new l(okHttpClient, fileR, this.f4925f, null), this);
            if (objP != aVar) {
                objP = rVar;
            }
            if (objP != aVar) {
                gVar2 = gVar;
                gVar = gVar2;
            }
            return aVar;
        }
        q qVar2 = q.f4643a;
        File fileR2 = waVar.r(gVar);
        Properties propertiesJ = q.j(fileR2);
        if (propertiesJ != null) {
            for (j jVar : q.f4644b) {
                File file2 = new File(fileR2, jVar.f4008b);
                if (file2.isFile()) {
                    q qVar3 = q.f4643a;
                    try {
                        objI = q.k(file2);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    if (kotlin.jvm.internal.m.a(objI, propertiesJ.getProperty(jVar.f4007a.concat(".sha256"))) && !file2.delete()) {
                        throw new IllegalStateException("Cannot remove ".concat(jVar.f4008b).toString());
                    }
                }
            }
            if (!new File(fileR2, ".mchost-bedrock.properties").delete()) {
                throw new IllegalStateException("Cannot remove Bedrock marker");
            }
            new File(fileR2, ".mchost-bedrock-config").delete();
        }
        file = new File(waVar.r(gVar), ".mchost-bedrock-off");
        if (z2) {
            return Boolean.valueOf(file.delete());
        }
        hg.l.H(file, "off\n");
        return rVar;
    }
}
