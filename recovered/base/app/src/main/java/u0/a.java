package u0;

import bf.x0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f33193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f33194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f33195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f33196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f33197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object[] f33198f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, m mVar, j jVar, String str, Object obj, Object[] objArr) {
        super(0);
        this.f33193a = bVar;
        this.f33194b = mVar;
        this.f33195c = jVar;
        this.f33196d = str;
        this.f33197e = obj;
        this.f33198f = objArr;
    }

    @Override // kg.a
    public final Object invoke() {
        boolean z2;
        b bVar = this.f33193a;
        j jVar = bVar.f33200b;
        j jVar2 = this.f33195c;
        boolean z8 = true;
        if (jVar != jVar2) {
            bVar.f33200b = jVar2;
            z2 = true;
        } else {
            z2 = false;
        }
        String str = bVar.f33201c;
        String str2 = this.f33196d;
        if (kotlin.jvm.internal.m.a(str, str2)) {
            z8 = z2;
        } else {
            bVar.f33201c = str2;
        }
        bVar.f33199a = this.f33194b;
        bVar.f33202d = this.f33197e;
        bVar.f33203e = this.f33198f;
        i iVar = bVar.f33204f;
        if (iVar != null && z8) {
            ((x0) iVar).z();
            bVar.f33204f = null;
            bVar.b();
        }
        return r.f34459a;
    }
}
