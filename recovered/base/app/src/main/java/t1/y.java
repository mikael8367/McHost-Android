package t1;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f32738b = new y(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y f32739c = new y(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y f32740d = new y(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32741a;

    public /* synthetic */ y(int i4) {
        this.f32741a = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f32741a) {
            case 0:
                c1.d dVarF = ((y1.n) obj).f();
                c1.d dVarF2 = ((y1.n) obj2).f();
                int iCompare = Float.compare(dVarF.f2942a, dVarF2.f2942a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(dVarF.f2943b, dVarF2.f2943b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(dVarF.f2945d, dVarF2.f2945d);
                return iCompare3 != 0 ? iCompare3 : Float.compare(dVarF.f2944c, dVarF2.f2944c);
            case 1:
                c1.d dVarF3 = ((y1.n) obj).f();
                c1.d dVarF4 = ((y1.n) obj2).f();
                int iCompare4 = Float.compare(dVarF4.f2944c, dVarF3.f2944c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(dVarF3.f2943b, dVarF4.f2943b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(dVarF3.f2945d, dVarF4.f2945d);
                return iCompare6 != 0 ? iCompare6 : Float.compare(dVarF4.f2942a, dVarF3.f2942a);
            default:
                vf.g gVar = (vf.g) obj;
                vf.g gVar2 = (vf.g) obj2;
                int iCompare7 = Float.compare(((c1.d) gVar.f34445a).f2943b, ((c1.d) gVar2.f34445a).f2943b);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((c1.d) gVar.f34445a).f2945d, ((c1.d) gVar2.f34445a).f2945d);
        }
    }
}
