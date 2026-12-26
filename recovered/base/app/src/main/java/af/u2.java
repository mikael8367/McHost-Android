package af;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u2 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f869d;

    public /* synthetic */ u2(String str, String str2, int i4, String str3) {
        this.f866a = i4;
        this.f867b = str;
        this.f868c = str2;
        this.f869d = str3;
    }

    @Override // kg.c
    public final Object invoke(Object obj) throws Exception {
        switch (this.f866a) {
            case 0:
                g5.c cVarJ0 = ((g5.a) obj).j0("DELETE FROM map_markers WHERE id=? AND source=? AND dimension=?");
                String str = this.f867b;
                try {
                    if (str == null) {
                        cVarJ0.f(1);
                    } else {
                        cVarJ0.x(1, str);
                    }
                    String str2 = this.f868c;
                    if (str2 == null) {
                        cVarJ0.f(2);
                    } else {
                        cVarJ0.x(2, str2);
                    }
                    String str3 = this.f869d;
                    if (str3 == null) {
                        cVarJ0.f(3);
                    } else {
                        cVarJ0.x(3, str3);
                    }
                    cVarJ0.c0();
                    cVarJ0.close();
                } catch (Throwable th2) {
                    cVarJ0.close();
                    throw th2;
                }
                break;
            case 1:
                String str4 = this.f869d;
                g5.c cVarJ1 = ((g5.a) obj).j0("UPDATE remote_executions SET status=?,result=? WHERE id=?");
                String str5 = this.f867b;
                try {
                    if (str5 == null) {
                        cVarJ1.f(1);
                    } else {
                        cVarJ1.x(1, str5);
                    }
                    String str6 = this.f868c;
                    if (str6 == null) {
                        cVarJ1.f(2);
                    } else {
                        cVarJ1.x(2, str6);
                    }
                    cVarJ1.x(3, str4);
                    cVarJ1.c0();
                    cVarJ1.close();
                } catch (Throwable th3) {
                    cVarJ1.close();
                    throw th3;
                }
                break;
            default:
                y1.j semantics = (y1.j) obj;
                kotlin.jvm.internal.m.f(semantics, "$this$semantics");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f867b);
                sb2.append(' ');
                sb2.append(this.f868c);
                sb2.append(' ');
                String str7 = this.f869d;
                if (str7 == null) {
                    str7 = "";
                }
                sb2.append(str7);
                y1.s.d(semantics, sb2.toString());
                break;
        }
        return vf.r.f34459a;
    }
}
