package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ap0 implements lp0, ja1, tv0, Continuation, j51, i51, mb1, bg1, xf1, qf1, bf1 {
    public static final /* synthetic */ ap0 C;
    public static final /* synthetic */ ap0 D;
    public static final /* synthetic */ ap0 E;
    public static final /* synthetic */ ap0 F;
    public static final /* synthetic */ ap0 G;
    public static final /* synthetic */ ap0 H;
    public static final /* synthetic */ ap0 I;
    public static final /* synthetic */ ap0 J;
    public static final /* synthetic */ ap0 K;
    public static final /* synthetic */ ap0 L;
    public static final /* synthetic */ ap0 M;
    public static final /* synthetic */ ap0 N;
    public static final /* synthetic */ ap0 O;
    public static final /* synthetic */ ap0 P;
    public static final /* synthetic */ ap0 Q;
    public static final /* synthetic */ ap0 R;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ ap0 f6297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ ap0 f6298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ ap0 f6299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ ap0 f6300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ ap0 f6301f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6302a;

    static {
        byte b10 = 0;
        f6297b = new ap0(0, b10);
        f6298c = new ap0(1, b10);
        f6299d = new ap0(2, b10);
        f6300e = new ap0(3, b10);
        f6301f = new ap0(4, b10);
        C = new ap0(5, b10);
        D = new ap0(7, b10);
        E = new ap0(8, b10);
        F = new ap0(10, b10);
        G = new ap0(11, b10);
        H = new ap0(18, b10);
        I = new ap0(20, b10);
        J = new ap0(21, b10);
        K = new ap0(22, b10);
        L = new ap0(23, b10);
        M = new ap0(24, b10);
        N = new ap0(25, b10);
        O = new ap0(26, b10);
        P = new ap0(27, b10);
        Q = new ap0(28, b10);
        R = new ap0(29, b10);
    }

    public ap0(int i4) {
        this.f6302a = 14;
    }

    @Override // com.google.android.gms.internal.ads.xf1, com.google.android.gms.internal.ads.bf1
    public Object a(tt ttVar) {
        switch (this.f6302a) {
            case 20:
                ff1 ff1Var = (ff1) ttVar;
                n8 n8Var = ff1Var.N;
                Object obj = n8Var.f10803d;
                return new de1((lb1) xe1.f14558d.b(lb1.class, (String) n8Var.f10801b).a((qo1) n8Var.f10802c), r41.g((wb1) n8Var.f10804e, (Integer) ff1Var.N.f10805f).b());
            case 21:
                return bn1.b((ic1) ttVar);
            case 22:
                return vm1.b((oc1) ttVar);
            case 23:
                sc1 sc1Var = (sc1) ttVar;
                sc1Var.getClass();
                return new de1(((pn1) sc1Var.O.f11737b).b(), sc1Var.P);
            case 24:
                return le1.b((vc1) ttVar);
            case 25:
                yc1 yc1Var = (yc1) ttVar;
                wf1 wf1Var = zc1.f15625a;
                try {
                    xd1.b();
                    return new xd1(((pn1) yc1Var.O.f11737b).b(), yc1Var.P.b(), xd1.b().getProvider());
                } catch (GeneralSecurityException unused) {
                    return new de1(2, ((pn1) yc1Var.O.f11737b).b(), yc1Var.P.b());
                }
            case 26:
                wf1 wf1Var2 = bd1.f6547a;
                sb1.a(((dd1) ttVar).N.f7628a);
                throw null;
            default:
                df1 df1Var = cd1.f6855a;
                sb1.a(((hd1) ttVar).N.f9021b);
                throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.tv0
    public void b(String str, JSONObject jSONObject) {
        if ("attest".equals(str)) {
            try {
                String string = jSONObject.getString("mechanism");
                String string2 = jSONObject.getString("version");
                JSONObject jSONObject2 = jSONObject.getJSONObject("attestationArgs");
                ExecutorService executorService = aw0.f6348a;
                try {
                    HashMap map = new HashMap();
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object obj = jSONObject2.get(next);
                        if (obj instanceof String) {
                            map.put(next, (String) obj);
                        }
                    }
                    map.put("version", string2);
                    hf1.g(pv0.f11752b.f11753a.getApplicationContext(), string, new tk0(map));
                } catch (Exception e10) {
                    throw new RuntimeException("Failed to parse JSON to Map", e10);
                }
            } catch (Exception e11) {
                bp1.r("Error processing attestation request", e11);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.mb1
    public Object c(rb1 rb1Var, Class cls) throws GeneralSecurityException {
        switch (this.f6302a) {
            case 17:
                ag1 ag1Var = (ag1) mf1.f10594b.f10595a.get();
                HashMap map = ag1Var.f6224b;
                if (!map.containsKey(cls)) {
                    throw new GeneralSecurityException("No wrapper found for ".concat(cls.toString()));
                }
                cg1 cg1Var = (cg1) map.get(cls);
                return cg1Var.a(rb1Var, new u50(19, (Object) ag1Var, (Object) cg1Var, false));
            default:
                if (cls == lb1.class) {
                    return cls.cast(hf1.b(rb1Var, H));
                }
                throw new GeneralSecurityException("AeadConfigurationV1 can only create AEADs");
        }
    }

    @Override // com.google.android.gms.internal.ads.i51
    public Iterator d(b1.p pVar, CharSequence charSequence) {
        return new g51(pVar, charSequence);
    }

    @Override // com.google.android.gms.internal.ads.qf1
    public ub1 e(ju0 ju0Var) throws GeneralSecurityException {
        vb1 vb1Var;
        rf1 rf1Var = gd1.f8257a;
        String str = (String) ju0Var.f9494b;
        if (!str.equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
        }
        try {
            qo1 qo1Var = (qo1) ju0Var.f9495c;
            yo1 yo1Var = yo1.f15347a;
            int i4 = jo1.f9456a;
            String strZ = vj1.A(qo1Var, yo1.f15348b).z();
            wb1 wb1Var = (wb1) ju0Var.f9496d;
            if (wb1Var == wb1.f14154d) {
                vb1Var = vb1.f13852k;
            } else {
                if (wb1Var != wb1.f14156f) {
                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(wb1Var.f14158b));
                }
                vb1Var = vb1.f13853l;
            }
            return new ed1(strZ, vb1Var);
        } catch (qp1 e10) {
            throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.bg1
    public Object f(qb1 qb1Var) throws GeneralSecurityException {
        tt ttVar = qb1Var.f11979a;
        if (ttVar instanceof ic1) {
            return bn1.b((ic1) ttVar);
        }
        if (ttVar instanceof sc1) {
            sc1 sc1Var = (sc1) ttVar;
            return new de1(((pn1) sc1Var.O.f11737b).b(), sc1Var.P);
        }
        if (ttVar instanceof vc1) {
            return le1.b((vc1) ttVar);
        }
        if (ttVar instanceof oc1) {
            return vm1.b((oc1) ttVar);
        }
        if (ttVar instanceof yc1) {
            yc1 yc1Var = (yc1) ttVar;
            pn1 pn1Var = yc1Var.P;
            ps0 ps0Var = yc1Var.O;
            try {
                xd1.b();
                return new xd1(((pn1) ps0Var.f11737b).b(), pn1Var.b(), xd1.b().getProvider());
            } catch (GeneralSecurityException unused) {
                return new de1(2, ((pn1) ps0Var.f11737b).b(), pn1Var.b());
            }
        }
        if (!(ttVar instanceof od1)) {
            if (!(ttVar instanceof ld1)) {
                throw new GeneralSecurityException("Unknown key class: ".concat(String.valueOf(ttVar.getClass())));
            }
            ld1 ld1Var = (ld1) ttVar;
            return new ge1(((pn1) ld1Var.O.f11737b).b(), ld1Var.P, ld1Var.N.f10869b);
        }
        od1 od1Var = (od1) ttVar;
        pn1 pn1Var2 = od1Var.P;
        ps0 ps0Var2 = od1Var.O;
        try {
            xd1.b();
            return new je1(((pn1) ps0Var2.f11737b).b(), pn1Var2.b(), xd1.b().getProvider());
        } catch (GeneralSecurityException unused2) {
            return new de1(3, ((pn1) ps0Var2.f11737b).b(), pn1Var2.b());
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        z7.z.k("Notification of cache hit failed.");
    }

    @Override // com.google.android.gms.tasks.Continuation
    public /* synthetic */ Object then(Task task) {
        return new Boolean(task.isSuccessful());
    }

    @Override // com.google.android.gms.internal.ads.lp0
    public /* synthetic */ void zza(Object obj) {
        switch (this.f6302a) {
            case 0:
                ((h80) obj).zzl();
                break;
            case 1:
                ((y7.k) obj).i0();
                break;
            case 2:
                ((y7.k) obj).g1();
                break;
            case 3:
                ((y7.k) obj).zzh();
                break;
            case 4:
                ((dj) obj).h();
                break;
            case 5:
                ((dj) obj).zze();
                break;
            case 6:
            default:
                ((l8.a) obj).f();
                break;
            case 7:
                ((mw) obj).zzk();
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public /* synthetic */ void mo41zzb(Object obj) {
        z7.z.k("Notification of cache hit successful.");
    }

    @Override // com.google.android.gms.internal.ads.tv0
    public String zzg() {
        return "omidJsAttestationListener";
    }

    public /* synthetic */ ap0(int i4, byte b10) {
        this.f6302a = i4;
    }

    @Override // com.google.android.gms.internal.ads.j51
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ Object mo48zza() {
        switch (this.f6302a) {
            case 11:
                return -1;
            case 12:
                return -1;
            default:
                HandlerThread handlerThread = new HandlerThread("OverlayDisplayService", 10);
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
        }
    }

    @Override // com.google.android.gms.internal.ads.tv0
    public void zze() {
    }

    @Override // com.google.android.gms.internal.ads.xf1, com.google.android.gms.internal.ads.bf1
    public n8 a(tt ttVar) {
        dd1 dd1Var = (dd1) ttVar;
        rf1 rf1Var = gd1.f8257a;
        sj1 sj1VarC = tj1.C();
        uj1 uj1VarB = vj1.B();
        String str = dd1Var.N.f7628a;
        uj1VarB.c();
        ((vj1) uj1VarB.f6964b).D(str);
        vj1 vj1Var = (vj1) uj1VarB.e();
        sj1VarC.c();
        ((tj1) sj1VarC.f6964b).D(vj1Var);
        return n8.b("type.googleapis.com/google.crypto.tink.KmsAeadKey", ((tj1) sj1VarC.e()).a(), vb1.f13849g, gd1.a(dd1Var.N.f7629b), dd1Var.P);
    }
}
