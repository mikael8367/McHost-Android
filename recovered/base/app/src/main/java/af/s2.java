package af;

import cf.pj;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s2 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f825c;

    public /* synthetic */ s2(String str, int i4, String str2) {
        this.f823a = i4;
        this.f824b = str;
        this.f825c = str2;
    }

    @Override // kg.c
    public final Object invoke(Object obj) throws Exception {
        switch (this.f823a) {
            case 0:
                String str = this.f825c;
                g5.c cVarJ0 = ((g5.a) obj).j0("SELECT * FROM map_markers WHERE source=? AND dimension=? ORDER BY name");
                String str2 = this.f824b;
                try {
                    if (str2 == null) {
                        cVarJ0.f(1);
                    } else {
                        cVarJ0.x(1, str2);
                    }
                    cVarJ0.x(2, str);
                    int iM = pj.m(cVarJ0, "id");
                    int iM2 = pj.m(cVarJ0, "source");
                    int iM3 = pj.m(cVarJ0, "dimension");
                    int iM4 = pj.m(cVarJ0, MediationMetaData.KEY_NAME);
                    int iM5 = pj.m(cVarJ0, "icon");
                    int iM6 = pj.m(cVarJ0, "x");
                    int iM7 = pj.m(cVarJ0, "z");
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ0.c0()) {
                        arrayList.add(new c3(cVarJ0.isNull(iM) ? null : cVarJ0.S(iM), cVarJ0.isNull(iM2) ? null : cVarJ0.S(iM2), cVarJ0.isNull(iM3) ? null : cVarJ0.S(iM3), cVarJ0.isNull(iM4) ? null : cVarJ0.S(iM4), cVarJ0.isNull(iM5) ? null : cVarJ0.S(iM5), cVarJ0.getDouble(iM6), cVarJ0.getDouble(iM7)));
                        break;
                    }
                    cVarJ0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    cVarJ0.close();
                    throw th2;
                }
            case 1:
                g5.c cVarJ1 = ((g5.a) obj).j0("SELECT COUNT(*) FROM map_tiles WHERE source=? AND dimension=?");
                String str3 = this.f824b;
                try {
                    if (str3 == null) {
                        cVarJ1.f(1);
                    } else {
                        cVarJ1.x(1, str3);
                    }
                    String str4 = this.f825c;
                    if (str4 == null) {
                        cVarJ1.f(2);
                    } else {
                        cVarJ1.x(2, str4);
                    }
                    Integer numValueOf = null;
                    if (cVarJ1.c0() && !cVarJ1.isNull(0)) {
                        numValueOf = Integer.valueOf((int) cVarJ1.getLong(0));
                        break;
                    }
                    cVarJ1.close();
                    return numValueOf;
                } catch (Throwable th3) {
                    cVarJ1.close();
                    throw th3;
                }
            case 2:
                int iIntValue = ((Integer) obj).intValue();
                String str5 = this.f824b;
                String str6 = this.f825c;
                if (iIntValue == 1) {
                    return str5 + '-' + str6 + ".jar";
                }
                return str5 + '-' + str6 + '-' + iIntValue + ".jar";
            case 3:
                g5.c cVarJ2 = ((g5.a) obj).j0("DELETE FROM managed_plugins WHERE serverId = ? AND projectId = ?");
                String str7 = this.f824b;
                try {
                    if (str7 == null) {
                        cVarJ2.f(1);
                    } else {
                        cVarJ2.x(1, str7);
                    }
                    String str8 = this.f825c;
                    if (str8 == null) {
                        cVarJ2.f(2);
                    } else {
                        cVarJ2.x(2, str8);
                    }
                    cVarJ2.c0();
                    cVarJ2.close();
                } catch (Throwable th4) {
                    cVarJ2.close();
                    throw th4;
                }
                break;
            default:
                String str9 = this.f824b;
                g5.c cVarJ3 = ((g5.a) obj).j0("UPDATE diagnostic_incidents SET state='LOCAL',payload=? WHERE id=?");
                try {
                    cVarJ3.x(1, str9);
                    String str10 = this.f825c;
                    if (str10 == null) {
                        cVarJ3.f(2);
                    } else {
                        cVarJ3.x(2, str10);
                    }
                    cVarJ3.c0();
                } finally {
                    cVarJ3.close();
                }
                break;
        }
        return vf.r.f34459a;
    }
}
