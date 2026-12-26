package cf;

import android.util.Log;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class od {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List f4513g = th.F(Long.valueOf(WebViewScreenCapture.CACHE_TTL_MS), 5000L, 10000L, 20000L);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p4 f4514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OkHttpClient f4515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap.KeySetView f4516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f4517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final zg.d f4518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap.KeySetView f4519f;

    public od(p4 fileRepository, OkHttpClient httpClient) {
        kotlin.jvm.internal.m.f(fileRepository, "fileRepository");
        kotlin.jvm.internal.m.f(httpClient, "httpClient");
        this.f4514a = fileRepository;
        OkHttpClient.Builder builderC = httpClient.c();
        builderC.f28991h = false;
        builderC.f28992i = false;
        builderC.d(60L, TimeUnit.SECONDS);
        this.f4515b = new OkHttpClient(builderC);
        this.f4516c = ConcurrentHashMap.newKeySet();
        this.f4517d = new ConcurrentHashMap();
        ug.c2 c2VarE = ug.e0.e();
        bh.e eVar = ug.p0.f33590a;
        this.f4518e = ug.e0.b(sj.q(c2VarE, bh.d.f2868b));
        this.f4519f = ConcurrentHashMap.newKeySet();
    }

    public static final Object c(od odVar, String str, cg.i iVar) {
        odVar.getClass();
        return odVar.h("metadata", new af.i1(odVar, str, null, 5), iVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public static final Object d(od odVar, String str, cg.c cVar) {
        id idVar;
        od odVar2;
        odVar.getClass();
        if (cVar instanceof id) {
            idVar = (id) cVar;
            int i4 = idVar.f3991c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                idVar.f3991c = i4 - Integer.MIN_VALUE;
                odVar2 = odVar;
            } else {
                odVar2 = odVar;
                idVar = new id(odVar2, cVar);
            }
        } else {
            odVar2 = odVar;
            idVar = new id(odVar2, cVar);
        }
        Object objM = idVar.f3989a;
        bg.a aVar = bg.a.f2840a;
        int i10 = idVar.f3991c;
        if (i10 == 0) {
            n5.y(objM);
            jd jdVar = new jd(2, null, 0);
            idVar.f3991c = 1;
            objM = ug.e0.m(new ld(new androidx.room.h(1, yc.f5358a, yc.class, "url", "url(Ljava/lang/String;)Lokhttp3/HttpUrl;", 0, 9), str, odVar2, jdVar, null), idVar);
            if (objM == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objM);
        }
        kotlin.jvm.internal.m.c(objM);
        return objM;
    }

    public static ad f(Throwable e10) {
        kotlin.jvm.internal.m.f(e10, "e");
        if (e10 instanceof ad) {
            return (ad) e10;
        }
        if (e10 instanceof UnknownHostException) {
            return new ad(zc.DNS_FAILURE, e10);
        }
        if (e10 instanceof SocketTimeoutException) {
            return new ad(zc.TIMEOUT, e10);
        }
        if (!(e10 instanceof IOException)) {
            return new ad(zc.UNKNOWN_ERROR, e10);
        }
        String message = e10.getMessage();
        if (message == null) {
            message = "";
        }
        return new ad(sg.k.e0(message, "ENOSPC", true) ? zc.INSUFFICIENT_STORAGE : zc.FILESYSTEM_ERROR, e10);
    }

    public final void g(String id2) {
        kotlin.jvm.internal.m.f(id2, "id");
        this.f4519f.remove(id2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b4 -> B:13:0x0030). Please report as a decompilation issue!!! */
    public final Object h(String str, kg.c cVar, cg.c cVar2) throws ad {
        md mdVar;
        int i4;
        ad e10;
        int i10;
        String str2;
        if (cVar2 instanceof md) {
            mdVar = (md) cVar2;
            int i11 = mdVar.f4336f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                mdVar.f4336f = i11 - Integer.MIN_VALUE;
            } else {
                mdVar = new md(this, cVar2);
            }
        } else {
            mdVar = new md(this, cVar2);
        }
        Object obj = mdVar.f4334d;
        bg.a aVar = bg.a.f2840a;
        int i12 = mdVar.f4336f;
        try {
            if (i12 != 0) {
                if (i12 == 1) {
                    i10 = mdVar.f4333c;
                    cVar = mdVar.f4332b;
                    str2 = mdVar.f4331a;
                    try {
                        n5.y(obj);
                        return obj;
                    } catch (ad e11) {
                        e10 = e11;
                    }
                } else {
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i13 = mdVar.f4333c;
                    cVar = mdVar.f4332b;
                    str2 = mdVar.f4331a;
                    n5.y(obj);
                    i4 = i13;
                    str = str2;
                }
                Set setW = wf.l.W(new zc[]{zc.TIMEOUT, zc.NO_NETWORK, zc.DNS_FAILURE});
                zc zcVar = e10.f3230a;
                if (setW.contains(zcVar)) {
                    List list = f4513g;
                    if (i10 < list.size()) {
                        StringBuilder sbO = com.google.android.recaptcha.internal.a.o("Paper ", str2, " retry ");
                        int i14 = i10 + 1;
                        sbO.append(i14);
                        sbO.append(": ");
                        sbO.append(zcVar);
                        Log.w("McHostPaper", sbO.toString());
                        long jLongValue = ((Number) list.get(i10)).longValue();
                        mdVar.f4331a = str2;
                        mdVar.f4332b = cVar;
                        mdVar.f4333c = i14;
                        mdVar.f4336f = 2;
                        if (ug.e0.n(jLongValue, mdVar) != aVar) {
                            i4 = i14;
                            str = str2;
                        }
                    }
                }
                throw e10;
            }
            n5.y(obj);
            i4 = 0;
        } catch (ad e12) {
            str2 = str;
            i10 = i4;
            e10 = e12;
        }
        mdVar.f4331a = str;
        mdVar.f4332b = cVar;
        mdVar.f4333c = i4;
        mdVar.f4336f = 1;
        Object objInvoke = cVar.invoke(mdVar);
        return objInvoke == aVar ? aVar : objInvoke;
    }
}
