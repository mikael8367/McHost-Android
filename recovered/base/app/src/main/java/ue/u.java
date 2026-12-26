package ue;

import android.content.Context;
import android.widget.FrameLayout;
import cf.pj;
import com.mcdroid.MainActivity;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import ze.l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33496a;

    public /* synthetic */ u(int i4) {
        this.f33496a = i4;
    }

    private final Object b(Object obj) throws Exception {
        g5.c cVarJ0 = ((g5.a) obj).j0("SELECT * FROM diagnostic_incidents WHERE category IN ('SERVER_START_ATTEMPT','SERVER_START_OBSERVED','SERVER_RUNNING_60S','PLUGIN_ENABLE_OBSERVED','START_CANCELLED') ORDER BY created DESC LIMIT 8");
        try {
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
            ArrayList arrayList = new ArrayList();
            while (cVarJ0.c0()) {
                arrayList.add(new ze.l(cVarJ0.isNull(iM) ? null : cVarJ0.S(iM), cVarJ0.isNull(iM2) ? null : cVarJ0.S(iM2), cVarJ0.isNull(iM3) ? null : cVarJ0.S(iM3), cVarJ0.getLong(iM4), cVarJ0.isNull(iM5) ? null : cVarJ0.S(iM5), cVarJ0.isNull(iM6) ? null : cVarJ0.S(iM6), cVarJ0.isNull(iM7) ? null : cVarJ0.S(iM7), cVarJ0.isNull(iM8) ? null : cVarJ0.S(iM8), cVarJ0.isNull(iM9) ? null : cVarJ0.S(iM9), (int) cVarJ0.getLong(iM10)));
            }
            return arrayList;
        } finally {
            cVarJ0.close();
        }
    }

    private final Object c(Object obj) throws Exception {
        g5.c cVarJ0 = ((g5.a) obj).j0("SELECT * FROM diagnostic_incidents WHERE category NOT IN ('SERVER_START_ATTEMPT','SERVER_START_OBSERVED','SERVER_RUNNING_60S','PLUGIN_ENABLE_OBSERVED','START_CANCELLED') ORDER BY created DESC LIMIT 20");
        try {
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
            ArrayList arrayList = new ArrayList();
            while (cVarJ0.c0()) {
                arrayList.add(new ze.l(cVarJ0.isNull(iM) ? null : cVarJ0.S(iM), cVarJ0.isNull(iM2) ? null : cVarJ0.S(iM2), cVarJ0.isNull(iM3) ? null : cVarJ0.S(iM3), cVarJ0.getLong(iM4), cVarJ0.isNull(iM5) ? null : cVarJ0.S(iM5), cVarJ0.isNull(iM6) ? null : cVarJ0.S(iM6), cVarJ0.isNull(iM7) ? null : cVarJ0.S(iM7), cVarJ0.isNull(iM8) ? null : cVarJ0.S(iM8), cVarJ0.isNull(iM9) ? null : cVarJ0.S(iM9), (int) cVarJ0.getLong(iM10)));
            }
            return arrayList;
        } finally {
            cVarJ0.close();
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) throws Exception {
        Long lValueOf = null;
        switch (this.f33496a) {
            case 0:
                Context it = (Context) obj;
                int i4 = MainActivity.F;
                kotlin.jvm.internal.m.f(it, "it");
                return new FrameLayout(it);
            case 1:
                ag.f fVar = (ag.f) obj;
                if (fVar instanceof ug.y) {
                    return (ug.y) fVar;
                }
                return null;
            case 2:
                g5.c cVarJ0 = ((g5.a) obj).j0("SELECT * FROM servers");
                try {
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
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ0.c0()) {
                        String strS = cVarJ0.isNull(iM) ? null : cVarJ0.S(iM);
                        String strS2 = cVarJ0.isNull(iM2) ? null : cVarJ0.S(iM2);
                        long j = cVarJ0.getLong(iM3);
                        long j10 = cVarJ0.getLong(iM4);
                        xe.k kVarO = kj.e.o(cVarJ0.isNull(iM5) ? null : cVarJ0.S(iM5));
                        int i10 = iM4;
                        int i11 = iM3;
                        int i12 = (int) cVarJ0.getLong(iM6);
                        int i13 = (int) cVarJ0.getLong(iM7);
                        int i14 = (int) cVarJ0.getLong(iM8);
                        int i15 = (int) cVarJ0.getLong(iM9);
                        int i16 = (int) cVarJ0.getLong(iM10);
                        String strS3 = cVarJ0.isNull(iM11) ? null : cVarJ0.S(iM11);
                        String strS4 = cVarJ0.isNull(iM12) ? null : cVarJ0.S(iM12);
                        String strS5 = cVarJ0.isNull(iM13) ? null : cVarJ0.S(iM13);
                        boolean z2 = ((int) cVarJ0.getLong(iM14)) != 0;
                        int i17 = iM15;
                        int i18 = iM2;
                        boolean z8 = ((int) cVarJ0.getLong(i17)) != 0;
                        int i19 = iM16;
                        String strS6 = cVarJ0.isNull(i19) ? null : cVarJ0.S(i19);
                        int i20 = iM17;
                        boolean z10 = ((int) cVarJ0.getLong(i20)) != 0;
                        int i21 = iM18;
                        int i22 = (int) cVarJ0.getLong(i21);
                        int i23 = iM19;
                        long j11 = cVarJ0.getLong(i23);
                        int i24 = iM20;
                        String strS7 = cVarJ0.isNull(i24) ? null : cVarJ0.S(i24);
                        iM20 = i24;
                        iM21 = iM21;
                        String strS8 = cVarJ0.isNull(iM21) ? null : cVarJ0.S(iM21);
                        int i25 = iM22;
                        boolean z11 = ((int) cVarJ0.getLong(i25)) != 0;
                        int i26 = iM23;
                        String strS9 = cVarJ0.isNull(i26) ? null : cVarJ0.S(i26);
                        int i27 = iM24;
                        String strS10 = cVarJ0.isNull(i27) ? null : cVarJ0.S(i27);
                        int i28 = iM25;
                        boolean z12 = ((int) cVarJ0.getLong(i28)) != 0;
                        int i29 = iM26;
                        String strS11 = cVarJ0.isNull(i29) ? null : cVarJ0.S(i29);
                        int i30 = iM27;
                        Integer numValueOf = cVarJ0.isNull(i30) ? null : Integer.valueOf((int) cVarJ0.getLong(i30));
                        int i31 = iM28;
                        String strS12 = cVarJ0.isNull(i31) ? null : cVarJ0.S(i31);
                        int i32 = iM29;
                        Integer numValueOf2 = cVarJ0.isNull(i32) ? null : Integer.valueOf((int) cVarJ0.getLong(i32));
                        int i33 = iM30;
                        String strS13 = cVarJ0.isNull(i33) ? null : cVarJ0.S(i33);
                        int i34 = iM31;
                        String strS14 = cVarJ0.isNull(i34) ? null : cVarJ0.S(i34);
                        int i35 = iM32;
                        String strS15 = cVarJ0.isNull(i35) ? null : cVarJ0.S(i35);
                        iM32 = i35;
                        int i36 = iM33;
                        String strS16 = cVarJ0.isNull(i36) ? null : cVarJ0.S(i36);
                        iM33 = i36;
                        int i37 = iM34;
                        String strS17 = cVarJ0.isNull(i37) ? null : cVarJ0.S(i37);
                        iM34 = i37;
                        int i38 = iM35;
                        String strS18 = cVarJ0.isNull(i38) ? null : cVarJ0.S(i38);
                        iM35 = i38;
                        int i39 = iM36;
                        String strS19 = cVarJ0.isNull(i39) ? null : cVarJ0.S(i39);
                        iM36 = i39;
                        int i40 = iM37;
                        String strS20 = cVarJ0.isNull(i40) ? null : cVarJ0.S(i40);
                        iM37 = i40;
                        int i41 = iM38;
                        iM38 = i41;
                        arrayList.add(new xe.g(strS, strS2, j, j10, kVarO, i12, i13, i14, i15, i16, strS3, strS4, strS5, z2, z8, strS6, z10, i22, j11, strS7, strS8, z11, strS9, strS10, z12, strS11, numValueOf, strS12, numValueOf2, strS13, strS14, strS15, strS16, strS17, strS18, strS19, strS20, cVarJ0.isNull(i41) ? null : cVarJ0.S(i41)));
                        iM31 = i34;
                        iM = iM;
                        iM28 = i31;
                        iM4 = i10;
                        iM30 = i33;
                        iM2 = i18;
                        iM15 = i17;
                        iM16 = i19;
                        iM17 = i20;
                        iM18 = i21;
                        iM19 = i23;
                        iM22 = i25;
                        iM23 = i26;
                        iM24 = i27;
                        iM25 = i28;
                        iM26 = i29;
                        iM27 = i30;
                        iM29 = i32;
                        iM3 = i11;
                        break;
                    }
                    return arrayList;
                } finally {
                    cVarJ0.close();
                }
            case 3:
                g5.c cVarJ1 = ((g5.a) obj).j0("SELECT * FROM servers ORDER BY displayOrder ASC, slotOrder ASC, id ASC");
                try {
                    int iM39 = pj.m(cVarJ1, "id");
                    int iM40 = pj.m(cVarJ1, MediationMetaData.KEY_NAME);
                    int iM41 = pj.m(cVarJ1, "slotOrder");
                    int iM42 = pj.m(cVarJ1, "displayOrder");
                    int iM43 = pj.m(cVarJ1, HandleInvocationsFromAdViewer.KEY_AD_TYPE);
                    int iM44 = pj.m(cVarJ1, "port");
                    int iM45 = pj.m(cVarJ1, "memoryMb");
                    int iM46 = pj.m(cVarJ1, "viewDistance");
                    int iM47 = pj.m(cVarJ1, "simulationDistance");
                    int iM48 = pj.m(cVarJ1, "maxPlayers");
                    int iM49 = pj.m(cVarJ1, "gamemode");
                    int iM50 = pj.m(cVarJ1, "difficulty");
                    int iM51 = pj.m(cVarJ1, "motd");
                    int iM52 = pj.m(cVarJ1, "onlineMode");
                    int iM53 = pj.m(cVarJ1, "whitelistEnabled");
                    int iM54 = pj.m(cVarJ1, "whitelistJson");
                    int iM55 = pj.m(cVarJ1, "hardcore");
                    int iM56 = pj.m(cVarJ1, "autoBackupIntervalHours");
                    int iM57 = pj.m(cVarJ1, "lastBackupTime");
                    int iM58 = pj.m(cVarJ1, "jarFileName");
                    int iM59 = pj.m(cVarJ1, "mcVersion");
                    int iM60 = pj.m(cVarJ1, "useTunnel");
                    int iM61 = pj.m(cVarJ1, "tunnelSubdomain");
                    int iM62 = pj.m(cVarJ1, "tunnelPublicAddress");
                    int iM63 = pj.m(cVarJ1, "allowExternalServerDownloadOnLaunch");
                    int iM64 = pj.m(cVarJ1, "paperInstallState");
                    int iM65 = pj.m(cVarJ1, "paperBuild");
                    int iM66 = pj.m(cVarJ1, "paperSha256");
                    int iM67 = pj.m(cVarJ1, "paperJavaVersion");
                    int iM68 = pj.m(cVarJ1, "paperInstallError");
                    int iM69 = pj.m(cVarJ1, "packSource");
                    int iM70 = pj.m(cVarJ1, "packInstallPhase");
                    int iM71 = pj.m(cVarJ1, "packInstallError");
                    int iM72 = pj.m(cVarJ1, "packProvenance");
                    int iM73 = pj.m(cVarJ1, "packLaunchProfile");
                    int iM74 = pj.m(cVarJ1, "worldPreset");
                    int iM75 = pj.m(cVarJ1, "worldPresetManifest");
                    int iM76 = pj.m(cVarJ1, "paperFork");
                    ArrayList arrayList2 = new ArrayList();
                    while (cVarJ1.c0()) {
                        String strS21 = cVarJ1.isNull(iM39) ? null : cVarJ1.S(iM39);
                        String strS22 = cVarJ1.isNull(iM40) ? null : cVarJ1.S(iM40);
                        long j12 = cVarJ1.getLong(iM41);
                        long j13 = cVarJ1.getLong(iM42);
                        xe.k kVarO2 = kj.e.o(cVarJ1.isNull(iM43) ? null : cVarJ1.S(iM43));
                        int i42 = iM42;
                        int i43 = iM41;
                        int i44 = (int) cVarJ1.getLong(iM44);
                        int i45 = (int) cVarJ1.getLong(iM45);
                        int i46 = (int) cVarJ1.getLong(iM46);
                        int i47 = (int) cVarJ1.getLong(iM47);
                        int i48 = (int) cVarJ1.getLong(iM48);
                        String strS23 = cVarJ1.isNull(iM49) ? null : cVarJ1.S(iM49);
                        String strS24 = cVarJ1.isNull(iM50) ? null : cVarJ1.S(iM50);
                        String strS25 = cVarJ1.isNull(iM51) ? null : cVarJ1.S(iM51);
                        boolean z13 = ((int) cVarJ1.getLong(iM52)) != 0;
                        int i49 = iM53;
                        int i50 = iM40;
                        boolean z14 = ((int) cVarJ1.getLong(i49)) != 0;
                        int i51 = iM54;
                        String strS26 = cVarJ1.isNull(i51) ? null : cVarJ1.S(i51);
                        int i52 = iM55;
                        boolean z15 = ((int) cVarJ1.getLong(i52)) != 0;
                        int i53 = iM56;
                        int i54 = (int) cVarJ1.getLong(i53);
                        int i55 = iM57;
                        long j14 = cVarJ1.getLong(i55);
                        int i56 = iM58;
                        String strS27 = cVarJ1.isNull(i56) ? null : cVarJ1.S(i56);
                        iM58 = i56;
                        iM59 = iM59;
                        String strS28 = cVarJ1.isNull(iM59) ? null : cVarJ1.S(iM59);
                        int i57 = iM60;
                        boolean z16 = ((int) cVarJ1.getLong(i57)) != 0;
                        int i58 = iM61;
                        String strS29 = cVarJ1.isNull(i58) ? null : cVarJ1.S(i58);
                        int i59 = iM62;
                        String strS30 = cVarJ1.isNull(i59) ? null : cVarJ1.S(i59);
                        int i60 = iM63;
                        boolean z17 = ((int) cVarJ1.getLong(i60)) != 0;
                        int i61 = iM64;
                        String strS31 = cVarJ1.isNull(i61) ? null : cVarJ1.S(i61);
                        int i62 = iM65;
                        Integer numValueOf3 = cVarJ1.isNull(i62) ? null : Integer.valueOf((int) cVarJ1.getLong(i62));
                        int i63 = iM66;
                        String strS32 = cVarJ1.isNull(i63) ? null : cVarJ1.S(i63);
                        int i64 = iM67;
                        Integer numValueOf4 = cVarJ1.isNull(i64) ? null : Integer.valueOf((int) cVarJ1.getLong(i64));
                        int i65 = iM68;
                        String strS33 = cVarJ1.isNull(i65) ? null : cVarJ1.S(i65);
                        int i66 = iM69;
                        String strS34 = cVarJ1.isNull(i66) ? null : cVarJ1.S(i66);
                        int i67 = iM70;
                        String strS35 = cVarJ1.isNull(i67) ? null : cVarJ1.S(i67);
                        iM70 = i67;
                        int i68 = iM71;
                        String strS36 = cVarJ1.isNull(i68) ? null : cVarJ1.S(i68);
                        iM71 = i68;
                        int i69 = iM72;
                        String strS37 = cVarJ1.isNull(i69) ? null : cVarJ1.S(i69);
                        iM72 = i69;
                        int i70 = iM73;
                        String strS38 = cVarJ1.isNull(i70) ? null : cVarJ1.S(i70);
                        iM73 = i70;
                        int i71 = iM74;
                        String strS39 = cVarJ1.isNull(i71) ? null : cVarJ1.S(i71);
                        iM74 = i71;
                        int i72 = iM75;
                        String strS40 = cVarJ1.isNull(i72) ? null : cVarJ1.S(i72);
                        iM75 = i72;
                        int i73 = iM76;
                        iM76 = i73;
                        arrayList2.add(new xe.g(strS21, strS22, j12, j13, kVarO2, i44, i45, i46, i47, i48, strS23, strS24, strS25, z13, z14, strS26, z15, i54, j14, strS27, strS28, z16, strS29, strS30, z17, strS31, numValueOf3, strS32, numValueOf4, strS33, strS34, strS35, strS36, strS37, strS38, strS39, strS40, cVarJ1.isNull(i73) ? null : cVarJ1.S(i73)));
                        iM69 = i66;
                        iM39 = iM39;
                        iM66 = i63;
                        iM42 = i42;
                        iM68 = i65;
                        iM40 = i50;
                        iM53 = i49;
                        iM54 = i51;
                        iM55 = i52;
                        iM56 = i53;
                        iM57 = i55;
                        iM60 = i57;
                        iM61 = i58;
                        iM62 = i59;
                        iM63 = i60;
                        iM64 = i61;
                        iM65 = i62;
                        iM67 = i64;
                        iM41 = i43;
                        break;
                    }
                    return arrayList2;
                } finally {
                    cVarJ1.close();
                }
            case 4:
                g5.c cVarJ2 = ((g5.a) obj).j0("SELECT COALESCE(MAX(displayOrder), 0) + 1 FROM servers");
                try {
                    if (cVarJ2.c0() && !cVarJ2.isNull(0)) {
                        lValueOf = Long.valueOf(cVarJ2.getLong(0));
                        break;
                    }
                    return lValueOf;
                } finally {
                    cVarJ2.close();
                }
            case 5:
                g5.c cVarJ3 = ((g5.a) obj).j0("SELECT COALESCE(MAX(slotOrder), 0) + 1 FROM servers");
                try {
                    if (cVarJ3.c0() && !cVarJ3.isNull(0)) {
                        lValueOf = Long.valueOf(cVarJ3.getLong(0));
                        break;
                    }
                    return lValueOf;
                } finally {
                    cVarJ3.close();
                }
            case 6:
                sg.g it2 = (sg.g) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                String lowerCase = ((String) ((sg.f) it2.a()).get(1)).toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                return "§".concat(lowerCase);
            case 7:
                a4.c cVar = (a4.c) obj;
                a4.f fVar2 = zb.h.f37148c;
                long j15 = 0;
                for (Map.Entry entry : cVar.a().entrySet()) {
                    if (entry.getValue() instanceof Set) {
                        a4.f fVar3 = (a4.f) entry.getKey();
                        Set set = (Set) entry.getValue();
                        String strB = zb.h.b(System.currentTimeMillis());
                        if (set.contains(strB)) {
                            Object[] objArr = {strB};
                            HashSet hashSet = new HashSet(1);
                            Object obj2 = objArr[0];
                            Objects.requireNonNull(obj2);
                            if (!hashSet.add(obj2)) {
                                throw new IllegalArgumentException("duplicate element: " + obj2);
                            }
                            cVar.e(fVar3, Collections.unmodifiableSet(hashSet));
                            j15++;
                        } else {
                            cVar.d(fVar3);
                        }
                    }
                }
                if (j15 == 0) {
                    cVar.d(fVar2);
                } else {
                    cVar.e(fVar2, Long.valueOf(j15));
                }
                return null;
            case 8:
                g5.c cVarJ4 = ((g5.a) obj).j0("DELETE FROM diagnostic_incidents");
                try {
                    cVarJ4.c0();
                    return vf.r.f34459a;
                } finally {
                    cVarJ4.close();
                }
            case 9:
                g5.c cVarJ5 = ((g5.a) obj).j0("SELECT * FROM diagnostic_incidents WHERE state IN ('QUEUED','DELETE_PENDING') ORDER BY created LIMIT 20");
                try {
                    int iM77 = pj.m(cVarJ5, "id");
                    int iM78 = pj.m(cVarJ5, "owner");
                    int iM79 = pj.m(cVarJ5, "server");
                    int iM80 = pj.m(cVarJ5, "created");
                    int iM81 = pj.m(cVarJ5, "fingerprint");
                    int iM82 = pj.m(cVarJ5, "category");
                    int iM83 = pj.m(cVarJ5, HandleInvocationsFromAdViewer.KEY_PAYLOAD);
                    int iM84 = pj.m(cVarJ5, "excerpt");
                    int iM85 = pj.m(cVarJ5, "state");
                    int iM86 = pj.m(cVarJ5, "attempts");
                    ArrayList arrayList3 = new ArrayList();
                    while (cVarJ5.c0()) {
                        arrayList3.add(new ze.l(cVarJ5.isNull(iM77) ? null : cVarJ5.S(iM77), cVarJ5.isNull(iM78) ? null : cVarJ5.S(iM78), cVarJ5.isNull(iM79) ? null : cVarJ5.S(iM79), cVarJ5.getLong(iM80), cVarJ5.isNull(iM81) ? null : cVarJ5.S(iM81), cVarJ5.isNull(iM82) ? null : cVarJ5.S(iM82), cVarJ5.isNull(iM83) ? null : cVarJ5.S(iM83), cVarJ5.isNull(iM84) ? null : cVarJ5.S(iM84), cVarJ5.isNull(iM85) ? null : cVarJ5.S(iM85), (int) cVarJ5.getLong(iM86)));
                        break;
                    }
                    return arrayList3;
                } finally {
                    cVarJ5.close();
                }
            case 10:
                return b(obj);
            case 11:
                return c(obj);
            case 12:
                Throwable it3 = (Throwable) obj;
                kotlin.jvm.internal.m.f(it3, "it");
                Throwable cause = it3.getCause();
                if (cause == null || cause == it3) {
                    return null;
                }
                return cause;
            case 13:
                Class it4 = (Class) obj;
                kotlin.jvm.internal.m.f(it4, "it");
                return it4.getSuperclass();
            case 14:
                Class it5 = (Class) obj;
                kotlin.jvm.internal.m.f(it5, "it");
                return it5.getName();
            case 15:
                Byte b10 = (Byte) obj;
                b10.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b10}, 1));
            case 16:
                ze.l it6 = (ze.l) obj;
                kotlin.jvm.internal.m.f(it6, "it");
                return it6.f37347a;
            case 17:
                l0 it7 = (l0) obj;
                kotlin.jvm.internal.m.f(it7, "it");
                return it7.c(System.currentTimeMillis());
            default:
                l0 it8 = (l0) obj;
                kotlin.jvm.internal.m.f(it8, "it");
                return it8.c(System.currentTimeMillis());
        }
    }

    public /* synthetic */ u(Object obj, int i4) {
        this.f33496a = i4;
    }
}
