package gf;

import android.content.Context;
import android.net.Uri;
import cf.lj;
import cf.n5;
import cf.ni;
import cf.p4;
import cf.wj;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 extends cg.i implements kg.e {
    public final /* synthetic */ String C;
    public final /* synthetic */ String D;
    public final /* synthetic */ String E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ String G;
    public final /* synthetic */ kotlin.jvm.internal.c0 H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f22289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f22291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xe.g f22292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f22293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f22294f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(boolean z2, String str, z zVar, xe.g gVar, String str2, boolean z8, String str3, String str4, String str5, boolean z10, String str6, kotlin.jvm.internal.c0 c0Var, ag.c cVar) {
        super(2, cVar);
        this.f22289a = z2;
        this.f22290b = str;
        this.f22291c = zVar;
        this.f22292d = gVar;
        this.f22293e = str2;
        this.f22294f = z8;
        this.C = str3;
        this.D = str4;
        this.E = str5;
        this.F = z10;
        this.G = str6;
        this.H = c0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new a0(this.f22289a, this.f22290b, this.f22291c, this.f22292d, this.f22293e, this.f22294f, this.C, this.D, this.E, this.F, this.G, this.H, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws IOException {
        a0 a0Var = (a0) create((ug.c0) obj, (ag.c) obj2);
        vf.r rVar = vf.r.f34459a;
        a0Var.invokeSuspend(rVar);
        return rVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009b  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f1  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws IOException {
        String str;
        ni niVar;
        String str2;
        boolean z2;
        boolean z8;
        String strH;
        boolean z10;
        xe.k kVar;
        String str3;
        String str4;
        String str5;
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        boolean z11 = this.f22289a;
        xe.g gVar = this.f22292d;
        z zVar = this.f22291c;
        if (!z11 || (str5 = this.f22290b) == null) {
            p4 p4Var = zVar.f22866b;
            Context context = zVar.f22874k;
            p4Var.getClass();
            p4.O(context, gVar);
        } else {
            Uri uri = Uri.parse(str5);
            p4 p4Var2 = zVar.f22866b;
            Context context2 = zVar.f22874k;
            kotlin.jvm.internal.m.c(uri);
            p4Var2.getClass();
            p4.P(context2, gVar, uri);
        }
        p4 p4Var3 = zVar.f22866b;
        p4 p4Var4 = zVar.f22866b;
        Context context3 = zVar.f22874k;
        p4Var3.getClass();
        File fileW = p4.w(context3, gVar);
        String str6 = this.f22293e;
        File file = new File(fileW, str6 == null ? "server.jar" : str6);
        if (this.f22294f) {
            qf.t.C(context3, fileW);
        }
        String str7 = null;
        String str8 = this.C;
        if (str8 != null) {
            Uri uri2 = Uri.parse(str8);
            kotlin.jvm.internal.m.e(uri2, "parse(...)");
            wj wjVarK = p4Var4.k(context3, p4Var4.S(context3, uri2).f5386a, fileW, file);
            str2 = wjVarK.f5222b;
            niVar = wjVarK.f5221a;
        } else {
            String str9 = this.D;
            if (str9 == null) {
                String str10 = this.E;
                if (str10 != null) {
                    Uri uri3 = Uri.parse(str10);
                    kotlin.jvm.internal.m.e(uri3, "parse(...)");
                    wj wjVarK2 = p4Var4.k(context3, p4Var4.S(context3, uri3).f5386a, fileW, file);
                    str2 = wjVarK2.f5222b;
                    niVar = wjVarK2.f5221a;
                } else {
                    str = str6;
                    niVar = null;
                }
                if (niVar != null) {
                    if (this.F || !niVar.b()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    z8 = z2;
                    if (niVar.i() && !z8) {
                        throw new IllegalStateException(niVar.g());
                    }
                    strH = this.G;
                    if (sg.k.s0(strH)) {
                        strH = z.h(zVar, niVar.f(), (List) zVar.f22878o.f36175a.getValue());
                    }
                    String str11 = strH;
                    z10 = niVar.f4454b;
                    if (z10) {
                        kVar = xe.k.f35995a;
                    } else {
                        kVar = xe.k.f35996b;
                    }
                    xe.k kVar2 = kVar;
                    if (z10 || niVar.f4456d != lj.PURPUR) {
                        str3 = null;
                    } else {
                        str3 = "purpur";
                    }
                    str4 = niVar.f4455c;
                    if (str4 != null && !sg.k.s0(str4)) {
                        str7 = str4;
                    }
                    this.H.f26126a = xe.g.a(gVar, str11, 0L, 0L, kVar2, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, str, str7, z8, null, null, null, null, null, null, null, null, null, null, str3, -18350099, 31);
                }
                return vf.r.f34459a;
            }
            wj wjVarK3 = p4Var4.k(context3, str9, fileW, file);
            str2 = wjVarK3.f5222b;
            niVar = wjVarK3.f5221a;
        }
        str = str2;
        if (niVar != null) {
            if (this.F) {
                z2 = false;
            } else {
                z2 = false;
            }
            z8 = z2;
            if (niVar.i()) {
            }
            strH = this.G;
            if (sg.k.s0(strH)) {
                strH = z.h(zVar, niVar.f(), (List) zVar.f22878o.f36175a.getValue());
            }
            String str12 = strH;
            z10 = niVar.f4454b;
            if (z10) {
                kVar = xe.k.f35995a;
            } else {
                kVar = xe.k.f35996b;
            }
            xe.k kVar3 = kVar;
            if (z10) {
                str3 = null;
            } else {
                str3 = null;
            }
            str4 = niVar.f4455c;
            if (str4 != null) {
                str7 = str4;
            }
            this.H.f26126a = xe.g.a(gVar, str12, 0L, 0L, kVar3, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, str, str7, z8, null, null, null, null, null, null, null, null, null, null, str3, -18350099, 31);
        }
        return vf.r.f34459a;
    }
}
