package gf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f22666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f22667c;

    public /* synthetic */ n(u uVar, String str, int i4) {
        this.f22665a = i4;
        this.f22666b = uVar;
        this.f22667c = str;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        xg.h1 h1Var;
        Object obj2;
        xg.h1 h1Var2;
        Object obj3;
        Object obj4;
        n nVar = this;
        switch (nVar.f22665a) {
            case 0:
                String str = (String) obj;
                n nVar2 = this;
                xg.h1 h1Var3 = nVar2.f22666b.f22773c;
                while (true) {
                    Object value = h1Var3.getValue();
                    xg.h1 h1Var4 = h1Var3;
                    m mVarA = (m) value;
                    if (kotlin.jvm.internal.m.a(mVarA.f22630a, nVar2.f22667c)) {
                        h1Var = h1Var4;
                        mVarA = m.a(mVarA, null, null, 0, 0, 0, false, null, null, false, false, str, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67106815);
                        obj2 = value;
                    } else {
                        h1Var = h1Var4;
                        obj2 = value;
                    }
                    if (!h1Var.i(obj2, mVarA)) {
                        h1Var3 = h1Var;
                        nVar2 = this;
                    }
                    break;
                }
                break;
            case 1:
                String str2 = (String) obj;
                n nVar3 = this;
                xg.h1 h1Var5 = nVar3.f22666b.f22773c;
                while (true) {
                    Object value2 = h1Var5.getValue();
                    xg.h1 h1Var6 = h1Var5;
                    m mVarA2 = (m) value2;
                    if (kotlin.jvm.internal.m.a(mVarA2.f22630a, nVar3.f22667c)) {
                        h1Var2 = h1Var6;
                        mVarA2 = m.a(mVarA2, null, null, 0, 0, 0, false, null, null, false, false, str2, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67106815);
                        obj3 = value2;
                    } else {
                        h1Var2 = h1Var6;
                        obj3 = value2;
                    }
                    if (!h1Var2.i(obj3, mVarA2)) {
                        h1Var5 = h1Var2;
                        nVar3 = this;
                    }
                    break;
                }
                break;
            default:
                String str3 = (String) obj;
                xg.h1 h1Var7 = nVar.f22666b.f22773c;
                while (true) {
                    Object value3 = h1Var7.getValue();
                    m mVarA3 = (m) value3;
                    if (kotlin.jvm.internal.m.a(mVarA3.f22630a, nVar.f22667c)) {
                        obj4 = value3;
                        mVarA3 = m.a(mVarA3, null, null, 0, 0, 0, false, null, null, false, false, str3, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67106815);
                    } else {
                        obj4 = value3;
                    }
                    if (!h1Var7.i(obj4, mVarA3)) {
                        nVar = this;
                    }
                    break;
                }
                break;
        }
        return vf.r.f34459a;
    }
}
