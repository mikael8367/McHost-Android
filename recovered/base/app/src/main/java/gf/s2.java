package gf;

import android.content.Context;
import android.content.Intent;
import cf.n5;
import com.fatfrog.mchost.R;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s2 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f22751b;

    public /* synthetic */ s2(l2 l2Var, int i4) {
        this.f22750a = i4;
        this.f22751b = l2Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x009b  */
    @Override // kg.a
    public final Object invoke() {
        String str;
        String str2;
        Object objI;
        Object objI2;
        switch (this.f22750a) {
            case 0:
                l2 l2Var = this.f22751b;
                if (!((Boolean) l2Var.C0.getValue()).booleanValue()) {
                    xg.h1 h1Var = l2Var.E0;
                    Boolean bool = Boolean.FALSE;
                    h1Var.getClass();
                    h1Var.k(null, bool);
                    xg.h1 h1Var2 = l2Var.G0;
                    h1Var2.getClass();
                    h1Var2.k(null, "");
                    l2Var.f22574g.f30982b = null;
                    l2Var.T0 = null;
                }
                return vf.r.f34459a;
            case 1:
                xg.h1 h1Var3 = this.f22751b.f22625y0;
                Boolean bool2 = Boolean.FALSE;
                h1Var3.getClass();
                h1Var3.k(null, bool2);
                break;
            case 2:
                this.f22751b.R();
                break;
            case 3:
                this.f22751b.W0.j(null);
                break;
            case 4:
                this.f22751b.Y0.j(null);
                break;
            case 5:
                this.f22751b.H1.j(null);
                break;
            case 6:
                this.f22751b.t();
                break;
            case 7:
                this.f22751b.f22570e1.j(null);
                break;
            case 8:
                xg.h1 h1Var4 = this.f22751b.f22625y0;
                Boolean bool3 = Boolean.FALSE;
                h1Var4.getClass();
                h1Var4.k(null, bool3);
                break;
            case 9:
                l2 l2Var2 = this.f22751b;
                xg.h1 h1Var5 = l2Var2.f22596o0;
                Boolean bool4 = Boolean.FALSE;
                h1Var5.getClass();
                h1Var5.k(null, bool4);
                if (!((Boolean) l2Var2.O0.getValue()).booleanValue()) {
                    l2Var2.U0 = null;
                }
                return vf.r.f34459a;
            case 10:
                l2 l2Var3 = this.f22751b;
                xe.g gVar = (xe.g) l2Var3.f22570e1.getValue();
                if (gVar != null) {
                    ug.e0.D(androidx.lifecycle.t0.j(l2Var3), null, null, new m1(gVar, l2Var3, null, 0), 3);
                }
                return vf.r.f34459a;
            case 11:
                this.f22751b.f22602q0.j(null);
                break;
            case 12:
                this.f22751b.f22584k0.j(null);
                break;
            case 13:
                this.f22751b.f22590m0.j(null);
                break;
            case 14:
                this.f22751b.s();
                break;
            case 15:
                this.f22751b.f22570e1.j(null);
                break;
            case 16:
                this.f22751b.u();
                break;
            case 17:
                xg.h1 h1Var6 = this.f22751b.f22596o0;
                Boolean bool5 = Boolean.TRUE;
                h1Var6.getClass();
                h1Var6.k(null, bool5);
                break;
            case 18:
                this.f22751b.s();
                break;
            case 19:
                this.f22751b.u();
                break;
            case 20:
                this.f22751b.H1.j(null);
                break;
            case 21:
                this.f22751b.t();
                break;
            case 22:
                this.f22751b.R();
                break;
            case 23:
                l2 l2Var4 = this.f22751b;
                l2Var4.getClass();
                ug.e0.D(androidx.lifecycle.t0.j(l2Var4), null, null, new m1(l2Var4, (ag.c) null, 2), 3);
                break;
            case 24:
                this.f22751b.t();
                break;
            case 25:
                l2 l2Var5 = this.f22751b;
                List list = (List) l2Var5.G.getValue();
                if (!list.isEmpty()) {
                    String strS0 = wf.m.s0(list, "\n", null, null, new w0(new SimpleDateFormat("HH:mm:ss", Locale.getDefault()), 0), 30);
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI2 = context.getString(R.string.t_54dd3b9b2e);
                        } catch (Throwable th2) {
                            objI2 = n5.i(th2);
                        }
                        if (objI2 instanceof vf.h) {
                            objI2 = null;
                        }
                        str = (String) objI2;
                        if (str == null) {
                            str = "McHost Console Logs";
                        }
                    } else {
                        str = "McHost Console Logs";
                    }
                    intent.putExtra("android.intent.extra.SUBJECT", str);
                    intent.putExtra("android.intent.extra.TEXT", strS0);
                    intent.addFlags(268435456);
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI = context2.getString(R.string.t_873b238438);
                        } catch (Throwable th3) {
                            objI = n5.i(th3);
                        }
                        str2 = (String) (objI instanceof vf.h ? null : objI);
                        if (str2 == null) {
                            str2 = "Share logs";
                        }
                    } else {
                        str2 = "Share logs";
                    }
                    Intent intentCreateChooser = Intent.createChooser(intent, str2);
                    intentCreateChooser.addFlags(268435456);
                    l2Var5.f22556a.startActivity(intentCreateChooser);
                    break;
                }
                return vf.r.f34459a;
            case 26:
                this.f22751b.R();
                break;
            case 27:
                this.f22751b.f0(false);
                break;
            default:
                this.f22751b.f0(true);
                break;
        }
        return vf.r.f34459a;
    }
}
