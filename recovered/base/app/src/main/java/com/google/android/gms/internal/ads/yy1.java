package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class yy1 implements vv1 {
    public boolean A0;
    public int B0;
    public bc1 C;
    public int C0;
    public int D;
    public int D0;
    public s02 E;
    public boolean E0;
    public jy1[] F;
    public boolean F0;
    public long G;
    public boolean G0;
    public long H;
    public long H0;
    public long I0;
    public boolean J;
    public boolean J0;
    public boolean K;
    public boolean K0;
    public boolean L0;
    public vz1 M;
    public eu1 M0;
    public xy1 N0;
    public q O;
    public long O0;
    public final Context P;
    public boolean P0;
    public final cv Q;
    public boolean Q0;
    public final qx1 R;
    public boolean R0;
    public final cu1 S;
    public long S0;
    public final cu1 T;
    public final du1 T0;
    public final cu1 U;
    public du1 U0;
    public final py1 V;
    public final x71 V0;
    public final MediaCodec.BufferInfo W;
    public final ArrayDeque X;
    public final t5 Y;
    public final AtomicInteger Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public jy1 f15440a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15441b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public jy1 f15442b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public sq0 f15444c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public zv1 f15445d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public sq0 f15446d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15447e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public xu1 f15448e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public qw1 f15449f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final long f15450f0;
    public float g0;
    public float h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public ry1 f15451i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public jy1 f15452j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public MediaFormat f15453k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f15454l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public float f15455m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public ArrayDeque f15456n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public wy1 f15457o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public uy1 f15458p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f15459q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f15460r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public long f15461s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public long f15462t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f15463u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f15464v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public ByteBuffer f15465w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f15466x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f15467y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f15468z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15439a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u50 f15443c = new u50(23);
    public long I = Long.MIN_VALUE;
    public oh L = oh.f11325a;
    public long N = -9223372036854775807L;

    public yy1(Context context, int i4, cv cvVar, qx1 qx1Var) {
        this.f15441b = i4;
        this.P = context.getApplicationContext();
        this.Q = cvVar;
        qx1Var.getClass();
        this.R = qx1Var;
        this.Z = new AtomicInteger();
        this.S = new cu1(0);
        this.T = new cu1(0);
        this.U = new cu1(2);
        py1 py1Var = new py1(2);
        py1Var.f11792k = 32;
        this.V = py1Var;
        this.W = new MediaCodec.BufferInfo();
        this.g0 = 1.0f;
        this.h0 = 1.0f;
        this.f15450f0 = -9223372036854775807L;
        this.X = new ArrayDeque();
        this.N0 = xy1.f14665i;
        py1Var.k(0);
        py1Var.f7010e.order(ByteOrder.nativeOrder());
        t5 t5Var = new t5();
        t5Var.f13114c = f20.f7832a;
        t5Var.f13113b = 0;
        t5Var.f13112a = 2;
        this.Y = t5Var;
        this.f15455m0 = -1.0f;
        this.B0 = 0;
        this.f15463u0 = -1;
        this.f15464v0 = -1;
        this.f15462t0 = -9223372036854775807L;
        this.H0 = -9223372036854775807L;
        this.I0 = -9223372036854775807L;
        this.O0 = -9223372036854775807L;
        this.f15461s0 = -9223372036854775807L;
        this.C0 = 0;
        this.D0 = 0;
        this.M0 = new eu1();
        this.R0 = false;
        this.S0 = 0L;
        int i10 = b71.f6498c;
        this.V0 = x71.F;
        du1 du1Var = du1.f7400b;
        this.T0 = du1Var;
        this.U0 = du1Var;
    }

    public static boolean H(int i4, boolean z2) {
        int i10 = i4 & 7;
        if (i10 != 4) {
            return z2 && i10 == 3;
        }
        return true;
    }

    public int C(cu1 cu1Var) {
        return 0;
    }

    public boolean D(cu1 cu1Var) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:107:0x01da A[Catch: IllegalStateException -> 0x00b0, CryptoException -> 0x00b3, TryCatch #2 {IllegalStateException -> 0x00b0, blocks: (B:125:0x0218, B:480:0x0738, B:44:0x00ad, B:50:0x00b7, B:52:0x00bb, B:55:0x00ca, B:58:0x00da, B:59:0x00e9, B:63:0x00f6, B:65:0x00fc, B:115:0x0200, B:117:0x0206, B:118:0x0209, B:120:0x020f, B:122:0x0213, B:68:0x010c, B:70:0x0113, B:71:0x0121, B:73:0x0131, B:77:0x0140, B:78:0x0149, B:81:0x014f, B:83:0x0153, B:85:0x015d, B:87:0x0167, B:88:0x018f, B:89:0x0197, B:90:0x0198, B:92:0x019f, B:94:0x01a7, B:96:0x01af, B:97:0x01b6, B:102:0x01c7, B:104:0x01d3, B:109:0x01ea, B:113:0x01f5, B:107:0x01da, B:114:0x01f8, B:127:0x0227, B:142:0x0260, B:144:0x0266, B:146:0x0270, B:149:0x0278, B:150:0x0283, B:152:0x028c, B:154:0x0298, B:163:0x02ab, B:165:0x02b1, B:166:0x02b5, B:167:0x02cb, B:168:0x02d3, B:169:0x02df, B:170:0x02eb, B:171:0x02f7, B:173:0x0304, B:174:0x0309, B:175:0x0317, B:176:0x0318, B:178:0x031c, B:180:0x0320, B:182:0x0324, B:183:0x0327, B:185:0x032d, B:187:0x033d, B:479:0x0735), top: B:508:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x01f1 A[LOOP:1: B:59:0x00e9->B:112:0x01f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x0206 A[Catch: IllegalStateException -> 0x00b0, CryptoException -> 0x00b3, TryCatch #2 {IllegalStateException -> 0x00b0, blocks: (B:125:0x0218, B:480:0x0738, B:44:0x00ad, B:50:0x00b7, B:52:0x00bb, B:55:0x00ca, B:58:0x00da, B:59:0x00e9, B:63:0x00f6, B:65:0x00fc, B:115:0x0200, B:117:0x0206, B:118:0x0209, B:120:0x020f, B:122:0x0213, B:68:0x010c, B:70:0x0113, B:71:0x0121, B:73:0x0131, B:77:0x0140, B:78:0x0149, B:81:0x014f, B:83:0x0153, B:85:0x015d, B:87:0x0167, B:88:0x018f, B:89:0x0197, B:90:0x0198, B:92:0x019f, B:94:0x01a7, B:96:0x01af, B:97:0x01b6, B:102:0x01c7, B:104:0x01d3, B:109:0x01ea, B:113:0x01f5, B:107:0x01da, B:114:0x01f8, B:127:0x0227, B:142:0x0260, B:144:0x0266, B:146:0x0270, B:149:0x0278, B:150:0x0283, B:152:0x028c, B:154:0x0298, B:163:0x02ab, B:165:0x02b1, B:166:0x02b5, B:167:0x02cb, B:168:0x02d3, B:169:0x02df, B:170:0x02eb, B:171:0x02f7, B:173:0x0304, B:174:0x0309, B:175:0x0317, B:176:0x0318, B:178:0x031c, B:180:0x0320, B:182:0x0324, B:183:0x0327, B:185:0x032d, B:187:0x033d, B:479:0x0735), top: B:508:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:244:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:282:0x0473 A[Catch: CryptoException -> 0x0011, IllegalStateException -> 0x0088, TRY_LEAVE, TryCatch #1 {CryptoException -> 0x0011, blocks: (B:3:0x0005, B:5:0x0009, B:11:0x0015, B:13:0x001a, B:16:0x0022, B:19:0x0034, B:20:0x0039, B:23:0x0048, B:25:0x0069, B:27:0x007e, B:35:0x0096, B:38:0x009b, B:39:0x009e, B:42:0x00a5, B:33:0x0090, B:282:0x0473, B:292:0x0498, B:294:0x04a2, B:296:0x04ad, B:298:0x04b2, B:301:0x04b9, B:303:0x04bd, B:305:0x04c5, B:308:0x04d3, B:311:0x04d8, B:313:0x04dc, B:317:0x04f1, B:319:0x04f4, B:322:0x04f9, B:324:0x04fd, B:326:0x0505, B:328:0x0513, B:329:0x0519, B:330:0x051a, B:331:0x051d, B:332:0x051e, B:334:0x0522, B:335:0x052c, B:336:0x0536, B:339:0x053f, B:341:0x0545, B:343:0x0552, B:345:0x0557, B:344:0x0555, B:348:0x055f, B:350:0x0563, B:351:0x0568, B:353:0x0572, B:355:0x0578, B:357:0x0585, B:359:0x058a, B:361:0x0591, B:362:0x0596, B:364:0x059c, B:365:0x05a1, B:367:0x05a5, B:358:0x0588, B:369:0x05b6, B:371:0x05ba, B:373:0x05c0, B:375:0x05ce, B:377:0x05d1, B:379:0x05d9, B:381:0x05df, B:382:0x05e4, B:192:0x034f, B:194:0x0358, B:196:0x035d, B:200:0x0366, B:202:0x0370, B:203:0x037f, B:205:0x038d, B:207:0x0391, B:209:0x0395, B:211:0x03a1, B:217:0x03ac, B:219:0x03b0, B:238:0x03dd, B:240:0x03e3, B:245:0x03f3, B:247:0x03f7, B:253:0x0407, B:257:0x040f, B:263:0x041b, B:265:0x042a, B:268:0x0442, B:273:0x0452, B:276:0x0458, B:277:0x0463, B:279:0x046b, B:213:0x03a4, B:215:0x03a8), top: B:507:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:286:0x0483  */
    /* JADX WARN: Code duplicated, block: B:287:0x0485  */
    /* JADX WARN: Code duplicated, block: B:290:0x0489 A[LOOP:2: B:130:0x0241->B:290:0x0489, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:425:0x0665 A[Catch: CryptoException -> 0x0603, IllegalStateException -> 0x06dc, TryCatch #8 {IllegalStateException -> 0x06dc, blocks: (B:401:0x0611, B:416:0x0646, B:428:0x066d, B:431:0x067b, B:437:0x0695, B:423:0x0657, B:425:0x0665, B:427:0x066a, B:426:0x0668, B:415:0x063e), top: B:515:0x0611 }] */
    /* JADX WARN: Code duplicated, block: B:426:0x0668 A[Catch: CryptoException -> 0x0603, IllegalStateException -> 0x06dc, TryCatch #8 {IllegalStateException -> 0x06dc, blocks: (B:401:0x0611, B:416:0x0646, B:428:0x066d, B:431:0x067b, B:437:0x0695, B:423:0x0657, B:425:0x0665, B:427:0x066a, B:426:0x0668, B:415:0x063e), top: B:515:0x0611 }] */
    /* JADX WARN: Code duplicated, block: B:430:0x0678 A[Catch: CryptoException -> 0x0603, IllegalStateException -> 0x0632, TRY_ENTER, TRY_LEAVE, TryCatch #3 {IllegalStateException -> 0x0632, blocks: (B:406:0x0629, B:419:0x064e, B:430:0x0678, B:433:0x067f, B:435:0x0685, B:436:0x068f, B:441:0x06a3), top: B:509:0x0629 }] */
    /* JADX WARN: Code duplicated, block: B:433:0x067f A[Catch: CryptoException -> 0x0603, IllegalStateException -> 0x0632, TRY_ENTER, TryCatch #3 {IllegalStateException -> 0x0632, blocks: (B:406:0x0629, B:419:0x064e, B:430:0x0678, B:433:0x067f, B:435:0x0685, B:436:0x068f, B:441:0x06a3), top: B:509:0x0629 }] */
    /* JADX WARN: Code duplicated, block: B:435:0x0685 A[Catch: CryptoException -> 0x0603, IllegalStateException -> 0x0632, TryCatch #3 {IllegalStateException -> 0x0632, blocks: (B:406:0x0629, B:419:0x064e, B:430:0x0678, B:433:0x067f, B:435:0x0685, B:436:0x068f, B:441:0x06a3), top: B:509:0x0629 }] */
    /* JADX WARN: Code duplicated, block: B:440:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:445:0x06af  */
    /* JADX WARN: Code duplicated, block: B:448:0x06bf A[Catch: CryptoException -> 0x00b3, IllegalStateException -> 0x06d8, TryCatch #6 {IllegalStateException -> 0x06d8, blocks: (B:129:0x0231, B:130:0x0241, B:132:0x0245, B:461:0x06f5, B:470:0x0713, B:449:0x06c6, B:446:0x06b9, B:448:0x06bf, B:452:0x06db, B:458:0x06e3, B:469:0x0712, B:472:0x0719, B:232:0x03cf, B:474:0x071d, B:476:0x071f, B:477:0x0720), top: B:513:0x022f }] */
    /* JADX WARN: Code duplicated, block: B:461:0x06f5 A[Catch: CryptoException -> 0x00b3, IllegalStateException -> 0x06d8, TryCatch #6 {IllegalStateException -> 0x06d8, blocks: (B:129:0x0231, B:130:0x0241, B:132:0x0245, B:461:0x06f5, B:470:0x0713, B:449:0x06c6, B:446:0x06b9, B:448:0x06bf, B:452:0x06db, B:458:0x06e3, B:469:0x0712, B:472:0x0719, B:232:0x03cf, B:474:0x071d, B:476:0x071f, B:477:0x0720), top: B:513:0x022f }] */
    /* JADX WARN: Code duplicated, block: B:463:0x0704  */
    /* JADX WARN: Code duplicated, block: B:464:0x0705  */
    /* JADX WARN: Code duplicated, block: B:465:0x0707  */
    /* JADX WARN: Code duplicated, block: B:467:0x070a A[LOOP:3: B:292:0x0498->B:467:0x070a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:485:0x0743  */
    /* JADX WARN: Code duplicated, block: B:487:0x074a  */
    /* JADX WARN: Code duplicated, block: B:491:0x075d  */
    /* JADX WARN: Code duplicated, block: B:494:0x0768  */
    /* JADX WARN: Code duplicated, block: B:496:0x076b  */
    /* JADX WARN: Code duplicated, block: B:499:0x077a  */
    /* JADX WARN: Code duplicated, block: B:500:0x077d  */
    /* JADX WARN: Code duplicated, block: B:535:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:541:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:542:0x01f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:543:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:544:0x01f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:545:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:549:0x0498 A[EDGE_INSN: B:549:0x0498->B:569:? BREAK  A[LOOP:2: B:130:0x0241->B:290:0x0489], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:567:0x06db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:568:0x0713 A[EDGE_INSN: B:568:0x0713->B:470:0x0713 BREAK  A[LOOP:3: B:292:0x0498->B:467:0x070a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00da A[Catch: IllegalStateException -> 0x00b0, CryptoException -> 0x00b3, TryCatch #2 {IllegalStateException -> 0x00b0, blocks: (B:125:0x0218, B:480:0x0738, B:44:0x00ad, B:50:0x00b7, B:52:0x00bb, B:55:0x00ca, B:58:0x00da, B:59:0x00e9, B:63:0x00f6, B:65:0x00fc, B:115:0x0200, B:117:0x0206, B:118:0x0209, B:120:0x020f, B:122:0x0213, B:68:0x010c, B:70:0x0113, B:71:0x0121, B:73:0x0131, B:77:0x0140, B:78:0x0149, B:81:0x014f, B:83:0x0153, B:85:0x015d, B:87:0x0167, B:88:0x018f, B:89:0x0197, B:90:0x0198, B:92:0x019f, B:94:0x01a7, B:96:0x01af, B:97:0x01b6, B:102:0x01c7, B:104:0x01d3, B:109:0x01ea, B:113:0x01f5, B:107:0x01da, B:114:0x01f8, B:127:0x0227, B:142:0x0260, B:144:0x0266, B:146:0x0270, B:149:0x0278, B:150:0x0283, B:152:0x028c, B:154:0x0298, B:163:0x02ab, B:165:0x02b1, B:166:0x02b5, B:167:0x02cb, B:168:0x02d3, B:169:0x02df, B:170:0x02eb, B:171:0x02f7, B:173:0x0304, B:174:0x0309, B:175:0x0317, B:176:0x0318, B:178:0x031c, B:180:0x0320, B:182:0x0324, B:183:0x0327, B:185:0x032d, B:187:0x033d, B:479:0x0735), top: B:508:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fc A[Catch: IllegalStateException -> 0x00b0, CryptoException -> 0x00b3, TryCatch #2 {IllegalStateException -> 0x00b0, blocks: (B:125:0x0218, B:480:0x0738, B:44:0x00ad, B:50:0x00b7, B:52:0x00bb, B:55:0x00ca, B:58:0x00da, B:59:0x00e9, B:63:0x00f6, B:65:0x00fc, B:115:0x0200, B:117:0x0206, B:118:0x0209, B:120:0x020f, B:122:0x0213, B:68:0x010c, B:70:0x0113, B:71:0x0121, B:73:0x0131, B:77:0x0140, B:78:0x0149, B:81:0x014f, B:83:0x0153, B:85:0x015d, B:87:0x0167, B:88:0x018f, B:89:0x0197, B:90:0x0198, B:92:0x019f, B:94:0x01a7, B:96:0x01af, B:97:0x01b6, B:102:0x01c7, B:104:0x01d3, B:109:0x01ea, B:113:0x01f5, B:107:0x01da, B:114:0x01f8, B:127:0x0227, B:142:0x0260, B:144:0x0266, B:146:0x0270, B:149:0x0278, B:150:0x0283, B:152:0x028c, B:154:0x0298, B:163:0x02ab, B:165:0x02b1, B:166:0x02b5, B:167:0x02cb, B:168:0x02d3, B:169:0x02df, B:170:0x02eb, B:171:0x02f7, B:173:0x0304, B:174:0x0309, B:175:0x0317, B:176:0x0318, B:178:0x031c, B:180:0x0320, B:182:0x0324, B:183:0x0327, B:185:0x032d, B:187:0x033d, B:479:0x0735), top: B:508:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x010c A[Catch: IllegalStateException -> 0x00b0, CryptoException -> 0x00b3, TryCatch #2 {IllegalStateException -> 0x00b0, blocks: (B:125:0x0218, B:480:0x0738, B:44:0x00ad, B:50:0x00b7, B:52:0x00bb, B:55:0x00ca, B:58:0x00da, B:59:0x00e9, B:63:0x00f6, B:65:0x00fc, B:115:0x0200, B:117:0x0206, B:118:0x0209, B:120:0x020f, B:122:0x0213, B:68:0x010c, B:70:0x0113, B:71:0x0121, B:73:0x0131, B:77:0x0140, B:78:0x0149, B:81:0x014f, B:83:0x0153, B:85:0x015d, B:87:0x0167, B:88:0x018f, B:89:0x0197, B:90:0x0198, B:92:0x019f, B:94:0x01a7, B:96:0x01af, B:97:0x01b6, B:102:0x01c7, B:104:0x01d3, B:109:0x01ea, B:113:0x01f5, B:107:0x01da, B:114:0x01f8, B:127:0x0227, B:142:0x0260, B:144:0x0266, B:146:0x0270, B:149:0x0278, B:150:0x0283, B:152:0x028c, B:154:0x0298, B:163:0x02ab, B:165:0x02b1, B:166:0x02b5, B:167:0x02cb, B:168:0x02d3, B:169:0x02df, B:170:0x02eb, B:171:0x02f7, B:173:0x0304, B:174:0x0309, B:175:0x0317, B:176:0x0318, B:178:0x031c, B:180:0x0320, B:182:0x0324, B:183:0x0327, B:185:0x032d, B:187:0x033d, B:479:0x0735), top: B:508:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0121 A[Catch: IllegalStateException -> 0x00b0, CryptoException -> 0x00b3, TryCatch #2 {IllegalStateException -> 0x00b0, blocks: (B:125:0x0218, B:480:0x0738, B:44:0x00ad, B:50:0x00b7, B:52:0x00bb, B:55:0x00ca, B:58:0x00da, B:59:0x00e9, B:63:0x00f6, B:65:0x00fc, B:115:0x0200, B:117:0x0206, B:118:0x0209, B:120:0x020f, B:122:0x0213, B:68:0x010c, B:70:0x0113, B:71:0x0121, B:73:0x0131, B:77:0x0140, B:78:0x0149, B:81:0x014f, B:83:0x0153, B:85:0x015d, B:87:0x0167, B:88:0x018f, B:89:0x0197, B:90:0x0198, B:92:0x019f, B:94:0x01a7, B:96:0x01af, B:97:0x01b6, B:102:0x01c7, B:104:0x01d3, B:109:0x01ea, B:113:0x01f5, B:107:0x01da, B:114:0x01f8, B:127:0x0227, B:142:0x0260, B:144:0x0266, B:146:0x0270, B:149:0x0278, B:150:0x0283, B:152:0x028c, B:154:0x0298, B:163:0x02ab, B:165:0x02b1, B:166:0x02b5, B:167:0x02cb, B:168:0x02d3, B:169:0x02df, B:170:0x02eb, B:171:0x02f7, B:173:0x0304, B:174:0x0309, B:175:0x0317, B:176:0x0318, B:178:0x031c, B:180:0x0320, B:182:0x0324, B:183:0x0327, B:185:0x032d, B:187:0x033d, B:479:0x0735), top: B:508:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0131 A[Catch: IllegalStateException -> 0x00b0, CryptoException -> 0x00b3, TryCatch #2 {IllegalStateException -> 0x00b0, blocks: (B:125:0x0218, B:480:0x0738, B:44:0x00ad, B:50:0x00b7, B:52:0x00bb, B:55:0x00ca, B:58:0x00da, B:59:0x00e9, B:63:0x00f6, B:65:0x00fc, B:115:0x0200, B:117:0x0206, B:118:0x0209, B:120:0x020f, B:122:0x0213, B:68:0x010c, B:70:0x0113, B:71:0x0121, B:73:0x0131, B:77:0x0140, B:78:0x0149, B:81:0x014f, B:83:0x0153, B:85:0x015d, B:87:0x0167, B:88:0x018f, B:89:0x0197, B:90:0x0198, B:92:0x019f, B:94:0x01a7, B:96:0x01af, B:97:0x01b6, B:102:0x01c7, B:104:0x01d3, B:109:0x01ea, B:113:0x01f5, B:107:0x01da, B:114:0x01f8, B:127:0x0227, B:142:0x0260, B:144:0x0266, B:146:0x0270, B:149:0x0278, B:150:0x0283, B:152:0x028c, B:154:0x0298, B:163:0x02ab, B:165:0x02b1, B:166:0x02b5, B:167:0x02cb, B:168:0x02d3, B:169:0x02df, B:170:0x02eb, B:171:0x02f7, B:173:0x0304, B:174:0x0309, B:175:0x0317, B:176:0x0318, B:178:0x031c, B:180:0x0320, B:182:0x0324, B:183:0x0327, B:185:0x032d, B:187:0x033d, B:479:0x0735), top: B:508:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x013b  */
    /* JADX WARN: Code duplicated, block: B:76:0x013c  */
    /* JADX WARN: Code duplicated, block: B:81:0x014f A[Catch: IllegalStateException -> 0x00b0, CryptoException -> 0x00b3, TRY_ENTER, TryCatch #2 {IllegalStateException -> 0x00b0, blocks: (B:125:0x0218, B:480:0x0738, B:44:0x00ad, B:50:0x00b7, B:52:0x00bb, B:55:0x00ca, B:58:0x00da, B:59:0x00e9, B:63:0x00f6, B:65:0x00fc, B:115:0x0200, B:117:0x0206, B:118:0x0209, B:120:0x020f, B:122:0x0213, B:68:0x010c, B:70:0x0113, B:71:0x0121, B:73:0x0131, B:77:0x0140, B:78:0x0149, B:81:0x014f, B:83:0x0153, B:85:0x015d, B:87:0x0167, B:88:0x018f, B:89:0x0197, B:90:0x0198, B:92:0x019f, B:94:0x01a7, B:96:0x01af, B:97:0x01b6, B:102:0x01c7, B:104:0x01d3, B:109:0x01ea, B:113:0x01f5, B:107:0x01da, B:114:0x01f8, B:127:0x0227, B:142:0x0260, B:144:0x0266, B:146:0x0270, B:149:0x0278, B:150:0x0283, B:152:0x028c, B:154:0x0298, B:163:0x02ab, B:165:0x02b1, B:166:0x02b5, B:167:0x02cb, B:168:0x02d3, B:169:0x02df, B:170:0x02eb, B:171:0x02f7, B:173:0x0304, B:174:0x0309, B:175:0x0317, B:176:0x0318, B:178:0x031c, B:180:0x0320, B:182:0x0324, B:183:0x0327, B:185:0x032d, B:187:0x033d, B:479:0x0735), top: B:508:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0153 A[Catch: IllegalStateException -> 0x00b0, CryptoException -> 0x00b3, TryCatch #2 {IllegalStateException -> 0x00b0, blocks: (B:125:0x0218, B:480:0x0738, B:44:0x00ad, B:50:0x00b7, B:52:0x00bb, B:55:0x00ca, B:58:0x00da, B:59:0x00e9, B:63:0x00f6, B:65:0x00fc, B:115:0x0200, B:117:0x0206, B:118:0x0209, B:120:0x020f, B:122:0x0213, B:68:0x010c, B:70:0x0113, B:71:0x0121, B:73:0x0131, B:77:0x0140, B:78:0x0149, B:81:0x014f, B:83:0x0153, B:85:0x015d, B:87:0x0167, B:88:0x018f, B:89:0x0197, B:90:0x0198, B:92:0x019f, B:94:0x01a7, B:96:0x01af, B:97:0x01b6, B:102:0x01c7, B:104:0x01d3, B:109:0x01ea, B:113:0x01f5, B:107:0x01da, B:114:0x01f8, B:127:0x0227, B:142:0x0260, B:144:0x0266, B:146:0x0270, B:149:0x0278, B:150:0x0283, B:152:0x028c, B:154:0x0298, B:163:0x02ab, B:165:0x02b1, B:166:0x02b5, B:167:0x02cb, B:168:0x02d3, B:169:0x02df, B:170:0x02eb, B:171:0x02f7, B:173:0x0304, B:174:0x0309, B:175:0x0317, B:176:0x0318, B:178:0x031c, B:180:0x0320, B:182:0x0324, B:183:0x0327, B:185:0x032d, B:187:0x033d, B:479:0x0735), top: B:508:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x015d A[Catch: IllegalStateException -> 0x00b0, CryptoException -> 0x00b3, TryCatch #2 {IllegalStateException -> 0x00b0, blocks: (B:125:0x0218, B:480:0x0738, B:44:0x00ad, B:50:0x00b7, B:52:0x00bb, B:55:0x00ca, B:58:0x00da, B:59:0x00e9, B:63:0x00f6, B:65:0x00fc, B:115:0x0200, B:117:0x0206, B:118:0x0209, B:120:0x020f, B:122:0x0213, B:68:0x010c, B:70:0x0113, B:71:0x0121, B:73:0x0131, B:77:0x0140, B:78:0x0149, B:81:0x014f, B:83:0x0153, B:85:0x015d, B:87:0x0167, B:88:0x018f, B:89:0x0197, B:90:0x0198, B:92:0x019f, B:94:0x01a7, B:96:0x01af, B:97:0x01b6, B:102:0x01c7, B:104:0x01d3, B:109:0x01ea, B:113:0x01f5, B:107:0x01da, B:114:0x01f8, B:127:0x0227, B:142:0x0260, B:144:0x0266, B:146:0x0270, B:149:0x0278, B:150:0x0283, B:152:0x028c, B:154:0x0298, B:163:0x02ab, B:165:0x02b1, B:166:0x02b5, B:167:0x02cb, B:168:0x02d3, B:169:0x02df, B:170:0x02eb, B:171:0x02f7, B:173:0x0304, B:174:0x0309, B:175:0x0317, B:176:0x0318, B:178:0x031c, B:180:0x0320, B:182:0x0324, B:183:0x0327, B:185:0x032d, B:187:0x033d, B:479:0x0735), top: B:508:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x019f A[Catch: IllegalStateException -> 0x00b0, CryptoException -> 0x00b3, TryCatch #2 {IllegalStateException -> 0x00b0, blocks: (B:125:0x0218, B:480:0x0738, B:44:0x00ad, B:50:0x00b7, B:52:0x00bb, B:55:0x00ca, B:58:0x00da, B:59:0x00e9, B:63:0x00f6, B:65:0x00fc, B:115:0x0200, B:117:0x0206, B:118:0x0209, B:120:0x020f, B:122:0x0213, B:68:0x010c, B:70:0x0113, B:71:0x0121, B:73:0x0131, B:77:0x0140, B:78:0x0149, B:81:0x014f, B:83:0x0153, B:85:0x015d, B:87:0x0167, B:88:0x018f, B:89:0x0197, B:90:0x0198, B:92:0x019f, B:94:0x01a7, B:96:0x01af, B:97:0x01b6, B:102:0x01c7, B:104:0x01d3, B:109:0x01ea, B:113:0x01f5, B:107:0x01da, B:114:0x01f8, B:127:0x0227, B:142:0x0260, B:144:0x0266, B:146:0x0270, B:149:0x0278, B:150:0x0283, B:152:0x028c, B:154:0x0298, B:163:0x02ab, B:165:0x02b1, B:166:0x02b5, B:167:0x02cb, B:168:0x02d3, B:169:0x02df, B:170:0x02eb, B:171:0x02f7, B:173:0x0304, B:174:0x0309, B:175:0x0317, B:176:0x0318, B:178:0x031c, B:180:0x0320, B:182:0x0324, B:183:0x0327, B:185:0x032d, B:187:0x033d, B:479:0x0735), top: B:508:0x0032 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v33, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.lang.Object, java.lang.Throwable, java.nio.ByteBuffer] */
    /* JADX WARN: Type inference failed for: r28v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v60, types: [android.media.MediaFormat, java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r35v0, types: [com.google.android.gms.internal.ads.yy1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r4v73 */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Type inference failed for: r4v75 */
    /* JADX WARN: Type inference failed for: r4v76 */
    public void E(long j, long j10) {
        boolean z2;
        ?? r7;
        boolean z8;
        ?? r10;
        ty1 ty1VarZ;
        int i4;
        StackTraceElement[] stackTrace;
        boolean z10;
        boolean z11;
        ?? r15;
        cu1 cu1Var;
        u50 u50Var;
        int i10;
        long j11;
        cu1 cu1Var2;
        u50 u50Var2;
        boolean z12;
        boolean z13;
        long j12;
        int iC;
        long j13;
        int i11;
        ByteBuffer byteBuffer;
        long j14;
        boolean z14;
        ?? r16;
        xy1 xy1Var;
        boolean z15;
        u50 u50Var3;
        cu1 cu1Var3;
        ?? r11;
        ?? r12;
        u50 u50Var4;
        int iL;
        int i12;
        char c10;
        jy1 jy1Var;
        long j15;
        jy1 jy1Var2;
        x71 x71Var = this.V0;
        boolean z16 = true;
        try {
            try {
                if (this.K0) {
                    a0();
                    return;
                }
                int i13 = 2;
                if (this.f15440a0 == null && !r(2)) {
                    return;
                }
                s();
                boolean z17 = this.f15466x0;
                char c11 = 0;
                char c12 = 0;
                u50 u50Var5 = this.f15443c;
                byte b10 = -5;
                int i14 = 4;
                cu1 cu1Var4 = this.T;
                ?? r13 = 0;
                try {
                    try {
                        try {
                            if (z17) {
                                Trace.beginSection("bypassRender");
                                while (true) {
                                    iz.N(this.K0 ^ z16);
                                    py1 py1Var = this.V;
                                    if (py1Var.p()) {
                                        ByteBuffer byteBuffer2 = py1Var.f7010e;
                                        u50 u50Var6 = u50Var5;
                                        int i15 = this.f15464v0;
                                        int iO = py1Var.o();
                                        cu1 cu1Var5 = cu1Var4;
                                        ?? r17 = r13;
                                        long j16 = py1Var.f7011f;
                                        boolean zM0 = m0(this.H, py1Var.f11791i);
                                        boolean zI = py1Var.i(i14);
                                        jy1 jy1Var3 = this.f15442b0;
                                        if (jy1Var3 == null) {
                                            throw r17;
                                        }
                                        cu1Var3 = cu1Var5;
                                        u50Var3 = u50Var6;
                                        if (Y(j, j10, null, byteBuffer2, i15, 0, iO, j16, zM0, zI, jy1Var3)) {
                                            f0(py1Var.f11791i);
                                            py1Var.j();
                                            r11 = 0;
                                        }
                                        break;
                                    }
                                    u50Var3 = u50Var5;
                                    cu1Var3 = cu1Var4;
                                    r11 = r13;
                                    if (this.J0) {
                                        this.K0 = true;
                                        break;
                                        break;
                                    }
                                    z16 = true;
                                    boolean z18 = this.f15467y0;
                                    cu1 cu1Var6 = this.U;
                                    if (z18) {
                                        iz.N(py1Var.q(cu1Var6));
                                        r12 = 0;
                                        this.f15467y0 = false;
                                    } else {
                                        r12 = 0;
                                    }
                                    if (this.f15468z0) {
                                        if (!py1Var.p()) {
                                            this.f15466x0 = r12;
                                            d0();
                                            this.f15468z0 = r12;
                                            s();
                                            if (!this.f15466x0) {
                                                break;
                                            }
                                            iz.N(!this.J0);
                                            u50Var4 = u50Var3;
                                            u50Var4.f13491b = r11;
                                            u50Var4.f13492c = r11;
                                            cu1Var6.j();
                                            while (true) {
                                                cu1Var6.j();
                                                iL = l(u50Var4, cu1Var6, r12);
                                                if (iL != -5) {
                                                    cu1Var3 = cu1Var3;
                                                    i12 = 4;
                                                    c10 = 0;
                                                    V(u50Var4);
                                                    break;
                                                }
                                                if (iL != -4) {
                                                    if (p0()) {
                                                        l0().c(this.H0);
                                                    }
                                                    i12 = 4;
                                                } else {
                                                    i12 = 4;
                                                    if (cu1Var6.i(4)) {
                                                        this.J0 = true;
                                                        l0().c(this.H0);
                                                    } else {
                                                        this.H0 = Math.max(this.H0, cu1Var6.f7011f);
                                                        if (p0()) {
                                                            cu1Var3 = cu1Var3;
                                                        } else {
                                                            cu1Var3 = cu1Var3;
                                                            if (cu1Var3.i(536870912)) {
                                                            }
                                                            if (this.L0) {
                                                                jy1Var2 = this.f15440a0;
                                                                if (jy1Var2 != null) {
                                                                    throw r11;
                                                                }
                                                                this.f15442b0 = jy1Var2;
                                                                if (Objects.equals(jy1Var2.f9560o, "audio/opus")) {
                                                                    byte[] bArr = (byte[]) this.f15442b0.f9563r.get(r12);
                                                                    int i16 = (bArr[10] & 255) | ((bArr[11] & 255) << 8);
                                                                    nx1 nx1VarA = this.f15442b0.a();
                                                                    nx1VarA.a(i16);
                                                                    this.f15442b0 = nx1VarA.b();
                                                                }
                                                                W(this.f15442b0, r11);
                                                                this.L0 = r12;
                                                            }
                                                            cu1Var6.m();
                                                            jy1Var = this.f15442b0;
                                                            if (jy1Var == null) {
                                                                c10 = 0;
                                                            } else {
                                                                c10 = 0;
                                                            }
                                                            if (!py1Var.p()) {
                                                                j15 = this.H;
                                                                if (m0(j15, py1Var.f11791i) == m0(j15, cu1Var6.f7011f)) {
                                                                }
                                                                this.f15467y0 = true;
                                                                break;
                                                            }
                                                            if (!py1Var.q(cu1Var6)) {
                                                                this.f15467y0 = true;
                                                                break;
                                                            }
                                                            cu1Var3 = cu1Var3;
                                                        }
                                                        l0().c(this.H0);
                                                        if (this.L0) {
                                                            jy1Var2 = this.f15440a0;
                                                            if (jy1Var2 != null) {
                                                                throw r11;
                                                            }
                                                            this.f15442b0 = jy1Var2;
                                                            if (Objects.equals(jy1Var2.f9560o, "audio/opus")) {
                                                                byte[] bArr2 = (byte[]) this.f15442b0.f9563r.get(r12);
                                                                int i17 = (bArr2[10] & 255) | ((bArr2[11] & 255) << 8);
                                                                nx1 nx1VarA2 = this.f15442b0.a();
                                                                nx1VarA2.a(i17);
                                                                this.f15442b0 = nx1VarA2.b();
                                                            }
                                                            W(this.f15442b0, r11);
                                                            this.L0 = r12;
                                                        }
                                                        cu1Var6.m();
                                                        jy1Var = this.f15442b0;
                                                        if (jy1Var == null) {
                                                            c10 = 0;
                                                        } else {
                                                            c10 = 0;
                                                        }
                                                        if (!py1Var.p()) {
                                                            j15 = this.H;
                                                            if (m0(j15, py1Var.f11791i) == m0(j15, cu1Var6.f7011f)) {
                                                            }
                                                            this.f15467y0 = true;
                                                            break;
                                                        }
                                                        if (!py1Var.q(cu1Var6)) {
                                                            this.f15467y0 = true;
                                                            break;
                                                        }
                                                        cu1Var3 = cu1Var3;
                                                    }
                                                }
                                                c10 = 0;
                                                break;
                                            }
                                            if (py1Var.p()) {
                                                py1Var.m();
                                            }
                                            if (!py1Var.p()) {
                                                break;
                                                break;
                                            }
                                            continue;
                                        } else {
                                            u50Var4 = u50Var3;
                                            cu1Var3 = cu1Var3;
                                            i12 = 4;
                                            c10 = 0;
                                        }
                                        r13 = r11;
                                        u50Var5 = u50Var4;
                                        c11 = c10;
                                        b10 = -5;
                                        cu1Var4 = cu1Var3;
                                        i14 = i12;
                                        c12 = 0;
                                    } else {
                                        iz.N(!this.J0);
                                        u50Var4 = u50Var3;
                                        u50Var4.f13491b = r11;
                                        u50Var4.f13492c = r11;
                                        cu1Var6.j();
                                        while (true) {
                                            cu1Var6.j();
                                            iL = l(u50Var4, cu1Var6, r12);
                                            if (iL != -5) {
                                                cu1Var3 = cu1Var3;
                                                i12 = 4;
                                                c10 = 0;
                                                V(u50Var4);
                                                break;
                                            }
                                            if (iL != -4) {
                                                if (p0()) {
                                                    l0().c(this.H0);
                                                }
                                                i12 = 4;
                                            } else {
                                                i12 = 4;
                                                if (cu1Var6.i(4)) {
                                                    this.J0 = true;
                                                    l0().c(this.H0);
                                                } else {
                                                    this.H0 = Math.max(this.H0, cu1Var6.f7011f);
                                                    if (p0()) {
                                                        cu1Var3 = cu1Var3;
                                                        if (cu1Var3.i(536870912)) {
                                                        }
                                                        if (this.L0) {
                                                            jy1Var2 = this.f15440a0;
                                                            if (jy1Var2 != null) {
                                                                throw r11;
                                                            }
                                                            this.f15442b0 = jy1Var2;
                                                            if (Objects.equals(jy1Var2.f9560o, "audio/opus") && !this.f15442b0.f9563r.isEmpty()) {
                                                                byte[] bArr3 = (byte[]) this.f15442b0.f9563r.get(r12);
                                                                int i18 = (bArr3[10] & 255) | ((bArr3[11] & 255) << 8);
                                                                nx1 nx1VarA3 = this.f15442b0.a();
                                                                nx1VarA3.a(i18);
                                                                this.f15442b0 = nx1VarA3.b();
                                                            }
                                                            W(this.f15442b0, r11);
                                                            this.L0 = r12;
                                                        }
                                                        cu1Var6.m();
                                                        jy1Var = this.f15442b0;
                                                        if (jy1Var == null && Objects.equals(jy1Var.f9560o, "audio/opus")) {
                                                            c10 = 0;
                                                            if (cu1Var6.i(268435456)) {
                                                                cu1Var6.f7008c = this.f15442b0;
                                                                c0(cu1Var6);
                                                            }
                                                            if ((this.H - cu1Var6.f7011f <= 80000 ? 1 : r12) != 0) {
                                                                this.Y.b(cu1Var6, this.f15442b0.f9563r);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                        }
                                                        if (!py1Var.p()) {
                                                            j15 = this.H;
                                                            if (m0(j15, py1Var.f11791i) == m0(j15, cu1Var6.f7011f)) {
                                                            }
                                                            this.f15467y0 = true;
                                                            break;
                                                        }
                                                        if (!py1Var.q(cu1Var6)) {
                                                            this.f15467y0 = true;
                                                            break;
                                                        }
                                                        cu1Var3 = cu1Var3;
                                                    } else {
                                                        cu1Var3 = cu1Var3;
                                                    }
                                                    l0().c(this.H0);
                                                    if (this.L0) {
                                                        jy1Var2 = this.f15440a0;
                                                        if (jy1Var2 != null) {
                                                            throw r11;
                                                        }
                                                        this.f15442b0 = jy1Var2;
                                                        if (Objects.equals(jy1Var2.f9560o, "audio/opus")) {
                                                            byte[] bArr4 = (byte[]) this.f15442b0.f9563r.get(r12);
                                                            int i19 = (bArr4[10] & 255) | ((bArr4[11] & 255) << 8);
                                                            nx1 nx1VarA4 = this.f15442b0.a();
                                                            nx1VarA4.a(i19);
                                                            this.f15442b0 = nx1VarA4.b();
                                                        }
                                                        W(this.f15442b0, r11);
                                                        this.L0 = r12;
                                                    }
                                                    cu1Var6.m();
                                                    jy1Var = this.f15442b0;
                                                    if (jy1Var == null) {
                                                        c10 = 0;
                                                    } else {
                                                        c10 = 0;
                                                    }
                                                    if (!py1Var.p()) {
                                                        j15 = this.H;
                                                        if (m0(j15, py1Var.f11791i) == m0(j15, cu1Var6.f7011f)) {
                                                        }
                                                        this.f15467y0 = true;
                                                        break;
                                                    }
                                                    if (!py1Var.q(cu1Var6)) {
                                                        this.f15467y0 = true;
                                                        break;
                                                    }
                                                    cu1Var3 = cu1Var3;
                                                }
                                            }
                                            c10 = 0;
                                            break;
                                        }
                                        if (py1Var.p()) {
                                            py1Var.m();
                                        }
                                        if (!py1Var.p() && !this.J0 && !this.f15468z0) {
                                            break;
                                        }
                                        r13 = r11;
                                        u50Var5 = u50Var4;
                                        c11 = c10;
                                        b10 = -5;
                                        cu1Var4 = cu1Var3;
                                        i14 = i12;
                                        c12 = 0;
                                    }
                                }
                                Trace.endSection();
                            } else {
                                int i20 = 4;
                                cu1 cu1Var7 = cu1Var4;
                                ?? r14 = 0;
                                boolean z19 = false;
                                boolean z20 = false;
                                try {
                                    if (this.f15451i0 != null) {
                                        bc1 bc1Var = this.C;
                                        bc1Var.getClass();
                                        long jN = bc1Var.n();
                                        Trace.beginSection("drainAndFeed");
                                        u50 u50Var7 = u50Var5;
                                        while (true) {
                                            ry1 ry1Var = this.f15451i0;
                                            if (ry1Var == null) {
                                                throw r14;
                                            }
                                            boolean z21 = this.f15464v0 >= 0 ? z16 : z20 ? 1 : 0;
                                            long j17 = this.f15450f0;
                                            MediaCodec.BufferInfo bufferInfo = this.W;
                                            try {
                                                if (!z21) {
                                                    try {
                                                        int i21 = ry1Var.i(bufferInfo);
                                                        if (i21 >= 0) {
                                                            ?? r18 = r14;
                                                            z10 = z16;
                                                            try {
                                                                try {
                                                                    bufferInfo.presentationTimeUs -= this.S0;
                                                                    if (bufferInfo.size == 0) {
                                                                        try {
                                                                            if ((bufferInfo.flags & i20) != 0) {
                                                                                j0();
                                                                                r15 = r18;
                                                                            }
                                                                        } catch (IllegalStateException e10) {
                                                                            e = e10;
                                                                            z16 = z10;
                                                                            r7 = 0;
                                                                            z8 = e instanceof MediaCodec.CodecException;
                                                                            if (!z8) {
                                                                                stackTrace = e.getStackTrace();
                                                                                if (stackTrace.length > 0) {
                                                                                }
                                                                                throw e;
                                                                            }
                                                                            U(e);
                                                                            if (z8) {
                                                                                r10 = r7;
                                                                            } else {
                                                                                r10 = r7;
                                                                            }
                                                                            if (r10 != 0) {
                                                                                u();
                                                                            }
                                                                            ty1VarZ = z(e, this.f15458p0);
                                                                            if (ty1VarZ.f13377a == 1101) {
                                                                                i4 = 4006;
                                                                            } else {
                                                                                i4 = 4003;
                                                                            }
                                                                            throw k(ty1VarZ, this.f15440a0, r10, i4);
                                                                        }
                                                                    }
                                                                    this.f15464v0 = i21;
                                                                    ByteBuffer byteBufferB = ry1Var.b(i21);
                                                                    this.f15465w0 = byteBufferB;
                                                                    if (byteBufferB != null) {
                                                                        byteBufferB.position(bufferInfo.offset);
                                                                        this.f15465w0.limit(bufferInfo.offset + bufferInfo.size);
                                                                    }
                                                                    jy1 jy1Var4 = (jy1) this.N0.f14669d.p(bufferInfo.presentationTimeUs);
                                                                    if (jy1Var4 == null && this.P0 && this.f15453k0 != null) {
                                                                        jy1Var4 = (jy1) this.N0.f14669d.o();
                                                                    }
                                                                    if (jy1Var4 != null) {
                                                                        this.f15442b0 = jy1Var4;
                                                                    } else if (!this.f15454l0 || this.f15442b0 == null) {
                                                                        z11 = false;
                                                                        r16 = r18;
                                                                    }
                                                                    jy1 jy1Var5 = this.f15442b0;
                                                                    if (jy1Var5 == null) {
                                                                        throw r18;
                                                                    }
                                                                    W(jy1Var5, this.f15453k0);
                                                                    z11 = false;
                                                                    this.f15454l0 = false;
                                                                    this.P0 = false;
                                                                    r16 = r18;
                                                                } catch (IllegalStateException e11) {
                                                                    e = e11;
                                                                    z20 = false;
                                                                    z16 = z10;
                                                                    r7 = z20;
                                                                    z8 = e instanceof MediaCodec.CodecException;
                                                                    if (!z8) {
                                                                        stackTrace = e.getStackTrace();
                                                                        if (stackTrace.length > 0) {
                                                                        }
                                                                        throw e;
                                                                    }
                                                                    U(e);
                                                                    if (z8) {
                                                                        r10 = r7;
                                                                    } else {
                                                                        r10 = r7;
                                                                    }
                                                                    if (r10 != 0) {
                                                                        u();
                                                                    }
                                                                    ty1VarZ = z(e, this.f15458p0);
                                                                    if (ty1VarZ.f13377a == 1101) {
                                                                        i4 = 4006;
                                                                    } else {
                                                                        i4 = 4003;
                                                                    }
                                                                    throw k(ty1VarZ, this.f15440a0, r10, i4);
                                                                }
                                                            } catch (IllegalStateException e12) {
                                                                e = e12;
                                                            }
                                                        } else if (i21 == -2) {
                                                            this.G0 = z16;
                                                            ry1 ry1Var2 = this.f15451i0;
                                                            if (ry1Var2 == null) {
                                                                throw r14;
                                                            }
                                                            MediaFormat mediaFormatZzg = ry1Var2.zzg();
                                                            if (Build.VERSION.SDK_INT >= 29 && !x71Var.isEmpty()) {
                                                                du1 du1Var = du1.f7400b;
                                                                HashMap map = new HashMap();
                                                                Iterator it = x71Var.iterator();
                                                                while (true) {
                                                                    o51 o51Var = (o51) it;
                                                                    if (!o51Var.hasNext()) {
                                                                        break;
                                                                    }
                                                                    String str = (String) o51Var.next();
                                                                    if (mediaFormatZzg.containsKey(str)) {
                                                                        int valueTypeForKey = mediaFormatZzg.getValueTypeForKey(str);
                                                                        if (valueTypeForKey == z16) {
                                                                            map.put(str, Integer.valueOf(mediaFormatZzg.getInteger(str)));
                                                                        } else if (valueTypeForKey == i13) {
                                                                            map.put(str, Long.valueOf(mediaFormatZzg.getLong(str)));
                                                                        } else if (valueTypeForKey == 3) {
                                                                            map.put(str, Float.valueOf(mediaFormatZzg.getFloat(str)));
                                                                        } else if (valueTypeForKey == i20) {
                                                                            map.put(str, mediaFormatZzg.getString(str));
                                                                        } else if (valueTypeForKey == 5) {
                                                                            ByteBuffer byteBuffer3 = mediaFormatZzg.getByteBuffer(str);
                                                                            if (byteBuffer3 == null) {
                                                                                map.put(str, r14);
                                                                            } else {
                                                                                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer3.remaining());
                                                                                byteBufferAllocate.put(byteBuffer3.duplicate());
                                                                                byteBufferAllocate.flip();
                                                                                map.put(str, byteBufferAllocate);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                du1 du1Var2 = new du1(map);
                                                                if (!du1Var2.equals(this.U0)) {
                                                                    this.U0 = du1Var2;
                                                                    Z(du1Var2);
                                                                }
                                                            }
                                                            this.f15453k0 = mediaFormatZzg;
                                                            this.f15454l0 = z16;
                                                            r15 = r14;
                                                            cu1Var = cu1Var7;
                                                            u50Var = u50Var7;
                                                            i10 = -1;
                                                            j11 = j17;
                                                            if (j11 != -9223372036854775807L) {
                                                                this.C.getClass();
                                                                if (SystemClock.elapsedRealtime() - jN < j11) {
                                                                    z14 = true;
                                                                } else {
                                                                    z14 = false;
                                                                }
                                                            } else {
                                                                z14 = true;
                                                            }
                                                            if (!z14) {
                                                                break;
                                                            }
                                                            r14 = r15;
                                                            u50Var7 = u50Var;
                                                            cu1Var7 = cu1Var;
                                                            z16 = true;
                                                            z20 = false;
                                                            i13 = 2;
                                                        } else {
                                                            if (this.f15460r0 && (this.J0 || this.C0 == i13)) {
                                                                j0();
                                                            }
                                                            long j18 = this.f15461s0;
                                                            if (j18 != -9223372036854775807L) {
                                                                long j19 = j18 + 100;
                                                                this.C.getClass();
                                                                if (j19 < System.currentTimeMillis()) {
                                                                    j0();
                                                                }
                                                            }
                                                            r15 = r14;
                                                        }
                                                        cu1Var = cu1Var7;
                                                        u50Var = u50Var7;
                                                        i10 = -1;
                                                        j11 = j17;
                                                        break;
                                                    } catch (IllegalStateException e13) {
                                                        e = e13;
                                                        r7 = z20;
                                                        z8 = e instanceof MediaCodec.CodecException;
                                                        if (!z8) {
                                                            stackTrace = e.getStackTrace();
                                                            if (stackTrace.length > 0) {
                                                            }
                                                            throw e;
                                                        }
                                                        U(e);
                                                        if (z8) {
                                                            r10 = r7;
                                                        } else {
                                                            r10 = r7;
                                                        }
                                                        if (r10 != 0) {
                                                            u();
                                                        }
                                                        ty1VarZ = z(e, this.f15458p0);
                                                        if (ty1VarZ.f13377a == 1101) {
                                                            i4 = 4006;
                                                        } else {
                                                            i4 = 4003;
                                                        }
                                                        throw k(ty1VarZ, this.f15440a0, r10, i4);
                                                    }
                                                }
                                                r16 = r14;
                                                z10 = z16;
                                                z11 = z20;
                                                boolean z22 = (this.R0 || bufferInfo.presentationTimeUs < this.H || z15) ? z10 : false;
                                                long j20 = xy1Var.f14673h;
                                                boolean z23 = (j20 == -9223372036854775807L || j20 > bufferInfo.presentationTimeUs || z15) ? false : z10;
                                                ByteBuffer byteBuffer4 = this.f15465w0;
                                                int i22 = this.f15464v0;
                                                int i23 = bufferInfo.flags;
                                                long j21 = bufferInfo.presentationTimeUs;
                                                ?? r28 = r16;
                                                jy1 jy1Var6 = this.f15442b0;
                                                if (jy1Var6 == null) {
                                                    throw r28;
                                                }
                                                u50Var = u50Var7;
                                                cu1Var = cu1Var7;
                                                boolean z24 = z23;
                                                j11 = j17;
                                                if (!Y(j, j10, ry1Var, byteBuffer4, i22, i23, 1, j21, z22, z24, jy1Var6)) {
                                                    i10 = -1;
                                                    i20 = 4;
                                                    r15 = 0;
                                                    break;
                                                }
                                                f0(bufferInfo.presentationTimeUs);
                                                i20 = 4;
                                                boolean z25 = (bufferInfo.flags & 4) != 0;
                                                if (!z25 && this.F0 && z24) {
                                                    this.C.getClass();
                                                    this.f15461s0 = System.currentTimeMillis();
                                                }
                                                i10 = -1;
                                                this.f15464v0 = -1;
                                                r15 = 0;
                                                r15 = 0;
                                                this.f15465w0 = null;
                                                if (z25) {
                                                    j0();
                                                    break;
                                                }
                                                if (j11 != -9223372036854775807L) {
                                                    this.C.getClass();
                                                    if (SystemClock.elapsedRealtime() - jN < j11) {
                                                        z14 = true;
                                                    } else {
                                                        z14 = false;
                                                    }
                                                } else {
                                                    z14 = true;
                                                }
                                                if (!z14) {
                                                    break;
                                                    break;
                                                }
                                                r14 = r15;
                                                u50Var7 = u50Var;
                                                cu1Var7 = cu1Var;
                                                z16 = true;
                                                z20 = false;
                                                i13 = 2;
                                            } catch (IllegalStateException e14) {
                                                e = e14;
                                                z19 = false;
                                                z16 = true;
                                                r7 = z19;
                                                z8 = e instanceof MediaCodec.CodecException;
                                                if (!z8) {
                                                    stackTrace = e.getStackTrace();
                                                    if (stackTrace.length > 0) {
                                                    }
                                                    throw e;
                                                }
                                                U(e);
                                                if (z8) {
                                                    r10 = r7;
                                                } else {
                                                    r10 = r7;
                                                }
                                                if (r10 != 0) {
                                                    u();
                                                }
                                                ty1VarZ = z(e, this.f15458p0);
                                                if (ty1VarZ.f13377a == 1101) {
                                                    i4 = 4006;
                                                } else {
                                                    i4 = 4003;
                                                }
                                                throw k(ty1VarZ, this.f15440a0, r10, i4);
                                            }
                                            xy1Var = this.N0;
                                            if ((xy1Var.f14671f & 1) != 0 ? z10 : z11) {
                                                long j22 = xy1Var.f14670e;
                                                if (j22 == -9223372036854775807L || bufferInfo.presentationTimeUs - xy1Var.f14668c < j22) {
                                                    z15 = false;
                                                } else {
                                                    z15 = z10;
                                                }
                                            } else {
                                                z15 = false;
                                            }
                                        }
                                        while (true) {
                                            xy1 xy1VarL0 = l0();
                                            s02 s02VarO0 = o0();
                                            if (s02VarO0 == null) {
                                                throw r15;
                                            }
                                            xy1VarL0.a(s02VarO0.zzg());
                                            ry1 ry1Var3 = this.f15451i0;
                                            if (ry1Var3 != null && this.C0 != 2 && !this.J0) {
                                                if (this.f15463u0 < 0) {
                                                    int iZze = ry1Var3.zze();
                                                    this.f15463u0 = iZze;
                                                    if (iZze >= 0) {
                                                        cu1Var2 = cu1Var;
                                                        cu1Var2.f7010e = ry1Var3.zzh(iZze);
                                                        cu1Var2.j();
                                                    }
                                                } else {
                                                    cu1Var2 = cu1Var;
                                                }
                                                if (this.C0 == 1) {
                                                    if (!this.f15460r0) {
                                                        this.F0 = true;
                                                        ry1Var3.n(this.f15463u0, 0, 4, 0L);
                                                        this.f15463u0 = i10;
                                                        cu1Var2.f7010e = r15;
                                                    }
                                                    this.C0 = 2;
                                                } else {
                                                    if (this.B0 == 1) {
                                                        int i24 = 0;
                                                        while (true) {
                                                            try {
                                                                jy1 jy1Var7 = this.f15452j0;
                                                                if (jy1Var7 == null) {
                                                                    throw r15;
                                                                }
                                                                if (i24 >= jy1Var7.f9563r.size()) {
                                                                    this.B0 = 2;
                                                                    break;
                                                                }
                                                                byte[] bArr5 = (byte[]) this.f15452j0.f9563r.get(i24);
                                                                ByteBuffer byteBuffer5 = cu1Var2.f7010e;
                                                                if (byteBuffer5 == null) {
                                                                    throw r15;
                                                                }
                                                                byteBuffer5.put(bArr5);
                                                                i24++;
                                                            } catch (IllegalStateException e15) {
                                                                e = e15;
                                                                z16 = true;
                                                                r7 = 0;
                                                                z8 = e instanceof MediaCodec.CodecException;
                                                                if (!z8) {
                                                                    stackTrace = e.getStackTrace();
                                                                    if (stackTrace.length > 0 || !stackTrace[r7].getClassName().equals("android.media.MediaCodec")) {
                                                                        throw e;
                                                                    }
                                                                }
                                                                U(e);
                                                                if (z8 || !((MediaCodec.CodecException) e).isRecoverable()) {
                                                                    r10 = r7;
                                                                } else {
                                                                    r10 = z16;
                                                                }
                                                                if (r10 != 0) {
                                                                    u();
                                                                }
                                                                ty1VarZ = z(e, this.f15458p0);
                                                                if (ty1VarZ.f13377a == 1101) {
                                                                    i4 = 4006;
                                                                } else {
                                                                    i4 = 4003;
                                                                }
                                                                throw k(ty1VarZ, this.f15440a0, r10, i4);
                                                            }
                                                        }
                                                    }
                                                    ByteBuffer byteBuffer6 = cu1Var2.f7010e;
                                                    if (byteBuffer6 == null) {
                                                        throw r15;
                                                    }
                                                    int iPosition = byteBuffer6.position();
                                                    u50 u50Var8 = u50Var;
                                                    u50Var8.f13491b = r15;
                                                    u50Var8.f13492c = r15;
                                                    try {
                                                        ry1Var3.m(new cr0(12, this, u50Var8));
                                                        int i25 = this.Z.get();
                                                        if (i25 != -3) {
                                                            if (i25 == -5) {
                                                                if (this.B0 == 2) {
                                                                    cu1Var2.j();
                                                                    this.B0 = 1;
                                                                }
                                                                V(u50Var8);
                                                            } else if (cu1Var2.i(i20)) {
                                                                l0().c((l0().f14671f & 1) != 0 ? this.I0 : this.H0);
                                                                if (this.B0 == 2) {
                                                                    cu1Var2.j();
                                                                    this.B0 = 1;
                                                                }
                                                                this.J0 = true;
                                                                if (!this.E0) {
                                                                    j0();
                                                                } else if (!this.f15460r0) {
                                                                    this.F0 = true;
                                                                    ry1Var3.n(this.f15463u0, 0, 4, 0L);
                                                                    this.f15463u0 = i10;
                                                                    cu1Var2.f7010e = r15;
                                                                }
                                                            } else if (this.E0 || cu1Var2.g()) {
                                                                long j23 = cu1Var2.f7011f;
                                                                if (!D(cu1Var2)) {
                                                                    boolean zL = cu1Var2.l();
                                                                    if (zL) {
                                                                        cu1Var2.f7009d.a(iPosition);
                                                                    }
                                                                    if (this.L0) {
                                                                        try {
                                                                            xy1 xy1VarL1 = l0();
                                                                            bi.b bVar = xy1VarL1.f14669d;
                                                                            jy1 jy1Var8 = this.f15440a0;
                                                                            if (jy1Var8 == null) {
                                                                                z12 = false;
                                                                                throw r15;
                                                                            }
                                                                            bVar.m(j23, jy1Var8);
                                                                            xy1VarL1.b();
                                                                            z12 = false;
                                                                            try {
                                                                                try {
                                                                                    this.L0 = false;
                                                                                } catch (MediaCodec.CryptoException e16) {
                                                                                    e = e16;
                                                                                }
                                                                            } catch (IllegalStateException e17) {
                                                                                e = e17;
                                                                                z16 = true;
                                                                                r7 = z12;
                                                                                z8 = e instanceof MediaCodec.CodecException;
                                                                                if (!z8) {
                                                                                    stackTrace = e.getStackTrace();
                                                                                    if (stackTrace.length > 0) {
                                                                                    }
                                                                                    throw e;
                                                                                }
                                                                                U(e);
                                                                                if (z8) {
                                                                                    r10 = r7;
                                                                                } else {
                                                                                    r10 = r7;
                                                                                }
                                                                                if (r10 != 0) {
                                                                                    u();
                                                                                }
                                                                                ty1VarZ = z(e, this.f15458p0);
                                                                                if (ty1VarZ.f13377a == 1101) {
                                                                                    i4 = 4006;
                                                                                } else {
                                                                                    i4 = 4003;
                                                                                }
                                                                                throw k(ty1VarZ, this.f15440a0, r10, i4);
                                                                            }
                                                                        } catch (MediaCodec.CryptoException e18) {
                                                                            e = e18;
                                                                            z12 = false;
                                                                        } catch (IllegalStateException e19) {
                                                                            e = e19;
                                                                            z12 = false;
                                                                        }
                                                                        z2 = z12;
                                                                        throw k(e, this.f15440a0, z2, zr0.g(e.getErrorCode()));
                                                                    }
                                                                    z12 = false;
                                                                    try {
                                                                        this.H0 = Math.max(this.H0, j23);
                                                                        long j24 = j();
                                                                        if (j24 != -9223372036854775807L) {
                                                                            try {
                                                                                z10 = true;
                                                                                u50Var2 = u50Var8;
                                                                                try {
                                                                                    if (j23 - l0().f14668c < j24) {
                                                                                    }
                                                                                    if (!p0() || cu1Var2.i(536870912)) {
                                                                                        xy1 xy1VarL2 = l0();
                                                                                        if ((l0().f14671f & 1) != 0) {
                                                                                            j12 = this.I0;
                                                                                        } else {
                                                                                            j12 = this.H0;
                                                                                        }
                                                                                        xy1VarL2.c(j12);
                                                                                    }
                                                                                    cu1Var2.m();
                                                                                    if (cu1Var2.i(268435456)) {
                                                                                        c0(cu1Var2);
                                                                                    }
                                                                                    if (this.R0) {
                                                                                        j14 = this.H0;
                                                                                        if (j23 <= j14) {
                                                                                            this.S0 = (j14 - j23) + 1 + this.S0;
                                                                                        }
                                                                                        this.H0 = j23;
                                                                                        this.I0 = j23;
                                                                                        this.R0 = z12;
                                                                                    }
                                                                                    B(cu1Var2);
                                                                                    iC = C(cu1Var2);
                                                                                    j13 = j23 + this.S0;
                                                                                    if (zL) {
                                                                                        ry1Var3.p(this.f15463u0, cu1Var2.f7009d, j13, iC);
                                                                                    } else {
                                                                                        i11 = this.f15463u0;
                                                                                        byteBuffer = cu1Var2.f7010e;
                                                                                        if (byteBuffer != null) {
                                                                                            throw r15;
                                                                                        }
                                                                                        ry1Var3.n(i11, byteBuffer.limit(), iC, j13);
                                                                                    }
                                                                                    this.f15463u0 = i10;
                                                                                    cu1Var2.f7010e = r15;
                                                                                    boolean z26 = z10;
                                                                                    this.E0 = z26;
                                                                                    this.B0 = z12;
                                                                                    this.M0.f7731c += z26 ? 1 : 0;
                                                                                } catch (IllegalStateException e20) {
                                                                                    e = e20;
                                                                                    z20 = z12;
                                                                                    z16 = z10;
                                                                                    r7 = z20;
                                                                                    z8 = e instanceof MediaCodec.CodecException;
                                                                                    if (!z8) {
                                                                                        stackTrace = e.getStackTrace();
                                                                                        if (stackTrace.length > 0) {
                                                                                        }
                                                                                        throw e;
                                                                                    }
                                                                                    U(e);
                                                                                    if (z8) {
                                                                                        r10 = r7;
                                                                                    } else {
                                                                                        r10 = r7;
                                                                                    }
                                                                                    if (r10 != 0) {
                                                                                        u();
                                                                                    }
                                                                                    ty1VarZ = z(e, this.f15458p0);
                                                                                    if (ty1VarZ.f13377a == 1101) {
                                                                                        i4 = 4006;
                                                                                    } else {
                                                                                        i4 = 4003;
                                                                                    }
                                                                                    throw k(ty1VarZ, this.f15440a0, r10, i4);
                                                                                }
                                                                            } catch (IllegalStateException e21) {
                                                                                e = e21;
                                                                                z10 = true;
                                                                            }
                                                                        } else {
                                                                            z10 = true;
                                                                            u50Var2 = u50Var8;
                                                                        }
                                                                        this.I0 = Math.max(this.I0, j23);
                                                                        if (!p0()) {
                                                                        }
                                                                        xy1 xy1VarL3 = l0();
                                                                        if ((l0().f14671f & 1) != 0) {
                                                                            j12 = this.I0;
                                                                        } else {
                                                                            j12 = this.H0;
                                                                        }
                                                                        xy1VarL3.c(j12);
                                                                        cu1Var2.m();
                                                                        if (cu1Var2.i(268435456)) {
                                                                            c0(cu1Var2);
                                                                        }
                                                                        if (this.R0) {
                                                                            j14 = this.H0;
                                                                            if (j23 <= j14) {
                                                                                this.S0 = (j14 - j23) + 1 + this.S0;
                                                                            }
                                                                            this.H0 = j23;
                                                                            this.I0 = j23;
                                                                            this.R0 = z12;
                                                                        }
                                                                        B(cu1Var2);
                                                                        iC = C(cu1Var2);
                                                                        j13 = j23 + this.S0;
                                                                        if (zL) {
                                                                            ry1Var3.p(this.f15463u0, cu1Var2.f7009d, j13, iC);
                                                                        } else {
                                                                            i11 = this.f15463u0;
                                                                            byteBuffer = cu1Var2.f7010e;
                                                                            if (byteBuffer != null) {
                                                                                throw r15;
                                                                            }
                                                                            ry1Var3.n(i11, byteBuffer.limit(), iC, j13);
                                                                        }
                                                                        this.f15463u0 = i10;
                                                                        cu1Var2.f7010e = r15;
                                                                        boolean z27 = z10;
                                                                        this.E0 = z27;
                                                                        this.B0 = z12;
                                                                        this.M0.f7731c += z27 ? 1 : 0;
                                                                    } catch (IllegalStateException e22) {
                                                                        e = e22;
                                                                        z19 = z12;
                                                                        z16 = true;
                                                                        r7 = z19;
                                                                        z8 = e instanceof MediaCodec.CodecException;
                                                                        if (!z8) {
                                                                            stackTrace = e.getStackTrace();
                                                                            if (stackTrace.length > 0) {
                                                                            }
                                                                            throw e;
                                                                        }
                                                                        U(e);
                                                                        if (z8) {
                                                                            r10 = r7;
                                                                        } else {
                                                                            r10 = r7;
                                                                        }
                                                                        if (r10 != 0) {
                                                                            u();
                                                                        }
                                                                        ty1VarZ = z(e, this.f15458p0);
                                                                        if (ty1VarZ.f13377a == 1101) {
                                                                            i4 = 4006;
                                                                        } else {
                                                                            i4 = 4003;
                                                                        }
                                                                        throw k(ty1VarZ, this.f15440a0, r10, i4);
                                                                    }
                                                                }
                                                                if (j11 != -9223372036854775807L) {
                                                                    this.C.getClass();
                                                                    if (SystemClock.elapsedRealtime() - jN < j11) {
                                                                        z13 = true;
                                                                    } else {
                                                                        z13 = z12;
                                                                    }
                                                                } else {
                                                                    z13 = true;
                                                                }
                                                                if (z13) {
                                                                    break;
                                                                }
                                                                cu1Var = cu1Var2;
                                                                u50Var = u50Var2;
                                                                i20 = 4;
                                                            } else {
                                                                cu1Var2.j();
                                                                this.M0.f7732d++;
                                                                if (this.B0 == 2) {
                                                                    this.B0 = 1;
                                                                }
                                                            }
                                                            u50Var2 = u50Var8;
                                                            z12 = false;
                                                            if (j11 != -9223372036854775807L) {
                                                                this.C.getClass();
                                                                if (SystemClock.elapsedRealtime() - jN < j11) {
                                                                    z13 = true;
                                                                } else {
                                                                    z13 = z12;
                                                                }
                                                            } else {
                                                                z13 = true;
                                                            }
                                                            if (z13) {
                                                                break;
                                                                break;
                                                            } else {
                                                                cu1Var = cu1Var2;
                                                                u50Var = u50Var2;
                                                                i20 = 4;
                                                            }
                                                        } else if (p0()) {
                                                            l0().c((l0().f14671f & 1) != 0 ? this.I0 : this.H0);
                                                        }
                                                    } catch (bu1 e23) {
                                                        u50Var2 = u50Var8;
                                                        z12 = false;
                                                        U(e23);
                                                        r(0);
                                                        q();
                                                    }
                                                }
                                            }
                                            break;
                                        }
                                        Trace.endSection();
                                    } else {
                                        eu1 eu1Var = this.M0;
                                        int i26 = eu1Var.f7732d;
                                        s02 s02Var = this.E;
                                        s02Var.getClass();
                                        eu1Var.f7732d = i26 + s02Var.a(j - this.G);
                                        r(1);
                                    }
                                } catch (IllegalStateException e24) {
                                    e = e24;
                                }
                            }
                            this.M0.a();
                        } catch (IllegalStateException e25) {
                            e = e25;
                            r7 = z17;
                        }
                    } catch (IllegalStateException e26) {
                        e = e26;
                        z16 = true;
                    }
                } catch (MediaCodec.CryptoException e27) {
                    e = e27;
                    z2 = z17;
                }
            } catch (MediaCodec.CryptoException e28) {
                e = e28;
                z2 = false;
            }
        } catch (IllegalStateException e29) {
            e = e29;
        }
    }

    public abstract boolean F();

    public abstract boolean G();

    public final int I(jy1 jy1Var) throws ku1 {
        try {
            return J(this.R, jy1Var);
        } catch (az1 e10) {
            throw k(e10, jy1Var, false, 4002);
        }
    }

    public abstract int J(qx1 qx1Var, jy1 jy1Var);

    public final void K(long j, boolean z2, boolean z8) {
        this.J = false;
        this.H = j;
        this.I = j;
        if (!z8) {
            s02 s02Var = this.E;
            s02Var.getClass();
            z8 = s02Var.a(j - this.G) != 0;
        }
        c(j, z2, z8);
    }

    public abstract ArrayList L(qx1 qx1Var, jy1 jy1Var);

    public final void M() {
        vz1 vz1Var;
        int iE;
        if (this.L.g() || (vz1Var = this.M) == null || (iE = this.L.e(vz1Var.f14018a)) == -1) {
            this.N = -9223372036854775807L;
            return;
        }
        og ogVarD = this.L.d(iE, new og(), false);
        this.N = ogVarD.f11312d;
        int i4 = vz1Var.f14019b;
        if (i4 != -1) {
            this.N = ogVarD.f11314f.a(i4).f6073e[vz1Var.f14020c];
            return;
        }
        int i10 = vz1Var.f14022e;
        if (i10 != -1) {
            ogVarD.f11314f.a(i10).getClass();
            this.N = 0L;
        }
    }

    public boolean N(jy1 jy1Var) {
        return false;
    }

    public abstract n8 O(uy1 uy1Var, jy1 jy1Var, float f10);

    public abstract fu1 P(uy1 uy1Var, jy1 jy1Var, jy1 jy1Var2, boolean z2);

    public long Q(long j) {
        if (this.D == 1) {
            return (F() || G()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public abstract float R(float f10, jy1 jy1Var, jy1[] jy1VarArr);

    public abstract void S(String str, long j, long j10);

    public abstract void T(String str);

    public abstract void U(Exception exc);

    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d2  */
    public fu1 V(u50 u50Var) {
        int i4;
        Pair pairC;
        String str;
        this.L0 = true;
        jy1 jy1Var = (jy1) u50Var.f13492c;
        jy1Var.getClass();
        String str2 = jy1Var.f9560o;
        if (str2 == null) {
            throw k(new IllegalArgumentException("Sample MIME type is null."), jy1Var, false, 4005);
        }
        if (str2.equals(MimeTypes.VIDEO_AV1) || str2.equals("video/x-vnd.on2.vp9") || str2.equals("audio/eac3") || str2.equals("audio/eac3-joc")) {
            if (!jy1Var.f9563r.isEmpty()) {
                nx1 nx1Var = new nx1(jy1Var);
                nx1Var.f11040q = null;
                jy1Var = new jy1(nx1Var);
            }
        } else if (str2.equals("video/dolby-vision")) {
            byte[] bArr = eb0.f7605a;
            if (str2.equals("video/dolby-vision") && (pairC = eb0.c(jy1Var)) != null) {
                int iIntValue = ((Integer) pairC.first).intValue();
                if (iIntValue == 16 || iIntValue == 32 || iIntValue == 256) {
                    str = MimeTypes.VIDEO_H265;
                } else if (iIntValue == 512) {
                    str = MimeTypes.VIDEO_H264;
                } else if (iIntValue != 1024) {
                    str = null;
                } else {
                    str = MimeTypes.VIDEO_AV1;
                }
            } else {
                str = null;
            }
            if (Objects.equals(str, MimeTypes.VIDEO_AV1)) {
                if (!jy1Var.f9563r.isEmpty()) {
                    nx1 nx1Var2 = new nx1(jy1Var);
                    nx1Var2.f11040q = null;
                    jy1Var = new jy1(nx1Var2);
                }
            }
        }
        jy1 jy1Var2 = jy1Var;
        this.f15446d0 = (sq0) u50Var.f13491b;
        this.f15440a0 = jy1Var2;
        if (this.f15466x0) {
            this.f15468z0 = true;
            return null;
        }
        ry1 ry1Var = this.f15451i0;
        if (ry1Var == null) {
            this.f15456n0 = null;
            s();
            return null;
        }
        uy1 uy1Var = this.f15458p0;
        uy1Var.getClass();
        jy1 jy1Var3 = this.f15452j0;
        jy1Var3.getClass();
        sq0 sq0Var = this.f15444c0;
        sq0 sq0Var2 = this.f15446d0;
        if (sq0Var != sq0Var2) {
            if (this.E0) {
                this.C0 = 1;
                this.D0 = 3;
            } else {
                u();
                s();
            }
            return new fu1(uy1Var.f13711a, jy1Var3, jy1Var2, 0, 128);
        }
        fu1 fu1VarP = P(uy1Var, jy1Var3, jy1Var2, l0().f14672g);
        int i10 = fu1VarP.f8095d;
        if (i10 != 0) {
            if (i10 == 1) {
                h0(jy1Var2);
                this.f15452j0 = jy1Var2;
                if (sq0Var2 != sq0Var) {
                    if (!i0()) {
                        i4 = 2;
                    }
                } else if (this.E0) {
                    this.C0 = 1;
                    if (v()) {
                        this.D0 = 3;
                        i4 = 2;
                    } else {
                        this.D0 = 1;
                    }
                }
            } else if (i10 != 2) {
                h0(jy1Var2);
                this.f15452j0 = jy1Var2;
                if (sq0Var2 != sq0Var && !i0()) {
                    i4 = 2;
                }
            } else {
                h0(jy1Var2);
                this.A0 = true;
                this.B0 = 1;
                this.f15452j0 = jy1Var2;
                if (sq0Var2 != sq0Var && !i0()) {
                    i4 = 2;
                }
            }
            return (i10 != 0 || (this.f15451i0 == ry1Var && this.D0 != 3)) ? fu1VarP : new fu1(uy1Var.f13711a, jy1Var3, jy1Var2, 0, i4);
        }
        if (this.E0) {
            this.C0 = 1;
            this.D0 = 3;
        } else {
            u();
            s();
        }
        i4 = 0;
        if (i10 != 0) {
        }
    }

    public abstract void W(jy1 jy1Var, MediaFormat mediaFormat);

    public abstract void X();

    public abstract boolean Y(long j, long j10, ry1 ry1Var, ByteBuffer byteBuffer, int i4, int i10, int i11, long j11, boolean z2, boolean z8, jy1 jy1Var);

    public abstract void Z(du1 du1Var);

    public abstract void a0();

    public void c(long j, boolean z2, boolean z8) {
        ArrayDeque arrayDeque = this.X;
        if (!arrayDeque.isEmpty()) {
            this.N0 = (xy1) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z8) {
            this.J0 = false;
            this.K0 = false;
            if (this.f15466x0) {
                d0();
            } else if (e0()) {
                s();
            }
            if (this.N0.f14669d.n() > 0) {
                this.L0 = true;
            }
            bi.b bVar = this.N0.f14669d;
            synchronized (bVar) {
                bVar.f2892b = 0;
                bVar.f2893c = 0;
                Arrays.fill((Object[]) bVar.f2895e, (Object) null);
            }
            this.N0.f14672g = false;
        }
    }

    public abstract void c0(cu1 cu1Var);

    public abstract void d();

    public final void d0() {
        this.H0 = -9223372036854775807L;
        this.I0 = -9223372036854775807L;
        l0().f14673h = -9223372036854775807L;
        this.O0 = -9223372036854775807L;
        this.f15468z0 = false;
        this.V.j();
        this.U.j();
        this.f15467y0 = false;
        t5 t5Var = this.Y;
        t5Var.getClass();
        t5Var.f13114c = f20.f7832a;
        t5Var.f13113b = 0;
        t5Var.f13112a = 2;
    }

    public abstract void e();

    public final boolean e0() {
        if (this.f15451i0 == null) {
            return false;
        }
        if (v()) {
            u();
            return true;
        }
        if (w()) {
            q();
            return false;
        }
        if (!this.E0) {
            return false;
        }
        this.R0 = true;
        return false;
    }

    public void f() {
        this.f15440a0 = null;
        k0(xy1.f14665i);
        this.X.clear();
        if (!this.f15466x0) {
            e0();
        } else {
            this.f15466x0 = false;
            d0();
        }
    }

    public void f0(long j) {
        this.O0 = Math.max(j, this.O0);
        while (true) {
            ArrayDeque arrayDeque = this.X;
            if (arrayDeque.isEmpty() || j < ((xy1) arrayDeque.peek()).f14666a) {
                return;
            }
            xy1 xy1Var = (xy1) arrayDeque.poll();
            xy1Var.getClass();
            k0(xy1Var);
            X();
        }
    }

    public abstract void g();

    public final void g0(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            for (Map.Entry entry : this.T0.f7401a.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    mediaFormat.setString(str, null);
                } else if (value instanceof Integer) {
                    mediaFormat.setInteger(str, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    mediaFormat.setLong(str, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    mediaFormat.setFloat(str, ((Float) value).floatValue());
                } else if (value instanceof String) {
                    mediaFormat.setString(str, (String) value);
                } else if (value instanceof ByteBuffer) {
                    mediaFormat.setByteBuffer(str, (ByteBuffer) value);
                }
            }
        }
    }

    public abstract void h();

    public final void h0(jy1 jy1Var) {
        if (this.f15451i0 == null || this.D0 == 3 || this.D == 0) {
            return;
        }
        float f10 = this.h0;
        jy1Var.getClass();
        jy1[] jy1VarArr = this.F;
        jy1VarArr.getClass();
        float fR = R(f10, jy1Var, jy1VarArr);
        float f11 = this.f15455m0;
        if (f11 == fR || fR == -1.0f) {
            return;
        }
        if (f11 != -1.0f || fR > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fR);
            ry1 ry1Var = this.f15451i0;
            ry1Var.getClass();
            ry1Var.c(bundle);
            this.f15455m0 = fR;
        }
    }

    public final void i() {
        this.f15445d.getClass();
    }

    public final boolean i0() {
        if (this.E0) {
            this.C0 = 1;
            if (v()) {
                this.D0 = 3;
                return false;
            }
            this.D0 = 2;
            return true;
        }
        sq0 sq0Var = this.f15446d0;
        sq0Var.getClass();
        this.f15444c0 = sq0Var;
        this.C0 = 0;
        this.D0 = 0;
        return true;
    }

    public final long j() {
        return this.N;
    }

    public final void j0() {
        int i4 = this.D0;
        if (i4 == 1) {
            q();
            return;
        }
        if (i4 != 2) {
            if (i4 != 3) {
                this.K0 = true;
                a0();
                return;
            } else {
                u();
                s();
                return;
            }
        }
        q();
        sq0 sq0Var = this.f15446d0;
        sq0Var.getClass();
        this.f15444c0 = sq0Var;
        this.C0 = 0;
        this.D0 = 0;
    }

    public final ku1 k(Exception exc, jy1 jy1Var, boolean z2, int i4) {
        int I;
        if (jy1Var == null || this.K) {
            I = 4;
        } else {
            this.K = true;
            try {
                I = I(jy1Var) & 7;
                this.K = false;
            } catch (ku1 unused) {
                this.K = false;
                I = 4;
            } catch (Throwable th2) {
                this.K = false;
                throw th2;
            }
        }
        return new ku1(1, exc, i4, m(), this.f15447e, jy1Var, jy1Var == null ? 4 : I, this.M, z2);
    }

    public final void k0(xy1 xy1Var) {
        this.N0 = xy1Var;
        long j = xy1Var.f14668c;
        if (j != -9223372036854775807L) {
            this.P0 = true;
            b0(j);
        }
    }

    public final int l(u50 u50Var, cu1 cu1Var, int i4) {
        s02 s02Var = this.E;
        s02Var.getClass();
        int iB = s02Var.b(u50Var, cu1Var, i4);
        if (iB == -4) {
            int i10 = i4 & 1;
            if (cu1Var.i(4)) {
                if (i10 == 0) {
                    this.I = Long.MIN_VALUE;
                }
                return this.J ? -4 : -3;
            }
            long j = cu1Var.f7011f + this.G;
            cu1Var.f7011f = j;
            if (i10 == 0) {
                this.I = Math.max(this.I, j);
                return -4;
            }
        } else if (iB == -5) {
            jy1 jy1Var = (jy1) u50Var.f13492c;
            jy1Var.getClass();
            long j10 = jy1Var.f9565t;
            if (j10 != Long.MAX_VALUE) {
                nx1 nx1Var = new nx1(jy1Var);
                nx1Var.f11042s = j10 + this.G;
                u50Var.f13492c = new jy1(nx1Var);
                return -5;
            }
        }
        return iB;
    }

    public final xy1 l0() {
        ArrayDeque arrayDeque = this.X;
        return !arrayDeque.isEmpty() ? (xy1) arrayDeque.getLast() : this.N0;
    }

    public abstract String m();

    public final boolean m0(long j, long j10) {
        if (j10 >= j) {
            return false;
        }
        jy1 jy1Var = this.f15442b0;
        return jy1Var == null || !Objects.equals(jy1Var.f9560o, "audio/opus") || j - j10 > 80000;
    }

    public boolean n(long j) {
        return false;
    }

    public final void n0(jy1[] jy1VarArr, s02 s02Var, long j, long j10, vz1 vz1Var) {
        iz.N(!this.J);
        this.E = s02Var;
        this.M = vz1Var;
        M();
        if (this.I == Long.MIN_VALUE) {
            this.I = j;
        }
        this.F = jy1VarArr;
        this.G = j10;
        t0(jy1VarArr, j, j10, vz1Var);
    }

    public void o(float f10, float f11) {
        this.g0 = f10;
        this.h0 = f11;
        h0(this.f15452j0);
    }

    public final s02 o0() {
        return this.E;
    }

    public final boolean p0() {
        return this.I == Long.MIN_VALUE;
    }

    public final void q() {
        try {
            ry1 ry1Var = this.f15451i0;
            if (ry1Var == null) {
                throw null;
            }
            ry1Var.zzk();
            x();
        } catch (Throwable th2) {
            x();
            throw th2;
        }
    }

    public iv1 q0() {
        return null;
    }

    public final boolean r(int i4) {
        u50 u50Var = this.f15443c;
        u50Var.f13491b = null;
        u50Var.f13492c = null;
        cu1 cu1Var = this.S;
        cu1Var.j();
        int iL = l(u50Var, cu1Var, i4 | 4);
        if (iL == -5) {
            V(u50Var);
            return true;
        }
        if (iL != -4 || !cu1Var.i(4)) {
            return false;
        }
        this.J0 = true;
        j0();
        return false;
    }

    public final void r0() {
        synchronized (this.f15439a) {
            this.O = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:131:0x0203 A[Catch: Exception -> 0x024e, TRY_LEAVE, TryCatch #1 {Exception -> 0x024e, blocks: (B:93:0x0156, B:95:0x015e, B:98:0x0193, B:105:0x01a9, B:129:0x01fd, B:131:0x0203, B:135:0x0217, B:121:0x01e3), top: B:200:0x0156 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0208 A[Catch: Exception -> 0x0112, TRY_ENTER, TRY_LEAVE, TryCatch #10 {Exception -> 0x0112, blocks: (B:76:0x010a, B:97:0x016a, B:101:0x019d, B:107:0x01af, B:109:0x01b7, B:111:0x01bf, B:113:0x01c7, B:115:0x01cf, B:117:0x01d7, B:134:0x0208, B:138:0x0225, B:140:0x022b, B:142:0x022f, B:144:0x023b, B:123:0x01ed, B:125:0x01f7, B:90:0x0128), top: B:216:0x010a }] */
    /* JADX WARN: Code duplicated, block: B:142:0x022f A[Catch: Exception -> 0x0112, TryCatch #10 {Exception -> 0x0112, blocks: (B:76:0x010a, B:97:0x016a, B:101:0x019d, B:107:0x01af, B:109:0x01b7, B:111:0x01bf, B:113:0x01c7, B:115:0x01cf, B:117:0x01d7, B:134:0x0208, B:138:0x0225, B:140:0x022b, B:142:0x022f, B:144:0x023b, B:123:0x01ed, B:125:0x01f7, B:90:0x0128), top: B:216:0x010a }] */
    /* JADX WARN: Code duplicated, block: B:173:0x02b6 A[Catch: wy1 -> 0x02d0, TryCatch #9 {wy1 -> 0x02d0, blocks: (B:171:0x0284, B:173:0x02b6, B:176:0x02c3, B:178:0x02cd, B:182:0x02e7, B:185:0x02ef, B:186:0x02f1, B:181:0x02d2, B:188:0x02f5, B:189:0x02f6, B:191:0x02fd, B:192:0x02fe, B:193:0x0308, B:195:0x030b), top: B:215:0x0059 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:178:0x02cd A[Catch: wy1 -> 0x02d0, TryCatch #9 {wy1 -> 0x02d0, blocks: (B:171:0x0284, B:173:0x02b6, B:176:0x02c3, B:178:0x02cd, B:182:0x02e7, B:185:0x02ef, B:186:0x02f1, B:181:0x02d2, B:188:0x02f5, B:189:0x02f6, B:191:0x02fd, B:192:0x02fe, B:193:0x0308, B:195:0x030b), top: B:215:0x0059 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x02d2 A[Catch: wy1 -> 0x02d0, TryCatch #9 {wy1 -> 0x02d0, blocks: (B:171:0x0284, B:173:0x02b6, B:176:0x02c3, B:178:0x02cd, B:182:0x02e7, B:185:0x02ef, B:186:0x02f1, B:181:0x02d2, B:188:0x02f5, B:189:0x02f6, B:191:0x02fd, B:192:0x02fe, B:193:0x0308, B:195:0x030b), top: B:215:0x0059 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:228:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x023b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x02ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x016a A[Catch: Exception -> 0x0112, TRY_ENTER, TRY_LEAVE, TryCatch #10 {Exception -> 0x0112, blocks: (B:76:0x010a, B:97:0x016a, B:101:0x019d, B:107:0x01af, B:109:0x01b7, B:111:0x01bf, B:113:0x01c7, B:115:0x01cf, B:117:0x01d7, B:134:0x0208, B:138:0x0225, B:140:0x022b, B:142:0x022f, B:144:0x023b, B:123:0x01ed, B:125:0x01f7, B:90:0x0128), top: B:216:0x010a }] */
    /* JADX WARN: Instruction removed from duplicated block: B:97:0x016a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.google.android.gms.internal.ads.uy1] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v11, types: [com.google.android.gms.internal.ads.yy1] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.google.android.gms.internal.ads.yy1] */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v41 */
    /* JADX WARN: Type inference failed for: r11v7, types: [com.google.android.gms.internal.ads.yy1] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.yy1] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.google.android.gms.internal.ads.yy1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayDeque] */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.google.android.gms.internal.ads.uy1] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void s() {
        jy1 jy1Var;
        boolean z2;
        Throwable th2;
        ArrayDeque arrayDeque;
        ?? r10;
        ?? r11;
        ?? r12;
        Exception exc;
        wy1 wy1Var;
        ?? diagnosticInfo;
        wy1 wy1Var2;
        ?? r13;
        ?? r14;
        long jElapsedRealtime;
        boolean z8;
        ry1 ry1Var;
        ?? r7 = this;
        x71 x71Var = r7.V0;
        py1 py1Var = r7.V;
        if (r7.f15451i0 == null && !r7.f15466x0 && (jy1Var = r7.f15440a0) != null) {
            boolean z10 = true;
            ?? r15 = 0;
            if (r7.f15446d0 == null && r7.N(jy1Var)) {
                r7.f15466x0 = false;
                r7.d0();
                String str = jy1Var.f9560o;
                if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                    py1Var.f11792k = 32;
                } else {
                    py1Var.f11792k = 1;
                }
                r7.f15466x0 = true;
                return;
            }
            sq0 sq0Var = r7.f15446d0;
            r7.f15444c0 = sq0Var;
            if (sq0Var != null) {
                HashSet hashSet = r5.f12318a;
            }
            try {
                jy1 jy1Var2 = r7.f15440a0;
                Throwable th3 = null;
                try {
                    if (jy1Var2 == null) {
                        throw null;
                    }
                    if (r7.f15456n0 == null) {
                        try {
                            ArrayList arrayListL = r7.L(r7.R, jy1Var2);
                            arrayListL.isEmpty();
                            r7.f15456n0 = new ArrayDeque();
                            if (!arrayListL.isEmpty()) {
                                r7.f15456n0.add((uy1) arrayListL.get(0));
                            }
                            r7.f15457o0 = null;
                        } catch (az1 e10) {
                            throw new wy1(jy1Var2, e10, -49998);
                        }
                    }
                    if (r7.f15456n0.isEmpty()) {
                        throw new wy1(jy1Var2, null, -49999);
                    }
                    ArrayDeque arrayDeque2 = r7.f15456n0;
                    r7 = r7;
                    if (arrayDeque2 == null) {
                        throw null;
                    }
                    while (r7.f15451i0 == null) {
                        uy1 uy1Var = (uy1) arrayDeque2.peekFirst();
                        if (uy1Var == null) {
                            throw th3;
                        }
                        r7.A(jy1Var2);
                        if (r7.t(uy1Var)) {
                            try {
                                r7.f15458p0 = uy1Var;
                                jy1 jy1Var3 = r7.f15440a0;
                                if (jy1Var3 == null) {
                                    throw th3;
                                }
                                String str2 = uy1Var.f13711a;
                                float f10 = r7.h0;
                                try {
                                    jy1[] jy1VarArr = r7.F;
                                    jy1VarArr.getClass();
                                    float fR = r7.R(f10, jy1Var3, jy1VarArr);
                                    if (fR <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                        fR = -1.0f;
                                    }
                                    r7.C.getClass();
                                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                    n8 n8VarO = r7.O(uy1Var, jy1Var3, fR);
                                    z2 = z10;
                                    try {
                                        int i4 = Build.VERSION.SDK_INT;
                                        ?? r16 = 31;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (i4 >= 31) {
                                                            th2 = th3;
                                                            try {
                                                                qw1 qw1Var = r7.f15449f;
                                                                qw1Var.getClass();
                                                                try {
                                                                    synchronized (qw1Var) {
                                                                        try {
                                                                            fl0 fl0Var = qw1Var.f12186b;
                                                                            if (fl0Var == null) {
                                                                                throw th2;
                                                                            }
                                                                            LogSessionId logSessionId = (LogSessionId) fl0Var.f8039b;
                                                                            LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
                                                                            boolean zEquals = logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE);
                                                                            r16 = logSessionId;
                                                                            if (!zEquals) {
                                                                                String str3 = "log-session-id";
                                                                                arrayDeque = arrayDeque2;
                                                                                try {
                                                                                    ((MediaFormat) n8VarO.f10802c).setString("log-session-id", logSessionId.getStringId());
                                                                                    r14 = str3;
                                                                                } catch (Exception e11) {
                                                                                    e = e11;
                                                                                    exc = e;
                                                                                    r11 = r7;
                                                                                    r12 = uy1Var;
                                                                                    yv0.E("MediaCodecRenderer", "Failed to initialize decoder: ".concat(r12.f13711a), exc);
                                                                                    arrayDeque.removeFirst();
                                                                                    String str4 = r12.f13711a;
                                                                                    int length = str4.length();
                                                                                    String string = jy1Var2.toString();
                                                                                    String strQ = s.f0.q(new StringBuilder(length + 23 + string.length()), "Decoder init failed: ", str4, ", ", string);
                                                                                    String str5 = jy1Var2.f9560o;
                                                                                    if (exc instanceof MediaCodec.CodecException) {
                                                                                        diagnosticInfo = ((MediaCodec.CodecException) exc).getDiagnosticInfo();
                                                                                    } else {
                                                                                        diagnosticInfo = th2;
                                                                                    }
                                                                                    wy1Var = new wy1(strQ, exc, str5, r12, diagnosticInfo);
                                                                                    r11.U(wy1Var);
                                                                                    wy1Var2 = r11.f15457o0;
                                                                                    if (wy1Var2 == null) {
                                                                                        r11.f15457o0 = wy1Var;
                                                                                    } else {
                                                                                        r11.f15457o0 = new wy1(wy1Var2.getMessage(), wy1Var2.getCause(), wy1Var2.f14357a, wy1Var2.f14358b, wy1Var2.f14359c);
                                                                                    }
                                                                                    if (arrayDeque.isEmpty()) {
                                                                                        throw r11.f15457o0;
                                                                                    }
                                                                                }
                                                                            }
                                                                            StringBuilder sb2 = new StringBuilder(str2.length() + 12);
                                                                            sb2.append("createCodec:");
                                                                            sb2.append(str2);
                                                                            Trace.beginSection(sb2.toString());
                                                                            ry1 ry1VarA = r7.Q.a(n8VarO);
                                                                            r7.f15451i0 = ry1VarA;
                                                                            r14 = 15;
                                                                            ry1VarA.l(new ps0((Object) r7, 15));
                                                                            Trace.endSection();
                                                                            r7.C.getClass();
                                                                            jElapsedRealtime = SystemClock.elapsedRealtime();
                                                                            if (!uy1Var.b(r7.P, jy1Var3)) {
                                                                                String strC = jy1.c(jy1Var3);
                                                                                String str6 = zr0.f15760a;
                                                                                Locale locale = Locale.US;
                                                                                yv0.A("MediaCodecRenderer", "Format exceeds selected codec's capabilities [" + strC + ", " + str2 + "]");
                                                                            }
                                                                            r7.f15455m0 = fR;
                                                                            r7.f15452j0 = jy1Var3;
                                                                            HashSet hashSet2 = r5.f12318a;
                                                                            if (i4 == 29 || !"c2.android.aac.decoder".equals(str2)) {
                                                                                z8 = false;
                                                                            } else {
                                                                                z8 = z2;
                                                                            }
                                                                            r7.f15459q0 = z8;
                                                                            String str7 = uy1Var.f13711a;
                                                                            r7.f15460r0 = ((i4 <= 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str7) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str7) || "OMX.bcm.vdec.avc.tunnel".equals(str7) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str7) || "OMX.bcm.vdec.hevc.tunnel".equals(str7) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str7))) && !("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && uy1Var.f13716f)) ? false : z2;
                                                                            if (r7.f15451i0 != null) {
                                                                                throw th2;
                                                                            }
                                                                            if (r7.D == 2) {
                                                                                r7.C.getClass();
                                                                                r7.f15462t0 = SystemClock.elapsedRealtime() + 1000;
                                                                            }
                                                                            r7.M0.f7729a++;
                                                                            long j = jElapsedRealtime - jElapsedRealtime2;
                                                                            if (i4 >= 31 && !x71Var.isEmpty()) {
                                                                                ry1Var = r7.f15451i0;
                                                                                if (ry1Var != null) {
                                                                                    throw th2;
                                                                                }
                                                                                ry1Var.a(new ArrayList(x71Var));
                                                                            }
                                                                            r10 = uy1Var;
                                                                            try {
                                                                                r7.S(str2, jElapsedRealtime, j);
                                                                                r11 = r7;
                                                                            } catch (Exception e12) {
                                                                                e = e12;
                                                                                r13 = r7;
                                                                                exc = e;
                                                                                r12 = r10;
                                                                                r11 = r13;
                                                                                yv0.E("MediaCodecRenderer", "Failed to initialize decoder: ".concat(r12.f13711a), exc);
                                                                                arrayDeque.removeFirst();
                                                                                String str8 = r12.f13711a;
                                                                                int length2 = str8.length();
                                                                                String string2 = jy1Var2.toString();
                                                                                String strQ2 = s.f0.q(new StringBuilder(length2 + 23 + string2.length()), "Decoder init failed: ", str8, ", ", string2);
                                                                                String str9 = jy1Var2.f9560o;
                                                                                if (exc instanceof MediaCodec.CodecException) {
                                                                                    diagnosticInfo = ((MediaCodec.CodecException) exc).getDiagnosticInfo();
                                                                                } else {
                                                                                    diagnosticInfo = th2;
                                                                                }
                                                                                wy1Var = new wy1(strQ2, exc, str9, r12, diagnosticInfo);
                                                                                r11.U(wy1Var);
                                                                                wy1Var2 = r11.f15457o0;
                                                                                if (wy1Var2 == null) {
                                                                                    r11.f15457o0 = wy1Var;
                                                                                } else {
                                                                                    r11.f15457o0 = new wy1(wy1Var2.getMessage(), wy1Var2.getCause(), wy1Var2.f14357a, wy1Var2.f14358b, wy1Var2.f14359c);
                                                                                }
                                                                                if (arrayDeque.isEmpty()) {
                                                                                    throw r11.f15457o0;
                                                                                }
                                                                            }
                                                                            r7 = r11;
                                                                            z10 = z2;
                                                                            th3 = th2;
                                                                            arrayDeque2 = arrayDeque;
                                                                        } catch (Throwable th4) {
                                                                            th = th4;
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                }
                                                            } catch (Exception e13) {
                                                                e = e13;
                                                                arrayDeque = arrayDeque2;
                                                            }
                                                        } else {
                                                            th2 = th3;
                                                        }
                                                        r7.C.getClass();
                                                        jElapsedRealtime = SystemClock.elapsedRealtime();
                                                        if (!uy1Var.b(r7.P, jy1Var3)) {
                                                            String strC2 = jy1.c(jy1Var3);
                                                            String str10 = zr0.f15760a;
                                                            Locale locale2 = Locale.US;
                                                            yv0.A("MediaCodecRenderer", "Format exceeds selected codec's capabilities [" + strC2 + ", " + str2 + "]");
                                                        }
                                                        r7.f15455m0 = fR;
                                                        r7.f15452j0 = jy1Var3;
                                                        HashSet hashSet3 = r5.f12318a;
                                                        if (i4 == 29) {
                                                            z8 = false;
                                                        } else {
                                                            z8 = false;
                                                        }
                                                        r7.f15459q0 = z8;
                                                        String str11 = uy1Var.f13711a;
                                                        r7.f15460r0 = ((i4 <= 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str11) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str11) || "OMX.bcm.vdec.avc.tunnel".equals(str11) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str11) || "OMX.bcm.vdec.hevc.tunnel".equals(str11) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str11))) && !("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && uy1Var.f13716f)) ? false : z2;
                                                        if (r7.f15451i0 != null) {
                                                            throw th2;
                                                        }
                                                        if (r7.D == 2) {
                                                            r7.C.getClass();
                                                            r7.f15462t0 = SystemClock.elapsedRealtime() + 1000;
                                                        }
                                                        r7.M0.f7729a++;
                                                        long j10 = jElapsedRealtime - jElapsedRealtime2;
                                                        if (i4 >= 31) {
                                                            ry1Var = r7.f15451i0;
                                                            if (ry1Var != null) {
                                                                throw th2;
                                                            }
                                                            ry1Var.a(new ArrayList(x71Var));
                                                        }
                                                        r10 = uy1Var;
                                                        r7.S(str2, jElapsedRealtime, j10);
                                                        r11 = r7;
                                                        r7 = r11;
                                                        z10 = z2;
                                                        th3 = th2;
                                                        arrayDeque2 = arrayDeque;
                                                    } catch (Exception e14) {
                                                        e = e14;
                                                        r10 = uy1Var;
                                                        r13 = r7;
                                                    }
                                                    Trace.endSection();
                                                } catch (Exception e15) {
                                                    e = e15;
                                                }
                                                StringBuilder sb3 = new StringBuilder(str2.length() + 12);
                                                sb3.append("createCodec:");
                                                sb3.append(str2);
                                                Trace.beginSection(sb3.toString());
                                                ry1 ry1VarA2 = r7.Q.a(n8VarO);
                                                r7.f15451i0 = ry1VarA2;
                                                r14 = 15;
                                                ry1VarA2.l(new ps0((Object) r7, 15));
                                            } catch (Exception e16) {
                                                e = e16;
                                                r10 = i4;
                                                r13 = r14;
                                            }
                                        } catch (Throwable th6) {
                                            Trace.endSection();
                                            throw th6;
                                        }
                                        arrayDeque = arrayDeque2;
                                        r14 = r16;
                                    } catch (Exception e17) {
                                        e = e17;
                                        r13 = r7;
                                        r10 = uy1Var;
                                        th2 = th3;
                                        arrayDeque = arrayDeque2;
                                    }
                                } catch (Exception e18) {
                                    e = e18;
                                    z2 = z10;
                                    th2 = th3;
                                    arrayDeque = arrayDeque2;
                                }
                            } catch (Exception e19) {
                                e = e19;
                                z2 = z10;
                                th2 = th3;
                                arrayDeque = arrayDeque2;
                            }
                            r10 = uy1Var;
                            r13 = r7;
                            exc = e;
                            r12 = r10;
                            r11 = r13;
                            yv0.E("MediaCodecRenderer", "Failed to initialize decoder: ".concat(r12.f13711a), exc);
                            arrayDeque.removeFirst();
                            String str12 = r12.f13711a;
                            int length3 = str12.length();
                            String string3 = jy1Var2.toString();
                            String strQ3 = s.f0.q(new StringBuilder(length3 + 23 + string3.length()), "Decoder init failed: ", str12, ", ", string3);
                            String str13 = jy1Var2.f9560o;
                            if (exc instanceof MediaCodec.CodecException) {
                                diagnosticInfo = ((MediaCodec.CodecException) exc).getDiagnosticInfo();
                            } else {
                                diagnosticInfo = th2;
                            }
                            wy1Var = new wy1(strQ3, exc, str13, r12, diagnosticInfo);
                            r11.U(wy1Var);
                            wy1Var2 = r11.f15457o0;
                            if (wy1Var2 == null) {
                                r11.f15457o0 = wy1Var;
                            } else {
                                r11.f15457o0 = new wy1(wy1Var2.getMessage(), wy1Var2.getCause(), wy1Var2.f14357a, wy1Var2.f14358b, wy1Var2.f14359c);
                            }
                            if (arrayDeque.isEmpty()) {
                                throw r11.f15457o0;
                            }
                            r7 = r11;
                            z10 = z2;
                            th3 = th2;
                            arrayDeque2 = arrayDeque;
                        }
                    }
                    r7.f15456n0 = th3;
                } catch (wy1 e20) {
                    e = e20;
                    throw r15.k(e, jy1Var, false, 4001);
                }
            } catch (wy1 e21) {
                e = e21;
                r15 = r7;
                throw r15.k(e, jy1Var, false, 4001);
            }
        }
    }

    public abstract void s0(boolean z2, boolean z8);

    public boolean t(uy1 uy1Var) {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        if (r2 >= r0) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void t0(com.google.android.gms.internal.ads.jy1[] r13, long r14, long r16, com.google.android.gms.internal.ads.vz1 r18) {
        /*
            r12 = this;
            long r7 = r12.N
            com.google.android.gms.internal.ads.s02 r13 = r12.E
            r13.getClass()
            int r9 = r13.zzg()
            com.google.android.gms.internal.ads.xy1 r13 = r12.N0
            long r0 = r13.f14668c
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r13 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r13 != 0) goto L30
            com.google.android.gms.internal.ads.xy1 r0 = new com.google.android.gms.internal.ads.xy1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3 = r14
            r5 = r16
            r0.<init>(r1, r3, r5, r7, r9)
            r12.k0(r0)
            boolean r13 = r12.Q0
            if (r13 == 0) goto L63
            r12.X()
            return
        L30:
            java.util.ArrayDeque r13 = r12.X
            boolean r0 = r13.isEmpty()
            if (r0 == 0) goto L64
            long r0 = r12.H0
            int r2 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r2 == 0) goto L48
            long r2 = r12.O0
            int r4 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r4 == 0) goto L64
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto L64
        L48:
            com.google.android.gms.internal.ads.xy1 r0 = new com.google.android.gms.internal.ads.xy1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3 = r14
            r5 = r16
            r0.<init>(r1, r3, r5, r7, r9)
            r12.k0(r0)
            com.google.android.gms.internal.ads.xy1 r13 = r12.N0
            long r0 = r13.f14668c
            int r13 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r13 == 0) goto L63
            r12.X()
        L63:
            return
        L64:
            com.google.android.gms.internal.ads.xy1 r0 = new com.google.android.gms.internal.ads.xy1
            long r1 = r12.H0
            r3 = r14
            r5 = r16
            r0.<init>(r1, r3, r5, r7, r9)
            r13.add(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.yy1.t0(com.google.android.gms.internal.ads.jy1[], long, long, com.google.android.gms.internal.ads.vz1):void");
    }

    public final void u() {
        try {
            ry1 ry1Var = this.f15451i0;
            if (ry1Var != null) {
                ry1Var.zzl();
                this.M0.f7730b++;
                uy1 uy1Var = this.f15458p0;
                if (uy1Var == null) {
                    throw null;
                }
                T(uy1Var.f13711a);
            }
            this.f15451i0 = null;
            this.f15444c0 = null;
            y();
        } catch (Throwable th2) {
            this.f15451i0 = null;
            this.f15444c0 = null;
            y();
            throw th2;
        }
    }

    public boolean v() {
        int i4 = this.D0;
        if (i4 == 3 || (this.f15459q0 && !this.G0)) {
            return true;
        }
        if (i4 == 2) {
            try {
                sq0 sq0Var = this.f15446d0;
                sq0Var.getClass();
                this.f15444c0 = sq0Var;
                this.C0 = 0;
                this.D0 = 0;
            } catch (ku1 e10) {
                yv0.E("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e10);
                return true;
            }
        }
        return false;
    }

    public boolean w() {
        return this.E0;
    }

    public void x() {
        this.f15463u0 = -1;
        this.T.f7010e = null;
        this.f15464v0 = -1;
        this.f15465w0 = null;
        this.H0 = -9223372036854775807L;
        this.I0 = -9223372036854775807L;
        l0().f14673h = -9223372036854775807L;
        this.O0 = -9223372036854775807L;
        this.f15462t0 = -9223372036854775807L;
        this.F0 = false;
        this.f15461s0 = -9223372036854775807L;
        this.E0 = false;
        this.C0 = 0;
        this.D0 = 0;
        this.B0 = this.A0 ? 1 : 0;
        this.R0 = false;
        this.S0 = 0L;
    }

    public final void y() {
        x();
        this.f15456n0 = null;
        this.f15458p0 = null;
        this.f15452j0 = null;
        this.f15453k0 = null;
        this.f15454l0 = false;
        this.G0 = false;
        this.f15455m0 = -1.0f;
        this.f15459q0 = false;
        this.f15460r0 = false;
        this.A0 = false;
        this.B0 = 0;
    }

    public ty1 z(IllegalStateException illegalStateException, uy1 uy1Var) {
        return new ty1(illegalStateException, uy1Var);
    }

    public void p() {
    }

    public void A(jy1 jy1Var) {
    }

    public void B(cu1 cu1Var) {
    }

    public void b0(long j) {
    }
}
