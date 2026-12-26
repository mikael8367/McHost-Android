package lf;

import android.content.Context;
import cf.xd;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y1 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27770a;

    public /* synthetic */ y1(int i4) {
        this.f27770a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00df  */
    @Override // kg.a
    public final Object invoke() {
        String str;
        Object objI;
        switch (this.f27770a) {
            case 0:
                return l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            case 1:
                return l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            case 2:
                return l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            case 3:
                return l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            case 4:
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_370b07c71c);
                    } catch (Throwable th2) {
                        objI = cf.n5.i(th2);
                    }
                    str = (String) (objI instanceof vf.h ? null : objI);
                    if (str == null) {
                        str = "Open a download link, then upload the server JAR or server pack archive.";
                    }
                    break;
                } else {
                    str = "Open a download link, then upload the server JAR or server pack archive.";
                }
                return l0.p.M(str, l0.o0.f26392e);
            case 5:
                return l0.p.K(0);
            case 6:
                return l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            case 7:
                return l0.p.M(null, l0.o0.f26392e);
            case 8:
                return l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            case 9:
                return l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            case 10:
                return l0.p.K(0);
            case 11:
                return l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            case 12:
                return l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            case 13:
                return l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            case 14:
                return l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            case 15:
                return l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            case 16:
                return l0.p.K(-1);
            case 17:
                return l0.p.K(0);
            case 18:
                return l0.p.M("", l0.o0.f26392e);
            case 19:
                return l0.p.M(wf.u.f35061a, l0.o0.f26392e);
            case 20:
                return l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            case 21:
                return l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            case 22:
                return l0.p.M(null, l0.o0.f26392e);
            case 23:
                return l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            case 24:
                return l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            case 25:
                return l0.p.M("", l0.o0.f26392e);
            case 26:
                return l0.p.M(null, l0.o0.f26392e);
            case 27:
                return l0.p.M(xd.f5285c, l0.o0.f26392e);
            default:
                v0.r rVar = qf.a1.f30497a;
                return Boolean.FALSE;
        }
    }
}
