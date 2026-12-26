package qf;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import cf.th;
import com.google.android.gms.internal.ads.r9;
import com.google.firebase.auth.FirebaseAuth;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FirebaseAuth f30981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile g9.f f30982b;

    public r0() {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        kotlin.jvm.internal.m.e(firebaseAuth, "getInstance(...)");
        this.f30981a = firebaseAuth;
    }

    public static final ic.q a(r0 r0Var) {
        String str;
        r0Var.getClass();
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        w8.z.e("microsoft.com");
        w8.z.h(firebaseAuth);
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        ra.e eVar = firebaseAuth.f18324a;
        eVar.a();
        bundle.putString("com.google.firebase.auth.KEY_API_KEY", eVar.f31528c.f31540a);
        bundle.putString("com.google.firebase.auth.KEY_PROVIDER_ID", "microsoft.com");
        bundle.putBundle("com.google.firebase.auth.KEY_PROVIDER_CUSTOM_PARAMS", bundle2);
        bundle.putString("com.google.firebase.auth.internal.CLIENT_VERSION", r9.j().k());
        synchronized (firebaseAuth.f18331h) {
            str = firebaseAuth.f18332i;
        }
        bundle.putString("com.google.firebase.auth.KEY_TENANT_ID", str);
        eVar.a();
        bundle.putString("com.google.firebase.auth.KEY_FIREBASE_APP_NAME", eVar.f31527b);
        bundle.putString("com.google.firebase.auth.KEY_CUSTOM_AUTH_DOMAIN", null);
        bundle2.putString("prompt", "select_account");
        bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(th.F("openid", "email", "profile")));
        return new ic.q(1, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    public static final j0 b(r0 r0Var, ab.d dVar) throws t5 {
        r0Var.getClass();
        if (dVar == null) {
            throw new t5(u5.I, (Exception) null, 6);
        }
        ab.z zVar = dVar.f333b;
        String str = zVar.f392f;
        if (str == null) {
            str = "";
        }
        String str2 = zVar.f387a;
        kotlin.jvm.internal.m.e(str2, "getUid(...)");
        String strP0 = dVar.f333b.f389c;
        if (strP0 == null) {
            strP0 = sg.k.P0(str, '@');
            if (sg.k.s0(strP0)) {
                strP0 = "McHost";
            }
        } else {
            if (sg.k.s0(strP0)) {
                strP0 = null;
            }
            if (strP0 == null) {
                strP0 = sg.k.P0(str, '@');
                if (sg.k.s0(strP0)) {
                    strP0 = "McHost";
                }
            }
        }
        ab.z zVar2 = dVar.f333b;
        String str3 = zVar2.f390d;
        if (!TextUtils.isEmpty(str3) && zVar2.f391e == null) {
            zVar2.f391e = Uri.parse(str3);
        }
        Uri uri = zVar2.f391e;
        String string = uri != null ? uri.toString() : null;
        return new j0(str2, strP0, str, string != null ? string : "");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, cg.c cVar) {
        m0 m0Var;
        if (cVar instanceof m0) {
            m0Var = (m0) cVar;
            int i4 = m0Var.f30820c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                m0Var.f30820c = i4 - Integer.MIN_VALUE;
            } else {
                m0Var = new m0(this, cVar);
            }
        } else {
            m0Var = new m0(this, cVar);
        }
        Object objD = m0Var.f30818a;
        Object obj = bg.a.f2840a;
        int i10 = m0Var.f30820c;
        if (i10 == 0) {
            cf.n5.y(objD);
            kg.c qVar = new b5.q(this, str, (ag.c) null, 15);
            m0Var.f30820c = 1;
            objD = d(DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, qVar, m0Var);
            if (objD == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cf.n5.y(objD);
        }
        return ((vf.i) objD).f34448a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(long j, kg.c cVar, ag.c cVar2) throws t5 {
        n0 n0Var;
        if (cVar2 instanceof n0) {
            n0Var = (n0) cVar2;
            int i4 = n0Var.f30839c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                n0Var.f30839c = i4 - Integer.MIN_VALUE;
            } else {
                n0Var = new n0(this, cVar2);
            }
        } else {
            n0Var = new n0(this, cVar2);
        }
        Object obj = n0Var.f30837a;
        bg.a aVar = bg.a.f2840a;
        int i10 = n0Var.f30839c;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cf.n5.y(obj);
                return obj;
            }
            cf.n5.y(obj);
            l0.p1 p1Var = new l0.p1(cVar, null, 1);
            n0Var.f30839c = 1;
            Object objQ = ug.e0.Q(j, p1Var, n0Var);
            return objQ == aVar ? aVar : objQ;
        } catch (t5 e10) {
            throw e10;
        } catch (ra.g e11) {
            throw new t5(u5.D, e11, 2);
        } catch (ra.i e12) {
            throw new t5(u5.C, e12, 2);
        } catch (ug.f2 e13) {
            throw new t5(u5.D, e13, 2);
        } catch (za.i e14) {
            g9.f fVar = e14.f37078c;
            if (fVar != null) {
                this.f30982b = fVar;
            }
            u5 u5VarW = t.w(e14.f37077b);
            String str = e14.f37079d;
            if (str == null) {
                str = "";
            }
            throw new t5(u5VarW, str, e14);
        } catch (za.h e15) {
            throw new t5(t.w(e15.f37077b), e15, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(cg.c cVar) {
        p0 p0Var;
        Object objI;
        if (cVar instanceof p0) {
            p0Var = (p0) cVar;
            int i4 = p0Var.f30898c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                p0Var.f30898c = i4 - Integer.MIN_VALUE;
            } else {
                p0Var = new p0(this, cVar);
            }
        } else {
            p0Var = new p0(this, cVar);
        }
        Object objQ = p0Var.f30896a;
        bg.a aVar = bg.a.f2840a;
        int i10 = p0Var.f30898c;
        try {
            if (i10 == 0) {
                cf.n5.y(objQ);
                g9.f fVar = this.f30982b;
                if (fVar == null) {
                    return Boolean.FALSE;
                }
                ag.c cVar2 = null;
                this.f30982b = null;
                ab.d dVar = this.f30981a.f18329f;
                if (dVar == null) {
                    return Boolean.FALSE;
                }
                q0 q0Var = new q0(dVar, fVar, cVar2, 0);
                p0Var.f30898c = 1;
                objQ = ug.e0.Q(DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, q0Var, p0Var);
                if (objQ == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cf.n5.y(objQ);
            }
            objI = (ab.y) objQ;
        } catch (Throwable th2) {
            objI = cf.n5.i(th2);
        }
        return Boolean.valueOf(!(objI instanceof vf.h));
    }

    public final Set f() {
        ab.d dVar = this.f30981a.f18329f;
        Iterable iterable = dVar != null ? dVar.f336e : null;
        if (iterable == null) {
            iterable = wf.t.f35060a;
        }
        ArrayList arrayList = new ArrayList(wf.n.T(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((za.t) it.next()).d());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            if (wf.l.W(new String[]{"google.com", "microsoft.com", "password"}).contains((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return wf.m.S0(arrayList2);
    }
}
