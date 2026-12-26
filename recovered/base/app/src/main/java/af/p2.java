package af;

import cf.pj;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p2 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f755b;

    public /* synthetic */ p2(String str, int i4) {
        this.f754a = i4;
        this.f755b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object b(Object obj) throws Exception {
        g5.c cVarJ0 = ((g5.a) obj).j0("SELECT * FROM servers WHERE id = ? LIMIT 1");
        String str = this.f755b;
        try {
            if (str == null) {
                cVarJ0.f(1);
            } else {
                cVarJ0.x(1, str);
            }
            int iM = pj.m(cVarJ0, "id");
            int iM2 = pj.m(cVarJ0, MediationMetaData.KEY_NAME);
            int iM3 = pj.m(cVarJ0, "slotOrder");
            int iM4 = pj.m(cVarJ0, "displayOrder");
            int iM5 = pj.m(cVarJ0, HandleInvocationsFromAdViewer.KEY_AD_TYPE);
            int iM6 = pj.m(cVarJ0, "port");
            int iM7 = pj.m(cVarJ0, "memoryMb");
            int iM8 = pj.m(cVarJ0, "viewDistance");
            int iM9 = pj.m(cVarJ0, "simulationDistance");
            int iM10 = pj.m(cVarJ0, "maxPlayers");
            int iM11 = pj.m(cVarJ0, "gamemode");
            int iM12 = pj.m(cVarJ0, "difficulty");
            int iM13 = pj.m(cVarJ0, "motd");
            int iM14 = pj.m(cVarJ0, "onlineMode");
            int iM15 = pj.m(cVarJ0, "whitelistEnabled");
            int iM16 = pj.m(cVarJ0, "whitelistJson");
            int iM17 = pj.m(cVarJ0, "hardcore");
            int iM18 = pj.m(cVarJ0, "autoBackupIntervalHours");
            int iM19 = pj.m(cVarJ0, "lastBackupTime");
            int iM20 = pj.m(cVarJ0, "jarFileName");
            int iM21 = pj.m(cVarJ0, "mcVersion");
            int iM22 = pj.m(cVarJ0, "useTunnel");
            int iM23 = pj.m(cVarJ0, "tunnelSubdomain");
            int iM24 = pj.m(cVarJ0, "tunnelPublicAddress");
            int iM25 = pj.m(cVarJ0, "allowExternalServerDownloadOnLaunch");
            int iM26 = pj.m(cVarJ0, "paperInstallState");
            int iM27 = pj.m(cVarJ0, "paperBuild");
            int iM28 = pj.m(cVarJ0, "paperSha256");
            int iM29 = pj.m(cVarJ0, "paperJavaVersion");
            int iM30 = pj.m(cVarJ0, "paperInstallError");
            int iM31 = pj.m(cVarJ0, "packSource");
            int iM32 = pj.m(cVarJ0, "packInstallPhase");
            int iM33 = pj.m(cVarJ0, "packInstallError");
            int iM34 = pj.m(cVarJ0, "packProvenance");
            int iM35 = pj.m(cVarJ0, "packLaunchProfile");
            int iM36 = pj.m(cVarJ0, "worldPreset");
            int iM37 = pj.m(cVarJ0, "worldPresetManifest");
            int iM38 = pj.m(cVarJ0, "paperFork");
            Object gVar = null;
            if (cVarJ0.c0()) {
                gVar = new xe.g(cVarJ0.isNull(iM) ? null : cVarJ0.S(iM), cVarJ0.isNull(iM2) ? null : cVarJ0.S(iM2), cVarJ0.getLong(iM3), cVarJ0.getLong(iM4), kj.e.o(cVarJ0.isNull(iM5) ? null : cVarJ0.S(iM5)), (int) cVarJ0.getLong(iM6), (int) cVarJ0.getLong(iM7), (int) cVarJ0.getLong(iM8), (int) cVarJ0.getLong(iM9), (int) cVarJ0.getLong(iM10), cVarJ0.isNull(iM11) ? null : cVarJ0.S(iM11), cVarJ0.isNull(iM12) ? null : cVarJ0.S(iM12), cVarJ0.isNull(iM13) ? null : cVarJ0.S(iM13), ((int) cVarJ0.getLong(iM14)) != 0, ((int) cVarJ0.getLong(iM15)) != 0, cVarJ0.isNull(iM16) ? null : cVarJ0.S(iM16), ((int) cVarJ0.getLong(iM17)) != 0, (int) cVarJ0.getLong(iM18), cVarJ0.getLong(iM19), cVarJ0.isNull(iM20) ? null : cVarJ0.S(iM20), cVarJ0.isNull(iM21) ? null : cVarJ0.S(iM21), ((int) cVarJ0.getLong(iM22)) != 0, cVarJ0.isNull(iM23) ? null : cVarJ0.S(iM23), cVarJ0.isNull(iM24) ? null : cVarJ0.S(iM24), ((int) cVarJ0.getLong(iM25)) != 0, cVarJ0.isNull(iM26) ? null : cVarJ0.S(iM26), cVarJ0.isNull(iM27) ? null : Integer.valueOf((int) cVarJ0.getLong(iM27)), cVarJ0.isNull(iM28) ? null : cVarJ0.S(iM28), cVarJ0.isNull(iM29) ? null : Integer.valueOf((int) cVarJ0.getLong(iM29)), cVarJ0.isNull(iM30) ? null : cVarJ0.S(iM30), cVarJ0.isNull(iM31) ? null : cVarJ0.S(iM31), cVarJ0.isNull(iM32) ? null : cVarJ0.S(iM32), cVarJ0.isNull(iM33) ? null : cVarJ0.S(iM33), cVarJ0.isNull(iM34) ? null : cVarJ0.S(iM34), cVarJ0.isNull(iM35) ? null : cVarJ0.S(iM35), cVarJ0.isNull(iM36) ? null : cVarJ0.S(iM36), cVarJ0.isNull(iM37) ? null : cVarJ0.S(iM37), cVarJ0.isNull(iM38) ? null : cVarJ0.S(iM38));
            }
            cVarJ0.close();
            return gVar;
        } catch (Throwable th2) {
            cVarJ0.close();
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object c(Object obj) throws Exception {
        g5.c cVarJ0 = ((g5.a) obj).j0("SELECT * FROM diagnostic_incidents WHERE id=?");
        String str = this.f755b;
        try {
            if (str == null) {
                cVarJ0.f(1);
            } else {
                cVarJ0.x(1, str);
            }
            int iM = pj.m(cVarJ0, "id");
            int iM2 = pj.m(cVarJ0, "owner");
            int iM3 = pj.m(cVarJ0, "server");
            int iM4 = pj.m(cVarJ0, "created");
            int iM5 = pj.m(cVarJ0, "fingerprint");
            int iM6 = pj.m(cVarJ0, "category");
            int iM7 = pj.m(cVarJ0, HandleInvocationsFromAdViewer.KEY_PAYLOAD);
            int iM8 = pj.m(cVarJ0, "excerpt");
            int iM9 = pj.m(cVarJ0, "state");
            int iM10 = pj.m(cVarJ0, "attempts");
            Object lVar = null;
            if (cVarJ0.c0()) {
                lVar = new ze.l(cVarJ0.isNull(iM) ? null : cVarJ0.S(iM), cVarJ0.isNull(iM2) ? null : cVarJ0.S(iM2), cVarJ0.isNull(iM3) ? null : cVarJ0.S(iM3), cVarJ0.getLong(iM4), cVarJ0.isNull(iM5) ? null : cVarJ0.S(iM5), cVarJ0.isNull(iM6) ? null : cVarJ0.S(iM6), cVarJ0.isNull(iM7) ? null : cVarJ0.S(iM7), cVarJ0.isNull(iM8) ? null : cVarJ0.S(iM8), cVarJ0.isNull(iM9) ? null : cVarJ0.S(iM9), (int) cVarJ0.getLong(iM10));
            }
            cVarJ0.close();
            return lVar;
        } catch (Throwable th2) {
            cVarJ0.close();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:210:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:219:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:223:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:501:0x03ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:519:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:520:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:521:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v35 java.lang.Object, still in use, count: 2, list:
          (r4v35 java.lang.Object) from 0x039e: PHI (r4 I:??) = (r4v32 java.lang.Object), (r4v35 java.lang.Object) binds: [B:206:0x039c, B:511:0x039e] A[DONT_GENERATE, DONT_INLINE]
          (r4v35 java.lang.Object) from 0x0393: CHECK_CAST (java.lang.String) (r4v35 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // kg.c
    public final java.lang.Object invoke(java.lang.Object r37) {
        /*
            Method dump skipped, instruction units count: 2120
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.p2.invoke(java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ p2(String str, int i4, Object obj) {
        this.f754a = i4;
        this.f755b = str;
    }
}
