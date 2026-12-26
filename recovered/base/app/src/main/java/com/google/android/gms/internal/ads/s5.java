package com.google.android.gms.internal.ads;

import android.util.LongSparseArray;
import android.util.SparseArray;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.MimeTypes;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s5 implements p2 {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final byte[] f12616r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final byte[] f12617s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final byte[] f12618t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final byte[] f12619u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final UUID f12620v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final Map f12621w0;
    public q5 A;
    public boolean B;
    public int C;
    public long D;
    public final SparseArray E;
    public boolean F;
    public long G;
    public int H;
    public long I;
    public long J;
    public int K;
    public boolean L;
    public long M;
    public long N;
    public long O;
    public boolean P;
    public long Q;
    public boolean R;
    public long S;
    public boolean T;
    public int U;
    public long V;
    public long W;
    public int X;
    public int Y;
    public int[] Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t5 f12622a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f12623a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray f12624b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f12625b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LongSparseArray f12626c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f12627c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12628d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f12629d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12630e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f12631e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f12632f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f12633f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p7 f12634g;
    public int g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final bn0 f12635h;
    public int h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final bn0 f12636i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f12637i0;
    public final bn0 j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f12638j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final bn0 f12639k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f12640k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final bn0 f12641l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f12642l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final bn0 f12643m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f12644m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final bn0 f12645n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public byte f12646n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final bn0 f12647o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f12648o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final bn0 f12649p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public r2 f12650p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final bn0 f12651q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final m5 f12652q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ByteBuffer f12653r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f12654s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f12655t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f12656u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f12657v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f12658w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f12659x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f12660y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public n5 f12661z;

    static {
        String str = zr0.f15760a;
        f12617s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        f12618t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        f12619u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        f12620v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        a4.a.o(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        a4.a.o(180, map, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        f12621w0 = Collections.unmodifiableMap(map);
    }

    public s5() {
        this(new m5(), 2, p7.f11546n);
    }

    public static byte[] q(String str, long j, long j10) {
        iz.l(j != -9223372036854775807L);
        Locale locale = Locale.US;
        int i4 = (int) (j / 3600000000L);
        Integer numValueOf = Integer.valueOf(i4);
        long j11 = j - (((long) i4) * 3600000000L);
        int i10 = (int) (j11 / 60000000);
        Integer numValueOf2 = Integer.valueOf(i10);
        long j12 = j11 - (((long) i10) * 60000000);
        int i11 = (int) (j12 / 1000000);
        String str2 = String.format(locale, str, numValueOf, numValueOf2, Integer.valueOf(i11), Integer.valueOf((int) ((j12 - (((long) i11) * 1000000)) / j10)));
        String str3 = zr0.f15760a;
        return str2.getBytes(StandardCharsets.UTF_8);
    }

    public final long a(long j) throws ra {
        long j10 = this.f12656u;
        if (j10 != -9223372036854775807L) {
            return zr0.w(j, j10, 1000L, RoundingMode.DOWN);
        }
        throw ra.a(null, "Can't scale timecode prior to timecodeScale being set.");
    }

    public final void b() {
        if (!this.f12660y) {
            return;
        }
        if (this.O != -1 && !this.R) {
            return;
        }
        int i4 = 0;
        while (true) {
            SparseArray sparseArray = this.f12624b;
            if (i4 >= sparseArray.size()) {
                r2 r2Var = this.f12650p0;
                r2Var.getClass();
                r2Var.z();
                this.f12660y = false;
                return;
            }
            if (((q5) sparseArray.valueAt(i4)).X) {
                return;
            } else {
                i4++;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) throws EOFException, InterruptedIOException {
        a8.g gVar = new a8.g(3, (byte) 0);
        k2 k2Var = (k2) q2Var;
        long j = k2Var.f9647c;
        long j10 = 1024;
        if (j != -1 && j <= 1024) {
            j10 = j;
        }
        bn0 bn0Var = (bn0) gVar.f296c;
        k2Var.l(bn0Var.f6617a, 0, 4, false);
        gVar.f295b = 4;
        for (long jP = bn0Var.P(); jP != 440786851; jP = ((jP << 8) & (-256)) | ((long) (bn0Var.f6617a[0] & 255))) {
            int i4 = (int) j10;
            int i10 = gVar.f295b + 1;
            gVar.f295b = i10;
            if (i10 == i4) {
                return false;
            }
            k2Var.l(bn0Var.f6617a, 0, 1, false);
        }
        long jM = gVar.m(k2Var);
        long j11 = gVar.f295b;
        if (jM != Long.MIN_VALUE) {
            long j12 = j11 + jM;
            if (j == -1 || j12 < j) {
                while (true) {
                    long j13 = gVar.f295b;
                    if (j13 < j12) {
                        if (gVar.m(k2Var) == Long.MIN_VALUE) {
                            break;
                        }
                        long jM2 = gVar.m(k2Var);
                        if (jM2 < 0) {
                            break;
                        }
                        if (jM2 != 0) {
                            int i11 = (int) jM2;
                            k2Var.b(i11, false);
                            gVar.f295b += i11;
                        }
                    } else if (j13 == j12) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        if (this.f12632f) {
            r2Var = new com.google.android.gms.common.api.internal.z(r2Var, this.f12634g);
        }
        this.f12650p0 = r2Var;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        this.S = -9223372036854775807L;
        this.U = 0;
        m5 m5Var = this.f12652q0;
        m5Var.f10472e = 0;
        m5Var.f10469b.clear();
        t5 t5Var = m5Var.f10470c;
        t5Var.f13112a = 0;
        t5Var.f13113b = 0;
        t5 t5Var2 = this.f12622a;
        t5Var2.f13112a = 0;
        t5Var2.f13113b = 0;
        o();
        this.F = false;
        this.G = -9223372036854775807L;
        this.H = -1;
        this.I = -1L;
        this.J = -1L;
        if (!this.B) {
            this.E.clear();
        }
        int i4 = 0;
        while (true) {
            SparseArray sparseArray = this.f12624b;
            if (i4 >= sparseArray.size()) {
                return;
            }
            m3 m3Var = ((q5) sparseArray.valueAt(i4)).W;
            if (m3Var != null) {
                m3Var.f10448b = false;
                m3Var.f10449c = 0;
            }
            i4++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:270:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:350:0x056c A[LOOP:1: B:6:0x0016->B:350:0x056c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:360:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:361:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:364:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:366:0x05be  */
    /* JADX WARN: Code duplicated, block: B:367:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:368:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:370:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:371:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:372:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:373:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:374:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:375:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:376:0x0600  */
    /* JADX WARN: Code duplicated, block: B:377:0x0609  */
    /* JADX WARN: Code duplicated, block: B:378:0x0612  */
    /* JADX WARN: Code duplicated, block: B:379:0x061b  */
    /* JADX WARN: Code duplicated, block: B:380:0x0624  */
    /* JADX WARN: Code duplicated, block: B:381:0x062d  */
    /* JADX WARN: Code duplicated, block: B:382:0x0636  */
    /* JADX WARN: Code duplicated, block: B:383:0x063f  */
    /* JADX WARN: Code duplicated, block: B:384:0x0643  */
    /* JADX WARN: Code duplicated, block: B:439:0x076b  */
    /* JADX WARN: Code duplicated, block: B:441:0x076f  */
    /* JADX WARN: Code duplicated, block: B:442:0x078f  */
    /* JADX WARN: Code duplicated, block: B:445:0x079f  */
    /* JADX WARN: Code duplicated, block: B:447:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:449:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:451:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:453:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:454:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:457:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:459:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:461:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:462:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:465:0x0802  */
    /* JADX WARN: Code duplicated, block: B:468:0x080e  */
    /* JADX WARN: Code duplicated, block: B:469:0x081c  */
    /* JADX WARN: Code duplicated, block: B:471:0x0820  */
    /* JADX WARN: Code duplicated, block: B:474:0x082c  */
    /* JADX WARN: Code duplicated, block: B:478:0x084a A[LOOP:9: B:475:0x0830->B:478:0x084a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:480:0x0859 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:481:0x085b  */
    /* JADX WARN: Code duplicated, block: B:484:0x0867  */
    /* JADX WARN: Code duplicated, block: B:486:0x0878  */
    /* JADX WARN: Code duplicated, block: B:489:0x087d  */
    /* JADX WARN: Code duplicated, block: B:493:0x089b A[LOOP:12: B:492:0x0899->B:493:0x089b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:496:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:498:0x08cb  */
    /* JADX WARN: Code duplicated, block: B:499:0x08cd A[LOOP:11: B:487:0x0879->B:499:0x08cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:503:0x08ea  */
    /* JADX WARN: Code duplicated, block: B:516:0x0942  */
    /* JADX WARN: Code duplicated, block: B:518:0x0946  */
    /* JADX WARN: Code duplicated, block: B:520:0x0950  */
    /* JADX WARN: Code duplicated, block: B:522:0x0954  */
    /* JADX WARN: Code duplicated, block: B:523:0x0956  */
    /* JADX WARN: Code duplicated, block: B:524:0x0959  */
    /* JADX WARN: Code duplicated, block: B:528:0x096d  */
    /* JADX WARN: Code duplicated, block: B:530:0x0970 A[LOOP:6: B:530:0x0970->B:532:0x0976, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:532:0x0976 A[LOOP:6: B:530:0x0970->B:532:0x0976, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:534:0x09a7 A[LOOP:7: B:534:0x09a7->B:536:0x09ae, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:536:0x09ae A[LOOP:7: B:534:0x09a7->B:536:0x09ae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:541:0x09d0  */
    /* JADX WARN: Code duplicated, block: B:543:0x09d3  */
    /* JADX WARN: Code duplicated, block: B:544:0x09d6  */
    /* JADX WARN: Code duplicated, block: B:546:0x09dd  */
    /* JADX WARN: Code duplicated, block: B:548:0x09e3 A[LOOP:13: B:545:0x09db->B:548:0x09e3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:552:0x09f2  */
    /* JADX WARN: Code duplicated, block: B:554:0x09f6  */
    /* JADX WARN: Code duplicated, block: B:556:0x09fa  */
    /* JADX WARN: Code duplicated, block: B:558:0x09fe  */
    /* JADX WARN: Code duplicated, block: B:560:0x0a02  */
    /* JADX WARN: Code duplicated, block: B:563:0x0a09  */
    /* JADX WARN: Code duplicated, block: B:564:0x0a11  */
    /* JADX WARN: Code duplicated, block: B:565:0x0a19  */
    /* JADX WARN: Code duplicated, block: B:566:0x0a21  */
    /* JADX WARN: Code duplicated, block: B:574:0x0a5b  */
    /* JADX WARN: Code duplicated, block: B:575:0x0a63  */
    /* JADX WARN: Code duplicated, block: B:581:0x0a96  */
    /* JADX WARN: Code duplicated, block: B:586:0x0ae6  */
    /* JADX WARN: Code duplicated, block: B:588:0x0aea  */
    /* JADX WARN: Code duplicated, block: B:590:0x0aee  */
    /* JADX WARN: Code duplicated, block: B:592:0x0af2  */
    /* JADX WARN: Code duplicated, block: B:594:0x0af6  */
    /* JADX WARN: Code duplicated, block: B:596:0x0afa  */
    /* JADX WARN: Code duplicated, block: B:598:0x0aff  */
    /* JADX WARN: Code duplicated, block: B:600:0x0b04 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:601:0x0b06  */
    /* JADX WARN: Code duplicated, block: B:603:0x0b0a  */
    /* JADX WARN: Code duplicated, block: B:610:0x0b22  */
    /* JADX WARN: Code duplicated, block: B:611:0x0b35  */
    /* JADX WARN: Code duplicated, block: B:616:0x0b45  */
    /* JADX WARN: Code duplicated, block: B:619:0x0b4a  */
    /* JADX WARN: Code duplicated, block: B:624:0x0b59  */
    /* JADX WARN: Code duplicated, block: B:625:0x0b68  */
    /* JADX WARN: Code duplicated, block: B:627:0x0b6d  */
    /* JADX WARN: Code duplicated, block: B:628:0x0b70  */
    /* JADX WARN: Code duplicated, block: B:636:0x0b8a  */
    /* JADX WARN: Code duplicated, block: B:637:0x0b93  */
    /* JADX WARN: Code duplicated, block: B:638:0x0b9b  */
    /* JADX WARN: Code duplicated, block: B:640:0x0b9f  */
    /* JADX WARN: Code duplicated, block: B:641:0x0bab  */
    /* JADX WARN: Code duplicated, block: B:642:0x0c12  */
    /* JADX WARN: Code duplicated, block: B:643:0x0c1a  */
    /* JADX WARN: Code duplicated, block: B:646:0x0c30  */
    /* JADX WARN: Code duplicated, block: B:650:0x0c43  */
    /* JADX WARN: Code duplicated, block: B:652:0x0c49  */
    /* JADX WARN: Code duplicated, block: B:660:0x0c68  */
    /* JADX WARN: Code duplicated, block: B:662:0x0c6c  */
    /* JADX WARN: Code duplicated, block: B:670:0x0c84  */
    /* JADX WARN: Code duplicated, block: B:672:0x0c93  */
    /* JADX WARN: Code duplicated, block: B:676:0x0ca0 A[LOOP:0: B:3:0x0009->B:676:0x0ca0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:688:0x0965 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:689:0x090e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:690:0x0906 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:692:0x0a6f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:694:0x0aa3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:696:0x0c38 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:697:0x0c51 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:0x0c5e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:699:0x0c74 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:700:0x0c7b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:703:0x0577 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:704:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:705:0x09c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:706:0x0a90 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:707:0x0ac4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:715:0x0c9d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:717:0x0c9a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:720:0x09a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:721:0x09be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:722:0x084d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:724:0x0916 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:727:0x08db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:728:0x088a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:731:0x09e5 A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) throws ra {
        boolean z2;
        boolean z8;
        int i4;
        SparseArray sparseArray;
        q5 q5Var;
        m3 m3Var;
        long jZzn;
        long jZzn2;
        long j;
        long j10;
        String str;
        boolean z10;
        int i10;
        s5 s5Var;
        long jZzn3;
        int i11;
        long j11;
        s5 s5Var2;
        r2 r2Var;
        int i12;
        long j12;
        boolean z11;
        long j13;
        int i13;
        long j14;
        int i14;
        byte[] bArr;
        String str2;
        int i15;
        int i16;
        bn0 bn0Var;
        SparseArray sparseArray2;
        int i17;
        long j15;
        q5 q5Var2;
        int i18;
        int i19;
        int i20;
        int i21;
        byte b10;
        int i22;
        int[] iArr;
        int length;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        long j16;
        int i32;
        int i33;
        int i34;
        long j17;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int[] iArr2;
        int length2;
        int i44;
        long j18;
        int i45;
        long jA;
        double dLongBitsToDouble;
        long j19;
        int i46;
        char c10;
        int i47;
        String str3;
        int i48;
        int i49;
        int i50 = 0;
        this.T = false;
        while (!this.T) {
            m5 m5Var = this.f12652q0;
            t5 t5Var = m5Var.f10470c;
            m5Var.f10471d.getClass();
            while (true) {
                ArrayDeque arrayDeque = m5Var.f10469b;
                l5 l5Var = (l5) arrayDeque.peek();
                int i51 = 8;
                RuntimeException runtimeException = null;
                if (l5Var == null || q2Var.zzn() < l5Var.f10038b) {
                    String str4 = "V_VP9";
                    int i52 = m5Var.f10472e;
                    if (i52 != 0) {
                        str = str4;
                        z10 = true;
                        if (i52 == 1) {
                        }
                        vf vfVar = m5Var.f10471d;
                        i10 = m5Var.f10473f;
                        s5Var = (s5) vfVar.f13881b;
                        switch (i10) {
                            case 128:
                            case 143:
                            case 160:
                            case 166:
                            case 174:
                            case 182:
                            case 183:
                            case 187:
                            case 224:
                            case 225:
                            case 16868:
                            case 17849:
                            case 18407:
                            case 19899:
                            case 20532:
                            case 20533:
                            case 21936:
                            case 21968:
                            case 25152:
                            case 28032:
                            case 30113:
                            case 30320:
                            case 272869232:
                            case 290298740:
                            case 357149030:
                            case 374648427:
                            case 408125543:
                            case 440786851:
                            case 475249515:
                            case 524531317:
                                jZzn3 = q2Var.zzn();
                                arrayDeque.push(new l5(i10, m5Var.f10474g + jZzn3));
                                vf vfVar2 = m5Var.f10471d;
                                i11 = m5Var.f10473f;
                                j11 = m5Var.f10474g;
                                s5Var2 = (s5) vfVar2.f13881b;
                                r2Var = s5Var2.f12650p0;
                                r2Var.getClass();
                                if (i11 != 128) {
                                    i12 = 0;
                                    s5Var2.i(i11);
                                    s5Var2.f12661z.f10778h = null;
                                    s5Var2.i(i11);
                                    s5Var2.f12661z.f10779i = null;
                                } else if (i11 != 160) {
                                    i12 = 0;
                                    s5Var2.f12631e0 = false;
                                    s5Var2.f12633f0 = 0L;
                                } else if (i11 != 174) {
                                    if (i11 != 187) {
                                        if (i11 != 19899) {
                                            s5Var2.C = -1;
                                            s5Var2.D = -1L;
                                        } else if (i11 != 20533) {
                                            s5Var2.j(i11);
                                            s5Var2.A.j = true;
                                        } else if (i11 != 408125543) {
                                            j12 = s5Var2.f12655t;
                                            if (j12 == -1 && j12 != jZzn3) {
                                                throw ra.a(null, "Multiple Segment elements not supported");
                                            }
                                            s5Var2.f12655t = jZzn3;
                                            s5Var2.f12654s = j11;
                                        } else if (i11 != 475249515) {
                                            if (i11 != 524531317) {
                                                if (s5Var2.O != -1 || s5Var2.R) {
                                                    z11 = true;
                                                } else {
                                                    z11 = true;
                                                    s5Var2.P = true;
                                                }
                                                if (!s5Var2.B) {
                                                    if (s5Var2.f12628d || s5Var2.M == -1) {
                                                        r2Var.A(new t2(s5Var2.f12658w, 0L));
                                                        s5Var2.B = z11;
                                                    } else {
                                                        s5Var2.L = z11;
                                                    }
                                                }
                                            } else if (i11 != 182) {
                                                n5 n5Var = new n5();
                                                n5Var.f10772b = -9223372036854775807L;
                                                n5Var.f10773c = -9223372036854775807L;
                                                s5Var2.f12661z = n5Var;
                                            } else if (i11 == 183 && !s5Var2.B) {
                                                s5Var2.k(i11);
                                                s5Var2.H = -1;
                                                s5Var2.I = -1L;
                                                s5Var2.J = -1L;
                                            }
                                        } else if (!s5Var2.B) {
                                            s5Var2.F = true;
                                        }
                                    } else if (!s5Var2.B) {
                                        s5Var2.k(i11);
                                        s5Var2.G = -9223372036854775807L;
                                    }
                                    i12 = 0;
                                } else {
                                    q5 q5Var3 = new q5();
                                    q5Var3.f11914o = -1;
                                    q5Var3.f11915p = -1;
                                    q5Var3.f11916q = -1;
                                    q5Var3.f11917r = -1;
                                    q5Var3.f11918s = -1;
                                    q5Var3.f11919t = 0;
                                    q5Var3.f11920u = -1;
                                    q5Var3.f11921v = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                    q5Var3.f11922w = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                    q5Var3.f11923x = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                    q5Var3.f11924y = null;
                                    q5Var3.f11925z = -1;
                                    q5Var3.A = -1;
                                    q5Var3.B = -1;
                                    q5Var3.C = -1;
                                    q5Var3.D = 1000;
                                    q5Var3.E = 200;
                                    q5Var3.F = -1.0f;
                                    q5Var3.G = -1.0f;
                                    q5Var3.H = -1.0f;
                                    q5Var3.I = -1.0f;
                                    q5Var3.J = -1.0f;
                                    q5Var3.K = -1.0f;
                                    q5Var3.L = -1.0f;
                                    q5Var3.M = -1.0f;
                                    q5Var3.N = -1.0f;
                                    q5Var3.O = -1.0f;
                                    q5Var3.Q = 1;
                                    q5Var3.R = -1;
                                    q5Var3.S = -1;
                                    q5Var3.T = 8000;
                                    q5Var3.U = 0L;
                                    q5Var3.V = 0L;
                                    i12 = 0;
                                    q5Var3.X = false;
                                    q5Var3.f11898b0 = true;
                                    q5Var3.f11900c0 = "eng";
                                    s5Var2.A = q5Var3;
                                    q5Var3.f11895a = s5Var2.f12659x;
                                }
                                m5Var.f10472e = i12 == true ? 1 : 0;
                                i44 = i12;
                                z2 = true;
                                z8 = i44;
                                if (z2) {
                                    jZzn = q2Var.zzn();
                                    if (this.P) {
                                        this.Q = jZzn;
                                        e4Var.f3573a = this.O;
                                        this.P = z8;
                                        return 1;
                                    }
                                    if (this.R) {
                                        j10 = this.Q;
                                        if (j10 != -1) {
                                            e4Var.f3573a = j10;
                                            this.Q = -1L;
                                            return 1;
                                        }
                                    }
                                    jZzn2 = q2Var.zzn();
                                    if (this.L) {
                                        this.N = jZzn2;
                                        e4Var.f3573a = this.M;
                                        this.L = false;
                                        return 1;
                                    }
                                    if (this.B) {
                                        j = this.N;
                                        if (j != -1) {
                                            e4Var.f3573a = j;
                                            this.N = -1L;
                                            return 1;
                                        }
                                    }
                                }
                                if (!z2) {
                                    i50 = 0;
                                } else {
                                    i4 = 0;
                                    while (true) {
                                        sparseArray = this.f12624b;
                                        if (i4 >= sparseArray.size()) {
                                            return -1;
                                        }
                                        q5Var = (q5) sparseArray.valueAt(i4);
                                        q5Var.f11902d0.getClass();
                                        m3Var = q5Var.W;
                                        if (m3Var != null) {
                                            m3Var.c(q5Var.f11902d0, q5Var.f11911l);
                                        }
                                        i4++;
                                    }
                                }
                                break;
                            case 131:
                            case 136:
                            case 137:
                            case 145:
                            case 146:
                            case 152:
                            case 155:
                            case 159:
                            case 176:
                            case 179:
                            case 186:
                            case 215:
                            case 231:
                            case 238:
                            case 240:
                            case 241:
                            case 247:
                            case 251:
                            case 16871:
                            case 16980:
                            case 17029:
                            case 17143:
                            case 18401:
                            case 18408:
                            case 20529:
                            case 20530:
                            case 21420:
                            case 21432:
                            case 21680:
                            case 21682:
                            case 21690:
                            case 21930:
                            case 21938:
                            case 21945:
                            case 21946:
                            case 21947:
                            case 21948:
                            case 21949:
                            case 21998:
                            case 22186:
                            case 22203:
                            case 25188:
                            case 29636:
                            case 29637:
                            case 30114:
                            case 30321:
                            case 2352003:
                            case 2807729:
                                j13 = m5Var.f10474g;
                                if (j13 <= 8) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(j13).length() + 22);
                                    sb2.append("Invalid integer size: ");
                                    sb2.append(j13);
                                    throw ra.a(null, sb2.toString());
                                }
                                s5Var.h(i10, m5Var.a(q2Var, (int) j13));
                                i13 = 0;
                                m5Var.f10472e = 0;
                                i44 = i13;
                                z2 = true;
                                z8 = i44;
                                if (z2) {
                                    jZzn = q2Var.zzn();
                                    if (this.P) {
                                        this.Q = jZzn;
                                        e4Var.f3573a = this.O;
                                        this.P = z8;
                                        return 1;
                                    }
                                    if (this.R) {
                                        j10 = this.Q;
                                        if (j10 != -1) {
                                            e4Var.f3573a = j10;
                                            this.Q = -1L;
                                            return 1;
                                        }
                                    }
                                    jZzn2 = q2Var.zzn();
                                    if (this.L) {
                                        this.N = jZzn2;
                                        e4Var.f3573a = this.M;
                                        this.L = false;
                                        return 1;
                                    }
                                    if (this.B) {
                                        j = this.N;
                                        if (j != -1) {
                                            e4Var.f3573a = j;
                                            this.N = -1L;
                                            return 1;
                                        }
                                    }
                                }
                                if (!z2) {
                                    i50 = 0;
                                } else {
                                    i4 = 0;
                                    while (true) {
                                        sparseArray = this.f12624b;
                                        if (i4 >= sparseArray.size()) {
                                            return -1;
                                        }
                                        q5Var = (q5) sparseArray.valueAt(i4);
                                        q5Var.f11902d0.getClass();
                                        m3Var = q5Var.W;
                                        if (m3Var != null) {
                                            m3Var.c(q5Var.f11902d0, q5Var.f11911l);
                                        }
                                        i4++;
                                    }
                                }
                                break;
                                break;
                            case 133:
                            case 134:
                            case 17026:
                            case 17276:
                            case 21358:
                            case 2274716:
                                j14 = m5Var.f10474g;
                                if (j14 <= 2147483647L) {
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(j14).length() + 21);
                                    sb3.append("String element size: ");
                                    sb3.append(j14);
                                    throw ra.a(null, sb3.toString());
                                }
                                i14 = (int) j14;
                                if (i14 == 0) {
                                    str2 = "";
                                } else {
                                    bArr = new byte[i14];
                                    q2Var.d(bArr, 0, i14);
                                    while (i14 > 0) {
                                        i15 = i14 - 1;
                                        if (bArr[i15] == 0) {
                                            i14 = i15;
                                        } else {
                                            str2 = new String(bArr, 0, i14);
                                        }
                                    }
                                    str2 = new String(bArr, 0, i14);
                                }
                                s5Var.getClass();
                                if (i10 != 133) {
                                    s5Var.i(i10);
                                    s5Var.f12661z.f10778h = str2;
                                } else if (i10 != 134) {
                                    s5Var.j(i10);
                                    s5Var.A.f11899c = str2;
                                } else if (i10 != 17026) {
                                    if ("webm".equals(str2) && !"matroska".equals(str2)) {
                                        StringBuilder sb4 = new StringBuilder(str2.length() + 22);
                                        sb4.append("DocType ");
                                        sb4.append(str2);
                                        sb4.append(" not supported");
                                        throw ra.a(null, sb4.toString());
                                    }
                                    s5Var.f12659x = str2.equals("webm");
                                } else if (i10 != 17276) {
                                    s5Var.i(i10);
                                    s5Var.f12661z.f10779i = str2;
                                } else if (i10 != 21358) {
                                    s5Var.j(i10);
                                    s5Var.A.f11897b = str2;
                                } else if (i10 == 2274716) {
                                    s5Var.j(i10);
                                    s5Var.A.f11900c0 = str2;
                                }
                                i13 = 0;
                                m5Var.f10472e = 0;
                                i44 = i13;
                                z2 = true;
                                z8 = i44;
                                if (z2) {
                                    jZzn = q2Var.zzn();
                                    if (this.P) {
                                        this.Q = jZzn;
                                        e4Var.f3573a = this.O;
                                        this.P = z8;
                                        return 1;
                                    }
                                    if (this.R) {
                                        j10 = this.Q;
                                        if (j10 != -1) {
                                            e4Var.f3573a = j10;
                                            this.Q = -1L;
                                            return 1;
                                        }
                                    }
                                    jZzn2 = q2Var.zzn();
                                    if (this.L) {
                                        this.N = jZzn2;
                                        e4Var.f3573a = this.M;
                                        this.L = false;
                                        return 1;
                                    }
                                    if (this.B) {
                                        j = this.N;
                                        if (j != -1) {
                                            e4Var.f3573a = j;
                                            this.N = -1L;
                                            return 1;
                                        }
                                    }
                                }
                                if (!z2) {
                                    i50 = 0;
                                } else {
                                    i4 = 0;
                                    while (true) {
                                        sparseArray = this.f12624b;
                                        if (i4 >= sparseArray.size()) {
                                            return -1;
                                        }
                                        q5Var = (q5) sparseArray.valueAt(i4);
                                        q5Var.f11902d0.getClass();
                                        m3Var = q5Var.W;
                                        if (m3Var != null) {
                                            m3Var.c(q5Var.f11902d0, q5Var.f11911l);
                                        }
                                        i4++;
                                    }
                                }
                                break;
                                break;
                            case 161:
                            case 163:
                            case 165:
                            case 16877:
                            case 16981:
                            case 18402:
                            case 21419:
                            case 25506:
                            case 30322:
                                i16 = (int) m5Var.f10474g;
                                bn0Var = s5Var.j;
                                sparseArray2 = s5Var.f12624b;
                                if (i10 != 161 || i10 == 163) {
                                    if (s5Var.U == 0) {
                                        t5 t5Var2 = s5Var.f12622a;
                                        i17 = 0;
                                        j15 = 2147483647L;
                                        s5Var.f12623a0 = (int) t5Var2.c(q2Var, false, true, 8);
                                        s5Var.f12625b0 = t5Var2.f13113b;
                                        s5Var.W = -9223372036854775807L;
                                        s5Var.U = 1;
                                        bn0Var.y(0);
                                    } else {
                                        i17 = 0;
                                        j15 = 2147483647L;
                                    }
                                    q5Var2 = (q5) sparseArray2.get(s5Var.f12623a0);
                                    if (q5Var2 == null) {
                                        q2Var.e(i16 - s5Var.f12625b0);
                                        s5Var.U = i17;
                                        i13 = i17;
                                    } else {
                                        q5Var2.f11902d0.getClass();
                                        if (s5Var.U == 1) {
                                            s5Var.m(q2Var, 3);
                                            i21 = (bn0Var.f6617a[2] & 6) >> 1;
                                            b10 = 255;
                                            if (i21 == 0) {
                                                s5Var.Y = 1;
                                                iArr2 = s5Var.Z;
                                                if (iArr2 == null) {
                                                    iArr2 = new int[1];
                                                } else {
                                                    length2 = iArr2.length;
                                                    if (length2 < 1) {
                                                        iArr2 = new int[Math.max(length2 + length2, 1)];
                                                    }
                                                }
                                                s5Var.Z = iArr2;
                                                iArr2[0] = (i16 - s5Var.f12625b0) - 3;
                                            } else {
                                                s5Var.m(q2Var, 4);
                                                i22 = (bn0Var.f6617a[3] & 255) + 1;
                                                s5Var.Y = i22;
                                                iArr = s5Var.Z;
                                                if (iArr == null) {
                                                    iArr = new int[i22];
                                                } else {
                                                    length = iArr.length;
                                                    if (length < i22) {
                                                        iArr = new int[Math.max(length + length, i22)];
                                                    }
                                                }
                                                s5Var.Z = iArr;
                                                if (i21 == 2) {
                                                    int i53 = (i16 - s5Var.f12625b0) - 4;
                                                    int i54 = s5Var.Y;
                                                    Arrays.fill(iArr, 0, i54, i53 / i54);
                                                } else {
                                                    i23 = 0;
                                                    if (i21 == 1) {
                                                        i35 = 0;
                                                        i36 = 0;
                                                        i37 = 4;
                                                        while (true) {
                                                            i38 = s5Var.Y - 1;
                                                            if (i35 < i38) {
                                                                s5Var.Z[i35] = i23;
                                                                while (true) {
                                                                    i39 = i37 + 1;
                                                                    s5Var.m(q2Var, i39);
                                                                    i40 = bn0Var.f6617a[i37] & 255;
                                                                    int[] iArr3 = s5Var.Z;
                                                                    i41 = iArr3[i35] + i40;
                                                                    iArr3[i35] = i41;
                                                                    if (i40 != 255) {
                                                                    }
                                                                    i37 = i39;
                                                                    break;
                                                                }
                                                                i36 += i41;
                                                                i35++;
                                                                i37 = i39;
                                                                i23 = 0;
                                                            } else {
                                                                s5Var.Z[i38] = ((i16 - s5Var.f12625b0) - i37) - i36;
                                                            }
                                                        }
                                                    } else {
                                                        if (i21 != 3) {
                                                            throw ra.a(null, "Unexpected lacing value: 2");
                                                        }
                                                        i24 = 0;
                                                        i25 = 0;
                                                        i26 = 4;
                                                        while (true) {
                                                            i27 = s5Var.Y - 1;
                                                            if (i24 < i27) {
                                                                s5Var.Z[i24] = 0;
                                                                i28 = i26 + 1;
                                                                s5Var.m(q2Var, i28);
                                                                if (bn0Var.f6617a[i26] == 0) {
                                                                    throw ra.a(runtimeException, "No valid varint length mask found");
                                                                }
                                                                i29 = 0;
                                                                while (true) {
                                                                    if (i29 < 8) {
                                                                        i32 = 1 << (7 - i29);
                                                                        if ((bn0Var.f6617a[i26] & i32) != 0) {
                                                                            i33 = i28 + i29;
                                                                            s5Var.m(q2Var, i33);
                                                                            i34 = i29;
                                                                            j17 = bn0Var.f6617a[i26] & b10 & (~i32);
                                                                            while (i28 < i33) {
                                                                                j17 = (j17 << 8) | ((long) (bn0Var.f6617a[i28] & 255));
                                                                                i28++;
                                                                                i16 = i16;
                                                                                i24 = i24;
                                                                            }
                                                                            i30 = i24;
                                                                            i31 = i16;
                                                                            if (i30 > 0) {
                                                                                j16 = j17 - ((1 << ((i34 * 7) + 6)) - 1);
                                                                            } else {
                                                                                j16 = j17;
                                                                            }
                                                                            i26 = i33;
                                                                        } else {
                                                                            i29++;
                                                                            b10 = 255;
                                                                        }
                                                                    } else {
                                                                        i30 = i24;
                                                                        i31 = i16;
                                                                        i26 = i28;
                                                                        j16 = 0;
                                                                    }
                                                                }
                                                                if (j16 >= -2147483648L || j16 > j15) {
                                                                    throw ra.a(null, "EBML lacing sample size out of range.");
                                                                }
                                                                int[] iArr4 = s5Var.Z;
                                                                int i55 = (int) j16;
                                                                if (i30 != 0) {
                                                                    i55 += iArr4[i30 - 1];
                                                                }
                                                                iArr4[i30] = i55;
                                                                i25 += i55;
                                                                i24 = i30 + 1;
                                                                i16 = i31;
                                                                runtimeException = null;
                                                                b10 = 255;
                                                            } else {
                                                                s5Var.Z[i27] = ((i16 - s5Var.f12625b0) - i26) - i25;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            byte[] bArr2 = bn0Var.f6617a;
                                            s5Var.V = s5Var.a((bArr2[1] & 255) | (bArr2[0] << 8)) + s5Var.S;
                                            if (q5Var2.f11905f == 1) {
                                                i42 = 2;
                                                i43 = 1;
                                            } else if (i10 == 163) {
                                                i42 = 2;
                                                if ((bn0Var.f6617a[2] & 128) == 128) {
                                                    i43 = 1;
                                                } else {
                                                    i43 = 0;
                                                }
                                                i10 = 163;
                                            } else {
                                                i42 = 2;
                                                i43 = 0;
                                            }
                                            s5Var.f12627c0 = i43;
                                            s5Var.U = i42;
                                            s5Var.X = 0;
                                            i18 = 163;
                                        } else {
                                            i18 = 163;
                                        }
                                        if (i10 == i18) {
                                            while (true) {
                                                i20 = s5Var.X;
                                                if (i20 < s5Var.Y) {
                                                    s5Var.l(q5Var2, s5Var.V + ((long) ((s5Var.X * q5Var2.f11907g) / 1000)), s5Var.f12627c0, s5Var.n(q2Var, q5Var2, s5Var.Z[i20], false), 0);
                                                    s5Var.X++;
                                                } else {
                                                    s5Var.U = 0;
                                                    i13 = 0;
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                i19 = s5Var.X;
                                                if (i19 < s5Var.Y) {
                                                    int[] iArr5 = s5Var.Z;
                                                    iArr5[i19] = s5Var.n(q2Var, q5Var2, iArr5[i19], true);
                                                    s5Var.X++;
                                                } else {
                                                    m5Var = m5Var;
                                                    i13 = 0;
                                                }
                                            }
                                        }
                                    }
                                    m5Var = m5Var;
                                } else if (i10 == 165) {
                                    if (s5Var.U == 2) {
                                        q5 q5Var4 = (q5) sparseArray2.get(s5Var.f12623a0);
                                        if (s5Var.f12629d0 == 4) {
                                            if (str.equals(q5Var4.f11899c)) {
                                                bn0 bn0Var2 = s5Var.f12651q;
                                                bn0Var2.y(i16);
                                                q2Var.d(bn0Var2.f6617a, 0, i16);
                                                if (!s5Var.f12630e) {
                                                    byte[] bArr3 = bn0Var2.f6617a;
                                                    byte[] bArr4 = eb0.f7609e;
                                                    int length3 = bArr4.length;
                                                    if (i16 >= 5) {
                                                        int i56 = 0;
                                                        while (true) {
                                                            if (i56 >= 5) {
                                                                bn0Var2.y(0);
                                                                i13 = 0;
                                                            } else if (bArr3[i56] == bArr4[i56]) {
                                                                i56++;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        q2Var.e(i16);
                                        i13 = 0;
                                    }
                                    m5Var = m5Var;
                                    m5Var = m5Var;
                                    i13 = 0;
                                } else if (i10 == 16877) {
                                    s5Var.j(i10);
                                    q5 q5Var5 = s5Var.A;
                                    int i57 = q5Var5.f11909i;
                                    if (i57 == 1685485123 || i57 == 1685480259) {
                                        byte[] bArr5 = new byte[i16];
                                        q5Var5.P = bArr5;
                                        i13 = 0;
                                        q2Var.d(bArr5, 0, i16);
                                    } else {
                                        q2Var.e(i16);
                                        i13 = 0;
                                    }
                                } else if (i10 == 16981) {
                                    i13 = 0;
                                    s5Var.j(i10);
                                    q5 q5Var6 = s5Var.A;
                                    byte[] bArr6 = new byte[i16];
                                    q5Var6.f11910k = bArr6;
                                    q2Var.d(bArr6, 0, i16);
                                } else if (i10 == 18402) {
                                    i13 = 0;
                                    byte[] bArr7 = new byte[i16];
                                    q2Var.d(bArr7, 0, i16);
                                    s5Var.j(i10);
                                    s5Var.A.f11911l = new j3(1, bArr7, 0, 0);
                                } else if (i10 == 21419) {
                                    i13 = 0;
                                    bn0 bn0Var3 = s5Var.f12641l;
                                    Arrays.fill(bn0Var3.f6617a, (byte) 0);
                                    q2Var.d(bn0Var3.f6617a, 4 - i16, i16);
                                    bn0Var3.E(0);
                                    s5Var.C = (int) bn0Var3.P();
                                } else if (i10 == 25506) {
                                    s5Var.j(i10);
                                    byte[] bArr8 = new byte[i16];
                                    s5Var.A.f11912m = bArr8;
                                    i13 = 0;
                                    q2Var.d(bArr8, 0, i16);
                                } else {
                                    if (i10 != 30322) {
                                        StringBuilder sb5 = new StringBuilder(String.valueOf(i10).length() + 15);
                                        sb5.append("Unexpected id: ");
                                        sb5.append(i10);
                                        throw ra.a(null, sb5.toString());
                                    }
                                    s5Var.j(i10);
                                    byte[] bArr9 = new byte[i16];
                                    s5Var.A.f11924y = bArr9;
                                    i13 = 0;
                                    q2Var.d(bArr9, 0, i16);
                                }
                                m5Var.f10472e = i13;
                                i44 = i13;
                                z2 = true;
                                z8 = i44;
                                if (z2) {
                                    jZzn = q2Var.zzn();
                                    if (this.P) {
                                        this.Q = jZzn;
                                        e4Var.f3573a = this.O;
                                        this.P = z8;
                                        return 1;
                                    }
                                    if (this.R) {
                                        j10 = this.Q;
                                        if (j10 != -1) {
                                            e4Var.f3573a = j10;
                                            this.Q = -1L;
                                            return 1;
                                        }
                                    }
                                    jZzn2 = q2Var.zzn();
                                    if (this.L) {
                                        this.N = jZzn2;
                                        e4Var.f3573a = this.M;
                                        this.L = false;
                                        return 1;
                                    }
                                    if (this.B) {
                                        j = this.N;
                                        if (j != -1) {
                                            e4Var.f3573a = j;
                                            this.N = -1L;
                                            return 1;
                                        }
                                    }
                                }
                                if (!z2) {
                                    i50 = 0;
                                } else {
                                    i4 = 0;
                                    while (true) {
                                        sparseArray = this.f12624b;
                                        if (i4 >= sparseArray.size()) {
                                            return -1;
                                        }
                                        q5Var = (q5) sparseArray.valueAt(i4);
                                        q5Var.f11902d0.getClass();
                                        m3Var = q5Var.W;
                                        if (m3Var != null) {
                                            m3Var.c(q5Var.f11902d0, q5Var.f11911l);
                                        }
                                        i4++;
                                    }
                                }
                                break;
                            case 181:
                            case 17545:
                            case 21969:
                            case 21970:
                            case 21971:
                            case 21972:
                            case 21973:
                            case 21974:
                            case 21975:
                            case 21976:
                            case 21977:
                            case 21978:
                            case 30323:
                            case 30324:
                            case 30325:
                                j18 = m5Var.f10474g;
                                if (j18 == 4 && j18 != 8) {
                                    StringBuilder sb6 = new StringBuilder(String.valueOf(j18).length() + 20);
                                    sb6.append("Invalid float size: ");
                                    sb6.append(j18);
                                    throw ra.a(null, sb6.toString());
                                }
                                i45 = (int) j18;
                                jA = m5Var.a(q2Var, i45);
                                if (i45 == 4) {
                                    dLongBitsToDouble = Float.intBitsToFloat((int) jA);
                                } else {
                                    dLongBitsToDouble = Double.longBitsToDouble(jA);
                                }
                                if (i10 != 181) {
                                    s5Var.j(i10);
                                    s5Var.A.T = (int) dLongBitsToDouble;
                                } else if (i10 != 17545) {
                                    switch (i10) {
                                        case 21969:
                                            s5Var.j(i10);
                                            s5Var.A.F = (float) dLongBitsToDouble;
                                            break;
                                        case 21970:
                                            s5Var.j(i10);
                                            s5Var.A.G = (float) dLongBitsToDouble;
                                            break;
                                        case 21971:
                                            s5Var.j(i10);
                                            s5Var.A.H = (float) dLongBitsToDouble;
                                            break;
                                        case 21972:
                                            s5Var.j(i10);
                                            s5Var.A.I = (float) dLongBitsToDouble;
                                            break;
                                        case 21973:
                                            s5Var.j(i10);
                                            s5Var.A.J = (float) dLongBitsToDouble;
                                            break;
                                        case 21974:
                                            s5Var.j(i10);
                                            s5Var.A.K = (float) dLongBitsToDouble;
                                            break;
                                        case 21975:
                                            s5Var.j(i10);
                                            s5Var.A.L = (float) dLongBitsToDouble;
                                            break;
                                        case 21976:
                                            s5Var.j(i10);
                                            s5Var.A.M = (float) dLongBitsToDouble;
                                            break;
                                        case 21977:
                                            s5Var.j(i10);
                                            s5Var.A.N = (float) dLongBitsToDouble;
                                            break;
                                        case 21978:
                                            s5Var.j(i10);
                                            s5Var.A.O = (float) dLongBitsToDouble;
                                            break;
                                        default:
                                            switch (i10) {
                                                case 30323:
                                                    s5Var.j(i10);
                                                    s5Var.A.f11921v = (float) dLongBitsToDouble;
                                                    break;
                                                case 30324:
                                                    s5Var.j(i10);
                                                    s5Var.A.f11922w = (float) dLongBitsToDouble;
                                                    break;
                                                case 30325:
                                                    s5Var.j(i10);
                                                    s5Var.A.f11923x = (float) dLongBitsToDouble;
                                                    break;
                                                default:
                                                    s5Var.getClass();
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    s5Var.f12657v = (long) dLongBitsToDouble;
                                }
                                i13 = 0;
                                m5Var.f10472e = 0;
                                i44 = i13;
                                z2 = true;
                                z8 = i44;
                                if (z2) {
                                    jZzn = q2Var.zzn();
                                    if (this.P) {
                                        this.Q = jZzn;
                                        e4Var.f3573a = this.O;
                                        this.P = z8;
                                        return 1;
                                    }
                                    if (this.R) {
                                        j10 = this.Q;
                                        if (j10 != -1) {
                                            e4Var.f3573a = j10;
                                            this.Q = -1L;
                                            return 1;
                                        }
                                    }
                                    jZzn2 = q2Var.zzn();
                                    if (this.L) {
                                        this.N = jZzn2;
                                        e4Var.f3573a = this.M;
                                        this.L = false;
                                        return 1;
                                    }
                                    if (this.B) {
                                        j = this.N;
                                        if (j != -1) {
                                            e4Var.f3573a = j;
                                            this.N = -1L;
                                            return 1;
                                        }
                                    }
                                }
                                if (!z2) {
                                    i50 = 0;
                                } else {
                                    i4 = 0;
                                    while (true) {
                                        sparseArray = this.f12624b;
                                        if (i4 >= sparseArray.size()) {
                                            return -1;
                                        }
                                        q5Var = (q5) sparseArray.valueAt(i4);
                                        q5Var.f11902d0.getClass();
                                        m3Var = q5Var.W;
                                        if (m3Var != null) {
                                            m3Var.c(q5Var.f11902d0, q5Var.f11911l);
                                        }
                                        i4++;
                                    }
                                }
                                break;
                                break;
                            default:
                                q2Var.e((int) m5Var.f10474g);
                                m5Var.f10472e = 0;
                                break;
                        }
                    } else {
                        int i58 = 0;
                        long jC = t5Var.c(q2Var, true, false, 4);
                        if (jC == -2) {
                            q2Var.zzl();
                            while (true) {
                                byte[] bArr10 = m5Var.f10468a;
                                q2Var.i(bArr10, i58, 4);
                                byte b11 = bArr10[i58];
                                int i59 = i51;
                                int i60 = 0;
                                while (true) {
                                    if (i60 < i59) {
                                        i46 = i60 + 1;
                                        str = str4;
                                        if ((t5.f13109d[i60] & ((long) b11)) == 0) {
                                            i60 = i46;
                                            str4 = str;
                                            i59 = 8;
                                        }
                                    } else {
                                        str = str4;
                                        i46 = -1;
                                    }
                                }
                                if (i46 == -1 || i46 > 4) {
                                    c10 = 44651;
                                } else {
                                    int iE = (int) t5.e(i46, false, bArr10);
                                    Object obj = m5Var.f10471d.f13881b;
                                    if (iE == 357149030 || iE == 272869232 || iE == 524531317 || iE == 475249515) {
                                        i47 = iE;
                                    } else {
                                        c10 = 44651;
                                        if (iE == 374648427) {
                                            i47 = 374648427;
                                        }
                                    }
                                }
                                q2Var.e(1);
                                str4 = str;
                                i58 = 0;
                                i51 = 8;
                            }
                            q2Var.e(i46);
                            j19 = i47;
                        } else {
                            str = str4;
                            j19 = jC;
                        }
                        z10 = true;
                        if (j19 == -1) {
                            z2 = false;
                        } else {
                            m5Var.f10473f = (int) j19;
                            m5Var.f10472e = 1;
                        }
                    }
                    m5Var.f10474g = t5Var.c(q2Var, false, z10, 8);
                    m5Var.f10472e = 2;
                    vf vfVar3 = m5Var.f10471d;
                    i10 = m5Var.f10473f;
                    s5Var = (s5) vfVar3.f13881b;
                    switch (i10) {
                        case 128:
                        case 143:
                        case 160:
                        case 166:
                        case 174:
                        case 182:
                        case 183:
                        case 187:
                        case 224:
                        case 225:
                        case 16868:
                        case 17849:
                        case 18407:
                        case 19899:
                        case 20532:
                        case 20533:
                        case 21936:
                        case 21968:
                        case 25152:
                        case 28032:
                        case 30113:
                        case 30320:
                        case 272869232:
                        case 290298740:
                        case 357149030:
                        case 374648427:
                        case 408125543:
                        case 440786851:
                        case 475249515:
                        case 524531317:
                            jZzn3 = q2Var.zzn();
                            arrayDeque.push(new l5(i10, m5Var.f10474g + jZzn3));
                            vf vfVar4 = m5Var.f10471d;
                            i11 = m5Var.f10473f;
                            j11 = m5Var.f10474g;
                            s5Var2 = (s5) vfVar4.f13881b;
                            r2Var = s5Var2.f12650p0;
                            r2Var.getClass();
                            if (i11 != 128) {
                                i12 = 0;
                                s5Var2.i(i11);
                                s5Var2.f12661z.f10778h = null;
                                s5Var2.i(i11);
                                s5Var2.f12661z.f10779i = null;
                            } else if (i11 != 160) {
                                i12 = 0;
                                s5Var2.f12631e0 = false;
                                s5Var2.f12633f0 = 0L;
                            } else if (i11 != 174) {
                                if (i11 != 187) {
                                    if (i11 != 19899) {
                                        s5Var2.C = -1;
                                        s5Var2.D = -1L;
                                    } else if (i11 != 20533) {
                                        s5Var2.j(i11);
                                        s5Var2.A.j = true;
                                    } else if (i11 != 408125543) {
                                        j12 = s5Var2.f12655t;
                                        if (j12 == -1) {
                                        }
                                        s5Var2.f12655t = jZzn3;
                                        s5Var2.f12654s = j11;
                                        break;
                                    } else if (i11 != 475249515) {
                                        if (i11 != 524531317) {
                                            if (s5Var2.O != -1) {
                                                z11 = true;
                                            } else {
                                                z11 = true;
                                            }
                                            if (!s5Var2.B) {
                                                if (s5Var2.f12628d) {
                                                    r2Var.A(new t2(s5Var2.f12658w, 0L));
                                                    s5Var2.B = z11;
                                                } else {
                                                    r2Var.A(new t2(s5Var2.f12658w, 0L));
                                                    s5Var2.B = z11;
                                                }
                                            }
                                        } else if (i11 != 182) {
                                            n5 n5Var2 = new n5();
                                            n5Var2.f10772b = -9223372036854775807L;
                                            n5Var2.f10773c = -9223372036854775807L;
                                            s5Var2.f12661z = n5Var2;
                                        } else if (i11 == 183) {
                                            s5Var2.k(i11);
                                            s5Var2.H = -1;
                                            s5Var2.I = -1L;
                                            s5Var2.J = -1L;
                                        }
                                    } else if (!s5Var2.B) {
                                        s5Var2.F = true;
                                    }
                                } else if (!s5Var2.B) {
                                    s5Var2.k(i11);
                                    s5Var2.G = -9223372036854775807L;
                                }
                                i12 = 0;
                            } else {
                                q5 q5Var7 = new q5();
                                q5Var7.f11914o = -1;
                                q5Var7.f11915p = -1;
                                q5Var7.f11916q = -1;
                                q5Var7.f11917r = -1;
                                q5Var7.f11918s = -1;
                                q5Var7.f11919t = 0;
                                q5Var7.f11920u = -1;
                                q5Var7.f11921v = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                q5Var7.f11922w = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                q5Var7.f11923x = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                q5Var7.f11924y = null;
                                q5Var7.f11925z = -1;
                                q5Var7.A = -1;
                                q5Var7.B = -1;
                                q5Var7.C = -1;
                                q5Var7.D = 1000;
                                q5Var7.E = 200;
                                q5Var7.F = -1.0f;
                                q5Var7.G = -1.0f;
                                q5Var7.H = -1.0f;
                                q5Var7.I = -1.0f;
                                q5Var7.J = -1.0f;
                                q5Var7.K = -1.0f;
                                q5Var7.L = -1.0f;
                                q5Var7.M = -1.0f;
                                q5Var7.N = -1.0f;
                                q5Var7.O = -1.0f;
                                q5Var7.Q = 1;
                                q5Var7.R = -1;
                                q5Var7.S = -1;
                                q5Var7.T = 8000;
                                q5Var7.U = 0L;
                                q5Var7.V = 0L;
                                i12 = 0;
                                q5Var7.X = false;
                                q5Var7.f11898b0 = true;
                                q5Var7.f11900c0 = "eng";
                                s5Var2.A = q5Var7;
                                q5Var7.f11895a = s5Var2.f12659x;
                            }
                            m5Var.f10472e = i12 == true ? 1 : 0;
                            i44 = i12;
                            z2 = true;
                            z8 = i44;
                            if (z2) {
                                jZzn = q2Var.zzn();
                                if (this.P) {
                                    this.Q = jZzn;
                                    e4Var.f3573a = this.O;
                                    this.P = z8;
                                    return 1;
                                }
                                if (this.R) {
                                    j10 = this.Q;
                                    if (j10 != -1) {
                                        e4Var.f3573a = j10;
                                        this.Q = -1L;
                                        return 1;
                                    }
                                }
                                jZzn2 = q2Var.zzn();
                                if (this.L) {
                                    this.N = jZzn2;
                                    e4Var.f3573a = this.M;
                                    this.L = false;
                                    return 1;
                                }
                                if (this.B) {
                                    j = this.N;
                                    if (j != -1) {
                                        e4Var.f3573a = j;
                                        this.N = -1L;
                                        return 1;
                                    }
                                }
                            }
                            if (!z2) {
                                i50 = 0;
                            } else {
                                i4 = 0;
                                while (true) {
                                    sparseArray = this.f12624b;
                                    if (i4 >= sparseArray.size()) {
                                        return -1;
                                    }
                                    q5Var = (q5) sparseArray.valueAt(i4);
                                    q5Var.f11902d0.getClass();
                                    m3Var = q5Var.W;
                                    if (m3Var != null) {
                                        m3Var.c(q5Var.f11902d0, q5Var.f11911l);
                                    }
                                    i4++;
                                }
                            }
                            break;
                        case 131:
                        case 136:
                        case 137:
                        case 145:
                        case 146:
                        case 152:
                        case 155:
                        case 159:
                        case 176:
                        case 179:
                        case 186:
                        case 215:
                        case 231:
                        case 238:
                        case 240:
                        case 241:
                        case 247:
                        case 251:
                        case 16871:
                        case 16980:
                        case 17029:
                        case 17143:
                        case 18401:
                        case 18408:
                        case 20529:
                        case 20530:
                        case 21420:
                        case 21432:
                        case 21680:
                        case 21682:
                        case 21690:
                        case 21930:
                        case 21938:
                        case 21945:
                        case 21946:
                        case 21947:
                        case 21948:
                        case 21949:
                        case 21998:
                        case 22186:
                        case 22203:
                        case 25188:
                        case 29636:
                        case 29637:
                        case 30114:
                        case 30321:
                        case 2352003:
                        case 2807729:
                            j13 = m5Var.f10474g;
                            if (j13 <= 8) {
                                StringBuilder sb7 = new StringBuilder(String.valueOf(j13).length() + 22);
                                sb7.append("Invalid integer size: ");
                                sb7.append(j13);
                                throw ra.a(null, sb7.toString());
                            }
                            s5Var.h(i10, m5Var.a(q2Var, (int) j13));
                            i13 = 0;
                            m5Var.f10472e = 0;
                            i44 = i13;
                            z2 = true;
                            z8 = i44;
                            if (z2) {
                                jZzn = q2Var.zzn();
                                if (this.P) {
                                    this.Q = jZzn;
                                    e4Var.f3573a = this.O;
                                    this.P = z8;
                                    return 1;
                                }
                                if (this.R) {
                                    j10 = this.Q;
                                    if (j10 != -1) {
                                        e4Var.f3573a = j10;
                                        this.Q = -1L;
                                        return 1;
                                    }
                                }
                                jZzn2 = q2Var.zzn();
                                if (this.L) {
                                    this.N = jZzn2;
                                    e4Var.f3573a = this.M;
                                    this.L = false;
                                    return 1;
                                }
                                if (this.B) {
                                    j = this.N;
                                    if (j != -1) {
                                        e4Var.f3573a = j;
                                        this.N = -1L;
                                        return 1;
                                    }
                                }
                            }
                            if (!z2) {
                                i50 = 0;
                            } else {
                                i4 = 0;
                                while (true) {
                                    sparseArray = this.f12624b;
                                    if (i4 >= sparseArray.size()) {
                                        return -1;
                                    }
                                    q5Var = (q5) sparseArray.valueAt(i4);
                                    q5Var.f11902d0.getClass();
                                    m3Var = q5Var.W;
                                    if (m3Var != null) {
                                        m3Var.c(q5Var.f11902d0, q5Var.f11911l);
                                    }
                                    i4++;
                                }
                            }
                            break;
                            break;
                        case 133:
                        case 134:
                        case 17026:
                        case 17276:
                        case 21358:
                        case 2274716:
                            j14 = m5Var.f10474g;
                            if (j14 <= 2147483647L) {
                                StringBuilder sb8 = new StringBuilder(String.valueOf(j14).length() + 21);
                                sb8.append("String element size: ");
                                sb8.append(j14);
                                throw ra.a(null, sb8.toString());
                            }
                            i14 = (int) j14;
                            if (i14 == 0) {
                                str2 = "";
                            } else {
                                bArr = new byte[i14];
                                q2Var.d(bArr, 0, i14);
                                while (i14 > 0) {
                                    i15 = i14 - 1;
                                    if (bArr[i15] == 0) {
                                        i14 = i15;
                                    } else {
                                        str2 = new String(bArr, 0, i14);
                                    }
                                }
                                str2 = new String(bArr, 0, i14);
                            }
                            s5Var.getClass();
                            if (i10 != 133) {
                                s5Var.i(i10);
                                s5Var.f12661z.f10778h = str2;
                            } else if (i10 != 134) {
                                s5Var.j(i10);
                                s5Var.A.f11899c = str2;
                            } else if (i10 != 17026) {
                                if ("webm".equals(str2)) {
                                }
                                s5Var.f12659x = str2.equals("webm");
                                break;
                            } else if (i10 != 17276) {
                                s5Var.i(i10);
                                s5Var.f12661z.f10779i = str2;
                            } else if (i10 != 21358) {
                                s5Var.j(i10);
                                s5Var.A.f11897b = str2;
                            } else if (i10 == 2274716) {
                                s5Var.j(i10);
                                s5Var.A.f11900c0 = str2;
                            }
                            i13 = 0;
                            m5Var.f10472e = 0;
                            i44 = i13;
                            z2 = true;
                            z8 = i44;
                            if (z2) {
                                jZzn = q2Var.zzn();
                                if (this.P) {
                                    this.Q = jZzn;
                                    e4Var.f3573a = this.O;
                                    this.P = z8;
                                    return 1;
                                }
                                if (this.R) {
                                    j10 = this.Q;
                                    if (j10 != -1) {
                                        e4Var.f3573a = j10;
                                        this.Q = -1L;
                                        return 1;
                                    }
                                }
                                jZzn2 = q2Var.zzn();
                                if (this.L) {
                                    this.N = jZzn2;
                                    e4Var.f3573a = this.M;
                                    this.L = false;
                                    return 1;
                                }
                                if (this.B) {
                                    j = this.N;
                                    if (j != -1) {
                                        e4Var.f3573a = j;
                                        this.N = -1L;
                                        return 1;
                                    }
                                }
                            }
                            if (!z2) {
                                i50 = 0;
                            } else {
                                i4 = 0;
                                while (true) {
                                    sparseArray = this.f12624b;
                                    if (i4 >= sparseArray.size()) {
                                        return -1;
                                    }
                                    q5Var = (q5) sparseArray.valueAt(i4);
                                    q5Var.f11902d0.getClass();
                                    m3Var = q5Var.W;
                                    if (m3Var != null) {
                                        m3Var.c(q5Var.f11902d0, q5Var.f11911l);
                                    }
                                    i4++;
                                }
                            }
                            break;
                            break;
                        case 161:
                        case 163:
                        case 165:
                        case 16877:
                        case 16981:
                        case 18402:
                        case 21419:
                        case 25506:
                        case 30322:
                            i16 = (int) m5Var.f10474g;
                            bn0Var = s5Var.j;
                            sparseArray2 = s5Var.f12624b;
                            if (i10 != 161) {
                                if (s5Var.U == 0) {
                                    t5 t5Var3 = s5Var.f12622a;
                                    i17 = 0;
                                    j15 = 2147483647L;
                                    s5Var.f12623a0 = (int) t5Var3.c(q2Var, false, true, 8);
                                    s5Var.f12625b0 = t5Var3.f13113b;
                                    s5Var.W = -9223372036854775807L;
                                    s5Var.U = 1;
                                    bn0Var.y(0);
                                } else {
                                    i17 = 0;
                                    j15 = 2147483647L;
                                }
                                q5Var2 = (q5) sparseArray2.get(s5Var.f12623a0);
                                if (q5Var2 == null) {
                                    q2Var.e(i16 - s5Var.f12625b0);
                                    s5Var.U = i17;
                                    i13 = i17;
                                } else {
                                    q5Var2.f11902d0.getClass();
                                    if (s5Var.U == 1) {
                                        s5Var.m(q2Var, 3);
                                        i21 = (bn0Var.f6617a[2] & 6) >> 1;
                                        b10 = 255;
                                        if (i21 == 0) {
                                            s5Var.Y = 1;
                                            iArr2 = s5Var.Z;
                                            if (iArr2 == null) {
                                                iArr2 = new int[1];
                                            } else {
                                                length2 = iArr2.length;
                                                if (length2 < 1) {
                                                    iArr2 = new int[Math.max(length2 + length2, 1)];
                                                }
                                            }
                                            s5Var.Z = iArr2;
                                            iArr2[0] = (i16 - s5Var.f12625b0) - 3;
                                        } else {
                                            s5Var.m(q2Var, 4);
                                            i22 = (bn0Var.f6617a[3] & 255) + 1;
                                            s5Var.Y = i22;
                                            iArr = s5Var.Z;
                                            if (iArr == null) {
                                                iArr = new int[i22];
                                            } else {
                                                length = iArr.length;
                                                if (length < i22) {
                                                    iArr = new int[Math.max(length + length, i22)];
                                                }
                                            }
                                            s5Var.Z = iArr;
                                            if (i21 == 2) {
                                                int i510 = (i16 - s5Var.f12625b0) - 4;
                                                int i511 = s5Var.Y;
                                                Arrays.fill(iArr, 0, i511, i510 / i511);
                                            } else {
                                                i23 = 0;
                                                if (i21 == 1) {
                                                    i35 = 0;
                                                    i36 = 0;
                                                    i37 = 4;
                                                    while (true) {
                                                        i38 = s5Var.Y - 1;
                                                        if (i35 < i38) {
                                                            s5Var.Z[i35] = i23;
                                                            while (true) {
                                                                i39 = i37 + 1;
                                                                s5Var.m(q2Var, i39);
                                                                i40 = bn0Var.f6617a[i37] & 255;
                                                                int[] iArr6 = s5Var.Z;
                                                                i41 = iArr6[i35] + i40;
                                                                iArr6[i35] = i41;
                                                                if (i40 != 255) {
                                                                }
                                                                i37 = i39;
                                                                break;
                                                            }
                                                            i36 += i41;
                                                            i35++;
                                                            i37 = i39;
                                                            i23 = 0;
                                                        } else {
                                                            s5Var.Z[i38] = ((i16 - s5Var.f12625b0) - i37) - i36;
                                                        }
                                                    }
                                                } else {
                                                    if (i21 != 3) {
                                                        throw ra.a(null, "Unexpected lacing value: 2");
                                                    }
                                                    i24 = 0;
                                                    i25 = 0;
                                                    i26 = 4;
                                                    while (true) {
                                                        i27 = s5Var.Y - 1;
                                                        if (i24 < i27) {
                                                            s5Var.Z[i24] = 0;
                                                            i28 = i26 + 1;
                                                            s5Var.m(q2Var, i28);
                                                            if (bn0Var.f6617a[i26] == 0) {
                                                                throw ra.a(runtimeException, "No valid varint length mask found");
                                                            }
                                                            i29 = 0;
                                                            while (true) {
                                                                if (i29 < 8) {
                                                                    i32 = 1 << (7 - i29);
                                                                    if ((bn0Var.f6617a[i26] & i32) != 0) {
                                                                        i33 = i28 + i29;
                                                                        s5Var.m(q2Var, i33);
                                                                        i34 = i29;
                                                                        j17 = bn0Var.f6617a[i26] & b10 & (~i32);
                                                                        while (i28 < i33) {
                                                                            j17 = (j17 << 8) | ((long) (bn0Var.f6617a[i28] & 255));
                                                                            i28++;
                                                                            i16 = i16;
                                                                            i24 = i24;
                                                                        }
                                                                        i30 = i24;
                                                                        i31 = i16;
                                                                        if (i30 > 0) {
                                                                            j16 = j17 - ((1 << ((i34 * 7) + 6)) - 1);
                                                                        } else {
                                                                            j16 = j17;
                                                                        }
                                                                        i26 = i33;
                                                                    } else {
                                                                        i29++;
                                                                        b10 = 255;
                                                                    }
                                                                } else {
                                                                    i30 = i24;
                                                                    i31 = i16;
                                                                    i26 = i28;
                                                                    j16 = 0;
                                                                }
                                                            }
                                                            if (j16 >= -2147483648L) {
                                                            }
                                                            throw ra.a(null, "EBML lacing sample size out of range.");
                                                        }
                                                        s5Var.Z[i27] = ((i16 - s5Var.f12625b0) - i26) - i25;
                                                        iArr4[i30] = i55;
                                                        i25 += i55;
                                                        i24 = i30 + 1;
                                                        i16 = i31;
                                                        runtimeException = null;
                                                        b10 = 255;
                                                    }
                                                }
                                            }
                                        }
                                        byte[] bArr11 = bn0Var.f6617a;
                                        s5Var.V = s5Var.a((bArr11[1] & 255) | (bArr11[0] << 8)) + s5Var.S;
                                        if (q5Var2.f11905f == 1) {
                                            i42 = 2;
                                            i43 = 1;
                                        } else if (i10 == 163) {
                                            i42 = 2;
                                            if ((bn0Var.f6617a[2] & 128) == 128) {
                                                i43 = 1;
                                            } else {
                                                i43 = 0;
                                            }
                                            i10 = 163;
                                        } else {
                                            i42 = 2;
                                            i43 = 0;
                                        }
                                        s5Var.f12627c0 = i43;
                                        s5Var.U = i42;
                                        s5Var.X = 0;
                                        i18 = 163;
                                    } else {
                                        i18 = 163;
                                    }
                                    if (i10 == i18) {
                                        while (true) {
                                            i20 = s5Var.X;
                                            if (i20 < s5Var.Y) {
                                                s5Var.l(q5Var2, s5Var.V + ((long) ((s5Var.X * q5Var2.f11907g) / 1000)), s5Var.f12627c0, s5Var.n(q2Var, q5Var2, s5Var.Z[i20], false), 0);
                                                s5Var.X++;
                                            } else {
                                                s5Var.U = 0;
                                                i13 = 0;
                                            }
                                        }
                                    } else {
                                        while (true) {
                                            i19 = s5Var.X;
                                            if (i19 < s5Var.Y) {
                                                int[] iArr7 = s5Var.Z;
                                                iArr7[i19] = s5Var.n(q2Var, q5Var2, iArr7[i19], true);
                                                s5Var.X++;
                                            } else {
                                                m5Var = m5Var;
                                                i13 = 0;
                                            }
                                        }
                                    }
                                }
                                m5Var = m5Var;
                            } else {
                                if (s5Var.U == 0) {
                                    t5 t5Var4 = s5Var.f12622a;
                                    i17 = 0;
                                    j15 = 2147483647L;
                                    s5Var.f12623a0 = (int) t5Var4.c(q2Var, false, true, 8);
                                    s5Var.f12625b0 = t5Var4.f13113b;
                                    s5Var.W = -9223372036854775807L;
                                    s5Var.U = 1;
                                    bn0Var.y(0);
                                } else {
                                    i17 = 0;
                                    j15 = 2147483647L;
                                }
                                q5Var2 = (q5) sparseArray2.get(s5Var.f12623a0);
                                if (q5Var2 == null) {
                                    q2Var.e(i16 - s5Var.f12625b0);
                                    s5Var.U = i17;
                                    i13 = i17;
                                } else {
                                    q5Var2.f11902d0.getClass();
                                    if (s5Var.U == 1) {
                                        s5Var.m(q2Var, 3);
                                        i21 = (bn0Var.f6617a[2] & 6) >> 1;
                                        b10 = 255;
                                        if (i21 == 0) {
                                            s5Var.Y = 1;
                                            iArr2 = s5Var.Z;
                                            if (iArr2 == null) {
                                                iArr2 = new int[1];
                                            } else {
                                                length2 = iArr2.length;
                                                if (length2 < 1) {
                                                    iArr2 = new int[Math.max(length2 + length2, 1)];
                                                }
                                            }
                                            s5Var.Z = iArr2;
                                            iArr2[0] = (i16 - s5Var.f12625b0) - 3;
                                        } else {
                                            s5Var.m(q2Var, 4);
                                            i22 = (bn0Var.f6617a[3] & 255) + 1;
                                            s5Var.Y = i22;
                                            iArr = s5Var.Z;
                                            if (iArr == null) {
                                                iArr = new int[i22];
                                            } else {
                                                length = iArr.length;
                                                if (length < i22) {
                                                    iArr = new int[Math.max(length + length, i22)];
                                                }
                                            }
                                            s5Var.Z = iArr;
                                            if (i21 == 2) {
                                                int i512 = (i16 - s5Var.f12625b0) - 4;
                                                int i513 = s5Var.Y;
                                                Arrays.fill(iArr, 0, i513, i512 / i513);
                                            } else {
                                                i23 = 0;
                                                if (i21 == 1) {
                                                    i35 = 0;
                                                    i36 = 0;
                                                    i37 = 4;
                                                    while (true) {
                                                        i38 = s5Var.Y - 1;
                                                        if (i35 < i38) {
                                                            s5Var.Z[i35] = i23;
                                                            while (true) {
                                                                i39 = i37 + 1;
                                                                s5Var.m(q2Var, i39);
                                                                i40 = bn0Var.f6617a[i37] & 255;
                                                                int[] iArr8 = s5Var.Z;
                                                                i41 = iArr8[i35] + i40;
                                                                iArr8[i35] = i41;
                                                                if (i40 != 255) {
                                                                }
                                                                i37 = i39;
                                                                break;
                                                            }
                                                            i36 += i41;
                                                            i35++;
                                                            i37 = i39;
                                                            i23 = 0;
                                                        } else {
                                                            s5Var.Z[i38] = ((i16 - s5Var.f12625b0) - i37) - i36;
                                                        }
                                                    }
                                                } else {
                                                    if (i21 != 3) {
                                                        throw ra.a(null, "Unexpected lacing value: 2");
                                                    }
                                                    i24 = 0;
                                                    i25 = 0;
                                                    i26 = 4;
                                                    while (true) {
                                                        i27 = s5Var.Y - 1;
                                                        if (i24 < i27) {
                                                            s5Var.Z[i24] = 0;
                                                            i28 = i26 + 1;
                                                            s5Var.m(q2Var, i28);
                                                            if (bn0Var.f6617a[i26] == 0) {
                                                                throw ra.a(runtimeException, "No valid varint length mask found");
                                                            }
                                                            i29 = 0;
                                                            while (true) {
                                                                if (i29 < 8) {
                                                                    i32 = 1 << (7 - i29);
                                                                    if ((bn0Var.f6617a[i26] & i32) != 0) {
                                                                        i33 = i28 + i29;
                                                                        s5Var.m(q2Var, i33);
                                                                        i34 = i29;
                                                                        j17 = bn0Var.f6617a[i26] & b10 & (~i32);
                                                                        while (i28 < i33) {
                                                                            j17 = (j17 << 8) | ((long) (bn0Var.f6617a[i28] & 255));
                                                                            i28++;
                                                                            i16 = i16;
                                                                            i24 = i24;
                                                                        }
                                                                        i30 = i24;
                                                                        i31 = i16;
                                                                        if (i30 > 0) {
                                                                            j16 = j17 - ((1 << ((i34 * 7) + 6)) - 1);
                                                                        } else {
                                                                            j16 = j17;
                                                                        }
                                                                        i26 = i33;
                                                                    } else {
                                                                        i29++;
                                                                        b10 = 255;
                                                                    }
                                                                } else {
                                                                    i30 = i24;
                                                                    i31 = i16;
                                                                    i26 = i28;
                                                                    j16 = 0;
                                                                }
                                                            }
                                                            if (j16 >= -2147483648L) {
                                                            }
                                                            throw ra.a(null, "EBML lacing sample size out of range.");
                                                        }
                                                        s5Var.Z[i27] = ((i16 - s5Var.f12625b0) - i26) - i25;
                                                        iArr4[i30] = i55;
                                                        i25 += i55;
                                                        i24 = i30 + 1;
                                                        i16 = i31;
                                                        runtimeException = null;
                                                        b10 = 255;
                                                    }
                                                }
                                            }
                                        }
                                        byte[] bArr12 = bn0Var.f6617a;
                                        s5Var.V = s5Var.a((bArr12[1] & 255) | (bArr12[0] << 8)) + s5Var.S;
                                        if (q5Var2.f11905f == 1) {
                                            i42 = 2;
                                            i43 = 1;
                                        } else if (i10 == 163) {
                                            i42 = 2;
                                            if ((bn0Var.f6617a[2] & 128) == 128) {
                                                i43 = 1;
                                            } else {
                                                i43 = 0;
                                            }
                                            i10 = 163;
                                        } else {
                                            i42 = 2;
                                            i43 = 0;
                                        }
                                        s5Var.f12627c0 = i43;
                                        s5Var.U = i42;
                                        s5Var.X = 0;
                                        i18 = 163;
                                    } else {
                                        i18 = 163;
                                    }
                                    if (i10 == i18) {
                                        while (true) {
                                            i20 = s5Var.X;
                                            if (i20 < s5Var.Y) {
                                                s5Var.l(q5Var2, s5Var.V + ((long) ((s5Var.X * q5Var2.f11907g) / 1000)), s5Var.f12627c0, s5Var.n(q2Var, q5Var2, s5Var.Z[i20], false), 0);
                                                s5Var.X++;
                                            } else {
                                                s5Var.U = 0;
                                                i13 = 0;
                                            }
                                        }
                                    } else {
                                        while (true) {
                                            i19 = s5Var.X;
                                            if (i19 < s5Var.Y) {
                                                int[] iArr9 = s5Var.Z;
                                                iArr9[i19] = s5Var.n(q2Var, q5Var2, iArr9[i19], true);
                                                s5Var.X++;
                                            } else {
                                                m5Var = m5Var;
                                                i13 = 0;
                                            }
                                        }
                                    }
                                }
                                m5Var = m5Var;
                            }
                            m5Var.f10472e = i13;
                            i44 = i13;
                            z2 = true;
                            z8 = i44;
                            if (z2) {
                                jZzn = q2Var.zzn();
                                if (this.P) {
                                    this.Q = jZzn;
                                    e4Var.f3573a = this.O;
                                    this.P = z8;
                                    return 1;
                                }
                                if (this.R) {
                                    j10 = this.Q;
                                    if (j10 != -1) {
                                        e4Var.f3573a = j10;
                                        this.Q = -1L;
                                        return 1;
                                    }
                                }
                                jZzn2 = q2Var.zzn();
                                if (this.L) {
                                    this.N = jZzn2;
                                    e4Var.f3573a = this.M;
                                    this.L = false;
                                    return 1;
                                }
                                if (this.B) {
                                    j = this.N;
                                    if (j != -1) {
                                        e4Var.f3573a = j;
                                        this.N = -1L;
                                        return 1;
                                    }
                                }
                            }
                            if (!z2) {
                                i50 = 0;
                            } else {
                                i4 = 0;
                                while (true) {
                                    sparseArray = this.f12624b;
                                    if (i4 >= sparseArray.size()) {
                                        return -1;
                                    }
                                    q5Var = (q5) sparseArray.valueAt(i4);
                                    q5Var.f11902d0.getClass();
                                    m3Var = q5Var.W;
                                    if (m3Var != null) {
                                        m3Var.c(q5Var.f11902d0, q5Var.f11911l);
                                    }
                                    i4++;
                                }
                            }
                            break;
                        case 181:
                        case 17545:
                        case 21969:
                        case 21970:
                        case 21971:
                        case 21972:
                        case 21973:
                        case 21974:
                        case 21975:
                        case 21976:
                        case 21977:
                        case 21978:
                        case 30323:
                        case 30324:
                        case 30325:
                            j18 = m5Var.f10474g;
                            if (j18 == 4) {
                            }
                            i45 = (int) j18;
                            jA = m5Var.a(q2Var, i45);
                            if (i45 == 4) {
                                dLongBitsToDouble = Float.intBitsToFloat((int) jA);
                            } else {
                                dLongBitsToDouble = Double.longBitsToDouble(jA);
                            }
                            if (i10 != 181) {
                                s5Var.j(i10);
                                s5Var.A.T = (int) dLongBitsToDouble;
                            } else if (i10 != 17545) {
                                switch (i10) {
                                    case 21969:
                                        s5Var.j(i10);
                                        s5Var.A.F = (float) dLongBitsToDouble;
                                        break;
                                    case 21970:
                                        s5Var.j(i10);
                                        s5Var.A.G = (float) dLongBitsToDouble;
                                        break;
                                    case 21971:
                                        s5Var.j(i10);
                                        s5Var.A.H = (float) dLongBitsToDouble;
                                        break;
                                    case 21972:
                                        s5Var.j(i10);
                                        s5Var.A.I = (float) dLongBitsToDouble;
                                        break;
                                    case 21973:
                                        s5Var.j(i10);
                                        s5Var.A.J = (float) dLongBitsToDouble;
                                        break;
                                    case 21974:
                                        s5Var.j(i10);
                                        s5Var.A.K = (float) dLongBitsToDouble;
                                        break;
                                    case 21975:
                                        s5Var.j(i10);
                                        s5Var.A.L = (float) dLongBitsToDouble;
                                        break;
                                    case 21976:
                                        s5Var.j(i10);
                                        s5Var.A.M = (float) dLongBitsToDouble;
                                        break;
                                    case 21977:
                                        s5Var.j(i10);
                                        s5Var.A.N = (float) dLongBitsToDouble;
                                        break;
                                    case 21978:
                                        s5Var.j(i10);
                                        s5Var.A.O = (float) dLongBitsToDouble;
                                        break;
                                    default:
                                        switch (i10) {
                                            case 30323:
                                                s5Var.j(i10);
                                                s5Var.A.f11921v = (float) dLongBitsToDouble;
                                                break;
                                            case 30324:
                                                s5Var.j(i10);
                                                s5Var.A.f11922w = (float) dLongBitsToDouble;
                                                break;
                                            case 30325:
                                                s5Var.j(i10);
                                                s5Var.A.f11923x = (float) dLongBitsToDouble;
                                                break;
                                            default:
                                                s5Var.getClass();
                                                break;
                                        }
                                        break;
                                }
                            } else {
                                s5Var.f12657v = (long) dLongBitsToDouble;
                            }
                            i13 = 0;
                            m5Var.f10472e = 0;
                            i44 = i13;
                            z2 = true;
                            z8 = i44;
                            if (z2) {
                                jZzn = q2Var.zzn();
                                if (this.P) {
                                    this.Q = jZzn;
                                    e4Var.f3573a = this.O;
                                    this.P = z8;
                                    return 1;
                                }
                                if (this.R) {
                                    j10 = this.Q;
                                    if (j10 != -1) {
                                        e4Var.f3573a = j10;
                                        this.Q = -1L;
                                        return 1;
                                    }
                                }
                                jZzn2 = q2Var.zzn();
                                if (this.L) {
                                    this.N = jZzn2;
                                    e4Var.f3573a = this.M;
                                    this.L = false;
                                    return 1;
                                }
                                if (this.B) {
                                    j = this.N;
                                    if (j != -1) {
                                        e4Var.f3573a = j;
                                        this.N = -1L;
                                        return 1;
                                    }
                                }
                            }
                            if (!z2) {
                                i50 = 0;
                            } else {
                                i4 = 0;
                                while (true) {
                                    sparseArray = this.f12624b;
                                    if (i4 >= sparseArray.size()) {
                                        return -1;
                                    }
                                    q5Var = (q5) sparseArray.valueAt(i4);
                                    q5Var.f11902d0.getClass();
                                    m3Var = q5Var.W;
                                    if (m3Var != null) {
                                        m3Var.c(q5Var.f11902d0, q5Var.f11911l);
                                    }
                                    i4++;
                                }
                            }
                            break;
                        default:
                            q2Var.e((int) m5Var.f10474g);
                            m5Var.f10472e = 0;
                            break;
                    }
                } else {
                    vf vfVar5 = m5Var.f10471d;
                    int i61 = ((l5) arrayDeque.pop()).f10037a;
                    s5 s5Var3 = (s5) vfVar5.f13881b;
                    SparseArray sparseArray3 = s5Var3.E;
                    SparseArray sparseArray4 = s5Var3.f12624b;
                    s5Var3.f12650p0.getClass();
                    if (i61 == 128) {
                        n5 n5Var3 = s5Var3.f12661z;
                        n5Var3.getClass();
                        if (n5Var3.f10776f == null && (str3 = n5Var3.f10778h) != null) {
                            n5Var3.f10776f = str3;
                            String str5 = n5Var3.f10779i;
                            if (str5 != null) {
                                n5Var3.f10777g = str5;
                            }
                        }
                    } else if (i61 != 160) {
                        if (i61 == 174) {
                            q5 q5Var8 = s5Var3.A;
                            q5Var8.getClass();
                            String str6 = q5Var8.f11899c;
                            if (str6 == null) {
                                throw ra.a(null, "CodecId is missing in TrackEntry element");
                            }
                            switch (str6.hashCode()) {
                                case -2095576542:
                                    if (str6.equals("V_MPEG4/ISO/AP")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case -2095575984:
                                    if (str6.equals("V_MPEG4/ISO/SP")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case -1985379776:
                                    if (str6.equals("A_MS/ACM")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case -1784763192:
                                    if (str6.equals("A_TRUEHD")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case -1730367663:
                                    if (str6.equals("A_VORBIS")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case -1482641358:
                                    if (str6.equals("A_MPEG/L2")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case -1482641357:
                                    if (str6.equals("A_MPEG/L3")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case -1373388978:
                                    if (str6.equals("V_MS/VFW/FOURCC")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case -933872740:
                                    if (str6.equals("S_DVBSUB")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case -538363189:
                                    if (str6.equals("V_MPEG4/ISO/ASP")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case -538363109:
                                    if (str6.equals("V_MPEG4/ISO/AVC")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case -425012669:
                                    if (str6.equals("S_VOBSUB")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case -356037306:
                                    if (str6.equals("A_DTS/LOSSLESS")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 62923557:
                                    if (str6.equals("A_AAC")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 62923603:
                                    if (str6.equals("A_AC3")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 62927045:
                                    if (str6.equals("A_DTS")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 82318131:
                                    if (str6.equals("V_AV1")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 82338133:
                                    if (str6.equals("V_VP8")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 82338134:
                                    if (str6.equals("V_VP9")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 99146302:
                                    if (str6.equals("S_HDMV/PGS")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 444813526:
                                    if (str6.equals("V_THEORA")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 542569478:
                                    if (str6.equals("A_DTS/EXPRESS")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 635596514:
                                    if (str6.equals("A_PCM/FLOAT/IEEE")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 725948237:
                                    if (str6.equals("A_PCM/INT/BIG")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 725957860:
                                    if (str6.equals("A_PCM/INT/LIT")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 738597099:
                                    if (str6.equals("S_TEXT/ASS")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 738614379:
                                    if (str6.equals("S_TEXT/SSA")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 855502857:
                                    if (str6.equals("V_MPEGH/ISO/HEVC")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 1045209816:
                                    if (str6.equals("S_TEXT/WEBVTT")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 1422270023:
                                    if (str6.equals("S_TEXT/UTF8")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 1809237540:
                                    if (str6.equals("V_MPEG2")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 1950640843:
                                    if (str6.equals("A_ALAC")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 1950749482:
                                    if (str6.equals("A_EAC3")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 1950789798:
                                    if (str6.equals("A_FLAC")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                                case 1951062397:
                                    if (str6.equals("A_OPUS")) {
                                        q5Var8.a(q5Var8.f11901d);
                                        q5Var8.f11902d0 = s5Var3.f12650p0.b(q5Var8.f11901d, q5Var8.f11905f);
                                        sparseArray4.put(q5Var8.f11901d, q5Var8);
                                    }
                                    break;
                            }
                            s5Var3.A = null;
                        } else if (i61 == 17849) {
                            for (int i62 = 0; i62 < sparseArray4.size(); i62++) {
                                s5Var3.g((q5) sparseArray4.valueAt(i62));
                            }
                        } else {
                            if (i61 == 19899) {
                                int i63 = s5Var3.C;
                                if (i63 != -1) {
                                    long j20 = s5Var3.D;
                                    if (j20 != -1) {
                                        if (i63 == 475249515) {
                                            s5Var3.M = j20;
                                        } else if (i63 == 374648427) {
                                            s5Var3.O = j20;
                                        }
                                    }
                                }
                                throw ra.a(null, "Mandatory element SeekID or SeekPosition not found");
                            }
                            if (i61 == 25152) {
                                s5Var3.j(i61);
                                q5 q5Var9 = s5Var3.A;
                                if (q5Var9.j) {
                                    j3 j3Var = q5Var9.f11911l;
                                    if (j3Var == null) {
                                        throw ra.a(null, "Encrypted Track found but ContentEncKeyID was not found");
                                    }
                                    q5Var9.f11913n = new kw1(null, true, new iw1(lw0.f10361a, MimeTypes.VIDEO_WEBM, j3Var.f9258b));
                                }
                            } else if (i61 == 28032) {
                                s5Var3.j(i61);
                                q5 q5Var10 = s5Var3.A;
                                if (q5Var10.j && q5Var10.f11910k != null) {
                                    throw ra.a(null, "Combining encryption and compression is not supported");
                                }
                            } else if (i61 == 357149030) {
                                if (s5Var3.f12656u == -9223372036854775807L) {
                                    s5Var3.f12656u = 1000000L;
                                }
                                long j21 = s5Var3.f12657v;
                                if (j21 != -9223372036854775807L) {
                                    s5Var3.f12658w = s5Var3.a(j21);
                                }
                            } else if (i61 == 374648427) {
                                if (sparseArray4.size() == 0) {
                                    throw ra.a(null, "No valid tracks were found");
                                }
                                boolean z12 = !s5Var3.f12628d || s5Var3.M == -1 || s5Var3.B;
                                int i64 = -1;
                                int i65 = -1;
                                int i66 = -1;
                                int i67 = -1;
                                for (int i68 = 0; i68 < sparseArray4.size(); i68++) {
                                    q5 q5Var11 = (q5) sparseArray4.valueAt(i68);
                                    int i69 = q5Var11.f11905f;
                                    if (i69 == 2) {
                                        if (q5Var11.f11898b0) {
                                            i64 = q5Var11.f11901d;
                                        }
                                        if (i65 == -1) {
                                            i65 = q5Var11.f11901d;
                                        }
                                    } else if (i69 == 1) {
                                        if (q5Var11.f11898b0) {
                                            i66 = q5Var11.f11901d;
                                        }
                                        if (i67 == -1) {
                                            i67 = q5Var11.f11901d;
                                        }
                                    }
                                    if (z12 && !q5Var11.X) {
                                        s5Var3.g(q5Var11);
                                        q5Var11.f11902d0.getClass();
                                        l3 l3Var = q5Var11.f11902d0;
                                        jy1 jy1Var = q5Var11.f11904e0;
                                        jy1Var.getClass();
                                        l3Var.b(jy1Var);
                                    }
                                }
                                if (i64 != -1) {
                                    s5Var3.K = i64;
                                } else if (i65 != -1) {
                                    s5Var3.K = i65;
                                } else if (i66 != -1) {
                                    s5Var3.K = i66;
                                } else if (i67 != -1) {
                                    s5Var3.K = i67;
                                } else {
                                    s5Var3.K = sparseArray4.size() > 0 ? ((q5) sparseArray4.valueAt(0)).f11901d : -1;
                                }
                                s5Var3.R = true;
                                if (z12) {
                                    s5Var3.b();
                                }
                            } else if (i61 != 475249515) {
                                if (i61 == 182) {
                                    n5 n5Var4 = s5Var3.f12661z;
                                    n5Var4.getClass();
                                    long j22 = n5Var4.f10771a;
                                    if (j22 != 0) {
                                        s5Var3.f12626c.put(j22, n5Var4);
                                    }
                                    s5Var3.f12661z = null;
                                } else if (i61 == 183 && !s5Var3.B) {
                                    s5Var3.k(i61);
                                    if (s5Var3.G != -9223372036854775807L && (i49 = s5Var3.H) != -1 && s5Var3.I != -1) {
                                        List arrayList = (List) sparseArray3.get(i49);
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            sparseArray3.put(s5Var3.H, arrayList);
                                        }
                                        arrayList.add(new o5(s5Var3.G, s5Var3.f12655t + s5Var3.I, s5Var3.J));
                                    }
                                }
                            } else if (!s5Var3.B) {
                                int i70 = 0;
                                while (true) {
                                    if (i70 < sparseArray3.size()) {
                                        if (((List) sparseArray3.valueAt(i70)).isEmpty()) {
                                            i70++;
                                        } else if (s5Var3.f12658w != -9223372036854775807L) {
                                            for (int i71 = 0; i71 < sparseArray3.size(); i71++) {
                                                Collections.sort((List) sparseArray3.valueAt(i71));
                                            }
                                            s5Var3.f12650p0.A(new p5(sparseArray3, s5Var3.f12658w, s5Var3.K, s5Var3.f12655t, s5Var3.f12654s));
                                        }
                                    }
                                    s5Var3.f12650p0.A(new t2(s5Var3.f12658w, 0L));
                                }
                                s5Var3.B = true;
                                s5Var3.F = false;
                                for (int i72 = 0; i72 < sparseArray4.size(); i72++) {
                                    q5 q5Var12 = (q5) sparseArray4.valueAt(i72);
                                    if (!q5Var12.X) {
                                        s5Var3.g(q5Var12);
                                        q5Var12.f11902d0.getClass();
                                        l3 l3Var2 = q5Var12.f11902d0;
                                        jy1 jy1Var2 = q5Var12.f11904e0;
                                        jy1Var2.getClass();
                                        l3Var2.b(jy1Var2);
                                    }
                                }
                                s5Var3.b();
                            }
                        }
                    } else if (s5Var3.U == 2) {
                        q5 q5Var13 = (q5) sparseArray4.get(s5Var3.f12623a0);
                        q5Var13.f11902d0.getClass();
                        if (s5Var3.f12633f0 > 0 && "A_OPUS".equals(q5Var13.f11899c)) {
                            bn0 bn0Var4 = s5Var3.f12651q;
                            byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(s5Var3.f12633f0).array();
                            bn0Var4.z(bArrArray.length, bArrArray);
                        }
                        int i73 = 0;
                        for (int i74 = 0; i74 < s5Var3.Y; i74++) {
                            i73 += s5Var3.Z[i74];
                        }
                        int i75 = 0;
                        while (i75 < s5Var3.Y) {
                            long j23 = s5Var3.V + ((long) ((q5Var13.f11907g * i75) / 1000));
                            int i76 = s5Var3.f12627c0;
                            if (i75 == 0) {
                                if (!s5Var3.f12631e0) {
                                    i76 |= 1;
                                }
                                i48 = i76;
                                i75 = 0;
                            } else {
                                i48 = i76;
                            }
                            int i77 = s5Var3.Z[i75];
                            int i78 = i73 - i77;
                            s5Var3.l(q5Var13, j23, i48, i77, i78);
                            i75++;
                            i73 = i78;
                        }
                        s5Var3.U = 0;
                    }
                    z2 = true;
                }
                z8 = 0;
                if (z2) {
                    jZzn = q2Var.zzn();
                    if (this.P) {
                        this.Q = jZzn;
                        e4Var.f3573a = this.O;
                        this.P = z8;
                        return 1;
                    }
                    if (this.R) {
                        j10 = this.Q;
                        if (j10 != -1) {
                            e4Var.f3573a = j10;
                            this.Q = -1L;
                            return 1;
                        }
                    }
                    jZzn2 = q2Var.zzn();
                    if (this.L) {
                        this.N = jZzn2;
                        e4Var.f3573a = this.M;
                        this.L = false;
                        return 1;
                    }
                    if (this.B) {
                        j = this.N;
                        if (j != -1) {
                            e4Var.f3573a = j;
                            this.N = -1L;
                            return 1;
                        }
                    }
                }
                if (!z2) {
                    i4 = 0;
                    while (true) {
                        sparseArray = this.f12624b;
                        if (i4 >= sparseArray.size()) {
                            return -1;
                        }
                        q5Var = (q5) sparseArray.valueAt(i4);
                        q5Var.f11902d0.getClass();
                        m3Var = q5Var.W;
                        if (m3Var != null) {
                            m3Var.c(q5Var.f11902d0, q5Var.f11911l);
                        }
                        i4++;
                    }
                } else {
                    i50 = 0;
                }
            }
        }
        return i50;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0154  */
    /* JADX WARN: Code duplicated, block: B:74:0x0173  */
    /* JADX WARN: Code duplicated, block: B:76:0x0181  */
    /* JADX WARN: Code duplicated, block: B:77:0x018c  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public final void g(q5 q5Var) {
        long j;
        char c10;
        long j10;
        long j11;
        long j12;
        d8 d8Var;
        p4 p4Var;
        d8 d8VarC;
        char c11 = 0;
        if (!q5Var.Y) {
            LongSparseArray longSparseArray = this.f12626c;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i4 = 0; i4 < longSparseArray.size(); i4++) {
                    n5 n5Var = (n5) longSparseArray.valueAt(i4);
                    long j13 = n5Var.f10775e;
                    if (j13 == 0 || j13 == q5Var.f11903e) {
                        long j14 = n5Var.f10772b;
                        String str = zr0.f15760a;
                        if (j14 != -9223372036854775807L && j14 != Long.MIN_VALUE) {
                            j14 /= 1000000;
                        }
                        long j15 = j14;
                        long j16 = n5Var.f10773c;
                        if (j16 != -9223372036854775807L && j16 != Long.MIN_VALUE) {
                            j16 /= 1000000;
                        }
                        arrayList.add(new n4(j15, j16, n5Var.f10774d, n5Var.f10776f != null ? new iz1(n5Var.f10777g, n5Var.f10776f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    jy1 jy1Var = q5Var.f11904e0;
                    jy1Var.getClass();
                    nx1 nx1Var = new nx1(jy1Var);
                    d8 d8Var2 = jy1Var.f9557l;
                    nx1Var.f11034k = d8Var2 != null ? d8Var2.c((m7[]) arrayList.toArray(new m4[0])) : new d8(arrayList);
                    q5Var.f11904e0 = new jy1(nx1Var);
                    q5Var.Y = true;
                }
            }
        }
        long j17 = this.f12658w;
        long j18 = this.f12655t;
        long j19 = this.f12654s;
        if (q5Var.f11905f != 2) {
            return;
        }
        List list = (List) this.E.get(q5Var.f11901d);
        if (q5Var.Z || list == null || list.isEmpty()) {
            return;
        }
        if (!list.isEmpty()) {
            j = -9223372036854775807L;
            int iMin = Math.min(list.size(), 20);
            int i10 = -1;
            double d10 = 0.0d;
            int i11 = 0;
            int i12 = -1;
            while (true) {
                if (i11 >= iMin) {
                    c10 = c11;
                    break;
                }
                o5 o5Var = (o5) list.get(i11);
                c10 = c11;
                long j20 = j17;
                long j21 = o5Var.f11180a;
                long j22 = o5Var.f11182c;
                long j23 = j18;
                long j24 = o5Var.f11181b;
                if (j21 > 10000000) {
                    break;
                }
                int i13 = i11 + 1;
                if (i11 < list.size() + i10) {
                    o5 o5Var2 = (o5) list.get(i13);
                    long j25 = o5Var2.f11181b + o5Var2.f11182c;
                    long j26 = j24 + j22;
                    j11 = o5Var2.f11180a - j21;
                    j12 = j25 - j26;
                } else {
                    long j27 = (j23 + j19) - (j24 + j22);
                    j11 = j20 - j21;
                    j12 = j27;
                }
                if (j11 > 0) {
                    double d11 = j12 / j11;
                    if (d11 > d10) {
                        d10 = d11;
                        i12 = i11;
                    } else {
                        i12 = i12;
                    }
                } else {
                    i12 = i12;
                }
                i11 = i13;
                c11 = c10;
                j17 = j20;
                j18 = j23;
                i10 = -1;
            }
            int i14 = i10;
            int i15 = i12;
            if (i15 != i14) {
                j10 = ((o5) list.get(i15)).f11180a;
            }
            if (j10 != j) {
                jy1 jy1Var2 = q5Var.f11904e0;
                jy1Var2.getClass();
                d8Var = jy1Var2.f9557l;
                p4Var = new p4(j10);
                if (d8Var == null) {
                    m7[] m7VarArr = new m7[1];
                    m7VarArr[c10] = p4Var;
                    d8VarC = new d8(m7VarArr);
                } else {
                    m7[] m7VarArr2 = new m7[1];
                    m7VarArr2[c10] = p4Var;
                    d8VarC = d8Var.c(m7VarArr2);
                }
                jy1 jy1Var3 = q5Var.f11904e0;
                jy1Var3.getClass();
                nx1 nx1Var2 = new nx1(jy1Var3);
                nx1Var2.f11034k = d8VarC;
                q5Var.f11904e0 = new jy1(nx1Var2);
                q5Var.Z = true;
            }
        }
        j = -9223372036854775807L;
        c10 = 0;
        j10 = j;
        if (j10 != j) {
            jy1 jy1Var4 = q5Var.f11904e0;
            jy1Var4.getClass();
            d8Var = jy1Var4.f9557l;
            p4Var = new p4(j10);
            if (d8Var == null) {
                m7[] m7VarArr3 = new m7[1];
                m7VarArr3[c10] = p4Var;
                d8VarC = new d8(m7VarArr3);
            } else {
                m7[] m7VarArr4 = new m7[1];
                m7VarArr4[c10] = p4Var;
                d8VarC = d8Var.c(m7VarArr4);
            }
            jy1 jy1Var5 = q5Var.f11904e0;
            jy1Var5.getClass();
            nx1 nx1Var3 = new nx1(jy1Var5);
            nx1Var3.f11034k = d8VarC;
            q5Var.f11904e0 = new jy1(nx1Var3);
            q5Var.Z = true;
        }
    }

    public final void h(int i4, long j) throws ra {
        boolean z2;
        if (i4 == 136) {
            z2 = j == 1;
            j(i4);
            this.A.f11898b0 = z2;
            return;
        }
        if (i4 == 137) {
            i(i4);
            this.f12661z.f10775e = j;
            return;
        }
        if (i4 == 145) {
            i(i4);
            this.f12661z.f10772b = j;
            return;
        }
        if (i4 == 146) {
            i(i4);
            this.f12661z.f10773c = j;
            return;
        }
        if (i4 == 240) {
            if (this.B) {
                return;
            }
            k(i4);
            if (this.J == -1) {
                this.J = j;
                return;
            }
            return;
        }
        if (i4 == 241) {
            if (this.B) {
                return;
            }
            k(i4);
            if (this.I == -1) {
                this.I = j;
                return;
            }
            return;
        }
        if (i4 == 20529) {
            if (j == 0) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 35);
            sb2.append("ContentEncodingOrder ");
            sb2.append(j);
            sb2.append(" not supported");
            throw ra.a(null, sb2.toString());
        }
        if (i4 == 20530) {
            if (j == 1) {
                return;
            }
            StringBuilder sb3 = new StringBuilder(String.valueOf(j).length() + 35);
            sb3.append("ContentEncodingScope ");
            sb3.append(j);
            sb3.append(" not supported");
            throw ra.a(null, sb3.toString());
        }
        if (i4 == 29636) {
            i(i4);
            this.f12661z.f10771a = j;
            return;
        }
        if (i4 == 29637) {
            j(i4);
            this.A.f11903e = j;
            return;
        }
        switch (i4) {
            case 131:
                int i10 = (int) j;
                if (i10 == 1) {
                    j(i4);
                    this.A.f11905f = 2;
                    return;
                }
                if (i10 == 2) {
                    j(i4);
                    this.A.f11905f = 1;
                    return;
                } else if (i10 == 17) {
                    j(i4);
                    this.A.f11905f = 3;
                    return;
                } else if (i10 != 33) {
                    j(i4);
                    this.A.f11905f = -1;
                    return;
                } else {
                    j(i4);
                    this.A.f11905f = 5;
                    return;
                }
            case 152:
                z2 = j == 1;
                i(i4);
                this.f12661z.f10774d = z2;
                return;
            case 155:
                this.W = a(j);
                return;
            case 159:
                j(i4);
                this.A.Q = (int) j;
                return;
            case 176:
                j(i4);
                this.A.f11914o = (int) j;
                return;
            case 179:
                if (this.B) {
                    return;
                }
                k(i4);
                this.G = a(j);
                return;
            case 186:
                j(i4);
                this.A.f11915p = (int) j;
                return;
            case 215:
                j(i4);
                this.A.f11901d = (int) j;
                return;
            case 231:
                this.S = a(j);
                return;
            case 238:
                this.f12629d0 = (int) j;
                return;
            case 247:
                if (this.B) {
                    return;
                }
                k(i4);
                this.H = (int) j;
                return;
            case 251:
                this.f12631e0 = true;
                return;
            case 16871:
                j(i4);
                this.A.f11909i = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                StringBuilder sb4 = new StringBuilder(String.valueOf(j).length() + 30);
                sb4.append("ContentCompAlgo ");
                sb4.append(j);
                sb4.append(" not supported");
                throw ra.a(null, sb4.toString());
            case 17029:
                if (j < 1 || j > 2) {
                    StringBuilder sb5 = new StringBuilder(String.valueOf(j).length() + 33);
                    sb5.append("DocTypeReadVersion ");
                    sb5.append(j);
                    sb5.append(" not supported");
                    throw ra.a(null, sb5.toString());
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                StringBuilder sb6 = new StringBuilder(String.valueOf(j).length() + 30);
                sb6.append("EBMLReadVersion ");
                sb6.append(j);
                sb6.append(" not supported");
                throw ra.a(null, sb6.toString());
            case 18401:
                if (j == 5) {
                    return;
                }
                StringBuilder sb7 = new StringBuilder(String.valueOf(j).length() + 29);
                sb7.append("ContentEncAlgo ");
                sb7.append(j);
                sb7.append(" not supported");
                throw ra.a(null, sb7.toString());
            case 18408:
                if (j == 1) {
                    return;
                }
                StringBuilder sb8 = new StringBuilder(String.valueOf(j).length() + 36);
                sb8.append("AESSettingsCipherMode ");
                sb8.append(j);
                sb8.append(" not supported");
                throw ra.a(null, sb8.toString());
            case 21420:
                this.D = j + this.f12655t;
                return;
            case 21432:
                int i11 = (int) j;
                j(i4);
                if (i11 == 0) {
                    this.A.f11925z = 0;
                    return;
                }
                if (i11 == 1) {
                    this.A.f11925z = 2;
                    return;
                } else if (i11 == 3) {
                    this.A.f11925z = 1;
                    return;
                } else {
                    if (i11 != 15) {
                        return;
                    }
                    this.A.f11925z = 3;
                    return;
                }
            case 21680:
                j(i4);
                this.A.f11917r = (int) j;
                return;
            case 21682:
                j(i4);
                this.A.f11919t = (int) j;
                return;
            case 21690:
                j(i4);
                this.A.f11918s = (int) j;
                return;
            case 21930:
                z2 = j == 1;
                j(i4);
                this.A.f11896a0 = z2;
                return;
            case 21938:
                j(i4);
                this.A.f11916q = (int) j;
                return;
            case 21998:
                j(i4);
                this.A.f11908h = (int) j;
                return;
            case 22186:
                j(i4);
                this.A.U = j;
                return;
            case 22203:
                j(i4);
                this.A.V = j;
                return;
            case 25188:
                j(i4);
                this.A.R = (int) j;
                return;
            case 30114:
                this.f12633f0 = j;
                return;
            case 30321:
                int i12 = (int) j;
                j(i4);
                if (i12 == 0) {
                    this.A.f11920u = 0;
                    return;
                }
                if (i12 == 1) {
                    this.A.f11920u = 1;
                    return;
                } else if (i12 == 2) {
                    this.A.f11920u = 2;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.A.f11920u = 3;
                    return;
                }
            case 2352003:
                j(i4);
                this.A.f11907g = (int) j;
                return;
            case 2807729:
                this.f12656u = j;
                return;
            default:
                switch (i4) {
                    case 21945:
                        int i13 = (int) j;
                        j(i4);
                        if (i13 == 1) {
                            this.A.C = 2;
                            return;
                        } else {
                            if (i13 != 2) {
                                return;
                            }
                            this.A.C = 1;
                            return;
                        }
                    case 21946:
                        j(i4);
                        int iC = bm1.c((int) j);
                        if (iC != -1) {
                            this.A.B = iC;
                            return;
                        }
                        return;
                    case 21947:
                        j(i4);
                        int iB = bm1.b((int) j);
                        if (iB != -1) {
                            this.A.A = iB;
                            return;
                        }
                        return;
                    case 21948:
                        j(i4);
                        this.A.D = (int) j;
                        return;
                    case 21949:
                        j(i4);
                        this.A.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public final void i(int i4) throws ra {
        if (this.f12661z != null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 35);
        sb2.append("Element ");
        sb2.append(i4);
        sb2.append(" must be in an EditionEntry");
        throw ra.a(null, sb2.toString());
    }

    public final void j(int i4) throws ra {
        if (this.A != null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 32);
        sb2.append("Element ");
        sb2.append(i4);
        sb2.append(" must be in a TrackEntry");
        throw ra.a(null, sb2.toString());
    }

    public final void k(int i4) throws ra {
        if (this.F) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 26);
        sb2.append("Element ");
        sb2.append(i4);
        sb2.append(" must be in a Cues");
        throw ra.a(null, sb2.toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b6 A[LOOP:0: B:36:0x00a8->B:41:0x00b6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008f, code lost:
    
        if (r2.equals("S_TEXT/SSA") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0096, code lost:
    
        if (r2.equals("S_TEXT/ASS") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0098, code lost:
    
        r2 = q("%01d:%02d:%02d:%02d", r11, 10000);
        r3 = 21;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(com.google.android.gms.internal.ads.q5 r18, long r19, int r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.s5.l(com.google.android.gms.internal.ads.q5, long, int, int, int):void");
    }

    public final void m(q2 q2Var, int i4) {
        bn0 bn0Var = this.j;
        if (bn0Var.f6619c >= i4) {
            return;
        }
        byte[] bArr = bn0Var.f6617a;
        if (bArr.length < i4) {
            int length = bArr.length;
            bn0Var.A(Math.max(length + length, i4));
        }
        byte[] bArr2 = bn0Var.f6617a;
        int i10 = bn0Var.f6619c;
        q2Var.d(bArr2, i10, i4 - i10);
        bn0Var.C(i4);
    }

    public final int n(q2 q2Var, q5 q5Var, int i4, boolean z2) throws ra {
        int iD;
        int iD2;
        int i10;
        String str = q5Var.f11899c;
        if ("S_TEXT/UTF8".equals(str)) {
            p(q2Var, f12616r0, i4);
            int i11 = this.h0;
            o();
            return i11;
        }
        if ("S_TEXT/ASS".equals(str) || "S_TEXT/SSA".equals(str)) {
            p(q2Var, f12618t0, i4);
            int i12 = this.h0;
            o();
            return i12;
        }
        if ("S_TEXT/WEBVTT".equals(str)) {
            p(q2Var, f12619u0, i4);
            int i13 = this.h0;
            o();
            return i13;
        }
        if (q5Var.X) {
            jy1 jy1Var = q5Var.f11904e0;
            jy1Var.getClass();
            jy1 jy1VarO = yv0.O(q2Var, i4, jy1Var);
            q5Var.f11904e0 = jy1VarO;
            q5Var.f11902d0.b(jy1VarO);
            q5Var.X = false;
            b();
        }
        l3 l3Var = q5Var.f11902d0;
        boolean z8 = this.f12638j0;
        bn0 bn0Var = this.f12643m;
        if (!z8) {
            boolean z10 = q5Var.j;
            bn0 bn0Var2 = this.j;
            if (z10) {
                this.f12627c0 &= -1073741825;
                if (!this.f12640k0) {
                    q2Var.d(bn0Var2.f6617a, 0, 1);
                    this.g0++;
                    byte b10 = bn0Var2.f6617a[0];
                    if ((b10 & 128) == 128) {
                        throw ra.a(null, "Extension bit is set in signal byte");
                    }
                    this.f12646n0 = b10;
                    this.f12640k0 = true;
                }
                byte b11 = this.f12646n0;
                if ((b11 & 1) == 1) {
                    int i14 = b11 & 2;
                    this.f12627c0 |= 1073741824;
                    if (!this.f12648o0) {
                        bn0 bn0Var3 = this.f12647o;
                        q2Var.d(bn0Var3.f6617a, 0, 8);
                        this.g0 += 8;
                        this.f12648o0 = true;
                        bn0Var2.f6617a[0] = (byte) ((i14 != 2 ? 0 : 128) | 8);
                        bn0Var2.E(0);
                        l3Var.f(bn0Var2, 1, 1);
                        this.h0++;
                        bn0Var3.E(0);
                        l3Var.f(bn0Var3, 8, 1);
                        this.h0 += 8;
                    }
                    if (i14 == 2) {
                        if (!this.f12642l0) {
                            q2Var.d(bn0Var2.f6617a, 0, 1);
                            this.g0++;
                            bn0Var2.E(0);
                            this.f12644m0 = bn0Var2.K();
                            this.f12642l0 = true;
                        }
                        int i15 = this.f12644m0 * 4;
                        bn0Var2.y(i15);
                        q2Var.d(bn0Var2.f6617a, 0, i15);
                        this.g0 += i15;
                        int i16 = (this.f12644m0 >> 1) + 1;
                        int i17 = (i16 * 6) + 2;
                        ByteBuffer byteBuffer = this.f12653r;
                        if (byteBuffer == null || byteBuffer.capacity() < i17) {
                            this.f12653r = ByteBuffer.allocate(i17);
                        }
                        this.f12653r.position(0);
                        this.f12653r.putShort((short) i16);
                        int i18 = 0;
                        int i19 = 0;
                        while (true) {
                            i10 = this.f12644m0;
                            if (i18 >= i10) {
                                break;
                            }
                            int iH = bn0Var2.h();
                            int i20 = iH - i19;
                            if (i18 % 2 == 0) {
                                this.f12653r.putShort((short) i20);
                            } else {
                                this.f12653r.putInt(i20);
                            }
                            i18++;
                            i19 = iH;
                        }
                        int i21 = (i4 - this.g0) - i19;
                        if ((i10 & 1) == 1) {
                            this.f12653r.putInt(i21);
                        } else {
                            this.f12653r.putShort((short) i21);
                            this.f12653r.putInt(0);
                        }
                        byte[] bArrArray = this.f12653r.array();
                        bn0 bn0Var4 = this.f12649p;
                        bn0Var4.z(i17, bArrArray);
                        l3Var.f(bn0Var4, i17, 1);
                        this.h0 += i17;
                    }
                }
            } else {
                byte[] bArr = q5Var.f11910k;
                if (bArr != null) {
                    bn0Var.z(bArr.length, bArr);
                }
            }
            if (!"A_OPUS".equals(q5Var.f11899c) ? q5Var.f11908h > 0 : z2) {
                this.f12627c0 |= 268435456;
                this.f12651q.y(0);
                int i22 = (bn0Var.f6619c + i4) - this.g0;
                bn0Var2.y(4);
                byte[] bArr2 = bn0Var2.f6617a;
                bArr2[0] = (byte) ((i22 >> 24) & 255);
                bArr2[1] = (byte) ((i22 >> 16) & 255);
                bArr2[2] = (byte) ((i22 >> 8) & 255);
                bArr2[3] = (byte) (i22 & 255);
                l3Var.f(bn0Var2, 4, 2);
                this.h0 += 4;
            }
            this.f12638j0 = true;
        }
        int i23 = i4 + bn0Var.f6619c;
        String str2 = q5Var.f11899c;
        if (!"V_MPEG4/ISO/AVC".equals(str2) && !"V_MPEGH/ISO/HEVC".equals(str2)) {
            if (q5Var.W != null) {
                iz.N(bn0Var.f6619c == 0);
                q5Var.W.a(q2Var);
            }
            while (true) {
                int i24 = this.g0;
                if (i24 >= i23) {
                    break;
                }
                int i25 = i23 - i24;
                int iB = bn0Var.B();
                if (iB > 0) {
                    iD2 = Math.min(i25, iB);
                    l3Var.a(iD2, bn0Var);
                } else {
                    iD2 = l3Var.d(q2Var, i25, false);
                }
                this.g0 += iD2;
                this.h0 += iD2;
            }
        } else {
            bn0 bn0Var5 = this.f12636i;
            byte[] bArr3 = bn0Var5.f6617a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i26 = q5Var.f11906f0;
            int i27 = 4 - i26;
            while (this.g0 < i23) {
                int i28 = this.f12637i0;
                if (i28 == 0) {
                    int iMin = Math.min(i26, bn0Var.B());
                    q2Var.d(bArr3, i27 + iMin, i26 - iMin);
                    if (iMin > 0) {
                        bn0Var.H(bArr3, i27, iMin);
                    }
                    this.g0 += i26;
                    bn0Var5.E(0);
                    this.f12637i0 = bn0Var5.h();
                    bn0 bn0Var6 = this.f12635h;
                    bn0Var6.E(0);
                    l3Var.a(4, bn0Var6);
                    this.h0 += 4;
                } else {
                    int iB2 = bn0Var.B();
                    if (iB2 > 0) {
                        iD = Math.min(i28, iB2);
                        l3Var.a(iD, bn0Var);
                    } else {
                        iD = l3Var.d(q2Var, i28, false);
                    }
                    this.g0 += iD;
                    this.h0 += iD;
                    this.f12637i0 -= iD;
                }
            }
        }
        if ("A_VORBIS".equals(q5Var.f11899c)) {
            bn0 bn0Var7 = this.f12639k;
            bn0Var7.E(0);
            l3Var.a(4, bn0Var7);
            this.h0 += 4;
        }
        int i29 = this.h0;
        o();
        return i29;
    }

    public final void o() {
        this.g0 = 0;
        this.h0 = 0;
        this.f12637i0 = 0;
        this.f12638j0 = false;
        this.f12640k0 = false;
        this.f12642l0 = false;
        this.f12644m0 = 0;
        this.f12646n0 = (byte) 0;
        this.f12648o0 = false;
        this.f12643m.y(0);
    }

    public final void p(q2 q2Var, byte[] bArr, int i4) {
        int length = bArr.length;
        int i10 = length + i4;
        bn0 bn0Var = this.f12645n;
        byte[] bArr2 = bn0Var.f6617a;
        if (bArr2.length < i10) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i10 + i4);
            bn0Var.z(bArrCopyOf.length, bArrCopyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, length);
        }
        q2Var.d(bn0Var.f6617a, length, i4);
        bn0Var.E(0);
        bn0Var.C(i10);
    }

    public s5(m5 m5Var, int i4, p7 p7Var) {
        this.f12655t = -1L;
        this.f12656u = -9223372036854775807L;
        this.f12657v = -9223372036854775807L;
        this.f12658w = -9223372036854775807L;
        this.G = -9223372036854775807L;
        this.H = -1;
        this.I = -1L;
        this.J = -1L;
        this.K = -1;
        this.M = -1L;
        this.N = -1L;
        this.O = -1L;
        this.Q = -1L;
        this.S = -9223372036854775807L;
        this.f12652q0 = m5Var;
        m5Var.f10471d = new vf(this, 3);
        this.f12634g = p7Var;
        this.E = new SparseArray();
        this.f12628d = true;
        this.f12632f = (i4 & 2) == 0;
        this.f12630e = true;
        this.f12622a = new t5(0);
        this.f12626c = new LongSparseArray();
        this.f12624b = new SparseArray();
        this.j = new bn0(4);
        this.f12639k = new bn0(ByteBuffer.allocate(4).putInt(-1).array());
        this.f12641l = new bn0(4);
        this.f12635h = new bn0(iz.f9220q);
        this.f12636i = new bn0(4);
        this.f12643m = new bn0();
        this.f12645n = new bn0();
        this.f12647o = new bn0(8);
        this.f12649p = new bn0();
        this.f12651q = new bn0();
        this.Z = new int[1];
        this.f12660y = true;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
    }
}
