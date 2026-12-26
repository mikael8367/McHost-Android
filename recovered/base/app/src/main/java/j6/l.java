package j6;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import android.webkit.MimeTypeMap;
import cf.a5;
import cf.hj;
import cf.n5;
import com.google.android.gms.common.api.internal.z;
import g6.p;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;
import ph.a0;
import ph.b0;
import ph.n;
import ph.y;
import sg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l implements g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final CacheControl f24861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final CacheControl f24862g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p6.m f24864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vf.k f24865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final vf.k f24866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f24867e;

    static {
        CacheControl.Builder builder = new CacheControl.Builder();
        builder.f28874a = true;
        builder.f28875b = true;
        f24861f = builder.a();
        CacheControl.Builder builder2 = new CacheControl.Builder();
        builder2.f28874a = true;
        builder2.f28877d = true;
        f24862g = builder2.a();
    }

    public l(String str, p6.m mVar, vf.k kVar, vf.k kVar2, boolean z2) {
        this.f24863a = str;
        this.f24864b = mVar;
        this.f24865c = kVar;
        this.f24866d = kVar2;
        this.f24867e = z2;
    }

    public static String d(String str, MediaType mediaType) {
        String strB;
        String str2 = mediaType != null ? mediaType.f28975a : null;
        if ((str2 == null || r.Y(str2, "text/plain", false)) && (strB = t6.e.b(MimeTypeMap.getSingleton(), str)) != null) {
            return strB;
        }
        if (str2 != null) {
            return sg.k.P0(str2, ';');
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0203 A[Catch: Exception -> 0x018b, TryCatch #1 {Exception -> 0x018b, blocks: (B:92:0x01d4, B:94:0x01da, B:96:0x01fa, B:98:0x01ff, B:97:0x01fd, B:100:0x0203, B:101:0x0208, B:68:0x015b, B:71:0x0167, B:73:0x0173, B:75:0x0181, B:79:0x018d, B:81:0x0195, B:83:0x01b0, B:85:0x01b5, B:84:0x01b3, B:87:0x01b9), top: B:110:0x015b }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:94:0x01da A[Catch: Exception -> 0x018b, TryCatch #1 {Exception -> 0x018b, blocks: (B:92:0x01d4, B:94:0x01da, B:96:0x01fa, B:98:0x01ff, B:97:0x01fd, B:100:0x0203, B:101:0x0208, B:68:0x015b, B:71:0x0167, B:73:0x0173, B:75:0x0181, B:79:0x018d, B:81:0x0195, B:83:0x01b0, B:85:0x01b5, B:84:0x01b3, B:87:0x01b9), top: B:110:0x015b }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01fa A[Catch: Exception -> 0x018b, TryCatch #1 {Exception -> 0x018b, blocks: (B:92:0x01d4, B:94:0x01da, B:96:0x01fa, B:98:0x01ff, B:97:0x01fd, B:100:0x0203, B:101:0x0208, B:68:0x015b, B:71:0x0167, B:73:0x0173, B:75:0x0181, B:79:0x018d, B:81:0x0195, B:83:0x01b0, B:85:0x01b5, B:84:0x01b3, B:87:0x01b9), top: B:110:0x015b }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01fd A[Catch: Exception -> 0x018b, TryCatch #1 {Exception -> 0x018b, blocks: (B:92:0x01d4, B:94:0x01da, B:96:0x01fa, B:98:0x01ff, B:97:0x01fd, B:100:0x0203, B:101:0x0208, B:68:0x015b, B:71:0x0167, B:73:0x0173, B:75:0x0181, B:79:0x018d, B:81:0x0195, B:83:0x01b0, B:85:0x01b5, B:84:0x01b3, B:87:0x01b9), top: B:110:0x015b }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [j6.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r14v0, types: [j6.l] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, vf.d] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, vf.d] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10, types: [h6.f] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object, vf.d] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v8, types: [h6.f] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [j6.l] */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // j6.g
    public final Object a(ag.c cVar) throws Exception {
        k kVar;
        ?? r7;
        h6.f fVar;
        o6.f fVarA;
        o6.f fVar2;
        ?? r10;
        h6.g gVar;
        ?? r11;
        Response response;
        Exception e10;
        ?? r12;
        Response response2;
        ResponseBody responseBody;
        g6.f fVar3;
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i4 = kVar.f24860f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                kVar.f24860f = i4 - Integer.MIN_VALUE;
            } else {
                kVar = new k(this, (cg.c) cVar);
            }
        } else {
            kVar = new k(this, (cg.c) cVar);
        }
        Object obj = kVar.f24858d;
        bg.a aVar = bg.a.f2840a;
        ?? r13 = kVar.f24860f;
        try {
            if (r13 == 0) {
                n5.y(obj);
                p6.m mVar = this.f24864b;
                boolean z2 = mVar.f29715n.f29640a;
                String str = this.f24863a;
                if (!z2 || (gVar = (h6.g) this.f24866d.getValue()) == null) {
                    fVar = null;
                } else {
                    String str2 = mVar.f29711i;
                    if (str2 == null) {
                        str2 = str;
                    }
                    h6.d dVar = gVar.f23126b;
                    ph.k kVar2 = ph.k.f30008d;
                    h6.b bVarQ = dVar.Q(kj.d.i(str2).c("SHA-256").e());
                    if (bVarQ != null) {
                        fVar = new h6.f(bVarQ);
                    } else {
                        fVar = null;
                    }
                }
                if (fVar != null) {
                    n nVarC = c();
                    h6.b bVar = fVar.f23124a;
                    if (bVar.f23113b) {
                        throw new IllegalStateException("snapshot is closed");
                    }
                    Long l10 = (Long) nVarC.h((y) bVar.f23112a.f23105c.get(0)).f23349e;
                    if (l10 != null && l10.longValue() == 0) {
                        return new m(g(fVar), d(str, null), g6.f.f22072c);
                    }
                    if (!this.f24867e) {
                        g6.m mVarG = g(fVar);
                        o6.c cVarF = f(fVar);
                        return new m(mVarG, d(str, cVarF != null ? (MediaType) cVarF.f28553b.getValue() : null), g6.f.f22072c);
                    }
                    fVarA = new o6.e(e(), f(fVar)).a();
                    o6.c cVar2 = fVarA.f28569b;
                    if (fVarA.f28568a == null && cVar2 != null) {
                        return new m(g(fVar), d(str, (MediaType) cVar2.f28553b.getValue()), g6.f.f22072c);
                    }
                } else {
                    fVarA = new o6.e(e(), null).a();
                }
                Request request = fVarA.f28568a;
                kotlin.jvm.internal.m.c(request);
                kVar.f24855a = this;
                kVar.f24856b = fVar;
                kVar.f24857c = fVarA;
                kVar.f24860f = 1;
                Object objB = b(request, kVar);
                if (objB != aVar) {
                    fVar2 = fVarA;
                    obj = objB;
                    r10 = this;
                    r11 = fVar;
                }
                return aVar;
            }
            if (r13 != 1) {
                if (r13 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                response = (Response) kVar.f24857c;
                h6.f fVar4 = kVar.f24856b;
                l lVar = kVar.f24855a;
                try {
                    n5.y(obj);
                    r12 = lVar;
                    response2 = (Response) obj;
                    Bitmap.Config[] configArr = t6.e.f32838a;
                    responseBody = response2.C;
                    if (responseBody != null) {
                        throw new IllegalStateException("response body == null");
                    }
                    r12.getClass();
                    ph.j jVarL0 = responseBody.l0();
                    Context context = r12.f24864b.f29703a;
                    p pVar = new p(jVarL0, null);
                    String strD = d(r12.f24863a, responseBody.X());
                    if (response2.D != null) {
                        fVar3 = g6.f.f22073d;
                    } else {
                        fVar3 = g6.f.f22072c;
                    }
                    return new m(pVar, strD, fVar3);
                } catch (Exception e11) {
                    e10 = e11;
                    t6.e.a(response);
                    throw e10;
                }
            }
            o6.f fVar5 = (o6.f) kVar.f24857c;
            r7 = kVar.f24856b;
            l lVar2 = kVar.f24855a;
            try {
                n5.y(obj);
                fVar2 = fVar5;
                r11 = r7;
                r10 = lVar2;
            } catch (Exception e12) {
                e = e12;
                if (r7 != 0) {
                    t6.e.a(r7);
                }
                throw e;
            }
            Response response3 = (Response) obj;
            Bitmap.Config[] configArr2 = t6.e.f32838a;
            ResponseBody responseBody2 = response3.C;
            if (responseBody2 == null) {
                throw new IllegalStateException("response body == null");
            }
            try {
                h6.f fVarH = r10.h(r11, fVar2.f28568a, response3, fVar2.f28569b);
                String str3 = r10.f24863a;
                if (fVarH != null) {
                    g6.m mVarG2 = r10.g(fVarH);
                    o6.c cVarF2 = r10.f(fVarH);
                    return new m(mVarG2, d(str3, cVarF2 != null ? (MediaType) cVarF2.f28553b.getValue() : null), g6.f.f22073d);
                }
                if (responseBody2.Q() > 0) {
                    ph.j jVarL1 = responseBody2.l0();
                    Context context2 = r10.f24864b.f29703a;
                    return new m(new p(jVarL1, null), d(str3, responseBody2.X()), response3.D != null ? g6.f.f22073d : g6.f.f22072c);
                }
                t6.e.a(response3);
                Request requestE = r10.e();
                kVar.f24855a = r10;
                kVar.f24856b = fVarH;
                kVar.f24857c = response3;
                kVar.f24860f = 2;
                Object objB2 = r10.b(requestE, kVar);
                if (objB2 != aVar) {
                    response = response3;
                    obj = objB2;
                    r12 = r10;
                    response2 = (Response) obj;
                    Bitmap.Config[] configArr3 = t6.e.f32838a;
                    responseBody = response2.C;
                    if (responseBody != null) {
                        throw new IllegalStateException("response body == null");
                    }
                    r12.getClass();
                    ph.j jVarL2 = responseBody.l0();
                    Context context3 = r12.f24864b.f29703a;
                    p pVar2 = new p(jVarL2, null);
                    String strD2 = d(r12.f24863a, responseBody.X());
                    if (response2.D != null) {
                        fVar3 = g6.f.f22073d;
                    } else {
                        fVar3 = g6.f.f22072c;
                    }
                    return new m(pVar2, strD2, fVar3);
                }
                return aVar;
            } catch (Exception e13) {
                response = response3;
                e10 = e13;
                t6.e.a(response);
                throw e10;
            }
        } catch (Exception e14) {
            e = e14;
            r7 = r13;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Request request, cg.c cVar) {
        j jVar;
        Response responseA;
        boolean zI;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i4 = jVar.f24854c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                jVar.f24854c = i4 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, cVar);
            }
        } else {
            jVar = new j(this, cVar);
        }
        Object objR = jVar.f24852a;
        bg.a aVar = bg.a.f2840a;
        int i10 = jVar.f24854c;
        if (i10 == 0) {
            n5.y(objR);
            Bitmap.Config[] configArr = t6.e.f32838a;
            boolean zA = kotlin.jvm.internal.m.a(Looper.myLooper(), Looper.getMainLooper());
            vf.k kVar = this.f24865c;
            if (!zA) {
                RealCall realCallB = ((Call.Factory) kVar.getValue()).b(request);
                jVar.f24854c = 1;
                ug.m mVar = new ug.m(1, hj.l(jVar));
                mVar.s();
                t6.f fVar = new t6.f(realCallB, mVar);
                realCallB.k(fVar);
                mVar.u(fVar);
                objR = mVar.r();
                if (objR == aVar) {
                    return aVar;
                }
            } else {
                if (this.f24864b.f29716o.f29640a) {
                    throw new NetworkOnMainThreadException();
                }
                responseA = ((Call.Factory) kVar.getValue()).b(request).a();
            }
            zI = responseA.I();
            int i11 = responseA.f29035d;
            if (!zI || i11 == 304) {
                return responseA;
            }
            ResponseBody responseBody = responseA.C;
            if (responseBody != null) {
                t6.e.a(responseBody);
            }
            StringBuilder sbD = x8.b.d("HTTP ", i11, ": ");
            sbD.append(responseA.f29034c);
            throw new bb.m(sbD.toString(), 14);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        n5.y(objR);
        responseA = (Response) objR;
        zI = responseA.I();
        int i12 = responseA.f29035d;
        if (zI) {
        }
        return responseA;
    }

    public final n c() {
        Object value = this.f24866d.getValue();
        kotlin.jvm.internal.m.c(value);
        return ((h6.g) value).f23125a;
    }

    public final Request e() {
        Request.Builder builder = new Request.Builder();
        builder.g(this.f24863a);
        p6.m mVar = this.f24864b;
        Headers headers = mVar.j;
        kotlin.jvm.internal.m.f(headers, "headers");
        builder.f29023c = headers.e();
        for (Map.Entry entry : mVar.f29712k.f29727a.entrySet()) {
            Object key = entry.getKey();
            kotlin.jvm.internal.m.d(key, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            Class cls = (Class) key;
            Object value = entry.getValue();
            if (value == null) {
                builder.f29025e.remove(cls);
            } else {
                if (builder.f29025e.isEmpty()) {
                    builder.f29025e = new LinkedHashMap();
                }
                LinkedHashMap linkedHashMap = builder.f29025e;
                Object objCast = cls.cast(value);
                kotlin.jvm.internal.m.c(objCast);
                linkedHashMap.put(cls, objCast);
            }
        }
        p6.b bVar = mVar.f29715n;
        boolean z2 = bVar.f29640a;
        boolean z8 = mVar.f29716o.f29640a;
        if (!z8 && z2) {
            builder.b(CacheControl.f28861p);
        } else if (!z8 || z2) {
            if (!z8 && !z2) {
                builder.b(f24862g);
            }
        } else if (bVar.f29641b) {
            builder.b(CacheControl.f28860o);
        } else {
            builder.b(f24861f);
        }
        return builder.a();
    }

    public final o6.c f(h6.f fVar) throws Throwable {
        Throwable th2;
        o6.c cVar;
        try {
            n nVarC = c();
            h6.b bVar = fVar.f23124a;
            if (bVar.f23113b) {
                throw new IllegalStateException("snapshot is closed");
            }
            b0 b0VarC = ph.b.c(nVarC.l((y) bVar.f23112a.f23105c.get(0)));
            try {
                cVar = new o6.c(b0VarC);
                try {
                    b0VarC.close();
                    th2 = null;
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Throwable th4) {
                try {
                    b0VarC.close();
                } catch (Throwable th5) {
                    a5.f(th4, th5);
                }
                th2 = th4;
                cVar = null;
            }
            if (th2 != null) {
                throw th2;
            }
            kotlin.jvm.internal.m.c(cVar);
            return cVar;
        } catch (IOException unused) {
            return null;
        }
    }

    public final g6.m g(h6.f fVar) {
        h6.b bVar = fVar.f23124a;
        if (bVar.f23113b) {
            throw new IllegalStateException("snapshot is closed");
        }
        y yVar = (y) bVar.f23112a.f23105c.get(1);
        n nVarC = c();
        String str = this.f24864b.f29711i;
        if (str == null) {
            str = this.f24863a;
        }
        return new g6.m(yVar, nVarC, str, fVar);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0175  */
    public final h6.f h(h6.f fVar, Request request, Response response, o6.c cVar) {
        q5.j jVar;
        Throwable th2;
        vf.r rVar;
        Long lValueOf;
        vf.r rVar2;
        z zVarI;
        Throwable th3 = null;
        if (this.f24864b.f29715n.f29641b) {
            if (this.f24867e) {
                if (!request.a().f28863b) {
                    CacheControl cacheControlA = response.J;
                    if (cacheControlA == null) {
                        CacheControl.Companion companion = CacheControl.f28859n;
                        Headers headers = response.f29037f;
                        companion.getClass();
                        cacheControlA = CacheControl.Companion.a(headers);
                        response.J = cacheControlA;
                    }
                    if (cacheControlA.f28863b || kotlin.jvm.internal.m.a(response.f29037f.a("Vary"), "*")) {
                    }
                }
                if (fVar != null) {
                    t6.e.a(fVar);
                }
            }
            int i4 = 17;
            if (fVar != null) {
                h6.b bVar = fVar.f23124a;
                h6.d dVar = bVar.f23114c;
                synchronized (dVar) {
                    bVar.close();
                    zVarI = dVar.I(bVar.f23112a.f23103a);
                }
                if (zVarI != null) {
                    jVar = new q5.j(zVarI, i4);
                } else {
                    jVar = null;
                }
            } else {
                h6.g gVar = (h6.g) this.f24866d.getValue();
                if (gVar == null) {
                    jVar = null;
                } else {
                    String str = this.f24864b.f29711i;
                    if (str == null) {
                        str = this.f24863a;
                    }
                    h6.d dVar2 = gVar.f23126b;
                    ph.k kVar = ph.k.f30008d;
                    z zVarI2 = dVar2.I(kj.d.i(str).c("SHA-256").e());
                    if (zVarI2 != null) {
                        jVar = new q5.j(zVarI2, i4);
                    } else {
                        jVar = null;
                    }
                }
            }
            if (jVar != null) {
                try {
                    try {
                        if (response.f29035d != 304 || cVar == null) {
                            a0 a0VarB = ph.b.b(c().k(((z) jVar.f30337b).f(0)));
                            try {
                                new o6.c(response).a(a0VarB);
                                rVar = vf.r.f34459a;
                                try {
                                    a0VarB.close();
                                    th2 = null;
                                } catch (Throwable th4) {
                                    th2 = th4;
                                }
                            } catch (Throwable th5) {
                                try {
                                    a0VarB.close();
                                } catch (Throwable th6) {
                                    a5.f(th5, th6);
                                }
                                th2 = th5;
                                rVar = null;
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                            kotlin.jvm.internal.m.c(rVar);
                            a0 a0VarB2 = ph.b.b(c().k(((z) jVar.f30337b).f(1)));
                            try {
                                ResponseBody responseBody = response.C;
                                kotlin.jvm.internal.m.c(responseBody);
                                lValueOf = Long.valueOf(responseBody.l0().z(a0VarB2));
                                try {
                                    a0VarB2.close();
                                } catch (Throwable th7) {
                                    th3 = th7;
                                }
                            } catch (Throwable th8) {
                                try {
                                    a0VarB2.close();
                                } catch (Throwable th9) {
                                    a5.f(th8, th9);
                                }
                                th3 = th8;
                                lValueOf = null;
                            }
                            if (th3 != null) {
                                throw th3;
                            }
                            kotlin.jvm.internal.m.c(lValueOf);
                        } else {
                            Response.Builder builderQ = response.Q();
                            builderQ.c(o6.d.a(cVar.f28557f, response.f29037f));
                            Response responseA = builderQ.a();
                            a0 a0VarB3 = ph.b.b(c().k(((z) jVar.f30337b).f(0)));
                            try {
                                new o6.c(responseA).a(a0VarB3);
                                rVar2 = vf.r.f34459a;
                                try {
                                    a0VarB3.close();
                                } catch (Throwable th10) {
                                    th3 = th10;
                                }
                            } catch (Throwable th11) {
                                try {
                                    a0VarB3.close();
                                } catch (Throwable th12) {
                                    a5.f(th11, th12);
                                }
                                th3 = th11;
                                rVar2 = null;
                            }
                            if (th3 != null) {
                                throw th3;
                            }
                            kotlin.jvm.internal.m.c(rVar2);
                        }
                        h6.f fVarM = jVar.m();
                        t6.e.a(response);
                        return fVarM;
                    } catch (Throwable th13) {
                        t6.e.a(response);
                        throw th13;
                    }
                } catch (Exception e10) {
                    Bitmap.Config[] configArr = t6.e.f32838a;
                    try {
                        ((z) jVar.f30337b).d(false);
                    } catch (Exception unused) {
                    }
                    throw e10;
                }
            }
        } else if (fVar != null) {
            t6.e.a(fVar);
        }
        return null;
    }
}
