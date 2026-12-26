package com.google.android.gms.internal.ads;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.protobuf.CodedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.StringReader;
import java.math.RoundingMode;
import java.net.UnknownHostException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class yv0 implements s2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f15394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile int f15396c;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final hi f15401e0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final ap0 f15407l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ int f15408m0 = 0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ int f15409n0 = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15410a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f15398d = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f15400e = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f15402f = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, CodedOutputStream.DEFAULT_BUFFER_SIZE, 6144, 7680};
    public static final int[] C = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
    public static final int[] D = {5, 8, 10, 12};
    public static final int[] E = {6, 9, 12, 15};
    public static final int[] F = {2, 4, 6, 8};
    public static final int[] G = {9, 11, 13, 16};
    public static final int[] H = {5, 8, 10, 12};
    public static final ob I = new ob("gads:afs:csa:experiment_id", 4, "");
    public static final ob J = new ob("gads:app_index:experiment_id", 4, "");
    public static final ob K = new ob("gads:block_autoclicks_experiment_id", 4, "");
    public static final ob L = new ob("gads:sdk_core_experiment_id", 4, "");
    public static final ob M = new ob("gads:spam_app_context:experiment_id", 4, "");
    public static final ob N = new ob("gads:temporary_experiment_id:1", 4, "");
    public static final ob O = new ob("gads:temporary_experiment_id:10", 4, "");
    public static final ob P = new ob("gads:temporary_experiment_id:11", 4, "");
    public static final ob Q = new ob("gads:temporary_experiment_id:12", 4, "");
    public static final ob R = new ob("gads:temporary_experiment_id:13", 4, "");
    public static final ob S = new ob("gads:temporary_experiment_id:14", 4, "");
    public static final ob T = new ob("gads:temporary_experiment_id:15", 4, "");
    public static final ob U = new ob("gads:temporary_experiment_id:2", 4, "");
    public static final ob V = new ob("gads:temporary_experiment_id:3", 4, "");
    public static final ob W = new ob("gads:temporary_experiment_id:4", 4, "");
    public static final ob X = new ob("gads:temporary_experiment_id:5", 4, "");
    public static final ob Y = new ob("gads:temporary_experiment_id:6", 4, "");
    public static final ob Z = new ob("gads:temporary_experiment_id:7", 4, "");

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final ob f15393a0 = new ob("gads:temporary_experiment_id:8", 4, "");

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final ob f15395b0 = new ob("gads:temporary_experiment_id:9", 4, "");

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final ob f15397c0 = new ob("gads:corewebview:experiment_id", 4, "");

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final hi f15399d0 = new hi(12);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final ha0 f15403f0 = new ha0(8);
    public static final ha0 g0 = new ha0(16);
    public static final Object h0 = new Object();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final sn0 f15404i0 = new sn0(4);

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final sn0 f15405j0 = new sn0(11);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final sn0 f15406k0 = new sn0(17);

    static {
        int i4 = 19;
        f15401e0 = new hi(i4);
        f15407l0 = new ap0(i4, (byte) 0);
    }

    public /* synthetic */ yv0(int i4) {
        this.f15410a = i4;
    }

    public static void A(String str, String str2) {
        synchronized (h0) {
            Log.w(str, L(str2, null));
        }
    }

    public static void B(ByteBuffer byteBuffer, boolean z2) {
        ArrayList arrayListE = hf1.e(byteBuffer.asReadOnlyBuffer());
        int size = arrayListE.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListE.get(i4);
            i4++;
            t61 t61Var = (t61) obj;
            int i10 = t61Var.f13144a;
            ByteBuffer byteBuffer2 = t61Var.f13145b;
            if (i10 == 5) {
                try {
                    iz.l(i10 == 5);
                    ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer2.asReadOnlyBuffer();
                    if (hf1.w(byteBufferAsReadOnlyBuffer) == 4) {
                        if (z2) {
                            byte[] bArr = eb0.f7605a;
                            if (!eb0.f(byteBufferAsReadOnlyBuffer, byteBufferAsReadOnlyBuffer.position(), byteBufferAsReadOnlyBuffer.limit())) {
                            }
                        }
                        byteBuffer.put(byteBuffer2.position(), (byte) 31);
                    }
                } catch (BufferUnderflowException unused) {
                }
            }
        }
    }

    public static boolean C(int i4, bn0 bn0Var, boolean z2) throws ra {
        if (bn0Var.B() < 7) {
            if (z2) {
                return false;
            }
            int iB = bn0Var.B();
            StringBuilder sb2 = new StringBuilder(String.valueOf(iB).length() + 18);
            sb2.append("too short header: ");
            sb2.append(iB);
            throw ra.a(null, sb2.toString());
        }
        if (bn0Var.K() != i4) {
            if (z2) {
                return false;
            }
            throw ra.a(null, "expected header type ".concat(String.valueOf(Integer.toHexString(i4))));
        }
        if (bn0Var.K() == 118 && bn0Var.K() == 111 && bn0Var.K() == 114 && bn0Var.K() == 98 && bn0Var.K() == 105 && bn0Var.K() == 115) {
            return true;
        }
        if (z2) {
            return false;
        }
        throw ra.a(null, "expected characters 'vorbis'");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005e  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public static int D(byte[] bArr) {
        int i4;
        int i10;
        byte b10;
        int i11;
        int i12;
        int i13;
        byte b11;
        boolean z2 = false;
        byte b12 = bArr[0];
        if (b12 != -2) {
            if (b12 == -1) {
                i12 = (bArr[7] & 3) << 12;
                i13 = (bArr[6] & 255) << 4;
                b11 = bArr[9];
            } else if (b12 != 31) {
                i4 = (bArr[5] & 3) << 12;
                i10 = (bArr[6] & 255) << 4;
                b10 = bArr[7];
            } else {
                i12 = (bArr[6] & 3) << 12;
                i13 = (bArr[7] & 255) << 4;
                b11 = bArr[8];
            }
            i11 = (((b11 & 60) >> 2) | i12 | i13) + 1;
            z2 = true;
            if (z2) {
                return (i11 * 16) / 14;
            }
            return i11;
        }
        i4 = (bArr[4] & 3) << 12;
        i10 = (bArr[7] & 255) << 4;
        b10 = bArr[6];
        i11 = (((b10 & 240) >> 4) | i4 | i10) + 1;
        if (z2) {
            return (i11 * 16) / 14;
        }
        return i11;
    }

    public static void E(String str, String str2, Throwable th2) {
        synchronized (h0) {
            Log.w(str, L(str2, th2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    public static o2 F(byte[] bArr) throws ra {
        int i4;
        boolean zG;
        int i10;
        int iH;
        int[] iArr;
        int i11;
        String str;
        int i12;
        long jW;
        int i13;
        int i14;
        ?? r19;
        ?? r11;
        int i15;
        int i16;
        int iH2;
        gl0 gl0VarS = S(bArr);
        gl0VarS.f(40);
        int iH3 = gl0VarS.h(2);
        boolean zG2 = gl0VarS.g();
        int i17 = 1;
        int i18 = true != zG2 ? 16 : 20;
        gl0VarS.f(true != zG2 ? 8 : 12);
        int iH4 = gl0VarS.h(i18) + 1;
        boolean zG3 = gl0VarS.g();
        if (zG3) {
            iH = gl0VarS.h(2);
            int iH5 = gl0VarS.h(3) + 1;
            if (gl0VarS.g()) {
                gl0VarS.f(36);
            }
            int iH6 = gl0VarS.h(3) + 1;
            int iH7 = gl0VarS.h(3) + 1;
            if (iH6 != 1 || iH7 != 1) {
                throw ra.b("Multiple audio presentations or assets not supported");
            }
            int i19 = iH3 + 1;
            int iH8 = gl0VarS.h(i19);
            for (int i20 = 0; i20 < i19; i20++) {
                if (((iH8 >> i20) & 1) == 1) {
                    gl0VarS.f(8);
                }
            }
            i4 = 0;
            zG = gl0VarS.g();
            if (zG) {
                gl0VarS.f(2);
                int iH9 = (gl0VarS.h(2) + 1) << 2;
                int iH10 = gl0VarS.h(2) + 1;
                iArr = new int[iH10];
                for (int i21 = 0; i21 < iH10; i21++) {
                    iArr[i21] = Q(gl0VarS.h(iH9));
                }
            } else {
                iArr = null;
            }
            i10 = iH5 * 512;
        } else {
            i4 = 0;
            zG = false;
            i10 = 0;
            iH = -1;
            iArr = null;
        }
        gl0VarS.f(i18);
        gl0VarS.f(12);
        if (zG3) {
            if (gl0VarS.g()) {
                gl0VarS.f(4);
            }
            if (gl0VarS.g()) {
                gl0VarS.f(24);
            }
            if (gl0VarS.g()) {
                gl0VarS.l(gl0VarS.h(10) + 1);
            }
            int i22 = 5;
            gl0VarS.f(5);
            i11 = C[gl0VarS.h(4)];
            int iH11 = gl0VarS.h(8) + 1;
            int i23 = 6;
            if (gl0VarS.g()) {
                ?? G2 = iH11 > 2 ? gl0VarS.g() : i4;
                ?? G3 = iH11 > 6 ? gl0VarS.g() : i4;
                if (gl0VarS.g()) {
                    iH2 = (gl0VarS.h(2) + 1) << 2;
                    gl0VarS.f(iH2);
                } else {
                    iH2 = i4;
                }
                int iH12 = gl0VarS.h(3);
                int[] iArr2 = new int[iH12];
                for (int i24 = i4; i24 < iH12; i24++) {
                    iArr2[i24] = gl0VarS.h(iH2);
                }
                int i25 = i4;
                while (i25 < iH12) {
                    int iQ = Q(iArr2[i25]);
                    int i26 = i22;
                    int iH13 = gl0VarS.h(i22) + 1;
                    int i27 = i4;
                    while (i27 < iQ) {
                        gl0VarS.f(Integer.bitCount(gl0VarS.h(iH13)) * 5);
                        i27++;
                        iArr2 = iArr2;
                    }
                    i25++;
                    i22 = i26;
                }
                i14 = i22;
                r11 = G2;
                r19 = G3;
            } else {
                i17 = 1;
                i14 = 5;
                gl0VarS.f(3);
                int i28 = i4;
                r19 = i28 == true ? 1 : 0;
                r11 = i28;
            }
            boolean zG4 = gl0VarS.g();
            if (zG4) {
                gl0VarS.f(8);
            }
            if (gl0VarS.g()) {
                gl0VarS.f(i14);
            }
            if (zG4 && r11 != 0) {
                gl0VarS.f(8);
            }
            if (zG && gl0VarS.g()) {
                iArr.getClass();
                gl0VarS.f(7);
                if (gl0VarS.h(2) < 3) {
                    gl0VarS.f(3);
                } else {
                    gl0VarS.f(8);
                }
                boolean zG5 = gl0VarS.g();
                int length = iArr.length;
                int i29 = i4;
                while (i29 < length) {
                    int i30 = iArr[i29];
                    if (zG5) {
                        gl0VarS.f(i30 * 6);
                        i16 = i23;
                    } else {
                        i16 = i23;
                        gl0VarS.f(i16);
                    }
                    i29++;
                    i23 = i16;
                }
                int i31 = i23;
                int[] iArr3 = new int[3];
                iArr3[i4] = iH11;
                if (r19 != 0) {
                    iArr3[i17] = i31;
                    i15 = 2;
                } else {
                    i15 = i17;
                }
                if (r11 != 0) {
                    iArr3[i15] = 2;
                    i15++;
                }
                int length2 = iArr.length;
                for (int i32 = i4; i32 < length2; i32++) {
                    int i33 = iArr[i32];
                    for (int i34 = i4; i34 < i15; i34++) {
                        int i35 = iArr3[i34];
                        int i36 = i4;
                        while (i36 < i35) {
                            gl0VarS.f(Integer.bitCount(gl0VarS.h(i33)) * 6);
                            i36++;
                            iArr3 = iArr3;
                        }
                    }
                }
            }
            int iH14 = gl0VarS.h(2);
            String str2 = "audio/vnd.dts.hd";
            if (iH14 != 0) {
                if (iH14 != i17) {
                    if (iH14 != 2) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iH14).length() + 42);
                        sb2.append("Unsupported coding mode in DTS HD header: ");
                        sb2.append(iH14);
                        throw ra.a(null, sb2.toString());
                    }
                    str2 = "audio/vnd.dts.hd;profile=lbr";
                }
            } else if ((gl0VarS.h(12) & 256) != 0) {
                str2 = "audio/vnd.dts.hd;profile=lbr";
            }
            i12 = iH11;
            str = str2;
        } else {
            i11 = -2147483647;
            str = null;
            i12 = -1;
        }
        int i37 = i11;
        if (zG3) {
            if (iH == 0) {
                i13 = 32000;
            } else if (iH == 1) {
                i13 = 44100;
            } else {
                if (iH != 2) {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(iH).length() + 51);
                    sb3.append("Unsupported reference clock code in DTS HD header: ");
                    sb3.append(iH);
                    throw ra.a(null, sb3.toString());
                }
                i13 = 48000;
            }
            jW = zr0.w(i10, 1000000L, i13, RoundingMode.DOWN);
        } else {
            jW = -9223372036854775807L;
        }
        return new o2(str, i12, i37, iH4, jW);
    }

    public static void G(SQLiteDatabase sQLiteDatabase, long j, byte[] bArr) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("timestamp", Long.valueOf(j));
        contentValues.put("serialized_proto_data", bArr);
        if (sQLiteDatabase.update("offline_signal_contents", contentValues, "timestamp = ?", new String[]{String.valueOf(j)}) == 0) {
            sQLiteDatabase.insert("offline_signal_contents", null, contentValues);
        }
    }

    public static void H(String str, String str2) {
        synchronized (h0) {
            Log.e(str, L(str2, null));
        }
    }

    public static void I(String str, String str2, Throwable th2) {
        synchronized (h0) {
            Log.e(str, L(str2, th2));
        }
    }

    public static int J(rq0 rq0Var) {
        int iV = z7.e0.v(rq0Var) - 1;
        return (iV == 0 || iV == 1) ? 7 : 23;
    }

    public static Cursor K(SQLiteDatabase sQLiteDatabase, int i4) {
        String[] strArr = {"value"};
        String[] strArr2 = new String[1];
        if (i4 == 0) {
            strArr2[0] = "failed_requests";
        } else if (i4 == 1) {
            strArr2[0] = "total_requests";
        } else if (i4 != 2) {
            strArr2[0] = "completed_requests";
        } else {
            strArr2[0] = "last_successful_request_time";
        }
        return sQLiteDatabase.query("offline_signal_statistics", strArr, "statistic_name = ?", strArr2, null, null, null);
    }

    public static String L(String str, Throwable th2) {
        String strReplace;
        if (th2 != null) {
            synchronized (h0) {
                Throwable cause = th2;
                while (true) {
                    if (cause == null) {
                        strReplace = Log.getStackTraceString(th2).trim().replace("\t", "    ");
                        break;
                    }
                    try {
                        if (cause instanceof UnknownHostException) {
                            strReplace = "UnknownHostException (no network)";
                            break;
                        }
                        cause = cause.getCause();
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        } else {
            strReplace = null;
        }
        if (TextUtils.isEmpty(strReplace)) {
            return str;
        }
        String strReplace2 = strReplace.replace("\n", "\n  ");
        int length = String.valueOf(str).length();
        return s.f0.q(new StringBuilder(String.valueOf(strReplace2).length() + length + 3 + 1), str, "\n  ", strReplace2, "\n");
    }

    public static void M(SQLiteDatabase sQLiteDatabase, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("value", (Integer) 0);
        sQLiteDatabase.update("offline_signal_statistics", contentValues, "statistic_name = ?", new String[]{str});
    }

    public static void N(ListenableFuture listenableFuture, qs0 qs0Var, ms0 ms0Var, boolean z2) {
        if (((Boolean) xm.f14593c.o()).booleanValue()) {
            ga1 ga1VarS = ga1.s(listenableFuture);
            b1.p pVar = new b1.p();
            pVar.f1847b = qs0Var;
            pVar.f1848c = ms0Var;
            pVar.f1846a = z2;
            ga1VarS.a(new ka1(0, ga1VarS, pVar), ky.f9970h);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0063  */
    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    public static jy1 O(q2 q2Var, int i4, jy1 jy1Var) {
        gl0 gl0VarS;
        int i10;
        int iH;
        String str;
        String str2;
        bn0 bn0Var = new bn0(i4);
        if (q2Var.l(bn0Var.f6617a, 0, i4, true)) {
            q2Var.zzl();
            int iJ = bn0Var.J();
            if (p(iJ) != 1) {
                if (p(iJ) == 2 && bn0Var.B() >= 7) {
                    int i11 = bn0Var.f6618b;
                    byte[] bArr = new byte[7];
                    bn0Var.H(bArr, 0, 7);
                    bn0Var.E(i11);
                    gl0VarS = S(bArr);
                    gl0VarS.f(42);
                    if (true != gl0VarS.g()) {
                        i10 = 8;
                    } else {
                        i10 = 12;
                    }
                    iH = gl0VarS.h(i10) + 1;
                    if (iH > 0 && bn0Var.B() >= iH) {
                        byte[] bArr2 = new byte[iH];
                        bn0Var.H(bArr2, 0, iH);
                        str = F(bArr2).f11107a;
                        str2 = jy1Var.f9560o;
                        if (str == null) {
                            str = "audio/vnd.dts.hd";
                        }
                        if (!Objects.equals(str2, str)) {
                            nx1 nx1Var = new nx1(jy1Var);
                            nx1Var.e(str);
                            return new jy1(nx1Var);
                        }
                    }
                }
            } else if (bn0Var.B() >= 10) {
                byte[] bArr3 = new byte[10];
                bn0Var.H(bArr3, 0, 10);
                int iD = D(bArr3);
                if (bn0Var.f6619c >= iD + 4) {
                    bn0Var.E(iD);
                    iJ = bn0Var.J();
                    if (p(iJ) == 2) {
                        int i12 = bn0Var.f6618b;
                        byte[] bArr4 = new byte[7];
                        bn0Var.H(bArr4, 0, 7);
                        bn0Var.E(i12);
                        gl0VarS = S(bArr4);
                        gl0VarS.f(42);
                        if (true != gl0VarS.g()) {
                            i10 = 8;
                        } else {
                            i10 = 12;
                        }
                        iH = gl0VarS.h(i10) + 1;
                        if (iH > 0) {
                            byte[] bArr5 = new byte[iH];
                            bn0Var.H(bArr5, 0, iH);
                            str = F(bArr5).f11107a;
                            str2 = jy1Var.f9560o;
                            if (str == null) {
                                str = "audio/vnd.dts.hd";
                            }
                            if (!Objects.equals(str2, str)) {
                                nx1 nx1Var2 = new nx1(jy1Var);
                                nx1Var2.e(str);
                                return new jy1(nx1Var2);
                            }
                        }
                    }
                }
            }
        }
        return jy1Var;
    }

    public static void P(SQLiteDatabase sQLiteDatabase, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("statistic_name", str);
        contentValues.put("value", (Integer) 0);
        sQLiteDatabase.insert("offline_signal_statistics", null, contentValues);
    }

    public static int Q(int i4) {
        int i10 = i4 & 1;
        if ((i4 & 2) != 0) {
            i10 += 2;
        }
        if ((i4 & 4) != 0) {
            i10 += 2;
        }
        if ((i4 & 8) != 0) {
            i10++;
        }
        if ((i4 & 16) != 0) {
            i10++;
        }
        if ((i4 & 32) != 0) {
            i10 += 2;
        }
        if ((i4 & 64) != 0) {
            i10 += 2;
        }
        if ((i4 & 128) != 0) {
            i10++;
        }
        if ((i4 & 256) != 0) {
            i10++;
        }
        if ((i4 & 512) != 0) {
            i10 += 2;
        }
        if ((i4 & 1024) != 0) {
            i10 += 2;
        }
        if ((i4 & 2048) != 0) {
            i10 += 2;
        }
        if ((i4 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
            i10++;
        }
        if ((i4 & 8192) != 0) {
            i10 += 2;
        }
        if ((i4 & 16384) != 0) {
            i10++;
        }
        return (i4 & 32768) != 0 ? i10 + 2 : i10;
    }

    public static int R(gl0 gl0Var, int[] iArr) {
        int i4 = 0;
        for (int i10 = 0; i10 < 3 && gl0Var.g(); i10++) {
            i4++;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < i4; i12++) {
            i11 += 1 << iArr[i12];
        }
        return gl0Var.h(iArr[i4]) + i11;
    }

    public static gl0 S(byte[] bArr) {
        byte b10 = bArr[0];
        if (b10 == 127 || b10 == 100 || b10 == 64 || b10 == 113) {
            return new gl0(bArr, bArr.length);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b11 = bArrCopyOf[0];
        if (b11 == -2 || b11 == -1 || b11 == 37 || b11 == -14 || b11 == -24) {
            for (int i4 = 0; i4 < bArrCopyOf.length - 1; i4 += 2) {
                byte b12 = bArrCopyOf[i4];
                int i10 = i4 + 1;
                bArrCopyOf[i4] = bArrCopyOf[i10];
                bArrCopyOf[i10] = b12;
            }
        }
        int length = bArrCopyOf.length;
        gl0 gl0Var = new gl0(bArrCopyOf, length);
        if (bArrCopyOf[0] == 31) {
            gl0 gl0Var2 = new gl0(bArrCopyOf, length);
            while (gl0Var2.b() >= 16) {
                gl0Var2.f(2);
                int iH = gl0Var2.h(14);
                int iMin = Math.min(8 - gl0Var.f8316c, 14);
                int i11 = gl0Var.f8316c;
                int i12 = (8 - i11) - iMin;
                byte[] bArr2 = gl0Var.f8314a;
                int i13 = gl0Var.f8315b;
                byte b13 = (byte) (((65280 >> i11) | ((1 << i12) - 1)) & bArr2[i13]);
                bArr2[i13] = b13;
                int i14 = 14 - iMin;
                int i15 = iH & 16383;
                bArr2[i13] = (byte) (b13 | ((i15 >>> i14) << i12));
                int i16 = i13 + 1;
                while (i14 > 8) {
                    i14 -= 8;
                    gl0Var.f8314a[i16] = (byte) (i15 >>> i14);
                    i16++;
                }
                int i17 = 8 - i14;
                byte[] bArr3 = gl0Var.f8314a;
                byte b14 = (byte) (bArr3[i16] & ((1 << i17) - 1));
                bArr3[i16] = b14;
                bArr3[i16] = (byte) (((i15 & ((1 << i14) - 1)) << i17) | b14);
                gl0Var.f(14);
                gl0Var.m();
            }
        }
        int length2 = bArrCopyOf.length;
        gl0Var.f8314a = bArrCopyOf;
        gl0Var.f8315b = 0;
        gl0Var.f8316c = 0;
        gl0Var.f8317d = length2;
        return gl0Var;
    }

    public static int a(int i4) {
        switch (i4) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            default:
                return 0;
        }
    }

    public static j51 b(j51 j51Var) {
        if ((j51Var instanceof l51) || (j51Var instanceof k51)) {
            return j51Var;
        }
        return j51Var instanceof Serializable ? new k51(j51Var) : new l51(j51Var);
    }

    public static Object c(j51 j51Var) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        try {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
            return j51Var.mo48zza();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static String e(ArrayList arrayList) {
        int size = arrayList.size();
        boolean z2 = false;
        String str = null;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            String str2 = ((a7) obj).f6151a.f14454g.f9560o;
            if (ea.b(str2)) {
                return "video/mp4";
            }
            if (ea.a(str2)) {
                z2 = true;
            } else if (ea.c(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        if (z2) {
            return "audio/mp4";
        }
        return str != null ? str : "application/mp4";
    }

    public static void h(String str) {
        if (Log.isLoggable("InstallReferrerClient", 2)) {
            Log.v("InstallReferrerClient", str);
        }
    }

    public static void i(String str, String str2) {
        synchronized (h0) {
            Log.d(str, L(str2, null));
        }
    }

    public static boolean j(Object obj, Map map) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public static boolean k(String str) {
        return Objects.equals(str, "audio/vnd.dts") || Objects.equals(str, "audio/vnd.dts.hd");
    }

    public static int l(int i4) {
        int i10 = 0;
        while (i4 > 0) {
            i4 >>>= 1;
            i10++;
        }
        return i10;
    }

    public static boolean m(String str) {
        if (str == null || !str.startsWith("omid-native")) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (!"omid-native".equals(uri.getScheme())) {
                return false;
            }
            try {
                String queryParameter = uri.getQueryParameter("method");
                if (TextUtils.isEmpty(queryParameter)) {
                    uri.toString();
                    return true;
                }
                if (queryParameter.hashCode() != -1407254715 || !queryParameter.equals("attest")) {
                    return true;
                }
                HashMap map = new HashMap();
                for (String str2 : uri.getQueryParameterNames()) {
                    map.put(str2, uri.getQueryParameter(str2));
                }
                try {
                    hf1.g(pv0.f11752b.f11753a.getApplicationContext(), (String) map.get("mechanism"), new tk0(map));
                    return true;
                } catch (Exception e10) {
                    bp1.r("Error processing attestation request in OmidNativeUrlHandler", e10);
                    return true;
                }
            } catch (Exception e11) {
                String string = uri.toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 44);
                sb2.append("OmidNativeUrlHandler failed to handle url [");
                sb2.append(string);
                sb2.append("]");
                bp1.r(sb2.toString(), e11);
                return true;
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean n(String str) {
        int length = str.length();
        int i4 = 0;
        while (i4 != length) {
            char cCharAt = str.charAt(i4);
            int i10 = i4 + 1;
            if (!Character.isSurrogate(cCharAt)) {
                i4 = i10;
            } else {
                if (Character.isLowSurrogate(cCharAt) || i10 == length || !Character.isLowSurrogate(str.charAt(i10))) {
                    return false;
                }
                i4 += 2;
            }
        }
        return true;
    }

    public static int o() {
        if (f15396c == 0 && f15394b != null) {
            synchronized (yv0.class) {
                if (f15394b != null && f15396c == 0) {
                    try {
                        int i4 = f15394b.getResources().getConfiguration().uiMode & 15;
                        int i10 = 1;
                        if (i4 == 1) {
                            i10 = 2;
                        } else if (i4 != 4) {
                            i10 = 3;
                        }
                        f15396c = i10;
                    } catch (RuntimeException unused) {
                    }
                }
            }
        }
        if (f15396c == 0) {
            return 3;
        }
        return f15396c;
    }

    public static int p(int i4) {
        if (i4 == 2147385345 || i4 == -25230976 || i4 == 536864768 || i4 == -14745368) {
            return 1;
        }
        if (i4 == 1683496997 || i4 == 622876772) {
            return 2;
        }
        if (i4 == 1078008818 || i4 == -233094848) {
            return 3;
        }
        return (i4 == 1908687592 || i4 == -398277519) ? 4 : 0;
    }

    public static int q(int i4, int i10) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i10 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i11 = i4 / i10;
        int i12 = i4 - (i10 * i11);
        if (i12 == 0) {
            return i11;
        }
        int i13 = ((i4 ^ i10) >> 31) | 1;
        switch (q81.f11953a[roundingMode.ordinal()]) {
            case 1:
                hf1.p(false);
                return i11;
            case 2:
                return i11;
            case 3:
                if (i13 >= 0) {
                    return i11;
                }
                break;
            case 4:
                break;
            case 5:
                if (i13 <= 0) {
                    return i11;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i12);
                int iAbs2 = iAbs - (Math.abs(i10) - iAbs);
                if (iAbs2 == 0) {
                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                    RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    return i11;
                }
                if (iAbs2 <= 0) {
                    return i11;
                }
                break;
            default:
                throw new AssertionError();
        }
        return i11 + i13;
    }

    public static fl0 s(bn0 bn0Var, boolean z2, boolean z8) throws ra {
        if (z2) {
            C(3, bn0Var, false);
        }
        bn0Var.k((int) bn0Var.a(), StandardCharsets.UTF_8);
        long jA = bn0Var.a();
        String[] strArr = new String[(int) jA];
        for (int i4 = 0; i4 < jA; i4++) {
            strArr[i4] = bn0Var.k((int) bn0Var.a(), StandardCharsets.UTF_8);
        }
        if (z8 && (bn0Var.K() & 1) == 0) {
            throw ra.a(null, "framing bit expected to be set");
        }
        return new fl0(strArr, 13);
    }

    public static tn1 t(String str) throws IOException {
        try {
            return ue1.b(new fo1(new StringReader(str)));
        } catch (NumberFormatException e10) {
            throw new IOException(e10);
        }
    }

    public static String u(Map map) {
        int size = map.size();
        r41.w(size, "size");
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb2.append('{');
        boolean z2 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z2) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z2 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    public static HashMap v(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return (HashMap) new ObjectInputStream(new ByteArrayInputStream(Base64.decode(str.getBytes(), 0))).readObject();
        } catch (IOException | ClassNotFoundException unused) {
            Log.d("yv0", "decode object failure");
            return null;
        }
    }

    public static void w(ListenableFuture listenableFuture, ms0 ms0Var) {
        if (((Boolean) xm.f14593c.o()).booleanValue()) {
            ga1 ga1VarS = ga1.s(listenableFuture);
            tk0 tk0Var = new tk0(ms0Var, 6);
            ga1VarS.a(new ka1(0, ga1VarS, tk0Var), ky.f9970h);
        }
    }

    public static void x(String str) {
        if (Log.isLoggable("InstallReferrerClient", 5)) {
            Log.w("InstallReferrerClient", str);
        }
    }

    public static void y(String str, String str2) {
        synchronized (h0) {
            Log.i(str, L(str2, null));
        }
    }

    public static int z(SQLiteDatabase sQLiteDatabase, int i4) {
        int i10 = 0;
        if (i4 == 2) {
            return 0;
        }
        Cursor cursorK = K(sQLiteDatabase, i4);
        if (cursorK.getCount() > 0) {
            cursorK.moveToNext();
            i10 = cursorK.getInt(cursorK.getColumnIndexOrThrow("value"));
        }
        cursorK.close();
        return i10;
    }

    public abstract HashMap f();

    public abstract void g(t91 t91Var, Set set);

    public abstract int r(t91 t91Var);

    public String toString() {
        switch (this.f15410a) {
            case 17:
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    objectOutputStream.writeObject(f());
                    objectOutputStream.close();
                    return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                } catch (IOException unused) {
                    return null;
                }
            default:
                return super.toString();
        }
    }
}
