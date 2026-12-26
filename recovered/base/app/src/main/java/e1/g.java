package e1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f20463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f20464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f20465g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f20466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f20467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f20468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f20469d;

    static {
        p pVar = d.f20443c;
        f20463e = new e(pVar, pVar, 1);
        k kVar = d.f20459t;
        f20464f = new g(pVar, kVar, 0);
        f20465g = new g(kVar, pVar, 0);
    }

    public g(c cVar, c cVar2, c cVar3, float[] fArr) {
        this.f20466a = cVar;
        this.f20467b = cVar2;
        this.f20468c = cVar3;
        this.f20469d = fArr;
    }

    public long a(float f10, float f11, float f12, float f13) {
        c cVar = this.f20467b;
        long jD = cVar.d(f10, f11, f12);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE = cVar.e(f10, f11, f12);
        float[] fArr = this.f20469d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE *= fArr[2];
        }
        float f14 = fIntBitsToFloat2;
        float f15 = fIntBitsToFloat;
        return this.f20468c.f(f15, f14, fE, f13, this.f20466a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Illegal instructions before constructor call */
    public g(c cVar, c cVar2, int i4) {
        float[] fArr;
        long j = cVar.f20439b;
        long j10 = b.f20433a;
        c cVarA = b.a(j, j10) ? i.a(cVar) : cVar;
        c cVarA2 = b.a(cVar2.f20439b, j10) ? i.a(cVar2) : cVar2;
        if (i4 == 3) {
            boolean zA = b.a(cVar.f20439b, j10);
            boolean zA2 = b.a(cVar2.f20439b, j10);
            if (!(zA && zA2) && (zA || zA2)) {
                r rVar = ((p) (zA ? cVar : cVar2)).f20489d;
                float[] fArrA = i.f20474e;
                float[] fArrA2 = zA ? rVar.a() : fArrA;
                fArrA = zA2 ? rVar.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            } else {
                fArr = null;
            }
        } else {
            fArr = null;
        }
        this(cVar2, cVarA, cVarA2, fArr);
    }
}
