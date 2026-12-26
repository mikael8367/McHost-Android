package af;

import android.content.Context;
import cf.n5;
import cf.nj;
import cf.th;
import cf.x5;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f405a;

    public /* synthetic */ a(int i4) {
        this.f405a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    private final Object b(Object obj, Object obj2) {
        String str;
        Object objI;
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.t_a2c27c5dfa);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Invite code or link";
                }
            } else {
                str = "Invite code or link";
            }
            a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    private final Object c(Object obj, Object obj2) {
        String str;
        Object objI;
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.hr_leave_text);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "The server disappears from your list and you stop getting its notices. You need a new invitation to add it again.";
                }
            } else {
                str = "The server disappears from your list and you stop getting its notices. You need a new invitation to add it again.";
            }
            a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003b  */
    private final Object d(Object obj, Object obj2) {
        String str;
        Object objI;
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            h1.f fVarI = nj.i();
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.t_d7c95b6f1d);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Copy server address";
                }
            } else {
                str = "Copy server address";
            }
            of.f0.g(fVarI, str, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 20), of.k.f28737o, oVar, 3456, 0);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    private final Object e(Object obj, Object obj2) {
        String str;
        Object objI;
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.hr_add);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Add a friend's server";
                }
            } else {
                str = "Add a friend's server";
            }
            a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
        }
        return vf.r.f34459a;
    }

    private final Object h(Object obj, Object obj2) {
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            h1.f fVarB = cf.g1.f3741c;
            if (fVarB == null) {
                h1.e eVar = new h1.e("Filled.NotificationsActive", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i4 = h1.i0.f23008a;
                d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                h1.g gVar = new h1.g(0);
                gVar.j(7.58f, 4.08f);
                gVar.h(6.15f, 2.65f);
                gVar.d(3.75f, 4.48f, 2.17f, 7.3f, 2.03f, 10.5f);
                gVar.g(2.0f);
                gVar.e(0.15f, -2.65f, 1.51f, -4.97f, 3.55f, -6.42f);
                gVar.c();
                gVar.j(19.97f, 10.5f);
                gVar.g(2.0f);
                gVar.e(-0.15f, -3.2f, -1.73f, -6.02f, -4.12f, -7.85f);
                gVar.i(-1.42f, 1.43f);
                gVar.e(2.02f, 1.45f, 3.39f, 3.77f, 3.54f, 6.42f);
                gVar.c();
                gVar.j(18.0f, 11.0f);
                gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.07f, -1.64f, -5.64f, -4.5f, -6.32f);
                gVar.h(13.5f, 4.0f);
                gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
                gVar.l(-1.5f, 0.67f, -1.5f, 1.5f);
                gVar.o(0.68f);
                gVar.d(7.63f, 5.36f, 6.0f, 7.92f, 6.0f, 11.0f);
                gVar.o(5.0f);
                gVar.i(-2.0f, 2.0f);
                gVar.o(1.0f);
                gVar.g(16.0f);
                gVar.o(-1.0f);
                gVar.i(-2.0f, -2.0f);
                gVar.o(-5.0f);
                gVar.c();
                gVar.j(12.0f, 22.0f);
                gVar.e(0.14f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.27f, -0.01f, 0.4f, -0.04f);
                gVar.e(0.65f, -0.14f, 1.18f, -0.58f, 1.44f, -1.18f);
                gVar.e(0.1f, -0.24f, 0.15f, -0.5f, 0.15f, -0.78f);
                gVar.g(-4.0f);
                gVar.e(0.01f, 1.1f, 0.9f, 2.0f, 2.01f, 2.0f);
                gVar.c();
                h1.e.a(eVar, gVar.f22978a, o0Var);
                fVarB = eVar.b();
                cf.g1.f3741c = fVarB;
            }
            of.f0.g(fVarB, null, null, of.k.f28729f, oVar, 3120, 4);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    private final Object i(Object obj, Object obj2) {
        String str;
        Object objI;
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.hr_ask_title);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Know when you can play?";
                }
            } else {
                str = "Know when you can play?";
            }
            a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:129:0x020c  */
    /* JADX WARN: Code duplicated, block: B:154:0x026a  */
    /* JADX WARN: Code duplicated, block: B:196:0x0341  */
    /* JADX WARN: Code duplicated, block: B:252:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:286:0x062c  */
    /* JADX WARN: Code duplicated, block: B:311:0x068f  */
    /* JADX WARN: Code duplicated, block: B:336:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:365:0x0840  */
    /* JADX WARN: Code duplicated, block: B:394:0x099e  */
    /* JADX WARN: Code duplicated, block: B:423:0x0ab2  */
    /* JADX WARN: Code duplicated, block: B:447:0x0afc  */
    /* JADX WARN: Code duplicated, block: B:472:0x0b43  */
    /* JADX WARN: Code duplicated, block: B:497:0x0ba2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00dd  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        String str;
        Object objI;
        String str2;
        Object objI2;
        Object objI3;
        String str3;
        String str4;
        Object objI4;
        String str5;
        Object objI5;
        String str6;
        Object objI6;
        String str7;
        Object objI7;
        String str8;
        Object objI8;
        String str9;
        Object objI9;
        String str10;
        Object objI10;
        Object objI11;
        String str11;
        String str12;
        Object objI12;
        String str13;
        Object objI13;
        String str14;
        Object objI14;
        ag.b bVar;
        String str15;
        Object objI15;
        String str16;
        Object objI16;
        switch (this.f405a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar.E()) {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_e7d721bc9a);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        str = (String) (objI instanceof vf.h ? null : objI);
                        if (str == null) {
                            str = "Terrain";
                        }
                    } else {
                        str = "Terrain";
                    }
                    a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                    break;
                } else {
                    oVar.Q();
                }
                return vf.r.f34459a;
            case 1:
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar2.E()) {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI2 = context2.getString(R.string.t_8fcfb37b35);
                        } catch (Throwable th3) {
                            objI2 = n5.i(th3);
                        }
                        str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str2 == null) {
                            str2 = "Biomes";
                        }
                    } else {
                        str2 = "Biomes";
                    }
                    a7.b(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                    break;
                } else {
                    oVar2.Q();
                }
                return vf.r.f34459a;
            case 2:
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar3.E()) {
                    h1.f fVarG = a.a.g();
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI3 = context3.getString(R.string.t_8bd3ae8d4f);
                        } catch (Throwable th4) {
                            objI3 = n5.i(th4);
                        }
                        String str17 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str17 == null) {
                            str3 = "Find coordinates";
                        } else {
                            str3 = str17;
                        }
                    } else {
                        str3 = "Find coordinates";
                    }
                    of.f0.g(fVarG, str3, null, 0L, oVar3, 0, 12);
                    break;
                } else {
                    oVar3.Q();
                }
                return vf.r.f34459a;
            case 3:
                l0.o oVar4 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar4.E()) {
                    h1.f fVarB = cf.e1.f3558a;
                    if (fVarB == null) {
                        h1.e eVar = new h1.e("Filled.Bookmarks", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i4 = h1.i0.f23008a;
                        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                        h1.g gVar = new h1.g(0);
                        gVar.j(19.0f, 18.0f);
                        gVar.i(2.0f, 1.0f);
                        gVar.n(3.0f);
                        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        gVar.f(8.99f);
                        gVar.d(7.89f, 1.0f, 7.0f, 1.9f, 7.0f, 3.0f);
                        gVar.g(10.0f);
                        gVar.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, 0.9f, 2.0f, 2.0f);
                        gVar.o(13.0f);
                        gVar.c();
                        gVar.j(15.0f, 5.0f);
                        gVar.f(5.0f);
                        gVar.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, 0.9f, -2.0f, 2.0f);
                        gVar.o(16.0f);
                        gVar.i(7.0f, -3.0f);
                        gVar.i(7.0f, 3.0f);
                        gVar.n(7.0f);
                        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        gVar.c();
                        h1.e.a(eVar, gVar.f22978a, o0Var);
                        fVarB = eVar.b();
                        cf.e1.f3558a = fVarB;
                    }
                    h1.f fVar = fVarB;
                    Context context4 = qf.c.f30553c;
                    if (context4 != null) {
                        try {
                            objI4 = context4.getString(R.string.t_364519ea99);
                        } catch (Throwable th5) {
                            objI4 = n5.i(th5);
                        }
                        str4 = (String) (objI4 instanceof vf.h ? null : objI4);
                        if (str4 == null) {
                            str4 = "Saved places";
                        }
                    } else {
                        str4 = "Saved places";
                    }
                    of.f0.g(fVar, str4, null, 0L, oVar4, 0, 12);
                    break;
                } else {
                    oVar4.Q();
                }
                return vf.r.f34459a;
            case 4:
                l0.o oVar5 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar5.E()) {
                    h1.f fVarB2 = we.c.f34984b;
                    if (fVarB2 == null) {
                        h1.e eVar2 = new h1.e("Filled.AddLocationAlt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i10 = h1.i0.f23008a;
                        d1.o0 o0Var2 = new d1.o0(d1.u.f19344b);
                        h1.g gVar2 = new h1.g(0);
                        gVar2.j(20.0f, 1.0f);
                        gVar2.o(3.0f);
                        gVar2.g(3.0f);
                        gVar2.o(2.0f);
                        gVar2.g(-3.0f);
                        gVar2.o(3.0f);
                        gVar2.g(-2.0f);
                        gVar2.h(18.0f, 6.0f);
                        gVar2.g(-3.0f);
                        gVar2.h(15.0f, 4.0f);
                        gVar2.g(3.0f);
                        gVar2.h(18.0f, 1.0f);
                        gVar2.g(2.0f);
                        gVar2.c();
                        gVar2.j(12.0f, 13.0f);
                        gVar2.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
                        gVar2.l(-0.9f, -2.0f, -2.0f, -2.0f);
                        gVar2.l(-2.0f, 0.9f, -2.0f, 2.0f);
                        gVar2.l(0.9f, 2.0f, 2.0f, 2.0f);
                        gVar2.c();
                        gVar2.j(14.0f, 3.25f);
                        gVar2.h(14.0f, 7.0f);
                        gVar2.g(3.0f);
                        gVar2.o(3.0f);
                        gVar2.g(2.92f);
                        gVar2.e(0.05f, 0.39f, 0.08f, 0.79f, 0.08f, 1.2f);
                        gVar2.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.32f, -2.67f, 7.25f, -8.0f, 11.8f);
                        gVar2.e(-5.33f, -4.55f, -8.0f, -8.48f, -8.0f, -11.8f);
                        gVar2.d(4.0f, 6.22f, 7.8f, 3.0f, 12.0f, 3.0f);
                        gVar2.e(0.68f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.35f, 0.08f, 2.0f, 0.25f);
                        gVar2.c();
                        h1.e.a(eVar2, gVar2.f22978a, o0Var2);
                        fVarB2 = eVar2.b();
                        we.c.f34984b = fVarB2;
                    }
                    h1.f fVar2 = fVarB2;
                    Context context5 = qf.c.f30553c;
                    if (context5 != null) {
                        try {
                            objI5 = context5.getString(R.string.t_2104405246);
                        } catch (Throwable th6) {
                            objI5 = n5.i(th6);
                        }
                        str5 = (String) (objI5 instanceof vf.h ? null : objI5);
                        if (str5 == null) {
                            str5 = "Mark map center";
                        }
                    } else {
                        str5 = "Mark map center";
                    }
                    of.f0.g(fVar2, str5, null, 0L, oVar5, 0, 12);
                    break;
                } else {
                    oVar5.Q();
                }
                return vf.r.f34459a;
            case 5:
                l0.o oVar6 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar6.E()) {
                    h1.f fVarB3 = cf.e1.f3560c;
                    if (fVarB3 == null) {
                        h1.e eVar3 = new h1.e("Filled.MyLocation", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i11 = h1.i0.f23008a;
                        d1.o0 o0Var3 = new d1.o0(d1.u.f19344b);
                        h1.g gVarG = com.google.android.recaptcha.internal.a.g(12.0f, 8.0f);
                        gVarG.e(-2.21f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -4.0f, 1.79f, -4.0f, 4.0f);
                        gVarG.l(1.79f, 4.0f, 4.0f, 4.0f);
                        gVarG.l(4.0f, -1.79f, 4.0f, -4.0f);
                        gVarG.l(-1.79f, -4.0f, -4.0f, -4.0f);
                        gVarG.c();
                        gVarG.j(20.94f, 11.0f);
                        gVarG.e(-0.46f, -4.17f, -3.77f, -7.48f, -7.94f, -7.94f);
                        gVarG.h(13.0f, 1.0f);
                        gVarG.g(-2.0f);
                        gVarG.o(2.06f);
                        gVarG.d(6.83f, 3.52f, 3.52f, 6.83f, 3.06f, 11.0f);
                        gVarG.h(1.0f, 11.0f);
                        gVarG.o(2.0f);
                        gVarG.g(2.06f);
                        gVarG.e(0.46f, 4.17f, 3.77f, 7.48f, 7.94f, 7.94f);
                        gVarG.h(11.0f, 23.0f);
                        gVarG.g(2.0f);
                        gVarG.o(-2.06f);
                        gVarG.e(4.17f, -0.46f, 7.48f, -3.77f, 7.94f, -7.94f);
                        gVarG.h(23.0f, 13.0f);
                        gVarG.o(-2.0f);
                        gVarG.g(-2.06f);
                        gVarG.c();
                        gVarG.j(12.0f, 19.0f);
                        gVarG.e(-3.87f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -7.0f, -3.13f, -7.0f, -7.0f);
                        gVarG.l(3.13f, -7.0f, 7.0f, -7.0f);
                        gVarG.l(7.0f, 3.13f, 7.0f, 7.0f);
                        gVarG.l(-3.13f, 7.0f, -7.0f, 7.0f);
                        gVarG.c();
                        h1.e.a(eVar3, gVarG.f22978a, o0Var3);
                        fVarB3 = eVar3.b();
                        cf.e1.f3560c = fVarB3;
                    }
                    h1.f fVar3 = fVarB3;
                    Context context6 = qf.c.f30553c;
                    if (context6 != null) {
                        try {
                            objI6 = context6.getString(R.string.t_326ad8c410);
                        } catch (Throwable th7) {
                            objI6 = n5.i(th7);
                        }
                        str6 = (String) (objI6 instanceof vf.h ? null : objI6);
                        if (str6 == null) {
                            str6 = "Center on spawn";
                        }
                    } else {
                        str6 = "Center on spawn";
                    }
                    of.f0.g(fVar3, str6, null, 0L, oVar6, 0, 12);
                    break;
                } else {
                    oVar6.Q();
                }
                return vf.r.f34459a;
            case 6:
                l0.o oVar7 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar7.E()) {
                    h1.f fVarF = androidx.datastore.preferences.protobuf.l1.f();
                    Context context7 = qf.c.f30553c;
                    if (context7 != null) {
                        try {
                            objI7 = context7.getString(R.string.t_4fc05f2763);
                        } catch (Throwable th8) {
                            objI7 = n5.i(th8);
                        }
                        str7 = (String) (objI7 instanceof vf.h ? null : objI7);
                        if (str7 == null) {
                            str7 = "Zoom in";
                        }
                    } else {
                        str7 = "Zoom in";
                    }
                    of.f0.g(fVarF, str7, null, 0L, oVar7, 0, 12);
                    break;
                } else {
                    oVar7.Q();
                }
                return vf.r.f34459a;
            case 7:
                l0.o oVar8 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar8.E()) {
                    h1.f fVarG2 = kb.a2.g();
                    Context context8 = qf.c.f30553c;
                    if (context8 != null) {
                        try {
                            objI8 = context8.getString(R.string.t_a4ae4b24a1);
                        } catch (Throwable th9) {
                            objI8 = n5.i(th9);
                        }
                        str8 = (String) (objI8 instanceof vf.h ? null : objI8);
                        if (str8 == null) {
                            str8 = "Zoom out";
                        }
                    } else {
                        str8 = "Zoom out";
                    }
                    of.f0.g(fVarG2, str8, null, 0L, oVar8, 0, 12);
                    break;
                } else {
                    oVar8.Q();
                }
                return vf.r.f34459a;
            case 8:
                l0.o oVar9 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar9.E()) {
                    Context context9 = qf.c.f30553c;
                    if (context9 != null) {
                        try {
                            objI9 = context9.getString(R.string.t_7d7388a1d5);
                        } catch (Throwable th10) {
                            objI9 = n5.i(th10);
                        }
                        str9 = (String) (objI9 instanceof vf.h ? null : objI9);
                        if (str9 == null) {
                            str9 = "Find a place";
                        }
                    } else {
                        str9 = "Find a place";
                    }
                    a7.b(str9, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar9, 0, 0, 131070);
                    break;
                } else {
                    oVar9.Q();
                }
                return vf.r.f34459a;
            case 9:
                l0.o oVar10 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar10.E()) {
                    oVar10.Q();
                } else {
                    of.f0.g(a.a.g(), null, null, 0L, oVar10, 48, 12);
                }
                return vf.r.f34459a;
            case 10:
                l0.o oVar11 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar11.E()) {
                    Context context10 = qf.c.f30553c;
                    if (context10 != null) {
                        try {
                            objI10 = context10.getString(R.string.t_6a72085653);
                        } catch (Throwable th11) {
                            objI10 = n5.i(th11);
                        }
                        str10 = (String) (objI10 instanceof vf.h ? null : objI10);
                        if (str10 == null) {
                            str10 = "All";
                        }
                    } else {
                        str10 = "All";
                    }
                    a7.b(str10, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar11, 0, 0, 131070);
                    break;
                } else {
                    oVar11.Q();
                }
                return vf.r.f34459a;
            case 11:
                l0.o oVar12 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar12.E()) {
                    oVar12.Q();
                } else {
                    of.f0.g(x5.j(), null, null, of.k.f28729f, oVar12, 3120, 4);
                }
                return vf.r.f34459a;
            case 12:
                l0.o oVar13 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar13.E()) {
                    oVar13.Q();
                } else {
                    j.b(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, oVar13, 0, 3);
                }
                return vf.r.f34459a;
            case 13:
                l0.o oVar14 = (l0.o) obj;
                if ((3 & ((Integer) obj2).intValue()) == 2 && oVar14.E()) {
                    oVar14.Q();
                } else {
                    h1.f fVarB4 = th.f4947d;
                    if (fVarB4 == null) {
                        h1.e eVar4 = new h1.e("Filled.TravelExplore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i12 = h1.i0.f23008a;
                        d1.o0 o0Var4 = new d1.o0(d1.u.f19344b);
                        h1.g gVarG2 = com.google.android.recaptcha.internal.a.g(19.3f, 16.9f);
                        gVarG2.e(0.4f, -0.7f, 0.7f, -1.5f, 0.7f, -2.4f);
                        gVarG2.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.5f, -2.0f, -4.5f, -4.5f, -4.5f);
                        gVarG2.k(11.0f, 12.0f, 11.0f, 14.5f);
                        gVarG2.l(2.0f, 4.5f, 4.5f, 4.5f);
                        gVarG2.e(0.9f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.7f, -0.3f, 2.4f, -0.7f);
                        gVarG2.i(3.2f, 3.2f);
                        gVarG2.i(1.4f, -1.4f);
                        gVarG2.h(19.3f, 16.9f);
                        gVarG2.c();
                        gVarG2.j(15.5f, 17.0f);
                        gVarG2.e(-1.4f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.5f, -1.1f, -2.5f, -2.5f);
                        gVarG2.l(1.1f, -2.5f, 2.5f, -2.5f);
                        gVarG2.l(2.5f, 1.1f, 2.5f, 2.5f);
                        gVarG2.k(16.9f, 17.0f, 15.5f, 17.0f);
                        gVarG2.c();
                        gVarG2.j(12.0f, 20.0f);
                        gVarG2.o(2.0f);
                        gVarG2.d(6.48f, 22.0f, 2.0f, 17.52f, 2.0f, 12.0f);
                        gVarG2.d(2.0f, 6.48f, 6.48f, 2.0f, 12.0f, 2.0f);
                        gVarG2.e(4.84f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8.87f, 3.44f, 9.8f, 8.0f);
                        gVarG2.g(-2.07f);
                        gVarG2.e(-0.64f, -2.46f, -2.4f, -4.47f, -4.73f, -5.41f);
                        gVarG2.n(5.0f);
                        gVarG2.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
                        gVarG2.g(-2.0f);
                        gVarG2.o(2.0f);
                        gVarG2.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                        gVarG2.f(8.0f);
                        gVarG2.o(2.0f);
                        gVarG2.g(2.0f);
                        gVarG2.o(3.0f);
                        gVarG2.f(9.0f);
                        gVarG2.i(-4.79f, -4.79f);
                        gVarG2.d(4.08f, 10.79f, 4.0f, 11.38f, 4.0f, 12.0f);
                        gVarG2.d(4.0f, 16.41f, 7.59f, 20.0f, 12.0f, 20.0f);
                        gVarG2.c();
                        h1.e.a(eVar4, gVarG2.f22978a, o0Var4);
                        fVarB4 = eVar4.b();
                        th.f4947d = fVarB4;
                    }
                    of.f0.g(fVarB4, null, null, of.k.f28729f, oVar14, 3120, 4);
                }
                return vf.r.f34459a;
            case 14:
                l0.o oVar15 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar15.E()) {
                    Context context11 = qf.c.f30553c;
                    if (context11 != null) {
                        try {
                            objI11 = context11.getString(R.string.t_8bd3ae8d4f);
                        } catch (Throwable th12) {
                            objI11 = n5.i(th12);
                        }
                        String str18 = (String) (objI11 instanceof vf.h ? null : objI11);
                        if (str18 == null) {
                            str11 = "Find coordinates";
                        } else {
                            str11 = str18;
                        }
                    } else {
                        str11 = "Find coordinates";
                    }
                    a7.b(str11, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar15, 0, 0, 131070);
                    break;
                } else {
                    oVar15.Q();
                }
                return vf.r.f34459a;
            case 15:
                l0.o oVar16 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar16.E()) {
                    oVar16.Q();
                } else {
                    a7.b("X", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar16, 6, 0, 131070);
                }
                return vf.r.f34459a;
            case 16:
                l0.o oVar17 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar17.E()) {
                    oVar17.Q();
                } else {
                    a7.b("Z", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar17, 6, 0, 131070);
                }
                return vf.r.f34459a;
            case 17:
                l0.o oVar18 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar18.E()) {
                    Context context12 = qf.c.f30553c;
                    if (context12 != null) {
                        try {
                            objI12 = context12.getString(R.string.t_531eee7437);
                        } catch (Throwable th13) {
                            objI12 = n5.i(th13);
                        }
                        str12 = (String) (objI12 instanceof vf.h ? null : objI12);
                        if (str12 == null) {
                            str12 = "Delete local map data?";
                        }
                    } else {
                        str12 = "Delete local map data?";
                    }
                    a7.b(str12, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar18, 0, 0, 131070);
                    break;
                } else {
                    oVar18.Q();
                }
                return vf.r.f34459a;
            case 18:
                l0.o oVar19 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar19.E()) {
                    Context context13 = qf.c.f30553c;
                    if (context13 != null) {
                        try {
                            objI13 = context13.getString(R.string.t_636d5fe830);
                        } catch (Throwable th14) {
                            objI13 = n5.i(th14);
                        }
                        str13 = (String) (objI13 instanceof vf.h ? null : objI13);
                        if (str13 == null) {
                            str13 = "This removes cached map terrain, not your Minecraft world. Loaded chunks can rebuild the map while Live Map is on.";
                        }
                    } else {
                        str13 = "This removes cached map terrain, not your Minecraft world. Loaded chunks can rebuild the map while Live Map is on.";
                    }
                    a7.b(str13, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar19, 0, 0, 131070);
                    break;
                } else {
                    oVar19.Q();
                }
                return vf.r.f34459a;
            case 19:
                l0.o oVar20 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar20.E()) {
                    Context context14 = qf.c.f30553c;
                    if (context14 != null) {
                        try {
                            objI14 = context14.getString(R.string.t_709a23220f);
                        } catch (Throwable th15) {
                            objI14 = n5.i(th15);
                        }
                        str14 = (String) (objI14 instanceof vf.h ? null : objI14);
                        if (str14 == null) {
                            str14 = "Name";
                        }
                    } else {
                        str14 = "Name";
                    }
                    a7.b(str14, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar20, 0, 0, 131070);
                    break;
                } else {
                    oVar20.Q();
                }
                return vf.r.f34459a;
            case 20:
                String acc = (String) obj;
                ag.f element = (ag.f) obj2;
                kotlin.jvm.internal.m.f(acc, "acc");
                kotlin.jvm.internal.m.f(element, "element");
                if (acc.length() == 0) {
                    return element.toString();
                }
                return acc + ", " + element;
            case 21:
                ag.h acc2 = (ag.h) obj;
                ag.f element2 = (ag.f) obj2;
                kotlin.jvm.internal.m.f(acc2, "acc");
                kotlin.jvm.internal.m.f(element2, "element");
                ag.h hVarMinusKey = acc2.minusKey(element2.getKey());
                ag.i iVar = ag.i.f965a;
                if (hVarMinusKey == iVar) {
                    return element2;
                }
                ag.d dVar = ag.d.f964a;
                ag.e eVar5 = (ag.e) hVarMinusKey.get(dVar);
                if (eVar5 == null) {
                    bVar = new ag.b(element2, hVarMinusKey);
                } else {
                    ag.h hVarMinusKey2 = hVarMinusKey.minusKey(dVar);
                    if (hVarMinusKey2 == iVar) {
                        return new ag.b(eVar5, element2);
                    }
                    bVar = new ag.b(eVar5, new ag.b(element2, hVarMinusKey2));
                }
                return bVar;
            case 22:
                l0.o oVar21 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar21.E()) {
                    Context context15 = qf.c.f30553c;
                    if (context15 != null) {
                        try {
                            objI15 = context15.getString(R.string.hr_invite_title);
                        } catch (Throwable th16) {
                            objI15 = n5.i(th16);
                        }
                        str15 = (String) (objI15 instanceof vf.h ? null : objI15);
                        if (str15 == null) {
                            str15 = "Invite players";
                        }
                    } else {
                        str15 = "Invite players";
                    }
                    a7.b(str15, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar21, 0, 0, 131070);
                    break;
                } else {
                    oVar21.Q();
                }
                return vf.r.f34459a;
            case 23:
                return c(obj, obj2);
            case 24:
                return d(obj, obj2);
            case 25:
                return e(obj, obj2);
            case 26:
                return b(obj, obj2);
            case 27:
                return h(obj, obj2);
            case 28:
                return i(obj, obj2);
            default:
                l0.o oVar22 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar22.E()) {
                    Context context16 = qf.c.f30553c;
                    if (context16 != null) {
                        try {
                            objI16 = context16.getString(R.string.hr_ask_text);
                        } catch (Throwable th17) {
                            objI16 = n5.i(th17);
                        }
                        str16 = (String) (objI16 instanceof vf.h ? null : objI16);
                        if (str16 == null) {
                            str16 = "McHost can tell you when this server is switched on – at most once in 30 minutes, nothing else. You can turn it off any time.";
                        }
                    } else {
                        str16 = "McHost can tell you when this server is switched on – at most once in 30 minutes, nothing else. You can turn it off any time.";
                    }
                    a7.b(str16, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar22, 384, 0, 131066);
                    break;
                } else {
                    oVar22.Q();
                }
                return vf.r.f34459a;
        }
    }
}
