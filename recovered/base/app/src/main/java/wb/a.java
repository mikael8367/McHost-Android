package wb;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ub.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34867a;

    @Override // ub.a
    public final void a(Object obj, Object obj2) {
        switch (this.f34867a) {
            case 0:
                throw new ub.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                ub.e eVar = (ub.e) obj2;
                eVar.e(xb.f.f35891g, entry.getKey());
                eVar.e(xb.f.f35892h, entry.getValue());
                return;
            default:
                throw new ub.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
