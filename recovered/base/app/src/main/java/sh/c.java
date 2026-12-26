package sh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends androidx.room.p0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f32224f = new c(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f32225g = new c(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f32226e;

    public /* synthetic */ c(int i4) {
        this.f32226e = i4;
    }

    @Override // androidx.room.p0
    public final boolean f(Object obj, Object obj2) {
        switch (this.f32226e) {
            case 0:
                b bVar = (b) obj;
                b bVar2 = (b) obj2;
                return bVar == bVar2 || (bVar2 != null && bVar.f32213a.f32249b == bVar2.f32213a.f32249b && bVar.f32214b == bVar2.f32214b && bVar.f32217e.equals(bVar2.f32217e));
            default:
                b bVar3 = (b) obj;
                b bVar4 = (b) obj2;
                return bVar3 == bVar4 || (bVar4 != null && bVar3.f32213a.f32249b == bVar4.f32213a.f32249b && bVar3.f32215c.equals(bVar4.f32215c));
        }
    }

    @Override // androidx.room.p0
    public final int i(Object obj) {
        switch (this.f32226e) {
            case 0:
                b bVar = (b) obj;
                return bVar.f32217e.hashCode() + ((((217 + bVar.f32213a.f32249b) * 31) + bVar.f32214b) * 31);
            default:
                b bVar2 = (b) obj;
                return cf.v.y(cf.v.Q(cf.v.P(7, bVar2.f32213a.f32249b), bVar2.f32215c), 2);
        }
    }
}
