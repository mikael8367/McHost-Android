package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f14769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j3 f14771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f14773e;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public y6(boolean z2, String str, int i4, byte[] bArr, int i10, int i11, byte[] bArr2) {
        int i12 = 1;
        iz.l((bArr2 == null) ^ (i4 == 0));
        this.f14769a = z2;
        this.f14770b = str;
        this.f14772d = i4;
        this.f14773e = bArr2;
        if (str != null) {
            switch (str.hashCode()) {
                case 3046605:
                    if (!str.equals("cbc1")) {
                        StringBuilder sb2 = new StringBuilder(str.length() + 68);
                        sb2.append("Unsupported protection scheme type '");
                        sb2.append(str);
                        sb2.append("'. Assuming AES-CTR crypto mode.");
                        yv0.A("TrackEncryptionBox", sb2.toString());
                    } else {
                        i12 = 2;
                    }
                    break;
                case 3046671:
                    if (!str.equals("cbcs")) {
                        StringBuilder sb3 = new StringBuilder(str.length() + 68);
                        sb3.append("Unsupported protection scheme type '");
                        sb3.append(str);
                        sb3.append("'. Assuming AES-CTR crypto mode.");
                        yv0.A("TrackEncryptionBox", sb3.toString());
                    } else {
                        i12 = 2;
                    }
                    break;
                case 3049879:
                    if (!str.equals("cenc")) {
                        StringBuilder sb4 = new StringBuilder(str.length() + 68);
                        sb4.append("Unsupported protection scheme type '");
                        sb4.append(str);
                        sb4.append("'. Assuming AES-CTR crypto mode.");
                        yv0.A("TrackEncryptionBox", sb4.toString());
                    }
                    break;
                case 3049895:
                    if (!str.equals("cens")) {
                        StringBuilder sb5 = new StringBuilder(str.length() + 68);
                        sb5.append("Unsupported protection scheme type '");
                        sb5.append(str);
                        sb5.append("'. Assuming AES-CTR crypto mode.");
                        yv0.A("TrackEncryptionBox", sb5.toString());
                    }
                    break;
                default:
                    StringBuilder sb6 = new StringBuilder(str.length() + 68);
                    sb6.append("Unsupported protection scheme type '");
                    sb6.append(str);
                    sb6.append("'. Assuming AES-CTR crypto mode.");
                    yv0.A("TrackEncryptionBox", sb6.toString());
                    break;
            }
        }
        this.f14771c = new j3(i12, bArr, i10, i11);
    }
}
