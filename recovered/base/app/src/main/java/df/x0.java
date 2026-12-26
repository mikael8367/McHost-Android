package df;

import cf.n5;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x0 extends cg.i implements kg.e {
    public final /* synthetic */ int C;
    public final /* synthetic */ String D;
    public final /* synthetic */ z0 E;
    public final /* synthetic */ String F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f20268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f20269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f20270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f20272f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(String str, String str2, String str3, String str4, String str5, int i4, String str6, z0 z0Var, String str7, ag.c cVar) {
        super(2, cVar);
        this.f20268b = str;
        this.f20269c = str2;
        this.f20270d = str3;
        this.f20271e = str4;
        this.f20272f = str5;
        this.C = i4;
        this.D = str6;
        this.E = z0Var;
        this.F = str7;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new x0(this.f20268b, this.f20269c, this.f20270d, this.f20271e, this.f20272f, this.C, this.D, this.E, this.F, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((x0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f20267a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        n5.y(obj);
        String str = this.f20268b;
        if (!sg.k.s0(str)) {
            String str2 = this.f20269c;
            if (!sg.k.s0(str2)) {
                String str3 = this.f20270d;
                if (!sg.k.s0(str3)) {
                    String str4 = this.f20271e;
                    if (!sg.k.s0(str4)) {
                        for (int i10 = 0; i10 < str4.length(); i10++) {
                            char cCharAt = str4.charAt(i10);
                            if (cCharAt != '\r' && cCharAt != '\n') {
                            }
                        }
                        String str5 = this.D;
                        new a1(this.f20272f, this.C, 1024, str5, null, str5);
                        String string = s.f0.t("tunnelId", str, "token", str2).put("deviceId", str3).put("service", this.f20272f).toString();
                        kotlin.jvm.internal.m.e(string, "toString(...)");
                        Request.Builder builder = new Request.Builder();
                        builder.g(qf.o.f30856a + "/addons/claim");
                        builder.d("Authorization", "Bearer ".concat(str4));
                        RequestBody.Companion companion = RequestBody.f29026a;
                        MediaType.f28972c.getClass();
                        MediaType mediaTypeA = MediaType.Companion.a("application/json");
                        companion.getClass();
                        builder.f(RequestBody.Companion.b(string, mediaTypeA));
                        w0 w0Var = new w0(this.E, builder.a(), this.f20272f, this.C, this.D, this.F, null);
                        this.f20267a = 1;
                        Object objM = ug.e0.m(w0Var, this);
                        return objM == aVar ? aVar : objM;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
