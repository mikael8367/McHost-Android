package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.MimeTypes;
import io.github.ladysnake.pal.AbilitySource;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z0 extends yy1 {
    public static final int[] N1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean O1;
    public static boolean P1;
    public bw1 A1;
    public long B1;
    public boolean C1;
    public long D1;
    public int E1;
    public sr F1;
    public sr G1;
    public int H1;
    public int I1;
    public i1 J1;
    public long K1;
    public boolean L1;
    public int M1;
    public final Context W0;
    public final boolean X0;
    public final zu Y0;
    public final boolean Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public final k1 f15478a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public final j1 f15479b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public final u0 f15480c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public final zu f15481d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public final long f15482e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public final l1 f15483f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public final PriorityQueue f15484g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public y0 f15485h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f15486i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public boolean f15487j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public boolean f15488k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public boolean f15489l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public z1 f15490m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public boolean f15491n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public int f15492o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public List f15493p1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public Surface f15494q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public b1 f15495r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public jn0 f15496s1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public boolean f15497t1;
    public int u1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public int f15498v1;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public long f15499w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public int f15500x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public int f15501y1;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public int f15502z1;

    /* JADX WARN: Illegal instructions before constructor call */
    public z0(com.google.android.gms.common.api.internal.r rVar) {
        cv cvVar = (cv) rVar.f6035d;
        qx1 qx1Var = (qx1) rVar.f6034c;
        Context context = (Context) rVar.f6033b;
        int i4 = 2;
        super(context.getApplicationContext(), 2, cvVar, qx1Var);
        Context applicationContext = context.getApplicationContext();
        this.W0 = applicationContext;
        this.f15490m1 = null;
        Handler handler = (Handler) rVar.f6036e;
        pu1 pu1Var = (pu1) rVar.f6037f;
        zu zuVar = new zu();
        if (pu1Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        zuVar.f15778a = handler;
        zuVar.f15779b = pu1Var;
        this.Y0 = zuVar;
        this.X0 = this.f15490m1 == null;
        this.f15478a1 = new k1(applicationContext, this);
        this.f15479b1 = new j1();
        this.f15480c1 = new u0(new vf(this, i4));
        HashSet hashSet = r5.f12318a;
        this.Z0 = "NVIDIA".equals(Build.MANUFACTURER);
        this.f15496s1 = jn0.f9445c;
        this.u1 = 1;
        this.f15498v1 = 0;
        this.F1 = sr.f12910d;
        this.I1 = 0;
        this.G1 = null;
        this.H1 = AbilitySource.CONSUMABLE;
        this.K1 = -9223372036854775807L;
        zu zuVar2 = new zu();
        zuVar2.f15778a = ByteBuffer.allocateDirect(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        this.f15481d1 = zuVar2;
        this.f15484g1 = new PriorityQueue();
        this.f15482e1 = -15000L;
        this.f15483f1 = new l1();
        this.A1 = null;
    }

    public static int B0(uy1 uy1Var, jy1 jy1Var) {
        int i4 = jy1Var.f9561p;
        if (i4 == -1) {
            return y0(uy1Var, jy1Var);
        }
        List list = jy1Var.f9563r;
        int size = list.size();
        int length = 0;
        for (int i10 = 0; i10 < size; i10++) {
            length += ((byte[]) list.get(i10)).length;
        }
        return i4 + length;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x0132  */
    /* JADX WARN: Code duplicated, block: B:105:0x013c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0146  */
    /* JADX WARN: Code duplicated, block: B:111:0x0150  */
    /* JADX WARN: Code duplicated, block: B:114:0x015a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0164  */
    /* JADX WARN: Code duplicated, block: B:120:0x016e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0178  */
    /* JADX WARN: Code duplicated, block: B:126:0x0182  */
    /* JADX WARN: Code duplicated, block: B:129:0x018c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0196  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:138:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:144:0x01be  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:153:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:159:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:162:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:165:0x0204  */
    /* JADX WARN: Code duplicated, block: B:168:0x020e  */
    /* JADX WARN: Code duplicated, block: B:171:0x0218  */
    /* JADX WARN: Code duplicated, block: B:174:0x0222  */
    /* JADX WARN: Code duplicated, block: B:177:0x022c  */
    /* JADX WARN: Code duplicated, block: B:180:0x0236  */
    /* JADX WARN: Code duplicated, block: B:183:0x0240  */
    /* JADX WARN: Code duplicated, block: B:186:0x024a  */
    /* JADX WARN: Code duplicated, block: B:189:0x0254  */
    /* JADX WARN: Code duplicated, block: B:192:0x025e  */
    /* JADX WARN: Code duplicated, block: B:195:0x0268  */
    /* JADX WARN: Code duplicated, block: B:198:0x0272  */
    /* JADX WARN: Code duplicated, block: B:201:0x027c  */
    /* JADX WARN: Code duplicated, block: B:204:0x0286  */
    /* JADX WARN: Code duplicated, block: B:207:0x0290  */
    /* JADX WARN: Code duplicated, block: B:210:0x029a  */
    /* JADX WARN: Code duplicated, block: B:213:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:216:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:219:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:222:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:225:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:228:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:231:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:234:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:237:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:240:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:243:0x0308  */
    /* JADX WARN: Code duplicated, block: B:246:0x0312  */
    /* JADX WARN: Code duplicated, block: B:249:0x031c  */
    /* JADX WARN: Code duplicated, block: B:252:0x0326  */
    /* JADX WARN: Code duplicated, block: B:255:0x0330  */
    /* JADX WARN: Code duplicated, block: B:258:0x033a  */
    /* JADX WARN: Code duplicated, block: B:261:0x0344  */
    /* JADX WARN: Code duplicated, block: B:264:0x034e  */
    /* JADX WARN: Code duplicated, block: B:267:0x0358  */
    /* JADX WARN: Code duplicated, block: B:270:0x0362  */
    /* JADX WARN: Code duplicated, block: B:273:0x036c  */
    /* JADX WARN: Code duplicated, block: B:276:0x0376  */
    /* JADX WARN: Code duplicated, block: B:279:0x0380  */
    /* JADX WARN: Code duplicated, block: B:282:0x038a  */
    /* JADX WARN: Code duplicated, block: B:285:0x0394  */
    /* JADX WARN: Code duplicated, block: B:288:0x039e  */
    /* JADX WARN: Code duplicated, block: B:291:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:294:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:297:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:300:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:303:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:306:0x03da  */
    /* JADX WARN: Code duplicated, block: B:309:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:312:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:315:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:318:0x0402  */
    /* JADX WARN: Code duplicated, block: B:321:0x040c  */
    /* JADX WARN: Code duplicated, block: B:324:0x0416  */
    /* JADX WARN: Code duplicated, block: B:327:0x0420  */
    /* JADX WARN: Code duplicated, block: B:330:0x042a  */
    /* JADX WARN: Code duplicated, block: B:333:0x0434  */
    /* JADX WARN: Code duplicated, block: B:336:0x043e  */
    /* JADX WARN: Code duplicated, block: B:339:0x0448  */
    /* JADX WARN: Code duplicated, block: B:342:0x0452  */
    /* JADX WARN: Code duplicated, block: B:345:0x045c  */
    /* JADX WARN: Code duplicated, block: B:348:0x0466  */
    /* JADX WARN: Code duplicated, block: B:351:0x0470  */
    /* JADX WARN: Code duplicated, block: B:354:0x047a  */
    /* JADX WARN: Code duplicated, block: B:357:0x0484  */
    /* JADX WARN: Code duplicated, block: B:360:0x048e  */
    /* JADX WARN: Code duplicated, block: B:363:0x0498  */
    /* JADX WARN: Code duplicated, block: B:366:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:369:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:372:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:375:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:378:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:381:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:384:0x04de  */
    /* JADX WARN: Code duplicated, block: B:387:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:390:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:393:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:396:0x0506  */
    /* JADX WARN: Code duplicated, block: B:399:0x0510  */
    /* JADX WARN: Code duplicated, block: B:402:0x051a  */
    /* JADX WARN: Code duplicated, block: B:405:0x0524  */
    /* JADX WARN: Code duplicated, block: B:408:0x052e  */
    /* JADX WARN: Code duplicated, block: B:411:0x0538  */
    /* JADX WARN: Code duplicated, block: B:414:0x0542  */
    /* JADX WARN: Code duplicated, block: B:417:0x054c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:420:0x0556  */
    /* JADX WARN: Code duplicated, block: B:423:0x0560  */
    /* JADX WARN: Code duplicated, block: B:426:0x056a  */
    /* JADX WARN: Code duplicated, block: B:429:0x0574  */
    /* JADX WARN: Code duplicated, block: B:432:0x057e  */
    /* JADX WARN: Code duplicated, block: B:435:0x0588  */
    /* JADX WARN: Code duplicated, block: B:438:0x0592  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077 A[Catch: all -> 0x0070, TRY_ENTER, TryCatch #0 {, blocks: (B:7:0x000d, B:509:0x0672, B:10:0x0013, B:12:0x001c, B:508:0x066e, B:43:0x0077, B:46:0x0082, B:78:0x00e1, B:501:0x065a), top: B:514:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:441:0x059c  */
    /* JADX WARN: Code duplicated, block: B:444:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:447:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:450:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:453:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:456:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:459:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:462:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:465:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:468:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082 A[Catch: all -> 0x0070, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000d, B:509:0x0672, B:10:0x0013, B:12:0x001c, B:508:0x066e, B:43:0x0077, B:46:0x0082, B:78:0x00e1, B:501:0x065a), top: B:514:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:471:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:474:0x0608  */
    /* JADX WARN: Code duplicated, block: B:477:0x0611  */
    /* JADX WARN: Code duplicated, block: B:480:0x061a  */
    /* JADX WARN: Code duplicated, block: B:483:0x0623  */
    /* JADX WARN: Code duplicated, block: B:486:0x062c  */
    /* JADX WARN: Code duplicated, block: B:489:0x0635  */
    /* JADX WARN: Code duplicated, block: B:492:0x063e  */
    /* JADX WARN: Code duplicated, block: B:495:0x0647  */
    /* JADX WARN: Code duplicated, block: B:498:0x0650  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:501:0x065a A[Catch: all -> 0x0070, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000d, B:509:0x0672, B:10:0x0013, B:12:0x001c, B:508:0x066e, B:43:0x0077, B:46:0x0082, B:78:0x00e1, B:501:0x065a), top: B:514:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:505:0x0664  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1 A[Catch: all -> 0x0070, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000d, B:509:0x0672, B:10:0x0013, B:12:0x001c, B:508:0x066e, B:43:0x0077, B:46:0x0082, B:78:0x00e1, B:501:0x065a), top: B:514:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:81:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:87:0x0100  */
    /* JADX WARN: Code duplicated, block: B:90:0x010a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0114  */
    /* JADX WARN: Code duplicated, block: B:96:0x011e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0128  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:327:0x0420
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final boolean C0(java.lang.String r5) {
        /*
            Method dump skipped, instruction units count: 2290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.z0.C0(java.lang.String):boolean");
    }

    public static List D0(Context context, qx1 qx1Var, jy1 jy1Var, boolean z2, boolean z8) {
        List listA;
        String str = jy1Var.f9560o;
        if (str == null) {
            return r71.f12346e;
        }
        if ("video/dolby-vision".equals(str) && !hf1.j(context)) {
            String strD = dz1.d(jy1Var);
            if (strD == null) {
                listA = r71.f12346e;
            } else {
                qx1Var.getClass();
                listA = dz1.a(strD, z2, z8);
            }
            if (!listA.isEmpty()) {
                return listA;
            }
        }
        return dz1.b(qx1Var, jy1Var, z2, z8);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005c, code lost:
    
        if (r3.equals("video/x-vnd.on2.vp8") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a4, code lost:
    
        if (r3.equals("video/mp4v-es") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00bc, code lost:
    
        if (r3.equals(com.unity3d.services.core.device.MimeTypes.VIDEO_AV1) != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c5, code lost:
    
        if (r3.equals("video/3gpp") != false) goto L57;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int y0(com.google.android.gms.internal.ads.uy1 r8, com.google.android.gms.internal.ads.jy1 r9) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.z0.y0(com.google.android.gms.internal.ads.uy1, com.google.android.gms.internal.ads.jy1):int");
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void A(jy1 jy1Var) throws ku1 {
        z1 z1Var = this.f15490m1;
        if (z1Var == null || z1Var.zze()) {
            return;
        }
        try {
            z1Var.e0(jy1Var);
        } catch (y1 e10) {
            throw k(e10, jy1Var, false, 7000);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Surface A0(uy1 uy1Var) {
        boolean z2;
        a1 a1Var;
        int i4;
        RuntimeException runtimeException;
        Error error;
        z1 z1Var = this.f15490m1;
        if (z1Var != null) {
            return z1Var.zzk();
        }
        Surface surface = this.f15494q1;
        if (surface != null) {
            return surface;
        }
        if (Build.VERSION.SDK_INT >= 35 && uy1Var.f13718h) {
            return null;
        }
        boolean z8 = false;
        iz.N(!C0(uy1Var.f13711a) && (!uy1Var.f13716f || b1.a()));
        b1 b1Var = this.f15495r1;
        if (b1Var != null) {
            if (b1Var.f6404a != uy1Var.f13716f && b1Var != null) {
                b1Var.release();
                this.f15495r1 = null;
            }
        }
        if (this.f15495r1 == null) {
            boolean z10 = uy1Var.f13716f;
            if (z10) {
                if (!b1.a()) {
                    z2 = false;
                }
                iz.N(z2);
                a1Var = new a1("ExoPlayer:PlaceholderSurface");
                if (z10) {
                    i4 = b1.f6402d;
                } else {
                    i4 = 0;
                }
                a1Var.start();
                Handler handler = new Handler(a1Var.getLooper(), a1Var);
                a1Var.f6079b = handler;
                a1Var.f6078a = new gd0(handler);
                synchronized (a1Var) {
                    a1Var.f6079b.obtainMessage(1, i4, 0).sendToTarget();
                    while (a1Var.f6082e == null && a1Var.f6081d == null && a1Var.f6080c == null) {
                        try {
                            a1Var.wait();
                        } catch (InterruptedException unused) {
                            z8 = true;
                        }
                    }
                }
                if (z8) {
                    Thread.currentThread().interrupt();
                }
                runtimeException = a1Var.f6081d;
                if (runtimeException == null) {
                    throw runtimeException;
                }
                error = a1Var.f6080c;
                if (error == null) {
                    throw error;
                }
                b1 b1Var2 = a1Var.f6082e;
                b1Var2.getClass();
                this.f15495r1 = b1Var2;
            } else {
                int i10 = b1.f6402d;
            }
            z2 = true;
            iz.N(z2);
            a1Var = new a1("ExoPlayer:PlaceholderSurface");
            if (z10) {
                i4 = b1.f6402d;
            } else {
                i4 = 0;
            }
            a1Var.start();
            Handler handler2 = new Handler(a1Var.getLooper(), a1Var);
            a1Var.f6079b = handler2;
            a1Var.f6078a = new gd0(handler2);
            synchronized (a1Var) {
                a1Var.f6079b.obtainMessage(1, i4, 0).sendToTarget();
                while (a1Var.f6082e == null) {
                    a1Var.wait();
                }
                if (z8) {
                    Thread.currentThread().interrupt();
                }
                runtimeException = a1Var.f6081d;
                if (runtimeException == null) {
                    throw runtimeException;
                }
                error = a1Var.f6080c;
                if (error == null) {
                    throw error;
                }
                b1 b1Var3 = a1Var.f6082e;
                b1Var3.getClass();
                this.f15495r1 = b1Var3;
            }
        }
        return this.f15495r1;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    @Override // com.google.android.gms.internal.ads.yy1
    public final void B(cu1 cu1Var) {
        zu zuVar;
        bm1 bm1Var;
        uy1 uy1Var = this.f15458p0;
        uy1Var.getClass();
        String str = uy1Var.f13712b;
        ByteBuffer byteBuffer = cu1Var.f7010e;
        if (byteBuffer != null) {
            boolean zEquals = str.equals(MimeTypes.VIDEO_AV1);
            if (!byteBuffer.isReadOnly()) {
                jy1 jy1Var = this.f15452j0;
                boolean z2 = (jy1Var == null || (bm1Var = jy1Var.F) == null || bm1Var.f6601e <= 8) ? false : true;
                boolean zEquals2 = str.equals(MimeTypes.VIDEO_H265);
                if (this.f15489l1) {
                    if (zEquals) {
                        yv0.B(byteBuffer, false);
                        zuVar = this.f15481d1;
                        if (zuVar != null) {
                            int iPosition = byteBuffer.position();
                            int i4 = iPosition + UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
                            int iLimit = byteBuffer.limit();
                            byteBuffer.limit(Math.min(iLimit, i4));
                            ByteBuffer byteBuffer2 = (ByteBuffer) zuVar.f15778a;
                            byteBuffer2.clear();
                            byteBuffer2.put(byteBuffer);
                            byteBuffer2.flip();
                            byteBuffer.position(iPosition);
                            byteBuffer.limit(iLimit);
                        }
                    } else if (zEquals2) {
                        r41.B(byteBuffer, false);
                    }
                } else if (z2 && this.f15487j1) {
                    if (zEquals) {
                        yv0.B(byteBuffer, true);
                        zuVar = this.f15481d1;
                        if (zuVar != null) {
                            int iPosition2 = byteBuffer.position();
                            int i10 = iPosition2 + UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
                            int iLimit2 = byteBuffer.limit();
                            byteBuffer.limit(Math.min(iLimit2, i10));
                            ByteBuffer byteBuffer3 = (ByteBuffer) zuVar.f15778a;
                            byteBuffer3.clear();
                            byteBuffer3.put(byteBuffer);
                            byteBuffer3.flip();
                            byteBuffer.position(iPosition2);
                            byteBuffer.limit(iLimit2);
                        }
                    } else if (zEquals2) {
                        r41.B(byteBuffer, true);
                    }
                } else if (zEquals) {
                    zuVar = this.f15481d1;
                    if (zuVar != null) {
                        int iPosition3 = byteBuffer.position();
                        int i11 = iPosition3 + UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
                        int iLimit3 = byteBuffer.limit();
                        byteBuffer.limit(Math.min(iLimit3, i11));
                        ByteBuffer byteBuffer4 = (ByteBuffer) zuVar.f15778a;
                        byteBuffer4.clear();
                        byteBuffer4.put(byteBuffer);
                        byteBuffer4.flip();
                        byteBuffer.position(iPosition3);
                        byteBuffer.limit(iLimit3);
                    }
                }
            } else if (zEquals) {
                zuVar = this.f15481d1;
                if (zuVar != null && cu1Var.i(1)) {
                    int iPosition4 = byteBuffer.position();
                    int i12 = iPosition4 + UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
                    int iLimit4 = byteBuffer.limit();
                    byteBuffer.limit(Math.min(iLimit4, i12));
                    ByteBuffer byteBuffer5 = (ByteBuffer) zuVar.f15778a;
                    byteBuffer5.clear();
                    byteBuffer5.put(byteBuffer);
                    byteBuffer5.flip();
                    byteBuffer.position(iPosition4);
                    byteBuffer.limit(iLimit4);
                }
            }
        }
        this.M1 = 0;
        int iC = C(cu1Var);
        if (Build.VERSION.SDK_INT < 34 || (iC & 32) == 0) {
            this.f15502z1++;
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final int C(cu1 cu1Var) {
        return (Build.VERSION.SDK_INT < 34 || this.A1 == null || cu1Var.f7011f >= this.H || F0(cu1Var)) ? 0 : 32;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x00ef A[ADDED_TO_REGION, EDGE_INSN: B:101:0x00ef->B:72:0x00ef BREAK  A[LOOP:0: B:46:0x00a5->B:71:0x00ec], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:90:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0141  */
    @Override // com.google.android.gms.internal.ads.yy1
    public final boolean D(cu1 cu1Var) {
        boolean z2;
        ByteBuffer byteBuffer;
        int iLimit;
        k71 k71Var;
        p6 p6Var;
        boolean z8 = false;
        if (!F0(cu1Var)) {
            long j = cu1Var.f7011f;
            boolean z10 = j < this.H;
            l1 l1Var = this.f15483f1;
            if (l1Var != null) {
                long j10 = l1Var.f10004a;
                long j11 = j10 == -9223372036854775807L ? -9223372036854775807L : (long) (((j - j10) * l1Var.f10006c) + l1Var.f10005b);
                if (j11 == -9223372036854775807L || j11 >= this.f15482e1) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                z2 = false;
            }
            if ((z10 || z2) && !cu1Var.i(268435456)) {
                if (!cu1Var.i(67108864)) {
                    zu zuVar = this.f15481d1;
                    if (zuVar != null) {
                        ByteBuffer byteBuffer2 = (ByteBuffer) zuVar.f15778a;
                        uy1 uy1Var = this.f15458p0;
                        uy1Var.getClass();
                        if (uy1Var.f13712b.equals(MimeTypes.VIDEO_AV1) && (byteBuffer = cu1Var.f7010e) != null) {
                            boolean z11 = z10 || this.M1 <= 0;
                            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                            byteBufferAsReadOnlyBuffer.flip();
                            if (byteBuffer2.hasRemaining()) {
                                zuVar.v(hf1.e(byteBuffer2));
                                byteBuffer2.position(byteBuffer2.limit());
                            }
                            ArrayList arrayListE = hf1.e(byteBufferAsReadOnlyBuffer);
                            zuVar.v(arrayListE);
                            int size = arrayListE.size() - 1;
                            int i4 = 0;
                            while (size >= 0) {
                                t61 t61Var = (t61) arrayListE.get(size);
                                int i10 = t61Var.f13144a;
                                if (i10 != 2 && i10 != 15) {
                                    if (i10 == 3) {
                                        if (!z11) {
                                            break;
                                        }
                                        i10 = 3;
                                        if (i10 != 6) {
                                            p6Var = new p6(k71Var, t61Var);
                                            if (p6Var != null) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                        }
                                        p6Var = new p6(k71Var, t61Var);
                                        if (p6Var != null) {
                                            break;
                                        }
                                        break;
                                        break;
                                    }
                                    if ((i10 != 6 && i10 != 3) || (k71Var = (k71) zuVar.f15779b) == null) {
                                        break;
                                    }
                                    try {
                                        p6Var = new p6(k71Var, t61Var);
                                    } catch (f61 unused) {
                                        p6Var = null;
                                    }
                                    if (p6Var != null || p6Var.f11534b) {
                                        break;
                                    }
                                }
                                if (((t61) arrayListE.get(size)).f13144a == 6 || ((t61) arrayListE.get(size)).f13144a == 3) {
                                    i4++;
                                }
                                size--;
                            }
                            if (i4 > 1 || size + 1 >= 8) {
                                iLimit = byteBufferAsReadOnlyBuffer.limit();
                            } else {
                                iLimit = size >= 0 ? ((t61) arrayListE.get(size)).f13145b.limit() : byteBufferAsReadOnlyBuffer.position();
                            }
                            if (iLimit == 0) {
                                cu1Var.j();
                            } else if (iLimit != byteBufferAsReadOnlyBuffer.limit()) {
                                y0 y0Var = this.f15485h1;
                                y0Var.getClass();
                                if (y0Var.f14687c + iLimit < byteBufferAsReadOnlyBuffer.capacity() && !cu1Var.i(1073741824)) {
                                    ByteBuffer byteBuffer3 = cu1Var.f7010e;
                                    byteBuffer3.getClass();
                                    byteBuffer3.position(iLimit);
                                }
                            }
                        }
                    }
                    if (z8) {
                        if (!z10) {
                            this.M1++;
                        }
                        this.f15484g1.add(Long.valueOf(cu1Var.f7011f));
                    }
                    return z8;
                }
                cu1Var.j();
                z8 = true;
                if (z8) {
                    if (!z10) {
                        this.M1++;
                    }
                    this.f15484g1.add(Long.valueOf(cu1Var.f7011f));
                }
                return z8;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void E(long j, long j10) throws ku1 {
        z1 z1Var = this.f15490m1;
        if (z1Var != null) {
            try {
                z1Var.V(j, j10);
            } catch (y1 e10) {
                throw k(e10, e10.f14699a, false, 7001);
            }
        }
        super.E(j, j10);
    }

    public final void E0(Object obj) {
        Handler handler;
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        Surface surface2 = this.f15494q1;
        zu zuVar = this.Y0;
        if (surface2 == surface) {
            if (surface != null) {
                sr srVar = this.G1;
                if (srVar != null) {
                    zuVar.w(srVar);
                }
                Surface surface3 = this.f15494q1;
                if (surface3 == null || !this.f15497t1 || (handler = (Handler) zuVar.f15778a) == null) {
                    return;
                }
                handler.post(new u1(zuVar, surface3, SystemClock.elapsedRealtime()));
                return;
            }
            return;
        }
        this.f15494q1 = surface;
        z1 z1Var = this.f15490m1;
        k1 k1Var = this.f15478a1;
        if (z1Var == null) {
            k1Var.c(surface);
        }
        boolean z2 = false;
        this.f15497t1 = false;
        int i4 = this.D;
        ry1 ry1Var = this.f15451i0;
        if (ry1Var != null) {
            if (this.f15490m1 == null) {
                uy1 uy1Var = this.f15458p0;
                uy1Var.getClass();
                if (!z0(uy1Var) || this.f15486i1) {
                    u();
                    s();
                } else {
                    Surface surfaceA0 = A0(uy1Var);
                    if (surfaceA0 != null) {
                        ry1Var.d(surfaceA0);
                    } else {
                        if (Build.VERSION.SDK_INT < 35) {
                            throw new IllegalStateException();
                        }
                        ry1Var.zzo();
                    }
                    z2 = true;
                }
            } else {
                z2 = true;
            }
        }
        if (surface != null) {
            sr srVar2 = this.G1;
            if (srVar2 != null) {
                zuVar.w(srVar2);
            }
        } else {
            this.G1 = null;
            z1 z1Var2 = this.f15490m1;
            if (z1Var2 != null) {
                z1Var2.a();
            }
        }
        if (i4 == 2) {
            z1 z1Var3 = this.f15490m1;
            if (z1Var3 != null) {
                z1Var3.a0(z2);
            } else {
                k1Var.getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    @Override // com.google.android.gms.internal.ads.yy1
    public final boolean F() {
        boolean zZzc;
        boolean z2 = false;
        if (this.f15440a0 != null) {
            if (p0()) {
                zZzc = this.J;
            } else {
                s02 s02Var = this.E;
                s02Var.getClass();
                zZzc = s02Var.zzc();
            }
            if (zZzc) {
                z2 = true;
            } else {
                if (this.f15464v0 >= 0) {
                    z2 = true;
                } else if (this.f15462t0 != -9223372036854775807L) {
                    this.C.getClass();
                    if (SystemClock.elapsedRealtime() < this.f15462t0) {
                        z2 = true;
                    }
                }
            }
        }
        z1 z1Var = this.f15490m1;
        if (z1Var != null) {
            return z1Var.F(z2);
        }
        if (z2 && this.f15451i0 == null) {
            return true;
        }
        return this.f15478a1.d(z2);
    }

    public final boolean F0(cu1 cu1Var) {
        if (p0() || cu1Var.i(536870912)) {
            return true;
        }
        long j = this.N;
        return j == -9223372036854775807L || j - (cu1Var.f7011f - this.N0.f14668c) <= 100000;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final boolean G() {
        if (!this.K0) {
            return false;
        }
        z1 z1Var = this.f15490m1;
        return z1Var == null || z1Var.zzj();
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final int J(qx1 qx1Var, jy1 jy1Var) {
        boolean z2;
        String str = jy1Var.f9560o;
        if (!ea.b(str)) {
            return 128;
        }
        int i4 = 0;
        boolean z8 = jy1Var.f9564s != null;
        Context context = this.W0;
        List listD0 = D0(context, qx1Var, jy1Var, z8, false);
        if (z8 && listD0.isEmpty()) {
            listD0 = D0(context, qx1Var, jy1Var, false, false);
        }
        if (listD0.isEmpty()) {
            return 129;
        }
        if (jy1Var.P != 0) {
            return 130;
        }
        uy1 uy1Var = (uy1) listD0.get(0);
        boolean zB = uy1Var.b(context, jy1Var);
        if (!zB) {
            int i10 = 1;
            while (true) {
                if (i10 >= listD0.size()) {
                    z2 = true;
                    break;
                }
                uy1 uy1Var2 = (uy1) listD0.get(i10);
                if (uy1Var2.b(context, jy1Var)) {
                    zB = true;
                    z2 = false;
                    uy1Var = uy1Var2;
                    break;
                }
                i10++;
            }
        } else {
            z2 = true;
            break;
        }
        int i11 = true != zB ? 3 : 4;
        int i12 = true != uy1Var.c(jy1Var) ? 8 : 16;
        int i13 = true != uy1Var.f13717g ? 0 : 64;
        int i14 = true != z2 ? 0 : 128;
        if ("video/dolby-vision".equals(str) && !hf1.j(context)) {
            i14 = 256;
        }
        if (zB) {
            List listD1 = D0(context, qx1Var, jy1Var, z8, true);
            if (!listD1.isEmpty()) {
                HashMap map = dz1.f7480a;
                ArrayList arrayList = new ArrayList(listD1);
                Collections.sort(arrayList, new bz1(new bc0(24, context, jy1Var)));
                uy1 uy1Var3 = (uy1) arrayList.get(0);
                if (uy1Var3.b(context, jy1Var) && uy1Var3.c(jy1Var)) {
                    i4 = 32;
                }
            }
        }
        return i11 | i12 | i4 | i13 | i14;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final ArrayList L(qx1 qx1Var, jy1 jy1Var) {
        Context context = this.W0;
        List listD0 = D0(context, qx1Var, jy1Var, false, false);
        HashMap map = dz1.f7480a;
        ArrayList arrayList = new ArrayList(listD0);
        Collections.sort(arrayList, new bz1(new bc0(24, context, jy1Var)));
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final n8 O(uy1 uy1Var, jy1 jy1Var, float f10) {
        bm1 bm1Var;
        y0 y0Var;
        Point pointH;
        int i4;
        int i10;
        int i11;
        byte b10;
        int i12;
        Pair pairC;
        int iY0;
        jy1[] jy1VarArr = this.F;
        jy1VarArr.getClass();
        int length = jy1VarArr.length;
        int iB0 = B0(uy1Var, jy1Var);
        float f11 = jy1Var.f9571z;
        bm1 bm1Var2 = jy1Var.F;
        int i13 = jy1Var.f9568w;
        int i14 = jy1Var.f9567v;
        if (length == 1) {
            if (iB0 != -1 && (iY0 = y0(uy1Var, jy1Var)) != -1) {
                iB0 = Math.min((int) (iB0 * 1.5f), iY0);
            }
            y0Var = new y0(i14, i13, iB0, false);
            bm1Var = bm1Var2;
        } else {
            int iMax = i13;
            int iMax2 = i14;
            int i15 = 0;
            boolean z2 = false;
            while (i15 < length) {
                jy1 jy1Var2 = jy1VarArr[i15];
                if (bm1Var2 != null && jy1Var2.F == null) {
                    nx1 nx1Var = new nx1(jy1Var2);
                    nx1Var.E = bm1Var2;
                    jy1Var2 = new jy1(nx1Var);
                }
                fu1 fu1VarD = uy1Var.d(jy1Var, jy1Var2);
                jy1[] jy1VarArr2 = jy1VarArr;
                int i16 = jy1Var2.f9568w;
                if (fu1VarD.f8095d != 0) {
                    int i17 = jy1Var2.f9567v;
                    b10 = -1;
                    z2 |= i17 == -1 || i16 == -1;
                    iMax2 = Math.max(iMax2, i17);
                    iMax = Math.max(iMax, i16);
                    iB0 = Math.max(iB0, B0(uy1Var, jy1Var2));
                } else {
                    b10 = -1;
                }
                i15++;
                jy1VarArr = jy1VarArr2;
                length = length;
            }
            if (z2) {
                yv0.A("MediaCodecVideoRenderer", x8.b.b(new StringBuilder(String.valueOf(iMax2).length() + 44 + String.valueOf(iMax).length()), "Resolutions unknown. Codec max resolution: ", iMax2, "x", iMax));
                boolean z8 = i13 > i14;
                int i18 = z8 ? i13 : i14;
                int i19 = true != z8 ? i13 : i14;
                bm1Var = bm1Var2;
                int i20 = 0;
                while (true) {
                    if (i20 < 9) {
                        float f12 = i19;
                        int i21 = i20;
                        float f13 = i18;
                        int i22 = N1[i21];
                        float f14 = i22;
                        if (i22 > i18 && (i4 = (int) (f14 * (f12 / f13))) > i19) {
                            if (true != z8) {
                                i4 = i22;
                            }
                            int i23 = true == z8 ? i22 : i4;
                            boolean z10 = z8;
                            MediaCodecInfo.VideoCapabilities videoCapabilities = uy1Var.f13714d.getVideoCapabilities();
                            pointH = videoCapabilities != null ? uy1.h(videoCapabilities, i4, i23) : null;
                            if (pointH != null) {
                                i10 = i18;
                                i11 = i19;
                                if (uy1Var.e(pointH.x, pointH.y, f11)) {
                                    break;
                                }
                            } else {
                                i10 = i18;
                                i11 = i19;
                            }
                            i20 = i21 + 1;
                            z8 = z10;
                            i18 = i10;
                            i19 = i11;
                        }
                    }
                    pointH = null;
                    break;
                }
                if (pointH != null) {
                    iMax2 = Math.max(iMax2, pointH.x);
                    iMax = Math.max(iMax, pointH.y);
                    nx1 nx1Var2 = new nx1(jy1Var);
                    nx1Var2.f11044u = iMax2;
                    nx1Var2.f11045v = iMax;
                    iB0 = Math.max(iB0, y0(uy1Var, new jy1(nx1Var2)));
                    yv0.A("MediaCodecVideoRenderer", x8.b.b(new StringBuilder(s.f0.e(iMax2, 35) + String.valueOf(iMax).length()), "Codec max resolution adjusted to: ", iMax2, "x", iMax));
                }
            } else {
                bm1Var = bm1Var2;
            }
            y0Var = new y0(iMax2, iMax, iB0, false);
        }
        String str = uy1Var.f13713c;
        this.f15485h1 = y0Var;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i14);
        mediaFormat.setInteger("height", i13);
        s80.n(mediaFormat, jy1Var.f9563r);
        if (f11 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f11);
        }
        s80.x(mediaFormat, "rotation-degrees", jy1Var.A);
        if (bm1Var != null) {
            bm1 bm1Var3 = bm1Var;
            s80.x(mediaFormat, "color-transfer", bm1Var3.f6599c);
            s80.x(mediaFormat, "color-standard", bm1Var3.f6597a);
            s80.x(mediaFormat, "color-range", bm1Var3.f6598b);
            byte[] bArr = bm1Var3.f6600d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(jy1Var.f9560o) && (pairC = eb0.c(jy1Var)) != null) {
            s80.x(mediaFormat, "profile", ((Integer) pairC.first).intValue());
        }
        mediaFormat.setInteger("max-width", y0Var.f14685a);
        mediaFormat.setInteger("max-height", y0Var.f14686b);
        s80.x(mediaFormat, "max-input-size", y0Var.f14687c);
        mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
        if (f10 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f10);
        }
        if (this.Z0) {
            mediaFormat.setInteger("no-post-process", 1);
            i12 = 0;
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            i12 = 0;
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(i12, -this.H1));
        }
        g0(mediaFormat);
        Surface surfaceA0 = A0(uy1Var);
        if (this.f15490m1 != null && !zr0.l(this.W0)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new n8(uy1Var, mediaFormat, jy1Var, surfaceA0, null, 12);
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final fu1 P(uy1 uy1Var, jy1 jy1Var, jy1 jy1Var2, boolean z2) {
        int i4;
        int i10;
        int i11;
        fu1 fu1VarD = uy1Var.d(jy1Var, jy1Var2);
        int i12 = fu1VarD.f8096e;
        y0 y0Var = this.f15485h1;
        y0Var.getClass();
        if (jy1Var2.f9567v > y0Var.f14685a || jy1Var2.f9568w > y0Var.f14686b) {
            i12 |= 256;
        }
        if (B0(uy1Var, jy1Var2) > y0Var.f14687c) {
            i12 |= 64;
        }
        if (this.f15498v1 != Integer.MIN_VALUE && (i11 = Build.VERSION.SDK_INT) < 31 && (i11 != 30 || Build.MODEL.startsWith("MiTV"))) {
            float f10 = jy1Var.f9571z;
            if (f10 != -1.0f) {
                float f11 = jy1Var2.f9571z;
                if (f11 != -1.0f && (!uy1Var.f13716f || !z2)) {
                    float fMax = Math.max(f11, f10) / Math.min(f11, f10);
                    if (Math.abs(fMax - Math.round(fMax)) > 0.01f) {
                        i12 |= 65536;
                    }
                }
            }
        }
        String str = uy1Var.f13711a;
        if (i12 != 0) {
            i10 = 0;
            i4 = i12;
        } else {
            i4 = 0;
            i10 = fu1VarD.f8095d;
        }
        return new fu1(str, jy1Var, jy1Var2, i10, i4);
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final float R(float f10, jy1 jy1Var, jy1[] jy1VarArr) {
        uy1 uy1Var;
        float fB = -1.0f;
        for (jy1 jy1Var2 : jy1VarArr) {
            float f11 = jy1Var2.f9571z;
            if (f11 != -1.0f) {
                fB = Math.max(fB, f11);
            }
        }
        if (fB == -1.0f && this.f15451i0 != null) {
            u0 u0Var = this.f15480c1;
            if (u0Var.b() != -9223372036854775807L) {
                fB = 1.0E9f / u0Var.b();
            }
        }
        float f12 = fB == -1.0f ? -1.0f : fB * f10;
        if (this.A1 == null || (uy1Var = this.f15458p0) == null) {
            return f12;
        }
        int i4 = jy1Var.f9567v;
        int i10 = jy1Var.f9568w;
        float f13 = -3.4028235E38f;
        if (uy1Var.f13719i) {
            float f14 = uy1Var.f13721l;
            if (f14 != -3.4028235E38f && uy1Var.j == i4 && uy1Var.f13720k == i10) {
                f13 = f14;
            } else {
                f13 = 1024.0f;
                if (!uy1Var.e(i4, i10, 1024.0d)) {
                    float f15 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    while (true) {
                        float f16 = f13 - f15;
                        if (Math.abs(f16) <= 5.0f) {
                            break;
                        }
                        float f17 = (f16 / 2.0f) + f15;
                        boolean zE = uy1Var.e(i4, i10, f17);
                        if (true == zE) {
                            f15 = f17;
                        }
                        if (true != zE) {
                            f13 = f17;
                        }
                    }
                    f13 = f15;
                }
                uy1Var.f13721l = f13;
                uy1Var.j = i4;
                uy1Var.f13720k = i10;
            }
        }
        return f12 != -1.0f ? Math.max(f12, f13) : f13;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    @Override // com.google.android.gms.internal.ads.yy1
    public final void S(String str, long j, long j10) {
        String str2;
        boolean z2;
        zu zuVar = this.Y0;
        Handler handler = (Handler) zuVar.f15778a;
        if (handler != null) {
            str2 = str;
            handler.post(new r1(zuVar, str2, j, j10));
        } else {
            str2 = str;
        }
        this.f15486i1 = C0(str2);
        uy1 uy1Var = this.f15458p0;
        uy1Var.getClass();
        boolean z8 = true;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(uy1Var.f13712b)) {
            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = uy1Var.f13714d.profileLevels;
            if (codecProfileLevelArr == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            int length = codecProfileLevelArr.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    z2 = false;
                    break;
                } else {
                    if (codecProfileLevelArr[i4].profile == 16384) {
                        z2 = true;
                        break;
                    }
                    i4++;
                }
            }
        } else {
            z2 = false;
            break;
        }
        this.f15488k1 = z2;
        if (Build.VERSION.SDK_INT < 37) {
            uy1 uy1Var2 = this.f15458p0;
            uy1Var2.getClass();
            if (!uy1Var2.f13712b.equals(MimeTypes.VIDEO_AV1)) {
                uy1 uy1Var3 = this.f15458p0;
                uy1Var3.getClass();
                if (!uy1Var3.f13712b.equals(MimeTypes.VIDEO_H265)) {
                    z8 = false;
                }
            }
        } else {
            z8 = false;
        }
        this.f15487j1 = z8;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void T(String str) {
        zu zuVar = this.Y0;
        Handler handler = (Handler) zuVar.f15778a;
        if (handler != null) {
            handler.post(new r1(zuVar, str, 2));
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void U(Exception exc) {
        yv0.I("MediaCodecVideoRenderer", "Video codec error", exc);
        zu zuVar = this.Y0;
        Handler handler = (Handler) zuVar.f15778a;
        if (handler != null) {
            handler.post(new r1(zuVar, exc, 3));
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final fu1 V(u50 u50Var) {
        fu1 fu1VarV = super.V(u50Var);
        this.f15489l1 = false;
        jy1 jy1Var = (jy1) u50Var.f13492c;
        jy1Var.getClass();
        zu zuVar = this.Y0;
        Handler handler = (Handler) zuVar.f15778a;
        if (handler != null) {
            handler.post(new s1(0, zuVar, jy1Var, fu1VarV));
        }
        l1 l1Var = this.f15483f1;
        if (l1Var != null) {
            l1Var.c();
        }
        return fu1VarV;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void W(jy1 jy1Var, MediaFormat mediaFormat) {
        ry1 ry1Var = this.f15451i0;
        if (ry1Var != null) {
            ry1Var.j(this.u1);
        }
        mediaFormat.getClass();
        boolean z2 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        int integer = z2 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
        int integer2 = z2 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        float f10 = jy1Var.C;
        int i4 = jy1Var.A;
        if (i4 == 90 || i4 == 270) {
            f10 = 1.0f / f10;
            int i10 = integer2;
            integer2 = integer;
            integer = i10;
        }
        this.F1 = new sr(f10, integer, integer2);
        z1 z1Var = this.f15490m1;
        if (z1Var == null || !this.L1) {
            float f11 = jy1Var.f9571z;
            u0 u0Var = this.f15480c1;
            u0Var.f13392f = f11;
            u0Var.f13387a.a();
            u0Var.f13388b.a();
            u0Var.f13389c = false;
            u0Var.f13390d = -9223372036854775807L;
            u0Var.f13391e = 0;
            u0Var.c();
        } else {
            if (integer <= 0 || integer2 <= 0) {
                return;
            }
            nx1 nx1Var = new nx1(jy1Var);
            nx1Var.f11044u = integer;
            nx1Var.f11045v = integer2;
            nx1Var.B = f10;
            jy1 jy1Var2 = new jy1(nx1Var);
            int i11 = this.f15492o1;
            List list = this.f15493p1;
            if (list == null) {
                list = r71.f12346e;
            }
            z1Var.c0(jy1Var2, this.N0.f14667b, i11, list);
            this.f15492o1 = 2;
        }
        this.L1 = false;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void X() {
        z1 z1Var = this.f15490m1;
        if (z1Var != null) {
            z1Var.zzi();
            long j = this.K1;
            if (j == -9223372036854775807L) {
                j = this.N0.f14667b;
                this.K1 = j;
            }
            this.f15490m1.b0(-j);
        } else {
            this.f15478a1.a(2);
        }
        this.L1 = true;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final boolean Y(long j, long j10, ry1 ry1Var, ByteBuffer byteBuffer, int i4, int i10, int i11, long j11, boolean z2, boolean z8, jy1 jy1Var) {
        u0 u0Var;
        ry1Var.getClass();
        long j12 = j11 - this.N0.f14668c;
        k1 k1Var = this.f15478a1;
        k1Var.getClass();
        int i12 = 0;
        int i13 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.f15484g1;
            Long l10 = (Long) priorityQueue.peek();
            u0Var = this.f15480c1;
            if (l10 == null || l10.longValue() >= j11) {
                break;
            }
            priorityQueue.poll();
            u0Var.a(1000 * l10.longValue());
            if (l10.longValue() >= this.H) {
                i12++;
            } else {
                i13++;
            }
        }
        u0(i12, 0);
        this.M0.f7732d += i13;
        u0Var.a(j11 * 1000);
        z1 z1Var = this.f15490m1;
        if (z1Var != null) {
            if (!z2 || z8) {
                return z1Var.U(j11, new x0(this, ry1Var, i4, j12));
            }
            Trace.beginSection("skipVideoBuffer");
            ry1Var.h(i4);
            Trace.endSection();
            this.M0.f7734f++;
            return true;
        }
        long j13 = this.N0.f14667b;
        long jB = u0Var.b();
        long j14 = u0Var.f13394h;
        j1 j1Var = this.f15479b1;
        int iE = k1Var.e(j11, j, j10, j13, z2, z8, jB, j14, j1Var);
        l1 l1Var = this.f15483f1;
        if (l1Var != null) {
            if (iE == 5 || iE == 4) {
                return false;
            }
            l1Var.a(j11, j1Var.f9240a);
        }
        if (iE == 0) {
            this.C.getClass();
            long jNanoTime = System.nanoTime();
            i1 i1Var = this.J1;
            if (i1Var != null) {
                i1Var.a(j12, jNanoTime, jy1Var, this.f15453k0);
            }
            w0(ry1Var, i4, jNanoTime);
            v0(j1Var.f9240a);
            return true;
        }
        if (iE == 1) {
            long j15 = j1Var.f9241b;
            long j16 = j1Var.f9240a;
            i1 i1Var2 = this.J1;
            if (i1Var2 != null) {
                i1Var2.a(j12, j15, jy1Var, this.f15453k0);
            }
            w0(ry1Var, i4, j15);
            v0(j16);
            return true;
        }
        if (iE == 2) {
            Trace.beginSection("dropVideoBuffer");
            ry1Var.h(i4);
            Trace.endSection();
            u0(0, 1);
            v0(j1Var.f9240a);
            return true;
        }
        if (iE != 3) {
            return false;
        }
        Trace.beginSection("skipVideoBuffer");
        ry1Var.h(i4);
        Trace.endSection();
        this.M0.f7734f++;
        v0(j1Var.f9240a);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void Z(du1 du1Var) {
        zu zuVar = this.Y0;
        Handler handler = (Handler) zuVar.f15778a;
        if (handler != null) {
            handler.post(new ka1(6, zuVar, du1Var));
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void a0() {
        z1 z1Var = this.f15490m1;
        if (z1Var != null) {
            z1Var.zzi();
        } else {
            long j = this.N0.f14673h;
        }
    }

    @Override // com.google.android.gms.internal.ads.vv1
    public final void b(int i4, Object obj) {
        if (i4 == 1) {
            E0(obj);
            return;
        }
        if (i4 == 7) {
            obj.getClass();
            i1 i1Var = (i1) obj;
            this.J1 = i1Var;
            z1 z1Var = this.f15490m1;
            if (z1Var != null) {
                z1Var.Z(i1Var);
                return;
            }
            return;
        }
        if (i4 == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.I1 != iIntValue) {
                this.I1 = iIntValue;
                return;
            }
            return;
        }
        if (i4 == 4) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.u1 = iIntValue2;
            ry1 ry1Var = this.f15451i0;
            if (ry1Var != null) {
                ry1Var.j(iIntValue2);
                return;
            }
            return;
        }
        if (i4 == 5) {
            obj.getClass();
            int iIntValue3 = ((Integer) obj).intValue();
            this.f15498v1 = iIntValue3;
            z1 z1Var2 = this.f15490m1;
            if (z1Var2 != null) {
                z1Var2.W(iIntValue3);
                return;
            }
            p1 p1Var = this.f15478a1.f9598b;
            if (p1Var.f11481i == iIntValue3) {
                return;
            }
            p1Var.f11481i = iIntValue3;
            p1Var.b(true);
            return;
        }
        if (i4 == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(xp.f14614a)) {
                z1 z1Var3 = this.f15490m1;
                if (z1Var3 == null || !z1Var3.zze()) {
                    return;
                }
                z1Var3.zzf();
                return;
            }
            this.f15493p1 = list;
            z1 z1Var4 = this.f15490m1;
            if (z1Var4 != null) {
                z1Var4.Y(list);
                return;
            }
            return;
        }
        if (i4 == 14) {
            obj.getClass();
            jn0 jn0Var = (jn0) obj;
            if (jn0Var.f9446a == 0 || jn0Var.f9447b == 0) {
                return;
            }
            this.f15496s1 = jn0Var;
            z1 z1Var5 = this.f15490m1;
            if (z1Var5 != null) {
                Surface surface = this.f15494q1;
                surface.getClass();
                z1Var5.d0(surface, jn0Var);
                return;
            }
            return;
        }
        switch (i4) {
            case 16:
                obj.getClass();
                this.H1 = ((Integer) obj).intValue();
                ry1 ry1Var2 = this.f15451i0;
                if (ry1Var2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.H1));
                    ry1Var2.c(bundle);
                    break;
                }
                break;
            case 17:
                Surface surface2 = this.f15494q1;
                E0(null);
                obj.getClass();
                ((z0) obj).b(1, surface2);
                break;
            case 18:
                boolean z2 = this.A1 != null;
                bw1 bw1Var = (bw1) obj;
                this.A1 = bw1Var;
                if (z2 != (bw1Var != null)) {
                    h0(this.f15452j0);
                }
                break;
            default:
                if (i4 == 11) {
                    xu1 xu1Var = (xu1) obj;
                    xu1Var.getClass();
                    this.f15448e0 = xu1Var;
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void c(long j, boolean z2, boolean z8) {
        z1 z1Var = this.f15490m1;
        if (z1Var != null && !z2) {
            z1Var.S(true);
        }
        if (z8) {
            this.B1 = j;
        }
        super.c(j, z2, z8);
        z1 z1Var2 = this.f15490m1;
        k1 k1Var = this.f15478a1;
        if (z1Var2 == null) {
            k1Var.f9598b.a();
            k1Var.f9601e = -9223372036854775807L;
            k1Var.f9600d = Math.min(k1Var.f9600d, 1);
            k1Var.j = false;
            k1Var.f9606k = -9223372036854775807L;
            k1Var.f9607l = -9223372036854775807L;
            k1Var.f9608m = -9223372036854775807L;
            k1Var.f9609n = -9223372036854775807L;
        }
        l1 l1Var = this.f15483f1;
        if (l1Var != null) {
            l1Var.c();
        }
        if (z2) {
            z1 z1Var3 = this.f15490m1;
            if (z1Var3 != null) {
                z1Var3.a0(false);
            } else {
                k1Var.getClass();
            }
        }
        this.f15501y1 = 0;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void c0(cu1 cu1Var) {
        ByteBuffer byteBuffer = cu1Var.f7012g;
        if (byteBuffer != null && byteBuffer.remaining() >= 7) {
            byte b10 = byteBuffer.get();
            short s3 = byteBuffer.getShort();
            short s10 = byteBuffer.getShort();
            byte b11 = byteBuffer.get();
            byte b12 = byteBuffer.get();
            byteBuffer.position(0);
            if (b10 == -75 && s3 == 60 && s10 == 1 && b11 == 4 && (b12 == 0 || b12 == 1)) {
                if (this.f15488k1) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    ry1 ry1Var = this.f15451i0;
                    ry1Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    ry1Var.c(bundle);
                    return;
                }
                return;
            }
            if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = eb0.f7605a;
                int iRemaining = byteBuffer.remaining();
                byte[] bArr3 = eb0.f7609e;
                int length = bArr3.length;
                if (iRemaining < 5) {
                    return;
                }
                int iPosition = byteBuffer.position();
                for (int i4 = 0; i4 < 5; i4++) {
                    if (byteBuffer.get(iPosition + i4) != bArr3[i4]) {
                        return;
                    }
                }
                byteBuffer.position(5);
                int iRemaining2 = byteBuffer.remaining();
                byte[] bArr4 = new byte[iRemaining2];
                byteBuffer.get(bArr4);
                byteBuffer.position(0);
                boolean z2 = iRemaining2 > 0;
                this.f15489l1 = z2;
                if (z2) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putByteArray("hdr-st2094-50-info", bArr4);
                    ry1 ry1Var2 = this.f15451i0;
                    ry1Var2.getClass();
                    ry1Var2.c(bundle2);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void d() {
        this.f15500x1 = 0;
        this.C.getClass();
        this.f15499w1 = SystemClock.elapsedRealtime();
        this.D1 = 0L;
        this.E1 = 0;
        z1 z1Var = this.f15490m1;
        if (z1Var != null) {
            z1Var.zza();
        } else {
            this.f15478a1.b();
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void e() {
        int i4 = this.f15500x1;
        zu zuVar = this.Y0;
        if (i4 > 0) {
            this.C.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.f15499w1;
            int i10 = this.f15500x1;
            Handler handler = (Handler) zuVar.f15778a;
            if (handler != null) {
                handler.post(new t1(zuVar, i10, j, 0));
            }
            this.f15500x1 = 0;
            this.f15499w1 = jElapsedRealtime;
        }
        int i11 = this.E1;
        if (i11 != 0) {
            long j10 = this.D1;
            Handler handler2 = (Handler) zuVar.f15778a;
            if (handler2 != null) {
                handler2.post(new r1(zuVar, j10, i11));
            }
            this.D1 = 0L;
            this.E1 = 0;
        }
        z1 z1Var = this.f15490m1;
        if (z1Var != null) {
            z1Var.zzb();
        } else {
            k1 k1Var = this.f15478a1;
            k1Var.f9599c = false;
            p1 p1Var = k1Var.f9598b;
            p1Var.f11476d = false;
            m1 m1Var = p1Var.f11475c;
            if (m1Var != null) {
                m1Var.b();
            }
            p1Var.c();
            k1Var.f9606k = -9223372036854775807L;
            k1Var.f9607l = -9223372036854775807L;
            k1Var.f9608m = -9223372036854775807L;
            k1Var.f9609n = -9223372036854775807L;
        }
        l1 l1Var = this.f15483f1;
        if (l1Var != null) {
            l1Var.c();
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void f() {
        eu1 eu1Var;
        zu zuVar = this.Y0;
        this.G1 = null;
        this.f15497t1 = false;
        this.C1 = w();
        try {
            super.f();
            eu1Var = this.M0;
            zuVar.getClass();
            synchronized (eu1Var) {
            }
        } finally {
            eu1Var = this.M0;
            zuVar.getClass();
            synchronized (eu1Var) {
                Handler handler = (Handler) zuVar.f15778a;
                if (handler != null) {
                    handler.post(new pa.k0(5, zuVar, eu1Var));
                }
                zuVar.w(sr.f12910d);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void f0(long j) {
        super.f0(j);
        this.f15502z1--;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void g() {
        try {
            try {
                this.f15466x0 = false;
                d0();
                u();
                this.f15446d0 = null;
                this.f15491n1 = false;
                this.K1 = -9223372036854775807L;
                this.f15489l1 = false;
                b1 b1Var = this.f15495r1;
                if (b1Var != null) {
                    b1Var.release();
                    this.f15495r1 = null;
                }
            } catch (Throwable th2) {
                this.f15446d0 = null;
                throw th2;
            }
        } catch (Throwable th3) {
            this.f15491n1 = false;
            this.K1 = -9223372036854775807L;
            this.f15489l1 = false;
            b1 b1Var2 = this.f15495r1;
            if (b1Var2 != null) {
                b1Var2.release();
                this.f15495r1 = null;
            }
            throw th3;
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void h() {
        z1 z1Var = this.f15490m1;
        if (z1Var == null || !this.X0) {
            return;
        }
        z1Var.o();
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final String m() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final boolean n(long j) {
        if (this.H0 == -9223372036854775807L || j < this.B1) {
            return false;
        }
        long j10 = this.O0;
        return j10 == -9223372036854775807L || j > j10;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void o(float f10, float f11) {
        super.o(f10, f11);
        z1 z1Var = this.f15490m1;
        if (z1Var != null) {
            z1Var.T(f10);
        } else {
            this.f15478a1.f(f10);
        }
        l1 l1Var = this.f15483f1;
        if (l1Var != null) {
            l1Var.b(f10);
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void p() {
        z1 z1Var = this.f15490m1;
        if (z1Var == null) {
            k1 k1Var = this.f15478a1;
            if (k1Var.f9600d == 0) {
                k1Var.f9600d = 1;
                return;
            }
            return;
        }
        int i4 = this.f15492o1;
        if (i4 == 0 || i4 == 1) {
            this.f15492o1 = 0;
        } else {
            z1Var.i();
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void s0(boolean z2, boolean z8) {
        z1 z1Var;
        this.M0 = new eu1();
        i();
        eu1 eu1Var = this.M0;
        zu zuVar = this.Y0;
        Handler handler = (Handler) zuVar.f15778a;
        if (handler != null) {
            handler.post(new r1(zuVar, eu1Var, 4));
        }
        boolean z10 = this.f15491n1;
        k1 k1Var = this.f15478a1;
        if (!z10) {
            if (this.f15493p1 != null && this.f15490m1 == null) {
                c1 c1Var = new c1(this.W0, k1Var);
                c1Var.f6740d = true;
                c1Var.f6743g = -this.f15482e1;
                bc1 bc1Var = this.C;
                bc1Var.getClass();
                c1Var.f6741e = bc1Var;
                iz.N(!c1Var.f6742f);
                if (c1Var.f6739c == null) {
                    c1Var.f6739c = new f1();
                }
                h1 h1Var = new h1(c1Var);
                c1Var.f6742f = true;
                h1Var.f8502p = 1;
                SparseArray sparseArray = h1Var.f8490c;
                if (sparseArray.indexOfKey(0) >= 0) {
                    z1Var = (z1) sparseArray.get(0);
                } else {
                    d1 d1Var = new d1(h1Var, h1Var.f8488a);
                    h1Var.f8494g.add(d1Var);
                    sparseArray.put(0, d1Var);
                    z1Var = d1Var;
                }
                this.f15490m1 = z1Var;
            }
            this.f15491n1 = true;
        }
        int i4 = !z8 ? 1 : 0;
        z1 z1Var2 = this.f15490m1;
        if (z1Var2 == null) {
            bc1 bc1Var2 = this.C;
            bc1Var2.getClass();
            k1Var.f9604h = bc1Var2;
            k1Var.a(i4);
            return;
        }
        z1Var2.X(new w0(this));
        i1 i1Var = this.J1;
        if (i1Var != null) {
            this.f15490m1.Z(i1Var);
        }
        if (this.f15494q1 != null && !this.f15496s1.equals(jn0.f9445c)) {
            this.f15490m1.d0(this.f15494q1, this.f15496s1);
        }
        this.f15490m1.W(this.f15498v1);
        this.f15490m1.T(this.g0);
        List list = this.f15493p1;
        if (list != null) {
            this.f15490m1.Y(list);
        }
        this.f15492o1 = i4;
        this.Q0 = true;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final boolean t(uy1 uy1Var) {
        return z0(uy1Var);
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void t0(jy1[] jy1VarArr, long j, long j10, vz1 vz1Var) {
        super.t0(jy1VarArr, j, j10, vz1Var);
        l1 l1Var = this.f15483f1;
        if (l1Var != null) {
            l1Var.c();
        }
    }

    public final void u0(int i4, int i10) {
        eu1 eu1Var = this.M0;
        eu1Var.f7736h += i4;
        int i11 = i4 + i10;
        eu1Var.f7735g += i11;
        this.f15500x1 += i11;
        int i12 = this.f15501y1 + i11;
        this.f15501y1 = i12;
        eu1Var.f7737i = Math.max(i12, eu1Var.f7737i);
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final boolean v() {
        uy1 uy1Var = this.f15458p0;
        if (this.f15490m1 != null && uy1Var != null) {
            String str = uy1Var.f13711a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.v();
    }

    public final void v0(long j) {
        eu1 eu1Var = this.M0;
        eu1Var.f7738k += j;
        eu1Var.f7739l++;
        this.D1 += j;
        this.E1++;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    @Override // com.google.android.gms.internal.ads.yy1
    public final boolean w() {
        boolean z2;
        if (this.E0) {
            jy1 jy1Var = this.f15452j0;
            long j = this.N;
            if (j != -9223372036854775807L) {
                if (this.S0 + 1 + j > Long.MAX_VALUE - (this.N0.f14668c + j)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = true;
            }
            if (this.A1 == null || this.C1 || ((jy1Var != null && jy1Var.f9562q > 0) || z2 || this.N0.f14673h != -9223372036854775807L)) {
                return true;
            }
        }
        return false;
    }

    public final void w0(ry1 ry1Var, int i4, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        ry1Var.o(i4, j);
        Trace.endSection();
        this.M0.f7733e++;
        this.f15501y1 = 0;
        if (this.f15490m1 == null) {
            sr srVar = this.F1;
            boolean zEquals = srVar.equals(sr.f12910d);
            zu zuVar = this.Y0;
            if (!zEquals && !srVar.equals(this.G1)) {
                this.G1 = srVar;
                zuVar.w(srVar);
            }
            k1 k1Var = this.f15478a1;
            int i10 = k1Var.f9600d;
            k1Var.f9600d = 3;
            k1Var.f9604h.getClass();
            k1Var.f9602f = zr0.u(SystemClock.elapsedRealtime());
            if (i10 == 3 || (surface = this.f15494q1) == null) {
                return;
            }
            Handler handler = (Handler) zuVar.f15778a;
            if (handler != null) {
                handler.post(new u1(zuVar, surface, SystemClock.elapsedRealtime()));
            }
            this.f15497t1 = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void x() {
        super.x();
        this.f15484g1.clear();
        this.f15502z1 = 0;
        this.M1 = 0;
        this.C1 = false;
        zu zuVar = this.f15481d1;
        if (zuVar != null) {
            zuVar.f15779b = null;
            ByteBuffer byteBuffer = (ByteBuffer) zuVar.f15778a;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    public final boolean x0(long j, long j10, boolean z2, boolean z8) {
        if (this.f15490m1 != null && this.X0) {
            j10 -= -this.K1;
        }
        if (j < -500000 && !z2) {
            s02 s02Var = this.E;
            s02Var.getClass();
            int iA = s02Var.a(j10 - this.G);
            if (iA != 0) {
                this.B1 = j10;
                this.f15478a1.getClass();
                PriorityQueue priorityQueue = this.f15484g1;
                Iterator it = priorityQueue.iterator();
                int i4 = 0;
                int i10 = 0;
                while (it.hasNext()) {
                    if (((Long) it.next()).longValue() >= this.H) {
                        i4++;
                    } else {
                        i10++;
                    }
                }
                priorityQueue.clear();
                if (z8) {
                    eu1 eu1Var = this.M0;
                    int i11 = eu1Var.f7732d + iA;
                    eu1Var.f7734f += this.f15502z1;
                    eu1Var.f7732d = i11 + i4 + i10;
                } else {
                    this.M0.j++;
                    u0(iA + i4, this.f15502z1);
                    this.M0.f7732d += i10;
                }
                if (e0()) {
                    s();
                }
                z1 z1Var = this.f15490m1;
                if (z1Var != null) {
                    z1Var.S(false);
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final ty1 z(IllegalStateException illegalStateException, uy1 uy1Var) {
        Surface surface = this.f15494q1;
        v0 v0Var = new v0(illegalStateException, uy1Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return v0Var;
    }

    public final boolean z0(uy1 uy1Var) {
        if (this.f15490m1 != null) {
            return true;
        }
        Surface surface = this.f15494q1;
        if (surface != null && surface.isValid()) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 35 && uy1Var.f13718h) {
            return true;
        }
        if (C0(uy1Var.f13711a)) {
            return false;
        }
        return !uy1Var.f13716f || b1.a();
    }
}
