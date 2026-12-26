package af;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v2 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f892e;

    public /* synthetic */ v2(int i4, String str, String str2, String str3, String str4) {
        this.f888a = i4;
        this.f889b = str;
        this.f890c = str2;
        this.f891d = str3;
        this.f892e = str4;
    }

    @Override // kg.c
    public final Object invoke(Object obj) throws Exception {
        switch (this.f888a) {
            case 0:
                String str = this.f890c;
                g5.c cVarJ0 = ((g5.a) obj).j0("UPDATE map_sources SET name=?, bridgeState=?, bridgeVersion=? WHERE id=?");
                String str2 = this.f889b;
                try {
                    if (str2 == null) {
                        cVarJ0.f(1);
                    } else {
                        cVarJ0.x(1, str2);
                    }
                    cVarJ0.x(2, str);
                    String str3 = this.f891d;
                    if (str3 == null) {
                        cVarJ0.f(3);
                    } else {
                        cVarJ0.x(3, str3);
                    }
                    String str4 = this.f892e;
                    if (str4 == null) {
                        cVarJ0.f(4);
                    } else {
                        cVarJ0.x(4, str4);
                    }
                    cVarJ0.c0();
                    cVarJ0.close();
                } catch (Throwable th2) {
                    cVarJ0.close();
                    throw th2;
                }
                break;
            case 1:
                g5.c cVarJ1 = ((g5.a) obj).j0("UPDATE managed_plugins SET name = ? WHERE serverId = ? AND projectId = ? AND versionId = ? AND name = versionNumber");
                String str5 = this.f889b;
                try {
                    if (str5 == null) {
                        cVarJ1.f(1);
                    } else {
                        cVarJ1.x(1, str5);
                    }
                    String str6 = this.f890c;
                    if (str6 == null) {
                        cVarJ1.f(2);
                    } else {
                        cVarJ1.x(2, str6);
                    }
                    String str7 = this.f891d;
                    if (str7 == null) {
                        cVarJ1.f(3);
                    } else {
                        cVarJ1.x(3, str7);
                    }
                    String str8 = this.f892e;
                    if (str8 == null) {
                        cVarJ1.f(4);
                    } else {
                        cVarJ1.x(4, str8);
                    }
                    cVarJ1.c0();
                    cVarJ1.close();
                } catch (Throwable th3) {
                    cVarJ1.close();
                    throw th3;
                }
                break;
            default:
                g5.c cVarJ2 = ((g5.a) obj).j0("UPDATE managed_plugins SET platform = ? WHERE serverId = ? AND projectId = ? AND versionId = ? AND platform = ''");
                String str9 = this.f889b;
                try {
                    if (str9 == null) {
                        cVarJ2.f(1);
                    } else {
                        cVarJ2.x(1, str9);
                    }
                    String str10 = this.f890c;
                    if (str10 == null) {
                        cVarJ2.f(2);
                    } else {
                        cVarJ2.x(2, str10);
                    }
                    String str11 = this.f891d;
                    if (str11 == null) {
                        cVarJ2.f(3);
                    } else {
                        cVarJ2.x(3, str11);
                    }
                    String str12 = this.f892e;
                    if (str12 == null) {
                        cVarJ2.f(4);
                    } else {
                        cVarJ2.x(4, str12);
                    }
                    cVarJ2.c0();
                    cVarJ2.close();
                } catch (Throwable th4) {
                    cVarJ2.close();
                    throw th4;
                }
                break;
        }
        return vf.r.f34459a;
    }
}
