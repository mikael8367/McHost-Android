package com.google.android.gms.internal.ads;

import android.media.AudioFormat;
import android.media.Spatializer;
import android.os.Build;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements b51 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f7815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f7816b;

    public /* synthetic */ f(q qVar, k kVar) {
        this.f7815a = qVar;
        this.f7816b = kVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:87:0x010a  */
    /* JADX WARN: Code duplicated, block: B:96:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.b51
    public final boolean zza(Object obj) {
        com.google.android.gms.common.api.internal.z zVar;
        Spatializer spatializer;
        Spatializer spatializer2;
        boolean zCanBeSpatialized;
        Spatializer spatializer3;
        int i4;
        com.google.android.gms.common.api.internal.z zVar2;
        jy1 jy1Var = (jy1) obj;
        if (!this.f7816b.A) {
            return true;
        }
        q qVar = this.f7815a;
        Boolean bool = qVar.f11813i;
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        int i10 = jy1Var.H;
        String str = jy1Var.f9560o;
        if (i10 == -1 || i10 <= 2) {
            return true;
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -2123537834:
                    if (str.equals("audio/eac3-joc")) {
                        if (Build.VERSION.SDK_INT >= 32 || (zVar2 = qVar.f11811g) == null || !zVar2.f6056a) {
                            return true;
                        }
                    }
                    break;
                case 187078296:
                    if (str.equals("audio/ac3")) {
                        if (Build.VERSION.SDK_INT >= 32) {
                            return true;
                        }
                        return true;
                    }
                    break;
                case 187078297:
                    if (str.equals("audio/ac4")) {
                        if (Build.VERSION.SDK_INT >= 32) {
                            return true;
                        }
                        return true;
                    }
                    break;
                case 1504578661:
                    if (str.equals("audio/eac3")) {
                        if (Build.VERSION.SDK_INT >= 32) {
                            return true;
                        }
                        return true;
                    }
                    break;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (zVar = qVar.f11811g) != null && zVar.f6056a && (spatializer = (Spatializer) zVar.f6057b) != null && spatializer.isAvailable() && (spatializer2 = (Spatializer) qVar.f11811g.f6057b) != null && spatializer2.isEnabled()) {
            com.google.android.gms.common.api.internal.z zVar3 = qVar.f11811g;
            a60 a60Var = qVar.f11812h;
            Spatializer spatializer4 = (Spatializer) zVar3.f6057b;
            if (spatializer4 != null && zVar3.f6056a && spatializer4.isAvailable() && (spatializer3 = (Spatializer) zVar3.f6057b) != null && spatializer3.isEnabled()) {
                int i11 = jy1Var.H;
                if (Objects.equals(str, "audio/eac3-joc")) {
                    if (i11 == 16) {
                        i4 = 12;
                    } else {
                        i4 = i11;
                    }
                } else if (Objects.equals(str, "audio/iamf")) {
                    if (i11 == -1) {
                        i4 = 6;
                    } else {
                        i4 = i11;
                    }
                } else if (Objects.equals(str, "audio/ac4") && (i11 == 18 || i11 == 21)) {
                    i4 = 24;
                } else {
                    i4 = i11;
                }
                int iE = jy1Var.I;
                if (iE == -1 || i11 != i4) {
                    iE = zr0.e(i4);
                }
                if (iE != 0) {
                    AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iE);
                    int i12 = jy1Var.J;
                    if (i12 != -1) {
                        channelMask.setSampleRate(i12);
                    }
                    Spatializer spatializer5 = (Spatializer) zVar3.f6057b;
                    spatializer5.getClass();
                    zCanBeSpatialized = m0.c(spatializer5).canBeSpatialized(a60Var.a(), channelMask.build());
                } else {
                    zCanBeSpatialized = false;
                }
            } else {
                zCanBeSpatialized = false;
            }
            if (zCanBeSpatialized) {
                return true;
            }
        }
        return false;
    }
}
