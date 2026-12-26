package t1;

import af.x2;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.SpannableString;
import android.util.Log;
import android.view.View;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillId;
import cf.hj;
import cf.l3;
import cf.pj;
import cf.th;
import cf.x5;
import com.fatfrog.mchost.R;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends e3.b implements androidx.lifecycle.e {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final int[] f32552m0 = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
    public final AccessibilityManager C;
    public final t D;
    public final u E;
    public List F;
    public final Handler G;
    public final r8.i H;
    public int I;
    public AccessibilityNodeInfo J;
    public boolean K;
    public final HashMap L;
    public final HashMap M;
    public final q.v N;
    public final q.v O;
    public int P;
    public Integer Q;
    public final q.f R;
    public final wg.h S;
    public boolean T;
    public u0.m U;
    public final q.e V;
    public final q.f W;
    public z X;
    public Object Y;
    public final q.f Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final HashMap f32553a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final HashMap f32554b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final String f32555c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f32556d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final String f32557d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final xc.c f32559e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final LinkedHashMap f32561f0;
    public a0 g0;
    public boolean h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final androidx.lifecycle.h0 f32562i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final ArrayList f32563j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final d0 f32564k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f32565l0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32558e = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d0 f32560f = new d0(this, 0);

    /* JADX WARN: Type inference failed for: r2v3, types: [t1.t] */
    /* JADX WARN: Type inference failed for: r2v4, types: [t1.u] */
    public e0(s sVar) {
        this.f32556d = sVar;
        Object systemService = sVar.getContext().getSystemService("accessibility");
        kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.C = accessibilityManager;
        this.D = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: t1.t
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z2) {
                e0 e0Var = this.f32708a;
                e0Var.F = z2 ? e0Var.C.getEnabledAccessibilityServiceList(-1) : wf.t.f35060a;
            }
        };
        this.E = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: t1.u
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z2) {
                e0 e0Var = this.f32715a;
                e0Var.F = e0Var.C.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.F = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.f32565l0 = 1;
        this.G = new Handler(Looper.getMainLooper());
        this.H = new r8.i(new x(this));
        this.I = Integer.MIN_VALUE;
        this.L = new HashMap();
        this.M = new HashMap();
        this.N = new q.v(0);
        this.O = new q.v(0);
        this.P = -1;
        this.R = new q.f(0);
        this.S = pj.c(1, 6, null);
        this.T = true;
        this.V = new q.e(0);
        this.W = new q.f(0);
        wf.u uVar = wf.u.f35061a;
        this.Y = uVar;
        this.Z = new q.f(0);
        this.f32553a0 = new HashMap();
        this.f32554b0 = new HashMap();
        this.f32555c0 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f32557d0 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.f32559e0 = new xc.c(17);
        this.f32561f0 = new LinkedHashMap();
        this.g0 = new a0(sVar.getSemanticsOwner().a(), uVar);
        sVar.addOnAttachStateChangeListener(new l.e(this, 2));
        this.f32562i0 = new androidx.lifecycle.h0(this, 19);
        this.f32563j0 = new ArrayList();
        this.f32564k0 = new d0(this, 1);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kg.a, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r3v1, types: [kg.a, kotlin.jvm.internal.n] */
    public static final boolean A(y1.h hVar) {
        ?? r7 = hVar.f36395a;
        boolean z2 = hVar.f36397c;
        if (((Number) r7.invoke()).floatValue() >= ((Number) hVar.f36396b.invoke()).floatValue() || z2) {
            return ((Number) r7.invoke()).floatValue() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && z2;
        }
        return true;
    }

    public static /* synthetic */ void H(e0 e0Var, int i4, int i10, Integer num, int i11) {
        if ((i11 & 4) != 0) {
            num = null;
        }
        e0Var.G(i4, i10, num, null);
    }

    public static CharSequence P(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return charSequence;
        }
        int i4 = 100000;
        if (charSequence.length() <= 100000) {
            return charSequence;
        }
        if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
            i4 = 99999;
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(0, i4);
        kotlin.jvm.internal.m.d(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
        return charSequenceSubSequence;
    }

    public static boolean p(y1.n nVar) {
        Object obj = nVar.f36429d.f36422a.get(y1.q.B);
        if (obj == null) {
            obj = null;
        }
        z1.a aVar = (z1.a) obj;
        LinkedHashMap linkedHashMap = nVar.f36429d.f36422a;
        Object obj2 = linkedHashMap.get(y1.q.f36457s);
        if (obj2 == null) {
            obj2 = null;
        }
        y1.g gVar = (y1.g) obj2;
        boolean z2 = aVar != null;
        Object obj3 = linkedHashMap.get(y1.q.A);
        if (((Boolean) (obj3 != null ? obj3 : null)) == null || (gVar != null && gVar.f36394a == 4)) {
            return z2;
        }
        return true;
    }

    public static String s(y1.n nVar) {
        a2.g gVar;
        if (nVar != null) {
            y1.j jVar = nVar.f36429d;
            LinkedHashMap linkedHashMap = jVar.f36422a;
            y1.t tVar = y1.q.f36440a;
            if (linkedHashMap.containsKey(tVar)) {
                return hj.g((List) jVar.a(tVar), ",", null, 62);
            }
            if (linkedHashMap.containsKey(y1.i.f36405h)) {
                Object obj = linkedHashMap.get(y1.q.f36462x);
                if (obj == null) {
                    obj = null;
                }
                a2.g gVar2 = (a2.g) obj;
                if (gVar2 != null) {
                    return gVar2.f79a;
                }
            } else {
                Object obj2 = linkedHashMap.get(y1.q.f36459u);
                if (obj2 == null) {
                    obj2 = null;
                }
                List list = (List) obj2;
                if (list != null && (gVar = (a2.g) wf.m.m0(list)) != null) {
                    return gVar.f79a;
                }
            }
        }
        return null;
    }

    public static a2.y t(y1.j jVar) {
        kg.c cVar;
        ArrayList arrayList = new ArrayList();
        Object obj = jVar.f36422a.get(y1.i.f36398a);
        if (obj == null) {
            obj = null;
        }
        y1.a aVar = (y1.a) obj;
        if (aVar == null || (cVar = (kg.c) aVar.f36388b) == null || !((Boolean) cVar.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (a2.y) arrayList.get(0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kg.a, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r3v2, types: [kg.a, kotlin.jvm.internal.n] */
    public static final boolean y(y1.h hVar, float f10) {
        ?? r7 = hVar.f36395a;
        if (f10 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || ((Number) r7.invoke()).floatValue() <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return f10 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && ((Number) r7.invoke()).floatValue() < ((Number) hVar.f36396b.invoke()).floatValue();
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kg.a, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r4v1, types: [kg.a, kotlin.jvm.internal.n] */
    public static final boolean z(y1.h hVar) {
        ?? r7 = hVar.f36395a;
        boolean z2 = hVar.f36397c;
        if (((Number) r7.invoke()).floatValue() <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || z2) {
            return ((Number) r7.invoke()).floatValue() < ((Number) hVar.f36396b.invoke()).floatValue() && z2;
        }
        return true;
    }

    public final int B(int i4) {
        if (i4 == this.f32556d.getSemanticsOwner().a().f36432g) {
            return -1;
        }
        return i4;
    }

    public final void C(y1.n nVar, a0 a0Var) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List listG = nVar.g(false, true);
        androidx.compose.ui.node.a aVar = nVar.f36428c;
        int size = listG.size();
        for (int i4 = 0; i4 < size; i4++) {
            y1.n nVar2 = (y1.n) listG.get(i4);
            Map mapO = o();
            int i10 = nVar2.f36432g;
            if (mapO.containsKey(Integer.valueOf(i10))) {
                if (!a0Var.f32513c.contains(Integer.valueOf(i10))) {
                    x(aVar);
                    return;
                }
                linkedHashSet.add(Integer.valueOf(i10));
            }
        }
        Iterator it = a0Var.f32513c.iterator();
        while (it.hasNext()) {
            if (!linkedHashSet.contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                x(aVar);
                return;
            }
        }
        List listG2 = nVar.g(false, true);
        int size2 = listG2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            y1.n nVar3 = (y1.n) listG2.get(i11);
            if (o().containsKey(Integer.valueOf(nVar3.f36432g))) {
                Object obj = this.f32561f0.get(Integer.valueOf(nVar3.f36432g));
                kotlin.jvm.internal.m.c(obj);
                C(nVar3, (a0) obj);
            }
        }
    }

    public final void D(y1.n nVar, a0 a0Var) {
        List listG = nVar.g(false, true);
        int size = listG.size();
        for (int i4 = 0; i4 < size; i4++) {
            y1.n nVar2 = (y1.n) listG.get(i4);
            if (o().containsKey(Integer.valueOf(nVar2.f36432g)) && !a0Var.f32513c.contains(Integer.valueOf(nVar2.f36432g))) {
                R(nVar2);
            }
        }
        LinkedHashMap linkedHashMap = this.f32561f0;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!o().containsKey(entry.getKey())) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                Integer numValueOf = Integer.valueOf(iIntValue);
                q.e eVar = this.V;
                if (eVar.containsKey(numValueOf)) {
                    eVar.remove(Integer.valueOf(iIntValue));
                } else {
                    this.W.add(Integer.valueOf(iIntValue));
                }
            }
        }
        List listG2 = nVar.g(false, true);
        int size2 = listG2.size();
        for (int i10 = 0; i10 < size2; i10++) {
            y1.n nVar3 = (y1.n) listG2.get(i10);
            Map mapO = o();
            int i11 = nVar3.f36432g;
            if (mapO.containsKey(Integer.valueOf(i11)) && linkedHashMap.containsKey(Integer.valueOf(i11))) {
                Object obj = linkedHashMap.get(Integer.valueOf(i11));
                kotlin.jvm.internal.m.c(obj);
                D(nVar3, (a0) obj);
            }
        }
    }

    public final void E(int i4, String str) {
        u0.m mVar = this.U;
        if (mVar == null) {
            return;
        }
        Object obj = mVar.f33225a;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29) {
            return;
        }
        AutofillId autofillIdA = i10 >= 29 ? w1.b.a(s1.g(obj), w1.d.a((View) mVar.f33226b), i4) : null;
        if (autofillIdA == null) {
            throw new IllegalStateException("Invalid content capture ID");
        }
        if (i10 >= 29) {
            w1.b.e(s1.g(obj), autofillIdA, str);
        }
    }

    public final boolean F(AccessibilityEvent accessibilityEvent) {
        if (!u()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.K = true;
        }
        try {
            return ((Boolean) this.f32560f.invoke(accessibilityEvent)).booleanValue();
        } finally {
            this.K = false;
        }
    }

    public final boolean G(int i4, int i10, Integer num, List list) {
        if (i4 == Integer.MIN_VALUE) {
            return false;
        }
        if (!u() && this.U == null) {
            return false;
        }
        AccessibilityEvent accessibilityEventI = i(i4, i10);
        if (num != null) {
            accessibilityEventI.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventI.setContentDescription(hj.g(list, ",", null, 62));
        }
        return F(accessibilityEventI);
    }

    @Override // androidx.lifecycle.e
    public final void I(androidx.lifecycle.v vVar) {
        S(this.f32556d.getSemanticsOwner().a());
        w();
    }

    public final void J(int i4, int i10, String str) {
        AccessibilityEvent accessibilityEventI = i(B(i4), 32);
        accessibilityEventI.setContentChangeTypes(i10);
        if (str != null) {
            accessibilityEventI.getText().add(str);
        }
        F(accessibilityEventI);
    }

    public final void K(int i4) {
        z zVar = this.X;
        if (zVar != null) {
            y1.n nVar = zVar.f32748a;
            if (i4 != nVar.f36432g) {
                return;
            }
            if (SystemClock.uptimeMillis() - zVar.f32753f <= 1000) {
                AccessibilityEvent accessibilityEventI = i(B(nVar.f36432g), 131072);
                accessibilityEventI.setFromIndex(zVar.f32751d);
                accessibilityEventI.setToIndex(zVar.f32752e);
                accessibilityEventI.setAction(zVar.f32749b);
                accessibilityEventI.setMovementGranularity(zVar.f32750c);
                accessibilityEventI.getText().add(s(nVar));
                F(accessibilityEventI);
            }
        }
        this.X = null;
    }

    public final void L(androidx.compose.ui.node.a aVar, q.f fVar) {
        y1.j jVarN;
        if (aVar.C() && !this.f32556d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(aVar)) {
            q.f fVar2 = this.R;
            int i4 = fVar2.f30070c;
            for (int i10 = 0; i10 < i4; i10++) {
                if (f0.t((androidx.compose.ui.node.a) fVar2.f30069b[i10], aVar)) {
                    return;
                }
            }
            androidx.compose.ui.node.a aVar2 = null;
            if (!aVar.S.e(8)) {
                aVar = aVar.r();
                while (true) {
                    if (aVar == null) {
                        aVar = null;
                        break;
                    } else if (aVar.S.e(8)) {
                        break;
                    } else {
                        aVar = aVar.r();
                    }
                }
            }
            if (aVar == null || (jVarN = aVar.n()) == null) {
                return;
            }
            if (!jVarN.f36423b) {
                for (androidx.compose.ui.node.a aVarR = aVar.r(); aVarR != null; aVarR = aVarR.r()) {
                    y1.j jVarN2 = aVarR.n();
                    if (jVarN2 != null && jVarN2.f36423b) {
                        aVar2 = aVarR;
                        break;
                    }
                }
                if (aVar2 != null) {
                    aVar = aVar2;
                }
            }
            int i11 = aVar.f1212b;
            if (fVar.add(Integer.valueOf(i11))) {
                H(this, B(i11), 2048, 1, 8);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [kg.a, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r0v18, types: [kg.a, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r0v8, types: [kg.a, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r2v2, types: [kg.a, kotlin.jvm.internal.n] */
    public final void M(androidx.compose.ui.node.a aVar) {
        if (aVar.C() && !this.f32556d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(aVar)) {
            int i4 = aVar.f1212b;
            y1.h hVar = (y1.h) this.L.get(Integer.valueOf(i4));
            y1.h hVar2 = (y1.h) this.M.get(Integer.valueOf(i4));
            if (hVar == null && hVar2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventI = i(i4, CodedOutputStream.DEFAULT_BUFFER_SIZE);
            if (hVar != null) {
                accessibilityEventI.setScrollX((int) ((Number) hVar.f36395a.invoke()).floatValue());
                accessibilityEventI.setMaxScrollX((int) ((Number) hVar.f36396b.invoke()).floatValue());
            }
            if (hVar2 != null) {
                accessibilityEventI.setScrollY((int) ((Number) hVar2.f36395a.invoke()).floatValue());
                accessibilityEventI.setMaxScrollY((int) ((Number) hVar2.f36396b.invoke()).floatValue());
            }
            F(accessibilityEventI);
        }
    }

    public final boolean N(y1.n nVar, int i4, int i10, boolean z2) {
        String strS;
        y1.j jVar = nVar.f36429d;
        int i11 = nVar.f36432g;
        y1.t tVar = y1.i.f36404g;
        if (jVar.f36422a.containsKey(tVar) && f0.f(nVar)) {
            kg.f fVar = (kg.f) ((y1.a) nVar.f36429d.a(tVar)).f36388b;
            if (fVar != null) {
                return ((Boolean) fVar.invoke(Integer.valueOf(i4), Integer.valueOf(i10), Boolean.valueOf(z2))).booleanValue();
            }
        } else if ((i4 != i10 || i10 != this.P) && (strS = s(nVar)) != null) {
            if (i4 < 0 || i4 != i10 || i10 > strS.length()) {
                i4 = -1;
            }
            this.P = i4;
            boolean z8 = strS.length() > 0;
            F(j(B(i11), z8 ? Integer.valueOf(this.P) : null, z8 ? Integer.valueOf(this.P) : null, z8 ? Integer.valueOf(strS.length()) : null, strS));
            K(i11);
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b8 A[EDGE_INSN: B:28:0x00b8->B:29:0x00cc BREAK  A[LOOP:2: B:17:0x0050->B:27:0x00b5]] */
    public final ArrayList O(ArrayList arrayList, boolean z2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            l((y1.n) arrayList.get(i4), arrayList2, linkedHashMap);
        }
        ArrayList arrayList3 = new ArrayList();
        int iB = th.B(arrayList2);
        if (iB >= 0) {
            int i10 = 0;
            while (true) {
                y1.n nVar = (y1.n) arrayList2.get(i10);
                if (i10 == 0) {
                    arrayList3.add(new vf.g(nVar.f(), th.G(nVar)));
                    break;
                }
                float f10 = nVar.f().f2943b;
                float f11 = nVar.f().f2945d;
                boolean z8 = f10 >= f11;
                int iB2 = th.B(arrayList3);
                if (iB2 < 0) {
                    arrayList3.add(new vf.g(nVar.f(), th.G(nVar)));
                    break;
                }
                int i11 = 0;
                while (true) {
                    c1.d dVar = (c1.d) ((vf.g) arrayList3.get(i11)).f34445a;
                    float f12 = dVar.f2943b;
                    float f13 = dVar.f2945d;
                    boolean z10 = f12 >= f13;
                    if (!z8 && !z10 && Math.max(f10, f12) < Math.min(f11, f13)) {
                        arrayList3.set(i11, new vf.g(new c1.d(Math.max(dVar.f2942a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), Math.max(dVar.f2943b, f10), Math.min(dVar.f2944c, Float.POSITIVE_INFINITY), Math.min(f13, f11)), ((vf.g) arrayList3.get(i11)).f34446b));
                        ((List) ((vf.g) arrayList3.get(i11)).f34446b).add(nVar);
                        break;
                    }
                    if (i11 == iB2) {
                        arrayList3.add(new vf.g(nVar.f(), th.G(nVar)));
                        break;
                    }
                    i11++;
                }
                if (i10 == iB) {
                    break;
                }
                i10++;
            }
        }
        wf.q.X(arrayList3, y.f32740d);
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        for (int i12 = 0; i12 < size2; i12++) {
            vf.g gVar = (vf.g) arrayList3.get(i12);
            wf.q.X((List) gVar.f34446b, new f0.u0(new f0.u0(z2 ? y.f32739c : y.f32738b), 2));
            arrayList4.addAll((Collection) gVar.f34446b);
        }
        wf.q.X(arrayList4, new b2.j(8));
        int size3 = 0;
        while (size3 <= th.B(arrayList4)) {
            List list = (List) linkedHashMap.get(Integer.valueOf(((y1.n) arrayList4.get(size3)).f36432g));
            if (list != null) {
                if (v((y1.n) arrayList4.get(size3))) {
                    size3++;
                } else {
                    arrayList4.remove(size3);
                }
                arrayList4.addAll(size3, list);
                size3 += list.size();
            } else {
                size3++;
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a1 A[PHI: r8
      0x00a1: PHI (r8v2 android.view.autofill.AutofillId) = (r8v1 android.view.autofill.AutofillId), (r8v17 android.view.autofill.AutofillId) binds: [B:39:0x0083, B:44:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00da  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:69:0x0103  */
    /* JADX WARN: Code duplicated, block: B:72:0x0108  */
    /* JADX WARN: Code duplicated, block: B:75:0x0117  */
    /* JADX WARN: Code duplicated, block: B:83:0x012d  */
    /* JADX WARN: Code duplicated, block: B:91:0x015f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0162  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void R(y1.n nVar) {
        kg.c cVar;
        long j;
        w1.h hVar;
        ViewStructure viewStructure;
        ViewStructure viewStructure2;
        y1.j jVar;
        LinkedHashMap linkedHashMap;
        Object obj;
        List list;
        Object obj2;
        a2.g gVar;
        Object obj3;
        List list2;
        Object obj4;
        y1.g gVar2;
        a2.y yVarT;
        y1.n nVarI;
        c1.d dVarY;
        s1.w0 w0VarC;
        s1.w0 w0Var;
        String strM;
        kg.c cVar2;
        if (this.U == null) {
            return;
        }
        LinkedHashMap linkedHashMap2 = nVar.f36429d.f36422a;
        int i4 = nVar.f36432g;
        Object obj5 = linkedHashMap2.get(y1.q.f36461w);
        Object obj6 = null;
        obj6 = null;
        obj6 = null;
        obj6 = null;
        obj6 = null;
        if (obj5 == null) {
            obj5 = null;
        }
        Boolean bool = (Boolean) obj5;
        if (this.f32565l0 == 1 && kotlin.jvm.internal.m.a(bool, Boolean.TRUE)) {
            Object obj7 = linkedHashMap2.get(y1.i.j);
            if (obj7 == null) {
                obj7 = null;
            }
            y1.a aVar = (y1.a) obj7;
            if (aVar != null && (cVar2 = (kg.c) aVar.f36388b) != null) {
            }
        } else if (this.f32565l0 == 2 && kotlin.jvm.internal.m.a(bool, Boolean.FALSE)) {
            Object obj8 = linkedHashMap2.get(y1.i.j);
            if (obj8 == null) {
                obj8 = null;
            }
            y1.a aVar2 = (y1.a) obj8;
            if (aVar2 != null && (cVar = (kg.c) aVar2.f36388b) != null) {
            }
        }
        u0.m mVar = this.U;
        if (mVar != null) {
            Object obj9 = mVar.f33225a;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 29) {
                AutofillId autofillIdA = w1.d.a(this.f32556d);
                y1.n nVarI2 = nVar.i();
                if (nVarI2 != null) {
                    autofillIdA = i10 >= 29 ? w1.b.a(s1.g(obj9), w1.d.a((View) mVar.f33226b), nVarI2.f36432g) : null;
                    if (autofillIdA != null) {
                        j = i4;
                        if (i10 >= 29) {
                            hVar = new w1.h(w1.b.c(s1.g(obj9), autofillIdA, j));
                        } else {
                            hVar = null;
                        }
                        if (hVar != null) {
                            viewStructure = hVar.f34488a;
                            viewStructure2 = hVar.f34488a;
                            jVar = nVar.f36429d;
                            linkedHashMap = jVar.f36422a;
                            if (!linkedHashMap.containsKey(y1.q.C)) {
                                obj = linkedHashMap.get(y1.q.f36459u);
                                if (obj == null) {
                                    obj = null;
                                }
                                list = (List) obj;
                                if (list != null) {
                                    w1.g.a(viewStructure, "android.widget.TextView");
                                    w1.g.d(viewStructure, hj.g(list, "\n", null, 62));
                                }
                                obj2 = linkedHashMap.get(y1.q.f36462x);
                                if (obj2 == null) {
                                    obj2 = null;
                                }
                                gVar = (a2.g) obj2;
                                if (gVar != null) {
                                    w1.g.a(viewStructure, "android.widget.EditText");
                                    w1.g.d(viewStructure, gVar);
                                }
                                obj3 = linkedHashMap.get(y1.q.f36440a);
                                if (obj3 == null) {
                                    obj3 = null;
                                }
                                list2 = (List) obj3;
                                if (list2 != null) {
                                    w1.g.b(viewStructure2, hj.g(list2, "\n", null, 62));
                                }
                                obj4 = linkedHashMap.get(y1.q.f36457s);
                                if (obj4 == null) {
                                    obj4 = null;
                                }
                                gVar2 = (y1.g) obj4;
                                if (gVar2 != null && (strM = f0.m(gVar2.f36394a)) != null) {
                                    w1.g.a(viewStructure, strM);
                                }
                                yVarT = t(jVar);
                                if (yVarT != null) {
                                    a2.x xVar = yVarT.f155a;
                                    a2.b0 b0Var = xVar.f147b;
                                    m2.b bVar = xVar.f152g;
                                    w1.g.e(viewStructure2, bVar.getFontScale() * bVar.b() * m2.n.c(b0Var.f61a.f127b), 0, 0, 0);
                                }
                                nVarI = nVar.i();
                                dVarY = c1.d.f2941e;
                                if (nVarI != null && (w0VarC = nVar.c()) != null) {
                                    w0Var = w0VarC.E0().I ? w0VarC : null;
                                    if (w0Var != null) {
                                        dVarY = s1.f.z(nVarI.f36426a, 8).y(w0Var, true);
                                    }
                                }
                                w1.g.c(viewStructure2, (int) dVarY.f2942a, (int) dVarY.f2943b, 0, 0, (int) dVarY.d(), (int) dVarY.c());
                                obj6 = hVar;
                            }
                        }
                    }
                } else {
                    j = i4;
                    if (i10 >= 29) {
                        hVar = new w1.h(w1.b.c(s1.g(obj9), autofillIdA, j));
                    } else {
                        hVar = null;
                    }
                    if (hVar != null) {
                        viewStructure = hVar.f34488a;
                        viewStructure2 = hVar.f34488a;
                        jVar = nVar.f36429d;
                        linkedHashMap = jVar.f36422a;
                        if (!linkedHashMap.containsKey(y1.q.C)) {
                            obj = linkedHashMap.get(y1.q.f36459u);
                            if (obj == null) {
                                obj = null;
                            }
                            list = (List) obj;
                            if (list != null) {
                                w1.g.a(viewStructure, "android.widget.TextView");
                                w1.g.d(viewStructure, hj.g(list, "\n", null, 62));
                            }
                            obj2 = linkedHashMap.get(y1.q.f36462x);
                            if (obj2 == null) {
                                obj2 = null;
                            }
                            gVar = (a2.g) obj2;
                            if (gVar != null) {
                                w1.g.a(viewStructure, "android.widget.EditText");
                                w1.g.d(viewStructure, gVar);
                            }
                            obj3 = linkedHashMap.get(y1.q.f36440a);
                            if (obj3 == null) {
                                obj3 = null;
                            }
                            list2 = (List) obj3;
                            if (list2 != null) {
                                w1.g.b(viewStructure2, hj.g(list2, "\n", null, 62));
                            }
                            obj4 = linkedHashMap.get(y1.q.f36457s);
                            if (obj4 == null) {
                                obj4 = null;
                            }
                            gVar2 = (y1.g) obj4;
                            if (gVar2 != null) {
                                w1.g.a(viewStructure, strM);
                            }
                            yVarT = t(jVar);
                            if (yVarT != null) {
                                a2.x xVar2 = yVarT.f155a;
                                a2.b0 b0Var2 = xVar2.f147b;
                                m2.b bVar2 = xVar2.f152g;
                                w1.g.e(viewStructure2, bVar2.getFontScale() * bVar2.b() * m2.n.c(b0Var2.f61a.f127b), 0, 0, 0);
                            }
                            nVarI = nVar.i();
                            dVarY = c1.d.f2941e;
                            if (nVarI != null) {
                                if (w0VarC.E0().I) {
                                }
                                if (w0Var != null) {
                                    dVarY = s1.f.z(nVarI.f36426a, 8).y(w0Var, true);
                                }
                            }
                            w1.g.c(viewStructure2, (int) dVarY.f2942a, (int) dVarY.f2943b, 0, 0, (int) dVarY.d(), (int) dVarY.c());
                            obj6 = hVar;
                        }
                    }
                }
            }
        }
        if (obj6 != null) {
            Integer numValueOf = Integer.valueOf(i4);
            q.f fVar = this.W;
            if (fVar.contains(numValueOf)) {
                fVar.remove(Integer.valueOf(i4));
            } else {
                this.V.put(Integer.valueOf(i4), obj6);
            }
        }
        List listG = nVar.g(false, true);
        int size = listG.size();
        for (int i11 = 0; i11 < size; i11++) {
            R((y1.n) listG.get(i11));
        }
    }

    public final void S(y1.n nVar) {
        if (this.U == null) {
            return;
        }
        int i4 = nVar.f36432g;
        Integer numValueOf = Integer.valueOf(i4);
        q.e eVar = this.V;
        if (eVar.containsKey(numValueOf)) {
            eVar.remove(Integer.valueOf(i4));
        } else {
            this.W.add(Integer.valueOf(i4));
        }
        List listG = nVar.g(false, true);
        int size = listG.size();
        for (int i10 = 0; i10 < size; i10++) {
            S((y1.n) listG.get(i10));
        }
    }

    @Override // androidx.lifecycle.e
    public final void X(androidx.lifecycle.v vVar) {
        R(this.f32556d.getSemanticsOwner().a());
        w();
    }

    @Override // e3.b
    public final r8.i a(View view) {
        return this.H;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00d9  */
    public final void e(int i4, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        y1.n nVar;
        long j;
        RectF rectF;
        z1 z1Var = (z1) o().get(Integer.valueOf(i4));
        if (z1Var == null || (nVar = z1Var.f32758a) == null) {
            return;
        }
        y1.j jVar = nVar.f36429d;
        LinkedHashMap linkedHashMap = jVar.f36422a;
        String strS = s(nVar);
        if (kotlin.jvm.internal.m.a(str, this.f32555c0)) {
            Integer num = (Integer) this.f32553a0.get(Integer.valueOf(i4));
            if (num != null) {
                accessibilityNodeInfo.getExtras().putInt(str, num.intValue());
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.m.a(str, this.f32557d0)) {
            Integer num2 = (Integer) this.f32554b0.get(Integer.valueOf(i4));
            if (num2 != null) {
                accessibilityNodeInfo.getExtras().putInt(str, num2.intValue());
                return;
            }
            return;
        }
        if (!linkedHashMap.containsKey(y1.i.f36398a) || bundle == null || !kotlin.jvm.internal.m.a(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            y1.t tVar = y1.q.f36458t;
            if (!linkedHashMap.containsKey(tVar) || bundle == null || !kotlin.jvm.internal.m.a(str, "androidx.compose.ui.semantics.testTag")) {
                if (kotlin.jvm.internal.m.a(str, "androidx.compose.ui.semantics.id")) {
                    accessibilityNodeInfo.getExtras().putInt(str, nVar.f36432g);
                    return;
                }
                return;
            } else {
                Object obj = linkedHashMap.get(tVar);
                String str2 = (String) (obj != null ? obj : null);
                if (str2 != null) {
                    accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                    return;
                }
                return;
            }
        }
        int i10 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i11 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i11 > 0 && i10 >= 0) {
            if (i10 < (strS != null ? strS.length() : Integer.MAX_VALUE)) {
                a2.y yVarT = t(jVar);
                if (yVarT == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (int i12 = 0; i12 < i11; i12++) {
                    int i13 = i10 + i12;
                    if (i13 >= yVarT.f155a.f146a.f79a.length()) {
                        arrayList.add(null);
                    } else {
                        c1.d dVarB = yVarT.b(i13);
                        s1.w0 w0VarC = nVar.c();
                        if (w0VarC == null) {
                            j = c1.c.f2936b;
                        } else {
                            if (!w0VarC.E0().I) {
                                w0VarC = null;
                            }
                            if (w0VarC != null) {
                                j = q1.v0.j(w0VarC);
                            } else {
                                j = c1.c.f2936b;
                            }
                        }
                        c1.d dVarG = dVarB.g(j);
                        c1.d dVarE = nVar.e();
                        c1.d dVarE2 = (dVarG.f2944c <= dVarE.f2942a || dVarE.f2944c <= dVarG.f2942a || dVarG.f2945d <= dVarE.f2943b || dVarE.f2945d <= dVarG.f2943b) ? null : dVarG.e(dVarE);
                        if (dVarE2 != null) {
                            long jA = d9.a.a(dVarE2.f2942a, dVarE2.f2943b);
                            s sVar = this.f32556d;
                            long jN = sVar.n(jA);
                            long jN2 = sVar.n(d9.a.a(dVarE2.f2944c, dVarE2.f2945d));
                            rectF = new RectF(c1.c.d(jN), c1.c.e(jN), c1.c.d(jN2), c1.c.e(jN2));
                        } else {
                            rectF = null;
                        }
                        arrayList.add(rectF);
                    }
                }
                accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
        }
        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
    }

    public final Rect f(z1 z1Var) {
        Rect rect = z1Var.f32759b;
        long jA = d9.a.a(rect.left, rect.top);
        s sVar = this.f32556d;
        long jN = sVar.n(jA);
        long jN2 = sVar.n(d9.a.a(rect.right, rect.bottom));
        return new Rect((int) Math.floor(c1.c.d(jN)), (int) Math.floor(c1.c.e(jN)), (int) Math.ceil(c1.c.d(jN2)), (int) Math.ceil(c1.c.e(jN2)));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0077 A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002d, B:25:0x005b, B:29:0x006f, B:31:0x0077, B:37:0x0085, B:38:0x0088, B:40:0x008e, B:42:0x0093, B:43:0x00a2, B:45:0x00a9, B:46:0x00b2, B:20:0x0044), top: B:56:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x007e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0080  */
    /* JADX WARN: Code duplicated, block: B:37:0x0085 A[Catch: all -> 0x0033, TRY_ENTER, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002d, B:25:0x005b, B:29:0x006f, B:31:0x0077, B:37:0x0085, B:38:0x0088, B:40:0x008e, B:42:0x0093, B:43:0x00a2, B:45:0x00a9, B:46:0x00b2, B:20:0x0044), top: B:56:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x008e A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002d, B:25:0x005b, B:29:0x006f, B:31:0x0077, B:37:0x0085, B:38:0x0088, B:40:0x008e, B:42:0x0093, B:43:0x00a2, B:45:0x00a9, B:46:0x00b2, B:20:0x0044), top: B:56:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0093 A[Catch: all -> 0x0033, LOOP:0: B:41:0x0091->B:42:0x0093, LOOP_END, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002d, B:25:0x005b, B:29:0x006f, B:31:0x0077, B:37:0x0085, B:38:0x0088, B:40:0x008e, B:42:0x0093, B:43:0x00a2, B:45:0x00a9, B:46:0x00b2, B:20:0x0044), top: B:56:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a9 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002d, B:25:0x005b, B:29:0x006f, B:31:0x0077, B:37:0x0085, B:38:0x0088, B:40:0x008e, B:42:0x0093, B:43:0x00a2, B:45:0x00a9, B:46:0x00b2, B:20:0x0044), top: B:56:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cd, code lost:
    
        if (ug.e0.n(100, r0) == r1) goto L48;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00cd -> B:14:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(cg.c r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t1.e0.g(cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a5  */
    /* JADX WARN: Type inference failed for: r3v12, types: [kg.a, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r4v4, types: [kg.a, kotlin.jvm.internal.n] */
    public final boolean h(int i4, long j, boolean z2) {
        y1.t tVar;
        boolean z8;
        if (kotlin.jvm.internal.m.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            Collection collectionValues = o().values();
            if (!c1.c.b(j, c1.c.f2938d)) {
                if (Float.isNaN(c1.c.d(j)) || Float.isNaN(c1.c.e(j))) {
                    throw new IllegalStateException("Offset argument contained a NaN value.");
                }
                if (z2) {
                    tVar = y1.q.f36454p;
                } else {
                    if (z2) {
                        throw new bb.m(false);
                    }
                    tVar = y1.q.f36453o;
                }
                Collection<z1> collection = collectionValues;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    for (z1 z1Var : collection) {
                        Rect rect = z1Var.f32759b;
                        float f10 = rect.left;
                        float f11 = rect.top;
                        float f12 = rect.right;
                        float f13 = rect.bottom;
                        if (c1.c.d(j) < f10 || c1.c.d(j) >= f12 || c1.c.e(j) < f11 || c1.c.e(j) >= f13) {
                            z8 = false;
                        } else {
                            Object obj = z1Var.f32758a.h().f36422a.get(tVar);
                            if (obj == null) {
                                obj = null;
                            }
                            y1.h hVar = (y1.h) obj;
                            if (hVar == null) {
                                z8 = false;
                            } else {
                                ?? r7 = hVar.f36395a;
                                boolean z10 = hVar.f36397c;
                                int i10 = z10 ? -i4 : i4;
                                if (i4 == 0 && z10) {
                                    i10 = -1;
                                }
                                if (i10 >= 0 ? ((Number) r7.invoke()).floatValue() >= ((Number) hVar.f36396b.invoke()).floatValue() : ((Number) r7.invoke()).floatValue() <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                    z8 = false;
                                } else {
                                    z8 = true;
                                }
                            }
                        }
                        if (z8) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final AccessibilityEvent i(int i4, int i10) {
        z1 z1Var;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i10);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        s sVar = this.f32556d;
        accessibilityEventObtain.setPackageName(sVar.getContext().getPackageName());
        accessibilityEventObtain.setSource(sVar, i4);
        if (u() && (z1Var = (z1) o().get(Integer.valueOf(i4))) != null) {
            accessibilityEventObtain.setPassword(z1Var.f32758a.h().f36422a.containsKey(y1.q.C));
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent j(int i4, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventI = i(i4, 8192);
        if (num != null) {
            accessibilityEventI.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventI.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventI.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventI.getText().add(charSequence);
        }
        return accessibilityEventI;
    }

    public final void l(y1.n nVar, ArrayList arrayList, LinkedHashMap linkedHashMap) {
        androidx.compose.ui.node.a aVar = nVar.f36428c;
        boolean z2 = nVar.f36427b;
        int i4 = nVar.f36432g;
        boolean z8 = aVar.O == m2.l.f28119b;
        Object obj = nVar.h().f36422a.get(y1.q.f36450l);
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if ((zBooleanValue || v(nVar)) && o().keySet().contains(Integer.valueOf(i4))) {
            arrayList.add(nVar);
        }
        if (zBooleanValue) {
            linkedHashMap.put(Integer.valueOf(i4), O(wf.m.P0(nVar.g(!z2, false)), z8));
            return;
        }
        List listG = nVar.g(!z2, false);
        int size = listG.size();
        for (int i10 = 0; i10 < size; i10++) {
            l((y1.n) listG.get(i10), arrayList, linkedHashMap);
        }
    }

    public final int m(y1.n nVar) {
        y1.j jVar = nVar.f36429d;
        if (!jVar.f36422a.containsKey(y1.q.f36440a)) {
            y1.t tVar = y1.q.f36463y;
            if (jVar.f36422a.containsKey(tVar)) {
                return (int) (((a2.a0) jVar.a(tVar)).f52a & 4294967295L);
            }
        }
        return this.P;
    }

    public final int n(y1.n nVar) {
        y1.j jVar = nVar.f36429d;
        if (!jVar.f36422a.containsKey(y1.q.f36440a)) {
            y1.t tVar = y1.q.f36463y;
            if (jVar.f36422a.containsKey(tVar)) {
                return (int) (((a2.a0) jVar.a(tVar)).f52a >> 32);
            }
        }
        return this.P;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    public final Map o() {
        if (this.T) {
            this.T = false;
            y1.n nVarA = this.f32556d.getSemanticsOwner().a();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            androidx.compose.ui.node.a aVar = nVarA.f36428c;
            if (aVar.D() && aVar.C()) {
                c1.d dVarE = nVarA.e();
                f0.q(new Region(x2.q(dVarE.f2942a), x2.q(dVarE.f2943b), x2.q(dVarE.f2944c), x2.q(dVarE.f2945d)), nVarA, linkedHashMap, nVarA, new Region());
            }
            this.Y = linkedHashMap;
            if (u()) {
                HashMap map = this.f32553a0;
                map.clear();
                HashMap map2 = this.f32554b0;
                map2.clear();
                z1 z1Var = (z1) o().get(-1);
                y1.n nVar = z1Var != null ? z1Var.f32758a : null;
                kotlin.jvm.internal.m.c(nVar);
                int i4 = 1;
                ArrayList arrayListO = O(th.G(nVar), nVar.f36428c.O == m2.l.f28119b);
                int iB = th.B(arrayListO);
                if (1 <= iB) {
                    while (true) {
                        int i10 = ((y1.n) arrayListO.get(i4 - 1)).f36432g;
                        int i11 = ((y1.n) arrayListO.get(i4)).f36432g;
                        map.put(Integer.valueOf(i10), Integer.valueOf(i11));
                        map2.put(Integer.valueOf(i11), Integer.valueOf(i10));
                        if (i4 == iB) {
                            break;
                        }
                        i4++;
                    }
                }
            }
        }
        return this.Y;
    }

    public final String q(y1.n nVar) {
        int iN;
        Object string = nVar.f36429d.f36422a.get(y1.q.f36441b);
        if (string == null) {
            string = null;
        }
        LinkedHashMap linkedHashMap = nVar.f36429d.f36422a;
        Object obj = linkedHashMap.get(y1.q.B);
        if (obj == null) {
            obj = null;
        }
        z1.a aVar = (z1.a) obj;
        Object obj2 = linkedHashMap.get(y1.q.f36457s);
        if (obj2 == null) {
            obj2 = null;
        }
        y1.g gVar = (y1.g) obj2;
        s sVar = this.f32556d;
        if (aVar != null) {
            int iOrdinal = aVar.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2 && string == null) {
                        string = sVar.getContext().getResources().getString(R.string.indeterminate);
                    }
                } else if (gVar != null && gVar.f36394a == 2 && string == null) {
                    string = sVar.getContext().getResources().getString(R.string.off);
                }
            } else if (gVar != null && gVar.f36394a == 2 && string == null) {
                string = sVar.getContext().getResources().getString(R.string.on);
            }
        }
        Object obj3 = linkedHashMap.get(y1.q.A);
        if (obj3 == null) {
            obj3 = null;
        }
        Boolean bool = (Boolean) obj3;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if ((gVar == null || gVar.f36394a != 4) && string == null) {
                string = zBooleanValue ? sVar.getContext().getResources().getString(R.string.selected) : sVar.getContext().getResources().getString(R.string.not_selected);
            }
        }
        Object obj4 = linkedHashMap.get(y1.q.f36442c);
        y1.f fVar = (y1.f) (obj4 != null ? obj4 : null);
        if (fVar != null) {
            if (fVar != y1.f.f36391c) {
                if (string == null) {
                    pg.d dVar = fVar.f36393b;
                    float f10 = dVar.f29946b;
                    float f11 = dVar.f29945a;
                    float fM = l3.m(f10 - f11 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0.0f : (fVar.f36392a - f11) / (f10 - f11), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                    if (fM == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        iN = 0;
                    } else {
                        iN = fM == 1.0f ? 100 : l3.n(x2.q(fM * 100), 1, 99);
                    }
                    string = sVar.getContext().getResources().getString(R.string.template_percent, Integer.valueOf(iN));
                }
            } else if (string == null) {
                string = sVar.getContext().getResources().getString(R.string.in_progress);
            }
        }
        return (String) string;
    }

    public final SpannableString r(y1.n nVar) {
        a2.g gVar;
        s sVar = this.f32556d;
        sVar.getFontFamilyResolver();
        Object obj = nVar.f36429d.f36422a.get(y1.q.f36462x);
        SpannableString spannableStringB = null;
        if (obj == null) {
            obj = null;
        }
        a2.g gVar2 = (a2.g) obj;
        xc.c cVar = this.f32559e0;
        SpannableString spannableString = (SpannableString) P(gVar2 != null ? i2.g.b(gVar2, sVar.getDensity(), cVar) : null);
        Object obj2 = nVar.f36429d.f36422a.get(y1.q.f36459u);
        if (obj2 == null) {
            obj2 = null;
        }
        List list = (List) obj2;
        if (list != null && (gVar = (a2.g) wf.m.m0(list)) != null) {
            spannableStringB = i2.g.b(gVar, sVar.getDensity(), cVar);
        }
        return spannableString == null ? (SpannableString) P(spannableStringB) : spannableString;
    }

    public final boolean u() {
        return this.C.isEnabled() && !this.F.isEmpty();
    }

    public final boolean v(y1.n nVar) {
        List list = (List) x5.i(nVar.f36429d, y1.q.f36440a);
        return nVar.f36429d.f36423b || (nVar.k() && ((list != null ? (String) wf.m.m0(list) : null) != null || r(nVar) != null || q(nVar) != null || p(nVar)));
    }

    public final void w() {
        u0.m mVar = this.U;
        if (mVar == null) {
            return;
        }
        Object obj = mVar.f33225a;
        View view = (View) mVar.f33226b;
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        q.e eVar = this.V;
        if (!eVar.isEmpty()) {
            List listN0 = wf.m.N0(eVar.values());
            ArrayList arrayList = new ArrayList(listN0.size());
            int size = listN0.size();
            for (int i4 = 0; i4 < size; i4++) {
                arrayList.add(((w1.h) listN0.get(i4)).f34488a);
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                w1.c.a(s1.g(obj), arrayList);
            } else if (i10 >= 29) {
                ViewStructure viewStructureB = w1.b.b(s1.g(obj), view);
                w1.a.a(viewStructureB).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                w1.b.d(s1.g(obj), viewStructureB);
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    w1.b.d(s1.g(obj), (ViewStructure) arrayList.get(i11));
                }
                ViewStructure viewStructureB2 = w1.b.b(s1.g(obj), view);
                w1.a.a(viewStructureB2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
                w1.b.d(s1.g(obj), viewStructureB2);
            }
            eVar.clear();
        }
        q.f fVar = this.W;
        if (fVar.isEmpty()) {
            return;
        }
        List listN1 = wf.m.N0(fVar);
        ArrayList arrayList2 = new ArrayList(listN1.size());
        int size2 = listN1.size();
        for (int i12 = 0; i12 < size2; i12++) {
            arrayList2.add(Long.valueOf(((Number) listN1.get(i12)).intValue()));
        }
        long[] jArrO0 = wf.m.O0(arrayList2);
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 34) {
            w1.b.f(s1.g(obj), w1.d.a(view), jArrO0);
        } else if (i13 >= 29) {
            ViewStructure viewStructureB3 = w1.b.b(s1.g(obj), view);
            w1.a.a(viewStructureB3).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            w1.b.d(s1.g(obj), viewStructureB3);
            w1.b.f(s1.g(obj), w1.d.a(view), jArrO0);
            ViewStructure viewStructureB4 = w1.b.b(s1.g(obj), view);
            w1.a.a(viewStructureB4).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            w1.b.d(s1.g(obj), viewStructureB4);
        }
        fVar.clear();
    }

    public final void x(androidx.compose.ui.node.a aVar) {
        if (this.R.add(aVar)) {
            this.S.f(vf.r.f34459a);
        }
    }
}
