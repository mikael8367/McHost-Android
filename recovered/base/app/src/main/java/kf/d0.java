package kf;

import android.os.Bundle;
import cf.n5;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import l0.i2;
import l0.t0;
import lf.e4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f25948b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d0(t0 t0Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f25947a = i4;
        this.f25948b = t0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f25947a) {
            case 0:
                return new d0(this.f25948b, cVar, 0);
            default:
                return new d0(this.f25948b, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f25947a) {
            case 0:
                d0 d0Var = (d0) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                d0Var.invokeSuspend(rVar);
                return rVar;
            default:
                return ((d0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00af A[PHI: r1
      0x00af: PHI (r1v19 java.lang.String) = 
      (r1v12 java.lang.String)
      (r1v13 java.lang.String)
      (r1v15 java.lang.String)
      (r1v17 java.lang.String)
      (r1v20 java.lang.String)
     binds: [B:62:0x00f7, B:59:0x00ee, B:52:0x00d9, B:45:0x00c4, B:37:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        String str;
        r4.v vVar;
        r4.v vVar2;
        int i4 = this.f25947a;
        t0 t0Var = this.f25948b;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                i2 i2Var = h0.f25966a;
                r4.k kVar = (r4.k) t0Var.getValue();
                String str2 = null;
                if (!kotlin.jvm.internal.m.a((kVar == null || (vVar2 = kVar.f31339b) == null) ? null : vVar2.C, m0.f26017d.f26048a)) {
                    a8.g gVar = ff.f.f21752a;
                    r4.k kVar2 = (r4.k) t0Var.getValue();
                    String str3 = (kVar2 == null || (vVar = kVar2.f31339b) == null) ? null : vVar.C;
                    if (((ff.h) ff.f.f21755d.f36175a.getValue()).f21768a) {
                        Set set = ff.i.f21770a;
                        if (str3 != null) {
                            switch (str3.hashCode()) {
                                case -2063485901:
                                    if (str3.equals("plugins/{serverId}")) {
                                        str2 = "plugins";
                                    }
                                    break;
                                case -758821862:
                                    if (str3.equals("server_list")) {
                                        str2 = "servers";
                                    }
                                    break;
                                case -309425751:
                                    str = "profile";
                                    if (str3.equals("profile")) {
                                        str2 = str;
                                    }
                                    break;
                                case 3529462:
                                    str = "shop";
                                    if (str3.equals("shop")) {
                                        str2 = str;
                                    }
                                    break;
                                case 732720834:
                                    if (str3.equals("new_server")) {
                                        str2 = "create_server";
                                    }
                                    break;
                                case 951510359:
                                    str = "console";
                                    if (str3.equals("console")) {
                                        str2 = str;
                                    }
                                    break;
                                case 975459623:
                                    if (str3.equals("dashboard/{serverId}/files")) {
                                        str2 = "files";
                                    }
                                    break;
                                case 1233099618:
                                    str = "welcome";
                                    if (str3.equals("welcome")) {
                                        str2 = str;
                                    }
                                    break;
                                case 1823178591:
                                    if (str3.equals("extract_jre")) {
                                        str2 = "runtime_setup";
                                    }
                                    break;
                                case 2043698788:
                                    str = "remote_control";
                                    if (str3.equals("remote_control")) {
                                        str2 = str;
                                    }
                                    break;
                            }
                        }
                        if (str2 != null) {
                            Bundle bundle = new Bundle();
                            bundle.putString("screen_name", str2);
                            bundle.putString("screen_class", "McHost");
                            ff.f.l(bundle, "screen_view");
                        }
                    }
                }
                return vf.r.f34459a;
            default:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                Iterator it = ((List) t0Var.getValue()).iterator();
                long j = 0;
                while (it.hasNext()) {
                    rg.g gVar2 = new rg.g(rg.l.C(hg.l.F((File) it.next()), new e4(13)));
                    long length = 0;
                    while (gVar2.hasNext()) {
                        length += ((File) gVar2.next()).length();
                    }
                    j += length;
                }
                return new Long(j);
        }
    }
}
