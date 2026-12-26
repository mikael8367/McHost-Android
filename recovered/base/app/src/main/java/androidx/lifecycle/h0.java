package androidx.lifecycle;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Trace;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.inputmethod.InputMethodManager;
import cf.hj;
import cf.j5;
import cf.pc;
import cf.t5;
import com.journeyapps.barcodescanner.BarcodeView;
import com.unity3d.ads.InitializationListener;
import com.unity3d.ads.core.domain.InternalLoadListener;
import com.unity3d.services.ads.UnityAdsImplementation;
import java.nio.MappedByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import t1.y1;
import t1.z1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1459b;

    public /* synthetic */ h0(Object obj, int i4) {
        this.f1458a = i4;
        this.f1459b = obj;
    }

    private final void a() {
        we.d dVar = (we.d) this.f1459b;
        synchronized (((ArrayDeque) dVar.f34993e)) {
            SharedPreferences.Editor editorEdit = ((SharedPreferences) dVar.f34990b).edit();
            String str = (String) dVar.f34991c;
            StringBuilder sb2 = new StringBuilder();
            Iterator it = ((ArrayDeque) dVar.f34993e).iterator();
            while (it.hasNext()) {
                sb2.append((String) it.next());
                sb2.append((String) dVar.f34992d);
            }
            editorEdit.putString(str, sb2.toString()).apply();
        }
    }

    private final void b() {
        com.google.android.gms.common.api.internal.z zVar = (com.google.android.gms.common.api.internal.z) this.f1459b;
        Map mapUnmodifiableMap = null;
        ((AtomicReference) zVar.f6058c).set(null);
        synchronized (zVar) {
            if (((AtomicMarkableReference) zVar.f6057b).isMarked()) {
                jb.e eVar = (jb.e) ((AtomicMarkableReference) zVar.f6057b).getReference();
                synchronized (eVar) {
                    mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(eVar.f24924a));
                }
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) zVar.f6057b;
                atomicMarkableReference.set((jb.e) atomicMarkableReference.getReference(), false);
            }
        }
        if (mapUnmodifiableMap != null) {
            nb.c cVar = (nb.c) zVar.f6059d;
            ((jb.h) cVar.f28445b).h((String) cVar.f28444a, mapUnmodifiableMap, zVar.f6056a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0230  */
    /* JADX WARN: Code duplicated, block: B:106:0x0248  */
    /* JADX WARN: Code duplicated, block: B:109:0x024d  */
    /* JADX WARN: Code duplicated, block: B:110:0x024f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0257  */
    /* JADX WARN: Code duplicated, block: B:116:0x0263  */
    /* JADX WARN: Code duplicated, block: B:119:0x026c  */
    /* JADX WARN: Code duplicated, block: B:121:0x028d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0297  */
    /* JADX WARN: Code duplicated, block: B:125:0x029e  */
    /* JADX WARN: Code duplicated, block: B:128:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:131:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:132:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:134:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:136:0x02be  */
    /* JADX WARN: Code duplicated, block: B:139:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:140:0x02da  */
    /* JADX WARN: Code duplicated, block: B:141:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:144:0x0314  */
    /* JADX WARN: Code duplicated, block: B:148:0x0329  */
    /* JADX WARN: Code duplicated, block: B:150:0x032f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0335  */
    /* JADX WARN: Code duplicated, block: B:157:0x033d  */
    /* JADX WARN: Code duplicated, block: B:161:0x0343  */
    /* JADX WARN: Code duplicated, block: B:164:0x0355  */
    /* JADX WARN: Code duplicated, block: B:165:0x0357  */
    /* JADX WARN: Code duplicated, block: B:169:0x035f  */
    /* JADX WARN: Code duplicated, block: B:172:0x036c A[LOOP:4: B:167:0x035b->B:172:0x036c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:177:0x037a  */
    /* JADX WARN: Code duplicated, block: B:180:0x038e A[LOOP:5: B:175:0x0376->B:180:0x038e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:184:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:186:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:189:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:193:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:195:0x03de  */
    /* JADX WARN: Code duplicated, block: B:198:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:200:0x03ef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:201:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:206:0x0437 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:209:0x043f  */
    /* JADX WARN: Code duplicated, block: B:210:0x0459  */
    /* JADX WARN: Code duplicated, block: B:211:0x0472  */
    /* JADX WARN: Code duplicated, block: B:215:0x0489  */
    /* JADX WARN: Code duplicated, block: B:218:0x048e  */
    /* JADX WARN: Code duplicated, block: B:220:0x0492  */
    /* JADX WARN: Code duplicated, block: B:222:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:224:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:225:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:229:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:232:0x04f9 A[LOOP:3: B:228:0x04e6->B:232:0x04f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:236:0x0506  */
    /* JADX WARN: Code duplicated, block: B:239:0x0513  */
    /* JADX WARN: Code duplicated, block: B:243:0x0522  */
    /* JADX WARN: Code duplicated, block: B:244:0x0534  */
    /* JADX WARN: Code duplicated, block: B:248:0x054d  */
    /* JADX WARN: Code duplicated, block: B:249:0x055b  */
    /* JADX WARN: Code duplicated, block: B:251:0x0567  */
    /* JADX WARN: Code duplicated, block: B:253:0x056f  */
    /* JADX WARN: Code duplicated, block: B:255:0x057b  */
    /* JADX WARN: Code duplicated, block: B:260:0x058b  */
    /* JADX WARN: Code duplicated, block: B:262:0x0596  */
    /* JADX WARN: Code duplicated, block: B:264:0x059c  */
    /* JADX WARN: Code duplicated, block: B:267:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:274:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:279:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:281:0x060d  */
    /* JADX WARN: Code duplicated, block: B:284:0x0611  */
    /* JADX WARN: Code duplicated, block: B:287:0x0616  */
    /* JADX WARN: Code duplicated, block: B:290:0x0625  */
    /* JADX WARN: Code duplicated, block: B:297:0x0632  */
    /* JADX WARN: Code duplicated, block: B:404:0x08b9 A[LOOP:12: B:383:0x0881->B:404:0x08b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:523:0x05c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:524:0x05b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:533:0x05db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:534:0x0580 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:535:0x02fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:536:0x0321 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:537:0x05a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:538:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:539:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:540:0x0483 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:541:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:542:0x01f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:543:0x04de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:544:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:545:0x023a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:546:0x053c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:547:0x05ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:551:0x04fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:552:0x04f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:553:0x0373 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:554:0x0375 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:555:0x0391 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:556:0x0393 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:573:0x08b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0155  */
    /* JADX WARN: Code duplicated, block: B:62:0x0165  */
    /* JADX WARN: Code duplicated, block: B:67:0x0179  */
    /* JADX WARN: Code duplicated, block: B:71:0x018d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0192  */
    /* JADX WARN: Code duplicated, block: B:75:0x0199  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:98:0x0208  */
    /* JADX WARN: Type inference failed for: r0v38, types: [java.lang.Object, vf.d] */
    /* JADX WARN: Type inference failed for: r0v50, types: [java.lang.Object, vf.d] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z2;
        Boolean bool;
        Boolean boolValueOf;
        String str;
        boolean z8;
        y1.t tVar;
        y1 y1Var;
        boolean z10;
        y1.t tVar2;
        y1.t tVar3;
        Object obj;
        List list;
        a2.g gVar;
        Object obj2;
        List list2;
        a2.g gVar2;
        ArrayList arrayList;
        y1.t tVar4;
        String str2;
        boolean zA;
        ArrayList arrayList2;
        int i4;
        y1.t tVar5;
        Object obj3;
        y1.g gVar3;
        boolean z11;
        Object obj4;
        AccessibilityEvent accessibilityEventI;
        Object obj5;
        List list3;
        String strG;
        Object obj6;
        List list4;
        String strG2;
        y1.t tVar6;
        Integer num;
        int i10;
        Object obj7;
        CharSequence charSequence;
        Object obj8;
        CharSequence charSequence2;
        CharSequence charSequenceP;
        int length;
        int length2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        y1.j jVar;
        y1.t tVar7;
        int i16;
        boolean z12;
        boolean z13;
        AccessibilityEvent accessibilityEventJ;
        y1.j jVarH;
        y1.t tVar8;
        y1.j jVarH2;
        y1.t tVar9;
        Integer num2;
        y1.t tVar10;
        Object obj9;
        a2.g gVar4;
        String str3;
        y1.t tVar11;
        boolean zA2;
        int size;
        int i17;
        y1 y1Var2;
        Object obj10;
        Object obj11;
        Object value;
        int i18;
        y1.t tVar12;
        y1.a aVar;
        Object obj12;
        boolean z14;
        vf.a aVar2;
        List list5;
        Object obj13;
        List list6;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        Object value2;
        Object obj14;
        switch (this.f1458a) {
            case 0:
                k0 k0Var = (k0) this.f1459b;
                x xVar = k0Var.f1470f;
                if (k0Var.f1466b == 0) {
                    z2 = true;
                    k0Var.f1467c = true;
                    xVar.f(n.ON_PAUSE);
                } else {
                    z2 = true;
                }
                if (k0Var.f1465a == 0 && k0Var.f1467c) {
                    xVar.f(n.ON_STOP);
                    k0Var.f1468d = z2;
                    return;
                }
                return;
            case 1:
                b4.u uVar = (b4.u) this.f1459b;
                synchronized (uVar.f1994d) {
                    try {
                        if (uVar.f1998h == null) {
                            return;
                        }
                        try {
                            b3.i iVarC = uVar.c();
                            int i19 = iVarC.f1941e;
                            if (i19 == 2) {
                                synchronized (uVar.f1994d) {
                                }
                            }
                            if (i19 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i19 + ")");
                            }
                            try {
                                int i20 = a3.g.f167a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                zb.d dVar = uVar.f1993c;
                                Context context = uVar.f1991a;
                                dVar.getClass();
                                b3.i[] iVarArr = {iVarC};
                                cf.v vVar = x2.e.f35319a;
                                Trace.beginSection(j5.D("TypefaceCompat.createFromFontInfo"));
                                try {
                                    Typeface typefaceQ = x2.e.f35319a.q(context, iVarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer mappedByteBufferR = cf.f0.r(uVar.f1991a, iVarC.f1937a);
                                    if (mappedByteBufferR == null || typefaceQ == null) {
                                        throw new RuntimeException("Unable to open file.");
                                    }
                                    try {
                                        Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                        ic.v vVar2 = new ic.v(typefaceQ, pc.n(mappedByteBufferR));
                                        Trace.endSection();
                                        Trace.endSection();
                                        synchronized (uVar.f1994d) {
                                            try {
                                                t5 t5Var = uVar.f1998h;
                                                if (t5Var != null) {
                                                    t5Var.o(vVar2);
                                                }
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                            break;
                                        }
                                        uVar.b();
                                        return;
                                    } catch (Throwable th3) {
                                        int i21 = a3.g.f167a;
                                        Trace.endSection();
                                        throw th3;
                                    }
                                } catch (Throwable th4) {
                                    Trace.endSection();
                                    throw th4;
                                }
                            } catch (Throwable th5) {
                                int i22 = a3.g.f167a;
                                Trace.endSection();
                                throw th5;
                            }
                            break;
                        } catch (Throwable th6) {
                            synchronized (uVar.f1994d) {
                                try {
                                    t5 t5Var2 = uVar.f1998h;
                                    if (t5Var2 != null) {
                                        t5Var2.n(th6);
                                    }
                                    uVar.b();
                                    return;
                                } catch (Throwable th7) {
                                    throw th7;
                                }
                            }
                        }
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
            case 2:
                UnityAdsImplementation.lambda$load$2((InternalLoadListener) this.f1459b);
                return;
            case 3:
                ((InitializationListener) this.f1459b).onInitializationComplete(null);
                return;
            case 4:
                d.l this$0 = (d.l) this.f1459b;
                kotlin.jvm.internal.m.f(this$0, "this$0");
                Runnable runnable = this$0.f18930b;
                if (runnable != null) {
                    runnable.run();
                    this$0.f18930b = null;
                    return;
                }
                return;
            case 5:
                d.p.a((d.p) this.f1459b);
                return;
            case 6:
                View view = (View) this.f1459b;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 7:
                int i23 = 2;
                g2.x xVar2 = (g2.x) this.f1459b;
                k9.e eVar = xVar2.f21883b;
                xVar2.f21894n = null;
                n0.f fVar = xVar2.f21893m;
                int i24 = fVar.f28283c;
                if (i24 > 0) {
                    Object[] objArr = fVar.f28281a;
                    Boolean bool2 = null;
                    int i25 = 0;
                    boolValueOf = null;
                    while (true) {
                        g2.w wVar = (g2.w) objArr[i25];
                        int iOrdinal = wVar.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                bool2 = Boolean.FALSE;
                            } else if ((iOrdinal == i23 || iOrdinal == 3) && !kotlin.jvm.internal.m.a(bool2, Boolean.FALSE)) {
                                boolValueOf = Boolean.valueOf(wVar == g2.w.f21879c);
                            }
                            i25++;
                            if (i25 >= i24) {
                                bool = bool2;
                            } else {
                                i23 = 2;
                            }
                        } else {
                            bool2 = Boolean.TRUE;
                        }
                        boolValueOf = bool2;
                        i25++;
                        if (i25 >= i24) {
                            bool = bool2;
                        } else {
                            i23 = 2;
                        }
                    }
                } else {
                    bool = null;
                    boolValueOf = null;
                }
                fVar.f();
                if (kotlin.jvm.internal.m.a(bool, Boolean.TRUE)) {
                    ((InputMethodManager) eVar.f25507c.getValue()).restartInput((View) eVar.f25506b);
                }
                if (boolValueOf != null) {
                    if (boolValueOf.booleanValue()) {
                        ((e3.o) ((r8.i) eVar.f25508d).f31512a).b();
                    } else {
                        ((e3.o) ((r8.i) eVar.f25508d).f31512a).a();
                    }
                }
                if (kotlin.jvm.internal.m.a(bool, Boolean.FALSE)) {
                    ((InputMethodManager) eVar.f25507c.getValue()).restartInput((View) eVar.f25506b);
                    return;
                }
                return;
            case 8:
                i0.l.setRippleState$lambda$2((i0.l) this.f1459b);
                return;
            case 9:
                a();
                return;
            case 10:
                ic.f0 f0Var = (ic.f0) this.f1459b;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + f0Var.f23770a.getAction() + " finishing.");
                f0Var.f23771b.trySetResult(null);
                return;
            case 11:
                we.m mVar = (we.m) this.f1459b;
                ((k7.i) ((l7.c) mVar.f35034d)).m0(new b7.b(mVar, 18));
                return;
            case 12:
                b();
                return;
            case 13:
                ((p3.c) this.f1459b).d().a(new j3.c("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", 3));
                return;
            case 14:
                ((ue.y) this.f1459b).invoke(Boolean.TRUE);
                return;
            case 15:
                Iterator it = ((List) this.f1459b).iterator();
                while (it.hasNext()) {
                    ((kg.a) it.next()).invoke();
                }
                return;
            case 16:
                ug.i1 i1Var = (ug.i1) this.f1459b;
                if (i1Var != null) {
                    i1Var.cancel(null);
                    return;
                }
                return;
            case 17:
                se.f.a((BarcodeView) ((n6.a) this.f1459b).f28395b);
                return;
            case 18:
                t1.s sVar = (t1.s) this.f1459b;
                sVar.M0 = false;
                MotionEvent motionEvent = sVar.G0;
                kotlin.jvm.internal.m.c(motionEvent);
                if (motionEvent.getActionMasked() != 10) {
                    throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
                }
                sVar.y(motionEvent);
                return;
            case 19:
                String str4 = ",";
                t1.e0 e0Var = (t1.e0) this.f1459b;
                t1.s sVar2 = e0Var.f32556d;
                sVar2.o(true);
                LinkedHashMap linkedHashMap = e0Var.f32561f0;
                if (e0Var.u()) {
                    e0Var.C(sVar2.getSemanticsOwner().a(), e0Var.g0);
                }
                if (e0Var.U != null) {
                    e0Var.D(sVar2.getSemanticsOwner().a(), e0Var.g0);
                }
                Map mapO = e0Var.o();
                String str5 = "";
                Integer num3 = 64;
                Integer num4 = 0;
                ArrayList arrayList3 = e0Var.f32563j0;
                ArrayList arrayList4 = new ArrayList(arrayList3);
                arrayList3.clear();
                Iterator it2 = mapO.keySet().iterator();
                while (it2.hasNext()) {
                    int iIntValue = ((Number) it2.next()).intValue();
                    t1.a0 a0Var = (t1.a0) linkedHashMap.get(Integer.valueOf(iIntValue));
                    z1 z1Var = (z1) mapO.get(Integer.valueOf(iIntValue));
                    y1.n nVar = z1Var != null ? z1Var.f32758a : null;
                    if (nVar == null) {
                        throw new IllegalStateException("no value for specified key");
                    }
                    androidx.compose.ui.node.a aVar3 = nVar.f36428c;
                    int i26 = nVar.f36432g;
                    sVar2 = sVar2;
                    y1.j jVar2 = nVar.f36429d;
                    mapO = mapO;
                    LinkedHashMap linkedHashMap2 = jVar2.f36422a;
                    if (a0Var != null) {
                        String str6 = str5;
                        y1.n nVar2 = a0Var.f32511a;
                        y1.j jVar3 = a0Var.f32512b;
                        LinkedHashMap linkedHashMap3 = jVar3.f36422a;
                        Iterator it3 = jVar2.iterator();
                        boolean z15 = false;
                        while (true) {
                            jVar3 = jVar3;
                            if (!it3.hasNext()) {
                                String str7 = str4;
                                y1.n nVar3 = nVar;
                                Integer num5 = num3;
                                Integer num6 = num4;
                                ArrayList arrayList5 = arrayList4;
                                ArrayList arrayList6 = arrayList3;
                                LinkedHashMap linkedHashMap4 = linkedHashMap;
                                int i27 = iIntValue;
                                if (!z15) {
                                    Iterator it4 = jVar3.iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            z8 = false;
                                        } else if (!nVar3.h().f36422a.containsKey((y1.t) ((Map.Entry) it4.next()).getKey())) {
                                            z8 = true;
                                        }
                                    }
                                    z15 = z8;
                                }
                                if (z15) {
                                    t1.e0.H(e0Var, e0Var.B(i27), 2048, num6, 8);
                                }
                                arrayList3 = arrayList6;
                                num4 = num6;
                                str5 = str6;
                                linkedHashMap = linkedHashMap4;
                                arrayList4 = arrayList5;
                                str4 = str7;
                                num3 = num5;
                            }
                            Map.Entry entry = (Map.Entry) it3.next();
                            Object key = entry.getKey();
                            linkedHashMap = linkedHashMap;
                            y1.t tVar13 = y1.q.f36453o;
                            if (kotlin.jvm.internal.m.a(key, tVar13)) {
                                tVar = tVar13;
                            } else {
                                tVar = tVar13;
                                if (!kotlin.jvm.internal.m.a(entry.getKey(), y1.q.f36454p)) {
                                    z10 = false;
                                }
                                if (z10) {
                                    tVar2 = (y1.t) entry.getKey();
                                    tVar3 = y1.q.f36459u;
                                    if (kotlin.jvm.internal.m.a(tVar2, tVar3)) {
                                        obj = linkedHashMap3.get(tVar3);
                                        if (obj == null) {
                                            obj = null;
                                        }
                                        list = (List) obj;
                                        if (list != null) {
                                            gVar = (a2.g) wf.m.m0(list);
                                        } else {
                                            gVar = null;
                                        }
                                        obj2 = linkedHashMap2.get(tVar3);
                                        if (obj2 == null) {
                                            obj2 = null;
                                        }
                                        list2 = (List) obj2;
                                        if (list2 != null) {
                                            gVar2 = (a2.g) wf.m.m0(list2);
                                        } else {
                                            gVar2 = null;
                                        }
                                        if (!kotlin.jvm.internal.m.a(gVar, gVar2)) {
                                            e0Var.E(i26, String.valueOf(gVar2));
                                        }
                                        arrayList = arrayList4;
                                        arrayList2 = arrayList3;
                                        i4 = iIntValue;
                                        arrayList3 = arrayList2;
                                        num4 = num4;
                                        iIntValue = i4;
                                        arrayList4 = arrayList;
                                        str4 = str4;
                                        nVar = nVar;
                                        num3 = num3;
                                    } else {
                                        arrayList = arrayList4;
                                        tVar4 = y1.q.f36443d;
                                        if (kotlin.jvm.internal.m.a(tVar2, tVar4)) {
                                            Object value3 = entry.getValue();
                                            kotlin.jvm.internal.m.d(value3, "null cannot be cast to non-null type kotlin.String");
                                            str2 = (String) value3;
                                            if (linkedHashMap3.containsKey(tVar4)) {
                                                e0Var.J(iIntValue, 8, str2);
                                            }
                                        } else {
                                            if (kotlin.jvm.internal.m.a(tVar2, y1.q.f36441b)) {
                                                zA = true;
                                            } else {
                                                zA = kotlin.jvm.internal.m.a(tVar2, y1.q.B);
                                            }
                                            if (zA) {
                                                t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num3, 8);
                                                t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num4, 8);
                                            } else {
                                                arrayList2 = arrayList3;
                                                if (kotlin.jvm.internal.m.a(tVar2, y1.q.f36442c)) {
                                                    t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num3, 8);
                                                    t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num4, 8);
                                                    nVar = nVar;
                                                } else {
                                                    tVar5 = y1.q.A;
                                                    if (kotlin.jvm.internal.m.a(tVar2, tVar5)) {
                                                        obj3 = nVar.h().f36422a.get(y1.q.f36457s);
                                                        if (obj3 == null) {
                                                            obj3 = null;
                                                        }
                                                        gVar3 = (y1.g) obj3;
                                                        if (gVar3 == null) {
                                                            z11 = false;
                                                        } else {
                                                            z11 = true;
                                                        }
                                                        if (z11) {
                                                            obj4 = nVar.h().f36422a.get(tVar5);
                                                            if (obj4 == null) {
                                                                obj4 = null;
                                                            }
                                                            if (kotlin.jvm.internal.m.a(obj4, Boolean.TRUE)) {
                                                                accessibilityEventI = e0Var.i(e0Var.B(iIntValue), 4);
                                                                nVar = nVar;
                                                                y1.n nVar4 = new y1.n(nVar.f36426a, true, aVar3, jVar2);
                                                                obj5 = nVar4.h().f36422a.get(y1.q.f36440a);
                                                                if (obj5 == null) {
                                                                    obj5 = null;
                                                                }
                                                                list3 = (List) obj5;
                                                                if (list3 != null) {
                                                                    strG = hj.g(list3, str4, null, 62);
                                                                } else {
                                                                    strG = null;
                                                                }
                                                                obj6 = nVar4.h().f36422a.get(tVar3);
                                                                if (obj6 == null) {
                                                                    obj6 = null;
                                                                }
                                                                list4 = (List) obj6;
                                                                if (list4 != null) {
                                                                    strG2 = hj.g(list4, str4, null, 62);
                                                                } else {
                                                                    strG2 = null;
                                                                }
                                                                if (strG != null) {
                                                                    accessibilityEventI.setContentDescription(strG);
                                                                }
                                                                if (strG2 != null) {
                                                                    accessibilityEventI.getText().add(strG2);
                                                                }
                                                                e0Var.F(accessibilityEventI);
                                                            } else {
                                                                nVar = nVar;
                                                                t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num4, 8);
                                                            }
                                                        } else {
                                                            nVar = nVar;
                                                            t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num3, 8);
                                                            t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num4, 8);
                                                        }
                                                    } else {
                                                        nVar = nVar;
                                                        if (kotlin.jvm.internal.m.a(tVar2, y1.q.f36440a)) {
                                                            int iB = e0Var.B(iIntValue);
                                                            Object value4 = entry.getValue();
                                                            kotlin.jvm.internal.m.d(value4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                            e0Var.G(iB, 2048, 4, (List) value4);
                                                        } else {
                                                            tVar6 = y1.q.f36462x;
                                                            if (kotlin.jvm.internal.m.a(tVar2, tVar6)) {
                                                                if (linkedHashMap2.containsKey(y1.i.f36405h)) {
                                                                    obj7 = linkedHashMap3.get(tVar6);
                                                                    if (obj7 == null) {
                                                                        obj7 = null;
                                                                    }
                                                                    charSequence = (a2.g) obj7;
                                                                    if (charSequence == null) {
                                                                        charSequence = str6;
                                                                    }
                                                                    obj8 = linkedHashMap2.get(tVar6);
                                                                    if (obj8 == null) {
                                                                        obj8 = null;
                                                                    }
                                                                    charSequence2 = (a2.g) obj8;
                                                                    if (charSequence2 == null) {
                                                                        charSequence2 = str6;
                                                                    }
                                                                    charSequenceP = t1.e0.P(charSequence2);
                                                                    length = charSequence.length();
                                                                    length2 = charSequence2.length();
                                                                    str4 = str4;
                                                                    if (length > length2) {
                                                                        i11 = length2;
                                                                    } else {
                                                                        i11 = length;
                                                                    }
                                                                    num3 = num3;
                                                                    i12 = 0;
                                                                    while (true) {
                                                                        i13 = i11;
                                                                        if (i12 < i11) {
                                                                            num = num4;
                                                                            if (charSequence.charAt(i12) != charSequence2.charAt(i12)) {
                                                                                i12++;
                                                                                i11 = i13;
                                                                                num4 = num;
                                                                            }
                                                                        } else {
                                                                            num = num4;
                                                                        }
                                                                    }
                                                                    i14 = 0;
                                                                    while (true) {
                                                                        if (i14 < i13 - i12) {
                                                                            i15 = i14;
                                                                            if (charSequence.charAt((length - 1) - i14) != charSequence2.charAt((length2 - 1) - i15)) {
                                                                                i14 = i15 + 1;
                                                                            }
                                                                        } else {
                                                                            i15 = i14;
                                                                        }
                                                                    }
                                                                    int i28 = (length - i15) - i12;
                                                                    int i29 = (length2 - i15) - i12;
                                                                    jVar = nVar2.f36429d;
                                                                    tVar7 = y1.i.f36405h;
                                                                    if (jVar.f36422a.containsKey(tVar7)) {
                                                                        jVarH2 = nVar2.h();
                                                                        i16 = length2;
                                                                        tVar9 = y1.q.C;
                                                                        if (jVarH2.f36422a.containsKey(tVar9)) {
                                                                        }
                                                                        if (nVar2.f36429d.f36422a.containsKey(tVar7)) {
                                                                            jVarH = nVar2.h();
                                                                            tVar8 = y1.q.C;
                                                                            if (jVarH.f36422a.containsKey(tVar8)) {
                                                                                z13 = false;
                                                                            } else {
                                                                                z13 = false;
                                                                            }
                                                                        } else {
                                                                            z13 = false;
                                                                        }
                                                                        if (z12) {
                                                                            i10 = iIntValue;
                                                                            accessibilityEventJ = e0Var.j(e0Var.B(iIntValue), num, num, Integer.valueOf(i16), charSequenceP);
                                                                        } else {
                                                                            i10 = iIntValue;
                                                                            accessibilityEventJ = e0Var.j(e0Var.B(iIntValue), num, num, Integer.valueOf(i16), charSequenceP);
                                                                        }
                                                                        accessibilityEventJ.setClassName("android.widget.EditText");
                                                                        e0Var.F(accessibilityEventJ);
                                                                        if (z12) {
                                                                            long j = ((a2.a0) jVar2.a(y1.q.f36463y)).f52a;
                                                                            accessibilityEventJ.setFromIndex((int) (j >> 32));
                                                                            accessibilityEventJ.setToIndex((int) (j & 4294967295L));
                                                                            e0Var.F(accessibilityEventJ);
                                                                        } else {
                                                                            long j10 = ((a2.a0) jVar2.a(y1.q.f36463y)).f52a;
                                                                            accessibilityEventJ.setFromIndex((int) (j10 >> 32));
                                                                            accessibilityEventJ.setToIndex((int) (j10 & 4294967295L));
                                                                            e0Var.F(accessibilityEventJ);
                                                                        }
                                                                    } else {
                                                                        i16 = length2;
                                                                    }
                                                                    z12 = false;
                                                                    if (nVar2.f36429d.f36422a.containsKey(tVar7)) {
                                                                        jVarH = nVar2.h();
                                                                        tVar8 = y1.q.C;
                                                                        if (jVarH.f36422a.containsKey(tVar8)) {
                                                                            z13 = false;
                                                                        } else {
                                                                            z13 = false;
                                                                        }
                                                                    } else {
                                                                        z13 = false;
                                                                    }
                                                                    if (z12) {
                                                                        i10 = iIntValue;
                                                                        accessibilityEventJ = e0Var.j(e0Var.B(iIntValue), num, num, Integer.valueOf(i16), charSequenceP);
                                                                    } else {
                                                                        i10 = iIntValue;
                                                                        accessibilityEventJ = e0Var.j(e0Var.B(iIntValue), num, num, Integer.valueOf(i16), charSequenceP);
                                                                    }
                                                                    accessibilityEventJ.setClassName("android.widget.EditText");
                                                                    e0Var.F(accessibilityEventJ);
                                                                    if (z12) {
                                                                        long j11 = ((a2.a0) jVar2.a(y1.q.f36463y)).f52a;
                                                                        accessibilityEventJ.setFromIndex((int) (j11 >> 32));
                                                                        accessibilityEventJ.setToIndex((int) (j11 & 4294967295L));
                                                                        e0Var.F(accessibilityEventJ);
                                                                    } else {
                                                                        long j12 = ((a2.a0) jVar2.a(y1.q.f36463y)).f52a;
                                                                        accessibilityEventJ.setFromIndex((int) (j12 >> 32));
                                                                        accessibilityEventJ.setToIndex((int) (j12 & 4294967295L));
                                                                        e0Var.F(accessibilityEventJ);
                                                                    }
                                                                } else {
                                                                    str4 = str4;
                                                                    num3 = num3;
                                                                    num = num4;
                                                                    i10 = iIntValue;
                                                                    arrayList2 = arrayList2;
                                                                    t1.e0.H(e0Var, e0Var.B(i10), 2048, 2, 8);
                                                                }
                                                                i4 = i10;
                                                                num4 = num;
                                                            } else {
                                                                str4 = str4;
                                                                num3 = num3;
                                                                num2 = num4;
                                                                i4 = iIntValue;
                                                                arrayList2 = arrayList2;
                                                                tVar10 = y1.q.f36463y;
                                                                if (kotlin.jvm.internal.m.a(tVar2, tVar10)) {
                                                                    obj9 = linkedHashMap2.get(tVar6);
                                                                    if (obj9 == null) {
                                                                        obj9 = null;
                                                                    }
                                                                    gVar4 = (a2.g) obj9;
                                                                    if (gVar4 != null) {
                                                                        str3 = str6;
                                                                    } else {
                                                                        str3 = str6;
                                                                    }
                                                                    long j13 = ((a2.a0) jVar2.a(tVar10)).f52a;
                                                                    int iB2 = e0Var.B(i4);
                                                                    Integer numValueOf = Integer.valueOf((int) (j13 >> 32));
                                                                    Integer numValueOf2 = Integer.valueOf((int) (j13 & 4294967295L));
                                                                    Integer numValueOf3 = Integer.valueOf(str3.length());
                                                                    CharSequence charSequenceP2 = t1.e0.P(str3);
                                                                    num4 = num2;
                                                                    e0Var.F(e0Var.j(iB2, numValueOf, numValueOf2, numValueOf3, charSequenceP2));
                                                                    e0Var.K(i26);
                                                                } else {
                                                                    tVar11 = tVar;
                                                                    num4 = num2;
                                                                    if (kotlin.jvm.internal.m.a(tVar2, tVar11)) {
                                                                        zA2 = true;
                                                                    } else {
                                                                        zA2 = kotlin.jvm.internal.m.a(tVar2, y1.q.f36454p);
                                                                    }
                                                                    if (zA2) {
                                                                        e0Var.x(aVar3);
                                                                        size = arrayList2.size();
                                                                        i17 = 0;
                                                                        while (true) {
                                                                            if (i17 < size) {
                                                                                y1Var2 = null;
                                                                            } else if (((y1) arrayList2.get(i17)).f32742a == i4) {
                                                                                y1Var2 = (y1) arrayList2.get(i17);
                                                                            } else {
                                                                                i17++;
                                                                            }
                                                                        }
                                                                        kotlin.jvm.internal.m.c(y1Var2);
                                                                        obj10 = linkedHashMap2.get(tVar11);
                                                                        if (obj10 == null) {
                                                                            obj10 = null;
                                                                        }
                                                                        y1Var2.f32746e = (y1.h) obj10;
                                                                        obj11 = linkedHashMap2.get(y1.q.f36454p);
                                                                        if (obj11 == null) {
                                                                            obj11 = null;
                                                                        }
                                                                        y1Var2.f32747f = (y1.h) obj11;
                                                                        if (y1Var2.f32743b.contains(y1Var2)) {
                                                                            sVar2.getSnapshotObserver().a(y1Var2, e0Var.f32564k0, new a0.g(22, y1Var2, e0Var));
                                                                        }
                                                                    } else if (kotlin.jvm.internal.m.a(tVar2, y1.q.f36449k)) {
                                                                        value = entry.getValue();
                                                                        kotlin.jvm.internal.m.d(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                        if (((Boolean) value).booleanValue()) {
                                                                            i18 = 8;
                                                                            e0Var.F(e0Var.i(e0Var.B(i26), 8));
                                                                        } else {
                                                                            i18 = 8;
                                                                        }
                                                                        t1.e0.H(e0Var, e0Var.B(i26), 2048, num4, i18);
                                                                    } else {
                                                                        tVar12 = y1.i.f36417u;
                                                                        if (kotlin.jvm.internal.m.a(tVar2, tVar12)) {
                                                                            list5 = (List) jVar2.a(tVar12);
                                                                            obj13 = linkedHashMap3.get(tVar12);
                                                                            if (obj13 == null) {
                                                                                obj13 = null;
                                                                            }
                                                                            list6 = (List) obj13;
                                                                            if (list6 != null) {
                                                                                linkedHashSet = new LinkedHashSet();
                                                                                if (list5.size() <= 0) {
                                                                                    list5.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                linkedHashSet2 = new LinkedHashSet();
                                                                                if (list6.size() <= 0) {
                                                                                    list6.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                                }
                                                                                z15 = true;
                                                                            } else if (!list5.isEmpty()) {
                                                                                arrayList3 = arrayList2;
                                                                                num4 = num4;
                                                                                iIntValue = i4;
                                                                                arrayList4 = arrayList;
                                                                                str4 = str4;
                                                                                nVar = nVar;
                                                                                num3 = num3;
                                                                                z15 = true;
                                                                            }
                                                                        } else {
                                                                            if (entry.getValue() instanceof y1.a) {
                                                                                Object value5 = entry.getValue();
                                                                                kotlin.jvm.internal.m.d(value5, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                                aVar = (y1.a) value5;
                                                                                obj12 = linkedHashMap3.get((y1.t) entry.getKey());
                                                                                if (obj12 == null) {
                                                                                    obj12 = null;
                                                                                }
                                                                                if (aVar != obj12) {
                                                                                    if (obj12 instanceof y1.a) {
                                                                                        String str8 = aVar.f36387a;
                                                                                        y1.a aVar4 = (y1.a) obj12;
                                                                                        vf.a aVar5 = aVar4.f36388b;
                                                                                        if (kotlin.jvm.internal.m.a(str8, aVar4.f36387a)) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (!z14) {
                                                                                    z15 = false;
                                                                                }
                                                                            }
                                                                            z15 = true;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            arrayList3 = arrayList2;
                                                            num4 = num4;
                                                            iIntValue = i4;
                                                            arrayList4 = arrayList;
                                                            str4 = str4;
                                                            nVar = nVar;
                                                            num3 = num3;
                                                        }
                                                    }
                                                }
                                                num3 = num3;
                                                num4 = num4;
                                                i4 = iIntValue;
                                                arrayList2 = arrayList2;
                                                arrayList3 = arrayList2;
                                                num4 = num4;
                                                iIntValue = i4;
                                                arrayList4 = arrayList;
                                                str4 = str4;
                                                nVar = nVar;
                                                num3 = num3;
                                            }
                                        }
                                        arrayList2 = arrayList3;
                                        i4 = iIntValue;
                                        arrayList3 = arrayList2;
                                        num4 = num4;
                                        iIntValue = i4;
                                        arrayList4 = arrayList;
                                        str4 = str4;
                                        nVar = nVar;
                                        num3 = num3;
                                    }
                                } else {
                                    value2 = entry.getValue();
                                    obj14 = linkedHashMap3.get((y1.t) entry.getKey());
                                    if (obj14 == null) {
                                        obj14 = null;
                                    }
                                    if (kotlin.jvm.internal.m.a(value2, obj14)) {
                                        tVar2 = (y1.t) entry.getKey();
                                        tVar3 = y1.q.f36459u;
                                        if (kotlin.jvm.internal.m.a(tVar2, tVar3)) {
                                            obj = linkedHashMap3.get(tVar3);
                                            if (obj == null) {
                                                obj = null;
                                            }
                                            list = (List) obj;
                                            if (list != null) {
                                                gVar = (a2.g) wf.m.m0(list);
                                            } else {
                                                gVar = null;
                                            }
                                            obj2 = linkedHashMap2.get(tVar3);
                                            if (obj2 == null) {
                                                obj2 = null;
                                            }
                                            list2 = (List) obj2;
                                            if (list2 != null) {
                                                gVar2 = (a2.g) wf.m.m0(list2);
                                            } else {
                                                gVar2 = null;
                                            }
                                            if (!kotlin.jvm.internal.m.a(gVar, gVar2)) {
                                                e0Var.E(i26, String.valueOf(gVar2));
                                            }
                                        } else {
                                            arrayList = arrayList4;
                                            tVar4 = y1.q.f36443d;
                                            if (kotlin.jvm.internal.m.a(tVar2, tVar4)) {
                                                Object value6 = entry.getValue();
                                                kotlin.jvm.internal.m.d(value6, "null cannot be cast to non-null type kotlin.String");
                                                str2 = (String) value6;
                                                if (linkedHashMap3.containsKey(tVar4)) {
                                                    e0Var.J(iIntValue, 8, str2);
                                                }
                                            } else {
                                                if (kotlin.jvm.internal.m.a(tVar2, y1.q.f36441b)) {
                                                    zA = true;
                                                } else {
                                                    zA = kotlin.jvm.internal.m.a(tVar2, y1.q.B);
                                                }
                                                if (zA) {
                                                    t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num3, 8);
                                                    t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num4, 8);
                                                } else {
                                                    arrayList2 = arrayList3;
                                                    if (kotlin.jvm.internal.m.a(tVar2, y1.q.f36442c)) {
                                                        t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num3, 8);
                                                        t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num4, 8);
                                                        nVar = nVar;
                                                    } else {
                                                        tVar5 = y1.q.A;
                                                        if (kotlin.jvm.internal.m.a(tVar2, tVar5)) {
                                                            obj3 = nVar.h().f36422a.get(y1.q.f36457s);
                                                            if (obj3 == null) {
                                                                obj3 = null;
                                                            }
                                                            gVar3 = (y1.g) obj3;
                                                            if (gVar3 == null && gVar3.f36394a == 4) {
                                                                z11 = true;
                                                            } else {
                                                                z11 = false;
                                                            }
                                                            if (z11) {
                                                                obj4 = nVar.h().f36422a.get(tVar5);
                                                                if (obj4 == null) {
                                                                    obj4 = null;
                                                                }
                                                                if (kotlin.jvm.internal.m.a(obj4, Boolean.TRUE)) {
                                                                    accessibilityEventI = e0Var.i(e0Var.B(iIntValue), 4);
                                                                    nVar = nVar;
                                                                    y1.n nVar5 = new y1.n(nVar.f36426a, true, aVar3, jVar2);
                                                                    obj5 = nVar5.h().f36422a.get(y1.q.f36440a);
                                                                    if (obj5 == null) {
                                                                        obj5 = null;
                                                                    }
                                                                    list3 = (List) obj5;
                                                                    if (list3 != null) {
                                                                        strG = hj.g(list3, str4, null, 62);
                                                                    } else {
                                                                        strG = null;
                                                                    }
                                                                    obj6 = nVar5.h().f36422a.get(tVar3);
                                                                    if (obj6 == null) {
                                                                        obj6 = null;
                                                                    }
                                                                    list4 = (List) obj6;
                                                                    if (list4 != null) {
                                                                        strG2 = hj.g(list4, str4, null, 62);
                                                                    } else {
                                                                        strG2 = null;
                                                                    }
                                                                    if (strG != null) {
                                                                        accessibilityEventI.setContentDescription(strG);
                                                                    }
                                                                    if (strG2 != null) {
                                                                        accessibilityEventI.getText().add(strG2);
                                                                    }
                                                                    e0Var.F(accessibilityEventI);
                                                                } else {
                                                                    nVar = nVar;
                                                                    t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num4, 8);
                                                                }
                                                            } else {
                                                                nVar = nVar;
                                                                t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num3, 8);
                                                                t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num4, 8);
                                                            }
                                                        } else {
                                                            nVar = nVar;
                                                            if (kotlin.jvm.internal.m.a(tVar2, y1.q.f36440a)) {
                                                                int iB3 = e0Var.B(iIntValue);
                                                                Object value7 = entry.getValue();
                                                                kotlin.jvm.internal.m.d(value7, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                                e0Var.G(iB3, 2048, 4, (List) value7);
                                                            } else {
                                                                tVar6 = y1.q.f36462x;
                                                                if (kotlin.jvm.internal.m.a(tVar2, tVar6)) {
                                                                    if (linkedHashMap2.containsKey(y1.i.f36405h)) {
                                                                        obj7 = linkedHashMap3.get(tVar6);
                                                                        if (obj7 == null) {
                                                                            obj7 = null;
                                                                        }
                                                                        charSequence = (a2.g) obj7;
                                                                        if (charSequence == null) {
                                                                            charSequence = str6;
                                                                        }
                                                                        obj8 = linkedHashMap2.get(tVar6);
                                                                        if (obj8 == null) {
                                                                            obj8 = null;
                                                                        }
                                                                        charSequence2 = (a2.g) obj8;
                                                                        if (charSequence2 == null) {
                                                                            charSequence2 = str6;
                                                                        }
                                                                        charSequenceP = t1.e0.P(charSequence2);
                                                                        length = charSequence.length();
                                                                        length2 = charSequence2.length();
                                                                        str4 = str4;
                                                                        if (length > length2) {
                                                                            i11 = length2;
                                                                        } else {
                                                                            i11 = length;
                                                                        }
                                                                        num3 = num3;
                                                                        i12 = 0;
                                                                        while (true) {
                                                                            i13 = i11;
                                                                            if (i12 < i11) {
                                                                                num = num4;
                                                                                if (charSequence.charAt(i12) != charSequence2.charAt(i12)) {
                                                                                    i12++;
                                                                                    i11 = i13;
                                                                                    num4 = num;
                                                                                }
                                                                            } else {
                                                                                num = num4;
                                                                            }
                                                                        }
                                                                        i14 = 0;
                                                                        while (true) {
                                                                            if (i14 < i13 - i12) {
                                                                                i15 = i14;
                                                                                if (charSequence.charAt((length - 1) - i14) != charSequence2.charAt((length2 - 1) - i15)) {
                                                                                    i14 = i15 + 1;
                                                                                }
                                                                            } else {
                                                                                i15 = i14;
                                                                            }
                                                                        }
                                                                        int i210 = (length - i15) - i12;
                                                                        int i211 = (length2 - i15) - i12;
                                                                        jVar = nVar2.f36429d;
                                                                        tVar7 = y1.i.f36405h;
                                                                        if (jVar.f36422a.containsKey(tVar7)) {
                                                                            jVarH2 = nVar2.h();
                                                                            i16 = length2;
                                                                            tVar9 = y1.q.C;
                                                                            if (jVarH2.f36422a.containsKey(tVar9) && nVar.h().f36422a.containsKey(tVar9)) {
                                                                                z12 = true;
                                                                            }
                                                                            if (nVar2.f36429d.f36422a.containsKey(tVar7)) {
                                                                                jVarH = nVar2.h();
                                                                                tVar8 = y1.q.C;
                                                                                if (jVarH.f36422a.containsKey(tVar8) || nVar.h().f36422a.containsKey(tVar8)) {
                                                                                    z13 = false;
                                                                                } else {
                                                                                    z13 = true;
                                                                                }
                                                                            } else {
                                                                                z13 = false;
                                                                            }
                                                                            if (z12 || z13) {
                                                                                i10 = iIntValue;
                                                                                accessibilityEventJ = e0Var.j(e0Var.B(iIntValue), num, num, Integer.valueOf(i16), charSequenceP);
                                                                            } else {
                                                                                accessibilityEventJ = e0Var.i(e0Var.B(iIntValue), 16);
                                                                                accessibilityEventJ.setFromIndex(i12);
                                                                                accessibilityEventJ.setRemovedCount(i210);
                                                                                accessibilityEventJ.setAddedCount(i211);
                                                                                accessibilityEventJ.setBeforeText(charSequence);
                                                                                accessibilityEventJ.getText().add(charSequenceP);
                                                                                i10 = iIntValue;
                                                                            }
                                                                            accessibilityEventJ.setClassName("android.widget.EditText");
                                                                            e0Var.F(accessibilityEventJ);
                                                                            if (z12 || z13) {
                                                                                long j14 = ((a2.a0) jVar2.a(y1.q.f36463y)).f52a;
                                                                                accessibilityEventJ.setFromIndex((int) (j14 >> 32));
                                                                                accessibilityEventJ.setToIndex((int) (j14 & 4294967295L));
                                                                                e0Var.F(accessibilityEventJ);
                                                                            }
                                                                        } else {
                                                                            i16 = length2;
                                                                        }
                                                                        z12 = false;
                                                                        if (nVar2.f36429d.f36422a.containsKey(tVar7)) {
                                                                            jVarH = nVar2.h();
                                                                            tVar8 = y1.q.C;
                                                                            if (jVarH.f36422a.containsKey(tVar8)) {
                                                                                z13 = false;
                                                                            } else {
                                                                                z13 = false;
                                                                            }
                                                                        } else {
                                                                            z13 = false;
                                                                        }
                                                                        if (z12) {
                                                                            i10 = iIntValue;
                                                                            accessibilityEventJ = e0Var.j(e0Var.B(iIntValue), num, num, Integer.valueOf(i16), charSequenceP);
                                                                        } else {
                                                                            i10 = iIntValue;
                                                                            accessibilityEventJ = e0Var.j(e0Var.B(iIntValue), num, num, Integer.valueOf(i16), charSequenceP);
                                                                        }
                                                                        accessibilityEventJ.setClassName("android.widget.EditText");
                                                                        e0Var.F(accessibilityEventJ);
                                                                        if (z12) {
                                                                            long j15 = ((a2.a0) jVar2.a(y1.q.f36463y)).f52a;
                                                                            accessibilityEventJ.setFromIndex((int) (j15 >> 32));
                                                                            accessibilityEventJ.setToIndex((int) (j15 & 4294967295L));
                                                                            e0Var.F(accessibilityEventJ);
                                                                        } else {
                                                                            long j16 = ((a2.a0) jVar2.a(y1.q.f36463y)).f52a;
                                                                            accessibilityEventJ.setFromIndex((int) (j16 >> 32));
                                                                            accessibilityEventJ.setToIndex((int) (j16 & 4294967295L));
                                                                            e0Var.F(accessibilityEventJ);
                                                                        }
                                                                    } else {
                                                                        str4 = str4;
                                                                        num3 = num3;
                                                                        num = num4;
                                                                        i10 = iIntValue;
                                                                        arrayList2 = arrayList2;
                                                                        t1.e0.H(e0Var, e0Var.B(i10), 2048, 2, 8);
                                                                    }
                                                                    i4 = i10;
                                                                    num4 = num;
                                                                } else {
                                                                    str4 = str4;
                                                                    num3 = num3;
                                                                    num2 = num4;
                                                                    i4 = iIntValue;
                                                                    arrayList2 = arrayList2;
                                                                    tVar10 = y1.q.f36463y;
                                                                    if (kotlin.jvm.internal.m.a(tVar2, tVar10)) {
                                                                        obj9 = linkedHashMap2.get(tVar6);
                                                                        if (obj9 == null) {
                                                                            obj9 = null;
                                                                        }
                                                                        gVar4 = (a2.g) obj9;
                                                                        if (gVar4 != null || (str3 = gVar4.f79a) == null) {
                                                                            str3 = str6;
                                                                        }
                                                                        long j17 = ((a2.a0) jVar2.a(tVar10)).f52a;
                                                                        int iB4 = e0Var.B(i4);
                                                                        Integer numValueOf4 = Integer.valueOf((int) (j17 >> 32));
                                                                        Integer numValueOf5 = Integer.valueOf((int) (j17 & 4294967295L));
                                                                        Integer numValueOf6 = Integer.valueOf(str3.length());
                                                                        CharSequence charSequenceP3 = t1.e0.P(str3);
                                                                        num4 = num2;
                                                                        e0Var.F(e0Var.j(iB4, numValueOf4, numValueOf5, numValueOf6, charSequenceP3));
                                                                        e0Var.K(i26);
                                                                    } else {
                                                                        tVar11 = tVar;
                                                                        num4 = num2;
                                                                        if (kotlin.jvm.internal.m.a(tVar2, tVar11)) {
                                                                            zA2 = true;
                                                                        } else {
                                                                            zA2 = kotlin.jvm.internal.m.a(tVar2, y1.q.f36454p);
                                                                        }
                                                                        if (zA2) {
                                                                            e0Var.x(aVar3);
                                                                            size = arrayList2.size();
                                                                            i17 = 0;
                                                                            while (true) {
                                                                                if (i17 < size) {
                                                                                    y1Var2 = null;
                                                                                } else if (((y1) arrayList2.get(i17)).f32742a == i4) {
                                                                                    y1Var2 = (y1) arrayList2.get(i17);
                                                                                } else {
                                                                                    i17++;
                                                                                }
                                                                            }
                                                                            kotlin.jvm.internal.m.c(y1Var2);
                                                                            obj10 = linkedHashMap2.get(tVar11);
                                                                            if (obj10 == null) {
                                                                                obj10 = null;
                                                                            }
                                                                            y1Var2.f32746e = (y1.h) obj10;
                                                                            obj11 = linkedHashMap2.get(y1.q.f36454p);
                                                                            if (obj11 == null) {
                                                                                obj11 = null;
                                                                            }
                                                                            y1Var2.f32747f = (y1.h) obj11;
                                                                            if (y1Var2.f32743b.contains(y1Var2)) {
                                                                                sVar2.getSnapshotObserver().a(y1Var2, e0Var.f32564k0, new a0.g(22, y1Var2, e0Var));
                                                                            }
                                                                        } else if (kotlin.jvm.internal.m.a(tVar2, y1.q.f36449k)) {
                                                                            value = entry.getValue();
                                                                            kotlin.jvm.internal.m.d(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                            if (((Boolean) value).booleanValue()) {
                                                                                i18 = 8;
                                                                                e0Var.F(e0Var.i(e0Var.B(i26), 8));
                                                                            } else {
                                                                                i18 = 8;
                                                                            }
                                                                            t1.e0.H(e0Var, e0Var.B(i26), 2048, num4, i18);
                                                                        } else {
                                                                            tVar12 = y1.i.f36417u;
                                                                            if (kotlin.jvm.internal.m.a(tVar2, tVar12)) {
                                                                                list5 = (List) jVar2.a(tVar12);
                                                                                obj13 = linkedHashMap3.get(tVar12);
                                                                                if (obj13 == null) {
                                                                                    obj13 = null;
                                                                                }
                                                                                list6 = (List) obj13;
                                                                                if (list6 != null) {
                                                                                    linkedHashSet = new LinkedHashSet();
                                                                                    if (list5.size() <= 0) {
                                                                                        list5.get(0).getClass();
                                                                                        throw new ClassCastException();
                                                                                    }
                                                                                    linkedHashSet2 = new LinkedHashSet();
                                                                                    if (list6.size() <= 0) {
                                                                                        list6.get(0).getClass();
                                                                                        throw new ClassCastException();
                                                                                    }
                                                                                    if (linkedHashSet.containsAll(linkedHashSet2) || !linkedHashSet2.containsAll(linkedHashSet)) {
                                                                                        z15 = true;
                                                                                    } else {
                                                                                        z15 = false;
                                                                                    }
                                                                                } else if (!list5.isEmpty()) {
                                                                                    arrayList3 = arrayList2;
                                                                                    num4 = num4;
                                                                                    iIntValue = i4;
                                                                                    arrayList4 = arrayList;
                                                                                    str4 = str4;
                                                                                    nVar = nVar;
                                                                                    num3 = num3;
                                                                                    z15 = true;
                                                                                }
                                                                            } else {
                                                                                if (entry.getValue() instanceof y1.a) {
                                                                                    Object value8 = entry.getValue();
                                                                                    kotlin.jvm.internal.m.d(value8, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                                    aVar = (y1.a) value8;
                                                                                    obj12 = linkedHashMap3.get((y1.t) entry.getKey());
                                                                                    if (obj12 == null) {
                                                                                        obj12 = null;
                                                                                    }
                                                                                    if (aVar != obj12) {
                                                                                        if (obj12 instanceof y1.a) {
                                                                                            String str9 = aVar.f36387a;
                                                                                            y1.a aVar6 = (y1.a) obj12;
                                                                                            vf.a aVar7 = aVar6.f36388b;
                                                                                            z14 = kotlin.jvm.internal.m.a(str9, aVar6.f36387a) && ((aVar2 = aVar.f36388b) != null || aVar7 == null) && (aVar2 == null || aVar7 != null);
                                                                                        }
                                                                                    }
                                                                                    if (!z14) {
                                                                                        z15 = false;
                                                                                    }
                                                                                }
                                                                                z15 = true;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                arrayList3 = arrayList2;
                                                                num4 = num4;
                                                                iIntValue = i4;
                                                                arrayList4 = arrayList;
                                                                str4 = str4;
                                                                nVar = nVar;
                                                                num3 = num3;
                                                            }
                                                        }
                                                    }
                                                    num3 = num3;
                                                    num4 = num4;
                                                    i4 = iIntValue;
                                                    arrayList2 = arrayList2;
                                                    arrayList3 = arrayList2;
                                                    num4 = num4;
                                                    iIntValue = i4;
                                                    arrayList4 = arrayList;
                                                    str4 = str4;
                                                    nVar = nVar;
                                                    num3 = num3;
                                                }
                                            }
                                            arrayList2 = arrayList3;
                                            i4 = iIntValue;
                                            arrayList3 = arrayList2;
                                            num4 = num4;
                                            iIntValue = i4;
                                            arrayList4 = arrayList;
                                            str4 = str4;
                                            nVar = nVar;
                                            num3 = num3;
                                        }
                                    }
                                    arrayList = arrayList4;
                                    arrayList2 = arrayList3;
                                    i4 = iIntValue;
                                    arrayList3 = arrayList2;
                                    num4 = num4;
                                    iIntValue = i4;
                                    arrayList4 = arrayList;
                                    str4 = str4;
                                    nVar = nVar;
                                    num3 = num3;
                                }
                            }
                            int size2 = arrayList4.size();
                            int i30 = 0;
                            while (true) {
                                if (i30 < size2) {
                                    int i31 = size2;
                                    if (((y1) arrayList4.get(i30)).f32742a == iIntValue) {
                                        y1Var = (y1) arrayList4.get(i30);
                                    } else {
                                        i30++;
                                        size2 = i31;
                                    }
                                } else {
                                    y1Var = null;
                                }
                            }
                            if (y1Var != null) {
                                z10 = false;
                            } else {
                                y1Var = new y1(iIntValue, arrayList3);
                                z10 = true;
                            }
                            arrayList3.add(y1Var);
                            if (z10) {
                                value2 = entry.getValue();
                                obj14 = linkedHashMap3.get((y1.t) entry.getKey());
                                if (obj14 == null) {
                                    obj14 = null;
                                }
                                if (kotlin.jvm.internal.m.a(value2, obj14)) {
                                    tVar2 = (y1.t) entry.getKey();
                                    tVar3 = y1.q.f36459u;
                                    if (kotlin.jvm.internal.m.a(tVar2, tVar3)) {
                                        obj = linkedHashMap3.get(tVar3);
                                        if (obj == null) {
                                            obj = null;
                                        }
                                        list = (List) obj;
                                        if (list != null) {
                                            gVar = (a2.g) wf.m.m0(list);
                                        } else {
                                            gVar = null;
                                        }
                                        obj2 = linkedHashMap2.get(tVar3);
                                        if (obj2 == null) {
                                            obj2 = null;
                                        }
                                        list2 = (List) obj2;
                                        if (list2 != null) {
                                            gVar2 = (a2.g) wf.m.m0(list2);
                                        } else {
                                            gVar2 = null;
                                        }
                                        if (!kotlin.jvm.internal.m.a(gVar, gVar2)) {
                                            e0Var.E(i26, String.valueOf(gVar2));
                                        }
                                    } else {
                                        arrayList = arrayList4;
                                        tVar4 = y1.q.f36443d;
                                        if (kotlin.jvm.internal.m.a(tVar2, tVar4)) {
                                            Object value9 = entry.getValue();
                                            kotlin.jvm.internal.m.d(value9, "null cannot be cast to non-null type kotlin.String");
                                            str2 = (String) value9;
                                            if (linkedHashMap3.containsKey(tVar4)) {
                                                e0Var.J(iIntValue, 8, str2);
                                            }
                                        } else {
                                            if (kotlin.jvm.internal.m.a(tVar2, y1.q.f36441b)) {
                                                zA = true;
                                            } else {
                                                zA = kotlin.jvm.internal.m.a(tVar2, y1.q.B);
                                            }
                                            if (zA) {
                                                t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num3, 8);
                                                t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num4, 8);
                                            } else {
                                                arrayList2 = arrayList3;
                                                if (kotlin.jvm.internal.m.a(tVar2, y1.q.f36442c)) {
                                                    t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num3, 8);
                                                    t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num4, 8);
                                                    nVar = nVar;
                                                } else {
                                                    tVar5 = y1.q.A;
                                                    if (kotlin.jvm.internal.m.a(tVar2, tVar5)) {
                                                        obj3 = nVar.h().f36422a.get(y1.q.f36457s);
                                                        if (obj3 == null) {
                                                            obj3 = null;
                                                        }
                                                        gVar3 = (y1.g) obj3;
                                                        if (gVar3 == null) {
                                                            z11 = false;
                                                        } else {
                                                            z11 = true;
                                                        }
                                                        if (z11) {
                                                            obj4 = nVar.h().f36422a.get(tVar5);
                                                            if (obj4 == null) {
                                                                obj4 = null;
                                                            }
                                                            if (kotlin.jvm.internal.m.a(obj4, Boolean.TRUE)) {
                                                                accessibilityEventI = e0Var.i(e0Var.B(iIntValue), 4);
                                                                nVar = nVar;
                                                                y1.n nVar6 = new y1.n(nVar.f36426a, true, aVar3, jVar2);
                                                                obj5 = nVar6.h().f36422a.get(y1.q.f36440a);
                                                                if (obj5 == null) {
                                                                    obj5 = null;
                                                                }
                                                                list3 = (List) obj5;
                                                                if (list3 != null) {
                                                                    strG = hj.g(list3, str4, null, 62);
                                                                } else {
                                                                    strG = null;
                                                                }
                                                                obj6 = nVar6.h().f36422a.get(tVar3);
                                                                if (obj6 == null) {
                                                                    obj6 = null;
                                                                }
                                                                list4 = (List) obj6;
                                                                if (list4 != null) {
                                                                    strG2 = hj.g(list4, str4, null, 62);
                                                                } else {
                                                                    strG2 = null;
                                                                }
                                                                if (strG != null) {
                                                                    accessibilityEventI.setContentDescription(strG);
                                                                }
                                                                if (strG2 != null) {
                                                                    accessibilityEventI.getText().add(strG2);
                                                                }
                                                                e0Var.F(accessibilityEventI);
                                                            } else {
                                                                nVar = nVar;
                                                                t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num4, 8);
                                                            }
                                                        } else {
                                                            nVar = nVar;
                                                            t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num3, 8);
                                                            t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num4, 8);
                                                        }
                                                    } else {
                                                        nVar = nVar;
                                                        if (kotlin.jvm.internal.m.a(tVar2, y1.q.f36440a)) {
                                                            int iB5 = e0Var.B(iIntValue);
                                                            Object value10 = entry.getValue();
                                                            kotlin.jvm.internal.m.d(value10, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                            e0Var.G(iB5, 2048, 4, (List) value10);
                                                        } else {
                                                            tVar6 = y1.q.f36462x;
                                                            if (kotlin.jvm.internal.m.a(tVar2, tVar6)) {
                                                                if (linkedHashMap2.containsKey(y1.i.f36405h)) {
                                                                    obj7 = linkedHashMap3.get(tVar6);
                                                                    if (obj7 == null) {
                                                                        obj7 = null;
                                                                    }
                                                                    charSequence = (a2.g) obj7;
                                                                    if (charSequence == null) {
                                                                        charSequence = str6;
                                                                    }
                                                                    obj8 = linkedHashMap2.get(tVar6);
                                                                    if (obj8 == null) {
                                                                        obj8 = null;
                                                                    }
                                                                    charSequence2 = (a2.g) obj8;
                                                                    if (charSequence2 == null) {
                                                                        charSequence2 = str6;
                                                                    }
                                                                    charSequenceP = t1.e0.P(charSequence2);
                                                                    length = charSequence.length();
                                                                    length2 = charSequence2.length();
                                                                    str4 = str4;
                                                                    if (length > length2) {
                                                                        i11 = length2;
                                                                    } else {
                                                                        i11 = length;
                                                                    }
                                                                    num3 = num3;
                                                                    i12 = 0;
                                                                    while (true) {
                                                                        i13 = i11;
                                                                        if (i12 < i11) {
                                                                            num = num4;
                                                                            if (charSequence.charAt(i12) != charSequence2.charAt(i12)) {
                                                                                i12++;
                                                                                i11 = i13;
                                                                                num4 = num;
                                                                            }
                                                                        } else {
                                                                            num = num4;
                                                                        }
                                                                    }
                                                                    i14 = 0;
                                                                    while (true) {
                                                                        if (i14 < i13 - i12) {
                                                                            i15 = i14;
                                                                            if (charSequence.charAt((length - 1) - i14) != charSequence2.charAt((length2 - 1) - i15)) {
                                                                                i14 = i15 + 1;
                                                                            }
                                                                        } else {
                                                                            i15 = i14;
                                                                        }
                                                                    }
                                                                    int i212 = (length - i15) - i12;
                                                                    int i213 = (length2 - i15) - i12;
                                                                    jVar = nVar2.f36429d;
                                                                    tVar7 = y1.i.f36405h;
                                                                    if (jVar.f36422a.containsKey(tVar7)) {
                                                                        jVarH2 = nVar2.h();
                                                                        i16 = length2;
                                                                        tVar9 = y1.q.C;
                                                                        if (jVarH2.f36422a.containsKey(tVar9)) {
                                                                        }
                                                                        if (nVar2.f36429d.f36422a.containsKey(tVar7)) {
                                                                            jVarH = nVar2.h();
                                                                            tVar8 = y1.q.C;
                                                                            if (jVarH.f36422a.containsKey(tVar8)) {
                                                                                z13 = false;
                                                                            } else {
                                                                                z13 = false;
                                                                            }
                                                                        } else {
                                                                            z13 = false;
                                                                        }
                                                                        if (z12) {
                                                                            i10 = iIntValue;
                                                                            accessibilityEventJ = e0Var.j(e0Var.B(iIntValue), num, num, Integer.valueOf(i16), charSequenceP);
                                                                        } else {
                                                                            i10 = iIntValue;
                                                                            accessibilityEventJ = e0Var.j(e0Var.B(iIntValue), num, num, Integer.valueOf(i16), charSequenceP);
                                                                        }
                                                                        accessibilityEventJ.setClassName("android.widget.EditText");
                                                                        e0Var.F(accessibilityEventJ);
                                                                        if (z12) {
                                                                            long j18 = ((a2.a0) jVar2.a(y1.q.f36463y)).f52a;
                                                                            accessibilityEventJ.setFromIndex((int) (j18 >> 32));
                                                                            accessibilityEventJ.setToIndex((int) (j18 & 4294967295L));
                                                                            e0Var.F(accessibilityEventJ);
                                                                        } else {
                                                                            long j19 = ((a2.a0) jVar2.a(y1.q.f36463y)).f52a;
                                                                            accessibilityEventJ.setFromIndex((int) (j19 >> 32));
                                                                            accessibilityEventJ.setToIndex((int) (j19 & 4294967295L));
                                                                            e0Var.F(accessibilityEventJ);
                                                                        }
                                                                    } else {
                                                                        i16 = length2;
                                                                    }
                                                                    z12 = false;
                                                                    if (nVar2.f36429d.f36422a.containsKey(tVar7)) {
                                                                        jVarH = nVar2.h();
                                                                        tVar8 = y1.q.C;
                                                                        if (jVarH.f36422a.containsKey(tVar8)) {
                                                                            z13 = false;
                                                                        } else {
                                                                            z13 = false;
                                                                        }
                                                                    } else {
                                                                        z13 = false;
                                                                    }
                                                                    if (z12) {
                                                                        i10 = iIntValue;
                                                                        accessibilityEventJ = e0Var.j(e0Var.B(iIntValue), num, num, Integer.valueOf(i16), charSequenceP);
                                                                    } else {
                                                                        i10 = iIntValue;
                                                                        accessibilityEventJ = e0Var.j(e0Var.B(iIntValue), num, num, Integer.valueOf(i16), charSequenceP);
                                                                    }
                                                                    accessibilityEventJ.setClassName("android.widget.EditText");
                                                                    e0Var.F(accessibilityEventJ);
                                                                    if (z12) {
                                                                        long j110 = ((a2.a0) jVar2.a(y1.q.f36463y)).f52a;
                                                                        accessibilityEventJ.setFromIndex((int) (j110 >> 32));
                                                                        accessibilityEventJ.setToIndex((int) (j110 & 4294967295L));
                                                                        e0Var.F(accessibilityEventJ);
                                                                    } else {
                                                                        long j111 = ((a2.a0) jVar2.a(y1.q.f36463y)).f52a;
                                                                        accessibilityEventJ.setFromIndex((int) (j111 >> 32));
                                                                        accessibilityEventJ.setToIndex((int) (j111 & 4294967295L));
                                                                        e0Var.F(accessibilityEventJ);
                                                                    }
                                                                } else {
                                                                    str4 = str4;
                                                                    num3 = num3;
                                                                    num = num4;
                                                                    i10 = iIntValue;
                                                                    arrayList2 = arrayList2;
                                                                    t1.e0.H(e0Var, e0Var.B(i10), 2048, 2, 8);
                                                                }
                                                                i4 = i10;
                                                                num4 = num;
                                                            } else {
                                                                str4 = str4;
                                                                num3 = num3;
                                                                num2 = num4;
                                                                i4 = iIntValue;
                                                                arrayList2 = arrayList2;
                                                                tVar10 = y1.q.f36463y;
                                                                if (kotlin.jvm.internal.m.a(tVar2, tVar10)) {
                                                                    obj9 = linkedHashMap2.get(tVar6);
                                                                    if (obj9 == null) {
                                                                        obj9 = null;
                                                                    }
                                                                    gVar4 = (a2.g) obj9;
                                                                    if (gVar4 != null) {
                                                                        str3 = str6;
                                                                    } else {
                                                                        str3 = str6;
                                                                    }
                                                                    long j112 = ((a2.a0) jVar2.a(tVar10)).f52a;
                                                                    int iB6 = e0Var.B(i4);
                                                                    Integer numValueOf7 = Integer.valueOf((int) (j112 >> 32));
                                                                    Integer numValueOf8 = Integer.valueOf((int) (j112 & 4294967295L));
                                                                    Integer numValueOf9 = Integer.valueOf(str3.length());
                                                                    CharSequence charSequenceP4 = t1.e0.P(str3);
                                                                    num4 = num2;
                                                                    e0Var.F(e0Var.j(iB6, numValueOf7, numValueOf8, numValueOf9, charSequenceP4));
                                                                    e0Var.K(i26);
                                                                } else {
                                                                    tVar11 = tVar;
                                                                    num4 = num2;
                                                                    if (kotlin.jvm.internal.m.a(tVar2, tVar11)) {
                                                                        zA2 = true;
                                                                    } else {
                                                                        zA2 = kotlin.jvm.internal.m.a(tVar2, y1.q.f36454p);
                                                                    }
                                                                    if (zA2) {
                                                                        e0Var.x(aVar3);
                                                                        size = arrayList2.size();
                                                                        i17 = 0;
                                                                        while (true) {
                                                                            if (i17 < size) {
                                                                                y1Var2 = null;
                                                                            } else if (((y1) arrayList2.get(i17)).f32742a == i4) {
                                                                                y1Var2 = (y1) arrayList2.get(i17);
                                                                            } else {
                                                                                i17++;
                                                                            }
                                                                        }
                                                                        kotlin.jvm.internal.m.c(y1Var2);
                                                                        obj10 = linkedHashMap2.get(tVar11);
                                                                        if (obj10 == null) {
                                                                            obj10 = null;
                                                                        }
                                                                        y1Var2.f32746e = (y1.h) obj10;
                                                                        obj11 = linkedHashMap2.get(y1.q.f36454p);
                                                                        if (obj11 == null) {
                                                                            obj11 = null;
                                                                        }
                                                                        y1Var2.f32747f = (y1.h) obj11;
                                                                        if (y1Var2.f32743b.contains(y1Var2)) {
                                                                            sVar2.getSnapshotObserver().a(y1Var2, e0Var.f32564k0, new a0.g(22, y1Var2, e0Var));
                                                                        }
                                                                    } else if (kotlin.jvm.internal.m.a(tVar2, y1.q.f36449k)) {
                                                                        value = entry.getValue();
                                                                        kotlin.jvm.internal.m.d(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                        if (((Boolean) value).booleanValue()) {
                                                                            i18 = 8;
                                                                            e0Var.F(e0Var.i(e0Var.B(i26), 8));
                                                                        } else {
                                                                            i18 = 8;
                                                                        }
                                                                        t1.e0.H(e0Var, e0Var.B(i26), 2048, num4, i18);
                                                                    } else {
                                                                        tVar12 = y1.i.f36417u;
                                                                        if (kotlin.jvm.internal.m.a(tVar2, tVar12)) {
                                                                            list5 = (List) jVar2.a(tVar12);
                                                                            obj13 = linkedHashMap3.get(tVar12);
                                                                            if (obj13 == null) {
                                                                                obj13 = null;
                                                                            }
                                                                            list6 = (List) obj13;
                                                                            if (list6 != null) {
                                                                                linkedHashSet = new LinkedHashSet();
                                                                                if (list5.size() <= 0) {
                                                                                    list5.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                linkedHashSet2 = new LinkedHashSet();
                                                                                if (list6.size() <= 0) {
                                                                                    list6.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                                }
                                                                                z15 = true;
                                                                            } else if (!list5.isEmpty()) {
                                                                                arrayList3 = arrayList2;
                                                                                num4 = num4;
                                                                                iIntValue = i4;
                                                                                arrayList4 = arrayList;
                                                                                str4 = str4;
                                                                                nVar = nVar;
                                                                                num3 = num3;
                                                                                z15 = true;
                                                                            }
                                                                        } else {
                                                                            if (entry.getValue() instanceof y1.a) {
                                                                                Object value11 = entry.getValue();
                                                                                kotlin.jvm.internal.m.d(value11, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                                aVar = (y1.a) value11;
                                                                                obj12 = linkedHashMap3.get((y1.t) entry.getKey());
                                                                                if (obj12 == null) {
                                                                                    obj12 = null;
                                                                                }
                                                                                if (aVar != obj12) {
                                                                                    if (obj12 instanceof y1.a) {
                                                                                        String str10 = aVar.f36387a;
                                                                                        y1.a aVar8 = (y1.a) obj12;
                                                                                        vf.a aVar9 = aVar8.f36388b;
                                                                                        if (kotlin.jvm.internal.m.a(str10, aVar8.f36387a)) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (!z14) {
                                                                                    z15 = false;
                                                                                }
                                                                            }
                                                                            z15 = true;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            arrayList3 = arrayList2;
                                                            num4 = num4;
                                                            iIntValue = i4;
                                                            arrayList4 = arrayList;
                                                            str4 = str4;
                                                            nVar = nVar;
                                                            num3 = num3;
                                                        }
                                                    }
                                                }
                                                num3 = num3;
                                                num4 = num4;
                                                i4 = iIntValue;
                                                arrayList2 = arrayList2;
                                                arrayList3 = arrayList2;
                                                num4 = num4;
                                                iIntValue = i4;
                                                arrayList4 = arrayList;
                                                str4 = str4;
                                                nVar = nVar;
                                                num3 = num3;
                                            }
                                        }
                                        arrayList2 = arrayList3;
                                        i4 = iIntValue;
                                        arrayList3 = arrayList2;
                                        num4 = num4;
                                        iIntValue = i4;
                                        arrayList4 = arrayList;
                                        str4 = str4;
                                        nVar = nVar;
                                        num3 = num3;
                                    }
                                }
                                arrayList = arrayList4;
                                arrayList2 = arrayList3;
                                i4 = iIntValue;
                                arrayList3 = arrayList2;
                                num4 = num4;
                                iIntValue = i4;
                                arrayList4 = arrayList;
                                str4 = str4;
                                nVar = nVar;
                                num3 = num3;
                            } else {
                                tVar2 = (y1.t) entry.getKey();
                                tVar3 = y1.q.f36459u;
                                if (kotlin.jvm.internal.m.a(tVar2, tVar3)) {
                                    obj = linkedHashMap3.get(tVar3);
                                    if (obj == null) {
                                        obj = null;
                                    }
                                    list = (List) obj;
                                    if (list != null) {
                                        gVar = (a2.g) wf.m.m0(list);
                                    } else {
                                        gVar = null;
                                    }
                                    obj2 = linkedHashMap2.get(tVar3);
                                    if (obj2 == null) {
                                        obj2 = null;
                                    }
                                    list2 = (List) obj2;
                                    if (list2 != null) {
                                        gVar2 = (a2.g) wf.m.m0(list2);
                                    } else {
                                        gVar2 = null;
                                    }
                                    if (!kotlin.jvm.internal.m.a(gVar, gVar2)) {
                                        e0Var.E(i26, String.valueOf(gVar2));
                                    }
                                    arrayList = arrayList4;
                                    arrayList2 = arrayList3;
                                    i4 = iIntValue;
                                    arrayList3 = arrayList2;
                                    num4 = num4;
                                    iIntValue = i4;
                                    arrayList4 = arrayList;
                                    str4 = str4;
                                    nVar = nVar;
                                    num3 = num3;
                                } else {
                                    arrayList = arrayList4;
                                    tVar4 = y1.q.f36443d;
                                    if (kotlin.jvm.internal.m.a(tVar2, tVar4)) {
                                        Object value12 = entry.getValue();
                                        kotlin.jvm.internal.m.d(value12, "null cannot be cast to non-null type kotlin.String");
                                        str2 = (String) value12;
                                        if (linkedHashMap3.containsKey(tVar4)) {
                                            e0Var.J(iIntValue, 8, str2);
                                        }
                                    } else {
                                        if (kotlin.jvm.internal.m.a(tVar2, y1.q.f36441b)) {
                                            zA = true;
                                        } else {
                                            zA = kotlin.jvm.internal.m.a(tVar2, y1.q.B);
                                        }
                                        if (zA) {
                                            t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num3, 8);
                                            t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num4, 8);
                                        } else {
                                            arrayList2 = arrayList3;
                                            if (kotlin.jvm.internal.m.a(tVar2, y1.q.f36442c)) {
                                                t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num3, 8);
                                                t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num4, 8);
                                                nVar = nVar;
                                            } else {
                                                tVar5 = y1.q.A;
                                                if (kotlin.jvm.internal.m.a(tVar2, tVar5)) {
                                                    obj3 = nVar.h().f36422a.get(y1.q.f36457s);
                                                    if (obj3 == null) {
                                                        obj3 = null;
                                                    }
                                                    gVar3 = (y1.g) obj3;
                                                    if (gVar3 == null) {
                                                        z11 = false;
                                                    } else {
                                                        z11 = true;
                                                    }
                                                    if (z11) {
                                                        obj4 = nVar.h().f36422a.get(tVar5);
                                                        if (obj4 == null) {
                                                            obj4 = null;
                                                        }
                                                        if (kotlin.jvm.internal.m.a(obj4, Boolean.TRUE)) {
                                                            accessibilityEventI = e0Var.i(e0Var.B(iIntValue), 4);
                                                            nVar = nVar;
                                                            y1.n nVar7 = new y1.n(nVar.f36426a, true, aVar3, jVar2);
                                                            obj5 = nVar7.h().f36422a.get(y1.q.f36440a);
                                                            if (obj5 == null) {
                                                                obj5 = null;
                                                            }
                                                            list3 = (List) obj5;
                                                            if (list3 != null) {
                                                                strG = hj.g(list3, str4, null, 62);
                                                            } else {
                                                                strG = null;
                                                            }
                                                            obj6 = nVar7.h().f36422a.get(tVar3);
                                                            if (obj6 == null) {
                                                                obj6 = null;
                                                            }
                                                            list4 = (List) obj6;
                                                            if (list4 != null) {
                                                                strG2 = hj.g(list4, str4, null, 62);
                                                            } else {
                                                                strG2 = null;
                                                            }
                                                            if (strG != null) {
                                                                accessibilityEventI.setContentDescription(strG);
                                                            }
                                                            if (strG2 != null) {
                                                                accessibilityEventI.getText().add(strG2);
                                                            }
                                                            e0Var.F(accessibilityEventI);
                                                        } else {
                                                            nVar = nVar;
                                                            t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num4, 8);
                                                        }
                                                    } else {
                                                        nVar = nVar;
                                                        t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num3, 8);
                                                        t1.e0.H(e0Var, e0Var.B(iIntValue), 2048, num4, 8);
                                                    }
                                                } else {
                                                    nVar = nVar;
                                                    if (kotlin.jvm.internal.m.a(tVar2, y1.q.f36440a)) {
                                                        int iB7 = e0Var.B(iIntValue);
                                                        Object value13 = entry.getValue();
                                                        kotlin.jvm.internal.m.d(value13, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                        e0Var.G(iB7, 2048, 4, (List) value13);
                                                    } else {
                                                        tVar6 = y1.q.f36462x;
                                                        if (kotlin.jvm.internal.m.a(tVar2, tVar6)) {
                                                            if (linkedHashMap2.containsKey(y1.i.f36405h)) {
                                                                obj7 = linkedHashMap3.get(tVar6);
                                                                if (obj7 == null) {
                                                                    obj7 = null;
                                                                }
                                                                charSequence = (a2.g) obj7;
                                                                if (charSequence == null) {
                                                                    charSequence = str6;
                                                                }
                                                                obj8 = linkedHashMap2.get(tVar6);
                                                                if (obj8 == null) {
                                                                    obj8 = null;
                                                                }
                                                                charSequence2 = (a2.g) obj8;
                                                                if (charSequence2 == null) {
                                                                    charSequence2 = str6;
                                                                }
                                                                charSequenceP = t1.e0.P(charSequence2);
                                                                length = charSequence.length();
                                                                length2 = charSequence2.length();
                                                                str4 = str4;
                                                                if (length > length2) {
                                                                    i11 = length2;
                                                                } else {
                                                                    i11 = length;
                                                                }
                                                                num3 = num3;
                                                                i12 = 0;
                                                                while (true) {
                                                                    i13 = i11;
                                                                    if (i12 < i11) {
                                                                        num = num4;
                                                                        if (charSequence.charAt(i12) != charSequence2.charAt(i12)) {
                                                                            i12++;
                                                                            i11 = i13;
                                                                            num4 = num;
                                                                        }
                                                                    } else {
                                                                        num = num4;
                                                                    }
                                                                }
                                                                i14 = 0;
                                                                while (true) {
                                                                    if (i14 < i13 - i12) {
                                                                        i15 = i14;
                                                                        if (charSequence.charAt((length - 1) - i14) != charSequence2.charAt((length2 - 1) - i15)) {
                                                                            i14 = i15 + 1;
                                                                        }
                                                                    } else {
                                                                        i15 = i14;
                                                                    }
                                                                }
                                                                int i214 = (length - i15) - i12;
                                                                int i215 = (length2 - i15) - i12;
                                                                jVar = nVar2.f36429d;
                                                                tVar7 = y1.i.f36405h;
                                                                if (jVar.f36422a.containsKey(tVar7)) {
                                                                    jVarH2 = nVar2.h();
                                                                    i16 = length2;
                                                                    tVar9 = y1.q.C;
                                                                    if (jVarH2.f36422a.containsKey(tVar9)) {
                                                                    }
                                                                    if (nVar2.f36429d.f36422a.containsKey(tVar7)) {
                                                                        jVarH = nVar2.h();
                                                                        tVar8 = y1.q.C;
                                                                        if (jVarH.f36422a.containsKey(tVar8)) {
                                                                            z13 = false;
                                                                        } else {
                                                                            z13 = false;
                                                                        }
                                                                    } else {
                                                                        z13 = false;
                                                                    }
                                                                    if (z12) {
                                                                        i10 = iIntValue;
                                                                        accessibilityEventJ = e0Var.j(e0Var.B(iIntValue), num, num, Integer.valueOf(i16), charSequenceP);
                                                                    } else {
                                                                        i10 = iIntValue;
                                                                        accessibilityEventJ = e0Var.j(e0Var.B(iIntValue), num, num, Integer.valueOf(i16), charSequenceP);
                                                                    }
                                                                    accessibilityEventJ.setClassName("android.widget.EditText");
                                                                    e0Var.F(accessibilityEventJ);
                                                                    if (z12) {
                                                                        long j113 = ((a2.a0) jVar2.a(y1.q.f36463y)).f52a;
                                                                        accessibilityEventJ.setFromIndex((int) (j113 >> 32));
                                                                        accessibilityEventJ.setToIndex((int) (j113 & 4294967295L));
                                                                        e0Var.F(accessibilityEventJ);
                                                                    } else {
                                                                        long j114 = ((a2.a0) jVar2.a(y1.q.f36463y)).f52a;
                                                                        accessibilityEventJ.setFromIndex((int) (j114 >> 32));
                                                                        accessibilityEventJ.setToIndex((int) (j114 & 4294967295L));
                                                                        e0Var.F(accessibilityEventJ);
                                                                    }
                                                                } else {
                                                                    i16 = length2;
                                                                }
                                                                z12 = false;
                                                                if (nVar2.f36429d.f36422a.containsKey(tVar7)) {
                                                                    jVarH = nVar2.h();
                                                                    tVar8 = y1.q.C;
                                                                    if (jVarH.f36422a.containsKey(tVar8)) {
                                                                        z13 = false;
                                                                    } else {
                                                                        z13 = false;
                                                                    }
                                                                } else {
                                                                    z13 = false;
                                                                }
                                                                if (z12) {
                                                                    i10 = iIntValue;
                                                                    accessibilityEventJ = e0Var.j(e0Var.B(iIntValue), num, num, Integer.valueOf(i16), charSequenceP);
                                                                } else {
                                                                    i10 = iIntValue;
                                                                    accessibilityEventJ = e0Var.j(e0Var.B(iIntValue), num, num, Integer.valueOf(i16), charSequenceP);
                                                                }
                                                                accessibilityEventJ.setClassName("android.widget.EditText");
                                                                e0Var.F(accessibilityEventJ);
                                                                if (z12) {
                                                                    long j115 = ((a2.a0) jVar2.a(y1.q.f36463y)).f52a;
                                                                    accessibilityEventJ.setFromIndex((int) (j115 >> 32));
                                                                    accessibilityEventJ.setToIndex((int) (j115 & 4294967295L));
                                                                    e0Var.F(accessibilityEventJ);
                                                                } else {
                                                                    long j116 = ((a2.a0) jVar2.a(y1.q.f36463y)).f52a;
                                                                    accessibilityEventJ.setFromIndex((int) (j116 >> 32));
                                                                    accessibilityEventJ.setToIndex((int) (j116 & 4294967295L));
                                                                    e0Var.F(accessibilityEventJ);
                                                                }
                                                            } else {
                                                                str4 = str4;
                                                                num3 = num3;
                                                                num = num4;
                                                                i10 = iIntValue;
                                                                arrayList2 = arrayList2;
                                                                t1.e0.H(e0Var, e0Var.B(i10), 2048, 2, 8);
                                                            }
                                                            i4 = i10;
                                                            num4 = num;
                                                        } else {
                                                            str4 = str4;
                                                            num3 = num3;
                                                            num2 = num4;
                                                            i4 = iIntValue;
                                                            arrayList2 = arrayList2;
                                                            tVar10 = y1.q.f36463y;
                                                            if (kotlin.jvm.internal.m.a(tVar2, tVar10)) {
                                                                obj9 = linkedHashMap2.get(tVar6);
                                                                if (obj9 == null) {
                                                                    obj9 = null;
                                                                }
                                                                gVar4 = (a2.g) obj9;
                                                                if (gVar4 != null) {
                                                                    str3 = str6;
                                                                } else {
                                                                    str3 = str6;
                                                                }
                                                                long j117 = ((a2.a0) jVar2.a(tVar10)).f52a;
                                                                int iB8 = e0Var.B(i4);
                                                                Integer numValueOf10 = Integer.valueOf((int) (j117 >> 32));
                                                                Integer numValueOf11 = Integer.valueOf((int) (j117 & 4294967295L));
                                                                Integer numValueOf12 = Integer.valueOf(str3.length());
                                                                CharSequence charSequenceP5 = t1.e0.P(str3);
                                                                num4 = num2;
                                                                e0Var.F(e0Var.j(iB8, numValueOf10, numValueOf11, numValueOf12, charSequenceP5));
                                                                e0Var.K(i26);
                                                            } else {
                                                                tVar11 = tVar;
                                                                num4 = num2;
                                                                if (kotlin.jvm.internal.m.a(tVar2, tVar11)) {
                                                                    zA2 = true;
                                                                } else {
                                                                    zA2 = kotlin.jvm.internal.m.a(tVar2, y1.q.f36454p);
                                                                }
                                                                if (zA2) {
                                                                    e0Var.x(aVar3);
                                                                    size = arrayList2.size();
                                                                    i17 = 0;
                                                                    while (true) {
                                                                        if (i17 < size) {
                                                                            y1Var2 = null;
                                                                        } else if (((y1) arrayList2.get(i17)).f32742a == i4) {
                                                                            y1Var2 = (y1) arrayList2.get(i17);
                                                                        } else {
                                                                            i17++;
                                                                        }
                                                                    }
                                                                    kotlin.jvm.internal.m.c(y1Var2);
                                                                    obj10 = linkedHashMap2.get(tVar11);
                                                                    if (obj10 == null) {
                                                                        obj10 = null;
                                                                    }
                                                                    y1Var2.f32746e = (y1.h) obj10;
                                                                    obj11 = linkedHashMap2.get(y1.q.f36454p);
                                                                    if (obj11 == null) {
                                                                        obj11 = null;
                                                                    }
                                                                    y1Var2.f32747f = (y1.h) obj11;
                                                                    if (y1Var2.f32743b.contains(y1Var2)) {
                                                                        sVar2.getSnapshotObserver().a(y1Var2, e0Var.f32564k0, new a0.g(22, y1Var2, e0Var));
                                                                    }
                                                                } else if (kotlin.jvm.internal.m.a(tVar2, y1.q.f36449k)) {
                                                                    value = entry.getValue();
                                                                    kotlin.jvm.internal.m.d(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                    if (((Boolean) value).booleanValue()) {
                                                                        i18 = 8;
                                                                        e0Var.F(e0Var.i(e0Var.B(i26), 8));
                                                                    } else {
                                                                        i18 = 8;
                                                                    }
                                                                    t1.e0.H(e0Var, e0Var.B(i26), 2048, num4, i18);
                                                                } else {
                                                                    tVar12 = y1.i.f36417u;
                                                                    if (kotlin.jvm.internal.m.a(tVar2, tVar12)) {
                                                                        list5 = (List) jVar2.a(tVar12);
                                                                        obj13 = linkedHashMap3.get(tVar12);
                                                                        if (obj13 == null) {
                                                                            obj13 = null;
                                                                        }
                                                                        list6 = (List) obj13;
                                                                        if (list6 != null) {
                                                                            linkedHashSet = new LinkedHashSet();
                                                                            if (list5.size() <= 0) {
                                                                                list5.get(0).getClass();
                                                                                throw new ClassCastException();
                                                                            }
                                                                            linkedHashSet2 = new LinkedHashSet();
                                                                            if (list6.size() <= 0) {
                                                                                list6.get(0).getClass();
                                                                                throw new ClassCastException();
                                                                            }
                                                                            if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                            }
                                                                            z15 = true;
                                                                        } else if (!list5.isEmpty()) {
                                                                            arrayList3 = arrayList2;
                                                                            num4 = num4;
                                                                            iIntValue = i4;
                                                                            arrayList4 = arrayList;
                                                                            str4 = str4;
                                                                            nVar = nVar;
                                                                            num3 = num3;
                                                                            z15 = true;
                                                                        }
                                                                    } else {
                                                                        if (entry.getValue() instanceof y1.a) {
                                                                            Object value14 = entry.getValue();
                                                                            kotlin.jvm.internal.m.d(value14, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                            aVar = (y1.a) value14;
                                                                            obj12 = linkedHashMap3.get((y1.t) entry.getKey());
                                                                            if (obj12 == null) {
                                                                                obj12 = null;
                                                                            }
                                                                            if (aVar != obj12) {
                                                                                if (obj12 instanceof y1.a) {
                                                                                    String str11 = aVar.f36387a;
                                                                                    y1.a aVar10 = (y1.a) obj12;
                                                                                    vf.a aVar11 = aVar10.f36388b;
                                                                                    if (kotlin.jvm.internal.m.a(str11, aVar10.f36387a)) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (!z14) {
                                                                                z15 = false;
                                                                            }
                                                                        }
                                                                        z15 = true;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        arrayList3 = arrayList2;
                                                        num4 = num4;
                                                        iIntValue = i4;
                                                        arrayList4 = arrayList;
                                                        str4 = str4;
                                                        nVar = nVar;
                                                        num3 = num3;
                                                    }
                                                }
                                            }
                                            num3 = num3;
                                            num4 = num4;
                                            i4 = iIntValue;
                                            arrayList2 = arrayList2;
                                            arrayList3 = arrayList2;
                                            num4 = num4;
                                            iIntValue = i4;
                                            arrayList4 = arrayList;
                                            str4 = str4;
                                            nVar = nVar;
                                            num3 = num3;
                                        }
                                    }
                                    arrayList2 = arrayList3;
                                    i4 = iIntValue;
                                    arrayList3 = arrayList2;
                                    num4 = num4;
                                    iIntValue = i4;
                                    arrayList4 = arrayList;
                                    str4 = str4;
                                    nVar = nVar;
                                    num3 = num3;
                                }
                            }
                            break;
                        }
                    } else {
                        Iterator it5 = jVar2.iterator();
                        while (it5.hasNext()) {
                            Object key2 = ((Map.Entry) it5.next()).getKey();
                            y1.t tVar14 = y1.q.f36459u;
                            if (kotlin.jvm.internal.m.a(key2, tVar14)) {
                                Object obj15 = linkedHashMap2.get(tVar14);
                                if (obj15 == null) {
                                    obj15 = null;
                                }
                                List list7 = (List) obj15;
                                e0Var.E(i26, String.valueOf(list7 != null ? (a2.g) wf.m.m0(list7) : null));
                            }
                        }
                    }
                }
                t1.s sVar3 = sVar2;
                LinkedHashMap linkedHashMap5 = linkedHashMap;
                int i32 = 32;
                q.f fVar2 = new q.f(0);
                q.f fVar3 = e0Var.Z;
                fVar3.getClass();
                q.a aVar12 = new q.a(fVar3);
                while (aVar12.hasNext()) {
                    int iIntValue2 = ((Number) aVar12.next()).intValue();
                    z1 z1Var2 = (z1) e0Var.o().get(Integer.valueOf(iIntValue2));
                    y1.n nVar8 = z1Var2 != null ? z1Var2.f32758a : null;
                    if (nVar8 != null) {
                        if (!nVar8.h().f36422a.containsKey(y1.q.f36443d)) {
                        }
                    }
                    fVar2.add(Integer.valueOf(iIntValue2));
                    LinkedHashMap linkedHashMap6 = linkedHashMap5;
                    t1.a0 a0Var2 = (t1.a0) linkedHashMap6.get(Integer.valueOf(iIntValue2));
                    if (a0Var2 != null) {
                        Object obj16 = a0Var2.f32512b.f36422a.get(y1.q.f36443d);
                        if (obj16 == null) {
                            obj16 = null;
                        }
                        str = (String) obj16;
                    } else {
                        str = null;
                    }
                    int i33 = i32;
                    e0Var.J(iIntValue2, i33, str);
                    linkedHashMap5 = linkedHashMap6;
                    i32 = i33;
                }
                LinkedHashMap linkedHashMap7 = linkedHashMap5;
                int i34 = fVar2.f30070c;
                for (int i35 = 0; i35 < i34; i35++) {
                    fVar3.remove(fVar2.f30069b[i35]);
                }
                linkedHashMap7.clear();
                for (Map.Entry entry2 : e0Var.o().entrySet()) {
                    y1.j jVarH3 = ((z1) entry2.getValue()).f32758a.h();
                    y1.t tVar15 = y1.q.f36443d;
                    if (jVarH3.f36422a.containsKey(tVar15) && fVar3.add(entry2.getKey())) {
                        e0Var.J(((Number) entry2.getKey()).intValue(), 16, (String) ((z1) entry2.getValue()).f32758a.f36429d.a(tVar15));
                    }
                    linkedHashMap7.put(entry2.getKey(), new t1.a0(((z1) entry2.getValue()).f32758a, e0Var.o()));
                }
                e0Var.g0 = new t1.a0(sVar3.getSemanticsOwner().a(), e0Var.o());
                e0Var.h0 = false;
                return;
            default:
                te.b bVar = ((te.a) this.f1459b).f32910a;
                bVar.f32913b = false;
                bVar.a();
                return;
        }
    }
}
