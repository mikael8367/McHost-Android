package ab;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import androidx.lifecycle.f0;
import cf.j3;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.internal.ads.ad;
import com.google.android.gms.internal.ads.ak;
import com.google.android.gms.internal.ads.ba1;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.ads.bc1;
import com.google.android.gms.internal.ads.bd;
import com.google.android.gms.internal.ads.ca1;
import com.google.android.gms.internal.ads.cc;
import com.google.android.gms.internal.ads.cd;
import com.google.android.gms.internal.ads.cl;
import com.google.android.gms.internal.ads.dc;
import com.google.android.gms.internal.ads.dl0;
import com.google.android.gms.internal.ads.ec;
import com.google.android.gms.internal.ads.ed;
import com.google.android.gms.internal.ads.fc;
import com.google.android.gms.internal.ads.fi0;
import com.google.android.gms.internal.ads.fx1;
import com.google.android.gms.internal.ads.gc;
import com.google.android.gms.internal.ads.gd;
import com.google.android.gms.internal.ads.gk;
import com.google.android.gms.internal.ads.hc;
import com.google.android.gms.internal.ads.hd;
import com.google.android.gms.internal.ads.hk;
import com.google.android.gms.internal.ads.hx0;
import com.google.android.gms.internal.ads.il;
import com.google.android.gms.internal.ads.iz;
import com.google.android.gms.internal.ads.ja1;
import com.google.android.gms.internal.ads.jc;
import com.google.android.gms.internal.ads.jd;
import com.google.android.gms.internal.ads.jl;
import com.google.android.gms.internal.ads.lc;
import com.google.android.gms.internal.ads.ld;
import com.google.android.gms.internal.ads.ll;
import com.google.android.gms.internal.ads.mc;
import com.google.android.gms.internal.ads.ml;
import com.google.android.gms.internal.ads.nc;
import com.google.android.gms.internal.ads.ob;
import com.google.android.gms.internal.ads.pc;
import com.google.android.gms.internal.ads.pj;
import com.google.android.gms.internal.ads.qc;
import com.google.android.gms.internal.ads.qp1;
import com.google.android.gms.internal.ads.r71;
import com.google.android.gms.internal.ads.rc;
import com.google.android.gms.internal.ads.sc;
import com.google.android.gms.internal.ads.tj;
import com.google.android.gms.internal.ads.tt;
import com.google.android.gms.internal.ads.uc;
import com.google.android.gms.internal.ads.uj;
import com.google.android.gms.internal.ads.v61;
import com.google.android.gms.internal.ads.vc;
import com.google.android.gms.internal.ads.vr0;
import com.google.android.gms.internal.ads.w71;
import com.google.android.gms.internal.ads.wc;
import com.google.android.gms.internal.ads.xj;
import com.google.android.gms.internal.ads.yj;
import com.google.android.gms.internal.ads.yv0;
import com.google.android.gms.internal.ads.zc;
import com.google.android.gms.internal.ads.zj;
import com.google.android.gms.internal.ads.zq0;
import com.google.android.gms.internal.p000firebaseauthapi.y0;
import com.google.android.gms.internal.play_billing.q4;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import z7.b0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class g implements ja1, vr0, jb.k, f0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static g f345d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f348c;

    public g(int i4) {
        this.f346a = i4;
        switch (i4) {
            case 5:
                this.f348c = new SparseBooleanArray();
                break;
            default:
                ed edVar = new ed(0);
                bc1 bc1Var = new bc1(21);
                wc wcVar = new wc(rc.f12373b, 0, new bc1(false));
                wcVar.f14162d = bc1Var;
                this.f348c = new hd(edVar, wcVar);
                this.f347b = false;
                break;
        }
    }

    public static za.z h(Intent intent) {
        Parcelable.Creator<y0> creator = y0.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("com.google.firebase.auth.internal.VERIFY_ASSERTION_REQUEST");
        y0 y0Var = (y0) (byteArrayExtra == null ? null : j3.g(byteArrayExtra, creator));
        y0Var.E = true;
        return za.z.g(y0Var);
    }

    public static void l(Context context) {
        g gVar = f345d;
        gVar.f347b = false;
        if (((k) gVar.f348c) != null) {
            q4.b bVarA = q4.b.a(context);
            k kVar = (k) f345d.f348c;
            synchronized (bVarA.f30320b) {
                try {
                    ArrayList arrayList = (ArrayList) bVarA.f30320b.remove(kVar);
                    if (arrayList != null) {
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            q4.a aVar = (q4.a) arrayList.get(size);
                            aVar.f30316d = true;
                            for (int i4 = 0; i4 < aVar.f30313a.countActions(); i4++) {
                                String action = aVar.f30313a.getAction(i4);
                                ArrayList arrayList2 = (ArrayList) bVarA.f30321c.get(action);
                                if (arrayList2 != null) {
                                    for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                        q4.a aVar2 = (q4.a) arrayList2.get(size2);
                                        if (aVar2.f30314b == kVar) {
                                            aVar2.f30316d = true;
                                            arrayList2.remove(size2);
                                        }
                                    }
                                    if (arrayList2.size() <= 0) {
                                        bVarA.f30321c.remove(action);
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        f345d.f348c = null;
    }

    @Override // jb.k
    public void a(jb.j jVar, int i4) {
        StringBuilder sb2 = (StringBuilder) this.f348c;
        if (this.f347b) {
            this.f347b = false;
        } else {
            sb2.append(", ");
        }
        sb2.append(i4);
    }

    public void b() {
        this.f347b = false;
    }

    public void c(char c10) {
        a8.g gVar = (a8.g) this.f348c;
        gVar.f(gVar.f295b, 1);
        char[] cArr = (char[]) gVar.f296c;
        int i4 = gVar.f295b;
        gVar.f295b = i4 + 1;
        cArr[i4] = c10;
    }

    public ca1 f(Executor executor, Callable callable) {
        ca1 ca1Var = new ca1((v61) this.f348c, this.f347b, false);
        ca1Var.L = new ba1(ca1Var, callable, executor);
        ca1Var.w();
        return ca1Var;
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        int i4 = z7.z.f37050b;
        a8.m.c("Failed to get signals bundle");
    }

    public void i() {
        hd hdVar = (hd) this.f348c;
        boolean z2 = this.f347b;
        String strA = qc.a("BkCyvAwRMTm0TkOZyDYQMHRR/BfGWZQu16Q1Ljk3pdYDZK5S");
        if (z2) {
            return;
        }
        try {
            HashMap map = gd.f8250a;
            ob obVar = new ob(4);
            obVar.f(sc.f12770a, ld.f(nc.f10856s));
            obVar.f(sc.f12772b, bc1.k(0L));
            obVar.f(sc.f12774c, bc1.k(1L));
            obVar.f(sc.f12776d, bc1.k(2L));
            obVar.f(sc.f12778e, bc1.k(3L));
            obVar.f(sc.f12780f, bc1.k(4L));
            obVar.f(sc.C, bc1.k(7L));
            obVar.f(sc.D, bc1.k(-1L));
            obVar.f(sc.E, bc1.k(-2L));
            obVar.f(sc.F, ld.f(mc.f10543b));
            obVar.f(sc.G, ld.f(mc.f10545d));
            obVar.f(sc.H, ld.f(mc.j));
            obVar.f(sc.I, ld.f(mc.f10551k));
            obVar.f(sc.J, ld.f(mc.f10554n));
            obVar.f(sc.K, ld.f(nc.f10851n));
            obVar.f(sc.L, ld.f(mc.f10547f));
            obVar.f(sc.M, ld.f(mc.f10548g));
            obVar.f(sc.N, ld.f(mc.f10549h));
            obVar.f(sc.O, ld.f(mc.f10550i));
            obVar.f(sc.P, ld.f(nc.f10846h));
            obVar.f(sc.Q, ld.f(nc.j));
            obVar.f(sc.S, ld.f(mc.f10555o));
            obVar.f(sc.T, ld.f(mc.f10556p));
            obVar.f(sc.U, ld.f(mc.f10559s));
            obVar.f(sc.V, ld.f(mc.f10560t));
            obVar.f(sc.W, ld.f(mc.f10561u));
            obVar.f(sc.X, ld.f(mc.f10562v));
            obVar.f(sc.Y, ld.f(nc.f10840b));
            obVar.f(sc.Z, ld.f(nc.f10842d));
            obVar.f(sc.f12771a0, ld.f(nc.f10843e));
            obVar.f(sc.f12773b0, ld.f(nc.f10844f));
            obVar.f(sc.f12775c0, ld.f(nc.f10848k));
            obVar.f(sc.f12777d0, ld.f(nc.f10849l));
            obVar.f(sc.f12779e0, ld.f(nc.f10853p));
            obVar.f(sc.f12781f0, ld.f(nc.f10854q));
            obVar.f(sc.g0, ld.f(nc.f10858u));
            obVar.f(sc.h0, ld.f(nc.f10859v));
            obVar.f(sc.f12782i0, ld.f(pc.f11594b));
            obVar.f(sc.f12783j0, ld.f(pc.f11596d));
            obVar.f(sc.f12790q0, ld.f(pc.f11597e));
            obVar.f(sc.f12784k0, ld.f(pc.j));
            obVar.f(sc.f12785l0, ld.f(pc.f11602k));
            obVar.f(sc.f12786m0, ld.f(pc.f11605n));
            obVar.f(sc.f12787n0, ld.f(pc.f11608q));
            obVar.f(sc.f12788o0, ld.f(mc.f10557q));
            obVar.f(sc.f12789p0, ld.f(pc.f11603l));
            obVar.f(sc.f12791r0, ld.f(mc.f10552l));
            obVar.f(sc.f12792s0, ld.f(pc.f11599g));
            obVar.f(sc.f12793t0, ld.f(pc.f11600h));
            obVar.f(sc.R, ld.f(nc.f10847i));
            obVar.f(sc.f12794u0, ld.f(pc.f11607p));
            obVar.f(sc.f12795v0, ld.f(nc.f10850m));
            obVar.f(sc.f12796w0, ld.f(pc.f11606o));
            obVar.f(sc.f12797x0, ld.f(nc.f10841c));
            obVar.f(sc.f12798y0, ld.f(pc.f11595c));
            obVar.f(sc.f12799z0, ld.f(mc.f10558r));
            obVar.f(sc.A0, ld.f(pc.f11604m));
            obVar.f(sc.B0, ld.f(mc.f10546e));
            obVar.f(sc.C0, ld.f(pc.f11598f));
            obVar.f(sc.D0, ld.f(nc.f10857t));
            obVar.f(sc.E0, ld.f(mc.f10544c));
            obVar.f(sc.F0, ld.f(pc.f11601i));
            obVar.f(sc.G0, ld.f(nc.f10852o));
            obVar.f(sc.H0, ld.f(mc.f10553m));
            obVar.f(sc.I0, ld.f(nc.f10855r));
            obVar.f(sc.J0, ld.f(nc.f10845g));
            w71 w71VarP = obVar.p(true);
            for (long j = -1; j >= -82; j--) {
                sc scVar = (sc) map.get(Long.valueOf(j));
                if (scVar == null) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 36);
                    sb2.append(strA);
                    sb2.append(j);
                    throw new bb.m(sb2.toString(), false);
                }
                hdVar.f8613a.d((ld) w71VarP.get(scVar));
            }
            for (int i4 = 82; i4 < 1159; i4++) {
                hdVar.f8613a.d(ld.a(null));
            }
            this.f347b = true;
        } catch (cd e10) {
            throw new gc(fc.f7973b, e10);
        }
    }

    public void j(int i4) {
        iz.N(!this.f347b);
        ((SparseBooleanArray) this.f348c).append(i4, true);
    }

    @Override // androidx.lifecycle.f0
    public void k(Object obj) {
        this.f347b = true;
        oj.a aVar = (oj.a) this.f348c;
        aVar.getClass();
        SignInHubActivity signInHubActivity = (SignInHubActivity) aVar.f28842b;
        signInHubActivity.setResult(signInHubActivity.E, signInHubActivity.F);
        signInHubActivity.finish();
    }

    public void m(q4 q4Var) {
        if (this.f347b) {
            com.google.android.gms.internal.play_billing.x.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((we.d) this.f348c).r(new a7.a(q4Var, a7.d.f270a, null), new a6.o(8));
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.x.h("BillingLogger", "logging failed.");
        }
    }

    public boolean n(Activity activity, TaskCompletionSource taskCompletionSource, FirebaseAuth firebaseAuth, d dVar) {
        if (this.f347b) {
            return false;
        }
        k kVar = new k(this, activity, taskCompletionSource, firebaseAuth, dVar);
        this.f348c = kVar;
        q4.b bVarA = q4.b.a(activity);
        IntentFilter intentFilter = new IntentFilter("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        synchronized (bVarA.f30320b) {
            try {
                q4.a aVar = new q4.a(intentFilter, kVar);
                ArrayList arrayList = (ArrayList) bVarA.f30320b.get(kVar);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    bVarA.f30320b.put(kVar, arrayList);
                }
                arrayList.add(aVar);
                for (int i4 = 0; i4 < intentFilter.countActions(); i4++) {
                    String action = intentFilter.getAction(i4);
                    ArrayList arrayList2 = (ArrayList) bVarA.f30321c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        bVarA.f30321c.put(action, arrayList2);
                    }
                    arrayList2.add(aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f347b = true;
        return true;
    }

    public fx1 o() {
        iz.N(!this.f347b);
        this.f347b = true;
        return new fx1((SparseBooleanArray) this.f348c);
    }

    public Object p(Optional optional) throws dc, gc {
        long j;
        ec ecVar;
        Object objOf;
        long j10;
        hd hdVar = (hd) this.f348c;
        try {
            try {
                long j11 = 2;
                if (this.f347b) {
                    j = 2;
                } else {
                    String strA = qc.a("BkCyvAwRMTm0TkOZyDYQMHRR/BfGWZQu16Q1Ljk3pdYDZK5S");
                    try {
                        HashMap map = gd.f8250a;
                        ob obVar = new ob(7, false);
                        obVar.f(sc.f12770a, ld.f(nc.f10856s));
                        obVar.f(sc.f12772b, bc1.k(0L));
                        obVar.f(sc.f12774c, bc1.k(1L));
                        obVar.f(sc.f12776d, bc1.k(2L));
                        obVar.f(sc.f12778e, bc1.k(3L));
                        obVar.f(sc.f12780f, bc1.k(4L));
                        obVar.f(sc.C, bc1.k(7L));
                        obVar.f(sc.D, bc1.k(-1L));
                        obVar.f(sc.E, bc1.k(-2L));
                        obVar.f(sc.F, ld.f(mc.f10543b));
                        obVar.f(sc.G, ld.f(mc.f10545d));
                        obVar.f(sc.H, ld.f(mc.j));
                        obVar.f(sc.I, ld.f(mc.f10551k));
                        obVar.f(sc.J, ld.f(mc.f10554n));
                        obVar.f(sc.K, ld.f(nc.f10851n));
                        obVar.f(sc.L, ld.f(mc.f10547f));
                        obVar.f(sc.M, ld.f(mc.f10548g));
                        obVar.f(sc.N, ld.f(mc.f10549h));
                        obVar.f(sc.O, ld.f(mc.f10550i));
                        obVar.f(sc.P, ld.f(nc.f10846h));
                        obVar.f(sc.Q, ld.f(nc.j));
                        obVar.f(sc.S, ld.f(mc.f10555o));
                        obVar.f(sc.T, ld.f(mc.f10556p));
                        obVar.f(sc.U, ld.f(mc.f10559s));
                        obVar.f(sc.V, ld.f(mc.f10560t));
                        obVar.f(sc.W, ld.f(mc.f10561u));
                        obVar.f(sc.X, ld.f(mc.f10562v));
                        obVar.f(sc.Y, ld.f(nc.f10840b));
                        obVar.f(sc.Z, ld.f(nc.f10842d));
                        obVar.f(sc.f12771a0, ld.f(nc.f10843e));
                        obVar.f(sc.f12773b0, ld.f(nc.f10844f));
                        obVar.f(sc.f12775c0, ld.f(nc.f10848k));
                        obVar.f(sc.f12777d0, ld.f(nc.f10849l));
                        obVar.f(sc.f12779e0, ld.f(nc.f10853p));
                        obVar.f(sc.f12781f0, ld.f(nc.f10854q));
                        obVar.f(sc.g0, ld.f(nc.f10858u));
                        obVar.f(sc.h0, ld.f(nc.f10859v));
                        obVar.f(sc.f12782i0, ld.f(pc.f11594b));
                        obVar.f(sc.f12783j0, ld.f(pc.f11596d));
                        obVar.f(sc.f12790q0, ld.f(pc.f11597e));
                        obVar.f(sc.f12784k0, ld.f(pc.j));
                        obVar.f(sc.f12785l0, ld.f(pc.f11602k));
                        obVar.f(sc.f12786m0, ld.f(pc.f11605n));
                        obVar.f(sc.f12787n0, ld.f(pc.f11608q));
                        obVar.f(sc.f12788o0, ld.f(mc.f10557q));
                        obVar.f(sc.f12789p0, ld.f(pc.f11603l));
                        obVar.f(sc.f12791r0, ld.f(mc.f10552l));
                        obVar.f(sc.f12792s0, ld.f(pc.f11599g));
                        obVar.f(sc.f12793t0, ld.f(pc.f11600h));
                        obVar.f(sc.R, ld.f(nc.f10847i));
                        obVar.f(sc.f12794u0, ld.f(pc.f11607p));
                        obVar.f(sc.f12795v0, ld.f(nc.f10850m));
                        obVar.f(sc.f12796w0, ld.f(pc.f11606o));
                        obVar.f(sc.f12797x0, ld.f(nc.f10841c));
                        obVar.f(sc.f12798y0, ld.f(pc.f11595c));
                        obVar.f(sc.f12799z0, ld.f(mc.f10558r));
                        obVar.f(sc.A0, ld.f(pc.f11604m));
                        obVar.f(sc.B0, ld.f(mc.f10546e));
                        obVar.f(sc.C0, ld.f(pc.f11598f));
                        obVar.f(sc.D0, ld.f(nc.f10857t));
                        obVar.f(sc.E0, ld.f(mc.f10544c));
                        obVar.f(sc.F0, ld.f(pc.f11601i));
                        obVar.f(sc.G0, ld.f(nc.f10852o));
                        obVar.f(sc.H0, ld.f(mc.f10553m));
                        obVar.f(sc.I0, ld.f(nc.f10855r));
                        obVar.f(sc.J0, ld.f(nc.f10845g));
                        w71 w71VarM = obVar.m();
                        long j12 = -1;
                        while (j12 >= -82) {
                            long j13 = j11;
                            sc scVar = (sc) map.get(Long.valueOf(j12));
                            if (scVar == null) {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(j12).length() + 36);
                                sb2.append(strA);
                                sb2.append(j12);
                                throw new bb.m(sb2.toString(), 2);
                            }
                            hdVar.f8613a.d((ld) w71VarM.get(scVar));
                            j12--;
                            j11 = j13;
                        }
                        j = j11;
                        for (int i4 = 82; i4 < 1159; i4++) {
                            hdVar.f8613a.d(ld.a(null));
                        }
                        this.f347b = true;
                    } catch (cd e10) {
                        throw new gc(fc.f7973b, e10);
                    }
                }
                wc wcVar = hdVar.f8615c;
                try {
                    wc wcVar2 = hdVar.f8615c;
                    wcVar.b(0L);
                    wcVar.f14161c = new bc1(20);
                    String strA2 = qc.a("Ake3rgkWMjm/WV6IwjgYPC5W5wzEVsBo");
                    String strA3 = qc.a("Ake3rgkWMjm/WV6IwjgYPC5A+hHdWNcn1PY=");
                    try {
                        int iF = wcVar2.f();
                        int i10 = ((iF & 65535) << 16) >> 16;
                        int i11 = (((iF >> 16) & 65535) << 16) >> 16;
                        if (i10 != -14426) {
                            throw new dc(strA2.concat(String.format(qc.a("e1Hk+x0="), Short.valueOf((short) i10))));
                        }
                        if (i11 != 5) {
                            throw new dc(strA3.concat(String.format(qc.a("e1Hk+x0="), Short.valueOf((short) i11))));
                        }
                        String strA4 = qc.a("HkeprgsbOny5AEiU1TIfNmpVqAjMRcch17g1");
                        try {
                            int iF2 = wcVar2.f();
                            if (iF2 != 1182321202) {
                                throw new dc(strA4.concat(String.format(qc.a("e1Hk9x0="), Integer.valueOf(iF2))));
                            }
                            try {
                                int[] iArr = {wcVar2.f()};
                                int[] iArr2 = cc.f6848a;
                                bc1 bc1Var = (bc1) wcVar2.f14162d;
                                int i12 = iArr[0];
                                bc1Var.getClass();
                                wcVar2.f14161c = new ob(new lc(iArr2, i12));
                                try {
                                    wcVar2.b(96L);
                                    r71 r71Var = jc.f9350a;
                                    Optional.empty();
                                    optional.isPresent();
                                    ld ldVarA = ld.a(null);
                                    ed edVar = hdVar.f8613a;
                                    edVar.d(ldVarA);
                                    edVar.d(ld.a(null));
                                    dl0 dl0Var = hdVar.f8614b;
                                    dl0Var.a(0L, 0L, edVar.f7623b);
                                    while (!((ArrayDeque) dl0Var.f7314b).isEmpty()) {
                                        wc wcVar3 = hdVar.f8615c;
                                        long jC = wcVar3.c();
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        objOf = hdVar.f8613a.f(wcVar3.e()).p().apply(hdVar);
                                                    } catch (Throwable unused) {
                                                        ecVar = ec.S;
                                                        objOf = Optional.of(ecVar);
                                                    }
                                                } catch (jd unused2) {
                                                    ecVar = ec.f7615d;
                                                }
                                            } catch (bd unused3) {
                                                ecVar = ec.f7613c;
                                            }
                                        } catch (vc unused4) {
                                            ecVar = ec.R;
                                        }
                                        Optional optional2 = (Optional) objOf;
                                        if (optional2.isPresent()) {
                                            if (!jc.f9350a.contains(optional2.get())) {
                                                throw new gc(fc.D, (ec) optional2.get(), jC);
                                            }
                                            Object obj = optional2.get();
                                            long jC2 = hdVar.f8615c.c();
                                            do {
                                                try {
                                                    j10 = hdVar.f8614b.m().f14833c;
                                                    Optional optionalA = hdVar.a();
                                                    if (optionalA.isPresent() && optionalA.get() == ec.T) {
                                                        throw new gc(fc.D, (ec) obj, jC2);
                                                    }
                                                    if (optionalA.isPresent()) {
                                                        throw new gc(fc.D, (ec) optionalA.get(), jC2);
                                                    }
                                                } catch (ad unused5) {
                                                    throw new gc(fc.D, (ec) obj, jC2);
                                                }
                                            } while (j10 != j);
                                        }
                                    }
                                    try {
                                        ed edVar2 = hdVar.f8613a;
                                        ld ldVarE = edVar2.e();
                                        edVar2.e();
                                        return ldVarE.h();
                                    } catch (bd e11) {
                                        throw new gc(fc.f7977f, e11);
                                    } catch (jd e12) {
                                        throw new gc(fc.C, e12);
                                    }
                                } catch (uc e13) {
                                    e = e13;
                                    throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e);
                                } catch (vc e14) {
                                    e = e14;
                                    throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e);
                                }
                            } catch (vc e15) {
                                throw new gc(fc.f7976e, e15);
                            }
                        } catch (vc e16) {
                            throw new dc(qc.a("BkCyvAwRMTm/WV6IwjgYPC5Y7R/NUsZm"), e16);
                        }
                    } catch (vc e17) {
                        throw new dc(qc.a("BkCyvAwRMTm/WV6IwjgYPC5Y7R/NUsZm"), e17);
                    }
                } catch (uc e18) {
                    e = e18;
                    throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e);
                } catch (vc e19) {
                    e = e19;
                    throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e);
                }
            } catch (zc e20) {
                throw new gc(fc.f7975d, e20);
            }
        } catch (cd e21) {
            throw new gc(fc.f7974c, e21);
        }
    }

    public Object q(long j, Optional optional) {
        ec ecVar;
        Object objOf;
        long j10;
        hd hdVar = (hd) this.f348c;
        try {
            if (!this.f347b) {
                i();
            }
            wc wcVar = hdVar.f8615c;
            try {
                wc wcVar2 = hdVar.f8615c;
                wcVar.b(0L);
                wcVar.f14161c = new bc1(false);
                try {
                    int iF = wcVar2.f();
                    int i4 = ((iF & 65535) << 16) >> 16;
                    int i10 = (((iF >> 16) & 65535) << 16) >> 16;
                    if (i4 != -14426) {
                        throw new dc(qc.a("Ake3rgkWMjm/WV6IwjgYPC5W5wzEVsBo").concat(String.format(qc.a("e1Hk+x0="), Short.valueOf((short) i4))));
                    }
                    if (i10 != 5) {
                        throw new dc(qc.a("Ake3rgkWMjm/WV6IwjgYPC5A+hHdWNcn1PY=").concat(String.format(qc.a("e1Hk+x0="), Short.valueOf((short) i10))));
                    }
                    int i11 = 9;
                    int[] iArr = {171029949, 1356422403, 1913211838, 215266853, 506454572, 1309457854, 56236614, 1696779465, 30245415};
                    int i12 = iArr[0];
                    int i13 = iArr[1];
                    int i14 = iArr[2];
                    int i15 = iArr[3];
                    int iQ = (iArr[7] % 30245415) ^ hc.q((i13 & (~i12)) | i14, (i12 & i15) | iArr[4], iArr[5], iArr[6]);
                    try {
                        int iF2 = wcVar2.f();
                        if (iF2 != iQ) {
                            throw new dc(qc.a("HkeprgsbOny5AEiU1TIfNmpVqAjMRcch17g1").concat(String.format(qc.a("e1Hk9x0="), Integer.valueOf(iF2))));
                        }
                        try {
                            int[] iArr2 = {wcVar2.f()};
                            int[] iArr3 = cc.f6848a;
                            bc1 bc1Var = (bc1) wcVar2.f14162d;
                            int i16 = iArr2[0];
                            bc1Var.getClass();
                            wcVar2.f14161c = new ob(new lc(iArr3, i16));
                            try {
                                wcVar2.b(j);
                                r71 r71Var = jc.f9350a;
                                Optional.empty();
                                Object objA = true != optional.isPresent() ? ld.a(null) : optional.get();
                                ld ldVarG = objA instanceof ld ? (ld) objA : ld.g(objA);
                                ed edVar = hdVar.f8613a;
                                edVar.d(ldVarG);
                                edVar.d(ld.a(null));
                                dl0 dl0Var = hdVar.f8614b;
                                dl0Var.a(0L, 0L, edVar.f7623b);
                                while (!((ArrayDeque) dl0Var.f7314b).isEmpty()) {
                                    wc wcVar3 = hdVar.f8615c;
                                    long jC = wcVar3.c();
                                    try {
                                        try {
                                            try {
                                                try {
                                                    objOf = hdVar.f8613a.f(wcVar3.e()).p().apply(hdVar);
                                                } catch (Throwable unused) {
                                                    ecVar = ec.S;
                                                    objOf = Optional.of(ecVar);
                                                }
                                            } catch (jd unused2) {
                                                ecVar = ec.f7615d;
                                            }
                                        } catch (bd unused3) {
                                            ecVar = ec.f7613c;
                                        }
                                    } catch (vc unused4) {
                                        ecVar = ec.R;
                                    }
                                    Optional optional2 = (Optional) objOf;
                                    if (optional2.isPresent()) {
                                        if (!jc.f9350a.contains(optional2.get())) {
                                            throw new gc(fc.D, (ec) optional2.get(), jC);
                                        }
                                        Object obj = optional2.get();
                                        long[] jArr = new long[i11];
                                        // fill-array-data instruction
                                        jArr[0] = 1598171894;
                                        jArr[1] = 600979209;
                                        jArr[2] = 180618323;
                                        jArr[3] = 2704454472L;
                                        jArr[4] = 3601187955L;
                                        jArr[5] = 4055661621L;
                                        jArr[6] = 545343058;
                                        jArr[7] = 1815320763;
                                        jArr[8] = 988992210;
                                        long j11 = jArr[0];
                                        long j12 = jArr[1];
                                        long j13 = jArr[2];
                                        long j14 = jArr[3];
                                        long j15 = jArr[4];
                                        long j16 = jArr[5];
                                        long j17 = jArr[6];
                                        long j18 = jArr[7];
                                        long j19 = (((((~j11) & j12) | j13) + ((j11 & j14) | j15)) - j16) + j17;
                                        long j20 = j18 % 988992210;
                                        long jC2 = hdVar.f8615c.c();
                                        do {
                                            try {
                                                j10 = hdVar.f8614b.m().f14833c;
                                                Optional optionalA = hdVar.a();
                                                if (optionalA.isPresent() && optionalA.get() == ec.T) {
                                                    throw new gc(fc.D, (ec) obj, jC2);
                                                }
                                                if (optionalA.isPresent()) {
                                                    throw new gc(fc.D, (ec) optionalA.get(), jC2);
                                                }
                                            } catch (ad unused5) {
                                                throw new gc(fc.D, (ec) obj, jC2);
                                            }
                                        } while (j10 != (j19 ^ j20));
                                        i11 = 9;
                                    }
                                }
                                try {
                                    ed edVar2 = hdVar.f8613a;
                                    ld ldVarE = edVar2.e();
                                    edVar2.e();
                                    return ldVarE.h();
                                } catch (bd e10) {
                                    throw new gc(fc.f7977f, e10);
                                } catch (jd e11) {
                                    throw new gc(fc.C, e11);
                                }
                            } catch (uc e12) {
                                e = e12;
                                throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e);
                            } catch (vc e13) {
                                e = e13;
                                throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e);
                            }
                        } catch (vc e14) {
                            throw new gc(fc.f7976e, e14);
                        }
                    } catch (vc e15) {
                        throw new dc(qc.a("BkCyvAwRMTm/WV6IwjgYPC5Y7R/NUsZm"), (Throwable) e15);
                    }
                } catch (vc e16) {
                    throw new dc(qc.a("BkCyvAwRMTm/WV6IwjgYPC5Y7R/NUsZm"), (Throwable) e16);
                }
            } catch (uc e17) {
                e = e17;
                throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e);
            } catch (vc e18) {
                e = e18;
                throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e);
            }
        } catch (cd e19) {
            throw new gc(fc.f7974c, e19);
        } catch (zc e20) {
            throw new gc(fc.f7975d, e20);
        }
    }

    public String toString() {
        switch (this.f346a) {
            case 8:
                return ((oj.a) this.f348c).toString();
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.gms.internal.ads.vr0
    public Object zza(Object obj) {
        long j;
        zq0 zq0Var = (zq0) this.f348c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        if (this.f347b) {
            ((Context) zq0Var.f15752b).deleteDatabase("OfflineUpload.db");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = sQLiteDatabase.query("offline_signal_contents", new String[]{"serialized_proto_data"}, null, null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                arrayList.add(xj.O(cursorQuery.getBlob(cursorQuery.getColumnIndexOrThrow("serialized_proto_data"))));
            } catch (qp1 e10) {
                int i4 = z7.z.f37050b;
                a8.m.c("Unable to deserialize proto from offline signals database:");
                a8.m.c(e10.getMessage());
            }
        }
        cursorQuery.close();
        Context context = (Context) zq0Var.f15752b;
        yj yjVarZ = ak.z();
        String packageName = context.getPackageName();
        yjVarZ.c();
        ((ak) yjVarZ.f6964b).E(packageName);
        String str = Build.MODEL;
        yjVarZ.c();
        ((ak) yjVarZ.f6964b).F();
        int iZ = yv0.z(sQLiteDatabase, 0);
        yjVarZ.c();
        ((ak) yjVarZ.f6964b).B(iZ);
        yjVarZ.c();
        ((ak) yjVarZ.f6964b).A(arrayList);
        int iZ2 = yv0.z(sQLiteDatabase, 1);
        yjVarZ.c();
        ((ak) yjVarZ.f6964b).C(iZ2);
        int iZ3 = yv0.z(sQLiteDatabase, 3);
        yjVarZ.c();
        ((ak) yjVarZ.f6964b).H(iZ3);
        u7.k.C.f33316k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        yjVarZ.c();
        ((ak) yjVarZ.f6964b).D(jCurrentTimeMillis);
        Cursor cursorK = yv0.K(sQLiteDatabase, 2);
        if (cursorK.getCount() > 0) {
            cursorK.moveToNext();
            j = cursorK.getLong(cursorK.getColumnIndexOrThrow("value"));
        } else {
            j = 0;
        }
        cursorK.close();
        yjVarZ.c();
        ((ak) yjVarZ.f6964b).G(j);
        ak akVar = (ak) yjVarZ.e();
        int size = arrayList.size();
        long jM = 0;
        for (int i10 = 0; i10 < size; i10++) {
            xj xjVar = (xj) arrayList.get(i10);
            if (xjVar.N() == 2 && xjVar.M() > jM) {
                jM = xjVar.M();
            }
        }
        if (jM != 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("value", Long.valueOf(jM));
            sQLiteDatabase.update("offline_signal_statistics", contentValues, "statistic_name = 'last_successful_request_time'", null);
        }
        pj pjVar = (pj) zq0Var.f15753c;
        synchronized (pjVar) {
            if (pjVar.f11665c) {
                try {
                    ll llVar = pjVar.f11664b;
                    llVar.c();
                    ((ml) llVar.f6964b).H(akVar);
                } catch (NullPointerException e11) {
                    u7.k.C.f33314h.d("AdMobClearcutLogger.modify", e11);
                }
            }
            a8.a aVar = (a8.a) zq0Var.f15754d;
            gk gkVarA = hk.A();
            int i11 = aVar.f275b;
            gkVarA.c();
            ((hk) gkVarA.f6964b).B(i11);
            int i12 = aVar.f276c;
            gkVarA.c();
            ((hk) gkVarA.f6964b).C(i12);
            int i13 = true != aVar.f277d ? 2 : 0;
            gkVarA.c();
            ((hk) gkVarA.f6964b).z(i13);
            hk hkVar = (hk) gkVarA.e();
            synchronized (pjVar) {
                if (pjVar.f11665c) {
                    try {
                        ll llVar2 = pjVar.f11664b;
                        il ilVar = (il) ((ml) llVar2.f6964b).z().q();
                        ilVar.c();
                        ((jl) ilVar.f6964b).B(hkVar);
                        llVar2.c();
                        ((ml) llVar2.f6964b).F((jl) ilVar.e());
                    } catch (NullPointerException e12) {
                        u7.k.C.f33314h.d("AdMobClearcutLogger.modify", e12);
                    }
                }
            }
        }
        pjVar.b(10004);
        sQLiteDatabase.delete("offline_signal_contents", null, null);
        yv0.M(sQLiteDatabase, "failed_requests");
        yv0.M(sQLiteDatabase, "total_requests");
        yv0.M(sQLiteDatabase, "completed_requests");
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x007f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:32:0x008a  */
    /* JADX WARN: Code duplicated, block: B:33:0x008d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0095  */
    /* JADX WARN: Code duplicated, block: B:36:0x0098  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:49:0x0101  */
    /* JADX WARN: Code duplicated, block: B:50:0x0103  */
    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
        List listUnmodifiableList;
        List listAsList;
        ArrayList arrayList;
        Iterator it;
        tj tjVarZ;
        int i4;
        int i10;
        int i11;
        cl clVar;
        fi0 fi0Var = (fi0) this.f348c;
        Bundle bundle = (Bundle) obj;
        if (((b0) fi0Var.f12057b).t()) {
            return;
        }
        Object obj2 = bundle.get("ad_types");
        if (!(obj2 instanceof List)) {
            if (obj2 instanceof String[]) {
                listAsList = Arrays.asList((String[]) obj2);
            } else {
                listUnmodifiableList = Collections.EMPTY_LIST;
            }
            arrayList = new ArrayList();
            it = listUnmodifiableList.iterator();
            while (it.hasNext()) {
                switch ((String) it.next()) {
                    case "banner":
                        clVar = cl.BANNER;
                        break;
                    case "native":
                        clVar = cl.NATIVE_APP_INSTALL;
                        break;
                    case "rewarded":
                        clVar = cl.REWARD_BASED_VIDEO_AD;
                        break;
                    case "interstitial":
                        clVar = cl.INTERSTITIAL;
                        break;
                    default:
                        clVar = cl.AD_FORMAT_TYPE_UNSPECIFIED;
                        break;
                }
                arrayList.add(clVar);
            }
            zj zjVar = (zj) fi0.f8015i.get(tt.c(tt.c(bundle, "device"), "network").getInt("active_network_state", -1), zj.UNSPECIFIED);
            tjVarZ = uj.z();
            i4 = bundle.getInt("cnt", -2);
            i10 = bundle.getInt("gnt", 0);
            i11 = 2;
            if (i4 == -1) {
                fi0Var.f8020h = 2;
            } else {
                fi0Var.f8020h = 1;
                if (i4 != 0) {
                    tjVarZ.c();
                    ((uj) tjVarZ.f6964b).A(2);
                } else if (i4 != 1) {
                    tjVarZ.c();
                    ((uj) tjVarZ.f6964b).A(1);
                } else {
                    tjVarZ.c();
                    ((uj) tjVarZ.f6964b).A(3);
                }
                switch (i10) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        i11 = 3;
                        break;
                    case 13:
                        i11 = 4;
                        break;
                    default:
                        i11 = 1;
                        break;
                }
                tjVarZ.c();
                ((uj) tjVarZ.f6964b).B(i11);
            }
            ((bc0) fi0Var.f12058c).n(new hx0(this, this.f347b, arrayList, (uj) tjVarZ.e(), zjVar));
        }
        listAsList = (List) obj2;
        ArrayList arrayList2 = new ArrayList(listAsList.size());
        for (Object obj3 : listAsList) {
            if (obj3 instanceof String) {
                arrayList2.add((String) obj3);
            }
        }
        listUnmodifiableList = Collections.unmodifiableList(arrayList2);
        arrayList = new ArrayList();
        it = listUnmodifiableList.iterator();
        while (it.hasNext()) {
            switch ((String) it.next()) {
                case -1396342996:
                    if (!r2.equals("banner")) {
                        clVar = cl.BANNER;
                    } else {
                        clVar = cl.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                case -1052618729:
                    if (!r2.equals("native")) {
                        clVar = cl.NATIVE_APP_INSTALL;
                    } else {
                        clVar = cl.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                case -239580146:
                    if (!r2.equals("rewarded")) {
                        clVar = cl.REWARD_BASED_VIDEO_AD;
                    } else {
                        clVar = cl.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                case 604727084:
                    if (!r2.equals("interstitial")) {
                        clVar = cl.INTERSTITIAL;
                    } else {
                        clVar = cl.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                default:
                    clVar = cl.AD_FORMAT_TYPE_UNSPECIFIED;
                    break;
            }
            arrayList.add(clVar);
        }
        zj zjVar2 = (zj) fi0.f8015i.get(tt.c(tt.c(bundle, "device"), "network").getInt("active_network_state", -1), zj.UNSPECIFIED);
        tjVarZ = uj.z();
        i4 = bundle.getInt("cnt", -2);
        i10 = bundle.getInt("gnt", 0);
        i11 = 2;
        if (i4 == -1) {
            fi0Var.f8020h = 2;
        } else {
            fi0Var.f8020h = 1;
            if (i4 != 0) {
                tjVarZ.c();
                ((uj) tjVarZ.f6964b).A(2);
            } else if (i4 != 1) {
                tjVarZ.c();
                ((uj) tjVarZ.f6964b).A(1);
            } else {
                tjVarZ.c();
                ((uj) tjVarZ.f6964b).A(3);
            }
            switch (i10) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    i11 = 3;
                    break;
                case 13:
                    i11 = 4;
                    break;
                default:
                    i11 = 1;
                    break;
            }
            tjVarZ.c();
            ((uj) tjVarZ.f6964b).B(i11);
        }
        ((bc0) fi0Var.f12058c).n(new hx0(this, this.f347b, arrayList, (uj) tjVarZ.e(), zjVar2));
    }

    public /* synthetic */ g(int i4, Object obj, boolean z2) {
        this.f346a = i4;
        this.f347b = z2;
        this.f348c = obj;
    }

    public /* synthetic */ g(int i4, boolean z2) {
        this.f346a = i4;
    }

    public /* synthetic */ g(v61 v61Var, boolean z2) {
        this.f346a = 4;
        this.f347b = z2;
        this.f348c = v61Var;
    }

    public /* synthetic */ g(Object obj, int i4) {
        this.f346a = i4;
        this.f348c = obj;
        this.f347b = true;
    }

    public g(r8.d dVar, oj.a aVar) {
        this.f346a = 8;
        this.f347b = false;
        this.f348c = aVar;
    }

    public void d() {
    }

    public void e() {
    }
}
